package com.stripe.net;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import com.stripe.Stripe;
import com.stripe.exception.*;
import com.stripe.exception.oauth.InvalidClientException;
import com.stripe.exception.oauth.InvalidGrantException;
import com.stripe.exception.oauth.InvalidScopeException;
import com.stripe.exception.oauth.OAuthException;
import com.stripe.exception.oauth.UnsupportedGrantTypeException;
import com.stripe.exception.oauth.UnsupportedResponseTypeException;
import com.stripe.model.*;
import com.stripe.model.oauth.OAuthError;
import com.stripe.util.Stopwatch;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.logging.Logger;

public class LiveStripeResponseGetter implements StripeResponseGetter {
  private static final Logger logger = Logger.getLogger("Stripe");
  private static final String STRIPE_NOTICE_SUPPRESSION_MESSAGE =
      "To suppress Stripe notices in test and sandbox environments, set the STRIPE_SUPPRESS_NOTICES environment variable to true.";

  private final HttpClient httpClient;
  private final StripeResponseGetterOptions options;

  private final RequestTelemetry requestTelemetry = new RequestTelemetry();

  @FunctionalInterface
  private interface RequestSendFunction<R> {
    R apply(StripeRequest request) throws StripeException;
  }

  /**
   * Tracks a single API request so that its terminal outcome can be reported to telemetry exactly
   * once, whether it succeeded or failed.
   */
  private final class TelemetryRecorder {
    private final List<String> usage;
    private final long requestStartMs = System.currentTimeMillis();
    private final Stopwatch stopwatch = Stopwatch.startNew();
    private int retryCount;

    TelemetryRecorder(List<String> usage) {
      this.usage = usage;
    }

    <T extends AbstractStripeResponse<?>> T send(StripeRequest request, RequestSendFunction<T> send)
        throws StripeException {
      HttpClient.clearLastRetryCount();
      try {
        T response = send.apply(request);
        stopwatch.stop();
        retryCount = HttpClient.lastRetryCount();
        return response;
      } catch (StripeException | RuntimeException e) {
        stopwatch.stop();
        retryCount = HttpClient.lastRetryCount();
        if (!(e instanceof UnsupportedOperationException)) {
          record(null, null, classifyConnectionError(e.getCause()));
        }
        throw e;
      }
    }

    void record(String requestId, Integer httpStatus, RequestTelemetry.ClientRequestError error) {
      try {
        requestTelemetry.maybeEnqueueMetrics(
            requestId,
            httpStatus,
            error,
            requestStartMs,
            retryCount,
            stopwatch.getElapsed(),
            usage);
      } catch (RuntimeException ignored) {
        // Telemetry must not change the result of the API request.
      }
    }

    void recordResponseFailure(AbstractStripeResponse<?> response, StripeException e) {
      record(
          response.requestId(),
          response.code(),
          e instanceof InvalidResponseException
              ? RequestTelemetry.ClientRequestError.INVALID_RESPONSE
              : RequestTelemetry.ClientRequestError.API_ERROR);
    }
  }

  private static RequestTelemetry.ClientRequestError classifyConnectionError(Throwable cause) {
    return cause instanceof SocketTimeoutException
        ? RequestTelemetry.ClientRequestError.TIMEOUT
        : RequestTelemetry.ClientRequestError.CONNECTION_ERROR;
  }

  /** Thrown when the response body cannot be interpreted as a Stripe API response. */
  private static final class InvalidResponseException extends ApiException {
    private static final long serialVersionUID = 1L;

    InvalidResponseException(
        String message, String requestId, String code, Integer statusCode, Throwable throwable) {
      super(message, requestId, code, statusCode, throwable);
    }
  }

  /**
   * Initializes a new instance of the {@link LiveStripeResponseGetter} class with default
   * parameters.
   */
  public LiveStripeResponseGetter() {
    this(null, null);
  }

