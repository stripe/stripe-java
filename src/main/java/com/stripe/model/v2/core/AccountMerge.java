// File generated from our OpenAPI spec
package com.stripe.model.v2.core;

import com.google.gson.annotations.SerializedName;
import com.stripe.model.HasId;
import com.stripe.model.StripeObject;
import java.time.Instant;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * An Account Merge tracks an asynchronous merge of a source resource onto a target Account. It
 * contains the source and target identifiers, the current merge status, and any recorded errors and
 * guidance for resolving them.
 * <!-- -->
 * The merge unifies separate representations of the same person or business into a single Account
 * v2 with multiple configurations. After the merge, the source’s associated resources are available
 * through the target Account. The merge preserves balances and transaction history and prepares
 * eligible credentials for use on the target. The target keeps its ID, and its identity remains the
 * primary identity of the merged Account.
 * <!-- -->
 * Stripe checks corresponding fields on the source and target for conflicts before merging. If a
 * corresponding field is {@code null} on the source and set on the target, Stripe fills the source
 * field with the target value. Stripe combines metadata from both resources.
 * <!-- -->
 * In private preview, the source can be a <a
 * href="https://docs.stripe.com/api/customers/object">Customer</a> that doesn’t already exist as an
 * Account v2. The target can be an Account v2 with a merchant, money manager, or recipient
 * configuration.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class AccountMerge extends StripeObject implements HasId {
  /**
   * The ID of the target <a href="https://docs.stripe.com/api/v2/core/accounts">Account</a> for the
   * merge.
   */
  @SerializedName("account")
  String account;

  /**
   * Time at which the object was created. Represented as an RFC 3339 date and time in UTC with
   * millisecond precision, for example, {@code 2022-09-18T13:22:18.123Z}.
   */
  @SerializedName("created")
  Instant created;

  /**
   * Errors recorded for the latest merge submission. Stripe can compute errors during submission or
   * asynchronously afterward. To recompute the errors for a failed merge, resubmit it with the same
   * source and target. Retrieving the merge or updating the source or target doesn't recompute the
   * errors. When listing, {@code errors} is {@code null} unless requested with {@code
   * include=errors}; when included and no errors are recorded, it's an empty array.
   */
  @SerializedName("errors")
  List<AccountMerge.Errors> errors;

  /** Unique identifier for the object. */
  @Getter(onMethod_ = {@Override})
  @SerializedName("id")
  String id;

  /**
   * Has the value {@code true} if the object exists in live mode or the value {@code false} if the
   * object exists in test mode.
   */
  @SerializedName("livemode")
  Boolean livemode;

  /**
   * String representing the object's type. Objects of the same type share the same value of the
   * object field.
   *
   * <p>Equal to {@code v2.core.account_merge}.
   */
  @SerializedName("object")
  String object;

  /**
   * Whether the merge uses values from the source to fill otherwise conflicting {@code null} fields
   * on the target Account.
   */
  @SerializedName("populate_null_target_fields_from_source")
  Boolean populateNullTargetFieldsFromSource;

  /**
   * Time at which the merge was reverted. Represented as an RFC 3339 date and time in UTC with
   * millisecond precision. {@code null} if the merge hasn't been reverted.
   */
  @SerializedName("reverted_at")
  Instant revertedAt;

  /** The source resource for the merge. */
  @SerializedName("source")
  Source source;

  /**
   * The current status of the merge.
   *
   * <p>One of {@code failed}, {@code pending}, {@code reverted}, or {@code succeeded}.
   */
  @SerializedName("status")
  String status;

  /**
   * Details about the current status and any action the user can take. {@code null} if the merge
   * succeeded or was reverted.
   */
  @SerializedName("status_details")
  StatusDetails statusDetails;

  /**
   * For more details about Errors, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Errors extends StripeObject {
    /**
     * A machine-readable code identifying the error. Stripe can add new codes over time.
     *
     * <p>One of {@code deleted_source}, {@code deleted_target}, {@code field_conflict}, {@code
     * field_conflict_with_null_target}, {@code key_conflict}, {@code metadata_union_exceeds_limit},
     * {@code source_address_country_invalid}, {@code source_address_country_invalid_postal_code},
     * {@code source_address_country_invalid_state}, {@code source_address_field_empty_string},
     * {@code source_address_state_postal_code_mismatch}, {@code
     * source_customer_exists_as_v2_account}, {@code source_customer_is_shared}, {@code
     * source_invalid_email}, {@code source_invalid_phone}, {@code
     * source_unsupported_address_postal_code}, {@code target_has_additional_configurations}, {@code
     * target_has_existing_deactivated_source_configuration}, {@code
     * target_has_existing_source_configuration}, {@code target_has_no_eligible_configuration}, or
     * {@code target_is_not_cbsp}.
     */
    @SerializedName("code")
    String code;

    /**
     * A list of Account configurations associated with the error. {@code null} if the error doesn't
     * identify any impacted configurations.
     */
    @SerializedName("impacted_configurations")
    List<String> impactedConfigurations;

    /**
     * A reference to the pair of field paths or metadata keys on the source and target associated
     * with the error. {@code null} if the error doesn't identify a pair.
     */
    @SerializedName("impacted_fields")
    ImpactedFields impactedFields;

    /** Whether or not the user can take an action to resolve the error. */
    @SerializedName("resolvable")
    Boolean resolvable;

    /**
     * A reference to the pair of field paths or metadata keys on the source and target associated
     * with the error. {@code null} if the error doesn't identify a pair.
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class ImpactedFields extends StripeObject {
      /** The field path or metadata key on the source. */
      @SerializedName("source_field")
      String sourceField;

      /** The field path or metadata key on the target Account. */
      @SerializedName("target_field")
      String targetField;
    }
  }

  /** The source resource for the merge. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Source extends StripeObject {
    /** ID of the <a href="https://docs.stripe.com/api/customers/object">Customer</a>. */
    @SerializedName("customer")
    String customer;

    /**
     * The type of source resource.
     *
     * <p>Equal to {@code customer}.
     */
    @SerializedName("type")
    String type;
  }

  /**
   * Details about the current status and any action the user can take. {@code null} if the merge
   * succeeded or was reverted.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class StatusDetails extends StripeObject {
    /**
     * A machine-readable code that explains the current merge status.
     *
     * <p>One of {@code determining_status}, {@code ineligible}, {@code preparing_credentials}, or
     * {@code unresolved_errors}.
     */
    @SerializedName("code")
    String code;

    /**
     * The action the user can take, if any, to proceed with the merge.
     *
     * <p>One of {@code no_resolution}, or {@code resolve_errors}.
     */
    @SerializedName("resolution")
    String resolution;
  }
}
