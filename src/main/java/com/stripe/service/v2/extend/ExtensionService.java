// File generated from our OpenAPI spec
package com.stripe.service.v2.extend;

import com.google.gson.reflect.TypeToken;
import com.stripe.exception.StripeException;
import com.stripe.model.v2.StripeCollection;
import com.stripe.model.v2.extend.Extension;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.ApiService;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.net.StripeResponseGetter;
import com.stripe.param.v2.extend.ExtensionListParams;

public final class ExtensionService extends ApiService {
  public ExtensionService(StripeResponseGetter responseGetter) {
    super(responseGetter);
  }

  /** List Extensions visible to the target account. Optionally filter by interface. */
  public StripeCollection<Extension> list(ExtensionListParams params) throws StripeException {
    return list(params, (RequestOptions) null);
  }
  /** List Extensions visible to the target account. Optionally filter by interface. */
  public StripeCollection<Extension> list(RequestOptions options) throws StripeException {
    return list((ExtensionListParams) null, options);
  }
  /** List Extensions visible to the target account. Optionally filter by interface. */
  public StripeCollection<Extension> list() throws StripeException {
    return list((ExtensionListParams) null, (RequestOptions) null);
  }
  /** List Extensions visible to the target account. Optionally filter by interface. */
  public StripeCollection<Extension> list(ExtensionListParams params, RequestOptions options)
      throws StripeException {
    String path = "/v2/extend/extensions";
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, new TypeToken<StripeCollection<Extension>>() {}.getType());
  }
  /** Retrieve the current details of an Extension visible to the target account. */
  public Extension retrieve(String extensionId) throws StripeException {
    return retrieve(extensionId, (RequestOptions) null);
  }
  /** Retrieve the current details of an Extension visible to the target account. */
  public Extension retrieve(String extensionId, RequestOptions options) throws StripeException {
    String path = String.format("/v2/extend/extensions/%s", ApiResource.urlEncodeId(extensionId));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, null, options);
    return this.request(request, Extension.class);
  }

  public com.stripe.service.v2.extend.extensions.VersionService versions() {
    return new com.stripe.service.v2.extend.extensions.VersionService(this.getResponseGetter());
  }
}
