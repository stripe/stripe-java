// File generated from our OpenAPI spec
package com.stripe.service.terminal;

import com.google.gson.reflect.TypeToken;
import com.stripe.exception.StripeException;
import com.stripe.model.StripeCollection;
import com.stripe.model.terminal.DeviceDeployGroup;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.ApiService;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.net.StripeResponseGetter;
import com.stripe.param.terminal.DeviceDeployGroupCreateParams;
import com.stripe.param.terminal.DeviceDeployGroupListParams;
import com.stripe.param.terminal.DeviceDeployGroupRetrieveParams;
import com.stripe.param.terminal.DeviceDeployGroupUpdateParams;

public final class DeviceDeployGroupService extends ApiService {
  public DeviceDeployGroupService(StripeResponseGetter responseGetter) {
    super(responseGetter);
  }

  /**
   * Deletes a {@code DeviceDeployGroup} object. Remove all location assignments from the deploy
   * group before deleting it.
   */
  public DeviceDeployGroup delete(String deviceDeployGroup) throws StripeException {
    return delete(deviceDeployGroup, (RequestOptions) null);
  }
  /**
   * Deletes a {@code DeviceDeployGroup} object. Remove all location assignments from the deploy
   * group before deleting it.
   */
  public DeviceDeployGroup delete(String deviceDeployGroup, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_deploy_groups/%s", ApiResource.urlEncodeId(deviceDeployGroup));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.DELETE, path, null, options);
    return this.request(request, DeviceDeployGroup.class);
  }
  /** Retrieves a {@code DeviceDeployGroup} object. */
  public DeviceDeployGroup retrieve(
      String deviceDeployGroup, DeviceDeployGroupRetrieveParams params) throws StripeException {
    return retrieve(deviceDeployGroup, params, (RequestOptions) null);
  }
  /** Retrieves a {@code DeviceDeployGroup} object. */
  public DeviceDeployGroup retrieve(String deviceDeployGroup, RequestOptions options)
      throws StripeException {
    return retrieve(deviceDeployGroup, (DeviceDeployGroupRetrieveParams) null, options);
  }
  /** Retrieves a {@code DeviceDeployGroup} object. */
  public DeviceDeployGroup retrieve(String deviceDeployGroup) throws StripeException {
    return retrieve(
        deviceDeployGroup, (DeviceDeployGroupRetrieveParams) null, (RequestOptions) null);
  }
  /** Retrieves a {@code DeviceDeployGroup} object. */
  public DeviceDeployGroup retrieve(
      String deviceDeployGroup, DeviceDeployGroupRetrieveParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_deploy_groups/%s", ApiResource.urlEncodeId(deviceDeployGroup));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, DeviceDeployGroup.class);
  }
  /** Updates a new {@code DeviceDeployGroup} object. */
  public DeviceDeployGroup update(String deviceDeployGroup, DeviceDeployGroupUpdateParams params)
      throws StripeException {
    return update(deviceDeployGroup, params, (RequestOptions) null);
  }
  /** Updates a new {@code DeviceDeployGroup} object. */
  public DeviceDeployGroup update(String deviceDeployGroup, RequestOptions options)
      throws StripeException {
    return update(deviceDeployGroup, (DeviceDeployGroupUpdateParams) null, options);
  }
  /** Updates a new {@code DeviceDeployGroup} object. */
  public DeviceDeployGroup update(String deviceDeployGroup) throws StripeException {
    return update(deviceDeployGroup, (DeviceDeployGroupUpdateParams) null, (RequestOptions) null);
  }
  /** Updates a new {@code DeviceDeployGroup} object. */
  public DeviceDeployGroup update(
      String deviceDeployGroup, DeviceDeployGroupUpdateParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_deploy_groups/%s", ApiResource.urlEncodeId(deviceDeployGroup));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, DeviceDeployGroup.class);
  }
  /** Returns a list of {@code DeviceDeployGroup} objects. */
  public StripeCollection<DeviceDeployGroup> list(DeviceDeployGroupListParams params)
      throws StripeException {
    return list(params, (RequestOptions) null);
  }
  /** Returns a list of {@code DeviceDeployGroup} objects. */
  public StripeCollection<DeviceDeployGroup> list(RequestOptions options) throws StripeException {
    return list((DeviceDeployGroupListParams) null, options);
  }
  /** Returns a list of {@code DeviceDeployGroup} objects. */
  public StripeCollection<DeviceDeployGroup> list() throws StripeException {
    return list((DeviceDeployGroupListParams) null, (RequestOptions) null);
  }
  /** Returns a list of {@code DeviceDeployGroup} objects. */
  public StripeCollection<DeviceDeployGroup> list(
      DeviceDeployGroupListParams params, RequestOptions options) throws StripeException {
    String path = "/v1/terminal/device_deploy_groups";
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, new TypeToken<StripeCollection<DeviceDeployGroup>>() {}.getType());
  }
  /** Creates a new {@code DeviceDeployGroup} object. */
  public DeviceDeployGroup create(DeviceDeployGroupCreateParams params) throws StripeException {
    return create(params, (RequestOptions) null);
  }
  /** Creates a new {@code DeviceDeployGroup} object. */
  public DeviceDeployGroup create(DeviceDeployGroupCreateParams params, RequestOptions options)
      throws StripeException {
    String path = "/v1/terminal/device_deploy_groups";
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, DeviceDeployGroup.class);
  }
}
