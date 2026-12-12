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
public class DeviceDeployGroupCreateParams extends ApiRequestParams {
  /** <strong>Required.</strong> List of compatible device types for this device deploy group. */
  @SerializedName("compatible_device_types")
  List<DeviceDeployGroupCreateParams.CompatibleDeviceType> compatibleDeviceTypes;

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

  /** Whether or not this is the default device deploy group. */
  @SerializedName("is_default")
  Boolean isDefault;

  /** <strong>Required.</strong> Name of the device deploy group. */
  @SerializedName("name")
  String name;

  private DeviceDeployGroupCreateParams(
      List<DeviceDeployGroupCreateParams.CompatibleDeviceType> compatibleDeviceTypes,
      List<String> expand,
      Map<String, Object> extraParams,
      Boolean isDefault,
      String name) {
    this.compatibleDeviceTypes = compatibleDeviceTypes;
    this.expand = expand;
    this.extraParams = extraParams;
    this.isDefault = isDefault;
    this.name = name;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private List<DeviceDeployGroupCreateParams.CompatibleDeviceType> compatibleDeviceTypes;

    private List<String> expand;

    private Map<String, Object> extraParams;

    private Boolean isDefault;

    private String name;

    /** Finalize and obtain parameter instance from this builder. */
    public DeviceDeployGroupCreateParams build() {
      return new DeviceDeployGroupCreateParams(
          this.compatibleDeviceTypes, this.expand, this.extraParams, this.isDefault, this.name);
    }

    /**
     * Add an element to `compatibleDeviceTypes` list. A list is initialized for the first
     * `add/addAll` call, and subsequent calls adds additional elements to the original list. See
     * {@link DeviceDeployGroupCreateParams#compatibleDeviceTypes} for the field documentation.
     */
    public Builder addCompatibleDeviceType(
        DeviceDeployGroupCreateParams.CompatibleDeviceType element) {
      if (this.compatibleDeviceTypes == null) {
        this.compatibleDeviceTypes = new ArrayList<>();
      }
      this.compatibleDeviceTypes.add(element);
      return this;
    }

    /**
     * Add all elements to `compatibleDeviceTypes` list. A list is initialized for the first
     * `add/addAll` call, and subsequent calls adds additional elements to the original list. See
     * {@link DeviceDeployGroupCreateParams#compatibleDeviceTypes} for the field documentation.
     */
    public Builder addAllCompatibleDeviceType(
        List<DeviceDeployGroupCreateParams.CompatibleDeviceType> elements) {
      if (this.compatibleDeviceTypes == null) {
        this.compatibleDeviceTypes = new ArrayList<>();
      }
      this.compatibleDeviceTypes.addAll(elements);
      return this;
    }

    /**
     * Add an element to `expand` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * DeviceDeployGroupCreateParams#expand} for the field documentation.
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
     * DeviceDeployGroupCreateParams#expand} for the field documentation.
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
     * DeviceDeployGroupCreateParams#extraParams} for the field documentation.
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
     * See {@link DeviceDeployGroupCreateParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /** Whether or not this is the default device deploy group. */
    public Builder setIsDefault(Boolean isDefault) {
      this.isDefault = isDefault;
      return this;
    }

    /** <strong>Required.</strong> Name of the device deploy group. */
    public Builder setName(String name) {
      this.name = name;
      return this;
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