  /**
   * Initializes a new instance of the {@link LiveStripeResponseGetter} class.
   *
   * @param httpClient the HTTP client to use
   */
  public LiveStripeResponseGetter(HttpClient httpClient) {
    this(null, httpClient);
  }

  /**
   * Initializes a new instance of the {@link LiveStripeResponseGetter} class.
   *
   * @param options the client options instance to use
   * @param httpClient the HTTP client to use
   */
  public LiveStripeResponseGetter(StripeResponseGetterOptions options, HttpClient httpClient) {
    this.options = options != null ? options : GlobalStripeResponseGetterOptions.INSTANCE;
    this.httpClient = (httpClient != null) ? httpClient : buildDefaultHttpClient();
  }

  /**
   * Creates a new LiveStripeResponseGetter with the same configuration and HTTP client as this
   * instance, but with a different stripe_context. This allows for efficient cloning when you need
   * to make requests with different contexts (e.g., webhook processing) without reinitializing HTTP
   * connections.
   *
   * @param contextCreator a function that takes the existing options and returns new options with
   *     the desired context
   * @return a new LiveStripeResponseGetter with the updated options and the same HTTP client
   */
  public LiveStripeResponseGetter withNewOptions(
      Function<StripeResponseGetterOptions, StripeResponseGetterOptions> contextCreator) {
    StripeResponseGetterOptions newOptions = contextCreator.apply(this.options);
    return new LiveStripeResponseGetter(newOptions, this.httpClient);
  }

  public StripeResponseGetterOptions getOptions() {
    return this.options;
  }

  private StripeRequest toStripeRequest(ApiRequest apiRequest, RequestOptions mergedOptions)
      throws StripeException {
    String fullUrl = fullUrl(apiRequest);

    Optional<String> telemetryHeaderValue = requestTelemetry.pollPayload();
    StripeRequest request =
        StripeRequest.create(
            apiRequest.getMethod(),
            fullUrl,
            apiRequest.getParams(),
            mergedOptions,
            apiRequest.getApiMode());
    if (telemetryHeaderValue.isPresent()) {
      request =
          request.withAdditionalHeader(RequestTelemetry.HEADER_NAME, telemetryHeaderValue.get());
    }
    return request;
  }

  private StripeRequest toRawStripeRequest(RawApiRequest apiRequest, RequestOptions mergedOptions)
      throws StripeException {

    String fullUrl = fullUrl(apiRequest);

    Optional<String> telemetryHeaderValue = requestTelemetry.pollPayload();
    StripeRequest request =
        StripeRequest.createWithStringContent(
            apiRequest.getMethod(),
            fullUrl,
            apiRequest.getRawContent(),
            mergedOptions,
            apiRequest.getApiMode());

    if (telemetryHeaderValue.isPresent()) {
      request =
          request.withAdditionalHeader(RequestTelemetry.HEADER_NAME, telemetryHeaderValue.get());
    }
    return request;
  }

