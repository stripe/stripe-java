package com.stripe.net;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.withSettings;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.stripe.Stripe;
import com.stripe.exception.ApiConnectionException;
import com.stripe.exception.ApiException;
import com.stripe.exception.InvalidRequestException;
import com.stripe.exception.StripeException;
import com.stripe.model.Balance;
import com.stripe.model.v2.billing.MeterEvent;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class ClientRequestOutcomeTelemetryTest {
  private static final String REQUEST_ID = "req_example";

  private boolean originalTelemetry;
  private HttpClient httpClient;
  private LiveStripeResponseGetter getter;

  @BeforeEach
  public void setUp() {
    originalTelemetry = Stripe.enableTelemetry;
    Stripe.enableTelemetry = true;
    httpClient =
        Mockito.mock(
            HttpClient.class,
            withSettings().useConstructor().defaultAnswer(Mockito.CALLS_REAL_METHODS));
    httpClient.networkRetriesSleep = false;
    getter = new LiveStripeResponseGetter(httpClient);
    drainQueue();
  }

  @AfterEach
  public void tearDown() {
    drainQueue();
    Stripe.enableTelemetry = originalTelemetry;
  }

  private static void drainQueue() {
    RequestTelemetry telemetry = new RequestTelemetry();
    while (telemetry.pollPayload().isPresent()) {}
  }

  private static HttpHeaders headers(String requestId) {
    Map<String, List<String>> map = new HashMap<>();
    if (requestId != null) {
      map.put("Request-Id", Collections.singletonList(requestId));
    }
    return HttpHeaders.of(map);
  }

  private static ApiConnectionException timeout() {
    return new ApiConnectionException("timeout", new SocketTimeoutException("timed out"));
  }

  private static ApiConnectionException connectionError() {
    return new ApiConnectionException("closed", new ConnectException("refused"));
  }

  private ApiRequest apiRequest(int maxNetworkRetries, String... usage) {
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            "/v1/balance",
            null,
            RequestOptions.builder()
                .setApiKey("sk_test_123")
                .setMaxNetworkRetries(maxNetworkRetries)
                .build());
    for (String u : usage) {
      request = request.addUsage(u);
    }
    return request;
  }

  private Balance retrieveBalance() throws StripeException {
    return getter.request(apiRequest(0), Balance.class);
  }

  private JsonObject pollMetrics() {
    RequestTelemetry telemetry = new RequestTelemetry();
    String payload = telemetry.pollPayload().orElseThrow(AssertionError::new);
    assertFalse(telemetry.pollPayload().isPresent(), "expected exactly one metric");
    return JsonParser.parseString(payload)
        .getAsJsonObject()
        .get("last_request_metrics")
        .getAsJsonObject();
  }

  private static void assertCommonFields(JsonObject metrics) {
    assertDoesNotThrowUuid(metrics.get("request_metric_id").getAsString());
    assertTrue(metrics.get("request_duration_ms").getAsLong() >= 0);
    assertTrue(metrics.get("request_start_ms").getAsLong() > 0);
    assertTrue(metrics.get("retry_count").getAsInt() >= 0);
  }

  private static void assertDoesNotThrowUuid(String value) {
    assertEquals(4, UUID.fromString(value).version());
  }

  private static void assertKeys(JsonObject metrics, String... expected) {
    List<String> actual = new ArrayList<>(metrics.keySet());
    List<String> wanted = new ArrayList<>(Arrays.asList(expected));
    Collections.sort(actual);
    Collections.sort(wanted);
    assertEquals(wanted, actual);
  }

  @Test
  public void testSuccessWithRequestId() throws StripeException {
    Mockito.doReturn(new StripeResponse(200, headers(REQUEST_ID), "{}"))
        .when(httpClient)
        .request(Mockito.any());

    retrieveBalance();

    JsonObject metrics = pollMetrics();
    assertCommonFields(metrics);
    assertEquals(REQUEST_ID, metrics.get("request_id").getAsString());
    assertEquals(200, metrics.get("http_status").getAsInt());
    assertEquals(0, metrics.get("retry_count").getAsInt());
    assertKeys(
        metrics,
        "request_id",
        "http_status",
        "request_start_ms",
        "retry_count",
        "request_duration_ms",
        "request_metric_id");
  }

  @Test
  public void testSuccessWithoutRequestIdStillReportsAndIncludesUsage() throws StripeException {
    Mockito.doReturn(new StripeResponse(200, headers(null), "{}"))
        .when(httpClient)
        .request(Mockito.any());

    getter.request(apiRequest(0, "llama", "bufo"), Balance.class);

    JsonObject metrics = pollMetrics();
    assertCommonFields(metrics);
    assertFalse(metrics.has("request_id"));
    assertFalse(metrics.has("error"));
    assertEquals(200, metrics.get("http_status").getAsInt());
    assertEquals(2, metrics.get("usage").getAsJsonArray().size());
  }

  @Test
  public void testNullSuccessBodyIsInvalidResponse() throws StripeException {
    Mockito.doReturn(new StripeResponse(200, headers(null), "null"))
        .when(httpClient)
        .request(Mockito.any());

    assertThrows(ApiException.class, () -> getter.request(apiRequest(0), Balance.class));

    JsonObject metrics = pollMetrics();
    assertEquals("invalid_response", metrics.get("error").getAsString());
    assertEquals(200, metrics.get("http_status").getAsInt());
  }

  @Test
  public void testMetricIdsAreDistinct() {
    RequestTelemetry telemetry = new RequestTelemetry();
    for (int i = 0; i < 2; i++) {
      telemetry.maybeEnqueueMetrics(
          null, null, null, 1L, 0, java.time.Duration.ZERO, Collections.emptyList());
    }

    Set<String> ids = new HashSet<>();
    for (int i = 0; i < 2; i++) {
      JsonObject metrics =
          JsonParser.parseString(telemetry.pollPayload().get())
              .getAsJsonObject()
              .get("last_request_metrics")
              .getAsJsonObject();
      ids.add(metrics.get("request_metric_id").getAsString());
    }
    assertEquals(2, ids.size());
  }

  @Test
  public void testApiErrorWithRequestId() throws StripeException {
    Mockito.doReturn(
            new StripeResponse(
                400,
                headers(REQUEST_ID),
                "{\"error\":{\"type\":\"invalid_request_error\",\"message\":\"private\"}}"))
        .when(httpClient)
        .request(Mockito.any());

    assertThrows(InvalidRequestException.class, this::retrieveBalance);

    JsonObject metrics = pollMetrics();
    assertCommonFields(metrics);
    assertEquals("api_error", metrics.get("error").getAsString());
    assertEquals(400, metrics.get("http_status").getAsInt());
    assertEquals(REQUEST_ID, metrics.get("request_id").getAsString());
  }

  @Test
  public void testOAuthApiErrorWithoutRequestId() throws StripeException {
    Mockito.doReturn(
            new StripeResponse(
                400,
                headers(null),
                "{\"error\":\"invalid_grant\",\"error_description\":\"private\"}"))
        .when(httpClient)
        .request(Mockito.any());

    assertThrows(StripeException.class, this::retrieveBalance);

    JsonObject metrics = pollMetrics();
    assertEquals("api_error", metrics.get("error").getAsString());
    assertEquals(400, metrics.get("http_status").getAsInt());
    assertFalse(metrics.has("request_id"));
  }

  @Test
  public void testInvalidJsonErrorBodyIsInvalidResponse() throws StripeException {
    Mockito.doReturn(new StripeResponse(502, headers(null), "<html>private</html>"))
        .when(httpClient)
        .request(Mockito.any());

    assertThrows(ApiException.class, this::retrieveBalance);

    JsonObject metrics = pollMetrics();
    assertEquals("invalid_response", metrics.get("error").getAsString());
    assertEquals(502, metrics.get("http_status").getAsInt());
    assertFalse(metrics.toString().contains("private"));
  }

  @Test
  public void testInvalidJsonSuccessBodyIsInvalidResponse() throws StripeException {
    Mockito.doReturn(new StripeResponse(200, headers(REQUEST_ID), "invalid"))
        .when(httpClient)
        .request(Mockito.any());

    assertThrows(ApiException.class, this::retrieveBalance);

    JsonObject metrics = pollMetrics();
    assertEquals("invalid_response", metrics.get("error").getAsString());
    assertEquals(200, metrics.get("http_status").getAsInt());
    assertEquals(REQUEST_ID, metrics.get("request_id").getAsString());
  }

  @Test
  public void testTimeoutIsReportedWithoutStatusOrRequestId() throws StripeException {
    Mockito.doThrow(timeout()).when(httpClient).request(Mockito.any());

    assertThrows(ApiConnectionException.class, this::retrieveBalance);

    JsonObject metrics = pollMetrics();
    assertCommonFields(metrics);
    assertEquals("timeout", metrics.get("error").getAsString());
    assertFalse(metrics.has("http_status"));
    assertFalse(metrics.has("request_id"));
  }

  @Test
  public void testConnectionErrorIsReportedWithoutStatusOrRequestId() throws StripeException {
    Mockito.doThrow(connectionError()).when(httpClient).request(Mockito.any());

    assertThrows(ApiConnectionException.class, this::retrieveBalance);

    JsonObject metrics = pollMetrics();
    assertEquals("connection_error", metrics.get("error").getAsString());
    assertFalse(metrics.has("http_status"));
    assertFalse(metrics.has("request_id"));
  }

  @Test
  public void testOnlyTerminalOutcomeIsRecordedWhenRetriesAreExhausted() throws StripeException {
    Mockito.doThrow(timeout(), timeout(), connectionError())
        .when(httpClient)
        .request(Mockito.any());

    assertThrows(ApiConnectionException.class, () -> getter.request(apiRequest(2), Balance.class));

    JsonObject metrics = pollMetrics();
    assertEquals("connection_error", metrics.get("error").getAsString());
    assertEquals(2, metrics.get("retry_count").getAsInt());
  }

  @Test
  public void testOnlyTerminalOutcomeIsRecordedWhenRetryRecovers() throws StripeException {
    Mockito.doThrow(timeout())
        .doReturn(new StripeResponse(200, headers(REQUEST_ID), "{}"))
        .when(httpClient)
        .request(Mockito.any());

    getter.request(apiRequest(1), Balance.class);

    JsonObject metrics = pollMetrics();
    assertFalse(metrics.has("error"));
    assertEquals(200, metrics.get("http_status").getAsInt());
    assertEquals(1, metrics.get("retry_count").getAsInt());
  }

  @Test
  public void testRuntimeExceptionFromHttpClientIsRecordedAndRethrown() throws StripeException {
    IllegalStateException failure = new IllegalStateException("boom");
    Mockito.doThrow(failure).when(httpClient).request(Mockito.any());

    assertEquals(failure, assertThrows(IllegalStateException.class, this::retrieveBalance));

    assertEquals("connection_error", pollMetrics().get("error").getAsString());
  }

  @Test
  public void testRetryCountIsKeptWhenRetryThrowsUnexpectedException() throws StripeException {
    Mockito.doThrow(timeout(), new IllegalStateException("boom"))
        .when(httpClient)
        .request(Mockito.any());

    assertThrows(IllegalStateException.class, () -> getter.request(apiRequest(2), Balance.class));

    assertEquals(1, pollMetrics().get("retry_count").getAsInt());
  }

  @Test
  public void testRetryCountIsClearedAfterRequest() throws StripeException {
    Mockito.doThrow(timeout())
        .doReturn(new StripeResponse(200, headers(REQUEST_ID), "{}"))
        .when(httpClient)
        .request(Mockito.any());

    getter.request(apiRequest(1), Balance.class);

    assertEquals(0, HttpClient.lastRetryCount());
  }

  @Test
  public void testRetryCountIsClearedAfterFailedRequest() throws StripeException {
    Mockito.doThrow(timeout()).when(httpClient).request(Mockito.any());

    assertThrows(ApiConnectionException.class, () -> getter.request(apiRequest(1), Balance.class));

    assertEquals(0, HttpClient.lastRetryCount());
  }

  @Test
  public void testNonSyntaxDeserializationFailureIsInvalidResponse() throws StripeException {
    Mockito.doReturn(new StripeResponse(200, headers(REQUEST_ID), "{\"created\": 123}"))
        .when(httpClient)
        .request(Mockito.any());

    assertThrows(JsonParseException.class, () -> getter.request(apiRequest(0), MeterEvent.class));

    JsonObject metrics = pollMetrics();
    assertEquals("invalid_response", metrics.get("error").getAsString());
    assertEquals(200, metrics.get("http_status").getAsInt());
    assertEquals(REQUEST_ID, metrics.get("request_id").getAsString());
  }

  @Test
  public void testUnsupportedOperationIsNotRecorded() throws StripeException {
    Mockito.doThrow(new UnsupportedOperationException("nope"))
        .when(httpClient)
        .request(Mockito.any());

    assertThrows(UnsupportedOperationException.class, this::retrieveBalance);

    assertFalse(new RequestTelemetry().pollPayload().isPresent());
  }

  @Test
  public void testStreamingSuccessWithoutRequestId() throws StripeException {
    InputStream body = new ByteArrayInputStream("data".getBytes(StandardCharsets.UTF_8));
    Mockito.doReturn(new StripeResponseStream(200, headers(null), body))
        .when(httpClient)
        .requestStream(Mockito.any());

    getter.requestStream(apiRequest(0));

    JsonObject metrics = pollMetrics();
    assertCommonFields(metrics);
    assertEquals(200, metrics.get("http_status").getAsInt());
    assertFalse(metrics.has("error"));
    assertFalse(metrics.has("request_id"));
  }

  @Test
  public void testStreamingApiError() throws StripeException {
    InputStream body =
        new ByteArrayInputStream(
            "{\"error\":{\"type\":\"invalid_request_error\"}}".getBytes(StandardCharsets.UTF_8));
    Mockito.doReturn(new StripeResponseStream(400, headers(REQUEST_ID), body))
        .when(httpClient)
        .requestStream(Mockito.any());

    assertThrows(InvalidRequestException.class, () -> getter.requestStream(apiRequest(0)));

    JsonObject metrics = pollMetrics();
    assertEquals("api_error", metrics.get("error").getAsString());
    assertEquals(400, metrics.get("http_status").getAsInt());
  }

  @Test
  public void testStreamingErrorBodyReadFailureIsClassified() throws StripeException {
    for (Map.Entry<IOException, String> entry :
        Arrays.asList(
            new java.util.AbstractMap.SimpleEntry<IOException, String>(
                new SocketTimeoutException("slow"), "timeout"),
            new java.util.AbstractMap.SimpleEntry<IOException, String>(
                new IOException("reset"), "connection_error"))) {
      InputStream body =
          new InputStream() {
            @Override
            public int read() throws IOException {
              throw entry.getKey();
            }
          };
      Mockito.doReturn(new StripeResponseStream(500, headers(null), body))
          .when(httpClient)
          .requestStream(Mockito.any());

      assertThrows(ApiConnectionException.class, () -> getter.requestStream(apiRequest(0)));

      JsonObject metrics = pollMetrics();
      assertEquals(entry.getValue(), metrics.get("error").getAsString());
      assertEquals(500, metrics.get("http_status").getAsInt());
    }
  }

  @Test
  public void testRawRequestOutcomes() throws StripeException {
    RawApiRequest rawRequest =
        new RawApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            "/v1/balance",
            null,
            RawRequestOptions.builder().setApiKey("sk_test_123").build());
    Mockito.doReturn(new StripeResponse(200, headers(REQUEST_ID), "{}"))
        .when(httpClient)
        .request(Mockito.any());

    getter.rawRequest(rawRequest);

    JsonObject metrics = pollMetrics();
    assertEquals(200, metrics.get("http_status").getAsInt());
    assertEquals(REQUEST_ID, metrics.get("request_id").getAsString());
  }

  @Test
  public void testNothingIsRecordedWhenTelemetryIsDisabled() throws StripeException {
    Stripe.enableTelemetry = false;
    Mockito.doThrow(timeout()).when(httpClient).request(Mockito.any());

    assertThrows(ApiConnectionException.class, this::retrieveBalance);

    Stripe.enableTelemetry = true;
    assertFalse(new RequestTelemetry().pollPayload().isPresent());
  }

  @Test
  public void testBufferFullDropsNewMetrics() {
    RequestTelemetry telemetry = new RequestTelemetry();
    for (int i = 0; i < 150; i++) {
      telemetry.maybeEnqueueMetrics(
          null, 200, null, 1L, 0, java.time.Duration.ZERO, Collections.emptyList());
    }

    int count = 0;
    while (telemetry.pollPayload().isPresent()) {
      count++;
    }
    assertEquals(100, count);
  }
}
