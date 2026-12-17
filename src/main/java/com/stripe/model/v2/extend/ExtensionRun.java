// File generated from our OpenAPI spec
package com.stripe.model.v2.extend;

import com.google.gson.annotations.SerializedName;
import com.stripe.model.HasId;
import com.stripe.model.StripeObject;
import java.time.Instant;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/** The result of an Extension Version invocation. */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class ExtensionRun extends StripeObject implements HasId {
  /** Account in which the invocation executed. */
  @SerializedName("account")
  String account;

  /** Time at which execution completed. */
  @SerializedName("completed_at")
  Instant completedAt;

  /** Time at which the object was created. */
  @SerializedName("created")
  Instant created;

  /** Composite identifier of the Extension Version invoked by this Run. */
  @SerializedName("extension_version")
  String extensionVersion;

  /** Unique identifier of the Run. */
  @Getter(onMethod_ = {@Override})
  @SerializedName("id")
  String id;

  /** Input provided to the invocation. */
  @SerializedName("input")
  Map<String, Object> input;

  /** Whether the object belongs to live mode or test mode. */
  @SerializedName("livemode")
  Boolean livemode;

  /**
   * String representing the object's type. Objects of the same type share the same value of the
   * object field.
   *
   * <p>Equal to {@code v2.extend.extension_run}.
   */
  @SerializedName("object")
  String object;

  /** Output returned by a successful invocation, or null when the Run has no successful output. */
  @SerializedName("output")
  Map<String, Object> output;

  /** Time at which execution started. */
  @SerializedName("started_at")
  Instant startedAt;

  /**
   * Execution status of the Run.
   *
   * <p>One of {@code failed}, or {@code succeeded}.
   */
  @SerializedName("status")
  String status;

  /** Additional status details. The failed detail is null when the Run has succeeded. */
  @SerializedName("status_details")
  StatusDetails statusDetails;

  /** Additional status details. The failed detail is null when the Run has succeeded. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class StatusDetails extends StripeObject {
    /** Failure details, or null when the Run has not failed. */
    @SerializedName("failed")
    Failed failed;

    /** Failure details, or null when the Run has not failed. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Failed extends StripeObject {
      /** Safe failure message without provider diagnostics or caller data. */
      @SerializedName("error_message")
      String errorMessage;
    }
  }
}