  @Override
  @SuppressWarnings({"TypeParameterUnusedInFormals", "unchecked"})
  public <T extends StripeObject> T request(ApiRequest apiRequest, Type typeToken)
      throws StripeException {

    RequestOptions mergedOptions = RequestOptions.merge(this.options, apiRequest.getOptions());

    if (RequestOptions.unsafeGetStripeVersionOverride(mergedOptions) != null) {
      apiRequest = apiRequest.addUsage("unsafe_stripe_version_override");
    }

    StripeRequest request = toStripeRequest(apiRequest, mergedOptions);
    TelemetryRecorder telemetry = new TelemetryRecorder(apiRequest.getUsage());
    StripeResponse response = telemetry.send(request, r -> httpClient.requestWithRetries(r));

    maybeEmitStripeNotice(response.headers());

    int responseCode = response.code();
    String responseBody = response.body();
    String requestId = response.requestId();

    if (responseCode < 200 || responseCode >= 300) {
      handleError(response, apiRequest.getApiMode(), telemetry);
    }

    T resource = null;
    try {
      resource = (T) ApiResource.deserializeStripeObject(responseBody, typeToken, this);
    } catch (JsonSyntaxException e) {
      ApiException invalidResponse =
          makeMalformedJsonError(responseBody, responseCode, requestId, e);
      telemetry.recordResponseFailure(response, invalidResponse);
      throw invalidResponse;
    }
    if (resource == null) {
      ApiException invalidResponse =
          makeMalformedJsonError(responseBody, responseCode, requestId, null);
      telemetry.recordResponseFailure(response, invalidResponse);
      throw invalidResponse;
    }
    telemetry.record(requestId, responseCode, null);

    if (resource instanceof StripeCollectionInterface<?>) {
      ((StripeCollectionInterface<?>) resource).setRequestOptions(apiRequest.getOptions());
      ((StripeCollectionInterface<?>) resource).setRequestParams(apiRequest.getParams());
    }

    if (resource instanceof com.stripe.model.v2.StripeCollection<?>) {
      ((com.stripe.model.v2.StripeCollection<?>) resource)
          .setRequestOptions(apiRequest.getOptions());
    }
    if (resource instanceof com.stripe.model.v2.StripeSearchResult<?>) {
      ((com.stripe.model.v2.StripeSearchResult<?>) resource)
          .setRequestParams(
              apiRequest.getParams() == null
                  ? new java.util.HashMap<>()
                  : new java.util.HashMap<>(apiRequest.getParams()));
    }

    resource.setLastResponse(response);

    return resource;
  }

  @Override
  public InputStream requestStream(ApiRequest apiRequest) throws StripeException {
    RequestOptions mergedOptions = RequestOptions.merge(this.options, apiRequest.getOptions());

    if (RequestOptions.unsafeGetStripeVersionOverride(mergedOptions) != null) {
      apiRequest = apiRequest.addUsage("unsafe_stripe_version_override");
    }

    StripeRequest request = toStripeRequest(apiRequest, mergedOptions);
    TelemetryRecorder telemetry = new TelemetryRecorder(apiRequest.getUsage());
    StripeResponseStream responseStream =
        telemetry.send(request, r -> httpClient.requestStreamWithRetries(r));

    maybeEmitStripeNotice(responseStream.headers());

    int responseCode = responseStream.code();

    if (responseCode < 200 || responseCode >= 300) {
      StripeResponse response;
      try {
        response = responseStream.unstream();
      } catch (IOException e) {
        telemetry.record(responseStream.requestId(), responseCode, classifyConnectionError(e));
        throw new ApiConnectionException(
            String.format(
                "IOException during API request to Stripe (%s): %s "
                    + "Please check your internet connection and try again. If this problem persists,"
                    + "you should check Stripe's service status at https://twitter.com/stripestatus,"
                    + " or let us know at support@stripe.com.",
                Stripe.getApiBase(), e.getMessage()),
            e);
      }
      handleError(response, apiRequest.getApiMode(), telemetry);
    }

    telemetry.record(responseStream.requestId(), responseCode, null);

    return responseStream.body();
  }

  @Override
  public StripeResponse rawRequest(RawApiRequest apiRequest) throws StripeException {
    RequestOptions mergedOptions = RequestOptions.merge(this.options, apiRequest.getOptions());

    if (RequestOptions.unsafeGetStripeVersionOverride(mergedOptions) != null) {
      apiRequest = apiRequest.addUsage("unsafe_stripe_version_override");
    }

    StripeRequest request = toRawStripeRequest(apiRequest, mergedOptions);

    Map<String, String> additionalHeaders = apiRequest.getOptions().getAdditionalHeaders();

    if (additionalHeaders != null) {
      for (Map.Entry<String, String> entry : additionalHeaders.entrySet()) {
        String key = entry.getKey();
        String value = entry.getValue();
        request = request.withAdditionalHeader(key, value);
      }
    }

    TelemetryRecorder telemetry = new TelemetryRecorder(apiRequest.getUsage());
    StripeResponse response = telemetry.send(request, r -> httpClient.requestWithRetries(r));

    int responseCode = response.code();

    if (responseCode < 200 || responseCode >= 300) {
      handleError(response, apiRequest.getApiMode(), telemetry);
    }

    telemetry.record(response.requestId(), responseCode, null);

    return response;
  }

