// File generated from our OpenAPI spec
package com.stripe.service.v2.testhelpers.moneymanagement;

import com.stripe.exception.StripeException;
import com.stripe.model.v2.moneymanagement.InboundTransfer;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.ApiService;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.net.StripeResponseGetter;
import com.stripe.param.v2.testhelpers.moneymanagement.InboundTransferFailParams;

public final class InboundTransferService extends ApiService {
  public InboundTransferService(StripeResponseGetter responseGetter) {
    super(responseGetter);
  }

  /** Fails an InboundTransfer for testing purposes in a Sandbox environment. */
  public InboundTransfer fail(String id, InboundTransferFailParams params) throws StripeException {
    return fail(id, params, (RequestOptions) null);
  }
  /** Fails an InboundTransfer for testing purposes in a Sandbox environment. */
  public InboundTransfer fail(String id, RequestOptions options) throws StripeException {
    return fail(id, (InboundTransferFailParams) null, options);
  }
  /** Fails an InboundTransfer for testing purposes in a Sandbox environment. */
  public InboundTransfer fail(String id) throws StripeException {
    return fail(id, (InboundTransferFailParams) null, (RequestOptions) null);
  }
  /** Fails an InboundTransfer for testing purposes in a Sandbox environment. */
  public InboundTransfer fail(String id, InboundTransferFailParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v2/test_helpers/money_management/inbound_transfers/%s/fail",
            ApiResource.urlEncodeId(id));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, InboundTransfer.class);
  }
  /** Succeeds an InboundTransfer for testing purposes in a Sandbox environment. */
  public InboundTransfer succeed(String id) throws StripeException {
    return succeed(id, (RequestOptions) null);
  }
  /** Succeeds an InboundTransfer for testing purposes in a Sandbox environment. */
  public InboundTransfer succeed(String id, RequestOptions options) throws StripeException {
    String path =
        String.format(
            "/v2/test_helpers/money_management/inbound_transfers/%s/succeed",
            ApiResource.urlEncodeId(id));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, null, options);
    return this.request(request, InboundTransfer.class);
  }
}
