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
import com.stripe.model.v2.StripeCollection;
import com.stripe.model.v2.core.Event;
import com.stripe.util.Stopwatch;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import java.util.logging.Logger;

public class LiveStripeResponseGetter implements StripeResponseGetter {
  private static final Logger logger = Logger.getLogger("Stripe");
  private static final String STRIPE_NOTICE_SUPPRESSION_MESSAGE =
      "To suppress Stripe notices in test and sandbox environments, set the STRIPE_SUPPRESS_NOTICES environment variable to true.";

  private final HttpClient httpClient;
  private final StripeResponseGetterOptions options;

  private final RequestTelemetry requestTelemetry;
  private final LiveStripeResponseGetter baseGetter;
  private final Authenticator authenticatorOverride;

  @FunctionalInterface
  private interface RequestSendFunction<R> {
    R apply(StripeRequest request) throws StripeException;
  }

  private <T extends AbstractStripeResponse<?>> T sendWithTelemetry(
      StripeRequest request, List<String> usage, RequestSendFunction<T> send)
      throws StripeException {

    Stopwatch stopwatch = Stopwatch.startNew();

    T response = send.apply(request);

    stopwatch.stop();

    requestTelemetry.maybeEnqueueMetrics(response, stopwatch.getElapsed(), usage);

    return response;
  }

  /**
   * Initializes a new instance of the {@link LiveStripeResponseGetter} class with default
   * parameters.
   */
  public LiveStripeResponseGetter() {
    this(null);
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
    this.requestTelemetry = new RequestTelemetry();
    this.baseGetter = null;
    this.authenticatorOverride = null;
  }

  private LiveStripeResponseGetter(
      LiveStripeResponseGetter baseGetter, Authenticator authenticator) {
    this.options = baseGetter.options;
    this.httpClient = baseGetter.httpClient;
    this.requestTelemetry = baseGetter.requestTelemetry;
    this.baseGetter = baseGetter;
    this.authenticatorOverride = authenticator;
  }