  @Override
  @SuppressWarnings({"TypeParameterUnusedInFormals", "deprecation"})
  public <T extends StripeObject> T request(
      BaseAddress baseAddress,
      ApiResource.RequestMethod method,
      String path,
      Map<String, Object> params,
      Type typeToken,
      RequestOptions options,
      ApiMode apiMode)
      throws StripeException {
    return this.request(new ApiRequest(baseAddress, method, path, params, options), typeToken);
  }

  @Override
  @SuppressWarnings({"TypeParameterUnusedInFormals", "deprecation"})
  public InputStream requestStream(
      BaseAddress baseAddress,
      ApiResource.RequestMethod method,
      String path,
      Map<String, Object> params,
      RequestOptions options,
      ApiMode apiMode)
      throws StripeException {
    return this.requestStream(new ApiRequest(baseAddress, method, path, params, options));
  }

  private static void maybeEmitStripeNotice(HttpHeaders headers) {
    buildStripeNoticeMessage(headers, System::getenv).ifPresent(logger::warning);
  }

  static Optional<String> buildStripeNoticeMessage(
      HttpHeaders headers, Function<String, String> getEnv) {
    Optional<String> notice = headers.firstValue("Stripe-Notice");
    if (!notice.isPresent()) {
      return Optional.empty();
    }

    String aiAgent = HttpClient.detectAIAgent(getEnv);
    if (aiAgent.isEmpty() && "true".equalsIgnoreCase(getEnv.apply("STRIPE_SUPPRESS_NOTICES"))) {
      return Optional.empty();
    }

    return aiAgent.isEmpty()
        ? Optional.of(notice.get() + "\n" + STRIPE_NOTICE_SUPPRESSION_MESSAGE)
        : notice;
  }

  private static HttpClient buildDefaultHttpClient() {
    return new HttpURLConnectionClient();
  }

  private static ApiException makeMalformedJsonError(
      String responseBody, int responseCode, String requestId, Throwable e) {
    String details = e == null ? "none" : e.getMessage();
    return new InvalidResponseException(
        String.format(
            "Invalid response object from API: %s. (HTTP response code was %d). Additional details: %s.",
            responseBody, responseCode, details),
        requestId,
        null,
        responseCode,
        e);
  }

  private StripeError parseStripeError(
      String body, int code, String requestId, Class<? extends StripeError> klass)
      throws StripeException {
    StripeError ret;
    try {
      JsonObject jsonObject =
          ApiResource.GSON.fromJson(body, JsonObject.class).getAsJsonObject("error");
      ret = (StripeError) StripeObject.deserializeStripeObject(jsonObject, klass, this);
      if (ret != null) return ret;
    } catch (JsonSyntaxException e) {
      throw makeMalformedJsonError(body, code, requestId, e);
    }
    throw makeMalformedJsonError(body, code, requestId, null);
  }

  private void handleError(StripeResponse response, ApiMode apiMode, TelemetryRecorder telemetry)
      throws StripeException {
    try {
      handleError(response, apiMode);
    } catch (StripeException | RuntimeException e) {
      if (e instanceof StripeException) {
        telemetry.recordResponseFailure(response, (StripeException) e);
      } else {
        telemetry.record(
            response.requestId(),
            response.code(),
            RequestTelemetry.ClientRequestError.INVALID_RESPONSE);
      }
      throw e;
    }
  }

