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

/** A published version of an Extension and the schemas needed to invoke it. */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class ExtensionVersion extends StripeObject implements HasId {
  /** Time at which the object was created. */
  @SerializedName("created")
  Instant created;

  /**
   * Reason this version cannot accept a new invocation, or null when it is available.
   *
   * <p>One of {@code version_archived}, or {@code version_deprecated}.
   */
  @SerializedName("eligibility_reason")
  String eligibilityReason;

  /** Unique identifier of the parent Extension. */
  @SerializedName("extension")
  String extension;

  /** Composite identifier formed from the Extension ID, @, and the complete semantic version. */
  @Getter(onMethod_ = {@Override})
  @SerializedName("id")
  String id;

  /** Whether an existing usage in this account references this version. */
  @SerializedName("in_use")
  Boolean inUse;

  /** Whether the object belongs to live mode or test mode. */
  @SerializedName("livemode")
  Boolean livemode;

  /**
   * String representing the object's type. Objects of the same type share the same value of the
   * object field.
   *
   * <p>Equal to {@code v2.extend.extension_version}.
   */
  @SerializedName("object")
  String object;

  /** Current details of the parent Extension. */
  @SerializedName("parent_details")
  ParentDetails parentDetails;

  /** Schemas for configuration and method input and output. */
  @SerializedName("schemas")
  Schemas schemas;

  /**
   * Lifecycle status of this version.
   *
   * <p>One of {@code archived}, {@code available}, or {@code deprecated}.
   */
  @SerializedName("status")
  String status;

  /** Complete semantic version, including any prerelease and build metadata. */
  @SerializedName("version")
  String version;

  /** Current details of the parent Extension. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class ParentDetails extends StripeObject implements HasId {
    /**
     * Details of the App and its installation, or null when the Extension is not provided by an
     * App.
     */
    @SerializedName("app_details")
    AppDetails appDetails;

    /** Current description of the parent Extension. */
    @SerializedName("description")
    String description;

    /** Unique identifier of the parent Extension. */
    @Getter(onMethod_ = {@Override})
    @SerializedName("id")
    String id;

    /** Interface implemented by the parent Extension. */
    @SerializedName("interface_id")
    String interfaceId;

    /** Current display name of the parent Extension. */
    @SerializedName("name")
    String name;

    /**
     * Details of the App and its installation, or null when the Extension is not provided by an
     * App.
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

  /** Schemas for configuration and method input and output. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Schemas extends StripeObject {
    /** Configuration schema for product consumers such as Billing, not API invocation. */
    @SerializedName("configuration")
    Configuration configuration;

    /** Schema for all caller-provided invocation arguments. */
    @SerializedName("input")
    Input input;

    /** Schema for the invocation result. */
    @SerializedName("output")
    Output output;

    /** Configuration schema for product consumers such as Billing, not API invocation. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Configuration extends StripeObject {
      /** JSON Schema defining the accepted shape of the value. */
      @SerializedName("json_schema")
      Map<String, Object> jsonSchema;

      /**
       * Format of the schema definition.
       *
       * <p>Equal to {@code json_schema}.
       */
      @SerializedName("type")
      String type;
    }

    /** Schema for all caller-provided invocation arguments. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Input extends StripeObject {
      /** JSON Schema defining the accepted shape of the value. */
      @SerializedName("json_schema")
      Map<String, Object> jsonSchema;

      /**
       * Format of the schema definition.
       *
       * <p>Equal to {@code json_schema}.
       */
      @SerializedName("type")
      String type;
    }

    /** Schema for the invocation result. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Output extends StripeObject {
      /** JSON Schema defining the accepted shape of the value. */
      @SerializedName("json_schema")
      Map<String, Object> jsonSchema;

      /**
       * Format of the schema definition.
       *
       * <p>Equal to {@code json_schema}.
       */
      @SerializedName("type")
      String type;
    }
  }
}
