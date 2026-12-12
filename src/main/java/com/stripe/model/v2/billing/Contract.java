// File generated from our OpenAPI spec
package com.stripe.model.v2.billing;

import com.google.gson.annotations.SerializedName;
import com.stripe.model.HasId;
import com.stripe.model.StripeActiveObject;
import com.stripe.model.StripeObject;
import com.stripe.model.v2.StripeCollection;
import com.stripe.net.StripeResponseGetter;
import java.time.Instant;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * A contract is a sales agreement between you and a customer. It records what the customer buys,
 * the price they agreed to pay, and how long the agreement lasts. You describe the agreement with
 * terms. Each term is one part of the deal. For example, a recurring price term can bill 50 seats
 * at $20 per seat each month, a scheduled fee term can bill a $5,000 setup fee in two payments, and
 * a pricing override term can give 20% off the seats for the first three months. A contract starts
 * in {@code draft} status, where you can review and change it without billing the customer. When
 * you activate it, the status changes to {@code active} and billing starts. The contract becomes
 * {@code ended} when nothing is left to bill, or {@code canceled} if you cancel it first.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class Contract extends StripeObject implements HasId, StripeActiveObject {
  /**
   * The reference time that sets the billing times of the contract's recurring prices. For example,
   * a monthly price with an anchor on the 15th bills on the 15th of each month. If this is empty,
   * each recurring price term anchors to its own start time.
   */
  @SerializedName("billing_cycle_anchor")
  BillingCycleAnchor billingCycleAnchor;

  /**
   * How Stripe creates and collects the contract's invoices, such as the payment method and the tax
   * settings.
   */
  @SerializedName("billing_settings")
  BillingSettings billingSettings;

  /** Details around the contract's cancellation, if applicable. */
  @SerializedName("cancellation")
  Cancellation cancellation;

  /**
   * Whether the customer is up to date with payments for the contract's invoices.
   *
   * <p>One of {@code blocked}, {@code current}, {@code past_due}, or {@code unpaid}.
   */
  @SerializedName("collection_status")
  String collectionStatus;

  /** The times at which {@code collection_status} last changed to each value. */
  @SerializedName("collection_status_transitions")
  CollectionStatusTransitions collectionStatusTransitions;

  /**
   * Your own reference number for the contract, for example {@code C-2026-0001}. It's unique among
   * your {@code draft} and {@code active} contracts.
   */
  @SerializedName("contract_number")
  String contractNumber;

  /** Time at which the contract was created. */
  @SerializedName("created")
  Instant created;

  /**
   * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency code</a>,
   * in lowercase, for example {@code usd}. All prices and amounts on the contract use this
   * currency.
   */
  @SerializedName("currency")
  String currency;

  /** The ID of the contract's customer, for example {@code cus_123}. */
  @SerializedName("customer")
  String customer;

  /** Unique identifier for the contract, for example {@code cntrct_123}. */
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
   * Set of <a href="https://stripe.com/docs/api/metadata">key-value pairs</a> that you can attach
   * to an object.
   */
  @SerializedName("metadata")
  Map<String, String> metadata;

  /**
   * String representing the object's type. Objects of the same type share the same value of the
   * object field.
   *
   * <p>Equal to {@code v2.billing.contract}.
   */
  @SerializedName("object")
  String object;

  /**
   * The lifecycle status of the contract: {@code draft}, {@code active}, {@code ended}, or {@code
   * canceled}. Stripe bills the customer only while the contract is {@code active}.
   *
   * <p>One of {@code active}, {@code canceled}, {@code draft}, or {@code ended}.
   */
  @SerializedName("status")
  String status;

  /** The times at which the contract changed status, for example when it was activated. */
  @SerializedName("status_transitions")
  StatusTransitions statusTransitions;

  /**
   * The terms of the contract. Each term is one part of the agreement, such as a recurring price or
   * a pricing override. Present only when you include {@code terms} in the {@code include}
   * parameter. If the contract has more terms than the response contains, use the List contract
   * terms endpoint to get all terms.
   */
  @SerializedName("terms")
  StripeCollection<ContractTerm> terms;

  /** The test clock this contract's customer is attached to, if any. */
  @SerializedName("test_clock")
  String testClock;

  /**
   * The reference time that sets the billing times of the contract's recurring prices. For example,
   * a monthly price with an anchor on the 15th bills on the 15th of each month. If this is empty,
   * each recurring price term anchors to its own start time.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class BillingCycleAnchor extends StripeObject {
    /**
     * The anchor time. Recurring prices bill at this time of day, on the same day of each interval.
     * For example, a monthly price with an anchor on the 15th bills on the 15th of each month.
     */
    @SerializedName("timestamp")
    Instant timestamp;
  }

  /**
   * How Stripe creates and collects the contract's invoices, such as the payment method and the tax
   * settings.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class BillingSettings extends StripeObject {
    /**
     * How Stripe collects payment. With {@code charge_automatically}, Stripe charges the customer's
     * payment method. With {@code send_invoice}, Stripe emails the invoice and the customer pays it
     * by the due date.
     *
     * <p>One of {@code charge_automatically}, or {@code send_invoice}.
     */
    @SerializedName("collection_method")
    String collectionMethod;

    /**
     * The ID of the payment method that Stripe charges for the contract's invoices, for example
     * {@code pm_123}. This is the contract's own payment method, or the customer's default payment
     * method if the contract doesn't set one. Empty if neither is set.
     */
    @SerializedName("default_payment_method")
    String defaultPaymentMethod;

    /**
     * How long the customer has to pay an invoice before it's past due. For example, {@code
     * {interval: "day", interval_count: 30}} gives the customer 30 days. Applies when {@code
     * collection_method} is {@code send_invoice}.
     */
    @SerializedName("invoice_time_until_due")
    InvoiceTimeUntilDue invoiceTimeUntilDue;

    /**
     * The ID of the payment method configuration that controls which payment methods the customer
     * can use to pay invoices, for example {@code pmc_123}. This is the contract's own
     * configuration, or the one that the contract inherits from the customer or your account.
     */
    @SerializedName("payment_method_configuration")
    String paymentMethodConfiguration;

    /** How Stripe calculates tax on the contract's invoices. */
    @SerializedName("tax")
    Tax tax;

    /**
     * How long the customer has to pay an invoice before it's past due. For example, {@code
     * {interval: &quot;day&quot;, interval_count: 30}} gives the customer 30 days. Applies when
     * {@code collection_method} is {@code send_invoice}.
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class InvoiceTimeUntilDue extends StripeObject {
      /**
       * The unit of time: {@code day}, {@code week}, {@code month}, or {@code year}.
       *
       * <p>One of {@code day}, {@code month}, {@code week}, or {@code year}.
       */
      @SerializedName("interval")
      String interval;

      /**
       * The number of units. For example, {@code 30} with an {@code interval} of {@code day} is 30
       * days.
       */
      @SerializedName("interval_count")
      Long intervalCount;
    }

    /** How Stripe calculates tax on the contract's invoices. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Tax extends StripeObject {
      /**
       * How Stripe calculates tax. With {@code automatic}, Stripe Tax calculates tax automatically
       * based on the customer's information.
       *
       * <p>One of {@code automatic}, or {@code off}.
       */
      @SerializedName("type")
      String type;
    }
  }

  /** Details around the contract's cancellation, if applicable. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Cancellation extends StripeObject {
    /** Cancellation comment supplied by the user. */
    @SerializedName("comment")
    String comment;

    /** When cancellation takes effect. */
    @SerializedName("effective_at")
    EffectiveAt effectiveAt;

    /**
     * Feedback supplied by the user.
     *
     * <p>One of {@code customer_service}, {@code low_quality}, {@code missing_features}, {@code
     * other}, {@code switched_service}, {@code too_complex}, {@code too_expensive}, or {@code
     * unused}.
     */
    @SerializedName("feedback")
    String feedback;

    /**
     * Why the contract was canceled or scheduled for cancellation.
     *
     * <p>One of {@code canceled_by_retention_policy}, or {@code cancellation_requested}.
     */
    @SerializedName("reason")
    String reason;

    /** When cancellation was requested. */
    @SerializedName("requested_at")
    RequestedAt requestedAt;

    /** When cancellation takes effect. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class EffectiveAt extends StripeObject {
      /** The effective timestamp. */
      @SerializedName("timestamp")
      Instant timestamp;
    }

    /** When cancellation was requested. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class RequestedAt extends StripeObject {
      /** The requested timestamp. */
      @SerializedName("timestamp")
      Instant timestamp;
    }
  }

  /** The times at which {@code collection_status} last changed to each value. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class CollectionStatusTransitions extends StripeObject {
    /**
     * Time at which {@code collection_status} last changed to {@code blocked}, meaning that Stripe
     * couldn't finalize an invoice, so payment collection required a manual action.
     */
    @SerializedName("blocked_at")
    Instant blockedAt;

    /**
     * Time at which {@code collection_status} last changed to {@code current}, meaning that the
     * customer paid all invoices that were due.
     */
    @SerializedName("current_at")
    Instant currentAt;

    /**
     * Time at which {@code collection_status} last changed to {@code past_due}, meaning that an
     * invoice remained unpaid after a failed payment attempt or after its due date.
     */
    @SerializedName("past_due_at")
    Instant pastDueAt;

    /**
     * Time at which {@code collection_status} last changed to {@code unpaid}, meaning that all
     * attempts to collect an invoice failed.
     */
    @SerializedName("unpaid_at")
    Instant unpaidAt;
  }

  /** The times at which the contract changed status, for example when it was activated. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class StatusTransitions extends StripeObject {
    /**
     * Time at which the contract was activated and started billing. Empty while the contract is a
     * {@code draft}.
     */
    @SerializedName("activated_at")
    Instant activatedAt;

    /** Time at which the contract was canceled. Empty if the contract isn't canceled. */
    @SerializedName("canceled_at")
    Instant canceledAt;

    /**
     * Time at which the contract ended because nothing was left to bill. Empty if the contract
     * hasn't ended.
     */
    @SerializedName("ended_at")
    Instant endedAt;
  }

  @Override
  public void setResponseGetter(StripeResponseGetter responseGetter) {
    trySetResponseGetter(terms, responseGetter);
  }
}
