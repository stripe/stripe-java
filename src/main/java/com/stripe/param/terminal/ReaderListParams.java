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
public class ReaderListParams extends ApiRequestParams {
  /** Filters readers by deployment details. */
  @SerializedName("deployment_details")
  DeploymentDetails deploymentDetails;

  /** Filters readers by device deploy group. */
  @SerializedName("device_deploy_group")
  String deviceDeployGroup;

  /** Filters readers by device health. */
  @SerializedName("device_health")
  DeviceHealth deviceHealth;

  /** Filters readers by a device health condition type. */
  @SerializedName("device_health_details")
  DeviceHealthDetails deviceHealthDetails;

  /** Filters readers by device type. */
  @SerializedName("device_type")
  DeviceType deviceType;

  /**
   * A cursor for use in pagination. {@code ending_before} is an object ID that defines your place
   * in the list. For instance, if you make a list request and receive 100 objects, starting with
   * {@code obj_bar}, your subsequent call can include {@code ending_before=obj_bar} in order to
   * fetch the previous page of the list.
   */
  @SerializedName("ending_before")
  String endingBefore;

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
   * A limit on the number of objects to be returned. Limit can range between 1 and 100, and the
   * default is 10.
   */
  @SerializedName("limit")
  Long limit;

  /** A location ID to filter the response list to only readers at the specific location. */
  @SerializedName("location")
  String location;

  /** Filters readers by serial number. */
  @SerializedName("serial_number")
  String serialNumber;

  /**
   * A cursor for use in pagination. {@code starting_after} is an object ID that defines your place
   * in the list. For instance, if you make a list request and receive 100 objects, ending with
   * {@code obj_foo}, your subsequent call can include {@code starting_after=obj_foo} in order to
   * fetch the next page of the list.
   */
  @SerializedName("starting_after")
  String startingAfter;

  /** A status filter to filter readers to only offline or online readers. */
  @SerializedName("status")
  Status status;