  private void handleError(StripeResponse response, ApiMode apiMode) throws StripeException {
    try {
      /*
      OAuth errors are JSON objects where `error` is a string. In
      contrast, in API errors, `error` is a hash with sub-keys. We use
      this property to distinguish between OAuth and API errors.
      */
      JsonObject responseBody = ApiResource.GSON.fromJson(response.body(), JsonObject.class);
      if (responseBody.has("error") && responseBody.get("error").isJsonPrimitive()) {
        JsonPrimitive error = responseBody.getAsJsonPrimitive("error");
        if (error.isString()) {
          handleOAuthError(response);
        }
      } else if (apiMode == ApiMode.V2) {
        handleV2ApiError(response);
      } else {
        handleV1ApiError(response);
      }
    } catch (JsonSyntaxException e) {
      throw makeMalformedJsonError(response.body(), response.code(), response.requestId(), e);
    }
  }

  private void handleV1ApiError(StripeResponse response) throws StripeException {
    throwStripeException(response, ApiMode.V1);
  }

  private void handleV2ApiError(StripeResponse response) throws StripeException {
    // First try to throw an exception based on the "type" field, if it exists and we
    // recognize it. Otherwise, we will fall back to throwing an exception based on status code.
    JsonObject body =
        ApiResource.GSON.fromJson(response.body(), JsonObject.class).getAsJsonObject("error");
    JsonElement typeElement = body == null ? null : body.get("type");
    String type = typeElement == null ? "<no_type>" : typeElement.getAsString();
    StripeException exception =
        StripeException.parseV2Exception(type, body, response.code(), response.requestId(), this);
    if (exception != null) {
      throw exception;
    }

    throwStripeException(response, ApiMode.V2);
  }

  private void throwStripeException(StripeResponse response, ApiMode apiMode)
      throws StripeException {
    StripeError error =
        parseStripeError(response.body(), response.code(), response.requestId(), StripeError.class);
    error.setLastResponse(response);
    StripeException exception = exceptionFromStatus(response.code(), response.requestId(), error);
    exception.setStripeError(error, apiMode);
    throw exception;
  }

  private StripeException exceptionFromStatus(int statusCode, String requestId, StripeError error) {
    switch (statusCode) {
      case 400:
      case 404:
        if ("idempotency_error".equals(error.getType())) {
          return new IdempotencyException(
              error.getMessage(), requestId, error.getCode(), statusCode);
        } else {
          return new InvalidRequestException(
              error.getMessage(), error.getParam(), requestId, error.getCode(), statusCode, null);
        }
      case 401:
        return new AuthenticationException(
            error.getMessage(), requestId, error.getCode(), statusCode);
      case 402:
        return new CardException(
            error.getMessage(),
            requestId,
            error.getCode(),
            error.getParam(),
            error.getDeclineCode(),
            error.getCharge(),
            statusCode,
            null);
      case 403:
        return new PermissionException(error.getMessage(), requestId, error.getCode(), statusCode);
      case 429:
        return new RateLimitException(
            error.getMessage(), error.getParam(), requestId, error.getCode(), statusCode, null);
      default:
        return new ApiException(error.getMessage(), requestId, error.getCode(), statusCode, null);
    }
  }

  private void handleOAuthError(StripeResponse response) throws StripeException {
    OAuthError error = null;
    StripeException exception = null;

    try {
      error = StripeObject.deserializeStripeObject(response.body(), OAuthError.class, this);
    } catch (JsonSyntaxException e) {
      throw makeMalformedJsonError(response.body(), response.code(), response.requestId(), e);
    }
    if (error == null) {
      throw makeMalformedJsonError(response.body(), response.code(), response.requestId(), null);
    }

    error.setLastResponse(response);

    String code = error.getError();
    String description = (error.getErrorDescription() != null) ? error.getErrorDescription() : code;

    switch (code) {
      case "invalid_client":
        exception =
            new InvalidClientException(
                code, description, response.requestId(), response.code(), null);
        break;
      case "invalid_grant":
        exception =
            new InvalidGrantException(
                code, description, response.requestId(), response.code(), null);
        break;
      case "invalid_request":
        exception =
            new com.stripe.exception.oauth.InvalidRequestException(
                code, description, response.requestId(), response.code(), null);
        break;
      case "invalid_scope":
        exception =
            new InvalidScopeException(
                code, description, response.requestId(), response.code(), null);
        break;
      case "unsupported_grant_type":
        exception =
            new UnsupportedGrantTypeException(
                code, description, response.requestId(), response.code(), null);
        break;
      case "unsupported_response_type":
        exception =
            new UnsupportedResponseTypeException(
                code, description, response.requestId(), response.code(), null);
        break;
      default:
        exception = new ApiException(code, response.requestId(), null, response.code(), null);
        break;
    }

    if (exception instanceof OAuthException) {
      ((OAuthException) exception).setOauthError(error);
    }

    throw exception;
  }

