package com.stripe.net;

import com.stripe.exception.ApiException;

/** Thrown when the response body cannot be interpreted as a Stripe API response. */
final class InvalidResponseException extends ApiException {
  private static final long serialVersionUID = 1L;

  InvalidResponseException(
      String message, String requestId, String code, Integer statusCode, Throwable throwable) {
    super(message, requestId, code, statusCode, throwable);
  }
}
