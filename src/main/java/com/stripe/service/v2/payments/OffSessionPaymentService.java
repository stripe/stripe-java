// File generated from our OpenAPI spec
package com.stripe.service.v2.payments;

import com.google.gson.reflect.TypeToken;
import com.stripe.exception.StripeException;
import com.stripe.model.v2.StripeCollection;
import com.stripe.model.v2.payments.OffSessionPayment;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.ApiService;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.net.StripeResponseGetter;
import com.stripe.param.v2.payments.OffSessionPaymentCreateParams;
import com.stripe.param.v2.payments.OffSessionPaymentListParams;
import com.stripe.param.v2.payments.OffSessionPaymentUpdateParams;

public final class OffSessionPaymentService extends ApiService {
  public OffSessionPaymentService(StripeResponseGetter responseGetter) {
    super(responseGetter);
  }

  /** Returns a list of OffSessionPayments matching a filter. */
  public StripeCollection<OffSessionPayment> list(OffSessionPaymentListParams params)
      throws StripeException {
    return list(params, (RequestOptions) null);
  }
  /** Returns a list of OffSessionPayments matching a filter. */
  public StripeCollection<OffSessionPayment> list(RequestOptions options) throws StripeException {
    return list((OffSessionPaymentListParams) null, options);
  }
  /** Returns a list of OffSessionPayments matching a filter. */
  public StripeCollection<OffSessionPayment> list() throws StripeException {
    return list((OffSessionPaymentListParams) null, (RequestOptions) null);
  }
  /** Returns a list of OffSessionPayments matching a filter. */
  public StripeCollection<OffSessionPayment> list(
      OffSessionPaymentListParams params, RequestOptions options) throws StripeException {
    String path = "/v2/payments/off_session_payments";
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, new TypeToken<StripeCollection<OffSessionPayment>>() {}.getType());
  }
  /** Creates an OffSessionPayment object. */
  public OffSessionPayment create(OffSessionPaymentCreateParams params) throws StripeException {
    return create(params, (RequestOptions) null);
  }
  /** Creates an OffSessionPayment object. */
  public OffSessionPayment create(OffSessionPaymentCreateParams params, RequestOptions options)
      throws StripeException {
    String path = "/v2/payments/off_session_payments";
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, OffSessionPayment.class);
  }
  /** Retrieves the details of an OffSessionPayment that has previously been created. */
  public OffSessionPayment retrieve(String id) throws StripeException {
    return retrieve(id, (RequestOptions) null);
  }
  /** Retrieves the details of an OffSessionPayment that has previously been created. */
  public OffSessionPayment retrieve(String id, RequestOptions options) throws StripeException {
    String path =
        String.format("/v2/payments/off_session_payments/%s", ApiResource.urlEncodeId(id));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, null, options);
    return this.request(request, OffSessionPayment.class);
  }
  /** Updates the metadata and description of an OffSessionPayment in any status. */
  public OffSessionPayment update(String id, OffSessionPaymentUpdateParams params)
      throws StripeException {
    return update(id, params, (RequestOptions) null);
  }
  /** Updates the metadata and description of an OffSessionPayment in any status. */
  public OffSessionPayment update(String id, RequestOptions options) throws StripeException {
    return update(id, (OffSessionPaymentUpdateParams) null, options);
  }
  /** Updates the metadata and description of an OffSessionPayment in any status. */
  public OffSessionPayment update(String id) throws StripeException {
    return update(id, (OffSessionPaymentUpdateParams) null, (RequestOptions) null);
  }
  /** Updates the metadata and description of an OffSessionPayment in any status. */
  public OffSessionPayment update(
      String id, OffSessionPaymentUpdateParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v2/payments/off_session_payments/%s", ApiResource.urlEncodeId(id));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, OffSessionPayment.class);
  }
  /**
   * Cancels an OffSessionPayment in {@code pending_initial_attempt}, {@code pending_retry}, or
   * {@code paused} status.
   */
  public OffSessionPayment cancel(String id) throws StripeException {
    return cancel(id, (RequestOptions) null);
  }
  /**
   * Cancels an OffSessionPayment in {@code pending_initial_attempt}, {@code pending_retry}, or
   * {@code paused} status.
   */
  public OffSessionPayment cancel(String id, RequestOptions options) throws StripeException {
    String path =
        String.format("/v2/payments/off_session_payments/%s/cancel", ApiResource.urlEncodeId(id));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, null, options);
    return this.request(request, OffSessionPayment.class);
  }
  /** Pauses an OffSessionPayment that has previously been created. */
  public OffSessionPayment pause(String id) throws StripeException {
    return pause(id, (RequestOptions) null);
  }
  /** Pauses an OffSessionPayment that has previously been created. */
  public OffSessionPayment pause(String id, RequestOptions options) throws StripeException {
    String path =
        String.format("/v2/payments/off_session_payments/%s/pause", ApiResource.urlEncodeId(id));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, null, options);
    return this.request(request, OffSessionPayment.class);
  }
  /** Resumes an OffSessionPayment that has previously been paused. */
  public OffSessionPayment resume(String id) throws StripeException {
    return resume(id, (RequestOptions) null);
  }
  /** Resumes an OffSessionPayment that has previously been paused. */
  public OffSessionPayment resume(String id, RequestOptions options) throws StripeException {
    String path =
        String.format("/v2/payments/off_session_payments/%s/resume", ApiResource.urlEncodeId(id));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, null, options);
    return this.request(request, OffSessionPayment.class);
  }
}
