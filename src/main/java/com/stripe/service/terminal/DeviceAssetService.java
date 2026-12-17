// File generated from our OpenAPI spec
package com.stripe.service.terminal;

import com.google.gson.reflect.TypeToken;
import com.stripe.exception.StripeException;
import com.stripe.model.StripeCollection;
import com.stripe.model.terminal.DeviceAsset;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.ApiService;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.net.StripeResponseGetter;
import com.stripe.param.terminal.DeviceAssetArchiveParams;
import com.stripe.param.terminal.DeviceAssetCreateParams;
import com.stripe.param.terminal.DeviceAssetListParams;
import com.stripe.param.terminal.DeviceAssetRetrieveParams;
import com.stripe.param.terminal.DeviceAssetUnarchiveParams;

public final class DeviceAssetService extends ApiService {
  public DeviceAssetService(StripeResponseGetter responseGetter) {
    super(responseGetter);
  }

  /** Returns a list of {@code DeviceAsset} objects. */
  public StripeCollection<DeviceAsset> list(DeviceAssetListParams params) throws StripeException {
    return list(params, (RequestOptions) null);
  }
  /** Returns a list of {@code DeviceAsset} objects. */
  public StripeCollection<DeviceAsset> list(RequestOptions options) throws StripeException {
    return list((DeviceAssetListParams) null, options);
  }
  /** Returns a list of {@code DeviceAsset} objects. */
  public StripeCollection<DeviceAsset> list() throws StripeException {
    return list((DeviceAssetListParams) null, (RequestOptions) null);
  }
  /** Returns a list of {@code DeviceAsset} objects. */
  public StripeCollection<DeviceAsset> list(DeviceAssetListParams params, RequestOptions options)
      throws StripeException {
    String path = "/v1/terminal/device_assets";
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, new TypeToken<StripeCollection<DeviceAsset>>() {}.getType());
  }
  /** Creates a new {@code DeviceAsset} object. */
  public DeviceAsset create(DeviceAssetCreateParams params) throws StripeException {
    return create(params, (RequestOptions) null);
  }
  /** Creates a new {@code DeviceAsset} object. */
  public DeviceAsset create(DeviceAssetCreateParams params, RequestOptions options)
      throws StripeException {
    String path = "/v1/terminal/device_assets";
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, DeviceAsset.class);
  }
  /** Retrieve a {@code DeviceAsset} object. */
  public DeviceAsset retrieve(String deviceAsset, DeviceAssetRetrieveParams params)
      throws StripeException {
    return retrieve(deviceAsset, params, (RequestOptions) null);
  }
  /** Retrieve a {@code DeviceAsset} object. */
  public DeviceAsset retrieve(String deviceAsset, RequestOptions options) throws StripeException {
    return retrieve(deviceAsset, (DeviceAssetRetrieveParams) null, options);
  }
  /** Retrieve a {@code DeviceAsset} object. */
  public DeviceAsset retrieve(String deviceAsset) throws StripeException {
    return retrieve(deviceAsset, (DeviceAssetRetrieveParams) null, (RequestOptions) null);
  }
  /** Retrieve a {@code DeviceAsset} object. */
  public DeviceAsset retrieve(
      String deviceAsset, DeviceAssetRetrieveParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/terminal/device_assets/%s", ApiResource.urlEncodeId(deviceAsset));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, DeviceAsset.class);
  }
  /** Archives a {@code DeviceAsset} object. */
  public DeviceAsset archive(String deviceAsset, DeviceAssetArchiveParams params)
      throws StripeException {
    return archive(deviceAsset, params, (RequestOptions) null);
  }
  /** Archives a {@code DeviceAsset} object. */
  public DeviceAsset archive(String deviceAsset, RequestOptions options) throws StripeException {
    return archive(deviceAsset, (DeviceAssetArchiveParams) null, options);
  }
  /** Archives a {@code DeviceAsset} object. */
  public DeviceAsset archive(String deviceAsset) throws StripeException {
    return archive(deviceAsset, (DeviceAssetArchiveParams) null, (RequestOptions) null);
  }
  /** Archives a {@code DeviceAsset} object. */
  public DeviceAsset archive(
      String deviceAsset, DeviceAssetArchiveParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_assets/%s/archive", ApiResource.urlEncodeId(deviceAsset));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, DeviceAsset.class);
  }
  /** Unarchives a {@code DeviceAsset} object. */
  public DeviceAsset unarchive(String deviceAsset, DeviceAssetUnarchiveParams params)
      throws StripeException {
    return unarchive(deviceAsset, params, (RequestOptions) null);
  }
  /** Unarchives a {@code DeviceAsset} object. */
  public DeviceAsset unarchive(String deviceAsset, RequestOptions options) throws StripeException {
    return unarchive(deviceAsset, (DeviceAssetUnarchiveParams) null, options);
  }
  /** Unarchives a {@code DeviceAsset} object. */
  public DeviceAsset unarchive(String deviceAsset) throws StripeException {
    return unarchive(deviceAsset, (DeviceAssetUnarchiveParams) null, (RequestOptions) null);
  }
  /** Unarchives a {@code DeviceAsset} object. */
  public DeviceAsset unarchive(
      String deviceAsset, DeviceAssetUnarchiveParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_assets/%s/unarchive", ApiResource.urlEncodeId(deviceAsset));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, DeviceAsset.class);
  }
}
