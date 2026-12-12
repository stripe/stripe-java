// File generated from our OpenAPI spec
package com.stripe.param.terminal;

import com.google.gson.annotations.SerializedName;
import com.stripe.net.ApiRequestParams;
import com.stripe.param.common.EmptyParam;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class DeviceAssetVersionCreateParams extends ApiRequestParams {
  /** Field that contains app review related data. */
  @SerializedName("app_review")
  AppReview appReview;

  /** <strong>Required.</strong> List of compatible device types for this object */
  @SerializedName("compatible_device_types")
  List<DeviceAssetVersionCreateParams.CompatibleDeviceType> compatibleDeviceTypes;

  /** <strong>Required.</strong> ID of this object's DeviceAsset */
  @SerializedName("device_asset")
  String deviceAsset;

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

  /** <strong>Required.</strong> ID of File object used to create this object */
  @SerializedName("file")
  String file;

  private DeviceAssetVersionCreateParams(
      AppReview appReview,
      List<DeviceAssetVersionCreateParams.CompatibleDeviceType> compatibleDeviceTypes,
      String deviceAsset,
      List<String> expand,
      Map<String, Object> extraParams,
      String file) {
    this.appReview = appReview;
    this.compatibleDeviceTypes = compatibleDeviceTypes;
    this.deviceAsset = deviceAsset;
    this.expand = expand;
    this.extraParams = extraParams;
    this.file = file;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private AppReview appReview;

    private List<DeviceAssetVersionCreateParams.CompatibleDeviceType> compatibleDeviceTypes;

    private String deviceAsset;

    private List<String> expand;

    private Map<String, Object> extraParams;

    private String file;

    /** Finalize and obtain parameter instance from this builder. */
    public DeviceAssetVersionCreateParams build() {
      return new DeviceAssetVersionCreateParams(
          this.appReview,
          this.compatibleDeviceTypes,
          this.deviceAsset,
          this.expand,
          this.extraParams,
          this.file);
    }

    /** Field that contains app review related data. */
    public Builder setAppReview(DeviceAssetVersionCreateParams.AppReview appReview) {
      this.appReview = appReview;
      return this;
    }

    /**
     * Add an element to `compatibleDeviceTypes` list. A list is initialized for the first
     * `add/addAll` call, and subsequent calls adds additional elements to the original list. See
     * {@link DeviceAssetVersionCreateParams#compatibleDeviceTypes} for the field documentation.
     */
    public Builder addCompatibleDeviceType(
        DeviceAssetVersionCreateParams.CompatibleDeviceType element) {
      if (this.compatibleDeviceTypes == null) {
        this.compatibleDeviceTypes = new ArrayList<>();
      }
      this.compatibleDeviceTypes.add(element);
      return this;
    }

    /**
     * Add all elements to `compatibleDeviceTypes` list. A list is initialized for the first
     * `add/addAll` call, and subsequent calls adds additional elements to the original list. See
     * {@link DeviceAssetVersionCreateParams#compatibleDeviceTypes} for the field documentation.
     */
    public Builder addAllCompatibleDeviceType(
        List<DeviceAssetVersionCreateParams.CompatibleDeviceType> elements) {
      if (this.compatibleDeviceTypes == null) {
        this.compatibleDeviceTypes = new ArrayList<>();
      }
      this.compatibleDeviceTypes.addAll(elements);
      return this;
    }

    /** <strong>Required.</strong> ID of this object's DeviceAsset */
    public Builder setDeviceAsset(String deviceAsset) {
      this.deviceAsset = deviceAsset;
      return this;
    }

    /**
     * Add an element to `expand` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * DeviceAssetVersionCreateParams#expand} for the field documentation.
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
     * DeviceAssetVersionCreateParams#expand} for the field documentation.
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
     * DeviceAssetVersionCreateParams#extraParams} for the field documentation.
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
     * See {@link DeviceAssetVersionCreateParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /** <strong>Required.</strong> ID of File object used to create this object */
    public Builder setFile(String file) {
      this.file = file;
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class AppReview {
    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** Optional instructions and test credentials for the app reviewer to complete review. */
    @SerializedName("instructions")
    Object instructions;

    private AppReview(Map<String, Object> extraParams, Object instructions) {
      this.extraParams = extraParams;
      this.instructions = instructions;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Map<String, Object> extraParams;

      private Object instructions;

      /** Finalize and obtain parameter instance from this builder. */
      public DeviceAssetVersionCreateParams.AppReview build() {
        return new DeviceAssetVersionCreateParams.AppReview(this.extraParams, this.instructions);
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * DeviceAssetVersionCreateParams.AppReview#extraParams} for the field documentation.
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
       * See {@link DeviceAssetVersionCreateParams.AppReview#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** Optional instructions and test credentials for the app reviewer to complete review. */
      public Builder setInstructions(String instructions) {
        this.instructions = instructions;
        return this;
      }

      /** Optional instructions and test credentials for the app reviewer to complete review. */
      public Builder setInstructions(EmptyParam instructions) {
        this.instructions = instructions;
        return this;
      }
    }
  }

  public enum CompatibleDeviceType implements ApiRequestParams.EnumParam {
    @SerializedName("stripe_s700")
    STRIPE_S700("stripe_s700"),

    @SerializedName("stripe_s700_devkit")
    STRIPE_S700_DEVKIT("stripe_s700_devkit"),

    @SerializedName("stripe_s710")
    STRIPE_S710("stripe_s710"),

    @SerializedName("stripe_s710_devkit")
    STRIPE_S710_DEVKIT("stripe_s710_devkit"),

    @SerializedName("stripe_t600")
    STRIPE_T600("stripe_t600"),

    @SerializedName("stripe_t600_devkit")
    STRIPE_T600_DEVKIT("stripe_t600_devkit"),

    @SerializedName("verifone_ux700")
    VERIFONE_UX700("verifone_ux700"),

    @SerializedName("verifone_ux700_devkit")
    VERIFONE_UX700_DEVKIT("verifone_ux700_devkit"),

    @SerializedName("verifone_v660p")
    VERIFONE_V660P("verifone_v660p"),

    @SerializedName("verifone_v660p_devkit")
    VERIFONE_V660P_DEVKIT("verifone_v660p_devkit");

    @Getter(onMethod_ = {@Override})
    private final String value;

    CompatibleDeviceType(String value) {
      this.value = value;
    }
  }
}