  private ReaderListParams(
      DeploymentDetails deploymentDetails,
      String deviceDeployGroup,
      DeviceHealth deviceHealth,
      DeviceHealthDetails deviceHealthDetails,
      DeviceType deviceType,
      String endingBefore,
      List<String> expand,
      Map<String, Object> extraParams,
      Long limit,
      String location,
      String serialNumber,
      String startingAfter,
      Status status) {
    this.deploymentDetails = deploymentDetails;
    this.deviceDeployGroup = deviceDeployGroup;
    this.deviceHealth = deviceHealth;
    this.deviceHealthDetails = deviceHealthDetails;
    this.deviceType = deviceType;
    this.endingBefore = endingBefore;
    this.expand = expand;
    this.extraParams = extraParams;
    this.limit = limit;
    this.location = location;
    this.serialNumber = serialNumber;
    this.startingAfter = startingAfter;
    this.status = status;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private DeploymentDetails deploymentDetails;

    private String deviceDeployGroup;

    private DeviceHealth deviceHealth;

    private DeviceHealthDetails deviceHealthDetails;

    private DeviceType deviceType;

    private String endingBefore;

    private List<String> expand;

    private Map<String, Object> extraParams;

    private Long limit;

    private String location;

    private String serialNumber;

    private String startingAfter;

    private Status status;

    /** Finalize and obtain parameter instance from this builder. */
    public ReaderListParams build() {
      return new ReaderListParams(
          this.deploymentDetails,
          this.deviceDeployGroup,
          this.deviceHealth,
          this.deviceHealthDetails,
          this.deviceType,
          this.endingBefore,
          this.expand,
          this.extraParams,
          this.limit,
          this.location,
          this.serialNumber,
          this.startingAfter,
          this.status);
    }

    /** Filters readers by deployment details. */
    public Builder setDeploymentDetails(ReaderListParams.DeploymentDetails deploymentDetails) {
      this.deploymentDetails = deploymentDetails;
      return this;
    }

    /** Filters readers by device deploy group. */
    public Builder setDeviceDeployGroup(String deviceDeployGroup) {
      this.deviceDeployGroup = deviceDeployGroup;
      return this;
    }

    /** Filters readers by device health. */
    public Builder setDeviceHealth(ReaderListParams.DeviceHealth deviceHealth) {
      this.deviceHealth = deviceHealth;
      return this;
    }

    /** Filters readers by a device health condition type. */
    public Builder setDeviceHealthDetails(
        ReaderListParams.DeviceHealthDetails deviceHealthDetails) {
      this.deviceHealthDetails = deviceHealthDetails;
      return this;
    }

    /** Filters readers by device type. */
    public Builder setDeviceType(ReaderListParams.DeviceType deviceType) {
      this.deviceType = deviceType;
      return this;
    }

    /**
     * A cursor for use in pagination. {@code ending_before} is an object ID that defines your place
     * in the list. For instance, if you make a list request and receive 100 objects, starting with
     * {@code obj_bar}, your subsequent call can include {@code ending_before=obj_bar} in order to
     * fetch the previous page of the list.
     */
    public Builder setEndingBefore(String endingBefore) {
      this.endingBefore = endingBefore;
      return this;
    }

    /**
     * Add an element to `expand` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * ReaderListParams#expand} for the field documentation.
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
     * ReaderListParams#expand} for the field documentation.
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
     * ReaderListParams#extraParams} for the field documentation.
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
     * See {@link ReaderListParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /**
     * A limit on the number of objects to be returned. Limit can range between 1 and 100, and the
     * default is 10.
     */
    public Builder setLimit(Long limit) {
      this.limit = limit;
      return this;
    }

    /** A location ID to filter the response list to only readers at the specific location. */
    public Builder setLocation(String location) {
      this.location = location;
      return this;
    }

    /** Filters readers by serial number. */
    public Builder setSerialNumber(String serialNumber) {
      this.serialNumber = serialNumber;
      return this;
    }

    /**
     * A cursor for use in pagination. {@code starting_after} is an object ID that defines your
     * place in the list. For instance, if you make a list request and receive 100 objects, ending
     * with {@code obj_foo}, your subsequent call can include {@code starting_after=obj_foo} in
     * order to fetch the next page of the list.
     */
    public Builder setStartingAfter(String startingAfter) {
      this.startingAfter = startingAfter;
      return this;
    }

    /** A status filter to filter readers to only offline or online readers. */
    public Builder setStatus(ReaderListParams.Status status) {
      this.status = status;
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class DeploymentDetails {
    /** <strong>Required.</strong> Filters readers by deployment completion status */
    @SerializedName("completion_statuses")
    List<ReaderListParams.DeploymentDetails.CompletionStatus> completionStatuses;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    private DeploymentDetails(
        List<ReaderListParams.DeploymentDetails.CompletionStatus> completionStatuses,
        Map<String, Object> extraParams) {
      this.completionStatuses = completionStatuses;
      this.extraParams = extraParams;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private List<ReaderListParams.DeploymentDetails.CompletionStatus> completionStatuses;

      private Map<String, Object> extraParams;

      /** Finalize and obtain parameter instance from this builder. */
      public ReaderListParams.DeploymentDetails build() {
        return new ReaderListParams.DeploymentDetails(this.completionStatuses, this.extraParams);
      }

      /**
       * Add an element to `completionStatuses` list. A list is initialized for the first
       * `add/addAll` call, and subsequent calls adds additional elements to the original list. See
       * {@link ReaderListParams.DeploymentDetails#completionStatuses} for the field documentation.
       */
      public Builder addCompletionStatus(
          ReaderListParams.DeploymentDetails.CompletionStatus element) {
        if (this.completionStatuses == null) {
          this.completionStatuses = new ArrayList<>();
        }
        this.completionStatuses.add(element);
        return this;
      }

      /**
       * Add all elements to `completionStatuses` list. A list is initialized for the first
       * `add/addAll` call, and subsequent calls adds additional elements to the original list. See
       * {@link ReaderListParams.DeploymentDetails#completionStatuses} for the field documentation.
       */
      public Builder addAllCompletionStatus(
          List<ReaderListParams.DeploymentDetails.CompletionStatus> elements) {
        if (this.completionStatuses == null) {
          this.completionStatuses = new ArrayList<>();
        }
        this.completionStatuses.addAll(elements);
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * ReaderListParams.DeploymentDetails#extraParams} for the field documentation.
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
       * See {@link ReaderListParams.DeploymentDetails#extraParams} for the field documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }
    }

    public enum CompletionStatus implements ApiRequestParams.EnumParam {
      @SerializedName("deferred_battery_insufficient")
      DEFERRED_BATTERY_INSUFFICIENT("deferred_battery_insufficient"),

      @SerializedName("deferred_user")
      DEFERRED_USER("deferred_user"),

      @SerializedName("failed_download")
      FAILED_DOWNLOAD("failed_download"),

      @SerializedName("failed_install")
      FAILED_INSTALL("failed_install"),

      @SerializedName("failed_unknown")
      FAILED_UNKNOWN("failed_unknown"),

      @SerializedName("pending")
      PENDING("pending"),

      @SerializedName("served")
      SERVED("served"),

      @SerializedName("success")
      SUCCESS("success");

      @Getter(onMethod_ = {@Override})
      private final String value;

      CompletionStatus(String value) {
        this.value = value;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class DeviceHealthDetails {
    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** Filters readers by a device health condition type. */
    @SerializedName("type")
    Type type;

    private DeviceHealthDetails(Map<String, Object> extraParams, Type type) {
      this.extraParams = extraParams;
      this.type = type;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Map<String, Object> extraParams;

      private Type type;

      /** Finalize and obtain parameter instance from this builder. */
      public ReaderListParams.DeviceHealthDetails build() {
        return new ReaderListParams.DeviceHealthDetails(this.extraParams, this.type);
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * ReaderListParams.DeviceHealthDetails#extraParams} for the field documentation.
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
       * See {@link ReaderListParams.DeviceHealthDetails#extraParams} for the field documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** Filters readers by a device health condition type. */
      public Builder setType(ReaderListParams.DeviceHealthDetails.Type type) {
        this.type = type;
        return this;
      }
    }

    public enum Type implements ApiRequestParams.EnumParam {
      @SerializedName("unrecoverable_tamper")
      UNRECOVERABLE_TAMPER("unrecoverable_tamper");

      @Getter(onMethod_ = {@Override})
      private final String value;

      Type(String value) {
        this.value = value;
      }
    }
  }

  public enum DeviceHealth implements ApiRequestParams.EnumParam {
    @SerializedName("needs_attention")
    NEEDS_ATTENTION("needs_attention"),

    @SerializedName("no_issues_detected")
    NO_ISSUES_DETECTED("no_issues_detected"),

    @SerializedName("unavailable")
    UNAVAILABLE("unavailable");

    @Getter(onMethod_ = {@Override})
    private final String value;

    DeviceHealth(String value) {
      this.value = value;
    }
  }

  public enum DeviceType implements ApiRequestParams.EnumParam {
    @SerializedName("bbpos_chipper2x")
    BBPOS_CHIPPER2X("bbpos_chipper2x"),

    @SerializedName("bbpos_wisepad3")
    BBPOS_WISEPAD3("bbpos_wisepad3"),

    @SerializedName("bbpos_wisepos_e")
    BBPOS_WISEPOS_E("bbpos_wisepos_e"),

    @SerializedName("mobile_phone_reader")
    MOBILE_PHONE_READER("mobile_phone_reader"),

    @SerializedName("simulated_stripe_s700")
    SIMULATED_STRIPE_S700("simulated_stripe_s700"),

    @SerializedName("simulated_stripe_s710")
    SIMULATED_STRIPE_S710("simulated_stripe_s710"),

    @SerializedName("simulated_stripe_t600")
    SIMULATED_STRIPE_T600("simulated_stripe_t600"),

    @SerializedName("simulated_verifone_m425")
    SIMULATED_VERIFONE_M425("simulated_verifone_m425"),

    @SerializedName("simulated_verifone_p630")
    SIMULATED_VERIFONE_P630("simulated_verifone_p630"),

    @SerializedName("simulated_verifone_ux700")
    SIMULATED_VERIFONE_UX700("simulated_verifone_ux700"),

    @SerializedName("simulated_verifone_v660p")
    SIMULATED_VERIFONE_V660P("simulated_verifone_v660p"),

    @SerializedName("simulated_wisepos_e")
    SIMULATED_WISEPOS_E("simulated_wisepos_e"),

    @SerializedName("stripe_m2")
    STRIPE_M2("stripe_m2"),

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

    @SerializedName("verifone_P400")
    VERIFONE_P400("verifone_P400"),

    @SerializedName("verifone_m425")
    VERIFONE_M425("verifone_m425"),

    @SerializedName("verifone_p630")
    VERIFONE_P630("verifone_p630"),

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

    DeviceType(String value) {
      this.value = value;
    }
  }

  public enum Status implements ApiRequestParams.EnumParam {
    @SerializedName("offline")
    OFFLINE("offline"),

    @SerializedName("online")
    ONLINE("online");

    @Getter(onMethod_ = {@Override})
    private final String value;

    Status(String value) {
      this.value = value;
    }
  }
}
