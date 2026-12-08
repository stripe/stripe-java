// File generated from our OpenAPI spec
package com.stripe.service.v2.core.vault;

import com.google.gson.reflect.TypeToken;
import com.stripe.exception.StripeException;
import com.stripe.model.v2.DeletedObject;
import com.stripe.model.v2.StripeCollection;
import com.stripe.model.v2.core.vault.OutboundRoute;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.ApiService;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.net.StripeResponseGetter;
import com.stripe.param.v2.core.vault.OutboundRouteCreateParams;
import com.stripe.param.v2.core.vault.OutboundRouteListParams;
import com.stripe.param.v2.core.vault.OutboundRouteUpdateParams;

public final class OutboundRouteService extends ApiService {
  public OutboundRouteService(StripeResponseGetter responseGetter) {
    super(responseGetter);
  }

  /** Lists a page of the account's outbound routes. */
  public StripeCollection<OutboundRoute> list(OutboundRouteListParams params)
      throws StripeException {
    return list(params, (RequestOptions) null);
  }
  /** Lists a page of the account's outbound routes. */
  public StripeCollection<OutboundRoute> list(RequestOptions options) throws StripeException {
    return list((OutboundRouteListParams) null, options);
  }
  /** Lists a page of the account's outbound routes. */
  public StripeCollection<OutboundRoute> list() throws StripeException {
    return list((OutboundRouteListParams) null, (RequestOptions) null);
  }
  /** Lists a page of the account's outbound routes. */
  public StripeCollection<OutboundRoute> list(
      OutboundRouteListParams params, RequestOptions options) throws StripeException {
    String path = "/v2/core/vault/outbound_routes";
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, new TypeToken<StripeCollection<OutboundRoute>>() {}.getType());
  }
  /** Creates an outbound route. */
  public OutboundRoute create(OutboundRouteCreateParams params) throws StripeException {
    return create(params, (RequestOptions) null);
  }
  /** Creates an outbound route. */
  public OutboundRoute create(OutboundRouteCreateParams params, RequestOptions options)
      throws StripeException {
    String path = "/v2/core/vault/outbound_routes";
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, OutboundRoute.class);
  }
  /** Deletes an outbound route. */
  public DeletedObject delete(String id) throws StripeException {
    return delete(id, (RequestOptions) null);
  }
  /** Deletes an outbound route. */
  public DeletedObject delete(String id, RequestOptions options) throws StripeException {
    String path = String.format("/v2/core/vault/outbound_routes/%s", ApiResource.urlEncodeId(id));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.DELETE, path, null, options);
    return this.request(request, DeletedObject.class);
  }
  /** Retrieves an outbound route by its resource ID. */
  public OutboundRoute retrieve(String id) throws StripeException {
    return retrieve(id, (RequestOptions) null);
  }
  /** Retrieves an outbound route by its resource ID. */
  public OutboundRoute retrieve(String id, RequestOptions options) throws StripeException {
    String path = String.format("/v2/core/vault/outbound_routes/%s", ApiResource.urlEncodeId(id));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, null, options);
    return this.request(request, OutboundRoute.class);
  }
  /** Updates an outbound route. Omitted fields remain unchanged. */
  public OutboundRoute update(String id, OutboundRouteUpdateParams params) throws StripeException {
    return update(id, params, (RequestOptions) null);
  }
  /** Updates an outbound route. Omitted fields remain unchanged. */
  public OutboundRoute update(String id, RequestOptions options) throws StripeException {
    return update(id, (OutboundRouteUpdateParams) null, options);
  }
  /** Updates an outbound route. Omitted fields remain unchanged. */
  public OutboundRoute update(String id) throws StripeException {
    return update(id, (OutboundRouteUpdateParams) null, (RequestOptions) null);
  }
  /** Updates an outbound route. Omitted fields remain unchanged. */
  public OutboundRoute update(String id, OutboundRouteUpdateParams params, RequestOptions options)
      throws StripeException {
    String path = String.format("/v2/core/vault/outbound_routes/%s", ApiResource.urlEncodeId(id));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, OutboundRoute.class);
  }
}
