// File generated from our OpenAPI spec
package com.stripe.model;

import com.google.gson.annotations.SerializedName;
import com.stripe.exception.StripeException;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.net.StripeResponseGetter;
import com.stripe.param.MandateListParams;
import com.stripe.param.MandateRetrieveParams;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * A Mandate is a record of the permission that your customer gives you to debit their payment
 * method.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class Mandate extends ApiResource implements HasId {
  @SerializedName("customer_acceptance")
  CustomerAcceptance customerAcceptance;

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

  @SerializedName("multi_use")
  MultiUse multiUse;

  /**
   * String representing the object's type. Objects of the same type share the same value.
   *
   * <p>Equal to {@code mandate}.
   */
  @SerializedName("object")
  String object;

  /** The account (if any) that the mandate is intended for. */
  @SerializedName("on_behalf_of")
  String onBehalfOf;

  /** ID of the payment method associated with this mandate. */
  @SerializedName("payment_method")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<PaymentMethod> paymentMethod;

  @SerializedName("payment_method_details")
  PaymentMethodDetails paymentMethodDetails;

  @SerializedName("single_use")
  SingleUse singleUse;

  /**
   * The mandate status indicates whether or not you can use it to initiate a payment.
   *
   * <p>One of {@code active}, {@code inactive}, or {@code pending}.
   */
  @SerializedName("status")
  String status;

  /**
   * The type of the mandate.
   *
   * <p>One of {@code multi_use}, or {@code single_use}.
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

  /** Retrieves a list of Mandates for a given PaymentMethod. */
  public static MandateCollection list(Map<String, Object> params) throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /** Retrieves a list of Mandates for a given PaymentMethod. */
  public static MandateCollection list(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = "/v1/mandates";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, MandateCollection.class);
  }

  /** Retrieves a list of Mandates for a given PaymentMethod. */
  public static MandateCollection list(MandateListParams params) throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /** Retrieves a list of Mandates for a given PaymentMethod. */
  public static MandateCollection list(MandateListParams params, RequestOptions options)
      throws StripeException {
    String path = "/v1/mandates";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, MandateCollection.class);
  }

  /** Retrieves a Mandate object. */
  public static Mandate retrieve(String mandate) throws StripeException {
    return retrieve(mandate, (Map<String, Object>) null, (RequestOptions) null);
  }

  /** Retrieves a Mandate object. */
  public static Mandate retrieve(String mandate, RequestOptions options) throws StripeException {
    return retrieve(mandate, (Map<String, Object>) null, options);
  }

  /** Retrieves a Mandate object. */
  public static Mandate retrieve(String mandate, Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = String.format("/v1/mandates/%s", ApiResource.urlEncodeId(mandate));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, Mandate.class);
  }

  /** Retrieves a Mandate object. */
  public static Mandate retrieve(
      String mandate, MandateRetrieveParams params, RequestOptions options) throws StripeException {
    String path = String.format("/v1/mandates/%s", ApiResource.urlEncodeId(mandate));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, Mandate.class);
  }

  /**
   * For more details about CustomerAcceptance, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class CustomerAcceptance extends StripeObject {
    /** The time that the customer accepts the mandate. */
    @SerializedName("accepted_at")
    Long acceptedAt;

    @SerializedName("offline")
    Offline offline;

    @SerializedName("online")
    Online online;

    /**
     * The mandate includes the type of customer acceptance information, such as: {@code online} or
     * {@code offline}.
     *
     * <p>One of {@code offline}, or {@code online}.
     */
    @SerializedName("type")
    String type;

    /**
     * For more details about Offline, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Offline extends StripeObject {}

    /**
     * For more details about Online, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Online extends StripeObject {
      /** The customer accepts the mandate from this IP address. */
      @SerializedName("ip_address")
      String ipAddress;

      /** The customer accepts the mandate using the user agent of the browser. */
      @SerializedName("user_agent")
      String userAgent;
    }
  }

  /**
   * For more details about MultiUse, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class MultiUse extends StripeObject {
    /** The amount of the payment on a multi use mandate. */
    @SerializedName("amount")
    Long amount;

    /** The currency of the payment on a multi use mandate. */
    @SerializedName("currency")
    String currency;
  }

  /**
   * For more details about PaymentMethodDetails, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class PaymentMethodDetails extends StripeObject {
    @SerializedName("acss_debit")
    AcssDebit acssDebit;

    @SerializedName("aeon_pay")
    AeonPay aeonPay;

    @SerializedName("amazon_pay")
    AmazonPay amazonPay;

    @SerializedName("au_becs_debit")
    AuBecsDebit auBecsDebit;

    @SerializedName("au_pay")
    AuPay auPay;

    @SerializedName("bacs_debit")
    BacsDebit bacsDebit;

    @SerializedName("blik")
    Blik blik;

    @SerializedName("card")
    Card card;

    @SerializedName("cashapp")
    Cashapp cashapp;

    @SerializedName("dbarai")
    Dbarai dbarai;

    @SerializedName("kakao_pay")
    KakaoPay kakaoPay;

    @SerializedName("klarna")
    Klarna klarna;

    @SerializedName("kr_card")
    KrCard krCard;

    @SerializedName("link")
    Link link;

    @SerializedName("merpay")
    Merpay merpay;

    @SerializedName("naver_pay")
    NaverPay naverPay;

    @SerializedName("nz_bank_account")
    NzBankAccount nzBankAccount;

    @SerializedName("paypal")
    Paypal paypal;

    @SerializedName("payto")
    Payto payto;

    @SerializedName("pix")
    Pix pix;

    @SerializedName("rakuten_pay")
    RakutenPay rakutenPay;

    @SerializedName("revolut_pay")
    RevolutPay revolutPay;

    @SerializedName("sepa_debit")
    SepaDebit sepaDebit;

    @SerializedName("swish")
    Swish swish;

    @SerializedName("toss_pay")
    TossPay tossPay;

    @SerializedName("twint")
    Twint twint;

    /**
     * This mandate corresponds with a specific payment method type. The {@code
     * payment_method_details} includes an additional hash with the same name and contains mandate
     * information that's specific to that payment method.
     */
    @SerializedName("type")
    String type;

    @SerializedName("upi")
    Upi upi;

    @SerializedName("us_bank_account")
    UsBankAccount usBankAccount;

    @SerializedName("vipps")
    Vipps vipps;

    /**
     * For more details about AcssDebit, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class AcssDebit extends StripeObject {
      /** List of Stripe products where this mandate can be selected automatically. */
      @SerializedName("default_for")
      List<String> defaultFor;

      /**
       * Description of the interval. Only required if the 'payment_schedule' parameter is
       * 'interval' or 'combined'.
       */
      @SerializedName("interval_description")
      String intervalDescription;

      /**
       * Payment schedule for the mandate.
       *
       * <p>One of {@code combined}, {@code interval}, or {@code sporadic}.
       */
      @SerializedName("payment_schedule")
      String paymentSchedule;

      /**
       * Transaction type of the mandate.
       *
       * <p>One of {@code business}, or {@code personal}.
       */
      @SerializedName("transaction_type")
      String transactionType;
    }

    /**
     * For more details about AeonPay, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class AeonPay extends StripeObject {}

    /**
     * For more details about AmazonPay, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class AmazonPay extends StripeObject {}

    /**
     * For more details about AuBecsDebit, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class AuBecsDebit extends StripeObject {
      /**
       * The URL of the mandate. This URL generally contains sensitive information about the
       * customer and should be shared with them exclusively.
       */
      @SerializedName("url")
      String url;
    }

    /**
     * For more details about AuPay, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class AuPay extends StripeObject {}

    /**
     * For more details about BacsDebit, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class BacsDebit extends StripeObject {
      /** The display name for the account on this mandate. */
      @SerializedName("display_name")
      String displayName;

      /**
       * The status of the mandate on the Bacs network. Can be one of {@code pending}, {@code
       * revoked}, {@code refused}, or {@code accepted}.
       */
      @SerializedName("network_status")
      String networkStatus;

      /** The unique reference identifying the mandate on the Bacs network. */
      @SerializedName("reference")
      String reference;

      /**
       * When the mandate is revoked on the Bacs network this field displays the reason for the
       * revocation.
       *
       * <p>One of {@code account_closed}, {@code bank_account_restricted}, {@code
       * bank_ownership_changed}, {@code could_not_process}, or {@code debit_not_authorized}.
       */
      @SerializedName("revocation_reason")
      String revocationReason;

      /** The service user number for the account on this mandate. */
      @SerializedName("service_user_number")
      String serviceUserNumber;

      /** The URL that will contain the mandate that the customer has signed. */
      @SerializedName("url")
      String url;
    }

    /**
     * For more details about Blik, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Blik extends StripeObject {
      /** Date at which the mandate expires. */
      @SerializedName("expires_at")
      Long expiresAt;

      /**
       * Type of the mandate.
       *
       * <p>Equal to {@code off_session}.
       */
      @SerializedName("type")
      String type;
    }

    /**
     * For more details about Card, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Card extends StripeObject {
      @SerializedName("india")
      India india;

      /**
       * For more details about India, please refer to the <a href="https://docs.stripe.com/api">API
       * Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class India extends StripeObject {
        /**
         * The registered amount in the smallest currency unit. For a maximum amount mandate, this
         * is the authorized ceiling.
         */
        @SerializedName("amount")
        Long amount;

        /**
         * Whether the registered amount is fixed or a maximum.
         *
         * <p>One of {@code fixed}, or {@code maximum}.
         */
        @SerializedName("amount_type")
        String amountType;

        /**
         * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency
         * code</a>, in lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported
         * currency</a>.
         */
        @SerializedName("currency")
        String currency;

        /**
         * The stored mandate description, before SIHub registration removes non-alphanumeric
         * characters.
         */
        @SerializedName("description")
        String description;

        /**
         * The registered end date, represented as midnight in India Standard Time, if specified.
         */
        @SerializedName("end_date")
        Long endDate;

        /**
         * The reason why the mandate has an {@code inactive} status. This field is only populated
         * if the mandate is inactive.
         *
         * <p>One of {@code canceled}, {@code card_not_supported}, {@code currency_not_supported},
         * {@code expired}, {@code issuer_not_supported}, {@code processing_error}, or {@code
         * undetermined}.
         */
        @SerializedName("inactive_reason")
        String inactiveReason;

        /**
         * The registered payment interval. This can differ from the interval originally requested.
         *
         * <p>One of {@code day}, {@code month}, {@code sporadic}, {@code week}, or {@code year}.
         */
        @SerializedName("interval")
        String interval;

        /** The number of intervals between registered payments. Null for sporadic mandates. */
        @SerializedName("interval_count")
        Long intervalCount;

        /** The reference registered for this mandate. */
        @SerializedName("reference")
        String reference;

        /** The registered start date, represented as midnight in India Standard Time. */
        @SerializedName("start_date")
        Long startDate;
      }
    }

    /**
     * For more details about Cashapp, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Cashapp extends StripeObject {}

    /**
     * For more details about Dbarai, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Dbarai extends StripeObject {}

    /**
     * For more details about KakaoPay, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class KakaoPay extends StripeObject {}

    /**
     * For more details about Klarna, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Klarna extends StripeObject {}

    /**
     * For more details about KrCard, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class KrCard extends StripeObject {}

    /**
     * For more details about Link, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Link extends StripeObject {}

    /**
     * For more details about Merpay, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Merpay extends StripeObject {}

    /**
     * For more details about NaverPay, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class NaverPay extends StripeObject {}

    /**
     * For more details about NzBankAccount, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class NzBankAccount extends StripeObject {}

    /**
     * For more details about Paypal, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Paypal extends StripeObject {
      /**
       * The PayPal Billing Agreement ID (BAID). This is an ID generated by PayPal which represents
       * the mandate between the merchant and the customer.
       */
      @SerializedName("billing_agreement_id")
      String billingAgreementId;

      /**
       * Uniquely identifies this particular PayPal account. You can use this attribute to check
       * whether two PayPal accounts are the same.
       */
      @SerializedName("fingerprint")
      String fingerprint;

      /** PayPal account PayerID. This identifier uniquely identifies the PayPal customer. */
      @SerializedName("payer_id")
      String payerId;

      /**
       * Owner's verified email. Values are verified or provided by PayPal directly (if supported)
       * at the time of authorization or settlement. They cannot be set or mutated.
       */
      @SerializedName("verified_email")
      String verifiedEmail;
    }

    /**
     * For more details about Payto, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Payto extends StripeObject {
      /**
       * Amount that will be collected. It is required when {@code amount_type} is {@code fixed}.
       */
      @SerializedName("amount")
      Long amount;

      /**
       * The type of amount that will be collected. The amount charged must be exact or up to the
       * value of {@code amount} param for {@code fixed} or {@code maximum} type respectively.
       * Defaults to {@code maximum}.
       *
       * <p>One of {@code fixed}, or {@code maximum}.
       */
      @SerializedName("amount_type")
      String amountType;

      /**
       * Date, in YYYY-MM-DD format, after which payments will not be collected. Defaults to no end
       * date.
       */
      @SerializedName("end_date")
      String endDate;

      /**
       * The periodicity at which payments will be collected. Defaults to {@code adhoc}.
       *
       * <p>One of {@code adhoc}, {@code annual}, {@code daily}, {@code fortnightly}, {@code
       * monthly}, {@code quarterly}, {@code semi_annual}, or {@code weekly}.
       */
      @SerializedName("payment_schedule")
      String paymentSchedule;

      /**
       * The number of payments that will be made during a payment period. Defaults to 1 except for
       * when {@code payment_schedule} is {@code adhoc}. In that case, it defaults to no limit.
       */
      @SerializedName("payments_per_period")
      Long paymentsPerPeriod;

      /**
       * The purpose for which payments are made. Has a default value based on your merchant
       * category code.
       *
       * <p>One of {@code dependant_support}, {@code government}, {@code loan}, {@code mortgage},
       * {@code other}, {@code pension}, {@code personal}, {@code retail}, {@code salary}, {@code
       * tax}, or {@code utility}.
       */
      @SerializedName("purpose")
      String purpose;

      /**
       * Date, in YYYY-MM-DD format, from which payments will be collected. Defaults to confirmation
       * time.
       */
      @SerializedName("start_date")
      String startDate;
    }

    /**
     * For more details about Pix, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Pix extends StripeObject {
      /**
       * Determines if the amount includes the IOF tax.
       *
       * <p>One of {@code always}, or {@code never}.
       */
      @SerializedName("amount_includes_iof")
      String amountIncludesIof;

      /**
       * Type of amount.
       *
       * <p>One of {@code fixed}, or {@code maximum}.
       */
      @SerializedName("amount_type")
      String amountType;

      /**
       * Date when the mandate expires and no further payments will be charged, in {@code
       * YYYY-MM-DD}.
       */
      @SerializedName("end_date")
      String endDate;

      /**
       * Schedule at which the future payments will be charged.
       *
       * <p>One of {@code halfyearly}, {@code monthly}, {@code quarterly}, {@code weekly}, or {@code
       * yearly}.
       */
      @SerializedName("payment_schedule")
      String paymentSchedule;

      /** Subscription name displayed to buyers in their bank app. */
      @SerializedName("reference")
      String reference;

      /** Start date of the mandate, in {@code YYYY-MM-DD}. */
      @SerializedName("start_date")
      String startDate;
    }

    /**
     * For more details about RakutenPay, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class RakutenPay extends StripeObject {}

    /**
     * For more details about RevolutPay, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class RevolutPay extends StripeObject {}

    /**
     * For more details about SepaDebit, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class SepaDebit extends StripeObject {
      /** The unique reference of the mandate. */
      @SerializedName("reference")
      String reference;

      /**
       * The URL of the mandate. This URL generally contains sensitive information about the
       * customer and should be shared with them exclusively.
       */
      @SerializedName("url")
      String url;
    }

    /**
     * For more details about Swish, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Swish extends StripeObject {}

    /**
     * For more details about TossPay, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class TossPay extends StripeObject {
      /** The buyer identifier provided by NICE for this Toss Pay account, when available. */
      @SerializedName("buyer_id")
      String buyerId;
    }

    /**
     * For more details about Twint, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Twint extends StripeObject {}

    /**
     * For more details about Upi, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Upi extends StripeObject {
      /** Amount to be charged for future payments. */
      @SerializedName("amount")
      Long amount;

      /**
       * One of {@code fixed} or {@code maximum}. If {@code fixed}, the {@code amount} param refers
       * to the exact amount to be charged in future payments. If {@code maximum}, the amount
       * charged can be up to the value passed for the {@code amount} param.
       */
      @SerializedName("amount_type")
      String amountType;

      /**
       * A description of the mandate or subscription that is meant to be displayed to the customer.
       */
      @SerializedName("description")
      String description;

      /** End date of the mandate or subscription. */
      @SerializedName("end_date")
      Long endDate;
    }

    /**
     * For more details about UsBankAccount, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class UsBankAccount extends StripeObject {
      /**
       * Mandate collection method
       *
       * <p>Equal to {@code paper}.
       */
      @SerializedName("collection_method")
      String collectionMethod;
    }

    /**
     * For more details about Vipps, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Vipps extends StripeObject {
      /** HTTPS URL where the customer can manage the agreement. */
      @SerializedName("management_url")
      String managementUrl;

      /** Product name displayed when the customer approved the agreement. */
      @SerializedName("product_name")
      String productName;
    }
  }

  /**
   * For more details about SingleUse, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class SingleUse extends StripeObject {
    /** The amount of the payment on a single use mandate. */
    @SerializedName("amount")
    Long amount;

    /** The currency of the payment on a single use mandate. */
    @SerializedName("currency")
    String currency;
  }

  @Override
  public void setResponseGetter(StripeResponseGetter responseGetter) {
    super.setResponseGetter(responseGetter);
    trySetResponseGetter(paymentMethod, responseGetter);
  }
}
