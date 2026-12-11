package com.stripe.net;

import com.stripe.exception.StripeException;
import com.stripe.util.Stopwatch;
import java.net.SocketTimeoutException;
import java.util.List;

/**
 * Tracks a single API request so that its terminal outcome can be reported to telemetry exactly
 * once, whether it succeeded or failed.
 */
final class TelemetryRecorder {
  @FunctionalInterface
  interface RequestSendFunction<R> {
    R apply(StripeRequest request) throws StripeException;
  }

  private final RequestTelemetry requestTelemetry;
  private final List<String> usage;
  private final long requestStartMs = System.currentTimeMillis();
  private final Stopwatch stopwatch = Stopwatch.startNew();
  private int retryCount;

  TelemetryRecorder(RequestTelemetry requestTelemetry, List<String> usage) {
    this.requestTelemetry = requestTelemetry;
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
    } finally {
      HttpClient.clearLastRetryCount();
    }
  }

  void record(String requestId, Integer httpStatus, RequestTelemetry.ClientRequestError error) {
    try {
      requestTelemetry.maybeEnqueueMetrics(
          requestId, httpStatus, error, requestStartMs, retryCount, stopwatch.getElapsed(), usage);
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

  static RequestTelemetry.ClientRequestError classifyConnectionError(Throwable cause) {
    return cause instanceof SocketTimeoutException
        ? RequestTelemetry.ClientRequestError.TIMEOUT
        : RequestTelemetry.ClientRequestError.CONNECTION_ERROR;
  }
}