  @Override
  public void validateRequestOptions(RequestOptions options) {
    if ((options == null || options.getAuthenticator() == null)
        && this.options.getAuthenticator() == null) {
      throw new ApiKeyMissingException(
          "API key is not set. You can set the API key globally using Stripe.ApiKey, or by passing RequestOptions");
    }
  }

  /**
   * Asserts that a request path is origin-relative: that it begins with a single {@code "/"}.
   *
   * <p>The absolute URL is built by concatenating a base URL onto this path, and no base URL ends
   * in a slash. A path like {@code "@evil.example/v1/x"} or {@code ".evil.example/v1/x"} would
   * modify the resulting host and direct the request (including the API key) to a non-Stripe host.
   *
   * <p>Because some relative urls arrive from potentially untrusted sources (like webhook bodies),
   * we have to be a little defensive.
   *
   * <p>So, we require that a path starts with a leading slash. Deliberately not using {@link
   * java.net.URI} to parse -- it enforces RFC 2396 strictly and would reject paths containing
   * characters that callers have always been able to send.
   *
   * <p>We also reject {@code "."} and {@code ".."} segments, which an ID of {@code "."} or {@code
   * ".."} produces because {@link ApiResource#urlEncodeId} leaves dots alone. {@link
   * HttpURLConnectionClient} sends these segments literally, but a custom {@link HttpClient}, a
   * proxy, or a server may remove them, some after decoding {@code "%2E"}, so the request would
   * reach a different endpoint. An encoded slash ({@code "%2F"}) also counts as a separator for
   * this check, because a proxy that decodes the path before normalizing it (nginx's {@code
   * proxy_pass}, for example) turns it into a real one.
   */
  static void validatePath(String path) {
    if (path == null || !path.startsWith("/") || path.startsWith("//")) {
      throw new IllegalArgumentException(
          "Request path must begin with a single \"/\", got: " + path);
    }

    String pathOnly = path.split("[?#]", 2)[0];
    for (String segment : pathOnly.split("/|%2[fF]", -1)) {
      String decoded = segment.toLowerCase(Locale.ROOT).replace("%2e", ".");
      if (decoded.equals(".") || decoded.equals("..")) {
        // The message leaves out the query string, which can carry secrets such as a
        // client_secret.
        throw new IllegalArgumentException(
            "Request path may not contain a \".\" or \"..\" segment, got: " + pathOnly);
      }
    }
  }

  private String fullUrl(BaseApiRequest apiRequest) {
    BaseAddress baseAddress = apiRequest.getBaseAddress();
    RequestOptions options = apiRequest.getOptions();
    String relativeUrl = apiRequest.getPath();
    String baseUrl;
    switch (baseAddress) {
      case API:
        baseUrl = this.options.getApiBase();
        break;
      case CONNECT:
        baseUrl = this.options.getConnectBase();
        break;
      case FILES:
        baseUrl = this.options.getFilesBase();
        break;
      case METER_EVENTS:
        baseUrl = this.options.getMeterEventsBase();
        break;
      default:
        throw new IllegalArgumentException("Unknown base address " + baseAddress);
    }
    if (options != null && options.getBaseUrl() != null) {
      baseUrl = options.getBaseUrl();
    }
    validatePath(relativeUrl);
    return String.format("%s%s", baseUrl, relativeUrl);
  }
}
