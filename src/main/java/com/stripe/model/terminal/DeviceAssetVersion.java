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
import com.stripe.param.terminal.DeviceAssetVersionArchiveParams;
import com.stripe.param.terminal.DeviceAssetVersionCreateParams;
import com.stripe.param.terminal.DeviceAssetVersionListParams;
import com.stripe.param.terminal.DeviceAssetVersionRetrieveParams;
import com.stripe.param.terminal.DeviceAssetVersionUnarchiveParams;
import com.stripe.param.terminal.DeviceAssetVersionUpdateParams;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/** A DeviceAssetVersion defines a unique version of a DeviceAsset. */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class DeviceAssetVersion extends ApiResource implements HasId {
  @SerializedName("android_apk")
  AndroidApk androidApk;

  /** List of compatible device types for this object. */
  @SerializedName("compatible_device_types")
  List<String> compatibleDeviceTypes;

  /** Time at which the object was created. Measured in seconds since the Unix epoch. */
  @SerializedName("created")
  Long created;

  /** ID of this object's DeviceAsset. */
  @SerializedName("device_asset")
  String deviceAsset;

  /** ID of the File containing the APK used to create this DeviceAssetVersion. */
  @SerializedName("file")
  String file;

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

  /**
   * String representing the object's type. Objects of the same type share the same value.
   *
   * <p>Equal to {@code terminal.device_asset_version}.
   */
  @SerializedName("object")
  String object;

  /**
   * The status of this device asset version.
   *
   * <p>One of {@code approved}, {@code archived}, {@code awaiting_review}, or {@code rejected}.
   */
  @SerializedName("status")
  String status;

  /**
   * The asset type of the File object used when creating this object
   *
   * <p>Equal to {@code android_apk}.
   */
  @SerializedName("type")
  String type;

  /** Archives a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion archive() throws StripeException {
    return archive((Map<String, Object>) null, (RequestOptions) null);
  }

  /** Archives a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion archive(RequestOptions options) throws StripeException {
    return archive((Map<String, Object>) null, options);
  }

  /** Archives a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion archive(Map<String, Object> params) throws StripeException {
    return archive(params, (RequestOptions) null);
  }

  /** Archives a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion archive(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_asset_versions/%s/archive", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, DeviceAssetVersion.class);
  }

  /** Archives a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion archive(DeviceAssetVersionArchiveParams params) throws StripeException {
    return archive(params, (RequestOptions) null);
  }

  /** Archives a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion archive(DeviceAssetVersionArchiveParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_asset_versions/%s/archive", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, DeviceAssetVersion.class);
  }

  /** Creates a new {@code DeviceAssetVersion} object. */
  public static DeviceAssetVersion create(Map<String, Object> params) throws StripeException {
    return create(params, (RequestOptions) null);
  }

  /** Creates a new {@code DeviceAssetVersion} object. */
  public static DeviceAssetVersion create(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = "/v1/terminal/device_asset_versions";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getGlobalResponseGetter().request(request, DeviceAssetVersion.class);
  }

  /** Creates a new {@code DeviceAssetVersion} object. */
  public static DeviceAssetVersion create(DeviceAssetVersionCreateParams params)
      throws StripeException {
    return create(params, (RequestOptions) null);
  }

  /** Creates a new {@code DeviceAssetVersion} object. */
  public static DeviceAssetVersion create(
      DeviceAssetVersionCreateParams params, RequestOptions options) throws StripeException {
    String path = "/v1/terminal/device_asset_versions";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, DeviceAssetVersion.class);
  }

  /** Returns a list of {@code DeviceAssetVersion} objects. */
  public static DeviceAssetVersionCollection list(Map<String, Object> params)
      throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /** Returns a list of {@code DeviceAssetVersion} objects. */
  public static DeviceAssetVersionCollection list(
      Map<String, Object> params, RequestOptions options) throws StripeException {
    String path = "/v1/terminal/device_asset_versions";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, DeviceAssetVersionCollection.class);
  }

  /** Returns a list of {@code DeviceAssetVersion} objects. */
  public static DeviceAssetVersionCollection list(DeviceAssetVersionListParams params)
      throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /** Returns a list of {@code DeviceAssetVersion} objects. */
  public static DeviceAssetVersionCollection list(
      DeviceAssetVersionListParams params, RequestOptions options) throws StripeException {
    String path = "/v1/terminal/device_asset_versions";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, DeviceAssetVersionCollection.class);
  }

  /** Retrieve a {@code DeviceAssetVersion} object. */
  public static DeviceAssetVersion retrieve(String deviceAssetVersion) throws StripeException {
    return retrieve(deviceAssetVersion, (Map<String, Object>) null, (RequestOptions) null);
  }

  /** Retrieve a {@code DeviceAssetVersion} object. */
  public static DeviceAssetVersion retrieve(String deviceAssetVersion, RequestOptions options)
      throws StripeException {
    return retrieve(deviceAssetVersion, (Map<String, Object>) null, options);
  }

  /** Retrieve a {@code DeviceAssetVersion} object. */
  public static DeviceAssetVersion retrieve(
      String deviceAssetVersion, Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_asset_versions/%s", ApiResource.urlEncodeId(deviceAssetVersion));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, DeviceAssetVersion.class);
  }

  /** Retrieve a {@code DeviceAssetVersion} object. */
  public static DeviceAssetVersion retrieve(
      String deviceAssetVersion, DeviceAssetVersionRetrieveParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_asset_versions/%s", ApiResource.urlEncodeId(deviceAssetVersion));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, DeviceAssetVersion.class);
  }

  /** Unarchives a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion unarchive() throws StripeException {
    return unarchive((Map<String, Object>) null, (RequestOptions) null);
  }

  /** Unarchives a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion unarchive(RequestOptions options) throws StripeException {
    return unarchive((Map<String, Object>) null, options);
  }

  /** Unarchives a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion unarchive(Map<String, Object> params) throws StripeException {
    return unarchive(params, (RequestOptions) null);
  }

  /** Unarchives a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion unarchive(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_asset_versions/%s/unarchive",
            ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, DeviceAssetVersion.class);
  }

  /** Unarchives a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion unarchive(DeviceAssetVersionUnarchiveParams params)
      throws StripeException {
    return unarchive(params, (RequestOptions) null);
  }

  /** Unarchives a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion unarchive(
      DeviceAssetVersionUnarchiveParams params, RequestOptions options) throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_asset_versions/%s/unarchive",
            ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, DeviceAssetVersion.class);
  }

  /** Update a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion update(Map<String, Object> params) throws StripeException {
    return update(params, (RequestOptions) null);
  }

  /** Update a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion update(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_asset_versions/%s", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, DeviceAssetVersion.class);
  }

  /** Update a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion update(DeviceAssetVersionUpdateParams params) throws StripeException {
    return update(params, (RequestOptions) null);
  }

  /** Update a {@code DeviceAssetVersion} object. */
  public DeviceAssetVersion update(DeviceAssetVersionUpdateParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/device_asset_versions/%s", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, DeviceAssetVersion.class);
  }

  /**
   * For more details about AndroidApk, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class AndroidApk extends StripeObject {
    @SerializedName("app_review")
    AppReview appReview;

    /**
     * Positive integer used to determine whether one version is more recent than another, with
     * higher numbers indicating more recent versions.
     */
    @SerializedName("version_code")
    Long versionCode;

    /** String version number shown to users. */
    @SerializedName("version_name")
    String versionName;

    /**
     * For more details about AppReview, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class AppReview extends StripeObject {
      /** Optional instructions and test credentials for the app reviewer to complete review. */
      @SerializedName("instructions")
      String instructions;

      /**
       * Current P2PE compliance status.
       *
       * <p>One of {@code compliant}, {@code non_compliant}, or {@code unverified}.
       */
      @SerializedName("p2pe_compliance_status")
      String p2peComplianceStatus;
    }
  }
}
