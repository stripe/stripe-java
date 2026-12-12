// File generated from our OpenAPI spec
package com.stripe.model.v2.billing;

import com.google.gson.annotations.SerializedName;
import com.stripe.model.HasId;
import com.stripe.model.StripeObject;
import java.math.BigDecimal;
import java.time.Instant;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * A quantity change records the number of units of a licensed {@code recurring_price} term from a
 * point in time. For example, if a customer starts with 50 seats and later adds 10 seats, the term
 * has two quantity changes: 50 from the term's start, and 60 from the time that the customer added
 * the seats.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class ContractTermQuantityChange extends StripeObject implements HasId {
  /** The ID of the contract that the term belongs to. */
  @SerializedName("contract")
  String contract;

  /** Time at which the quantity change was created. */
  @SerializedName("created")
  Instant created;

  /** The time from which {@code quantity} applies. */
  @SerializedName("effective_at")
  Instant effectiveAt;

  /** Unique identifier for the quantity change. */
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
   * <p>Equal to {@code v2.billing.contract_term_quantity_change}.
   */
  @SerializedName("object")
  String object;

  /**
   * The number of units from {@code effective_at}, as a decimal string. For example, {@code "60"}
   * for 60 seats.
   */
  @SerializedName("quantity")
  BigDecimal quantity;

  /** The ID of the {@code recurring_price} term that the quantity change belongs to. */
  @SerializedName("term")
  String term;
}
