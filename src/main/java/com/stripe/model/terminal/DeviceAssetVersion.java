// File generated from our OpenAPI spec
package com.stripe.model.terminal;

import com.google.gson.annotations.SerializedName;
import com.stripe.model.HasId;
import com.stripe.model.StripeObject;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/** A DeviceAssetVersion defines a unique version of a DeviceAsset. */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class DeviceAssetVersion extends StripeObject implements HasId {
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
