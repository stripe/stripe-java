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
import com.stripe.param.terminal.DeployPlanActivateParams;
import com.stripe.param.terminal.DeployPlanAdvanceParams;
import com.stripe.param.terminal.DeployPlanCreateParams;
import com.stripe.param.terminal.DeployPlanListParams;
import com.stripe.param.terminal.DeployPlanPauseParams;
import com.stripe.param.terminal.DeployPlanRetrieveParams;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * A DeployPlan includes deployment instructions and to-be-deployed assets for a given deploy group.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class DeployPlan extends ApiResource implements HasId {
  /**
   * List of activated rollout stages and device counts. For non-progressive plans, {@code
   * rollout_percent} defaults to {@code 100} and device counts default to {@code 0}. {@code 0}
   * means the count is unavailable, not that no devices checked for or received updates. To see
   * device counts by stage for your next deployment, create a new plan with progressive rollout.
   */
  @SerializedName("activated_rollout_stages")
  List<DeployPlan.ActivatedRolloutStage> activatedRolloutStages;

  /** Time at which the object was created. Measured in seconds since the Unix epoch. */
  @SerializedName("created")
  Long created;

  /** Rollout state info. */
  @SerializedName("current_rollout_stage")
  CurrentRolloutStage currentRolloutStage;

  /** Detailed explanation about changes brought by this deploy plan. */
  @SerializedName("description")
  String description;

  /** A list of IDs of DeviceAssetVersion objects to install. */
  @SerializedName("device_asset_versions_to_install")
  List<String> deviceAssetVersionsToInstall;

  /**
   * A list of IDs of DeviceAsset objects to uninstall. Any version of this asset will be
   * uninstalled.
   */
  @SerializedName("device_assets_to_uninstall")
  List<String> deviceAssetsToUninstall;

  /** The ID of DeviceDeployGroup this deploy plan points to. */
  @SerializedName("device_deploy_group")
  String deviceDeployGroup;

  /** Unique identifier for the object. */
  @Getter(onMethod_ = {@Override})
  @SerializedName("id")
  String id;

  /**
   * Aggregate installation status for each DeviceAssetVersion in this deploy plan. Defaults to an
   * empty array when stats are unavailable.
   */
  @SerializedName("install_deploy_statuses")
  List<DeployPlan.InstallDeployStatus> installDeployStatuses;

  /**
   * If the object exists in live mode, the value is {@code true}. Otherwise, the value is {@code
   * false}, including for objects in a sandbox.
   */
  @SerializedName("livemode")
  Boolean livemode;

  /** Mandatory update configuration for a deploy plan. */
  @SerializedName("mandatory_update_configuration")
  MandatoryUpdateConfiguration mandatoryUpdateConfiguration;

  /** Brief explanation about changes brought by this deploy plan. */
  @SerializedName("name")
  String name;

  /**
   * String representing the object's type. Objects of the same type share the same value.
   *
   * <p>Equal to {@code terminal.deploy_plan}.
   */
  @SerializedName("object")
  String object;

  /** Preferred device assets to use for the deployment. */
  @SerializedName("preferred_device_assets")
  PreferredDeviceAssets preferredDeviceAssets;

  /** List of stages in percentages which deploy plan should follow. */
  @SerializedName("rollout_percentages")
  List<Long> rolloutPercentages;

  /**
   * The current status of the deploy plan.
   *
   * <p>One of {@code active}, {@code canceled}, {@code completed}, {@code paused}, or {@code
   * submitted}.
   */
  @SerializedName("status")
  String status;

  /** Total device count affected by this deploy plan. Defaults to 0 when stats are unavailable. */
  @SerializedName("total_device_count")
  Long totalDeviceCount;

  /**
   * Aggregate uninstallation status for each DeviceAsset in this deploy plan. Defaults to an empty
   * array when stats are unavailable.
   */
  @SerializedName("uninstall_deploy_statuses")
  List<DeployPlan.UninstallDeployStatus> uninstallDeployStatuses;

  /** Moving {@code DeployPlan} to activated state. */
  public DeployPlan activate() throws StripeException {
    return activate((Map<String, Object>) null, (RequestOptions) null);
  }

  /** Moving {@code DeployPlan} to activated state. */
  public DeployPlan activate(RequestOptions options) throws StripeException {
    return activate((Map<String, Object>) null, options);
  }

  /** Moving {@code DeployPlan} to activated state. */
  public DeployPlan activate(Map<String, Object> params) throws StripeException {
    return activate(params, (RequestOptions) null);
  }

  /** Moving {@code DeployPlan} to activated state. */
  public DeployPlan activate(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/deploy_plans/%s/activate", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, DeployPlan.class);
  }

  /** Moving {@code DeployPlan} to activated state. */
  public DeployPlan activate(DeployPlanActivateParams params) throws StripeException {
    return activate(params, (RequestOptions) null);
  }

  /** Moving {@code DeployPlan} to activated state. */
  public DeployPlan activate(DeployPlanActivateParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/deploy_plans/%s/activate", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, DeployPlan.class);
  }

  /** Advancing progress {@code DeployPlan} object to next rollout stage. */
  public DeployPlan advance(Map<String, Object> params) throws StripeException {
    return advance(params, (RequestOptions) null);
  }

  /** Advancing progress {@code DeployPlan} object to next rollout stage. */
  public DeployPlan advance(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/deploy_plans/%s/advance", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, DeployPlan.class);
  }

  /** Advancing progress {@code DeployPlan} object to next rollout stage. */
  public DeployPlan advance(DeployPlanAdvanceParams params) throws StripeException {
    return advance(params, (RequestOptions) null);
  }

  /** Advancing progress {@code DeployPlan} object to next rollout stage. */
  public DeployPlan advance(DeployPlanAdvanceParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/deploy_plans/%s/advance", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, DeployPlan.class);
  }

  /** Creates a new {@code DeployPlan} object. */
  public static DeployPlan create(Map<String, Object> params) throws StripeException {
    return create(params, (RequestOptions) null);
  }

  /** Creates a new {@code DeployPlan} object. */
  public static DeployPlan create(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = "/v1/terminal/deploy_plans";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getGlobalResponseGetter().request(request, DeployPlan.class);
  }

  /** Creates a new {@code DeployPlan} object. */
  public static DeployPlan create(DeployPlanCreateParams params) throws StripeException {
    return create(params, (RequestOptions) null);
  }

  /** Creates a new {@code DeployPlan} object. */
  public static DeployPlan create(DeployPlanCreateParams params, RequestOptions options)
      throws StripeException {
    String path = "/v1/terminal/deploy_plans";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, DeployPlan.class);
  }

  /** Returns a list of {@code DeployPlan} objects. */
  public static DeployPlanCollection list(Map<String, Object> params) throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /** Returns a list of {@code DeployPlan} objects. */
  public static DeployPlanCollection list(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = "/v1/terminal/deploy_plans";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, DeployPlanCollection.class);
  }

  /** Returns a list of {@code DeployPlan} objects. */
  public static DeployPlanCollection list(DeployPlanListParams params) throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /** Returns a list of {@code DeployPlan} objects. */
  public static DeployPlanCollection list(DeployPlanListParams params, RequestOptions options)
      throws StripeException {
    String path = "/v1/terminal/deploy_plans";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, DeployPlanCollection.class);
  }

  /** Moving {@code DeployPlan} to paused state. */
  public DeployPlan pause() throws StripeException {
    return pause((Map<String, Object>) null, (RequestOptions) null);
  }

  /** Moving {@code DeployPlan} to paused state. */
  public DeployPlan pause(RequestOptions options) throws StripeException {
    return pause((Map<String, Object>) null, options);
  }

  /** Moving {@code DeployPlan} to paused state. */
  public DeployPlan pause(Map<String, Object> params) throws StripeException {
    return pause(params, (RequestOptions) null);
  }

  /** Moving {@code DeployPlan} to paused state. */
  public DeployPlan pause(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/terminal/deploy_plans/%s/pause", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, DeployPlan.class);
  }

  /** Moving {@code DeployPlan} to paused state. */
  public DeployPlan pause(DeployPlanPauseParams params) throws StripeException {
    return pause(params, (RequestOptions) null);
  }

  /** Moving {@code DeployPlan} to paused state. */
  public DeployPlan pause(DeployPlanPauseParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/terminal/deploy_plans/%s/pause", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, DeployPlan.class);
  }

  /** Retrieve a {@code DeployPlan} object. */
  public static DeployPlan retrieve(String deployPlan) throws StripeException {
    return retrieve(deployPlan, (Map<String, Object>) null, (RequestOptions) null);
  }

  /** Retrieve a {@code DeployPlan} object. */
  public static DeployPlan retrieve(String deployPlan, RequestOptions options)
      throws StripeException {
    return retrieve(deployPlan, (Map<String, Object>) null, options);
  }

  /** Retrieve a {@code DeployPlan} object. */
  public static DeployPlan retrieve(
      String deployPlan, Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/terminal/deploy_plans/%s", ApiResource.urlEncodeId(deployPlan));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, DeployPlan.class);
  }

  /** Retrieve a {@code DeployPlan} object. */
  public static DeployPlan retrieve(
      String deployPlan, DeployPlanRetrieveParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/terminal/deploy_plans/%s", ApiResource.urlEncodeId(deployPlan));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, DeployPlan.class);
  }

  /** Rollout state info. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class ActivatedRolloutStage extends StripeObject {
    /** Time at which the rollout stage completed. Measured in seconds since the Unix epoch. */
    @SerializedName("completed_at")
    Long completedAt;

    /**
     * Total number of devices in deploy group checking for updates since this stage was activated.
     */
    @SerializedName("connected_device_count")
    Long connectedDeviceCount;

    /** Total number of devices served for this deploy plan. */
    @SerializedName("cumulative_served_device_count")
    Long cumulativeServedDeviceCount;

    /** Percent value of stage from rollout plan. */
    @SerializedName("rollout_percent")
    Long rolloutPercent;

    /**
     * Total number of devices in deploy group served updates from this deploy plan since the stage
     * was activated.
     */
    @SerializedName("served_device_count")
    Long servedDeviceCount;

    /** Time at which the rollout stage started. Measured in seconds since the Unix epoch. */
    @SerializedName("started_at")
    Long startedAt;
  }

  /** Rollout state info. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class CurrentRolloutStage extends StripeObject {
    /** Time at which the rollout stage completed. Measured in seconds since the Unix epoch. */
    @SerializedName("completed_at")
    Long completedAt;

    /**
     * Total number of devices in deploy group checking for updates since this stage was activated.
     */
    @SerializedName("connected_device_count")
    Long connectedDeviceCount;

    /** Total number of devices served for this deploy plan. */
    @SerializedName("cumulative_served_device_count")
    Long cumulativeServedDeviceCount;

    /** Percent value of stage from rollout plan. */
    @SerializedName("rollout_percent")
    Long rolloutPercent;

    /**
     * Total number of devices in deploy group served updates from this deploy plan since the stage
     * was activated.
     */
    @SerializedName("served_device_count")
    Long servedDeviceCount;

    /** Time at which the rollout stage started. Measured in seconds since the Unix epoch. */
    @SerializedName("started_at")
    Long startedAt;
  }

  /** Installation status for an asset version in the deploy plan. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class InstallDeployStatus extends StripeObject {
    /** Device asset version id this status associated to. */
    @SerializedName("device_asset_version")
    String deviceAssetVersion;

    @SerializedName("progress")
    Progress progress;

    /**
     * For more details about Progress, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Progress extends StripeObject {
      /** The number of devices on which the asset version was successfully installed. */
      @SerializedName("applied")
      Long applied;

      /** The number of devices on which the asset version failed to install. */
      @SerializedName("error")
      Long error;

      /** The number of devices that have not yet checked the Terminal backend for updates. */
      @SerializedName("pending")
      Long pending;

      /** The number of devices to which the asset version has been served. */
      @SerializedName("served")
      Long served;
    }
  }

  /** Mandatory update configuration for a deploy plan. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class MandatoryUpdateConfiguration extends StripeObject {
    /** Configuration for updates that become mandatory at a specified future time. */
    @SerializedName("deferred")
    Deferred deferred;

    /** Configuration for updates that become mandatory immediately. */
    @SerializedName("immediate")
    Map<String, Object> immediate;

    /** Configuration for updates that never become mandatory. */
    @SerializedName("never")
    Map<String, Object> never;

    /**
     * The type of mandatory update configuration.
     *
     * <p>One of {@code deferred}, {@code immediate}, or {@code never}.
     */
    @SerializedName("type")
    String type;

    /** Configuration for updates that become mandatory at a specified future time. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Deferred extends StripeObject {
      /**
       * A timestamp (measured in seconds since the Unix epoch) representing when the updates should
       * be enforced.
       */
      @SerializedName("mandatory_at")
      Long mandatoryAt;
    }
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

  /** Uninstallation status for an asset in the deploy plan. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class UninstallDeployStatus extends StripeObject {
    /** Device asset id this status associated to. */
    @SerializedName("device_asset")
    String deviceAsset;

    @SerializedName("progress")
    Progress progress;

    /**
     * For more details about Progress, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Progress extends StripeObject {
      /** The number of devices on which the asset was successfully uninstalled. */
      @SerializedName("applied")
      Long applied;

      /** The number of devices on which the asset failed to uninstall. */
      @SerializedName("error")
      Long error;

      /**
       * The number of devices that have not yet checked the Terminal backend for the asset
       * uninstallation request.
       */
      @SerializedName("pending")
      Long pending;

      /** The number of devices to which the asset uninstallation request has been served. */
      @SerializedName("served")
      Long served;
    }
  }
}
