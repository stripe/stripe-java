// File generated from our OpenAPI spec
package com.stripe.model.v2.billing;

import com.google.gson.annotations.SerializedName;
import com.stripe.model.HasId;
import com.stripe.model.StripeObject;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * A Billing Intent Action represents a specific operation within a Billing Intent, such as
 * subscribing to a Pricing Plan, modifying a subscription's quantity, or deactivating service. Each
 * action has a specific type and associated details that define what change will be made when the
 * Intent is committed.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class IntentAction extends StripeObject implements HasId {
  /** Details for an apply action. */
  @SerializedName("apply")
  Apply apply;

  /** Time at which the object was created. */
  @SerializedName("created")
  Instant created;

  /** Details for a deactivate action. */
  @SerializedName("deactivate")
  Deactivate deactivate;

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

  /** Details for a modify action. */
  @SerializedName("modify")
  Modify modify;

  /**
   * String representing the object's type. Objects of the same type share the same value of the
   * object field.
   *
   * <p>Equal to {@code v2.billing.intent_action}.
   */
  @SerializedName("object")
  String object;

  /** Details for a remove action. */
  @SerializedName("remove")
  Remove remove;

  /** Details for a subscribe action. */
  @SerializedName("subscribe")
  Subscribe subscribe;

  /**
   * Type of the Billing Intent Action.
   *
   * <p>One of {@code apply}, {@code deactivate}, {@code modify}, {@code remove}, or {@code
   * subscribe}.
   */
  @SerializedName("type")
  String type;

  /** Details for an apply action. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Apply extends StripeObject {
    /** Details for applying a discount. */
    @SerializedName("discount")
    Discount discount;

    /** When the apply action takes effect. If not specified, defaults to on_reserve. */
    @SerializedName("effective_at")
    EffectiveAt effectiveAt;

    /** Details for applying a discount rule to future invoices. */
    @SerializedName("invoice_discount_rule")
    InvoiceDiscountRule invoiceDiscountRule;

    /** Details for applying a spend modifier rule. Only present if type is spend_modifier_rule. */
    @SerializedName("spend_modifier_rule")
    SpendModifierRule spendModifierRule;

    /**
     * Type of the apply action details.
     *
     * <p>One of {@code discount}, {@code invoice_discount_rule}, or {@code spend_modifier_rule}.
     */
    @SerializedName("type")
    String type;

    /** Details for applying a discount. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Discount extends StripeObject {
      /** The ID of the Coupon applied. */
      @SerializedName("coupon")
      String coupon;

      /** The ID of the created Discount. */
      @SerializedName("discount")
      String discount;

      /** The ID of the PromotionCode applied. */
      @SerializedName("promotion_code")
      String promotionCode;

      /**
       * Type of the discount.
       *
       * <p>One of {@code coupon}, or {@code promotion_code}.
       */
      @SerializedName("type")
      String type;
    }

    /** When the apply action takes effect. If not specified, defaults to on_reserve. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class EffectiveAt extends StripeObject {
      /**
       * The timestamp at which the apply action takes effect. Only present if type is timestamp.
       * Only allowed for discount actions.
       */
      @SerializedName("timestamp")
      Instant timestamp;

      /**
       * When the apply action takes effect.
       *
       * <p>One of {@code current_billing_period_end}, {@code current_billing_period_start}, {@code
       * next_billing_period_start}, {@code on_reserve}, or {@code timestamp}.
       */
      @SerializedName("type")
      String type;
    }

    /** Details for applying a discount rule to future invoices. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class InvoiceDiscountRule extends StripeObject {
      /**
       * The entity that the discount rule applies to, for example, the Billing Group.
       *
       * <p>One of {@code cadence}, or {@code group}.
       */
      @SerializedName("applies_to")
      String appliesTo;

      /**
       * The ID of the created discount rule. This is only present once the Billing Intent is
       * committed and the discount rule is created.
       */
      @SerializedName("invoice_discount_rule")
      String invoiceDiscountRule;

      /** Configuration for percentage off discount. */
      @SerializedName("percent_off")
      PercentOff percentOff;

      /**
       * Type of the discount rule.
       *
       * <p>Equal to {@code percent_off}.
       */
      @SerializedName("type")
      String type;

      /** Configuration for percentage off discount. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class PercentOff extends StripeObject {
        /** The maximum number of times this discount can be applied for this billing group. */
        @SerializedName("maximum_applications")
        MaximumApplications maximumApplications;

        /**
         * Percent that is taken off the amount. For example, a percent_off of 50.0 reduces a 100
         * USD amount to 50 USD.
         */
        @SerializedName("percent_off")
        BigDecimal percentOff;

        /** The maximum number of times this discount can be applied for this billing group. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class MaximumApplications extends StripeObject {
          /**
           * The type of maximum applications configuration.
           *
           * <p>Equal to {@code indefinite}.
           */
          @SerializedName("type")
          String type;
        }
      }
    }

    /** Details for applying a spend modifier rule. Only present if type is spend_modifier_rule. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class SpendModifierRule extends StripeObject implements HasId {
      /**
       * What the spend modifier applies to.
       *
       * <p>Equal to {@code cadence}.
       */
      @SerializedName("applies_to")
      String appliesTo;

      /** The ID of the spend modifier. */
      @Getter(onMethod_ = {@Override})
      @SerializedName("id")
      String id;

      /**
       * Details for max billing period spend modifier. Only present if type is
       * max_billing_period_spend.
       */
      @SerializedName("max_billing_period_spend")
      MaxBillingPeriodSpend maxBillingPeriodSpend;

      /**
       * Type of the spend modifier.
       *
       * <p>Equal to {@code max_billing_period_spend}.
       */
      @SerializedName("type")
      String type;

      /**
       * Details for max billing period spend modifier. Only present if type is
       * max_billing_period_spend.
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class MaxBillingPeriodSpend extends StripeObject {
        /** The maximum amount allowed for the billing period. */
        @SerializedName("amount")
        Amount amount;

        /** The configuration for the overage rate for the custom pricing unit. */
        @SerializedName("custom_pricing_unit_overage_rate")
        CustomPricingUnitOverageRate customPricingUnitOverageRate;

        /** The maximum amount allowed for the billing period. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Amount extends StripeObject {
          /** The custom pricing unit amount. */
          @SerializedName("custom_pricing_unit")
          CustomPricingUnit customPricingUnit;

          /**
           * The type of the amount.
           *
           * <p>Equal to {@code custom_pricing_unit}.
           */
          @SerializedName("type")
          String type;

          /** The custom pricing unit amount. */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class CustomPricingUnit extends StripeObject implements HasId {
            /** The id of the custom pricing unit. */
            @Getter(onMethod_ = {@Override})
            @SerializedName("id")
            String id;

            /** The value of the custom pricing unit. */
            @SerializedName("value")
            String value;
          }
        }

        /** The configuration for the overage rate for the custom pricing unit. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class CustomPricingUnitOverageRate extends StripeObject implements HasId {
          /** ID of the custom pricing unit overage rate. */
          @Getter(onMethod_ = {@Override})
          @SerializedName("id")
          String id;
        }
      }
    }
  }

  /** Details for a deactivate action. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Deactivate extends StripeObject {
    /** Details about why the cancellation was requested by the user. */
    @SerializedName("cancellation_details")
    CancellationDetails cancellationDetails;

    /**
     * Allows users to override the collect at behavior.
     *
     * <p>One of {@code next_billing_date}, or {@code on_effective_at}.
     */
    @SerializedName("collect_at")
    String collectAt;

    /**
     * When the deactivate action takes effect. If not specified, the default behavior is
     * on_reserve.
     */
    @SerializedName("effective_at")
    EffectiveAt effectiveAt;

    /** Details for deactivating a Pricing Plan Subscription. */
    @SerializedName("pricing_plan_subscription_details")
    PricingPlanSubscriptionDetails pricingPlanSubscriptionDetails;

    /**
     * Type of the action details.
     *
     * <p>One of {@code pricing_plan_subscription_details}, or {@code subscription_details}.
     */
    @SerializedName("type")
    String type;

    /** Details about why the cancellation was requested by the user. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class CancellationDetails extends StripeObject {
      /**
       * Additional comments about why the user canceled the subscription, if the subscription was
       * canceled explicitly by the user.
       */
      @SerializedName("comment")
      String comment;

      /**
       * The customer submitted reason for why they canceled, if the subscription was canceled
       * explicitly by the user.
       *
       * <p>One of {@code customer_service}, {@code low_quality}, {@code missing_features}, {@code
       * other}, {@code switched_service}, {@code too_complex}, {@code too_expensive}, or {@code
       * unused}.
       */
      @SerializedName("feedback")
      String feedback;
    }

    /**
     * When the deactivate action takes effect. If not specified, the default behavior is
     * on_reserve.
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class EffectiveAt extends StripeObject {
      /**
       * The timestamp at which the deactivate action takes effect. Only present if type is
       * timestamp.
       */
      @SerializedName("timestamp")
      Instant timestamp;

      /**
       * When the deactivate action takes effect.
       *
       * <p>One of {@code current_billing_period_end}, {@code current_billing_period_start}, {@code
       * on_reserve}, or {@code timestamp}.
       */
      @SerializedName("type")
      String type;
    }

    /** Details for deactivating a Pricing Plan Subscription. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class PricingPlanSubscriptionDetails extends StripeObject {
      /** Configurations for overriding behaviors related to the subscription. */
      @SerializedName("overrides")
      Overrides overrides;

      /** ID of the Pricing Plan Subscription to deactivate. */
      @SerializedName("pricing_plan_subscription")
      String pricingPlanSubscription;

      /** Configurations for overriding behaviors related to the subscription. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Overrides extends StripeObject {
        /** Configurations for behaviors when the action takes effect during the service period. */
        @SerializedName("partial_period_behaviors")
        List<IntentAction.Deactivate.PricingPlanSubscriptionDetails.Overrides.PartialPeriodBehavior>
            partialPeriodBehaviors;

        /**
         * For more details about PartialPeriodBehavior, please refer to the <a
         * href="https://docs.stripe.com/api">API Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class PartialPeriodBehavior extends StripeObject {
          /**
           * Overrides the behavior for license fee components when the action takes effect during
           * the service period.
           */
          @SerializedName("license_fee")
          LicenseFee licenseFee;

          /**
           * The type of behavior to override.
           *
           * <p>One of {@code license_fee}, or {@code recurring_credit_grant}.
           */
          @SerializedName("type")
          String type;

          /**
           * Overrides the behavior for license fee components when the action takes effect during
           * the service period.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class LicenseFee extends StripeObject {
            /**
             * The proration behavior for the partial servicing period. Defines how we prorate the
             * license fee when the user is deactivating. If not specified, defaults to none.
             *
             * <p>One of {@code none}, or {@code prorated}.
             */
            @SerializedName("credit_proration_behavior")
            String creditProrationBehavior;
          }
        }
      }
    }
  }

  /** Details for a modify action. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Modify extends StripeObject {
    /**
     * Allows users to override the collect at behavior.
     *
     * <p>One of {@code next_billing_date}, or {@code on_effective_at}.
     */
    @SerializedName("collect_at")
    String collectAt;

    /**
     * When the modify action takes effect. If not specified, the default behavior is on_reserve.
     */
    @SerializedName("effective_at")
    EffectiveAt effectiveAt;

    /** Details for modifying a Pricing Plan Subscription. */
    @SerializedName("pricing_plan_subscription_details")
    PricingPlanSubscriptionDetails pricingPlanSubscriptionDetails;

    /**
     * Type of the action details.
     *
     * <p>One of {@code pricing_plan_subscription_details}, or {@code subscription_details}.
     */
    @SerializedName("type")
    String type;

    /**
     * When the modify action takes effect. If not specified, the default behavior is on_reserve.
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class EffectiveAt extends StripeObject {
      /**
       * The timestamp at which the modify action takes effect. Only present if type is timestamp.
       */
      @SerializedName("timestamp")
      Instant timestamp;

      /**
       * When the modify action takes effect.
       *
       * <p>One of {@code current_billing_period_start}, {@code on_reserve}, or {@code timestamp}.
       */
      @SerializedName("type")
      String type;
    }

    /** Details for modifying a Pricing Plan Subscription. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class PricingPlanSubscriptionDetails extends StripeObject {
      /** New configurations for the components of the Pricing Plan. */
      @SerializedName("component_configurations")
      List<IntentAction.Modify.PricingPlanSubscriptionDetails.ComponentConfiguration>
          componentConfigurations;

      /** ID of the new Pricing Plan. */
      @SerializedName("new_pricing_plan")
      String newPricingPlan;

      /** Version of the Pricing Plan to use. */
      @SerializedName("new_pricing_plan_version")
      String newPricingPlanVersion;

      /** Configurations for overriding behaviors related to the subscription. */
      @SerializedName("overrides")
      Overrides overrides;

      /** ID of the Pricing Plan Subscription to modify. */
      @SerializedName("pricing_plan_subscription")
      String pricingPlanSubscription;

      /**
       * For more details about ComponentConfiguration, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class ComponentConfiguration extends StripeObject {
        /** Lookup key for the pricing plan component. */
        @SerializedName("lookup_key")
        String lookupKey;

        /** ID of the pricing plan component. */
        @SerializedName("pricing_plan_component")
        String pricingPlanComponent;

        /** Quantity of the component to be used. */
        @SerializedName("quantity")
        Long quantity;
      }

      /** Configurations for overriding behaviors related to the subscription. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Overrides extends StripeObject {
        /** Configurations for behaviors when the action takes effect during the service period. */
        @SerializedName("partial_period_behaviors")
        List<IntentAction.Modify.PricingPlanSubscriptionDetails.Overrides.PartialPeriodBehavior>
            partialPeriodBehaviors;

        /**
         * For more details about PartialPeriodBehavior, please refer to the <a
         * href="https://docs.stripe.com/api">API Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class PartialPeriodBehavior extends StripeObject {
          /**
           * Overrides the behavior for license fee components when the action takes effect during
           * the service period.
           */
          @SerializedName("license_fee")
          LicenseFee licenseFee;

          /**
           * Overrides the behavior for recurring credit grant components when the action takes
           * effect during the service period.
           */
          @SerializedName("recurring_credit_grant")
          RecurringCreditGrant recurringCreditGrant;

          /**
           * The type of behavior to override.
           *
           * <p>One of {@code license_fee}, or {@code recurring_credit_grant}.
           */
          @SerializedName("type")
          String type;

          /**
           * Overrides the behavior for license fee components when the action takes effect during
           * the service period.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class LicenseFee extends StripeObject {
            /**
             * The proration behavior for the partial servicing period. Defines how we prorate the
             * license fee when the user modifies the subscription. If not specified, defaults to
             * prorated.
             *
             * <p>One of {@code none}, or {@code prorated}.
             */
            @SerializedName("credit_proration_behavior")
            String creditProrationBehavior;

            /**
             * The proration behavior for the partial servicing period. Defines how we prorate the
             * license fee when the user modifies the subscription. If not specified, defaults to
             * prorated.
             *
             * <p>One of {@code none}, or {@code prorated}.
             */
            @SerializedName("debit_proration_behavior")
            String debitProrationBehavior;
          }

          /**
           * Overrides the behavior for recurring credit grant components when the action takes
           * effect during the service period.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class RecurringCreditGrant extends StripeObject {
            /**
             * Controls credit grant creation behavior during partial periods. If not specified,
             * defaults to full_credits.
             *
             * <p>One of {@code full_credits}, or {@code none}.
             */
            @SerializedName("create_behavior")
            String createBehavior;
          }
        }
      }
    }
  }

  /** Details for a remove action. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Remove extends StripeObject {
    /** When the remove action takes effect. If not specified, defaults to on_reserve. */
    @SerializedName("effective_at")
    EffectiveAt effectiveAt;

    /** The ID of the discount rule to remove for future invoices. */
    @SerializedName("invoice_discount_rule")
    String invoiceDiscountRule;

    /** The ID of the spend modifier rule removed. */
    @SerializedName("spend_modifier_rule")
    String spendModifierRule;

    /**
     * Type of the remove action.
     *
     * <p>One of {@code invoice_discount_rule}, or {@code spend_modifier_rule}.
     */
    @SerializedName("type")
    String type;

    /** When the remove action takes effect. If not specified, defaults to on_reserve. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class EffectiveAt extends StripeObject {
      /**
       * When the remove action takes effect.
       *
       * <p>One of {@code current_billing_period_end}, or {@code on_reserve}.
       */
      @SerializedName("type")
      String type;
    }
  }

  /** Details for a subscribe action. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Subscribe extends StripeObject {
    /**
     * Allows users to override the collect at behavior.
     *
     * <p>One of {@code next_billing_date}, or {@code on_effective_at}.
     */
    @SerializedName("collect_at")
    String collectAt;

    /**
     * When the subscribe action takes effect. If not specified, the default behavior is on_reserve.
     */
    @SerializedName("effective_at")
    EffectiveAt effectiveAt;

    /** Details for subscribing to a Pricing Plan. */
    @SerializedName("pricing_plan_subscription_details")
    PricingPlanSubscriptionDetails pricingPlanSubscriptionDetails;

    /** Details for subscribing to a subscription. */
    @SerializedName("subscription_details")
    SubscriptionDetails subscriptionDetails;

    /**
     * Type of the action details.
     *
     * <p>One of {@code pricing_plan_subscription_details}, or {@code subscription_details}.
     */
    @SerializedName("type")
    String type;

    /**
     * When the subscribe action takes effect. If not specified, the default behavior is on_reserve.
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class EffectiveAt extends StripeObject {
      /**
       * The timestamp at which the subscribe action takes effect. Only present if type is
       * timestamp.
       */
      @SerializedName("timestamp")
      Instant timestamp;

      /**
       * When the subscribe action takes effect.
       *
       * <p>One of {@code current_billing_period_start}, {@code on_reserve}, or {@code timestamp}.
       */
      @SerializedName("type")
      String type;
    }

    /** Details for subscribing to a Pricing Plan. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class PricingPlanSubscriptionDetails extends StripeObject {
      /** Configurations for the components of the Pricing Plan. */
      @SerializedName("component_configurations")
      List<IntentAction.Subscribe.PricingPlanSubscriptionDetails.ComponentConfiguration>
          componentConfigurations;

      /**
       * Set of <a href="https://stripe.com/docs/api/metadata">key-value pairs</a> that you can
       * attach to an object. This can be useful for storing additional information about the object
       * in a structured format.
       */
      @SerializedName("metadata")
      Map<String, String> metadata;

      /** Configurations for overriding behaviors related to the subscription. */
      @SerializedName("overrides")
      Overrides overrides;

      /** ID of the Pricing Plan to subscribe to. */
      @SerializedName("pricing_plan")
      String pricingPlan;

      /**
       * ID of the created Pricing Plan Subscription. This is only present once the Billing Intent
       * is committed and the Pricing Plan Subscription is created.
       */
      @SerializedName("pricing_plan_subscription")
      String pricingPlanSubscription;

      /** Version of the Pricing Plan to use. */
      @SerializedName("pricing_plan_version")
      String pricingPlanVersion;

      /**
       * For more details about ComponentConfiguration, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class ComponentConfiguration extends StripeObject {
        /** Lookup key for the pricing plan component. */
        @SerializedName("lookup_key")
        String lookupKey;

        /** ID of the pricing plan component. */
        @SerializedName("pricing_plan_component")
        String pricingPlanComponent;

        /** Quantity of the component to be used. */
        @SerializedName("quantity")
        Long quantity;
      }

      /** Configurations for overriding behaviors related to the subscription. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Overrides extends StripeObject {
        /** Configurations for behaviors when the action takes effect during the service period. */
        @SerializedName("partial_period_behaviors")
        List<IntentAction.Subscribe.PricingPlanSubscriptionDetails.Overrides.PartialPeriodBehavior>
            partialPeriodBehaviors;

        /**
         * For more details about PartialPeriodBehavior, please refer to the <a
         * href="https://docs.stripe.com/api">API Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class PartialPeriodBehavior extends StripeObject {
          /**
           * Overrides the behavior for license fee components when the action takes effect during
           * the service period.
           */
          @SerializedName("license_fee")
          LicenseFee licenseFee;

          /**
           * Overrides the behavior for recurring credit grant components when the action takes
           * effect during the service period.
           */
          @SerializedName("recurring_credit_grant")
          RecurringCreditGrant recurringCreditGrant;

          /**
           * The type of behavior to override.
           *
           * <p>One of {@code license_fee}, or {@code recurring_credit_grant}.
           */
          @SerializedName("type")
          String type;

          /**
           * Overrides the behavior for license fee components when the action takes effect during
           * the service period.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class LicenseFee extends StripeObject {
            /**
             * The proration behavior for the partial servicing period. Defines how we prorate the
             * license fee when the user is subscribing. If not specified, defaults to prorated.
             *
             * <p>One of {@code none}, or {@code prorated}.
             */
            @SerializedName("debit_proration_behavior")
            String debitProrationBehavior;
          }

          /**
           * Overrides the behavior for recurring credit grant components when the action takes
           * effect during the service period.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class RecurringCreditGrant extends StripeObject {
            /**
             * Controls credit grant creation behavior during partial periods. If not specified,
             * defaults to full_credits.
             *
             * <p>One of {@code full_credits}, or {@code none}.
             */
            @SerializedName("create_behavior")
            String createBehavior;
          }
        }
      }
    }

    /** Details for subscribing to a subscription. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class SubscriptionDetails extends StripeObject {
      /**
       * The subscription’s description, meant to be displayable to the customer. Use this field to
       * optionally store an explanation of the subscription for rendering in Stripe surfaces and
       * certain local payment methods UIs.
       */
      @SerializedName("description")
      String description;

      /** A list of up to 20 subscription items, each with an attached price. */
      @SerializedName("items")
      List<IntentAction.Subscribe.SubscriptionDetails.Item> items;

      /**
       * Set of key-value pairs that you can attach to an object. This can be useful for storing
       * additional information about the object in a structured format.
       */
      @SerializedName("metadata")
      Map<String, String> metadata;

      /**
       * The ID of the created Subscription. This is only present once the Billing Intent is
       * committed and the Subscription is created.
       */
      @SerializedName("subscription")
      String subscription;

      /**
       * For more details about Item, please refer to the <a href="https://docs.stripe.com/api">API
       * Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Item extends StripeObject {
        /**
         * Set of key-value pairs that you can attach to an object. This can be useful for storing
         * additional information about the object in a structured format.
         */
        @SerializedName("metadata")
        Map<String, String> metadata;

        /** The ID of the price object. */
        @SerializedName("price")
        String price;

        /** Quantity for this item. If not provided, defaults to 1. */
        @SerializedName("quantity")
        Long quantity;
      }
    }
  }
}
