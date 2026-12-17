// File generated from our OpenAPI spec
package com.stripe.param.terminal;

import com.google.gson.annotations.SerializedName;
import com.stripe.net.ApiRequestParams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class DeployPlanCreateParams extends ApiRequestParams {
  /** Detailed explanation about changes introduced in the deploy plan. */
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

  /** <strong>Required.</strong> The ID of DeviceDeployGroup to deploy asset versions to */
  @SerializedName("device_deploy_group")
  String deviceDeployGroup;

  /** Specifies which fields in the response should be expanded. */
  @SerializedName("expand")
  List<String> expand;

  /**
   * Map of extra parameters for custom features not available in this client library. The content
   * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
   * key/value pair is serialized as if the key is a root-level field (serialized) name in this
   * param object. Effectively, this map is flattened to its parent instance.
   */
  @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
  Map<String, Object> extraParams;

  /**
   * <strong>Required.</strong> An object representing when updates should be enforced. Set {@code
   * type} to {@code immediate}, {@code deferred}, or {@code never}.
   */
  @SerializedName("mandatory_update_configuration")
  MandatoryUpdateConfiguration mandatoryUpdateConfiguration;

  /** Brief explanation about changes introduced in the deploy plan. */
  @SerializedName("name")
  String name;

  /** Preferred device assets to use for the deployment. */
  @SerializedName("preferred_device_assets")
  PreferredDeviceAssets preferredDeviceAssets;

  /** Percentages that deploy plan should go through during rollout. */
  @SerializedName("rollout_percentages")
  List<Long> rolloutPercentages;

  private DeployPlanCreateParams(
      String description,
      List<String> deviceAssetVersionsToInstall,
      List<String> deviceAssetsToUninstall,
      String deviceDeployGroup,
      List<String> expand,
      Map<String, Object> extraParams,
      MandatoryUpdateConfiguration mandatoryUpdateConfiguration,
      String name,
      PreferredDeviceAssets preferredDeviceAssets,
      List<Long> rolloutPercentages) {
    this.description = description;
    this.deviceAssetVersionsToInstall = deviceAssetVersionsToInstall;
    this.deviceAssetsToUninstall = deviceAssetsToUninstall;
    this.deviceDeployGroup = deviceDeployGroup;
    this.expand = expand;
    this.extraParams = extraParams;
    this.mandatoryUpdateConfiguration = mandatoryUpdateConfiguration;
    this.name = name;
    this.preferredDeviceAssets = preferredDeviceAssets;
    this.rolloutPercentages = rolloutPercentages;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private String description;

    private List<String> deviceAssetVersionsToInstall;

    private List<String> deviceAssetsToUninstall;

    private String deviceDeployGroup;

    private List<String> expand;

    private Map<String, Object> extraParams;

    private MandatoryUpdateConfiguration mandatoryUpdateConfiguration;

    private String name;

    private PreferredDeviceAssets preferredDeviceAssets;

    private List<Long> rolloutPercentages;

    /** Finalize and obtain parameter instance from this builder. */
    public DeployPlanCreateParams build() {
      return new DeployPlanCreateParams(
          this.description,
          this.deviceAssetVersionsToInstall,
          this.deviceAssetsToUninstall,
          this.deviceDeployGroup,
          this.expand,
          this.extraParams,
          this.mandatoryUpdateConfiguration,
          this.name,
          this.preferredDeviceAssets,
          this.rolloutPercentages);
    }

    /** Detailed explanation about changes introduced in the deploy plan. */
    public Builder setDescription(String description) {
      this.description = description;
      return this;
    }

    /**
     * Add an element to `deviceAssetVersionsToInstall` list. A list is initialized for the first
     * `add/addAll` call, and subsequent calls adds additional elements to the original list. See
     * {@link DeployPlanCreateParams#deviceAssetVersionsToInstall} for the field documentation.
     */
    public Builder addDeviceAssetVersionsToInstall(String element) {
      if (this.deviceAssetVersionsToInstall == null) {
        this.deviceAssetVersionsToInstall = new ArrayList<>();
      }
      this.deviceAssetVersionsToInstall.add(element);
      return this;
    }

    /**
     * Add all elements to `deviceAssetVersionsToInstall` list. A list is initialized for the first
     * `add/addAll` call, and subsequent calls adds additional elements to the original list. See
     * {@link DeployPlanCreateParams#deviceAssetVersionsToInstall} for the field documentation.
     */
    public Builder addAllDeviceAssetVersionsToInstall(List<String> elements) {
      if (this.deviceAssetVersionsToInstall == null) {
        this.deviceAssetVersionsToInstall = new ArrayList<>();
      }
      this.deviceAssetVersionsToInstall.addAll(elements);
      return this;
    }

    /**
     * Add an element to `deviceAssetsToUninstall` list. A list is initialized for the first
     * `add/addAll` call, and subsequent calls adds additional elements to the original list. See
     * {@link DeployPlanCreateParams#deviceAssetsToUninstall} for the field documentation.
     */
    public Builder addDeviceAssetsToUninstall(String element) {
      if (this.deviceAssetsToUninstall == null) {
        this.deviceAssetsToUninstall = new ArrayList<>();
      }
      this.deviceAssetsToUninstall.add(element);
      return this;
    }

    /**
     * Add all elements to `deviceAssetsToUninstall` list. A list is initialized for the first
     * `add/addAll` call, and subsequent calls adds additional elements to the original list. See
     * {@link DeployPlanCreateParams#deviceAssetsToUninstall} for the field documentation.
     */
    public Builder addAllDeviceAssetsToUninstall(List<String> elements) {
      if (this.deviceAssetsToUninstall == null) {
        this.deviceAssetsToUninstall = new ArrayList<>();
      }
      this.deviceAssetsToUninstall.addAll(elements);
      return this;
    }

    /** <strong>Required.</strong> The ID of DeviceDeployGroup to deploy asset versions to */
    public Builder setDeviceDeployGroup(String deviceDeployGroup) {
      this.deviceDeployGroup = deviceDeployGroup;
      return this;
    }

    /**
     * Add an element to `expand` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * DeployPlanCreateParams#expand} for the field documentation.
     */
    public Builder addExpand(String element) {
      if (this.expand == null) {
        this.expand = new ArrayList<>();
      }
      this.expand.add(element);
      return this;
    }

    /**
     * Add all elements to `expand` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * DeployPlanCreateParams#expand} for the field documentation.
     */
    public Builder addAllExpand(List<String> elements) {
      if (this.expand == null) {
        this.expand = new ArrayList<>();
      }
      this.expand.addAll(elements);
      return this;
    }

    /**
     * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
     * call, and subsequent calls add additional key/value pairs to the original map. See {@link
     * DeployPlanCreateParams#extraParams} for the field documentation.
     */
    public Builder putExtraParam(String key, Object value) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.put(key, value);
      return this;
    }

    /**
     * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
     * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
     * See {@link DeployPlanCreateParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /**
     * <strong>Required.</strong> An object representing when updates should be enforced. Set {@code
     * type} to {@code immediate}, {@code deferred}, or {@code never}.
     */
    public Builder setMandatoryUpdateConfiguration(
        DeployPlanCreateParams.MandatoryUpdateConfiguration mandatoryUpdateConfiguration) {
      this.mandatoryUpdateConfiguration = mandatoryUpdateConfiguration;
      return this;
    }

    /** Brief explanation about changes introduced in the deploy plan. */
    public Builder setName(String name) {
      this.name = name;
      return this;
    }

    /** Preferred device assets to use for the deployment. */
    public Builder setPreferredDeviceAssets(
        DeployPlanCreateParams.PreferredDeviceAssets preferredDeviceAssets) {
      this.preferredDeviceAssets = preferredDeviceAssets;
      return this;
    }

    /**
     * Add an element to `rolloutPercentages` list. A list is initialized for the first `add/addAll`
     * call, and subsequent calls adds additional elements to the original list. See {@link
     * DeployPlanCreateParams#rolloutPercentages} for the field documentation.
     */
    public Builder addRolloutPercentage(Long element) {
      if (this.rolloutPercentages == null) {
        this.rolloutPercentages = new ArrayList<>();
      }
      this.rolloutPercentages.add(element);
      return this;
    }

    /**
     * Add all elements to `rolloutPercentages` list. A list is initialized for the first
     * `add/addAll` call, and subsequent calls adds additional elements to the original list. See
     * {@link DeployPlanCreateParams#rolloutPercentages} for the field documentation.
     */
    public Builder addAllRolloutPercentage(List<Long> elements) {
      if (this.rolloutPercentages == null) {
        this.rolloutPercentages = new ArrayList<>();
      }
      this.rolloutPercentages.addAll(elements);
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class MandatoryUpdateConfiguration {
    /** Configuration for updates that become mandatory at a specified future time. */
    @SerializedName("deferred")
    Deferred deferred;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** Configuration for updates that become mandatory immediately. */
    @SerializedName("immediate")
    Immediate immediate;

    /** Configuration for updates that never become mandatory. */
    @SerializedName("never")
    Never never;

    /** <strong>Required.</strong> The type of mandatory update configuration. */
    @SerializedName("type")
    Type type;

    private MandatoryUpdateConfiguration(
        Deferred deferred,
        Map<String, Object> extraParams,
        Immediate immediate,
        Never never,
        Type type) {
      this.deferred = deferred;
      this.extraParams = extraParams;
      this.immediate = immediate;
      this.never = never;
      this.type = type;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Deferred deferred;

      private Map<String, Object> extraParams;

      private Immediate immediate;

      private Never never;

      private Type type;

      /** Finalize and obtain parameter instance from this builder. */
      public DeployPlanCreateParams.MandatoryUpdateConfiguration build() {
        return new DeployPlanCreateParams.MandatoryUpdateConfiguration(
            this.deferred, this.extraParams, this.immediate, this.never, this.type);
      }

      /** Configuration for updates that become mandatory at a specified future time. */
      public Builder setDeferred(
          DeployPlanCreateParams.MandatoryUpdateConfiguration.Deferred deferred) {
        this.deferred = deferred;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * DeployPlanCreateParams.MandatoryUpdateConfiguration#extraParams} for the field
       * documentation.
       */
      public Builder putExtraParam(String key, Object value) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.put(key, value);
        return this;
      }

      /**
       * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
       * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
       * See {@link DeployPlanCreateParams.MandatoryUpdateConfiguration#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** Configuration for updates that become mandatory immediately. */
      public Builder setImmediate(
          DeployPlanCreateParams.MandatoryUpdateConfiguration.Immediate immediate) {
        this.immediate = immediate;
        return this;
      }

      /** Configuration for updates that never become mandatory. */
      public Builder setNever(DeployPlanCreateParams.MandatoryUpdateConfiguration.Never never) {
        this.never = never;
        return this;
      }

      /** <strong>Required.</strong> The type of mandatory update configuration. */
      public Builder setType(DeployPlanCreateParams.MandatoryUpdateConfiguration.Type type) {
        this.type = type;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Deferred {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * <strong>Required.</strong> A timestamp (measured in seconds since the Unix epoch)
       * representing when the updates should be enforced.
       */
      @SerializedName("mandatory_at")
      Long mandatoryAt;

      private Deferred(Map<String, Object> extraParams, Long mandatoryAt) {
        this.extraParams = extraParams;
        this.mandatoryAt = mandatoryAt;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private Long mandatoryAt;

        /** Finalize and obtain parameter instance from this builder. */
        public DeployPlanCreateParams.MandatoryUpdateConfiguration.Deferred build() {
          return new DeployPlanCreateParams.MandatoryUpdateConfiguration.Deferred(
              this.extraParams, this.mandatoryAt);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link DeployPlanCreateParams.MandatoryUpdateConfiguration.Deferred#extraParams}
         * for the field documentation.
         */
        public Builder putExtraParam(String key, Object value) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.put(key, value);
          return this;
        }

        /**
         * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link DeployPlanCreateParams.MandatoryUpdateConfiguration.Deferred#extraParams}
         * for the field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /**
         * <strong>Required.</strong> A timestamp (measured in seconds since the Unix epoch)
         * representing when the updates should be enforced.
         */
        public Builder setMandatoryAt(Long mandatoryAt) {
          this.mandatoryAt = mandatoryAt;
          return this;
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Immediate {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      private Immediate(Map<String, Object> extraParams) {
        this.extraParams = extraParams;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        /** Finalize and obtain parameter instance from this builder. */
        public DeployPlanCreateParams.MandatoryUpdateConfiguration.Immediate build() {
          return new DeployPlanCreateParams.MandatoryUpdateConfiguration.Immediate(
              this.extraParams);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link
         * DeployPlanCreateParams.MandatoryUpdateConfiguration.Immediate#extraParams} for the field
         * documentation.
         */
        public Builder putExtraParam(String key, Object value) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.put(key, value);
          return this;
        }

        /**
         * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link
         * DeployPlanCreateParams.MandatoryUpdateConfiguration.Immediate#extraParams} for the field
         * documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Never {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      private Never(Map<String, Object> extraParams) {
        this.extraParams = extraParams;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        /** Finalize and obtain parameter instance from this builder. */
        public DeployPlanCreateParams.MandatoryUpdateConfiguration.Never build() {
          return new DeployPlanCreateParams.MandatoryUpdateConfiguration.Never(this.extraParams);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link DeployPlanCreateParams.MandatoryUpdateConfiguration.Never#extraParams}
         * for the field documentation.
         */
        public Builder putExtraParam(String key, Object value) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.put(key, value);
          return this;
        }

        /**
         * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link DeployPlanCreateParams.MandatoryUpdateConfiguration.Never#extraParams}
         * for the field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }
      }
    }

    public enum Type implements ApiRequestParams.EnumParam {
      @SerializedName("deferred")
      DEFERRED("deferred"),

      @SerializedName("immediate")
      IMMEDIATE("immediate"),

      @SerializedName("never")
      NEVER("never");

      @Getter(onMethod_ = {@Override})
      private final String value;

      Type(String value) {
        this.value = value;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class PreferredDeviceAssets {
    /** <strong>Required.</strong> Preferred Android APK device assets */
    @SerializedName("android_apk")
    AndroidApk androidApk;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    private PreferredDeviceAssets(AndroidApk androidApk, Map<String, Object> extraParams) {
      this.androidApk = androidApk;
      this.extraParams = extraParams;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private AndroidApk androidApk;

      private Map<String, Object> extraParams;

      /** Finalize and obtain parameter instance from this builder. */
      public DeployPlanCreateParams.PreferredDeviceAssets build() {
        return new DeployPlanCreateParams.PreferredDeviceAssets(this.androidApk, this.extraParams);
      }

      /** <strong>Required.</strong> Preferred Android APK device assets */
      public Builder setAndroidApk(
          DeployPlanCreateParams.PreferredDeviceAssets.AndroidApk androidApk) {
        this.androidApk = androidApk;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * DeployPlanCreateParams.PreferredDeviceAssets#extraParams} for the field documentation.
       */
      public Builder putExtraParam(String key, Object value) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.put(key, value);
        return this;
      }

      /**
       * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
       * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
       * See {@link DeployPlanCreateParams.PreferredDeviceAssets#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class AndroidApk {
      /** ID of the DeviceAsset for the app that launches automatically when the device starts. */
      @SerializedName("default_launch_app")
      String defaultLaunchApp;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      private AndroidApk(String defaultLaunchApp, Map<String, Object> extraParams) {
        this.defaultLaunchApp = defaultLaunchApp;
        this.extraParams = extraParams;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private String defaultLaunchApp;

        private Map<String, Object> extraParams;

        /** Finalize and obtain parameter instance from this builder. */
        public DeployPlanCreateParams.PreferredDeviceAssets.AndroidApk build() {
          return new DeployPlanCreateParams.PreferredDeviceAssets.AndroidApk(
              this.defaultLaunchApp, this.extraParams);
        }

        /** ID of the DeviceAsset for the app that launches automatically when the device starts. */
        public Builder setDefaultLaunchApp(String defaultLaunchApp) {
          this.defaultLaunchApp = defaultLaunchApp;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link DeployPlanCreateParams.PreferredDeviceAssets.AndroidApk#extraParams} for
         * the field documentation.
         */
        public Builder putExtraParam(String key, Object value) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.put(key, value);
          return this;
        }

        /**
         * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link DeployPlanCreateParams.PreferredDeviceAssets.AndroidApk#extraParams} for
         * the field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }
      }
    }
  }
}
