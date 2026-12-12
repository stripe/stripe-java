// File generated from our OpenAPI spec
package com.stripe.exception;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.stripe.model.StripeError;
import com.stripe.model.StripeObject;
import com.stripe.net.StripeResponseGetter;
import lombok.Getter;

/**
 * Returned when a contract cannot be modified because the test clock its customer is attached to is
 * advancing. Retry once the clock reports that it is no longer advancing.
 */
public final class CannotProceedException extends ApiException {
  private static final long serialVersionUID = 2L;
  @Getter String reason;
  /** The test clock that is advancing. */
  @Getter String testClock;

  private CannotProceedException(
      String message,
      String requestId,
      String code,
      Integer statusCode,
      Throwable e,
      String reason,
      String testClock) {
    super(message, requestId, code, statusCode, e);
    this.reason = reason;
    this.testClock = testClock;
  }

  static CannotProceedException parse(
      JsonObject body, int statusCode, String requestId, StripeResponseGetter responseGetter) {
    CannotProceedException.CannotProceedError error =
        StripeObject.deserializeStripeObject(
            body, CannotProceedException.CannotProceedError.class, responseGetter);
    CannotProceedException exception =
        new CannotProceedException(
            error.getMessage(),
            requestId,
            error.getCode(),
            statusCode,
            null,
            error.getReason(),
            error.getTestClock());
    exception.setStripeError(error);
    return exception;
  }

  public static class CannotProceedError extends StripeError {
    @Getter
    @SerializedName("reason")
    String reason;
    /** The test clock that is advancing. */
    @Getter
    @SerializedName("test_clock")
    String testClock;
  }
}
