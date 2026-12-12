// File generated from our OpenAPI spec
package com.stripe.model.v2.billing;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.stripe.model.HasId;
import com.stripe.model.StringInt64TypeAdapter;
import com.stripe.model.StripeObject;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * A term is one part of a contract's agreement. Each term has a {@code type}, and the attribute
 * with the same name holds its details. For example, a term with {@code type: "recurring_price"}
 * has its details in {@code recurring_price}. A {@code recurring_price} term bills a recurring
 * price on a regular interval, such as 50 seats at $20 per seat each month. A {@code scheduled_fee}
 * term bills a product for amounts at times that you choose, such as a $5,000 setup fee. A {@code
 * pricing_override} term changes the price of other terms for a period of time, such as 20% off for
 * the first three months. Terms keep a display order, and new terms show first. Give a term a
 * {@code lookup_key} so that you can refer to it by your own name instead of its ID.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class ContractTerm extends StripeObject implements HasId {
  /**
   * Unique identifier for the term, for example {@code ctrm_123}. The ID stays the same when you
   * update the term.
   */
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
   * Your own unique name for the term, for example {@code platform_fee}. You can use it instead of
   * the term ID to refer to the term in requests. It's unique among all terms on the contract.
   */
  @SerializedName("lookup_key")
  String lookupKey;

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
   * <p>Equal to {@code v2.billing.contract_term}.
   */
  @SerializedName("object")
  String object;

  /** Details of the pricing override. Present when {@code type} is {@code pricing_override}. */
  @SerializedName("pricing_override")
  PricingOverride pricingOverride;

  /** Details of the recurring price. Present when {@code type} is {@code recurring_price}. */
  @SerializedName("recurring_price")
  RecurringPrice recurringPrice;

  /** Details of the scheduled fee. Present when {@code type} is {@code scheduled_fee}. */
  @SerializedName("scheduled_fee")
  ScheduledFee scheduledFee;

  /** Present when {@code type} is {@code time_commitment}. */
  @SerializedName("time_commitment")
  TimeCommitment timeCommitment;

  /**
   * The kind of term. The attribute with the same name as the type holds the term's details. For
   * example, if {@code type} is {@code recurring_price}, then {@code recurring_price} holds the
   * details of the term.
   *
   * <p>One of {@code pricing_override}, {@code recurring_price}, {@code scheduled_fee}, or {@code
   * time_commitment}.
   */
  @SerializedName("type")
  String type;

  /** Details of the pricing override. Present when {@code type} is {@code pricing_override}. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class PricingOverride extends StripeObject {
    /**
     * Rules that choose which terms the override applies to. If this is empty, the override applies
     * to all {@code recurring_price} and {@code scheduled_fee} terms on the contract.
     */
    @SerializedName("criteria")
    List<ContractTerm.PricingOverride.Criterion> criteria;

    /** When the override stops changing prices. Empty if the override is open-ended. */
    @SerializedName("ends_at")
    EndsAt endsAt;

    /** How much to multiply the price by. Present when {@code type} is {@code multiply}. */
    @SerializedName("multiply")
    Multiply multiply;

    /** The new price. Present when {@code type} is {@code overwrite}. */
    @SerializedName("overwrite")
    Overwrite overwrite;

    /**
     * Decides which override wins when more than one override applies to the same term at the same
     * time. Lower numbers win. An override without a priority loses to any override that has one.
     * If two overrides have the same priority, or neither has one, an {@code overwrite} override
     * wins over a {@code multiply} override. If they're also the same type, the override that comes
     * first in the contract's list of terms wins. Overrides don't combine: only the winning
     * override changes the price.
     */
    @SerializedName("priority")
    Long priority;

    /** When the override starts to change prices. */
    @SerializedName("starts_at")
    StartsAt startsAt;

    /**
     * How the override changes the price. With {@code multiply}, Stripe multiplies the original
     * price by a factor, for example {@code 0.8} for 20% off. With {@code overwrite}, Stripe
     * replaces the original price with a new price.
     *
     * <p>One of {@code multiply}, or {@code overwrite}.
     */
    @SerializedName("type")
    String type;

    /**
     * For more details about Criterion, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Criterion extends StripeObject {
      /**
       * The IDs of the {@code recurring_price} and {@code scheduled_fee} terms that the rule names.
       */
      @SerializedName("terms")
      List<String> terms;

      /**
       * Whether the rule selects terms ({@code include}) or removes them from the selection ({@code
       * exclude}).
       *
       * <p>One of {@code exclude}, or {@code include}.
       */
      @SerializedName("type")
      String type;
    }

    /** When the override stops changing prices. Empty if the override is open-ended. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class EndsAt extends StripeObject {
      /** The exclusive end time. */
      @SerializedName("timestamp")
      Instant timestamp;
    }

    /** How much to multiply the price by. Present when {@code type} is {@code multiply}. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Multiply extends StripeObject {
      /**
       * The number to multiply the original price by, as a decimal string. For example, {@code
       * "0.85"} gives 15% off, and {@code "1.1"} adds 10%.
       */
      @SerializedName("factor")
      BigDecimal factor;
    }

    /** The new price. Present when {@code type} is {@code overwrite}. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Overwrite extends StripeObject {
      /**
       * How the new price calculates the amount. With {@code per_unit}, each unit costs {@code
       * unit_amount_decimal}. With {@code tiered}, the price depends on the quantity, as set in
       * {@code tiers}.
       *
       * <p>One of {@code per_unit}, or {@code tiered}.
       */
      @SerializedName("billing_scheme")
      String billingScheme;

      /** The price tiers, from the lowest quantity to the highest. */
      @SerializedName("tiers")
      List<ContractTerm.PricingOverride.Overwrite.Tier> tiers;

      /**
       * How Stripe uses {@code tiers}: {@code graduated} or {@code volume}. For more information,
       * see <a href="https://stripe.com/docs/subscriptions/pricing-models/tiered-pricing">tiered
       * pricing</a>.
       *
       * <p>One of {@code graduated}, or {@code volume}.
       */
      @SerializedName("tiers_mode")
      String tiersMode;

      /**
       * The new price of one unit in the smallest currency unit, as a decimal string. For example,
       * {@code "1500"} in {@code usd} is $15.00 per unit.
       */
      @SerializedName("unit_amount_decimal")
      BigDecimal unitAmountDecimal;

      /**
       * For more details about Tier, please refer to the <a href="https://docs.stripe.com/api">API
       * Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Tier extends StripeObject {
        /**
         * A fixed amount for the tier in the smallest currency unit, as a decimal string. With
         * {@code graduated}, Stripe adds the flat amount of each tier that the quantity reaches.
         * With {@code volume}, Stripe adds only the flat amount of the selected tier.
         */
        @SerializedName("flat_amount_decimal")
        BigDecimal flatAmountDecimal;

        /**
         * The price of each unit in this tier in the smallest currency unit, as a decimal string.
         */
        @SerializedName("unit_amount_decimal")
        BigDecimal unitAmountDecimal;

        /**
         * The largest quantity in this tier. The tier includes this quantity. Empty for the last
         * tier, which has no upper limit.
         */
        @SerializedName("up_to")
        @JsonAdapter(StringInt64TypeAdapter.class)
        Long upTo;
      }
    }

    /** When the override starts to change prices. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class StartsAt extends StripeObject {
      /** The start time. The period includes this exact time. */
      @SerializedName("timestamp")
      Instant timestamp;
    }
  }

  /** Details of the recurring price. Present when {@code type} is {@code recurring_price}. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class RecurringPrice extends StripeObject {
    /** The exclusive end of the term. Empty if the term is open-ended. */
    @SerializedName("ends_at")
    EndsAt endsAt;

    /**
     * The ID of the recurring price to bill, for example {@code price_123}. The price sets the
     * amount and the billing interval, such as $20 per seat each month.
     */
    @SerializedName("price")
    String price;

    /**
     * The current number of units, as a decimal string. For example, {@code "50"} for 50 seats. To
     * see how the quantity changed over time, use the List contract term quantity changes endpoint.
     */
    @SerializedName("quantity")
    BigDecimal quantity;

    /** When the term starts. */
    @SerializedName("starts_at")
    StartsAt startsAt;

    /** The exclusive end of the term. Empty if the term is open-ended. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class EndsAt extends StripeObject {
      /** The exclusive end time. */
      @SerializedName("timestamp")
      Instant timestamp;
    }

    /** When the term starts. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class StartsAt extends StripeObject {
      /** The start time. The period includes this exact time. */
      @SerializedName("timestamp")
      Instant timestamp;
    }
  }

  /** Details of the scheduled fee. Present when {@code type} is {@code scheduled_fee}. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class ScheduledFee extends StripeObject {
    /**
     * The payments of the fee, with the amount and bill time of each. Payments that Stripe already
     * billed stay in the list.
     */
    @SerializedName("bill_schedule")
    BillSchedule billSchedule;

    /** The ID of the product that the fee bills, for example {@code prod_123}. */
    @SerializedName("product")
    String product;

    /**
     * The period that the fee pays for, for example the year of onboarding support that a setup fee
     * covers. Stripe shows this period on the invoice and uses it for revenue recognition.
     */
    @SerializedName("service_period")
    ServicePeriod servicePeriod;

    /**
     * The payments of the fee, with the amount and bill time of each. Payments that Stripe already
     * billed stay in the list.
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class BillSchedule extends StripeObject {
      /**
       * The payments, with the amount and bill time of each. Payments that Stripe already billed
       * stay in the list.
       */
      @SerializedName("custom")
      List<ContractTerm.ScheduledFee.BillSchedule.Custom> custom;

      /**
       * The kind of schedule. With {@code custom}, each payment is listed in {@code custom}.
       *
       * <p>Equal to {@code custom}.
       */
      @SerializedName("type")
      String type;

      /**
       * For more details about Custom, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Custom extends StripeObject {
        /** When Stripe bills this payment. */
        @SerializedName("bill_at")
        BillAt billAt;

        /**
         * The number of units, as a decimal string. For example, a {@code unit_amount_decimal} of
         * {@code "10000"} and a {@code quantity} of {@code "3"} bills $300.00 in {@code usd}.
         */
        @SerializedName("quantity")
        BigDecimal quantity;

        /**
         * The price of one unit in the smallest currency unit, as a decimal string. For example,
         * {@code "250000"} in {@code usd} is $2,500.00.
         */
        @SerializedName("unit_amount_decimal")
        BigDecimal unitAmountDecimal;

        /** When Stripe bills this payment. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class BillAt extends StripeObject {
          /** The time at which Stripe bills the amount. */
          @SerializedName("timestamp")
          Instant timestamp;
        }
      }
    }

    /**
     * The period that the fee pays for, for example the year of onboarding support that a setup fee
     * covers. Stripe shows this period on the invoice and uses it for revenue recognition.
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class ServicePeriod extends StripeObject {
      /** The exclusive end of the service period. */
      @SerializedName("ends_at")
      EndsAt endsAt;

      /** The inclusive start of the service period. */
      @SerializedName("starts_at")
      StartsAt startsAt;

      /** The exclusive end of the service period. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class EndsAt extends StripeObject {
        /** The exclusive end time. */
        @SerializedName("timestamp")
        Instant timestamp;
      }

      /** The inclusive start of the service period. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class StartsAt extends StripeObject {
        /** The start time. The period includes this exact time. */
        @SerializedName("timestamp")
        Instant timestamp;
      }
    }
  }

  /** Present when {@code type} is {@code time_commitment}. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class TimeCommitment extends StripeObject {
    /** When the commitment ends. {@code null} means the commitment has no end. */
    @SerializedName("ends_at")
    EndsAt endsAt;

    /** Present when {@code type} is {@code notice_period}. */
    @SerializedName("notice_period")
    NoticePeriod noticePeriod;

    /** Present when {@code type} is {@code recurring_interval}. */
    @SerializedName("recurring_interval")
    RecurringInterval recurringInterval;

    /** When the commitment starts. */
    @SerializedName("starts_at")
    StartsAt startsAt;

    /**
     * The type of cancellation restriction imposed by this commitment.
     *
     * <p>One of {@code billing_period}, {@code full_term}, {@code notice_period}, or {@code
     * recurring_interval}.
     */
    @SerializedName("type")
    String type;

    /** When the commitment ends. {@code null} means the commitment has no end. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class EndsAt extends StripeObject {
      /** The exclusive end time. */
      @SerializedName("timestamp")
      Instant timestamp;
    }

    /** Present when {@code type} is {@code notice_period}. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class NoticePeriod extends StripeObject {
      /**
       * The interval type of notice period commitment.
       *
       * <p>One of {@code day}, {@code month}, {@code week}, or {@code year}.
       */
      @SerializedName("interval")
      String interval;

      /** The number of intervals in the notice period. */
      @SerializedName("interval_count")
      Long intervalCount;
    }

    /** Present when {@code type} is {@code recurring_interval}. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class RecurringInterval extends StripeObject {
      /**
       * The interval type of recurring interval commitment.
       *
       * <p>One of {@code day}, {@code month}, {@code week}, or {@code year}.
       */
      @SerializedName("interval")
      String interval;

      /** The number of intervals in the recurring interval. */
      @SerializedName("interval_count")
      Long intervalCount;
    }

    /** When the commitment starts. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class StartsAt extends StripeObject {
      /** The start timestamp. */
      @SerializedName("timestamp")
      Instant timestamp;

      /**
       * The type of {@code starts_at}.
       *
       * <p>One of {@code activation}, or {@code timestamp}.
       */
      @SerializedName("type")
      String type;
    }
  }
}
