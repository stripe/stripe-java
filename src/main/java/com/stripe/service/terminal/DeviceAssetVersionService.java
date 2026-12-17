// File generated from our OpenAPI spec
package com.stripe.service.terminal;

import com.google.gson.reflect.TypeToken;
import com.stripe.exception.StripeException;
import com.stripe.model.StripeCollection;
import com.stripe.model.terminal.DeviceAssetVersion;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.ApiService;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.net.StripeResponseGetter;
import com.stripe.param.terminal.DeviceAssetVersionArchiveParams;
import com.stripe.param.terminal.DeviceAssetVersionCreateParams;
import com.stripe.param.terminal.DeviceAssetVersionListParams;
import com.stripe.param.terminal.DeviceAssetVersionRetrieveParams;
import com.stripe.param.terminal.DeviceAssetVersionUnarchiveParams;
import com.stripe.param.terminal.DeviceAssetVersionUpdateParams;

public final class DeviceAssetVersionService extends ApiService {
  public DeviceAssetVersionService(StripeResponseGetter responseGetter) {
    super(responseGetter);
  }

  /** Returns a list of {@code DeviceAssetVersion} objects. */
  public StripeCollection<DeviceAssetVersion> list(DeviceAssetVersionListParams params)
      throws StripeException {
    return list(params, (RequestOptions) null);
  }
  /** Returns a list of {@code DeviceAssetVersion} objects. */
  public StripeCollection<DeviceAssetVersion> list(
      DeviceAssetVersionListParams params, RequestOptions options) throws StripeException {
    String path = "/v1/terminal/device_asset_versions";
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(
        request, new TypeToken<StripeCollection<DeviceAssetVersion>>() {}.getType());
  }
  /** Creates a new {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion create(DeviceAssetVersionCreateParams params) throws StripeException {
    return create(params, (RequestOptions) null);
  }
  /** Creates a new {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion create(DeviceAssetVersionCreateParams params, RequestOptions options)
      throws StripeException {
    String path = "/v1/terminal/device_asset_versions";
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, DeviceAssetVersion.class);
  }
  /** Retrieve a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion retrieve(
      String deviceAssetVersion, DeviceAssetVersionRetrieveParams params) throws StripeException {
    return retrieve(deviceAssetVersion, params, (RequestOptions) null);
  }
  /** Retrieve a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion retrieve(String deviceAssetVersion, RequestOptions options)
      throws StripeException {
    return retrieve(deviceAssetVersion, (DeviceAssetVersionRetrieveParams) null, options);
  }
  /** Retrieve a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion retrieve(String deviceAssetVersion) throws StripeException {
    return retrieve(
        deviceAssetVersion, (DeviceAssetVersionRetrieveParams) null, (RequestOptions) null);
  }
  /** Retrieve a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion retrieve(
      String deviceAssetVersion, DeviceAssetVersionRetrieveParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_asset_versions/%s", ApiResource.urlEncodeId(deviceAssetVersion));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, DeviceAssetVersion.class);
  }
  /** Update a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion update(String deviceAssetVersion, DeviceAssetVersionUpdateParams params)
      throws StripeException {
    return update(deviceAssetVersion, params, (RequestOptions) null);
  }
  /** Update a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion update(String deviceAssetVersion, RequestOptions options)
      throws StripeException {
    return update(deviceAssetVersion, (DeviceAssetVersionUpdateParams) null, options);
  }
  /** Update a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion update(String deviceAssetVersion) throws StripeException {
    return update(deviceAssetVersion, (DeviceAssetVersionUpdateParams) null, (RequestOptions) null);
  }
  /** Update a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion update(
      String deviceAssetVersion, DeviceAssetVersionUpdateParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_asset_versions/%s", ApiResource.urlEncodeId(deviceAssetVersion));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, DeviceAssetVersion.class);
  }
  /** Archives a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion archive(
      String deviceAssetVersion, DeviceAssetVersionArchiveParams params) throws StripeException {
    return archive(deviceAssetVersion, params, (RequestOptions) null);
  }
  /** Archives a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion archive(String deviceAssetVersion, RequestOptions options)
      throws StripeException {
    return archive(deviceAssetVersion, (DeviceAssetVersionArchiveParams) null, options);
  }
  /** Archives a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion archive(String deviceAssetVersion) throws StripeException {
    return archive(
        deviceAssetVersion, (DeviceAssetVersionArchiveParams) null, (RequestOptions) null);
  }
  /** Archives a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion archive(
      String deviceAssetVersion, DeviceAssetVersionArchiveParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_asset_versions/%s/archive",
            ApiResource.urlEncodeId(deviceAssetVersion));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, DeviceAssetVersion.class);
  }
  /** Unarchives a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion unarchive(
      String deviceAssetVersion, DeviceAssetVersionUnarchiveParams params) throws StripeException {
    return unarchive(deviceAssetVersion, params, (RequestOptions) null);
  }
  /** Unarchives a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion unarchive(String deviceAssetVersion, RequestOptions options)
      throws StripeException {
    return unarchive(deviceAssetVersion, (DeviceAssetVersionUnarchiveParams) null, options);
  }
  /** Unarchives a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion unarchive(String deviceAssetVersion) throws StripeException {
    return unarchive(
        deviceAssetVersion, (DeviceAssetVersionUnarchiveParams) null, (RequestOptions) null);
  }
  /** Unarchives a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion unarchive(
      String deviceAssetVersion, DeviceAssetVersionUnarchiveParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_asset_versions/%s/unarchive",
            ApiResource.urlEncodeId(deviceAssetVersion));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, DeviceAssetVersion.class);
  }
}
