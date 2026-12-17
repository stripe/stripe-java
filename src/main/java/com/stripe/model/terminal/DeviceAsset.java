// File generated from our OpenAPI spec
package com.stripe.model.terminal;

import com.google.gson.annotations.SerializedName;
import com.stripe.exception.StripeException;
import com.stripe.model.HasId;
import com.stripe.model.StripeObject;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.param.terminal.DeviceAssetArchiveParams;
import com.stripe.param.terminal.DeviceAssetCreateParams;
import com.stripe.param.terminal.DeviceAssetListParams;
import com.stripe.param.terminal.DeviceAssetRetrieveParams;
import com.stripe.param.terminal.DeviceAssetUnarchiveParams;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/** A DeviceAsset includes metadata to define an asset class for a device. */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class DeviceAsset extends ApiResource implements HasId {
  @SerializedName("android_apk")
  AndroidApk androidApk;

  /** Time at which the object was created. Measured in seconds since the Unix epoch. */
  @SerializedName("created")
  Long created;

  /** Unique identifier for the object. */
  @Getter(onMethod_ = {@Override})
  @SerializedName("id")
  String id;

  /**
   * If the object exists in live mode, the value is {@code true}. Otherwise, the value is {@code
   * false}, including for objects in a sandbox.
   */
  @SerializedName("livemode")
  Boolean livemode;

  /** Name of this device asset. */
  @SerializedName("name")
  String name;

  /**
   * String representing the object's type. Objects of the same type share the same value.
   *
   * <p>Equal to {@code terminal.device_asset}.
   */
  @SerializedName("object")
  String object;

  /**
   * Status of this device asset
   *
   * <p>One of {@code active}, or {@code archived}.
   */
  @SerializedName("status")
  String status;

  /**
   * Type of this device asset
   *
   * <p>Equal to {@code android_apk}.
   */
  @SerializedName("type")
  String type;

  /** Archives a {@code DeviceAsset} object. */
  public DeviceAsset archive() throws StripeException {
    return archive((Map<String, Object>) null, (RequestOptions) null);
  }

  /** Archives a {@code DeviceAsset} object. */
  public DeviceAsset archive(RequestOptions options) throws StripeException {
    return archive((Map<String, Object>) null, options);
  }

  /** Archives a {@code DeviceAsset} object. */
  public DeviceAsset archive(Map<String, Object> params) throws StripeException {
    return archive(params, (RequestOptions) null);
  }

  /** Archives a {@code DeviceAsset} object. */
  public DeviceAsset archive(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_assets/%s/archive", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, DeviceAsset.class);
  }

  /** Archives a {@code DeviceAsset} object. */
  public DeviceAsset archive(DeviceAssetArchiveParams params) throws StripeException {
    return archive(params, (RequestOptions) null);
  }

  /** Archives a {@code DeviceAsset} object. */
  public DeviceAsset archive(DeviceAssetArchiveParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_assets/%s/archive", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, DeviceAsset.class);
  }

  /** Creates a new {@code DeviceAsset} object. */
  public static DeviceAsset create(Map<String, Object> params) throws StripeException {
    return create(params, (RequestOptions) null);
  }

  /** Creates a new {@code DeviceAsset} object. */
  public static DeviceAsset create(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = "/v1/terminal/device_assets";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getGlobalResponseGetter().request(request, DeviceAsset.class);
  }

  /** Creates a new {@code DeviceAsset} object. */
  public static DeviceAsset create(DeviceAssetCreateParams params) throws StripeException {
    return create(params, (RequestOptions) null);
  }

  /** Creates a new {@code DeviceAsset} object. */
  public static DeviceAsset create(DeviceAssetCreateParams params, RequestOptions options)
      throws StripeException {
    String path = "/v1/terminal/device_assets";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, DeviceAsset.class);
  }

  /** Returns a list of {@code DeviceAsset} objects. */
  public static DeviceAssetCollection list(Map<String, Object> params) throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /** Returns a list of {@code DeviceAsset} objects. */
  public static DeviceAssetCollection list(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = "/v1/terminal/device_assets";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, DeviceAssetCollection.class);
  }

  /** Returns a list of {@code DeviceAsset} objects. */
  public static DeviceAssetCollection list(DeviceAssetListParams params) throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /** Returns a list of {@code DeviceAsset} objects. */
  public static DeviceAssetCollection list(DeviceAssetListParams params, RequestOptions options)
      throws StripeException {
    String path = "/v1/terminal/device_assets";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, DeviceAssetCollection.class);
  }

  /** Retrieve a {@code DeviceAsset} object. */
  public static DeviceAsset retrieve(String deviceAsset) throws StripeException {
    return retrieve(deviceAsset, (Map<String, Object>) null, (RequestOptions) null);
  }

  /** Retrieve a {@code DeviceAsset} object. */
  public static DeviceAsset retrieve(String deviceAsset, RequestOptions options)
      throws StripeException {
    return retrieve(deviceAsset, (Map<String, Object>) null, options);
  }

  /** Retrieve a {@code DeviceAsset} object. */
  public static DeviceAsset retrieve(
      String deviceAsset, Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/terminal/device_assets/%s", ApiResource.urlEncodeId(deviceAsset));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, DeviceAsset.class);
  }

  /** Retrieve a {@code DeviceAsset} object. */
  public static DeviceAsset retrieve(
      String deviceAsset, DeviceAssetRetrieveParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/terminal/device_assets/%s", ApiResource.urlEncodeId(deviceAsset));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, DeviceAsset.class);
  }

  /** Unarchives a {@code DeviceAsset} object. */
  public DeviceAsset unarchive() throws StripeException {
    return unarchive((Map<String, Object>) null, (RequestOptions) null);
  }

  /** Unarchives a {@code DeviceAsset} object. */
  public DeviceAsset unarchive(RequestOptions options) throws StripeException {
    return unarchive((Map<String, Object>) null, options);
  }

  /** Unarchives a {@code DeviceAsset} object. */
  public DeviceAsset unarchive(Map<String, Object> params) throws StripeException {
    return unarchive(params, (RequestOptions) null);
  }

  /** Unarchives a {@code DeviceAsset} object. */
  public DeviceAsset unarchive(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_assets/%s/unarchive", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, DeviceAsset.class);
  }

  /** Unarchives a {@code DeviceAsset} object. */
  public DeviceAsset unarchive(DeviceAssetUnarchiveParams params) throws StripeException {
    return unarchive(params, (RequestOptions) null);
  }

  /** Unarchives a {@code DeviceAsset} object. */
  public DeviceAsset unarchive(DeviceAssetUnarchiveParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_assets/%s/unarchive", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, DeviceAsset.class);
  }

  /**
   * For more details about AndroidApk, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class AndroidApk extends StripeObject {
    /** Package name of this Android APK. */
    @SerializedName("package_name")
    String packageName;
  }
}
