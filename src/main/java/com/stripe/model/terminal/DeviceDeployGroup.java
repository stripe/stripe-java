// File generated from our OpenAPI spec
package com.stripe.model.terminal;

import com.google.gson.annotations.SerializedName;
import com.stripe.exception.StripeException;
import com.stripe.model.ExpandableField;
import com.stripe.model.HasId;
import com.stripe.model.StripeObject;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.net.StripeResponseGetter;
import com.stripe.param.terminal.DeviceDeployGroupCreateParams;
import com.stripe.param.terminal.DeviceDeployGroupListParams;
import com.stripe.param.terminal.DeviceDeployGroupRetrieveParams;
import com.stripe.param.terminal.DeviceDeployGroupUpdateParams;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * A device deploy group represents the deployable device assets for a set of readers with the same
 * device type at a particular location.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class DeviceDeployGroup extends ApiResource implements HasId {
  /** List of compatible device types for this deploy group. */
  @SerializedName("compatible_device_types")
  List<String> compatibleDeviceTypes;

  /** Number of devices served assets from this device deploy group within the last 24 hours. */
  @SerializedName("connected_devices_last_24_hours_count")
  Long connectedDevicesLast24HoursCount;

  /** Time at which the object was created. Measured in seconds since the Unix epoch. */
  @SerializedName("created")
  Long created;

  /** A list of device asset versions currently in this device deploy group. */
  @SerializedName("current_device_asset_versions")
  List<ExpandableField<DeviceAssetVersion>> currentDeviceAssetVersions;

  /** Always true for a deleted object. */
  @SerializedName("deleted")
  Boolean deleted;

  /** Unique identifier for the object. */
  @Getter(onMethod_ = {@Override})
  @SerializedName("id")
  String id;

  /** Whether or not this is the default device deploy group. */
  @SerializedName("is_default")
  Boolean isDefault;

  /**
   * If the object exists in live mode, the value is {@code true}. Otherwise, the value is {@code
   * false}, including for objects in a sandbox.
   */
  @SerializedName("livemode")
  Boolean livemode;

  /** Name of this device deploy group. */
  @SerializedName("name")
  String name;

  /**
   * String representing the object's type. Objects of the same type share the same value.
   *
   * <p>Equal to {@code terminal.device_deploy_group}.
   */
  @SerializedName("object")
  String object;

  /** Preferred device assets to use for the deployment. */
  @SerializedName("preferred_device_assets")
  PreferredDeviceAssets preferredDeviceAssets;

  /** Number of devices assigned to this device deploy group. */
  @SerializedName("total_device_count")
  Long totalDeviceCount;

  /** Get IDs of expandable {@code currentDeviceAssetVersions} object list. */
  public List<String> getCurrentDeviceAssetVersions() {
    return (this.currentDeviceAssetVersions != null)
        ? this.currentDeviceAssetVersions.stream().map(x -> x.getId()).collect(Collectors.toList())
        : null;
  }

  public void setCurrentDeviceAssetVersions(List<String> ids) {
    if (ids == null) {
      this.currentDeviceAssetVersions = null;
      return;
    }
    if (this.currentDeviceAssetVersions != null
        && this.currentDeviceAssetVersions.stream()
            .map(x -> x.getId())
            .collect(Collectors.toList())
            .equals(ids)) {
      // noop if the ids are equal to what are already present
      return;
    }
    this.currentDeviceAssetVersions =
        (ids != null)
            ? ids.stream()
                .map(id -> new ExpandableField<DeviceAssetVersion>(id, null))
                .collect(Collectors.toList())
            : null;
  }

  /** Get expanded {@code currentDeviceAssetVersions}. */
  public List<DeviceAssetVersion> getCurrentDeviceAssetVersionObjects() {
    return (this.currentDeviceAssetVersions != null)
        ? this.currentDeviceAssetVersions.stream()
            .map(x -> x.getExpanded())
            .collect(Collectors.toList())
        : null;
  }

  public void setCurrentDeviceAssetVersionObjects(List<DeviceAssetVersion> objs) {
    this.currentDeviceAssetVersions =
        objs != null
            ? objs.stream()
                .map(x -> new ExpandableField<DeviceAssetVersion>(x.getId(), x))
                .collect(Collectors.toList())
            : null;
  }

  /** Creates a new {@code DeviceDeployGroup} object. */
  public static DeviceDeployGroup create(Map<String, Object> params) throws StripeException {
    return create(params, (RequestOptions) null);
  }

  /** Creates a new {@code DeviceDeployGroup} object. */
  public static DeviceDeployGroup create(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = "/v1/terminal/device_deploy_groups";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getGlobalResponseGetter().request(request, DeviceDeployGroup.class);
  }

  /** Creates a new {@code DeviceDeployGroup} object. */
  public static DeviceDeployGroup create(DeviceDeployGroupCreateParams params)
      throws StripeException {
    return create(params, (RequestOptions) null);
  }

  /** Creates a new {@code DeviceDeployGroup} object. */
  public static DeviceDeployGroup create(
      DeviceDeployGroupCreateParams params, RequestOptions options) throws StripeException {
    String path = "/v1/terminal/device_deploy_groups";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, DeviceDeployGroup.class);
  }

  /**
   * Deletes a {@code DeviceDeployGroup} object. Remove all location assignments from the deploy
   * group before deleting it.
   */
  public DeviceDeployGroup delete() throws StripeException {
    return delete((Map<String, Object>) null, (RequestOptions) null);
  }

  /**
   * Deletes a {@code DeviceDeployGroup} object. Remove all location assignments from the deploy
   * group before deleting it.
   */
  public DeviceDeployGroup delete(RequestOptions options) throws StripeException {
    return delete((Map<String, Object>) null, options);
  }

  /**
   * Deletes a {@code DeviceDeployGroup} object. Remove all location assignments from the deploy
   * group before deleting it.
   */
  public DeviceDeployGroup delete(Map<String, Object> params) throws StripeException {
    return delete(params, (RequestOptions) null);
  }

  /**
   * Deletes a {@code DeviceDeployGroup} object. Remove all location assignments from the deploy
   * group before deleting it.
   */
  public DeviceDeployGroup delete(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_deploy_groups/%s", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.DELETE, path, params, options);
    return getResponseGetter().request(request, DeviceDeployGroup.class);
  }

  /** Returns a list of {@code DeviceDeployGroup} objects. */
  public static DeviceDeployGroupCollection list(Map<String, Object> params)
      throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /** Returns a list of {@code DeviceDeployGroup} objects. */
  public static DeviceDeployGroupCollection list(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = "/v1/terminal/device_deploy_groups";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, DeviceDeployGroupCollection.class);
  }

  /** Returns a list of {@code DeviceDeployGroup} objects. */
  public static DeviceDeployGroupCollection list(DeviceDeployGroupListParams params)
      throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /** Returns a list of {@code DeviceDeployGroup} objects. */
  public static DeviceDeployGroupCollection list(
      DeviceDeployGroupListParams params, RequestOptions options) throws StripeException {
    String path = "/v1/terminal/device_deploy_groups";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, DeviceDeployGroupCollection.class);
  }

  /** Retrieves a {@code DeviceDeployGroup} object. */
  public static DeviceDeployGroup retrieve(String deviceDeployGroup) throws StripeException {
    return retrieve(deviceDeployGroup, (Map<String, Object>) null, (RequestOptions) null);
  }

  /** Retrieves a {@code DeviceDeployGroup} object. */
  public static DeviceDeployGroup retrieve(String deviceDeployGroup, RequestOptions options)
      throws StripeException {
    return retrieve(deviceDeployGroup, (Map<String, Object>) null, options);
  }

  /** Retrieves a {@code DeviceDeployGroup} object. */
  public static DeviceDeployGroup retrieve(
      String deviceDeployGroup, Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_deploy_groups/%s", ApiResource.urlEncodeId(deviceDeployGroup));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, DeviceDeployGroup.class);
  }

  /** Retrieves a {@code DeviceDeployGroup} object. */
  public static DeviceDeployGroup retrieve(
      String deviceDeployGroup, DeviceDeployGroupRetrieveParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_deploy_groups/%s", ApiResource.urlEncodeId(deviceDeployGroup));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, DeviceDeployGroup.class);
  }

  /** Updates a new {@code DeviceDeployGroup} object. */
  public DeviceDeployGroup update(Map<String, Object> params) throws StripeException {
    return update(params, (RequestOptions) null);
  }

  /** Updates a new {@code DeviceDeployGroup} object. */
  public DeviceDeployGroup update(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_deploy_groups/%s", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, DeviceDeployGroup.class);
  }

  /** Updates a new {@code DeviceDeployGroup} object. */
  public DeviceDeployGroup update(DeviceDeployGroupUpdateParams params) throws StripeException {
    return update(params, (RequestOptions) null);
  }

  /** Updates a new {@code DeviceDeployGroup} object. */
  public DeviceDeployGroup update(DeviceDeployGroupUpdateParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_deploy_groups/%s", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, DeviceDeployGroup.class);
  }

  /** Preferred device assets to use for the deployment. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class PreferredDeviceAssets extends StripeObject {
    /** Preferred Android APK device assets. */
    @SerializedName("android_apk")
    AndroidApk androidApk;

    /** Preferred Android APK device assets. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class AndroidApk extends StripeObject {
      /** ID of the DeviceAsset for the app that launches automatically when the device starts. */
      @SerializedName("default_launch_app")
      String defaultLaunchApp;
    }
  }

  @Override
  public void setResponseGetter(StripeResponseGetter responseGetter) {
    super.setResponseGetter(responseGetter);
    if (currentDeviceAssetVersions != null) {
      currentDeviceAssetVersions.forEach(x -> trySetResponseGetter(x, responseGetter));
    }
  }
}
