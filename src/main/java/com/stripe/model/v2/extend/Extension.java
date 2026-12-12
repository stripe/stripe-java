// File generated from our OpenAPI spec
package com.stripe.model.v2.extend;

import com.google.gson.annotations.SerializedName;
import com.stripe.model.HasId;
import com.stripe.model.StripeObject;
import java.time.Instant;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/** An Extension exposes installed functionality and its available versions to an account. */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class Extension extends StripeObject implements HasId {
  /**
   * Details of the App and its installation, or null when the Extension is not provided by an App.
   */
  @SerializedName("app_details")
  AppDetails appDetails;

  /** Time at which the object was created. */
  @SerializedName("created")
  Instant created;

  /** Current description of the Extension. */
  @SerializedName("description")
  String description;

  /** Unique identifier of the Extension. */
  @Getter(onMethod_ = {@Override})
  @SerializedName("id")
  String id;

  /** Whether an existing usage in this account references the Extension. */
  @SerializedName("in_use")
  Boolean inUse;

  /** Interface implemented by the Extension. */
  @SerializedName("interface_id")
  String interfaceId;

  /** Composite identifier of the newest available version, or null when none is available. */
  @SerializedName("latest_available_version")
  String latestAvailableVersion;

  /** Whether the object belongs to live mode or test mode. */
  @SerializedName("livemode")
  Boolean livemode;

  /** Current display name of the Extension. */
  @SerializedName("name")
  String name;

  /**
   * String representing the object's type. Objects of the same type share the same value of the
   * object field.
   *
   * <p>Equal to {@code v2.extend.extension}.
   */
  @SerializedName("object")
  String object;

  /**
   * Details of the App and its installation, or null when the Extension is not provided by an App.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class AppDetails extends StripeObject implements HasId {
    /** Unique identifier of the App installation in the target account. */
    @SerializedName("app_install")
    String appInstall;

    /** Public identifier of the App. */
    @SerializedName("app_public_id")
    String appPublicId;

    /** Unique identifier of the App. */
    @Getter(onMethod_ = {@Override})
    @SerializedName("id")
    String id;
  }
}
