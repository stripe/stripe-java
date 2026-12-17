// File generated from our OpenAPI spec
package com.stripe.model.radar;

import com.google.gson.annotations.SerializedName;
import com.stripe.exception.StripeException;
import com.stripe.model.Address;
import com.stripe.model.ExpandableField;
import com.stripe.model.HasId;
import com.stripe.model.PaymentMethod;
import com.stripe.model.StripeActiveObject;
import com.stripe.model.StripeObject;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.param.radar.PaymentEvaluationCreateParams;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * Payment Evaluations represent the risk lifecycle of an externally processed payment. It includes
 * the Radar risk score from Stripe, payment outcome taken by the merchant or processor, and any
 * post transaction events, such as refunds or disputes. See the <a
 * href="https://stripe.com/radar/multiprocessor">Radar API guide</a> for integration steps.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class PaymentEvaluation extends ApiResource implements HasId {
  @SerializedName("additional_details")
  AdditionalDetails additionalDetails;

  /** Client device metadata attached to this payment evaluation. */
  @SerializedName("client_device_metadata_details")
  ClientDeviceMetadataDetails clientDeviceMetadataDetails;

  /** Time at which the object was created. Measured in seconds since the Unix epoch. */
  @SerializedName("created_at")
  Long createdAt;

  /** Customer details attached to this payment evaluation. */
  @SerializedName("customer_details")
  CustomerDetails customerDetails;

  /**
   * Event information associated with the payment evaluation, such as refunds, dispute, early fraud
   * warnings, or user interventions.
   */
  @SerializedName("events")
  List<PaymentEvaluation.Event> events;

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
   * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can attach
   * to an object. This can be useful for storing additional information about the object in a
   * structured format.
   */
  @SerializedName("metadata")
  Map<String, String> metadata;

  /**
   * String representing the object's type. Objects of the same type share the same value.
   *
   * <p>Equal to {@code radar.payment_evaluation}.
   */
  @SerializedName("object")
  String object;

  /** Indicates the final outcome for the payment evaluation. */
  @SerializedName("outcome")
  Outcome outcome;

  /** Payment details attached to this payment evaluation. */
  @SerializedName("payment_details")
  PaymentDetails paymentDetails;

  /**
   * Recommended action for this payment based on its evaluated signals and rules.
   *
   * <p>One of {@code block}, {@code continue}, {@code continue_with_manual_review}, {@code
   * request_three_d_secure}, or {@code reroute}.
   */
  @SerializedName("recommended_action")
  String recommendedAction;

  /**
   * The signals requested for this payment evaluation. Only returned when creating a payment
   * evaluation. Includes the default signal list when {@code requested_signals} is omitted from the
   * request.
   */
  @SerializedName("requested_signals")
  List<String> requestedSignals;

  /** Details about Radar Rules associated with the payment evaluation. */
  @SerializedName("rules")
  Rules rules;

  /** Collection of signals for this payment evaluation. */
  @SerializedName("signals")
  Signals signals;

  /**
   * Request a Radar API fraud risk score from Stripe for a payment before sending it for external
   * processor authorization.
   */
  public static PaymentEvaluation create(Map<String, Object> params) throws StripeException {
    return create(params, (RequestOptions) null);
  }

  /**
   * Request a Radar API fraud risk score from Stripe for a payment before sending it for external
   * processor authorization.
   */
  public static PaymentEvaluation create(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = "/v1/radar/payment_evaluations";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getGlobalResponseGetter().request(request, PaymentEvaluation.class);
  }

  /**
   * Request a Radar API fraud risk score from Stripe for a payment before sending it for external
   * processor authorization.
   */
  public static PaymentEvaluation create(PaymentEvaluationCreateParams params)
      throws StripeException {
    return create(params, (RequestOptions) null);
  }

  /**
   * Request a Radar API fraud risk score from Stripe for a payment before sending it for external
   * processor authorization.
   */
  public static PaymentEvaluation create(
      PaymentEvaluationCreateParams params, RequestOptions options) throws StripeException {
    String path = "/v1/radar/payment_evaluations";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, PaymentEvaluation.class);
  }

  /**
   * For more details about AdditionalDetails, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class AdditionalDetails extends StripeObject {
    @SerializedName("name_verification")
    NameVerification nameVerification;

    /**
     * For more details about NameVerification, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class NameVerification extends StripeObject {
      /**
       * The name verification result.
       *
       * <p>One of {@code fail}, {@code not_provided}, {@code partial_match}, {@code pass}, or
       * {@code unavailable}.
       */
      @SerializedName("outcome")
      String outcome;
    }
  }

  /** Client device metadata attached to this payment evaluation. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class ClientDeviceMetadataDetails extends StripeObject {
    /**
     * Direct client device attributes such as IP address and user agent. Use this as an alternative
     * to radar_session when a Radar Session isn't available.
     */
    @SerializedName("data")
    Data data;

    /**
     * ID for the Radar Session associated with the payment evaluation. A <a
     * href="https://docs.stripe.com/radar/radar-session">Radar Session</a> is a snapshot of the
     * browser metadata and device details that help Radar make more accurate predictions on your
     * payments.
     */
    @SerializedName("radar_session")
    String radarSession;

    /**
     * Direct client device attributes such as IP address and user agent. Use this as an alternative
     * to radar_session when a Radar Session isn't available.
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Data extends StripeObject {
      /** The IP address of the client device. */
      @SerializedName("ip")
      String ip;

      /** Pasted fields from the checkout flow. */
      @SerializedName("pasted_fields")
      List<String> pastedFields;

      /** The referrer of the client device. */
      @SerializedName("referrer")
      String referrer;

      /** The time on page in milliseconds. */
      @SerializedName("time_on_page_ms")
      Long timeOnPageMs;

      /** The user agent of the client device. */
      @SerializedName("user_agent")
      String userAgent;
    }
  }

  /** Customer details attached to this payment evaluation. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class CustomerDetails extends StripeObject {
    /** The ID of the customer associated with the payment evaluation. */
    @SerializedName("customer")
    String customer;

    /** The ID of the Account representing the customer associated with the payment evaluation. */
    @SerializedName("customer_account")
    String customerAccount;

    /** The customer's email address. */
    @SerializedName("email")
    String email;

    /** The customer's full name or business name. */
    @SerializedName("name")
    String name;

    /** The customer's phone number. */
    @SerializedName("phone")
    String phone;
  }

  /** Event reported for this payment evaluation. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Event extends StripeObject {
    /** Dispute opened event details attached to this payment evaluation. */
    @SerializedName("dispute_opened")
    DisputeOpened disputeOpened;

    /** Early Fraud Warning Received event details attached to this payment evaluation. */
    @SerializedName("early_fraud_warning_received")
    EarlyFraudWarningReceived earlyFraudWarningReceived;

    /** Timestamp when the event occurred. */
    @SerializedName("occurred_at")
    Long occurredAt;

    /** Refunded Event details attached to this payment evaluation. */
    @SerializedName("refunded")
    Refunded refunded;

    /**
     * Indicates the type of event attached to the payment evaluation.
     *
     * <p>One of {@code dispute_opened}, {@code early_fraud_warning_received}, {@code refunded},
     * {@code user_intervention_raised}, or {@code user_intervention_resolved}.
     */
    @SerializedName("type")
    String type;

    /** User intervention raised event details attached to this payment evaluation. */
    @SerializedName("user_intervention_raised")
    UserInterventionRaised userInterventionRaised;

    /** User Intervention Resolved Event details attached to this payment evaluation. */
    @SerializedName("user_intervention_resolved")
    UserInterventionResolved userInterventionResolved;

    /** Dispute opened event details attached to this payment evaluation. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class DisputeOpened extends StripeObject {
      /**
       * Amount to dispute for this payment. A positive integer representing how much to charge in
       * <a href="https://docs.stripe.com/currencies#zero-decimal">the smallest currency unit</a>
       * (for example, 100 cents to charge 1.00 USD or 100 to charge 100 Yen, a zero-decimal
       * currency).
       */
      @SerializedName("amount")
      Long amount;

      /**
       * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency
       * code</a>, in lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported
       * currency</a>.
       */
      @SerializedName("currency")
      String currency;

      /**
       * Reason given by cardholder for dispute.
       *
       * <p>One of {@code account_not_available}, {@code credit_not_processed}, {@code
       * customer_initiated}, {@code duplicate}, {@code fraudulent}, {@code general}, {@code
       * noncompliant}, {@code product_not_received}, {@code product_unacceptable}, {@code
       * subscription_canceled}, or {@code unrecognized}.
       */
      @SerializedName("reason")
      String reason;
    }

    /** Early Fraud Warning Received event details attached to this payment evaluation. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class EarlyFraudWarningReceived extends StripeObject {
      /**
       * The type of fraud labeled by the issuer.
       *
       * <p>One of {@code made_with_lost_card}, {@code made_with_stolen_card}, {@code other}, or
       * {@code unauthorized_use_of_card}.
       */
      @SerializedName("fraud_type")
      String fraudType;
    }

    /** Refunded Event details attached to this payment evaluation. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Refunded extends StripeObject {
      /**
       * Amount refunded for this payment. A positive integer representing how much to charge in <a
       * href="https://docs.stripe.com/currencies#zero-decimal">the smallest currency unit</a> (for
       * example, 100 cents to charge 1.00 USD or 100 to charge 100 Yen, a zero-decimal currency).
       */
      @SerializedName("amount")
      Long amount;

      /**
       * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency
       * code</a>, in lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported
       * currency</a>.
       */
      @SerializedName("currency")
      String currency;

      /**
       * Indicates the reason for the refund.
       *
       * <p>One of {@code duplicate}, {@code fraudulent}, {@code other}, or {@code
       * requested_by_customer}.
       */
      @SerializedName("reason")
      String reason;
    }

    /** User intervention raised event details attached to this payment evaluation. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class UserInterventionRaised extends StripeObject {
      /** User intervention raised custom event details attached to this payment evaluation. */
      @SerializedName("custom")
      Custom custom;

      /** Unique identifier for the user intervention event. */
      @SerializedName("key")
      String key;

      /**
       * Type of user intervention raised.
       *
       * <p>One of {@code 3ds}, {@code captcha}, or {@code custom}.
       */
      @SerializedName("type")
      String type;

      /** User intervention raised custom event details attached to this payment evaluation. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Custom extends StripeObject {
        /**
         * Custom type of user intervention raised. The string must use a snake case description for
         * the type of intervention performed.
         */
        @SerializedName("type")
        String type;
      }
    }

    /** User Intervention Resolved Event details attached to this payment evaluation. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class UserInterventionResolved extends StripeObject {
      /** Unique ID of this intervention. Use this to provide the result. */
      @SerializedName("key")
      String key;

      /**
       * Result of the intervention if it has been completed.
       *
       * <p>One of {@code abandoned}, {@code failed}, or {@code passed}.
       */
      @SerializedName("outcome")
      String outcome;
    }
  }

  /** Outcome details for this payment evaluation. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Outcome extends StripeObject {
    /** Details of a merchant_blocked outcome attached to this payment evaluation. */
    @SerializedName("merchant_blocked")
    MerchantBlocked merchantBlocked;

    /** The PaymentIntent ID associated with the payment evaluation. */
    @SerializedName("payment_intent_id")
    String paymentIntentId;

    /** Details of an rejected outcome attached to this payment evaluation. */
    @SerializedName("rejected")
    Rejected rejected;

    /** Details of a succeeded outcome attached to this payment evaluation. */
    @SerializedName("succeeded")
    Succeeded succeeded;

    /**
     * Indicates the outcome of the payment evaluation.
     *
     * <p>One of {@code failed}, {@code merchant_blocked}, {@code rejected}, {@code rerouted}, or
     * {@code succeeded}.
     */
    @SerializedName("type")
    String type;

    /** Details of a merchant_blocked outcome attached to this payment evaluation. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class MerchantBlocked extends StripeObject {
      /**
       * The reason the payment was blocked by the merchant.
       *
       * <p>One of {@code authentication_required}, {@code blocked_for_fraud}, {@code
       * invalid_payment}, or {@code other}.
       */
      @SerializedName("reason")
      String reason;
    }

    /** Details of an rejected outcome attached to this payment evaluation. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Rejected extends StripeObject {
      /** Details of an rejected card outcome attached to this payment evaluation. */
      @SerializedName("card")
      Card card;

      /** Details of an rejected card outcome attached to this payment evaluation. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Card extends StripeObject {
        /**
         * Result of the address line 1 check.
         *
         * <p>One of {@code fail}, {@code pass}, {@code unavailable}, or {@code unchecked}.
         */
        @SerializedName("address_line1_check")
        String addressLine1Check;

        /**
         * Indicates whether the cardholder provided a postal code and if it matched the
         * cardholder’s billing address.
         *
         * <p>One of {@code fail}, {@code pass}, {@code unavailable}, or {@code unchecked}.
         */
        @SerializedName("address_postal_code_check")
        String addressPostalCodeCheck;

        /**
         * Result of the CVC check.
         *
         * <p>One of {@code fail}, {@code pass}, {@code unavailable}, or {@code unchecked}.
         */
        @SerializedName("cvc_check")
        String cvcCheck;

        /**
         * Card issuer's reason for the network decline.
         *
         * <p>One of {@code authentication_failed}, {@code do_not_honor}, {@code expired}, {@code
         * incorrect_cvc}, {@code incorrect_number}, {@code incorrect_postal_code}, {@code
         * insufficient_funds}, {@code invalid_account}, {@code lost_card}, {@code other}, {@code
         * processing_error}, {@code reported_stolen}, or {@code try_again_later}.
         */
        @SerializedName("reason")
        String reason;
      }
    }

    /** Details of a succeeded outcome attached to this payment evaluation. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Succeeded extends StripeObject {
      /** Details of an succeeded card outcome attached to this payment evaluation. */
      @SerializedName("card")
      Card card;

      /** Details of an succeeded card outcome attached to this payment evaluation. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Card extends StripeObject {
        /**
         * Result of the address line 1 check.
         *
         * <p>One of {@code fail}, {@code pass}, {@code unavailable}, or {@code unchecked}.
         */
        @SerializedName("address_line1_check")
        String addressLine1Check;

        /**
         * Indicates whether the cardholder provided a postal code and if it matched the
         * cardholder’s billing address.
         *
         * <p>One of {@code fail}, {@code pass}, {@code unavailable}, or {@code unchecked}.
         */
        @SerializedName("address_postal_code_check")
        String addressPostalCodeCheck;

        /**
         * Result of the CVC check.
         *
         * <p>One of {@code fail}, {@code pass}, {@code unavailable}, or {@code unchecked}.
         */
        @SerializedName("cvc_check")
        String cvcCheck;
      }
    }
  }

  /** Payment details attached to this payment evaluation. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class PaymentDetails extends StripeObject implements StripeActiveObject {
    /**
     * Amount intended to be collected by this payment. A positive integer representing how much to
     * charge in the <a href="https://docs.stripe.com/currencies#zero-decimal">smallest currency
     * unit</a> (e.g., 100 cents to charge $1.00 or 100 to charge ¥100, a zero-decimal currency).
     * The minimum amount is $0.50 US or <a
     * href="https://docs.stripe.com/currencies#minimum-and-maximum-charge-amounts">equivalent in
     * charge currency</a>. The amount value supports up to eight digits (e.g., a value of 99999999
     * for a USD charge of $999,999.99).
     */
    @SerializedName("amount")
    Long amount;

    /**
     * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency
     * code</a>, in lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported
     * currency</a>.
     */
    @SerializedName("currency")
    String currency;

    /** An arbitrary string attached to the object. Often useful for displaying to users. */
    @SerializedName("description")
    String description;

    /** Details about the payment's customer presence and type. */
    @SerializedName("money_movement_details")
    MoneyMovementDetails moneyMovementDetails;

    /** Details about the payment method used for the payment. */
    @SerializedName("payment_method_details")
    PaymentMethodDetails paymentMethodDetails;

    /** Shipping details for the payment evaluation. */
    @SerializedName("shipping_details")
    ShippingDetails shippingDetails;

    /** Payment statement descriptor. */
    @SerializedName("statement_descriptor")
    String statementDescriptor;

    /** Money Movement details attached to this payment. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class MoneyMovementDetails extends StripeObject {
      /** Describes card money movement details. */
      @SerializedName("card")
      Card card;

      /**
       * Describes the type of money movement.
       *
       * <p>One of {@code card}, {@code sepa_debit}, or {@code us_bank_account}.
       */
      @SerializedName("money_movement_type")
      String moneyMovementType;

      /** Describes SEPA debit money movement details. */
      @SerializedName("sepa_debit")
      SepaDebit sepaDebit;

      /** Describes US bank account money movement details. */
      @SerializedName("us_bank_account")
      UsBankAccount usBankAccount;

      /** Money Movement card details attached to this payment. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Card extends StripeObject {
        /**
         * Describes the presence of the customer during the payment.
         *
         * <p>One of {@code off_session}, or {@code on_session}.
         */
        @SerializedName("customer_presence")
        String customerPresence;

        /**
         * Describes the type of payment.
         *
         * <p>One of {@code one_off}, {@code recurring}, {@code setup_one_off}, or {@code
         * setup_recurring}.
         */
        @SerializedName("payment_type")
        String paymentType;
      }

      /** Money movement details for a SEPA debit payment. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class SepaDebit extends StripeObject {
        /** Creditor identifier used for the intended debit. */
        @SerializedName("creditor_id")
        String creditorId;

        /**
         * Describes the presence of the customer during the payment.
         *
         * <p>One of {@code off_session}, or {@code on_session}.
         */
        @SerializedName("customer_presence")
        String customerPresence;

        /**
         * Describes whether this payment is one-off or recurring.
         *
         * <p>One of {@code one_off}, or {@code recurring}.
         */
        @SerializedName("payment_type")
        String paymentType;
      }

      /** Money movement details for a US bank account payment. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class UsBankAccount extends StripeObject {
        /**
         * Describes the presence of the customer during the payment.
         *
         * <p>One of {@code off_session}, or {@code on_session}.
         */
        @SerializedName("customer_presence")
        String customerPresence;

        /**
         * Describes the type of US bank account payment.
         *
         * <p>One of {@code one_off}, or {@code recurring}.
         */
        @SerializedName("payment_type")
        String paymentType;
      }
    }

    /** Payment method details attached to this payment evaluation. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class PaymentMethodDetails extends StripeObject implements StripeActiveObject {
      /** Billing information associated with the payment evaluation. */
      @SerializedName("billing_details")
      BillingDetails billingDetails;

      /** Card details associated with the payment evaluation. */
      @SerializedName("card")
      Card card;

      /** Cash App Pay details associated with the payment evaluation. */
      @SerializedName("cashapp")
      Cashapp cashapp;

      /** The payment method used in this payment evaluation. */
      @SerializedName("payment_method")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<PaymentMethod> paymentMethod;

      /** PayPal details associated with the payment evaluation. */
      @SerializedName("paypal")
      Paypal paypal;

      /**
       * Type of the inline payment method details.
       *
       * <p>One of {@code card}, {@code cashapp}, or {@code paypal}.
       */
      @SerializedName("type")
      String type;

      /** Get ID of expandable {@code paymentMethod} object. */
      public String getPaymentMethod() {
        return (this.paymentMethod != null) ? this.paymentMethod.getId() : null;
      }

      public void setPaymentMethod(String id) {
        this.paymentMethod = ApiResource.setExpandableFieldId(id, this.paymentMethod);
      }

      /** Get expanded {@code paymentMethod}. */
      public PaymentMethod getPaymentMethodObject() {
        return (this.paymentMethod != null) ? this.paymentMethod.getExpanded() : null;
      }

      public void setPaymentMethodObject(PaymentMethod expandableObject) {
        this.paymentMethod =
            new ExpandableField<PaymentMethod>(expandableObject.getId(), expandableObject);
      }

      /** Billing details attached to the payment method. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class BillingDetails extends StripeObject implements StripeActiveObject {
        /** Address data. */
        @SerializedName("address")
        Address address;

        /** Email address. */
        @SerializedName("email")
        String email;

        /** Full name. */
        @SerializedName("name")
        String name;

        /** Billing phone number (including extension). */
        @SerializedName("phone")
        String phone;

        @Override
        public void forEachActiveChild(
            java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
          visitActiveChild(address, visitor);
        }
      }

      /** Card details attached to this payment evaluation. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Card extends StripeObject {
        /** Two-digit number representing the card's expiration month. */
        @SerializedName("exp_month")
        Long expMonth;

        /** Four-digit number representing the card's expiration year. */
        @SerializedName("exp_year")
        Long expYear;

        /** First six digits of the card number. */
        @SerializedName("first6")
        String first6;

        /** Last four digits of the card number. */
        @SerializedName("last4")
        String last4;
      }

      /** Cash App Pay details associated with the payment evaluation. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Cashapp extends StripeObject {
        /** A unique and immutable identifier assigned by Cash App to every buyer. */
        @SerializedName("buyer_id")
        String buyerId;

        /** A public identifier for buyers using Cash App. */
        @SerializedName("cashtag")
        String cashtag;
      }

      /** PayPal details associated with the payment evaluation. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Paypal extends StripeObject {
        /** Two-letter ISO code representing the buyer's country. */
        @SerializedName("country")
        String country;

        /** PayPal account owner's email. */
        @SerializedName("payer_email")
        String payerEmail;

        /** PayPal account PayerID. This identifier uniquely identifies the PayPal customer. */
        @SerializedName("payer_id")
        String payerId;

        /** PayPal account owner's full name. */
        @SerializedName("payer_name")
        String payerName;
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(billingDetails, visitor);
        visitActiveChild(paymentMethod, visitor);
      }
    }

    /** Shipping details attached to this payment. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class ShippingDetails extends StripeObject implements StripeActiveObject {
      /** Address data. */
      @SerializedName("address")
      Address address;

      /** Shipping name. */
      @SerializedName("name")
      String name;

      /** Shipping phone number. */
      @SerializedName("phone")
      String phone;

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(address, visitor);
      }
    }

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      visitActiveChild(paymentMethodDetails, visitor);
      visitActiveChild(shippingDetails, visitor);
    }
  }

  /**
   * Radar rules evaluated for the payment evaluation, and whether reporting more data can change
   * the result.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Rules extends StripeObject implements StripeActiveObject {
    /**
     * Data to report on the Payment Record before the rules in {@code pending} can be evaluated.
     * Not present when there is nothing to report.
     */
    @SerializedName("dependencies")
    Dependencies dependencies;

    /**
     * List of Radar rule tokens that matched during evaluation. Expandable to full rule objects.
     */
    @SerializedName("matched")
    List<ExpandableField<Rule>> matched;

    /**
     * List of Radar rule tokens that can't be evaluated until the data in {@code dependencies} is
     * reported. Expandable to full rule objects.
     */
    @SerializedName("pending")
    List<ExpandableField<Rule>> pending;

    /**
     * The Radar rule token selected as the decisive rule for this evaluation. Expandable to the
     * full rule object.
     */
    @SerializedName("selected")
    @Getter(lombok.AccessLevel.NONE)
    @Setter(lombok.AccessLevel.NONE)
    ExpandableField<Rule> selected;

    /**
     * Whether rule evaluation is final. If {@code requires_dependencies}, report the data listed in
     * {@code dependencies} on the Payment Record, then evaluate the Payment Record again.
     *
     * <p>One of {@code complete}, or {@code requires_dependencies}.
     */
    @SerializedName("status")
    String status;

    /** Get ID of expandable {@code selected} object. */
    public String getSelected() {
      return (this.selected != null) ? this.selected.getId() : null;
    }

    public void setSelected(String id) {
      this.selected = ApiResource.setExpandableFieldId(id, this.selected);
    }

    /** Get expanded {@code selected}. */
    public Rule getSelectedObject() {
      return (this.selected != null) ? this.selected.getExpanded() : null;
    }

    public void setSelectedObject(Rule expandableObject) {
      this.selected = new ExpandableField<Rule>(expandableObject.getId(), expandableObject);
    }

    /** Get IDs of expandable {@code matched} object list. */
    public List<String> getMatched() {
      return (this.matched != null)
          ? this.matched.stream().map(x -> x.getId()).collect(Collectors.toList())
          : null;
    }

    public void setMatched(List<String> ids) {
      if (ids == null) {
        this.matched = null;
        return;
      }
      if (this.matched != null
          && this.matched.stream().map(x -> x.getId()).collect(Collectors.toList()).equals(ids)) {
        // noop if the ids are equal to what are already present
        return;
      }
      this.matched =
          (ids != null)
              ? ids.stream()
                  .map(id -> new ExpandableField<Rule>(id, null))
                  .collect(Collectors.toList())
              : null;
    }

    /** Get expanded {@code matched}. */
    public List<Rule> getMatchedObjects() {
      return (this.matched != null)
          ? this.matched.stream().map(x -> x.getExpanded()).collect(Collectors.toList())
          : null;
    }

    public void setMatchedObjects(List<Rule> objs) {
      this.matched =
          objs != null
              ? objs.stream()
                  .map(x -> new ExpandableField<Rule>(x.getId(), x))
                  .collect(Collectors.toList())
              : null;
    }

    /** Get IDs of expandable {@code pending} object list. */
    public List<String> getPending() {
      return (this.pending != null)
          ? this.pending.stream().map(x -> x.getId()).collect(Collectors.toList())
          : null;
    }

    public void setPending(List<String> ids) {
      if (ids == null) {
        this.pending = null;
        return;
      }
      if (this.pending != null
          && this.pending.stream().map(x -> x.getId()).collect(Collectors.toList()).equals(ids)) {
        // noop if the ids are equal to what are already present
        return;
      }
      this.pending =
          (ids != null)
              ? ids.stream()
                  .map(id -> new ExpandableField<Rule>(id, null))
                  .collect(Collectors.toList())
              : null;
    }

    /** Get expanded {@code pending}. */
    public List<Rule> getPendingObjects() {
      return (this.pending != null)
          ? this.pending.stream().map(x -> x.getExpanded()).collect(Collectors.toList())
          : null;
    }

    public void setPendingObjects(List<Rule> objs) {
      this.pending =
          objs != null
              ? objs.stream()
                  .map(x -> new ExpandableField<Rule>(x.getId(), x))
                  .collect(Collectors.toList())
              : null;
    }

    /** Data categories to report before re-evaluating the payment. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Dependencies extends StripeObject {
      /** Card data to report on the Payment Record. */
      @SerializedName("card")
      List<String> card;
    }

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      if (matched != null) {
        matched.forEach(x -> visitActiveChild(x, visitor));
      }
      if (pending != null) {
        pending.forEach(x -> visitActiveChild(x, visitor));
      }
      visitActiveChild(selected, visitor);
    }
  }

  /** Collection of signals for this payment evaluation. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Signals extends StripeObject {
    /** A payment evaluation signal with evaluated_at, risk_level, and score fields. */
    @SerializedName("bank_initiated_return")
    BankInitiatedReturn bankInitiatedReturn;

    /**
     * The likelihood that a bot, agent, or automated process is responsible for this {@code
     * PaymentEvaluation}.
     */
    @SerializedName("bot")
    Bot bot;

    /** The likelihood that this {@code PaymentEvaluation} is part of a card testing attack. */
    @SerializedName("card_testing")
    CardTesting cardTesting;

    /** The likelihood that this {@code PaymentEvaluation} results in an early fraud warning. */
    @SerializedName("early_fraud_warning")
    EarlyFraudWarning earlyFraudWarning;

    /**
     * The likelihood that this {@code PaymentEvaluation} results in a dispute with reason code
     * {@code fraudulent}.
     */
    @SerializedName("fraudulent_dispute")
    FraudulentDispute fraudulentDispute;

    /** A payment evaluation signal with evaluated_at, risk_level, and score fields. */
    @SerializedName("fraudulent_payment")
    FraudulentPayment fraudulentPayment;

    /** A payment evaluation signal with evaluated_at, risk_level, and score fields. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class BankInitiatedReturn extends StripeObject {
      /** The time when this signal was evaluated. */
      @SerializedName("evaluated_at")
      Long evaluatedAt;

      /**
       * Risk level of this signal, based on the score.
       *
       * <p>One of {@code elevated}, {@code highest}, {@code low}, {@code normal}, {@code
       * not_assessed}, or {@code unknown}.
       */
      @SerializedName("risk_level")
      String riskLevel;

      /**
       * Numeric score for this signal, returned with two decimal places. Possible values for
       * evaluated payments are between 0 and 100, where higher scores indicate a higher likelihood
       * of the signal being true.
       */
      @SerializedName("score")
      BigDecimal score;
    }

    /** A payment evaluation signal with evaluated_at, risk_level, and score fields. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Bot extends StripeObject {
      /** The time when this signal was evaluated. */
      @SerializedName("evaluated_at")
      Long evaluatedAt;

      /**
       * Risk level of this signal, based on the score.
       *
       * <p>One of {@code elevated}, {@code highest}, {@code low}, {@code normal}, {@code
       * not_assessed}, or {@code unknown}.
       */
      @SerializedName("risk_level")
      String riskLevel;

      /**
       * Numeric score for this signal, returned with two decimal places. Possible values for
       * evaluated payments are between 0 and 100, where higher scores indicate a higher likelihood
       * of the signal being true.
       */
      @SerializedName("score")
      BigDecimal score;
    }

    /** A payment evaluation signal with evaluated_at, risk_level, and score fields. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class CardTesting extends StripeObject {
      /** The time when this signal was evaluated. */
      @SerializedName("evaluated_at")
      Long evaluatedAt;

      /**
       * Risk level of this signal, based on the score.
       *
       * <p>One of {@code elevated}, {@code highest}, {@code low}, {@code normal}, {@code
       * not_assessed}, or {@code unknown}.
       */
      @SerializedName("risk_level")
      String riskLevel;

      /**
       * Numeric score for this signal, returned with two decimal places. Possible values for
       * evaluated payments are between 0 and 100, where higher scores indicate a higher likelihood
       * of the signal being true.
       */
      @SerializedName("score")
      BigDecimal score;
    }

    /** A payment evaluation signal with evaluated_at, risk_level, and score fields. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class EarlyFraudWarning extends StripeObject {
      /** The time when this signal was evaluated. */
      @SerializedName("evaluated_at")
      Long evaluatedAt;

      /**
       * Risk level of this signal, based on the score.
       *
       * <p>One of {@code elevated}, {@code highest}, {@code low}, {@code normal}, {@code
       * not_assessed}, or {@code unknown}.
       */
      @SerializedName("risk_level")
      String riskLevel;

      /**
       * Numeric score for this signal, returned with two decimal places. Possible values for
       * evaluated payments are between 0 and 100, where higher scores indicate a higher likelihood
       * of the signal being true.
       */
      @SerializedName("score")
      BigDecimal score;
    }

    /** A payment evaluation signal with evaluated_at, risk_level, and score fields. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class FraudulentDispute extends StripeObject {
      /** The time when this signal was evaluated. */
      @SerializedName("evaluated_at")
      Long evaluatedAt;

      /**
       * Risk level of this signal, based on the score.
       *
       * <p>One of {@code elevated}, {@code highest}, {@code low}, {@code normal}, {@code
       * not_assessed}, or {@code unknown}.
       */
      @SerializedName("risk_level")
      String riskLevel;

      /**
       * Numeric score for this signal, returned with two decimal places. Possible values for
       * evaluated payments are between 0 and 100, where higher scores indicate a higher likelihood
       * of the signal being true.
       */
      @SerializedName("score")
      BigDecimal score;
    }

    /** A payment evaluation signal with evaluated_at, risk_level, and score fields. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class FraudulentPayment extends StripeObject {
      /** The time when this signal was evaluated. */
      @SerializedName("evaluated_at")
      Long evaluatedAt;

      /**
       * Risk level of this signal, based on the score.
       *
       * <p>One of {@code elevated}, {@code highest}, {@code low}, {@code normal}, {@code
       * not_assessed}, or {@code unknown}.
       */
      @SerializedName("risk_level")
      String riskLevel;

      /**
       * Numeric score for this signal, returned with two decimal places. Possible values for
       * evaluated payments are between 0 and 100, where higher scores indicate a higher likelihood
       * of the signal being true.
       */
      @SerializedName("score")
      BigDecimal score;
    }
  }

  @Override
  public void forEachActiveChild(
      java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
    visitActiveChild(paymentDetails, visitor);
    visitActiveChild(rules, visitor);
  }
}
