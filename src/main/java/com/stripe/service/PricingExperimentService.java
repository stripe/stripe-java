// File generated from our OpenAPI spec
package com.stripe.service;

import com.stripe.exception.StripeException;
import com.stripe.model.PricingExperiment;
import com.stripe.model.PricingExperimentAssignment;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.ApiService;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.net.StripeResponseGetter;
import com.stripe.param.PricingExperimentResolveParams;
import com.stripe.param.PricingExperimentRetrieveParams;

public final class PricingExperimentService extends ApiService {
  public PricingExperimentService(StripeResponseGetter responseGetter) {
    super(responseGetter);
  }

  /** Retrieves a pricing experiment, including its status, end time, and variants. */
  public PricingExperiment retrieve(String id, PricingExperimentRetrieveParams params)
      throws StripeException {
    return retrieve(id, params, (RequestOptions) null);
  }
  /** Retrieves a pricing experiment, including its status, end time, and variants. */
  public PricingExperiment retrieve(String id, RequestOptions options) throws StripeException {
    return retrieve(id, (PricingExperimentRetrieveParams) null, options);
  }
  /** Retrieves a pricing experiment, including its status, end time, and variants. */
  public PricingExperiment retrieve(String id) throws StripeException {
    return retrieve(id, (PricingExperimentRetrieveParams) null, (RequestOptions) null);
  }
  /** Retrieves a pricing experiment, including its status, end time, and variants. */
  public PricingExperiment retrieve(
      String id, PricingExperimentRetrieveParams params, RequestOptions options)
      throws StripeException {
    String path = String.format("/v1/pricing_experiments/%s", ApiResource.urlEncodeId(id));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, PricingExperiment.class);
  }
  /**
   * Resolves a visitor’s assignment for a pricing experiment and returns the Price to show. The
   * first qualified resolution records the visitor’s exposure, and repeat calls with the same
   * visitor return the same assignment until the experiment ends.
   */
  public PricingExperimentAssignment resolve(String id, PricingExperimentResolveParams params)
      throws StripeException {
    return resolve(id, params, (RequestOptions) null);
  }
  /**
   * Resolves a visitor’s assignment for a pricing experiment and returns the Price to show. The
   * first qualified resolution records the visitor’s exposure, and repeat calls with the same
   * visitor return the same assignment until the experiment ends.
   */
  public PricingExperimentAssignment resolve(
      String id, PricingExperimentResolveParams params, RequestOptions options)
      throws StripeException {
    String path = String.format("/v1/pricing_experiments/%s/resolve", ApiResource.urlEncodeId(id));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, PricingExperimentAssignment.class);
  }
}
