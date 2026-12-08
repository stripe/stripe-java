// File generated from our OpenAPI spec
package com.stripe.model.identity;

import com.google.gson.annotations.SerializedName;
import com.stripe.exception.StripeException;
import com.stripe.model.Address;
import com.stripe.model.ExpandableField;
import com.stripe.model.HasId;
import com.stripe.model.StripeActiveObject;
import com.stripe.model.StripeObject;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.net.StripeResponseGetter;
import com.stripe.param.identity.VerificationReportListParams;
import com.stripe.param.identity.VerificationReportRetrieveParams;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * A VerificationReport is the result of an attempt to collect and verify data from a user. The
 * collection of verification checks performed is determined from the {@code type} and {@code
 * options} parameters used. You can find the result of each verification check performed in the
 * appropriate sub-resource: {@code document}, {@code id_number}, {@code selfie}.
 *
 * <p>Each VerificationReport contains a copy of any data collected by the user as well as reference
 * IDs which can be used to access collected images through the <a
 * href="https://docs.stripe.com/api/files">FileUpload</a> API. To configure and create
 * VerificationReports, use the <a
 * href="https://docs.stripe.com/api/identity/verification_sessions">VerificationSession</a> API.
 *
 * <p>Related guide: <a
 * href="https://docs.stripe.com/identity/verification-sessions#results">Accessing verification
 * results</a>.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class VerificationReport extends ApiResource implements HasId {
  /**
   * A string to reference this user. This can be a customer ID, a session ID, or similar, and can
   * be used to reconcile this verification with your internal systems.
   */
  @SerializedName("client_reference_id")
  String clientReferenceId;

  /** Time at which the object was created. Measured in seconds since the Unix epoch. */
  @SerializedName("created")
  Long created;

  /** Result from a document check. */
  @SerializedName("document")
  Document document;

  /** Result from a email check. */
  @SerializedName("email")
  Email email;

  /** Unique identifier for the object. */
  @Getter(onMethod_ = {@Override})
  @SerializedName("id")
  String id;

  /** Result from an id_number check. */
  @SerializedName("id_number")
  IdNumber idNumber;

  /**
   * If the object exists in live mode, the value is {@code true}. Otherwise, the value is {@code
   * false}, including for objects in a sandbox.
   */
  @SerializedName("livemode")
  Boolean livemode;

  /**
   * String representing the object's type. Objects of the same type share the same value.
   *
   * <p>Equal to {@code identity.verification_report}.
   */
  @SerializedName("object")
  String object;

  @SerializedName("options")
  Options options;

  /** Result from a phone check. */
  @SerializedName("phone")
  Phone phone;

  /** Result from a selfie check. */
  @SerializedName("selfie")
  Selfie selfie;

  @SerializedName("signals")
  Signals signals;

  /**
   * Type of report.
   *
   * <p>One of {@code document}, {@code id_number}, or {@code verification_flow}.
   */
  @SerializedName("type")
  String type;

  /** The configuration token of a verification flow from the dashboard. */
  @SerializedName("verification_flow")
  String verificationFlow;

  /** ID of the VerificationSession that created this report. */
  @SerializedName("verification_session")
  String verificationSession;

  /** List all verification reports. */
  public static VerificationReportCollection list(Map<String, Object> params)
      throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /** List all verification reports. */
  public static VerificationReportCollection list(
      Map<String, Object> params, RequestOptions options) throws StripeException {
    String path = "/v1/identity/verification_reports";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, VerificationReportCollection.class);
  }

  /** List all verification reports. */
  public static VerificationReportCollection list(VerificationReportListParams params)
      throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /** List all verification reports. */
  public static VerificationReportCollection list(
      VerificationReportListParams params, RequestOptions options) throws StripeException {
    String path = "/v1/identity/verification_reports";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, VerificationReportCollection.class);
  }

  /** Retrieves an existing VerificationReport. */
  public static VerificationReport retrieve(String report) throws StripeException {
    return retrieve(report, (Map<String, Object>) null, (RequestOptions) null);
  }

  /** Retrieves an existing VerificationReport. */
  public static VerificationReport retrieve(String report, RequestOptions options)
      throws StripeException {
    return retrieve(report, (Map<String, Object>) null, options);
  }

  /** Retrieves an existing VerificationReport. */
  public static VerificationReport retrieve(
      String report, Map<String, Object> params, RequestOptions options) throws StripeException {
    String path =
        String.format("/v1/identity/verification_reports/%s", ApiResource.urlEncodeId(report));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, VerificationReport.class);
  }

  /** Retrieves an existing VerificationReport. */
  public static VerificationReport retrieve(
      String report, VerificationReportRetrieveParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/identity/verification_reports/%s", ApiResource.urlEncodeId(report));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, VerificationReport.class);
  }

  /** Result from a document check. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Document extends StripeObject implements StripeActiveObject {
    /** Address as it appears in the document. */
    @SerializedName("address")
    Address address;

    /**
     * If document was not verified due to extracted data being on the blocklist, this is the token
     * of the BlocklistEntry that blocked it.
     */
    @SerializedName("blocked_by_entry")
    @Getter(lombok.AccessLevel.NONE)
    @Setter(lombok.AccessLevel.NONE)
    ExpandableField<BlocklistEntry> blockedByEntry;

    /** Date of birth as it appears in the document. */
    @SerializedName("dob")
    Dob dob;

    /** Details on the verification error. Present when status is {@code unverified}. */
    @SerializedName("error")
    Errors error;

    /** Expiration date of the document. */
    @SerializedName("expiration_date")
    ExpirationDate expirationDate;

    /**
     * Array of <a href="https://docs.stripe.com/api/files">File</a> ids containing images for this
     * document.
     */
    @SerializedName("files")
    List<String> files;

    /** First name as it appears in the document. */
    @SerializedName("first_name")
    String firstName;

    /** Issued date of the document. */
    @SerializedName("issued_date")
    IssuedDate issuedDate;

    /** Issuing country of the document. */
    @SerializedName("issuing_country")
    String issuingCountry;

    /** Last name as it appears in the document. */
    @SerializedName("last_name")
    String lastName;

    /** Document ID number. */
    @SerializedName("number")
    String number;

    /**
     * Sex of the person in the document.
     *
     * <p>One of {@code [redacted]}, {@code female}, {@code male}, or {@code unknown}.
     */
    @SerializedName("sex")
    String sex;

    /**
     * Status of this {@code document} check.
     *
     * <p>One of {@code unverified}, or {@code verified}.
     */
    @SerializedName("status")
    String status;

    /**
     * Type of the document.
     *
     * <p>One of {@code driving_license}, {@code id_card}, or {@code passport}.
     */
    @SerializedName("type")
    String type;

    /** Place of birth as it appears in the document. */
    @SerializedName("unparsed_place_of_birth")
    String unparsedPlaceOfBirth;

    /** Sex as it appears in the document. */
    @SerializedName("unparsed_sex")
    String unparsedSex;

    /** Get ID of expandable {@code blockedByEntry} object. */
    public String getBlockedByEntry() {
      return (this.blockedByEntry != null) ? this.blockedByEntry.getId() : null;
    }

    public void setBlockedByEntry(String id) {
      this.blockedByEntry = ApiResource.setExpandableFieldId(id, this.blockedByEntry);
    }

    /** Get expanded {@code blockedByEntry}. */
    public BlocklistEntry getBlockedByEntryObject() {
      return (this.blockedByEntry != null) ? this.blockedByEntry.getExpanded() : null;
    }

    public void setBlockedByEntryObject(BlocklistEntry expandableObject) {
      this.blockedByEntry =
          new ExpandableField<BlocklistEntry>(expandableObject.getId(), expandableObject);
    }

    /** Point in Time. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Dob extends StripeObject {
      /** Numerical day between 1 and 31. */
      @SerializedName("day")
      Long day;

      /** Numerical month between 1 and 12. */
      @SerializedName("month")
      Long month;

      /** The four-digit year. */
      @SerializedName("year")
      Long year;
    }

    /**
     * For more details about Errors, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Errors extends StripeObject {
      /**
       * A short machine-readable string giving the reason for the verification failure.
       *
       * <p>One of {@code document_expired}, {@code document_type_not_supported}, or {@code
       * document_unverified_other}.
       */
      @SerializedName("code")
      String code;

      /**
       * A human-readable message giving the reason for the failure. These messages can be shown to
       * your users.
       */
      @SerializedName("reason")
      String reason;
    }

    /** Point in Time. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class ExpirationDate extends StripeObject {
      /** Numerical day between 1 and 31. */
      @SerializedName("day")
      Long day;

      /** Numerical month between 1 and 12. */
      @SerializedName("month")
      Long month;

      /** The four-digit year. */
      @SerializedName("year")
      Long year;
    }

    /** Point in Time. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class IssuedDate extends StripeObject {
      /** Numerical day between 1 and 31. */
      @SerializedName("day")
      Long day;

      /** Numerical month between 1 and 12. */
      @SerializedName("month")
      Long month;

      /** The four-digit year. */
      @SerializedName("year")
      Long year;
    }

    @Override
    public void setResponseGetter(StripeResponseGetter responseGetter) {
      trySetResponseGetter(address, responseGetter);
      trySetResponseGetter(blockedByEntry, responseGetter);
    }
  }

  /** Result from a email check. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Email extends StripeObject {
    /**
     * Confidence that the provided address matches the email records.
     *
     * <p>One of {@code highest}, {@code low}, {@code normal}, or {@code unknown}.
     */
    @SerializedName("address_match_confidence")
    String addressMatchConfidence;

    /** Two-letter country code of the email domain's country. */
    @SerializedName("domain_country")
    String domainCountry;

    /** Email to be verified. */
    @SerializedName("email")
    String email;

    /**
     * Confidence that the email address exists.
     *
     * <p>One of {@code highest}, {@code low}, {@code normal}, or {@code unknown}.
     */
    @SerializedName("email_exists_confidence")
    String emailExistsConfidence;

    /** Details on the verification error. Present when status is {@code unverified}. */
    @SerializedName("error")
    Errors error;

    /**
     * Confidence that the provided name matches the email records.
     *
     * <p>One of {@code highest}, {@code low}, {@code normal}, or {@code unknown}.
     */
    @SerializedName("name_match_confidence")
    String nameMatchConfidence;

    /** The observed number of days the email domain has existed. */
    @SerializedName("observed_domain_tenure_days")
    BigDecimal observedDomainTenureDays;

    /** The observed number of days the email address has existed. */
    @SerializedName("observed_email_tenure_days")
    BigDecimal observedEmailTenureDays;

    /** Whether ownership of the email address has been verified. */
    @SerializedName("ownership_verified")
    Boolean ownershipVerified;

    /**
     * Confidence that the provided phone matches the email records.
     *
     * <p>One of {@code highest}, {@code low}, {@code normal}, or {@code unknown}.
     */
    @SerializedName("phone_match_confidence")
    String phoneMatchConfidence;

    /**
     * Status of this {@code email} check.
     *
     * <p>One of {@code unverified}, or {@code verified}.
     */
    @SerializedName("status")
    String status;

    /**
     * For more details about Errors, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Errors extends StripeObject {
      /**
       * A short machine-readable string giving the reason for the verification failure.
       *
       * <p>One of {@code email_address_mismatch}, {@code email_name_mismatch}, {@code
       * email_ownership_unverified}, {@code email_phone_mismatch}, {@code email_short_tenure},
       * {@code email_unverified_other}, or {@code email_verification_declined}.
       */
      @SerializedName("code")
      String code;

      /**
       * A human-readable message giving the reason for the failure. These messages can be shown to
       * your users.
       */
      @SerializedName("reason")
      String reason;
    }
  }

  /** Result from an id_number check. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class IdNumber extends StripeObject {
    /** Date of birth. */
    @SerializedName("dob")
    Dob dob;

    /** Details on the verification error. Present when status is {@code unverified}. */
    @SerializedName("error")
    Errors error;

    /** First name. */
    @SerializedName("first_name")
    String firstName;

    /**
     * ID number. When {@code id_number_type} is {@code us_ssn}, only the last 4 digits are present.
     */
    @SerializedName("id_number")
    String idNumber;

    /**
     * Type of ID number.
     *
     * <p>One of {@code br_cpf}, {@code sg_nric}, or {@code us_ssn}.
     */
    @SerializedName("id_number_type")
    String idNumberType;

    /** Last name. */
    @SerializedName("last_name")
    String lastName;

    /**
     * Status of this {@code id_number} check.
     *
     * <p>One of {@code unverified}, or {@code verified}.
     */
    @SerializedName("status")
    String status;

    /** Point in Time. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Dob extends StripeObject {
      /** Numerical day between 1 and 31. */
      @SerializedName("day")
      Long day;

      /** Numerical month between 1 and 12. */
      @SerializedName("month")
      Long month;

      /** The four-digit year. */
      @SerializedName("year")
      Long year;
    }

    /**
     * For more details about Errors, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Errors extends StripeObject {
      /**
       * A short machine-readable string giving the reason for the verification failure.
       *
       * <p>One of {@code id_number_insufficient_document_data}, {@code id_number_mismatch}, or
       * {@code id_number_unverified_other}.
       */
      @SerializedName("code")
      String code;

      /**
       * A human-readable message giving the reason for the failure. These messages can be shown to
       * your users.
       */
      @SerializedName("reason")
      String reason;
    }
  }

  /**
   * For more details about Options, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Options extends StripeObject {
    @SerializedName("document")
    Document document;

    @SerializedName("id_number")
    IdNumber idNumber;

    /**
     * For more details about Document, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Document extends StripeObject {
      /**
       * Array of strings of allowed identity document types. If the provided identity document
       * isn’t one of the allowed types, the verification check will fail with a
       * document_type_not_allowed error code.
       */
      @SerializedName("allowed_types")
      List<String> allowedTypes;

      /**
       * Collect an ID number and perform an <a
       * href="https://docs.stripe.com/identity/verification-checks?type=id-number">ID number
       * check</a> with the document’s extracted name and date of birth.
       */
      @SerializedName("require_id_number")
      Boolean requireIdNumber;

      /**
       * Disable image uploads, identity document images have to be captured using the device’s
       * camera.
       */
      @SerializedName("require_live_capture")
      Boolean requireLiveCapture;

      /**
       * Capture a face image and perform a <a
       * href="https://docs.stripe.com/identity/verification-checks?type=selfie">selfie check</a>
       * comparing a photo ID and a picture of your user’s face. <a
       * href="https://docs.stripe.com/identity/selfie">Learn more</a>.
       */
      @SerializedName("require_matching_selfie")
      Boolean requireMatchingSelfie;
    }

    /**
     * For more details about IdNumber, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class IdNumber extends StripeObject {}
  }

  /** Result from a phone check. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Phone extends StripeObject {
    /**
     * Confidence that the provided address matches the phone records.
     *
     * <p>One of {@code highest}, {@code low}, {@code normal}, or {@code unknown}.
     */
    @SerializedName("address_match_confidence")
    String addressMatchConfidence;

    /** The phone carrier. */
    @SerializedName("carrier")
    String carrier;

    /** Details on the verification error. Present when status is {@code unverified}. */
    @SerializedName("error")
    Errors error;

    /**
     * The type of phone line.
     *
     * <p>One of {@code landline}, {@code mobile}, or {@code voip}.
     */
    @SerializedName("line_type")
    String lineType;

    /**
     * Confidence that the provided name matches the phone records.
     *
     * <p>One of {@code highest}, {@code low}, {@code normal}, or {@code unknown}.
     */
    @SerializedName("name_match_confidence")
    String nameMatchConfidence;

    /** The observed number of days the person has owned the phone number. */
    @SerializedName("observed_phone_tenure_days")
    BigDecimal observedPhoneTenureDays;

    /** Whether ownership of the phone number has been verified. */
    @SerializedName("ownership_verified")
    Boolean ownershipVerified;

    /** Phone to be verified. */
    @SerializedName("phone")
    String phone;

    /**
     * Status of this {@code phone} check.
     *
     * <p>One of {@code unverified}, or {@code verified}.
     */
    @SerializedName("status")
    String status;

    /**
     * For more details about Errors, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Errors extends StripeObject {
      /**
       * A short machine-readable string giving the reason for the verification failure.
       *
       * <p>One of {@code phone_address_mismatch}, {@code phone_invalid}, {@code
       * phone_invalid_line_type}, {@code phone_name_mismatch}, {@code phone_ownership_unverified},
       * {@code phone_short_tenure}, {@code phone_unsupported_country}, {@code
       * phone_unverified_other}, or {@code phone_verification_declined}.
       */
      @SerializedName("code")
      String code;

      /**
       * A human-readable message giving the reason for the failure. These messages can be shown to
       * your users.
       */
      @SerializedName("reason")
      String reason;
    }
  }

  /** Result from a selfie check. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Selfie extends StripeObject implements StripeActiveObject {
    /**
     * If selfie was not verified due to being on the blocklist, this is the token of the
     * BlocklistEntry that blocked it.
     */
    @SerializedName("blocked_by_entry")
    @Getter(lombok.AccessLevel.NONE)
    @Setter(lombok.AccessLevel.NONE)
    ExpandableField<BlocklistEntry> blockedByEntry;

    /**
     * ID of the <a href="https://docs.stripe.com/api/files">File</a> holding the image of the
     * identity document used in this check.
     */
    @SerializedName("document")
    String document;

    /** Details on the verification error. Present when status is {@code unverified}. */
    @SerializedName("error")
    Errors error;

    /**
     * ID of the <a href="https://docs.stripe.com/api/files">File</a> holding the image of the
     * selfie used in this check.
     */
    @SerializedName("selfie")
    String selfie;

    /**
     * Status of this {@code selfie} check.
     *
     * <p>One of {@code unverified}, or {@code verified}.
     */
    @SerializedName("status")
    String status;

    /** Get ID of expandable {@code blockedByEntry} object. */
    public String getBlockedByEntry() {
      return (this.blockedByEntry != null) ? this.blockedByEntry.getId() : null;
    }

    public void setBlockedByEntry(String id) {
      this.blockedByEntry = ApiResource.setExpandableFieldId(id, this.blockedByEntry);
    }

    /** Get expanded {@code blockedByEntry}. */
    public BlocklistEntry getBlockedByEntryObject() {
      return (this.blockedByEntry != null) ? this.blockedByEntry.getExpanded() : null;
    }

    public void setBlockedByEntryObject(BlocklistEntry expandableObject) {
      this.blockedByEntry =
          new ExpandableField<BlocklistEntry>(expandableObject.getId(), expandableObject);
    }

    /**
     * For more details about Errors, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Errors extends StripeObject {
      /**
       * A short machine-readable string giving the reason for the verification failure.
       *
       * <p>One of {@code selfie_document_missing_photo}, {@code selfie_face_mismatch}, {@code
       * selfie_manipulated}, or {@code selfie_unverified_other}.
       */
      @SerializedName("code")
      String code;

      /**
       * A human-readable message giving the reason for the failure. These messages can be shown to
       * your users.
       */
      @SerializedName("reason")
      String reason;
    }

    @Override
    public void setResponseGetter(StripeResponseGetter responseGetter) {
      trySetResponseGetter(blockedByEntry, responseGetter);
    }
  }

  /**
   * For more details about Signals, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Signals extends StripeObject {
    @SerializedName("fraudulent_document")
    FraudulentDocument fraudulentDocument;

    @SerializedName("fraudulent_email")
    FraudulentEmail fraudulentEmail;

    @SerializedName("fraudulent_person")
    FraudulentPerson fraudulentPerson;

    @SerializedName("fraudulent_phone")
    FraudulentPhone fraudulentPhone;

    @SerializedName("fraudulent_selfie")
    FraudulentSelfie fraudulentSelfie;

    @SerializedName("suspicious_behavior")
    SuspiciousBehavior suspiciousBehavior;

    /**
     * For more details about FraudulentDocument, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class FraudulentDocument extends StripeObject {
      /**
       * Array of objects representing individual factors that contributed to the calculated risk
       * level.
       */
      @SerializedName("indicators")
      List<VerificationReport.Signals.FraudulentDocument.Indicator> indicators;

      /**
       * Categorical assessment of the document risk.
       *
       * <p>One of {@code elevated}, {@code highest}, {@code low}, {@code normal}, {@code
       * not_assessed}, or {@code unknown}.
       */
      @SerializedName("risk_level")
      String riskLevel;

      /**
       * For more details about Indicator, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Indicator extends StripeObject {
        /** A brief explanation of how this indicator contributed to the risk level. */
        @SerializedName("explanation")
        String explanation;

        /**
         * The effect this indicator had on the overall risk level.
         *
         * <p>One of {@code decrease}, {@code neutral}, {@code slight_increase}, or {@code
         * strong_increase}.
         */
        @SerializedName("impact")
        String impact;

        /**
         * The name of the specific indicator used in the risk assessment.
         *
         * <p>One of {@code dob_mismatch}, {@code forged_document}, {@code name_mismatch}, {@code
         * other}, or {@code presentation_attack}.
         */
        @SerializedName("indicator")
        String indicator;
      }
    }

    /**
     * For more details about FraudulentEmail, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class FraudulentEmail extends StripeObject {
      /**
       * Array of objects representing individual factors that contributed to the calculated risk
       * level.
       */
      @SerializedName("indicators")
      List<VerificationReport.Signals.FraudulentEmail.Indicator> indicators;

      /**
       * Categorical assessment of the email risk.
       *
       * <p>One of {@code elevated}, {@code highest}, {@code low}, {@code normal}, {@code
       * not_assessed}, or {@code unknown}.
       */
      @SerializedName("risk_level")
      String riskLevel;

      /**
       * For more details about Indicator, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Indicator extends StripeObject {
        /** A brief explanation of how this indicator contributed to the risk level. */
        @SerializedName("explanation")
        String explanation;

        /**
         * The effect this indicator had on the overall risk level.
         *
         * <p>One of {@code decrease}, {@code neutral}, {@code slight_increase}, or {@code
         * strong_increase}.
         */
        @SerializedName("impact")
        String impact;

        /**
         * The name of the specific indicator used in the risk assessment.
         *
         * <p>One of {@code address_mismatch}, {@code domain_reputation}, {@code domain_tenure},
         * {@code email_reputation}, {@code email_tenure}, {@code gibberish_email}, {@code
         * invalid_email}, {@code name_mismatch}, {@code other}, or {@code phone_mismatch}.
         */
        @SerializedName("indicator")
        String indicator;
      }
    }

    /**
     * For more details about FraudulentPerson, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class FraudulentPerson extends StripeObject {
      /**
       * Array of objects representing individual factors that contributed to the calculated risk
       * level.
       */
      @SerializedName("indicators")
      List<VerificationReport.Signals.FraudulentPerson.Indicator> indicators;

      /**
       * Categorical assessment of the fraudulent person risk.
       *
       * <p>One of {@code elevated}, {@code highest}, {@code low}, {@code normal}, {@code
       * not_assessed}, or {@code unknown}.
       */
      @SerializedName("risk_level")
      String riskLevel;

      /**
       * For more details about Indicator, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Indicator extends StripeObject {
        /** A brief explanation of how this indicator contributed to the risk level. */
        @SerializedName("explanation")
        String explanation;

        /**
         * The effect this indicator had on the overall risk level.
         *
         * <p>One of {@code decrease}, {@code neutral}, {@code slight_increase}, or {@code
         * strong_increase}.
         */
        @SerializedName("impact")
        String impact;

        /**
         * The name of the specific indicator used in the risk assessment.
         *
         * <p>One of {@code fraudulent_person_match}, {@code no_transaction_match}, or {@code
         * other}.
         */
        @SerializedName("indicator")
        String indicator;
      }
    }

    /**
     * For more details about FraudulentPhone, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class FraudulentPhone extends StripeObject {
      /**
       * Array of objects representing individual factors that contributed to the calculated risk
       * level.
       */
      @SerializedName("indicators")
      List<VerificationReport.Signals.FraudulentPhone.Indicator> indicators;

      /**
       * Categorical assessment of the phone risk.
       *
       * <p>One of {@code elevated}, {@code highest}, {@code low}, {@code normal}, {@code
       * not_assessed}, or {@code unknown}.
       */
      @SerializedName("risk_level")
      String riskLevel;

      /**
       * For more details about Indicator, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Indicator extends StripeObject {
        /** A brief explanation of how this indicator contributed to the risk level. */
        @SerializedName("explanation")
        String explanation;

        /**
         * The effect this indicator had on the overall risk level.
         *
         * <p>One of {@code decrease}, {@code neutral}, {@code slight_increase}, or {@code
         * strong_increase}.
         */
        @SerializedName("impact")
        String impact;

        /**
         * The name of the specific indicator used in the risk assessment.
         *
         * <p>One of {@code address_mismatch}, {@code carrier_reputation}, {@code line_type}, {@code
         * name_mismatch}, {@code other}, {@code phone_reputation}, {@code phone_tenure}, or {@code
         * phone_velocity}.
         */
        @SerializedName("indicator")
        String indicator;
      }
    }

    /**
     * For more details about FraudulentSelfie, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class FraudulentSelfie extends StripeObject {
      /**
       * Array of objects representing individual factors that contributed to the calculated risk
       * level.
       */
      @SerializedName("indicators")
      List<VerificationReport.Signals.FraudulentSelfie.Indicator> indicators;

      /**
       * Categorical assessment of the selfie risk.
       *
       * <p>One of {@code elevated}, {@code highest}, {@code low}, {@code normal}, {@code
       * not_assessed}, or {@code unknown}.
       */
      @SerializedName("risk_level")
      String riskLevel;

      /**
       * For more details about Indicator, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Indicator extends StripeObject {
        /** A brief explanation of how this indicator contributed to the risk level. */
        @SerializedName("explanation")
        String explanation;

        /**
         * The effect this indicator had on the overall risk level.
         *
         * <p>One of {@code decrease}, {@code neutral}, {@code slight_increase}, or {@code
         * strong_increase}.
         */
        @SerializedName("impact")
        String impact;

        /**
         * The name of the specific indicator used in the risk assessment.
         *
         * <p>One of {@code duplicate_selfie}, {@code duplicate_selfie_mismatched_data}, {@code
         * face_mismatch}, {@code other}, or {@code presentation_attack}.
         */
        @SerializedName("indicator")
        String indicator;
      }
    }

    /**
     * For more details about SuspiciousBehavior, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class SuspiciousBehavior extends StripeObject {
      /**
       * Array of objects representing individual factors that contributed to the calculated risk
       * level.
       */
      @SerializedName("indicators")
      List<VerificationReport.Signals.SuspiciousBehavior.Indicator> indicators;

      /**
       * Categorical assessment of the behavior risk.
       *
       * <p>One of {@code elevated}, {@code highest}, {@code low}, {@code normal}, {@code
       * not_assessed}, or {@code unknown}.
       */
      @SerializedName("risk_level")
      String riskLevel;

      /**
       * For more details about Indicator, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Indicator extends StripeObject {
        /** A brief explanation of how this indicator contributed to the risk level. */
        @SerializedName("explanation")
        String explanation;

        /**
         * The effect this indicator had on the overall risk level.
         *
         * <p>One of {@code decrease}, {@code neutral}, {@code slight_increase}, or {@code
         * strong_increase}.
         */
        @SerializedName("impact")
        String impact;

        /**
         * The name of the specific indicator used in the risk assessment.
         *
         * <p>One of {@code geolocation}, or {@code other}.
         */
        @SerializedName("indicator")
        String indicator;
      }
    }
  }

  @Override
  public void setResponseGetter(StripeResponseGetter responseGetter) {
    super.setResponseGetter(responseGetter);
    trySetResponseGetter(document, responseGetter);
    trySetResponseGetter(selfie, responseGetter);
  }
}
