// File generated from our OpenAPI spec
package com.stripe.service.v2.core.accounts;

import com.stripe.exception.RateLimitException;
import com.stripe.exception.StripeException;
import com.stripe.model.v2.core.AccountMerge;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.ApiService;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.net.StripeResponseGetter;
import com.stripe.param.v2.core.accounts.MergeCreateParams;

public final class MergeService extends ApiService {
  public MergeService(StripeResponseGetter responseGetter) {
    super(responseGetter);
  }

  /**
   * Submits a request to merge a source resource onto a target Account. The merge runs
   * asynchronously. To resubmit a failed merge, call this endpoint again with the same source and
   * target. Returns the Account Merge object, not the merged Account. The response includes any
   * merge errors Stripe found during submission. If the merge is {@code pending}, later validation
   * can add errors to the object.
   */
  public AccountMerge create(String accountId, MergeCreateParams params)
      throws StripeException, RateLimitException {
    return create(accountId, params, (RequestOptions) null);
  }
  /**
   * Submits a request to merge a source resource onto a target Account. The merge runs
   * asynchronously. To resubmit a failed merge, call this endpoint again with the same source and
   * target. Returns the Account Merge object, not the merged Account. The response includes any
   * merge errors Stripe found during submission. If the merge is {@code pending}, later validation
   * can add errors to the object.
   */
  public AccountMerge create(String accountId, MergeCreateParams params, RequestOptions options)
      throws StripeException, RateLimitException {
    String path = String.format("/v2/core/accounts/%s/merges", ApiResource.urlEncodeId(accountId));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, AccountMerge.class);
  }
  /**
   * Retrieves an Account Merge associated with an Account. Returns the Account Merge object with
   * its current status and any recorded errors. Retrieving the merge doesn’t recompute its errors.
   */
  public AccountMerge retrieve(String accountId, String id)
      throws StripeException, RateLimitException {
    return retrieve(accountId, id, (RequestOptions) null);
  }
  /**
   * Retrieves an Account Merge associated with an Account. Returns the Account Merge object with
   * its current status and any recorded errors. Retrieving the merge doesn’t recompute its errors.
   */
  public AccountMerge retrieve(String accountId, String id, RequestOptions options)
      throws StripeException, RateLimitException {
    String path =
        String.format(
            "/v2/core/accounts/%s/merges/%s",
            ApiResource.urlEncodeId(accountId), ApiResource.urlEncodeId(id));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, null, options);
    return this.request(request, AccountMerge.class);
  }
}