  private RequestOptions mergeOptions(RequestOptions requestOptions) {
    RequestOptions merged = RequestOptions.merge(this.options, requestOptions);
    if (authenticatorOverride != null
        && (requestOptions == null || requestOptions.getAuthenticator() == null)) {
      return merged.toBuilderFullCopy().setAuthenticator(authenticatorOverride).build();
    }
    return merged;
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
  @SuppressWarnings("TypeParameterUnusedInFormals")
  public <T extends StripeObject> T request(ApiRequest apiRequest, Type typeToken)
      throws StripeException {
    return requestInternal(apiRequest, typeToken, UnaryOperator.identity());
  }

  @SuppressWarnings("TypeParameterUnusedInFormals")
  <T extends StripeObject> T requestWithResponseScope(
      ApiRequest apiRequest,
      Type typeToken,
      UnaryOperator<StripeResponseGetter> scopeResponseGetter)
      throws StripeException {
    return requestInternal(apiRequest, typeToken, scopeResponseGetter);
  }

  @SuppressWarnings({"TypeParameterUnusedInFormals", "unchecked"})
  private <T extends StripeObject> T requestInternal(
      ApiRequest apiRequest,
      Type typeToken,
      UnaryOperator<StripeResponseGetter> scopeResponseGetter)
      throws StripeException {
    RequestOptions mergedOptions = mergeOptions(apiRequest.getOptions());

    if (RequestOptions.unsafeGetStripeVersionOverride(mergedOptions) != null) {
      apiRequest = apiRequest.addUsage("unsafe_stripe_version_override");
    }

    StripeRequest request = toStripeRequest(apiRequest, mergedOptions);
    StripeResponse response =
        sendWithTelemetry(request, apiRequest.getUsage(), r -> httpClient.requestWithRetries(r));

    maybeEmitStripeNotice(response.headers());

    int responseCode = response.code();
    String responseBody = response.body();
    String requestId = response.requestId();

    if (responseCode < 200 || responseCode >= 300) {
      handleError(response, apiRequest.getApiMode());
    }

    // The credential override belongs to this request unless response processing opts in.
    LiveStripeResponseGetter responseDelegate = baseGetter == null ? this : baseGetter;
    T resource = null;
    try {
      resource =
          (T)
              ApiResource.deserializeStripeObject(
                  responseBody, typeToken, scopeResponseGetter.apply(responseDelegate));
    } catch (JsonSyntaxException e) {
      throw makeMalformedJsonError(responseBody, responseCode, requestId, e);
    }

    if (resource instanceof StripeCollectionInterface<?>) {
      ((StripeCollectionInterface<?>) resource).setRequestOptions(apiRequest.getOptions());
      ((StripeCollectionInterface<?>) resource).setRequestParams(apiRequest.getParams());
    }

    if (resource instanceof StripeCollection<?>) {
      ((StripeCollection<?>) resource).setRequestOptions(apiRequest.getOptions());
    }
    bindEventAuthenticator(
        resource, apiRequest.getOptions(), responseDelegate, scopeResponseGetter);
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

  private static void bindEventAuthenticator(
      StripeObject resource,
      RequestOptions requestOptions,
      LiveStripeResponseGetter responseDelegate,
      UnaryOperator<StripeResponseGetter> scopeResponseGetter) {
    if (requestOptions == null || requestOptions.getAuthenticator() == null) {
      return;
    }
    Authenticator authenticator = requestOptions.getAuthenticator();
    // Bind after deserialization has installed the scoped base getter on the collection and items.
    if (resource instanceof Event) {
      ((Event) resource)
          .setResponseGetter(
              scopeResponseGetter.apply(
                  new LiveStripeResponseGetter(responseDelegate, authenticator)));
    } else if (resource instanceof StripeCollection<?>) {
      StripeCollection<?> collection = (StripeCollection<?>) resource;
      StripeResponseGetter eventGetter = null;
      if (collection.getData() != null) {
        for (StripeObjectInterface item : collection.getData()) {
          if (item instanceof Event) {
            if (eventGetter == null) {
              eventGetter =
                  scopeResponseGetter.apply(
                      new LiveStripeResponseGetter(responseDelegate, authenticator));
            }
            ((Event) item).setResponseGetter(eventGetter);
          }
        }
      }
    }
  }

  @Override
  public InputStream requestStream(ApiRequest apiRequest) throws StripeException {
    RequestOptions mergedOptions = mergeOptions(apiRequest.getOptions());

    if (RequestOptions.unsafeGetStripeVersionOverride(mergedOptions) != null) {
      apiRequest = apiRequest.addUsage("unsafe_stripe_version_override");
    }

    StripeRequest request = toStripeRequest(apiRequest, mergedOptions);
    StripeResponseStream responseStream =
        sendWithTelemetry(
            request, apiRequest.getUsage(), r -> httpClient.requestStreamWithRetries(r));

    maybeEmitStripeNotice(responseStream.headers());

    int responseCode = responseStream.code();

    if (responseCode < 200 || responseCode >= 300) {
      StripeResponse response;
      try {
        response = responseStream.unstream();
      } catch (IOException e) {
        throw new ApiConnectionException(
            String.format(
                "IOException during API request to Stripe (%s): %s "
                    + "Please check your internet connection and try again. If this problem persists,"
                    + "you should check Stripe's service status at https://twitter.com/stripestatus,"
                    + " or let us know at support@stripe.com.",
                Stripe.getApiBase(), e.getMessage()),
            e);
      }
      handleError(response, apiRequest.getApiMode());
    }

    return responseStream.body();
  }

  @Override
  public StripeResponse rawRequest(RawApiRequest apiRequest) throws StripeException {
    RequestOptions mergedOptions = mergeOptions(apiRequest.getOptions());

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

    StripeResponse response =
        sendWithTelemetry(request, apiRequest.getUsage(), r -> httpClient.requestWithRetries(r));

    int responseCode = response.code();

    if (responseCode < 200 || responseCode >= 300) {
      handleError(response, apiRequest.getApiMode());
    }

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
      String responseBody, int responseCode, String requestId, Throwable e) throws ApiException {
    String details = e == null ? "none" : e.getMessage();
    throw new ApiException(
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
        && authenticatorOverride == null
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
