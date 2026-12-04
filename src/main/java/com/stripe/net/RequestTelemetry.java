package com.stripe.net;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.stripe.Stripe;
import java.time.Duration;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import lombok.Data;

/** Helper class used by {@link LiveStripeResponseGetter} to manage request telemetry. */
class RequestTelemetry {
  /** The name of the header used to send request telemetry in requests. */
  public static final String HEADER_NAME = "X-Stripe-Client-Telemetry";

  private static final int MAX_REQUEST_METRICS_QUEUE_SIZE = 100;

  private static final Gson gson = new Gson();

  private static ConcurrentLinkedQueue<RequestMetrics> prevRequestMetrics =
      new ConcurrentLinkedQueue<RequestMetrics>();

  /**
   * Returns an {@link Optional} containing the value of the {@code X-Stripe-Telemetry} header to
   * add to the request. If the header is already present in the request, or if there is available
   * metrics, or if telemetry is disabled, then the returned {@code Optional} is empty.
   *
   * @param headers the request headers
   * @deprecated Use {$ling {@link #pollPayload()} instead.
   */
  @Deprecated
  public Optional<String> getHeaderValue(HttpHeaders headers) {
    if (headers.firstValue(HEADER_NAME).isPresent()) {
      return Optional.empty();
    }

    return this.pollPayload();
  }

  public Optional<String> pollPayload() {
    RequestMetrics requestMetrics = prevRequestMetrics.poll();
    if (requestMetrics == null) {
      return Optional.empty();
    }

    if (!Stripe.enableTelemetry) {
      return Optional.empty();
    }

    ClientTelemetryPayload payload = new ClientTelemetryPayload(requestMetrics);
    return Optional.of(gson.toJson(payload));
  }

  /**
   * If telemetry is enabled and the queue is not full, then enqueue a new metrics item; otherwise,
   * do nothing. Telemetry must never change the result of the API request, so any failure to build
   * the metrics item is swallowed.
   *
   * @param requestId the request ID returned by Stripe, if any
   * @param httpStatus the HTTP status code of the response, if one was received
   * @param error the terminal client-side error classification, or {@code null} on success
   * @param requestStartMs the request start time, in milliseconds since the epoch
   * @param retryCount the number of times the request was retried
   * @param duration the request duration
   * @param usage a list of tracked features used by the corresponding request
   */
  public void maybeEnqueueMetrics(
      String requestId,
      Integer httpStatus,
      ClientRequestError error,
      long requestStartMs,
      int retryCount,
      Duration duration,
      List<String> usage) {
    if (!Stripe.enableTelemetry) {
      return;
    }

    if (prevRequestMetrics.size() >= MAX_REQUEST_METRICS_QUEUE_SIZE) {
      return;
    }

    String requestMetricId;
    try {
      requestMetricId = UUID.randomUUID().toString();
    } catch (RuntimeException e) {
      return;
    }

    if (requestId != null && requestId.isEmpty()) {
      requestId = null;
    }

    if (usage != null && usage.isEmpty()) {
      usage = null;
    }

    prevRequestMetrics.add(
        new RequestMetrics(
            requestId,
            httpStatus,
            error,
            requestStartMs,
            retryCount,
            duration.toMillis(),
            requestMetricId,
            usage));
  }

  /** The terminal client-side outcome of a request that did not succeed. */
  enum ClientRequestError {
    @SerializedName("timeout")
    TIMEOUT,
    @SerializedName("connection_error")
    CONNECTION_ERROR,
    @SerializedName("invalid_response")
    INVALID_RESPONSE,
    @SerializedName("api_error")
    API_ERROR
  }

  @Data
  private static class ClientTelemetryPayload {
    @SerializedName("last_request_metrics")
    private final RequestMetrics lastRequestMetrics;
  }

  @Data
  private static class RequestMetrics {
    @SerializedName("request_id")
    private final String requestId;

    @SerializedName("http_status")
    private final Integer httpStatus;

    @SerializedName("error")
    private final ClientRequestError error;

    @SerializedName("request_start_ms")
    private final long requestStartMs;

    @SerializedName("retry_count")
    private final int retryCount;

    @SerializedName("request_duration_ms")
    private final long requestDurationMs;

    @SerializedName("request_metric_id")
    private final String requestMetricId;

    @SerializedName("usage")
    private final List<String> usage;
  }
}
