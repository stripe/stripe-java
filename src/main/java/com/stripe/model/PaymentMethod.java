// File generated from our OpenAPI spec
package com.stripe.model;

import com.google.gson.annotations.SerializedName;
import com.stripe.exception.StripeException;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.param.PaymentMethodAttachParams;
import com.stripe.param.PaymentMethodCheckBalanceParams;
import com.stripe.param.PaymentMethodCreateParams;
import com.stripe.param.PaymentMethodDetachParams;
import com.stripe.param.PaymentMethodListParams;
import com.stripe.param.PaymentMethodRetrieveParams;
import com.stripe.param.PaymentMethodUpdateParams;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * PaymentMethod objects represent your customer's payment instruments. You can use them with <a
 * href="https://docs.stripe.com/payments/payment-intents">PaymentIntents</a> to collect payments or
 * save them to Customer objects to store instrument details for future payments.
 *
 * <p>Related guides: <a href="https://docs.stripe.com/payments/payment-methods">Payment Methods</a>
 * and <a href="https://docs.stripe.com/payments/more-payment-scenarios">More Payment Scenarios</a>.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class PaymentMethod extends ApiResource implements HasId, MetadataStore<PaymentMethod> {
  @SerializedName("acss_debit")
  AcssDebit acssDebit;

  @SerializedName("aeon_pay")
  AeonPay aeonPay;

  @SerializedName("affirm")
  Affirm affirm;

  @SerializedName("afterpay_clearpay")
  AfterpayClearpay afterpayClearpay;

  @SerializedName("alipay")
  Alipay alipay;

  /**
   * This field indicates whether this payment method can be shown again to its customer in a
   * checkout flow. Stripe products such as Checkout and Elements use this field to determine
   * whether a payment method can be shown as a saved payment method in a checkout flow. The field
   * defaults to “unspecified”.
   *
   * <p>One of {@code always}, {@code limited}, or {@code unspecified}.
   */
  @SerializedName("allow_redisplay")
  String allowRedisplay;

  @SerializedName("alma")
  Alma alma;

  @SerializedName("amazon_pay")
  AmazonPay amazonPay;

  @SerializedName("au_becs_debit")
  AuBecsDebit auBecsDebit;

  @SerializedName("au_pay")
  AuPay auPay;

  @SerializedName("bacs_debit")
  BacsDebit bacsDebit;

  @SerializedName("bancontact")
  Bancontact bancontact;

  @SerializedName("billie")
  Billie billie;

  @SerializedName("billing_details")
  BillingDetails billingDetails;

  @SerializedName("bizum")
  Bizum bizum;

  @SerializedName("blik")
  Blik blik;

  @SerializedName("boleto")
  Boleto boleto;

  @SerializedName("card")
  Card card;

  @SerializedName("card_present")
  CardPresent cardPresent;

  @SerializedName("carecredit")
  Carecredit carecredit;

  @SerializedName("cashapp")
  Cashapp cashapp;

  /** Time at which the object was created. Measured in seconds since the Unix epoch. */
  @SerializedName("created")
  Long created;

  @SerializedName("crypto")
  Crypto crypto;

  @SerializedName("custom")
  Custom custom;

  /**
   * The ID of the Customer to which this PaymentMethod is saved. This will not be set when the
   * PaymentMethod has not been saved to a Customer.
   */
  @SerializedName("customer")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<Customer> customer;

  @SerializedName("customer_account")
  String customerAccount;

  @SerializedName("customer_balance")
  CustomerBalance customerBalance;

  @SerializedName("dbarai")
  Dbarai dbarai;

  @SerializedName("eps")
  Eps eps;

  @SerializedName("fpx")
  Fpx fpx;

  @SerializedName("getflex")
  Getflex getflex;

  @SerializedName("gift_card")
  GiftCard giftCard;

  @SerializedName("giropay")
  Giropay giropay;

  @SerializedName("gopay")
  Gopay gopay;

  @SerializedName("grabpay")
  Grabpay grabpay;

  /** Unique identifier for the object. */
  @Getter(onMethod_ = {@Override})
  @SerializedName("id")
  String id;

  @SerializedName("id_bank_transfer")
  IdBankTransfer idBankTransfer;

  @SerializedName("ideal")
  Ideal ideal;

  @SerializedName("interac_present")
  InteracPresent interacPresent;

  @SerializedName("kakao_pay")
  KakaoPay kakaoPay;

  @SerializedName("klarna")
  Klarna klarna;

  @SerializedName("konbini")
  Konbini konbini;

  @SerializedName("kr_card")
  KrCard krCard;

  /**
   * The Mandate object of the most recently created Mandate associated with this payment method.
   */
  @SerializedName("latest_active_mandate")
  Mandate latestActiveMandate;

  @SerializedName("link")
  Link link;

  /**
   * If the object exists in live mode, the value is {@code true}. Otherwise, the value is {@code
   * false}, including for objects in a sandbox.
   */
  @SerializedName("livemode")
  Boolean livemode;

  @SerializedName("mb_way")
  MbWay mbWay;

  @SerializedName("merpay")
  Merpay merpay;

  /**
   * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can attach
   * to an object. This can be useful for storing additional information about the object in a
   * structured format.
   */
  @Getter(onMethod_ = {@Override})
  @SerializedName("metadata")
  Map<String, String> metadata;

  @SerializedName("mobilepay")
  Mobilepay mobilepay;

  @SerializedName("multibanco")
  Multibanco multibanco;

  @SerializedName("naver_pay")
  NaverPay naverPay;

  @SerializedName("nz_bank_account")
  NzBankAccount nzBankAccount;

  /**
   * String representing the object's type. Objects of the same type share the same value.
   *
   * <p>Equal to {@code payment_method}.
   */
  @SerializedName("object")
  String object;

  @SerializedName("oxxo")
  Oxxo oxxo;

  @SerializedName("p24")
  P24 p24;

  @SerializedName("pay_by_bank")
  PayByBank payByBank;

  @SerializedName("payco")
  Payco payco;

  @SerializedName("paynow")
  Paynow paynow;

  @SerializedName("paypal")
  Paypal paypal;

  @SerializedName("paypay")
  Paypay paypay;

  @SerializedName("payto")
  Payto payto;

  @SerializedName("pix")
  Pix pix;

  @SerializedName("promptpay")
  Promptpay promptpay;

  @SerializedName("qris")
  Qris qris;

  /**
   * Options to configure Radar. See <a href="https://docs.stripe.com/radar/radar-session">Radar
   * Session</a> for more information.
   */
  @SerializedName("radar_options")
  RadarOptions radarOptions;

  @SerializedName("rakuten_pay")
  RakutenPay rakutenPay;

  @SerializedName("rechnung")
  Rechnung rechnung;

  /**
   * Redaction status of this PaymentMethod. If the PaymentMethod is not redacted, this field will
   * be null.
   */
  @SerializedName("redaction")
  Redaction redaction;

  @SerializedName("revolut_pay")
  RevolutPay revolutPay;

  @SerializedName("samsung_pay")
  SamsungPay samsungPay;

  @SerializedName("satispay")
  Satispay satispay;

  @SerializedName("scalapay")
  Scalapay scalapay;

  @SerializedName("sepa_debit")
  SepaDebit sepaDebit;

  @SerializedName("sequra")
  Sequra sequra;

  @SerializedName("sezzle")
  Sezzle sezzle;

  /** ID of the shared payment granted token used in the creation of this PaymentMethod. */
  @SerializedName("shared_payment_granted_token")
  String sharedPaymentGrantedToken;

  @SerializedName("shopeepay")
  Shopeepay shopeepay;

  @SerializedName("sofort")
  Sofort sofort;

  @SerializedName("stripe_balance")
  StripeBalance stripeBalance;

  @SerializedName("sunbit")
  Sunbit sunbit;

  @SerializedName("swish")
  Swish swish;

  @SerializedName("tamara")
  Tamara tamara;

  @SerializedName("toss_pay")
  TossPay tossPay;

  @SerializedName("twint")
  Twint twint;

  /**
   * The type of the PaymentMethod. An additional hash is included on the PaymentMethod with a name
   * matching this value. It contains additional information specific to the PaymentMethod type.
   *
   * <p>One of {@code acss_debit}, {@code aeon_pay}, {@code affirm}, {@code afterpay_clearpay},
   * {@code alipay}, {@code alma}, {@code amazon_pay}, {@code au_becs_debit}, {@code au_pay}, {@code
   * bacs_debit}, {@code bancontact}, {@code billie}, {@code bizum}, {@code blik}, {@code boleto},
   * {@code card}, {@code card_present}, {@code carecredit}, {@code cashapp}, {@code crypto}, {@code
   * custom}, {@code customer_balance}, {@code dbarai}, {@code eps}, {@code fpx}, {@code getflex},
   * {@code gift_card}, {@code giropay}, {@code gopay}, {@code grabpay}, {@code id_bank_transfer},
   * {@code ideal}, {@code interac_present}, {@code kakao_pay}, {@code klarna}, {@code konbini},
   * {@code kr_card}, {@code link}, {@code mb_way}, {@code merpay}, {@code mobilepay}, {@code
   * multibanco}, {@code naver_pay}, {@code nz_bank_account}, {@code oxxo}, {@code p24}, {@code
   * pay_by_bank}, {@code payco}, {@code paynow}, {@code paypal}, {@code paypay}, {@code payto},
   * {@code pix}, {@code promptpay}, {@code qris}, {@code rakuten_pay}, {@code rechnung}, {@code
   * revolut_pay}, {@code samsung_pay}, {@code satispay}, {@code scalapay}, {@code sepa_debit},
   * {@code sequra}, {@code sezzle}, {@code shopeepay}, {@code sofort}, {@code stripe_balance},
   * {@code sunbit}, {@code swish}, {@code tamara}, {@code toss_pay}, {@code twint}, {@code upi},
   * {@code us_bank_account}, {@code vipps}, {@code wechat_pay}, or {@code zip}.
   */
  @SerializedName("type")
  String type;

  @SerializedName("upi")
  Upi upi;

  @SerializedName("us_bank_account")
  UsBankAccount usBankAccount;

  @SerializedName("vipps")
  Vipps vipps;

  @SerializedName("wechat_pay")
  WechatPay wechatPay;

  @SerializedName("zip")
  Zip zip;

  /** Get ID of expandable {@code customer} object. */
  public String getCustomer() {
    return (this.customer != null) ? this.customer.getId() : null;
  }

  public void setCustomer(String id) {
    this.customer = ApiResource.setExpandableFieldId(id, this.customer);
  }

  /** Get expanded {@code customer}. */
  public Customer getCustomerObject() {
    return (this.customer != null) ? this.customer.getExpanded() : null;
  }

  public void setCustomerObject(Customer expandableObject) {
    this.customer = new ExpandableField<Customer>(expandableObject.getId(), expandableObject);
  }

  /**
   * Attaches a PaymentMethod object to a Customer.
   *
   * <p>To attach a new PaymentMethod to a customer for future payments, we recommend you use a <a
   * href="https://stripe.com/docs/api/setup_intents">SetupIntent</a> or a PaymentIntent with <a
   * href="https://stripe.com/docs/api/payment_intents/create#create_payment_intent-setup_future_usage">setup_future_usage</a>.
   * These approaches will perform any necessary steps to set up the PaymentMethod for future
   * payments. Using the {@code /v1/payment_methods/:id/attach} endpoint without first using a
   * SetupIntent or PaymentIntent with {@code setup_future_usage} does not optimize the
   * PaymentMethod for future use, which makes later declines and payment friction more likely. See
   * <a href="https://stripe.com/docs/payments/payment-intents#future-usage">Optimizing cards for
   * future payments</a> for more information about setting up future payments.
   *
   * <p>To use this PaymentMethod as the default for invoice or subscription payments, set <a
   * href="https://stripe.com/docs/api/customers/update#update_customer-invoice_settings-default_payment_method">{@code
   * invoice_settings.default_payment_method}</a>, on the Customer to the PaymentMethod’s ID.
   */
  public PaymentMethod attach() throws StripeException {
    return attach((Map<String, Object>) null, (RequestOptions) null);
  }

  /**
   * Attaches a PaymentMethod object to a Customer.
   *
   * <p>To attach a new PaymentMethod to a customer for future payments, we recommend you use a <a
   * href="https://stripe.com/docs/api/setup_intents">SetupIntent</a> or a PaymentIntent with <a
   * href="https://stripe.com/docs/api/payment_intents/create#create_payment_intent-setup_future_usage">setup_future_usage</a>.
   * These approaches will perform any necessary steps to set up the PaymentMethod for future
   * payments. Using the {@code /v1/payment_methods/:id/attach} endpoint without first using a
   * SetupIntent or PaymentIntent with {@code setup_future_usage} does not optimize the
   * PaymentMethod for future use, which makes later declines and payment friction more likely. See
   * <a href="https://stripe.com/docs/payments/payment-intents#future-usage">Optimizing cards for
   * future payments</a> for more information about setting up future payments.
   *
   * <p>To use this PaymentMethod as the default for invoice or subscription payments, set <a
   * href="https://stripe.com/docs/api/customers/update#update_customer-invoice_settings-default_payment_method">{@code
   * invoice_settings.default_payment_method}</a>, on the Customer to the PaymentMethod’s ID.
   */
  public PaymentMethod attach(RequestOptions options) throws StripeException {
    return attach((Map<String, Object>) null, options);
  }

  /**
   * Attaches a PaymentMethod object to a Customer.
   *
   * <p>To attach a new PaymentMethod to a customer for future payments, we recommend you use a <a
   * href="https://stripe.com/docs/api/setup_intents">SetupIntent</a> or a PaymentIntent with <a
   * href="https://stripe.com/docs/api/payment_intents/create#create_payment_intent-setup_future_usage">setup_future_usage</a>.
   * These approaches will perform any necessary steps to set up the PaymentMethod for future
   * payments. Using the {@code /v1/payment_methods/:id/attach} endpoint without first using a
   * SetupIntent or PaymentIntent with {@code setup_future_usage} does not optimize the
   * PaymentMethod for future use, which makes later declines and payment friction more likely. See
   * <a href="https://stripe.com/docs/payments/payment-intents#future-usage">Optimizing cards for
   * future payments</a> for more information about setting up future payments.
   *
   * <p>To use this PaymentMethod as the default for invoice or subscription payments, set <a
   * href="https://stripe.com/docs/api/customers/update#update_customer-invoice_settings-default_payment_method">{@code
   * invoice_settings.default_payment_method}</a>, on the Customer to the PaymentMethod’s ID.
   */
  public PaymentMethod attach(Map<String, Object> params) throws StripeException {
    return attach(params, (RequestOptions) null);
  }

  /**
   * Attaches a PaymentMethod object to a Customer.
   *
   * <p>To attach a new PaymentMethod to a customer for future payments, we recommend you use a <a
   * href="https://stripe.com/docs/api/setup_intents">SetupIntent</a> or a PaymentIntent with <a
   * href="https://stripe.com/docs/api/payment_intents/create#create_payment_intent-setup_future_usage">setup_future_usage</a>.
   * These approaches will perform any necessary steps to set up the PaymentMethod for future
   * payments. Using the {@code /v1/payment_methods/:id/attach} endpoint without first using a
   * SetupIntent or PaymentIntent with {@code setup_future_usage} does not optimize the
   * PaymentMethod for future use, which makes later declines and payment friction more likely. See
   * <a href="https://stripe.com/docs/payments/payment-intents#future-usage">Optimizing cards for
   * future payments</a> for more information about setting up future payments.
   *
   * <p>To use this PaymentMethod as the default for invoice or subscription payments, set <a
   * href="https://stripe.com/docs/api/customers/update#update_customer-invoice_settings-default_payment_method">{@code
   * invoice_settings.default_payment_method}</a>, on the Customer to the PaymentMethod’s ID.
   */
  public PaymentMethod attach(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/payment_methods/%s/attach", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, PaymentMethod.class);
  }

  /**
   * Attaches a PaymentMethod object to a Customer.
   *
   * <p>To attach a new PaymentMethod to a customer for future payments, we recommend you use a <a
   * href="https://stripe.com/docs/api/setup_intents">SetupIntent</a> or a PaymentIntent with <a
   * href="https://stripe.com/docs/api/payment_intents/create#create_payment_intent-setup_future_usage">setup_future_usage</a>.
   * These approaches will perform any necessary steps to set up the PaymentMethod for future
   * payments. Using the {@code /v1/payment_methods/:id/attach} endpoint without first using a
   * SetupIntent or PaymentIntent with {@code setup_future_usage} does not optimize the
   * PaymentMethod for future use, which makes later declines and payment friction more likely. See
   * <a href="https://stripe.com/docs/payments/payment-intents#future-usage">Optimizing cards for
   * future payments</a> for more information about setting up future payments.
   *
   * <p>To use this PaymentMethod as the default for invoice or subscription payments, set <a
   * href="https://stripe.com/docs/api/customers/update#update_customer-invoice_settings-default_payment_method">{@code
   * invoice_settings.default_payment_method}</a>, on the Customer to the PaymentMethod’s ID.
   */
  public PaymentMethod attach(PaymentMethodAttachParams params) throws StripeException {
    return attach(params, (RequestOptions) null);
  }

  /**
   * Attaches a PaymentMethod object to a Customer.
   *
   * <p>To attach a new PaymentMethod to a customer for future payments, we recommend you use a <a
   * href="https://stripe.com/docs/api/setup_intents">SetupIntent</a> or a PaymentIntent with <a
   * href="https://stripe.com/docs/api/payment_intents/create#create_payment_intent-setup_future_usage">setup_future_usage</a>.
   * These approaches will perform any necessary steps to set up the PaymentMethod for future
   * payments. Using the {@code /v1/payment_methods/:id/attach} endpoint without first using a
   * SetupIntent or PaymentIntent with {@code setup_future_usage} does not optimize the
   * PaymentMethod for future use, which makes later declines and payment friction more likely. See
   * <a href="https://stripe.com/docs/payments/payment-intents#future-usage">Optimizing cards for
   * future payments</a> for more information about setting up future payments.
   *
   * <p>To use this PaymentMethod as the default for invoice or subscription payments, set <a
   * href="https://stripe.com/docs/api/customers/update#update_customer-invoice_settings-default_payment_method">{@code
   * invoice_settings.default_payment_method}</a>, on the Customer to the PaymentMethod’s ID.
   */
  public PaymentMethod attach(PaymentMethodAttachParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/payment_methods/%s/attach", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, PaymentMethod.class);
  }

  /** Retrieves a PaymentMethod’s Balance. */
  public PaymentMethodBalance checkBalance() throws StripeException {
    return checkBalance((Map<String, Object>) null, (RequestOptions) null);
  }

  /** Retrieves a PaymentMethod’s Balance. */
  public PaymentMethodBalance checkBalance(RequestOptions options) throws StripeException {
    return checkBalance((Map<String, Object>) null, options);
  }

  /** Retrieves a PaymentMethod’s Balance. */
  public PaymentMethodBalance checkBalance(Map<String, Object> params) throws StripeException {
    return checkBalance(params, (RequestOptions) null);
  }

  /** Retrieves a PaymentMethod’s Balance. */
  public PaymentMethodBalance checkBalance(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/payment_methods/%s/check_balance", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, PaymentMethodBalance.class);
  }

  /** Retrieves a PaymentMethod’s Balance. */
  public PaymentMethodBalance checkBalance(PaymentMethodCheckBalanceParams params)
      throws StripeException {
    return checkBalance(params, (RequestOptions) null);
  }

  /** Retrieves a PaymentMethod’s Balance. */
  public PaymentMethodBalance checkBalance(
      PaymentMethodCheckBalanceParams params, RequestOptions options) throws StripeException {
    String path =
        String.format(
            "/v1/payment_methods/%s/check_balance", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, PaymentMethodBalance.class);
  }

  /**
   * Creates a PaymentMethod object. Read the <a
   * href="https://stripe.com/docs/stripe-js/reference#stripe-create-payment-method">Stripe.js
   * reference</a> to learn how to create PaymentMethods via Stripe.js.
   *
   * <p>Instead of creating a PaymentMethod directly, we recommend using the <a
   * href="https://stripe.com/docs/payments/accept-a-payment">PaymentIntents</a> API to accept a
   * payment immediately or the <a
   * href="https://stripe.com/docs/payments/save-and-reuse">SetupIntent</a> API to collect payment
   * method details ahead of a future payment.
   */
  public static PaymentMethod create(Map<String, Object> params) throws StripeException {
    return create(params, (RequestOptions) null);
  }

  /**
   * Creates a PaymentMethod object. Read the <a
   * href="https://stripe.com/docs/stripe-js/reference#stripe-create-payment-method">Stripe.js
   * reference</a> to learn how to create PaymentMethods via Stripe.js.
   *
   * <p>Instead of creating a PaymentMethod directly, we recommend using the <a
   * href="https://stripe.com/docs/payments/accept-a-payment">PaymentIntents</a> API to accept a
   * payment immediately or the <a
   * href="https://stripe.com/docs/payments/save-and-reuse">SetupIntent</a> API to collect payment
   * method details ahead of a future payment.
   */
  public static PaymentMethod create(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = "/v1/payment_methods";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getGlobalResponseGetter().request(request, PaymentMethod.class);
  }

  /**
   * Creates a PaymentMethod object. Read the <a
   * href="https://stripe.com/docs/stripe-js/reference#stripe-create-payment-method">Stripe.js
   * reference</a> to learn how to create PaymentMethods via Stripe.js.
   *
   * <p>Instead of creating a PaymentMethod directly, we recommend using the <a
   * href="https://stripe.com/docs/payments/accept-a-payment">PaymentIntents</a> API to accept a
   * payment immediately or the <a
   * href="https://stripe.com/docs/payments/save-and-reuse">SetupIntent</a> API to collect payment
   * method details ahead of a future payment.
   */
  public static PaymentMethod create(PaymentMethodCreateParams params) throws StripeException {
    return create(params, (RequestOptions) null);
  }

  /**
   * Creates a PaymentMethod object. Read the <a
   * href="https://stripe.com/docs/stripe-js/reference#stripe-create-payment-method">Stripe.js
   * reference</a> to learn how to create PaymentMethods via Stripe.js.
   *
   * <p>Instead of creating a PaymentMethod directly, we recommend using the <a
   * href="https://stripe.com/docs/payments/accept-a-payment">PaymentIntents</a> API to accept a
   * payment immediately or the <a
   * href="https://stripe.com/docs/payments/save-and-reuse">SetupIntent</a> API to collect payment
   * method details ahead of a future payment.
   */
  public static PaymentMethod create(PaymentMethodCreateParams params, RequestOptions options)
      throws StripeException {
    String path = "/v1/payment_methods";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, PaymentMethod.class);
  }

  /**
   * Detaches a PaymentMethod object from a Customer. Detachment is permanent and irreversible —
   * once detached, a PaymentMethod can no longer be used for payments or re-attached to a Customer.
   */
  public PaymentMethod detach() throws StripeException {
    return detach((Map<String, Object>) null, (RequestOptions) null);
  }

  /**
   * Detaches a PaymentMethod object from a Customer. Detachment is permanent and irreversible —
   * once detached, a PaymentMethod can no longer be used for payments or re-attached to a Customer.
   */
  public PaymentMethod detach(RequestOptions options) throws StripeException {
    return detach((Map<String, Object>) null, options);
  }

  /**
   * Detaches a PaymentMethod object from a Customer. Detachment is permanent and irreversible —
   * once detached, a PaymentMethod can no longer be used for payments or re-attached to a Customer.
   */
  public PaymentMethod detach(Map<String, Object> params) throws StripeException {
    return detach(params, (RequestOptions) null);
  }

  /**
   * Detaches a PaymentMethod object from a Customer. Detachment is permanent and irreversible —
   * once detached, a PaymentMethod can no longer be used for payments or re-attached to a Customer.
   */
  public PaymentMethod detach(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/payment_methods/%s/detach", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, PaymentMethod.class);
  }

  /**
   * Detaches a PaymentMethod object from a Customer. Detachment is permanent and irreversible —
   * once detached, a PaymentMethod can no longer be used for payments or re-attached to a Customer.
   */
  public PaymentMethod detach(PaymentMethodDetachParams params) throws StripeException {
    return detach(params, (RequestOptions) null);
  }

  /**
   * Detaches a PaymentMethod object from a Customer. Detachment is permanent and irreversible —
   * once detached, a PaymentMethod can no longer be used for payments or re-attached to a Customer.
   */
  public PaymentMethod detach(PaymentMethodDetachParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/payment_methods/%s/detach", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, PaymentMethod.class);
  }

  /** Returns a list of all PaymentMethods. */
  public static PaymentMethodCollection list(Map<String, Object> params) throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /** Returns a list of all PaymentMethods. */
  public static PaymentMethodCollection list(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = "/v1/payment_methods";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, PaymentMethodCollection.class);
  }

  /** Returns a list of all PaymentMethods. */
  public static PaymentMethodCollection list(PaymentMethodListParams params)
      throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /** Returns a list of all PaymentMethods. */
  public static PaymentMethodCollection list(PaymentMethodListParams params, RequestOptions options)
      throws StripeException {
    String path = "/v1/payment_methods";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, PaymentMethodCollection.class);
  }

  /**
   * Retrieves a PaymentMethod object attached to the StripeAccount. To retrieve a payment method
   * attached to a Customer, you should use <a
   * href="https://stripe.com/docs/api/payment_methods/customer">Retrieve a Customer’s
   * PaymentMethods</a>
   */
  public static PaymentMethod retrieve(String paymentMethod) throws StripeException {
    return retrieve(paymentMethod, (Map<String, Object>) null, (RequestOptions) null);
  }

  /**
   * Retrieves a PaymentMethod object attached to the StripeAccount. To retrieve a payment method
   * attached to a Customer, you should use <a
   * href="https://stripe.com/docs/api/payment_methods/customer">Retrieve a Customer’s
   * PaymentMethods</a>
   */
  public static PaymentMethod retrieve(String paymentMethod, RequestOptions options)
      throws StripeException {
    return retrieve(paymentMethod, (Map<String, Object>) null, options);
  }

  /**
   * Retrieves a PaymentMethod object attached to the StripeAccount. To retrieve a payment method
   * attached to a Customer, you should use <a
   * href="https://stripe.com/docs/api/payment_methods/customer">Retrieve a Customer’s
   * PaymentMethods</a>
   */
  public static PaymentMethod retrieve(
      String paymentMethod, Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = String.format("/v1/payment_methods/%s", ApiResource.urlEncodeId(paymentMethod));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, PaymentMethod.class);
  }

  /**
   * Retrieves a PaymentMethod object attached to the StripeAccount. To retrieve a payment method
   * attached to a Customer, you should use <a
   * href="https://stripe.com/docs/api/payment_methods/customer">Retrieve a Customer’s
   * PaymentMethods</a>
   */
  public static PaymentMethod retrieve(
      String paymentMethod, PaymentMethodRetrieveParams params, RequestOptions options)
      throws StripeException {
    String path = String.format("/v1/payment_methods/%s", ApiResource.urlEncodeId(paymentMethod));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, PaymentMethod.class);
  }

  /**
   * Updates a PaymentMethod object. A PaymentMethod must be attached to a customer to be updated.
   */
  @Override
  public PaymentMethod update(Map<String, Object> params) throws StripeException {
    return update(params, (RequestOptions) null);
  }

  /**
   * Updates a PaymentMethod object. A PaymentMethod must be attached to a customer to be updated.
   */
  @Override
  public PaymentMethod update(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = String.format("/v1/payment_methods/%s", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, PaymentMethod.class);
  }

  /**
   * Updates a PaymentMethod object. A PaymentMethod must be attached to a customer to be updated.
   */
  public PaymentMethod update(PaymentMethodUpdateParams params) throws StripeException {
    return update(params, (RequestOptions) null);
  }

  /**
   * Updates a PaymentMethod object. A PaymentMethod must be attached to a customer to be updated.
   */
  public PaymentMethod update(PaymentMethodUpdateParams params, RequestOptions options)
      throws StripeException {
    String path = String.format("/v1/payment_methods/%s", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, PaymentMethod.class);
  }

  /**
   * For more details about AcssDebit, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class AcssDebit extends StripeObject {
    /** Account number of the bank account. */
    @SerializedName("account_number")
    String accountNumber;

    /** Name of the bank associated with the bank account. */
    @SerializedName("bank_name")
    String bankName;

    /**
     * Uniquely identifies this particular bank account. You can use this attribute to check whether
     * two bank accounts are the same.
     */
    @SerializedName("fingerprint")
    String fingerprint;

    /** Institution number of the bank account. */
    @SerializedName("institution_number")
    String institutionNumber;

    /** Last four digits of the bank account number. */
    @SerializedName("last4")
    String last4;

    /** Transit number of the bank account. */
    @SerializedName("transit_number")
    String transitNumber;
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
   * For more details about Affirm, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Affirm extends StripeObject {}

  /**
   * For more details about AfterpayClearpay, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class AfterpayClearpay extends StripeObject {}

  /**
   * For more details about Alipay, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Alipay extends StripeObject {}

  /**
   * For more details about Alma, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Alma extends StripeObject {}

  /**
   * For more details about AmazonPay, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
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
    /** Six-digit number identifying bank and branch associated with this bank account. */
    @SerializedName("bsb_number")
    String bsbNumber;

    /**
     * Uniquely identifies this particular bank account. You can use this attribute to check whether
     * two bank accounts are the same.
     */
    @SerializedName("fingerprint")
    String fingerprint;

    /** Last four digits of the bank account number. */
    @SerializedName("last4")
    String last4;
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
   * For more details about BacsDebit, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class BacsDebit extends StripeObject {
    /**
     * Uniquely identifies this particular bank account. You can use this attribute to check whether
     * two bank accounts are the same.
     */
    @SerializedName("fingerprint")
    String fingerprint;

    /** Last four digits of the bank account number. */
    @SerializedName("last4")
    String last4;

    /** Sort code of the bank account. (e.g., {@code 10-20-30}) */
    @SerializedName("sort_code")
    String sortCode;
  }

  /**
   * For more details about Bancontact, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Bancontact extends StripeObject {}

  /**
   * For more details about Billie, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Billie extends StripeObject {}

  /**
   * For more details about BillingDetails, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class BillingDetails extends StripeObject implements StripeActiveObject {
    /** Billing address. */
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

    /**
     * Taxpayer identification number. Used only for transactions between LATAM buyers and non-LATAM
     * sellers.
     */
    @SerializedName("tax_id")
    String taxId;

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      visitActiveChild(address, visitor);
    }
  }

  /**
   * For more details about Bizum, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Bizum extends StripeObject {
    /** A unique identifier for the buyer as determined by the local payment processor. */
    @SerializedName("buyer_id")
    String buyerId;
  }

  /**
   * For more details about Blik, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Blik extends StripeObject {
    /** A unique and immutable identifier assigned by BLIK to every buyer. */
    @SerializedName("buyer_id")
    String buyerId;
  }

  /**
   * For more details about Boleto, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Boleto extends StripeObject {
    /** Uniquely identifies the customer tax id (CNPJ or CPF). */
    @SerializedName("tax_id")
    String taxId;
  }

  /**
   * For more details about Card, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Card extends StripeObject implements StripeActiveObject {
    @SerializedName("benefits")
    Benefits benefits;

    /**
     * Card brand. Can be {@code amex}, {@code cartes_bancaires}, {@code diners}, {@code discover},
     * {@code eftpos_au}, {@code jcb}, {@code link}, {@code mastercard}, {@code unionpay}, {@code
     * visa} or {@code unknown}.
     */
    @SerializedName("brand")
    String brand;

    /** Checks on Card address and CVC if provided. */
    @SerializedName("checks")
    Checks checks;

    /**
     * Two-letter ISO code representing the country of the card. You could use this attribute to get
     * a sense of the international breakdown of cards you've collected.
     */
    @SerializedName("country")
    String country;

    /**
     * A high-level description of the type of cards issued in this range. (For internal use only
     * and not typically available in standard API requests.)
     */
    @SerializedName("description")
    String description;

    /**
     * The brand to use when displaying the card, this accounts for customer's brand choice on
     * dual-branded cards. Can be {@code american_express}, {@code cartes_bancaires}, {@code
     * diners_club}, {@code discover}, {@code eftpos_australia}, {@code interac}, {@code jcb},
     * {@code mastercard}, {@code union_pay}, {@code visa}, or {@code other} and may contain more
     * values in the future.
     */
    @SerializedName("display_brand")
    String displayBrand;

    /** Two-digit number representing the card's expiration month. */
    @SerializedName("exp_month")
    Long expMonth;

    /** Four-digit number representing the card's expiration year. */
    @SerializedName("exp_year")
    Long expYear;

    /**
     * Uniquely identifies this particular card number. You can use this attribute to check whether
     * two customers who’ve signed up with you are using the same card number, for example. For
     * payment methods that tokenize card information (Apple Pay, Google Pay), the tokenized number
     * might be provided instead of the underlying card number.
     *
     * <p><em>As of May 1, 2021, card fingerprint in India for Connect changed to allow two
     * fingerprints for the same card---one for India and one for the rest of the world.</em>
     */
    @SerializedName("fingerprint")
    String fingerprint;

    /**
     * Card funding type. Can be {@code credit}, {@code debit}, {@code prepaid}, or {@code unknown}.
     */
    @SerializedName("funding")
    String funding;

    /** Details of the original PaymentMethod that created this object. */
    @SerializedName("generated_from")
    GeneratedFrom generatedFrom;

    /**
     * Issuer identification number of the card. (For internal use only and not typically available
     * in standard API requests.)
     */
    @SerializedName("iin")
    String iin;

    /**
     * The name of the card's issuing bank. (For internal use only and not typically available in
     * standard API requests.)
     */
    @SerializedName("issuer")
    String issuer;

    /** The last four digits of the card. */
    @SerializedName("last4")
    String last4;

    /**
     * If this card has a network token credential, this contains the details of the network token
     * credential.
     */
    @SerializedName("network_token")
    NetworkToken networkToken;

    /** Contains information about card networks that can be used to process the payment. */
    @SerializedName("networks")
    Networks networks;

    /**
     * Status of a card based on the card issuer.
     *
     * <p>One of {@code regulated}, or {@code unregulated}.
     */
    @SerializedName("regulated_status")
    String regulatedStatus;

    /** Contains details on how this Card may be used for 3D Secure authentication. */
    @SerializedName("three_d_secure_usage")
    ThreeDSecureUsage threeDSecureUsage;

    /** If this Card is part of a card wallet, this contains the details of the card wallet. */
    @SerializedName("wallet")
    Wallet wallet;

    /**
     * For more details about Benefits, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Benefits extends StripeObject {
      /** Issuer of this benefit card. */
      @SerializedName("issuer")
      String issuer;

      /** Available benefit programs for this card. */
      @SerializedName("programs")
      List<String> programs;
    }

    /**
     * For more details about Checks, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Checks extends StripeObject {
      /**
       * If an address line1 was provided, results of the check, one of {@code pass}, {@code fail},
       * {@code unavailable}, or {@code unchecked}.
       */
      @SerializedName("address_line1_check")
      String addressLine1Check;

      /**
       * If an address postal code was provided, results of the check, one of {@code pass}, {@code
       * fail}, {@code unavailable}, or {@code unchecked}.
       */
      @SerializedName("address_postal_code_check")
      String addressPostalCodeCheck;

      /**
       * If a CVC was provided, results of the check, one of {@code pass}, {@code fail}, {@code
       * unavailable}, or {@code unchecked}.
       */
      @SerializedName("cvc_check")
      String cvcCheck;
    }

    /**
     * For more details about GeneratedFrom, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class GeneratedFrom extends StripeObject implements StripeActiveObject {
      /** The charge that created this object. */
      @SerializedName("charge")
      String charge;

      /** Transaction-specific details of the payment method used in the payment. */
      @SerializedName("payment_method_details")
      PaymentMethodDetails paymentMethodDetails;

      /** The ID of the SetupAttempt that generated this PaymentMethod, if any. */
      @SerializedName("setup_attempt")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<SetupAttempt> setupAttempt;

      /** Get ID of expandable {@code setupAttempt} object. */
      public String getSetupAttempt() {
        return (this.setupAttempt != null) ? this.setupAttempt.getId() : null;
      }

      public void setSetupAttempt(String id) {
        this.setupAttempt = ApiResource.setExpandableFieldId(id, this.setupAttempt);
      }

      /** Get expanded {@code setupAttempt}. */
      public SetupAttempt getSetupAttemptObject() {
        return (this.setupAttempt != null) ? this.setupAttempt.getExpanded() : null;
      }

      public void setSetupAttemptObject(SetupAttempt expandableObject) {
        this.setupAttempt =
            new ExpandableField<SetupAttempt>(expandableObject.getId(), expandableObject);
      }

      /**
       * For more details about PaymentMethodDetails, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class PaymentMethodDetails extends StripeObject {
        @SerializedName("card_present")
        CardPresent cardPresent;

        /**
         * The type of payment method transaction-specific details from the transaction that
         * generated this {@code card} payment method. Always {@code card_present}.
         */
        @SerializedName("type")
        String type;

        /**
         * For more details about CardPresent, please refer to the <a
         * href="https://docs.stripe.com/api">API Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class CardPresent extends StripeObject {
          /** The authorized amount. */
          @SerializedName("amount_authorized")
          Long amountAuthorized;

          @SerializedName("benefits")
          Benefits benefits;

          /**
           * Card brand. Can be {@code amex}, {@code cartes_bancaires}, {@code diners}, {@code
           * discover}, {@code eftpos_au}, {@code jcb}, {@code link}, {@code mastercard}, {@code
           * unionpay}, {@code visa} or {@code unknown}.
           */
          @SerializedName("brand")
          String brand;

          /**
           * The <a href="https://stripe.com/docs/card-product-codes">product code</a> that
           * identifies the specific program or product associated with a card.
           */
          @SerializedName("brand_product")
          String brandProduct;

          /**
           * When using manual capture, a future timestamp after which the charge will be
           * automatically refunded if uncaptured.
           */
          @SerializedName("capture_before")
          Long captureBefore;

          /**
           * The cardholder name as read from the card, in <a
           * href="https://en.wikipedia.org/wiki/ISO/IEC_7813">ISO 7813</a> format. May include
           * alphanumeric characters, special characters and first/last name separator ({@code /}).
           * In some cases, the cardholder name may not be available depending on how the issuer has
           * configured the card. Cardholder name is typically not available on swipe or contactless
           * payments, such as those made with Apple Pay and Google Pay.
           */
          @SerializedName("cardholder_name")
          String cardholderName;

          /**
           * Two-letter ISO code representing the country of the card. You could use this attribute
           * to get a sense of the international breakdown of cards you've collected.
           */
          @SerializedName("country")
          String country;

          /**
           * A high-level description of the type of cards issued in this range. (For internal use
           * only and not typically available in standard API requests.)
           */
          @SerializedName("description")
          String description;

          /** Authorization response cryptogram. */
          @SerializedName("emv_auth_data")
          String emvAuthData;

          /** Two-digit number representing the card's expiration month. */
          @SerializedName("exp_month")
          Long expMonth;

          /** Four-digit number representing the card's expiration year. */
          @SerializedName("exp_year")
          Long expYear;

          /**
           * Uniquely identifies this particular card number. You can use this attribute to check
           * whether two customers who’ve signed up with you are using the same card number, for
           * example. For payment methods that tokenize card information (Apple Pay, Google Pay),
           * the tokenized number might be provided instead of the underlying card number.
           *
           * <p><em>As of May 1, 2021, card fingerprint in India for Connect changed to allow two
           * fingerprints for the same card---one for India and one for the rest of the world.</em>
           */
          @SerializedName("fingerprint")
          String fingerprint;

          @SerializedName("fleet")
          Fleet fleet;

          /**
           * Card funding type. Can be {@code credit}, {@code debit}, {@code prepaid}, or {@code
           * unknown}.
           */
          @SerializedName("funding")
          String funding;

          /**
           * ID of a card PaymentMethod generated from the card_present PaymentMethod that may be
           * attached to a Customer for future transactions. Only present if it was possible to
           * generate a card PaymentMethod.
           */
          @SerializedName("generated_card")
          String generatedCard;

          /**
           * Issuer identification number of the card. (For internal use only and not typically
           * available in standard API requests.)
           */
          @SerializedName("iin")
          String iin;

          /**
           * Whether this <a href="https://docs.stripe.com/api/payment_intents">PaymentIntent</a> is
           * eligible for incremental authorizations. Request support using <a
           * href="https://docs.stripe.com/api/payment_intents/create#create_payment_intent-payment_method_options-card_present-request_incremental_authorization_support">request_incremental_authorization_support</a>.
           */
          @SerializedName("incremental_authorization_supported")
          Boolean incrementalAuthorizationSupported;

          /**
           * The name of the card's issuing bank. (For internal use only and not typically available
           * in standard API requests.)
           */
          @SerializedName("issuer")
          String issuer;

          /** The last four digits of the card. */
          @SerializedName("last4")
          String last4;

          /**
           * ID of the <a href="https://docs.stripe.com/api/terminal/locations">location</a> that
           * this transaction's reader is assigned to.
           */
          @SerializedName("location")
          String location;

          @SerializedName("multicapture")
          Multicapture multicapture;

          /**
           * Identifies which network this charge was processed on. Can be {@code amex}, {@code
           * cartes_bancaires}, {@code diners}, {@code discover}, {@code eftpos_au}, {@code
           * interac}, {@code jcb}, {@code link}, {@code mastercard}, {@code unionpay}, {@code
           * visa}, or {@code unknown}.
           */
          @SerializedName("network")
          String network;

          /**
           * This is used by the financial networks to identify a transaction. Visa calls this the
           * Transaction ID, Mastercard calls this the Trace ID, and American Express calls this the
           * Acquirer Reference Data. This value will be present if it is returned by the financial
           * network in the authorization response, and null otherwise.
           */
          @SerializedName("network_transaction_id")
          String networkTransactionId;

          /** Details about payments collected offline. */
          @SerializedName("offline")
          Offline offline;

          /** Defines whether the authorized amount can be over-captured or not. */
          @SerializedName("overcapture_supported")
          Boolean overcaptureSupported;

          /**
           * The languages that the issuing bank recommends using for localizing any customer-facing
           * text, as read from the card. Referenced from EMV tag 5F2D, data encoded on the card's
           * chip.
           */
          @SerializedName("preferred_locales")
          List<String> preferredLocales;

          /**
           * How card details were read in this transaction.
           *
           * <p>One of {@code contact_emv}, {@code contactless_emv}, {@code
           * contactless_magstripe_mode}, {@code magnetic_stripe_fallback}, or {@code
           * magnetic_stripe_track2}.
           */
          @SerializedName("read_method")
          String readMethod;

          /**
           * ID of the <a href="https://docs.stripe.com/api/terminal/readers">reader</a> this
           * transaction was made on.
           */
          @SerializedName("reader")
          String reader;

          /** Whether the PaymentIntent can be reauthorized or not. */
          @SerializedName("reauthorization")
          Reauthorization reauthorization;

          /**
           * The time at which the associated PaymentIntent will transition to a terminal state if
           * it is not reauthorized.
           */
          @SerializedName("reauthorize_before")
          Long reauthorizeBefore;

          /**
           * A collection of fields required to be displayed on receipts. Only required for EMV
           * transactions.
           */
          @SerializedName("receipt")
          Receipt receipt;

          /** The retrieval reference number assigned to this transaction. */
          @SerializedName("retrieval_reference_number")
          String retrievalReferenceNumber;

          @SerializedName("wallet")
          Wallet wallet;

          /**
           * For more details about Benefits, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Benefits extends StripeObject {
            @SerializedName("fr_meal_voucher")
            FrMealVoucher frMealVoucher;

            /** Issuer of the benefit card utilized on this payment. */
            @SerializedName("issuer")
            String issuer;

            /**
             * For more details about FrMealVoucher, please refer to the <a
             * href="https://docs.stripe.com/api">API Reference.</a>
             */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class FrMealVoucher extends StripeObject {
              /** The 14-digit SIRET of the meal voucher acceptor used for this charge. */
              @SerializedName("siret")
              String siret;
            }
          }

          /**
           * For more details about Fleet, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Fleet extends StripeObject {
            /** Fleet prompts and values collected for this transaction. */
            @SerializedName("transaction_data")
            List<
                    PaymentMethod.Card.GeneratedFrom.PaymentMethodDetails.CardPresent.Fleet
                        .TransactionDatum>
                transactionData;

            /**
             * For more details about TransactionDatum, please refer to the <a
             * href="https://docs.stripe.com/api">API Reference.</a>
             */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class TransactionDatum extends StripeObject {
              /**
               * The prompt that the Terminal SDK displays to collect this Fleet value.
               *
               * <p>One of {@code additional_fleet_data_1}, {@code additional_fleet_data_2}, {@code
               * driver_id}, {@code employee_number}, {@code entered_data_alphanumeric}, {@code
               * entered_data_numeric}, {@code generic_id}, {@code invoice_number}, {@code
               * odometer}, {@code postal_code}, {@code reefer_hours}, {@code replacement_car},
               * {@code trailer_number}, {@code trip_number}, {@code unit_number}, {@code
               * vehicle_id}, {@code vehicle_tag}, or {@code work_order}.
               */
              @SerializedName("prompt")
              String prompt;

              /**
               * Whether the collected value is printed on the receipt.
               *
               * <p>One of {@code omit}, or {@code print}.
               */
              @SerializedName("receipt_behavior")
              String receiptBehavior;

              /** The value collected for this Fleet prompt. */
              @SerializedName("value")
              String value;
            }
          }

          /**
           * For more details about Multicapture, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Multicapture extends StripeObject {
            /**
             * Indicates whether or not multiple captures are supported.
             *
             * <p>One of {@code available}, or {@code unavailable}.
             */
            @SerializedName("status")
            String status;
          }

          /**
           * For more details about Offline, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Offline extends StripeObject {
            /** Time at which the payment was collected while offline. */
            @SerializedName("stored_at")
            Long storedAt;

            /**
             * The method used to process this payment method offline. Only deferred is allowed.
             *
             * <p>Equal to {@code deferred}.
             */
            @SerializedName("type")
            String type;
          }

          /**
           * For more details about Reauthorization, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Reauthorization extends StripeObject {
            /**
             * Indicates whether or not the reauthorization feature is supported.
             *
             * <p>One of {@code available}, or {@code unavailable}.
             */
            @SerializedName("status")
            String status;
          }

          /**
           * For more details about Receipt, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Receipt extends StripeObject {
            /**
             * The type of account being debited or credited
             *
             * <p>One of {@code checking}, {@code credit}, {@code prepaid}, or {@code unknown}.
             */
            @SerializedName("account_type")
            String accountType;

            /**
             * The Application Cryptogram, a unique value generated by the card to authenticate the
             * transaction with issuers.
             */
            @SerializedName("application_cryptogram")
            String applicationCryptogram;

            /**
             * The Application Identifier (AID) on the card used to determine which networks are
             * eligible to process the transaction. Referenced from EMV tag 9F12, data encoded on
             * the card's chip.
             */
            @SerializedName("application_preferred_name")
            String applicationPreferredName;

            /** Identifier for this transaction. */
            @SerializedName("authorization_code")
            String authorizationCode;

            /** EMV tag 8A. A code returned by the card issuer. */
            @SerializedName("authorization_response_code")
            String authorizationResponseCode;

            /**
             * A message from the card issuer to show to the cardholder, and where it must be shown.
             */
            @SerializedName("cardholder_message")
            CardholderMessage cardholderMessage;

            /**
             * Describes the method used by the cardholder to verify ownership of the card. One of
             * the following: {@code approval}, {@code failure}, {@code none}, {@code offline_pin},
             * {@code offline_pin_and_signature}, {@code online_pin}, or {@code signature}.
             */
            @SerializedName("cardholder_verification_method")
            String cardholderVerificationMethod;

            /**
             * Similar to the application_preferred_name, identifying the applications (AIDs)
             * available on the card. Referenced from EMV tag 84.
             */
            @SerializedName("dedicated_file_name")
            String dedicatedFileName;

            /**
             * A 5-byte string that records the checks and validations that occur between the card
             * and the terminal. These checks determine how the terminal processes the transaction
             * and what risk tolerance is acceptable. Referenced from EMV Tag 95.
             */
            @SerializedName("terminal_verification_results")
            String terminalVerificationResults;

            /**
             * An indication of which steps were completed during the card read process. Referenced
             * from EMV Tag 9B.
             */
            @SerializedName("transaction_status_information")
            String transactionStatusInformation;

            /**
             * A message from the card issuer to show to the cardholder, and where it must be shown.
             */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class CardholderMessage extends StripeObject {
              /**
               * Where the message must be printed or displayed. An empty list means the message
               * must not be shown.
               */
              @SerializedName("destinations")
              List<String> destinations;

              /** The message from the card issuer, such as the remaining balance. */
              @SerializedName("value")
              String value;
            }
          }

          /**
           * For more details about Wallet, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Wallet extends StripeObject {
            /**
             * The type of mobile wallet, one of {@code apple_pay}, {@code google_pay}, {@code
             * samsung_pay}, or {@code unknown}.
             */
            @SerializedName("type")
            String type;
          }
        }
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(setupAttempt, visitor);
      }
    }

    /**
     * For more details about NetworkToken, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class NetworkToken extends StripeObject {
      /** Two-digit number representing the network token's expiration month. */
      @SerializedName("exp_month")
      Long expMonth;

      /** Four-digit number representing the network token's expiration year. */
      @SerializedName("exp_year")
      Long expYear;

      /** Uniquely identifies this particular network token number. */
      @SerializedName("fingerprint")
      String fingerprint;

      /** The last four digits of the network token. */
      @SerializedName("last4")
      String last4;

      /**
       * The source integration type of the network token.
       *
       * <p>One of {@code stripe_managed}, or {@code user_provided}.
       */
      @SerializedName("source")
      String source;

      /**
       * The status of the network token.
       *
       * <p>One of {@code active}, {@code failed}, {@code inactive}, {@code provisioning}, or {@code
       * revoked}.
       */
      @SerializedName("status")
      String status;
    }

    /**
     * For more details about Networks, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Networks extends StripeObject {
      /**
       * All networks available for selection via <a
       * href="https://stripe.com/api/payment_intents/confirm#confirm_payment_intent-payment_method_options-card-network">payment_method_options.card.network</a>.
       */
      @SerializedName("available")
      List<String> available;

      /**
       * The preferred network for co-branded cards. Can be {@code cartes_bancaires}, {@code
       * mastercard}, {@code visa} or {@code invalid_preference} if requested network is not valid
       * for the card.
       */
      @SerializedName("preferred")
      String preferred;
    }

    /**
     * For more details about ThreeDSecureUsage, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class ThreeDSecureUsage extends StripeObject {
      /** Whether 3D Secure is supported on this card. */
      @SerializedName("supported")
      Boolean supported;
    }

    /**
     * For more details about Wallet, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Wallet extends StripeObject implements StripeActiveObject {
      @SerializedName("amex_express_checkout")
      AmexExpressCheckout amexExpressCheckout;

      @SerializedName("apple_pay")
      ApplePay applePay;

      /** (For tokenized numbers only.) The last four digits of the device account number. */
      @SerializedName("dynamic_last4")
      String dynamicLast4;

      @SerializedName("google_pay")
      GooglePay googlePay;

      @SerializedName("link")
      Link link;

      @SerializedName("masterpass")
      Masterpass masterpass;

      @SerializedName("samsung_pay")
      SamsungPay samsungPay;

      /**
       * The type of the card wallet, one of {@code amex_express_checkout}, {@code apple_pay},
       * {@code google_pay}, {@code masterpass}, {@code samsung_pay}, {@code visa_checkout}, or
       * {@code link}. An additional hash is included on the Wallet subhash with a name matching
       * this value. It contains additional information specific to the card wallet type.
       */
      @SerializedName("type")
      String type;

      @SerializedName("visa_checkout")
      VisaCheckout visaCheckout;

      /**
       * For more details about AmexExpressCheckout, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class AmexExpressCheckout extends StripeObject {}

      /**
       * For more details about ApplePay, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class ApplePay extends StripeObject {}

      /**
       * For more details about GooglePay, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class GooglePay extends StripeObject {}

      /**
       * For more details about Link, please refer to the <a href="https://docs.stripe.com/api">API
       * Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Link extends StripeObject {}

      /**
       * For more details about Masterpass, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Masterpass extends StripeObject implements StripeActiveObject {
        /**
         * Owner's verified billing address. Values are verified or provided by the wallet directly
         * (if supported) at the time of authorization or settlement. They cannot be set or mutated.
         */
        @SerializedName("billing_address")
        Address billingAddress;

        /**
         * Owner's verified email. Values are verified or provided by the wallet directly (if
         * supported) at the time of authorization or settlement. They cannot be set or mutated.
         */
        @SerializedName("email")
        String email;

        /**
         * Owner's verified full name. Values are verified or provided by the wallet directly (if
         * supported) at the time of authorization or settlement. They cannot be set or mutated.
         */
        @SerializedName("name")
        String name;

        /**
         * Owner's verified shipping address. Values are verified or provided by the wallet directly
         * (if supported) at the time of authorization or settlement. They cannot be set or mutated.
         */
        @SerializedName("shipping_address")
        Address shippingAddress;

        @Override
        public void forEachActiveChild(
            java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
          visitActiveChild(billingAddress, visitor);
          visitActiveChild(shippingAddress, visitor);
        }
      }

      /**
       * For more details about SamsungPay, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class SamsungPay extends StripeObject {}

      /**
       * For more details about VisaCheckout, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class VisaCheckout extends StripeObject implements StripeActiveObject {
        /**
         * Owner's verified billing address. Values are verified or provided by the wallet directly
         * (if supported) at the time of authorization or settlement. They cannot be set or mutated.
         */
        @SerializedName("billing_address")
        Address billingAddress;

        /**
         * Owner's verified email. Values are verified or provided by the wallet directly (if
         * supported) at the time of authorization or settlement. They cannot be set or mutated.
         */
        @SerializedName("email")
        String email;

        /**
         * Owner's verified full name. Values are verified or provided by the wallet directly (if
         * supported) at the time of authorization or settlement. They cannot be set or mutated.
         */
        @SerializedName("name")
        String name;

        /**
         * Owner's verified shipping address. Values are verified or provided by the wallet directly
         * (if supported) at the time of authorization or settlement. They cannot be set or mutated.
         */
        @SerializedName("shipping_address")
        Address shippingAddress;

        @Override
        public void forEachActiveChild(
            java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
          visitActiveChild(billingAddress, visitor);
          visitActiveChild(shippingAddress, visitor);
        }
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(masterpass, visitor);
        visitActiveChild(visaCheckout, visitor);
      }
    }

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      visitActiveChild(generatedFrom, visitor);
      visitActiveChild(wallet, visitor);
    }
  }

  /**
   * For more details about CardPresent, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class CardPresent extends StripeObject {
    @SerializedName("benefits")
    Benefits benefits;

    /**
     * Card brand. Can be {@code amex}, {@code cartes_bancaires}, {@code diners}, {@code discover},
     * {@code eftpos_au}, {@code jcb}, {@code link}, {@code mastercard}, {@code unionpay}, {@code
     * visa} or {@code unknown}.
     */
    @SerializedName("brand")
    String brand;

    /**
     * The <a href="https://stripe.com/docs/card-product-codes">product code</a> that identifies the
     * specific program or product associated with a card.
     */
    @SerializedName("brand_product")
    String brandProduct;

    /**
     * The cardholder name as read from the card, in <a
     * href="https://en.wikipedia.org/wiki/ISO/IEC_7813">ISO 7813</a> format. May include
     * alphanumeric characters, special characters and first/last name separator ({@code /}). In
     * some cases, the cardholder name may not be available depending on how the issuer has
     * configured the card. Cardholder name is typically not available on swipe or contactless
     * payments, such as those made with Apple Pay and Google Pay.
     */
    @SerializedName("cardholder_name")
    String cardholderName;

    /**
     * Two-letter ISO code representing the country of the card. You could use this attribute to get
     * a sense of the international breakdown of cards you've collected.
     */
    @SerializedName("country")
    String country;

    /**
     * A high-level description of the type of cards issued in this range. (For internal use only
     * and not typically available in standard API requests.)
     */
    @SerializedName("description")
    String description;

    /** Two-digit number representing the card's expiration month. */
    @SerializedName("exp_month")
    Long expMonth;

    /** Four-digit number representing the card's expiration year. */
    @SerializedName("exp_year")
    Long expYear;

    /**
     * Uniquely identifies this particular card number. You can use this attribute to check whether
     * two customers who’ve signed up with you are using the same card number, for example. For
     * payment methods that tokenize card information (Apple Pay, Google Pay), the tokenized number
     * might be provided instead of the underlying card number.
     *
     * <p><em>As of May 1, 2021, card fingerprint in India for Connect changed to allow two
     * fingerprints for the same card---one for India and one for the rest of the world.</em>
     */
    @SerializedName("fingerprint")
    String fingerprint;

    /**
     * Card funding type. Can be {@code credit}, {@code debit}, {@code prepaid}, or {@code unknown}.
     */
    @SerializedName("funding")
    String funding;

    /**
     * Issuer identification number of the card. (For internal use only and not typically available
     * in standard API requests.)
     */
    @SerializedName("iin")
    String iin;

    /**
     * The name of the card's issuing bank. (For internal use only and not typically available in
     * standard API requests.)
     */
    @SerializedName("issuer")
    String issuer;

    /** The last four digits of the card. */
    @SerializedName("last4")
    String last4;

    /** Contains information about card networks that can be used to process the payment. */
    @SerializedName("networks")
    Networks networks;

    /** Details about payment methods collected offline. */
    @SerializedName("offline")
    Offline offline;

    /**
     * The languages that the issuing bank recommends using for localizing any customer-facing text,
     * as read from the card. Referenced from EMV tag 5F2D, data encoded on the card's chip.
     */
    @SerializedName("preferred_locales")
    List<String> preferredLocales;

    /**
     * How card details were read in this transaction.
     *
     * <p>One of {@code contact_emv}, {@code contactless_emv}, {@code contactless_magstripe_mode},
     * {@code magnetic_stripe_fallback}, or {@code magnetic_stripe_track2}.
     */
    @SerializedName("read_method")
    String readMethod;

    @SerializedName("wallet")
    Wallet wallet;

    /**
     * For more details about Benefits, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Benefits extends StripeObject {
      /** Issuer of this benefit card. */
      @SerializedName("issuer")
      String issuer;

      /** Available benefit programs for this card. */
      @SerializedName("programs")
      List<String> programs;
    }

    /**
     * For more details about Networks, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Networks extends StripeObject {
      /**
       * All networks available for selection via <a
       * href="https://stripe.com/api/payment_intents/confirm#confirm_payment_intent-payment_method_options-card-network">payment_method_options.card.network</a>.
       */
      @SerializedName("available")
      List<String> available;

      /** The preferred network for the card. */
      @SerializedName("preferred")
      String preferred;
    }

    /**
     * For more details about Offline, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Offline extends StripeObject {
      /** Time at which the payment was collected while offline. */
      @SerializedName("stored_at")
      Long storedAt;

      /**
       * The method used to process this payment method offline. Only deferred is allowed.
       *
       * <p>Equal to {@code deferred}.
       */
      @SerializedName("type")
      String type;
    }

    /**
     * For more details about Wallet, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Wallet extends StripeObject {
      /**
       * The type of mobile wallet, one of {@code apple_pay}, {@code google_pay}, {@code
       * samsung_pay}, or {@code unknown}.
       */
      @SerializedName("type")
      String type;
    }
  }

  /**
   * For more details about Carecredit, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Carecredit extends StripeObject {}

  /**
   * For more details about Cashapp, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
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

  /**
   * For more details about Crypto, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Crypto extends StripeObject {}

  /**
   * For more details about Custom, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Custom extends StripeObject {
    /** Display name of the Dashboard-only CustomPaymentMethodType. */
    @SerializedName("display_name")
    String displayName;

    /** Contains information about the Dashboard-only CustomPaymentMethodType logo. */
    @SerializedName("logo")
    Logo logo;

    /** A reference to an external payment method, such as a PayPal Billing Agreement ID. */
    @SerializedName("payment_method_reference")
    String paymentMethodReference;

    /** ID of the Dashboard-only CustomPaymentMethodType. Not expandable. */
    @SerializedName("type")
    String type;

    /**
     * Indicates whether the payment method supports off-session payments.
     *
     * <p>Equal to {@code off_session}.
     */
    @SerializedName("usage")
    String usage;

    /**
     * For more details about Logo, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Logo extends StripeObject {
      /** Content type of the Dashboard-only CustomPaymentMethodType logo. */
      @SerializedName("content_type")
      String contentType;

      /** URL of the Dashboard-only CustomPaymentMethodType logo. */
      @SerializedName("url")
      String url;
    }
  }

  /**
   * For more details about CustomerBalance, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class CustomerBalance extends StripeObject {}

  /**
   * For more details about Dbarai, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Dbarai extends StripeObject {}

  /**
   * For more details about Eps, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Eps extends StripeObject {
    /**
     * The customer's bank. Should be one of {@code arzte_und_apotheker_bank}, {@code
     * austrian_anadi_bank_ag}, {@code bank_austria}, {@code bankhaus_carl_spangler}, {@code
     * bankhaus_schelhammer_und_schattera_ag}, {@code bawag_psk_ag}, {@code bks_bank_ag}, {@code
     * brull_kallmus_bank_ag}, {@code btv_vier_lander_bank}, {@code capital_bank_grawe_gruppe_ag},
     * {@code deutsche_bank_ag}, {@code dolomitenbank}, {@code easybank_ag}, {@code
     * erste_bank_und_sparkassen}, {@code hypo_alpeadriabank_international_ag}, {@code
     * hypo_noe_lb_fur_niederosterreich_u_wien}, {@code hypo_oberosterreich_salzburg_steiermark},
     * {@code hypo_tirol_bank_ag}, {@code hypo_vorarlberg_bank_ag}, {@code
     * hypo_bank_burgenland_aktiengesellschaft}, {@code marchfelder_bank}, {@code oberbank_ag},
     * {@code raiffeisen_bankengruppe_osterreich}, {@code schoellerbank_ag}, {@code
     * sparda_bank_wien}, {@code volksbank_gruppe}, {@code volkskreditbank_ag}, or {@code
     * vr_bank_braunau}.
     */
    @SerializedName("bank")
    String bank;
  }

  /**
   * For more details about Fpx, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Fpx extends StripeObject {
    /** Account holder type, if provided. Can be one of {@code individual} or {@code company}. */
    @SerializedName("account_holder_type")
    String accountHolderType;

    /**
     * The customer's bank, if provided. Can be one of {@code affin_bank}, {@code agrobank}, {@code
     * alliance_bank}, {@code ambank}, {@code bank_islam}, {@code bank_muamalat}, {@code
     * bnp_paribas}, {@code bank_rakyat}, {@code bsn}, {@code cimb}, {@code citibank}, {@code
     * hong_leong_bank}, {@code hsbc}, {@code kfh}, {@code maybank2u}, {@code ocbc}, {@code
     * public_bank}, {@code rhb}, {@code standard_chartered}, {@code uob}, {@code deutsche_bank},
     * {@code maybank2e}, {@code mbsb_bank}, {@code pb_enterprise}, or {@code bank_of_china}.
     */
    @SerializedName("bank")
    String bank;
  }

  /**
   * For more details about Getflex, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Getflex extends StripeObject {}

  /**
   * For more details about GiftCard, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class GiftCard extends StripeObject {
    /**
     * The brand of the gift card.
     *
     * <p>One of {@code fiserv_valuelink}, or {@code svs}.
     */
    @SerializedName("brand")
    String brand;

    /** The expiration month of the gift card. */
    @SerializedName("exp_month")
    Long expMonth;

    /** The expiration year of the gift card. */
    @SerializedName("exp_year")
    Long expYear;

    /** Uniquely identifies the gift card. */
    @SerializedName("fingerprint")
    String fingerprint;

    /** The last four digits of the gift card number. */
    @SerializedName("last4")
    String last4;
  }

  /**
   * For more details about Giropay, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Giropay extends StripeObject {}

  /**
   * For more details about Gopay, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Gopay extends StripeObject {}

  /**
   * For more details about Grabpay, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Grabpay extends StripeObject {}

  /**
   * For more details about IdBankTransfer, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class IdBankTransfer extends StripeObject {
    @SerializedName("bank")
    String bank;

    @SerializedName("bank_code")
    String bankCode;

    @SerializedName("bank_name")
    String bankName;

    @SerializedName("display_name")
    String displayName;
  }

  /**
   * For more details about Ideal, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Ideal extends StripeObject {
    /**
     * The customer's bank, if provided. Can be one of {@code abn_amro}, {@code adyen}, {@code
     * asn_bank}, {@code bunq}, {@code buut}, {@code finom}, {@code handelsbanken}, {@code ing},
     * {@code knab}, {@code mollie}, {@code moneyou}, {@code n26}, {@code nn}, {@code rabobank},
     * {@code regiobank}, {@code revolut}, {@code sns_bank}, {@code triodos_bank}, {@code
     * van_lanschot}, or {@code yoursafe}.
     */
    @SerializedName("bank")
    String bank;

    /**
     * The Bank Identifier Code of the customer's bank, if the bank was provided.
     *
     * <p>One of {@code ABNANL2A}, {@code ADYBNL2A}, {@code ASNBNL21}, {@code BITSNL2A}, {@code
     * BUNQNL2A}, {@code BUUTNL2A}, {@code FNOMNL22}, {@code FVLBNL22}, {@code HANDNL2A}, {@code
     * INGBNL2A}, {@code KNABNL2H}, {@code MLLENL2A}, {@code MOYONL21}, {@code NNBANL2G}, {@code
     * NTSBDEB1}, {@code RABONL2U}, {@code RBRBNL21}, {@code REVOIE23}, {@code REVOLT21}, {@code
     * SNSBNL2A}, or {@code TRIONL2U}.
     */
    @SerializedName("bic")
    String bic;
  }

  /**
   * For more details about InteracPresent, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class InteracPresent extends StripeObject {
    /** Card brand. Can be {@code interac}, {@code mastercard} or {@code visa}. */
    @SerializedName("brand")
    String brand;

    /**
     * The cardholder name as read from the card, in <a
     * href="https://en.wikipedia.org/wiki/ISO/IEC_7813">ISO 7813</a> format. May include
     * alphanumeric characters, special characters and first/last name separator ({@code /}). In
     * some cases, the cardholder name may not be available depending on how the issuer has
     * configured the card. Cardholder name is typically not available on swipe or contactless
     * payments, such as those made with Apple Pay and Google Pay.
     */
    @SerializedName("cardholder_name")
    String cardholderName;

    /**
     * Two-letter ISO code representing the country of the card. You could use this attribute to get
     * a sense of the international breakdown of cards you've collected.
     */
    @SerializedName("country")
    String country;

    /**
     * A high-level description of the type of cards issued in this range. (For internal use only
     * and not typically available in standard API requests.)
     */
    @SerializedName("description")
    String description;

    /** Two-digit number representing the card's expiration month. */
    @SerializedName("exp_month")
    Long expMonth;

    /** Four-digit number representing the card's expiration year. */
    @SerializedName("exp_year")
    Long expYear;

    /**
     * Uniquely identifies this particular card number. You can use this attribute to check whether
     * two customers who’ve signed up with you are using the same card number, for example. For
     * payment methods that tokenize card information (Apple Pay, Google Pay), the tokenized number
     * might be provided instead of the underlying card number.
     *
     * <p><em>As of May 1, 2021, card fingerprint in India for Connect changed to allow two
     * fingerprints for the same card---one for India and one for the rest of the world.</em>
     */
    @SerializedName("fingerprint")
    String fingerprint;

    /**
     * Card funding type. Can be {@code credit}, {@code debit}, {@code prepaid}, or {@code unknown}.
     */
    @SerializedName("funding")
    String funding;

    /**
     * Issuer identification number of the card. (For internal use only and not typically available
     * in standard API requests.)
     */
    @SerializedName("iin")
    String iin;

    /**
     * The name of the card's issuing bank. (For internal use only and not typically available in
     * standard API requests.)
     */
    @SerializedName("issuer")
    String issuer;

    /** The last four digits of the card. */
    @SerializedName("last4")
    String last4;

    /** Contains information about card networks that can be used to process the payment. */
    @SerializedName("networks")
    Networks networks;

    /**
     * The languages that the issuing bank recommends using for localizing any customer-facing text,
     * as read from the card. Referenced from EMV tag 5F2D, data encoded on the card's chip.
     */
    @SerializedName("preferred_locales")
    List<String> preferredLocales;

    /**
     * How card details were read in this transaction.
     *
     * <p>One of {@code contact_emv}, {@code contactless_emv}, {@code contactless_magstripe_mode},
     * {@code magnetic_stripe_fallback}, or {@code magnetic_stripe_track2}.
     */
    @SerializedName("read_method")
    String readMethod;

    /**
     * For more details about Networks, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Networks extends StripeObject {
      /**
       * All networks available for selection via <a
       * href="https://stripe.com/api/payment_intents/confirm#confirm_payment_intent-payment_method_options-card-network">payment_method_options.card.network</a>.
       */
      @SerializedName("available")
      List<String> available;

      /** The preferred network for the card. */
      @SerializedName("preferred")
      String preferred;
    }
  }

  /**
   * For more details about KakaoPay, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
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
  public static class Klarna extends StripeObject {
    /** The customer's date of birth, if provided. */
    @SerializedName("dob")
    Dob dob;

    /**
     * For more details about Dob, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Dob extends StripeObject {
      /** The day of birth, between 1 and 31. */
      @SerializedName("day")
      Long day;

      /** The month of birth, between 1 and 12. */
      @SerializedName("month")
      Long month;

      /** The four-digit year of birth. */
      @SerializedName("year")
      Long year;
    }
  }

  /**
   * For more details about Konbini, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Konbini extends StripeObject {}

  /**
   * For more details about KrCard, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class KrCard extends StripeObject {
    /**
     * The local credit or debit card brand.
     *
     * <p>One of {@code bc}, {@code citi}, {@code hana}, {@code hyundai}, {@code jeju}, {@code
     * jeonbuk}, {@code kakaobank}, {@code kbank}, {@code kdbbank}, {@code kookmin}, {@code
     * kwangju}, {@code lotte}, {@code mg}, {@code nh}, {@code post}, {@code samsung}, {@code
     * savingsbank}, {@code shinhan}, {@code shinhyup}, {@code suhyup}, {@code tossbank}, or {@code
     * woori}.
     */
    @SerializedName("brand")
    String brand;

    /** The last four digits of the card. This may not be present for American Express cards. */
    @SerializedName("last4")
    String last4;
  }

  /**
   * For more details about Link, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Link extends StripeObject {
    /** Account owner's email address. */
    @SerializedName("email")
    String email;

    /** [Deprecated] This is a legacy parameter that no longer has any function. */
    @SerializedName("persistent_token")
    @Deprecated
    String persistentToken;
  }

  /**
   * For more details about MbWay, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class MbWay extends StripeObject {}

  /**
   * For more details about Merpay, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Merpay extends StripeObject {}

  /**
   * For more details about Mobilepay, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Mobilepay extends StripeObject {}

  /**
   * For more details about Multibanco, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Multibanco extends StripeObject {}

  /**
   * For more details about NaverPay, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class NaverPay extends StripeObject {
    /**
     * Uniquely identifies this particular Naver Pay account. You can use this attribute to check
     * whether two Naver Pay accounts are the same.
     */
    @SerializedName("buyer_id")
    String buyerId;

    /**
     * Whether to fund this transaction with Naver Pay points or a card.
     *
     * <p>One of {@code card}, or {@code points}.
     */
    @SerializedName("funding")
    String funding;
  }

  /**
   * For more details about NzBankAccount, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class NzBankAccount extends StripeObject {
    /**
     * The name on the bank account. Only present if the account holder name is different from the
     * name of the authorized signatory collected in the PaymentMethod’s billing details.
     */
    @SerializedName("account_holder_name")
    String accountHolderName;

    /** The numeric code for the bank account's bank. */
    @SerializedName("bank_code")
    String bankCode;

    /** The name of the bank. */
    @SerializedName("bank_name")
    String bankName;

    /** The numeric code for the bank account's bank branch. */
    @SerializedName("branch_code")
    String branchCode;

    /** Last four digits of the bank account number. */
    @SerializedName("last4")
    String last4;

    /** The suffix of the bank account number. */
    @SerializedName("suffix")
    String suffix;
  }

  /**
   * For more details about Oxxo, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Oxxo extends StripeObject {}

  /**
   * For more details about P24, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class P24 extends StripeObject {
    /**
     * The customer's bank, if provided.
     *
     * <p>One of {@code alior_bank}, {@code bank_millennium}, {@code bank_nowy_bfg_sa}, {@code
     * bank_pekao_sa}, {@code banki_spbdzielcze}, {@code blik}, {@code bnp_paribas}, {@code boz},
     * {@code citi_handlowy}, {@code credit_agricole}, {@code envelobank}, {@code
     * etransfer_pocztowy24}, {@code getin_bank}, {@code ideabank}, {@code ing}, {@code inteligo},
     * {@code mbank_mtransfer}, {@code nest_przelew}, {@code noble_pay}, {@code pbac_z_ipko}, {@code
     * plus_bank}, {@code santander_przelew24}, {@code tmobile_usbugi_bankowe}, {@code toyota_bank},
     * {@code velobank}, or {@code volkswagen_bank}.
     */
    @SerializedName("bank")
    String bank;
  }

  /**
   * For more details about PayByBank, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class PayByBank extends StripeObject {}

  /**
   * For more details about Payco, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Payco extends StripeObject {}

  /**
   * For more details about Paynow, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Paynow extends StripeObject {}

  /**
   * For more details about Paypal, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Paypal extends StripeObject {
    /**
     * Two-letter ISO code representing the buyer's country. Values are provided by PayPal directly
     * (if supported) at the time of authorization or settlement. They cannot be set or mutated.
     */
    @SerializedName("country")
    String country;

    /**
     * Uniquely identifies this particular PayPal account. You can use this attribute to check
     * whether two PayPal accounts are the same.
     */
    @SerializedName("fingerprint")
    String fingerprint;

    /**
     * Owner's email. Values are provided by PayPal directly (if supported) at the time of
     * authorization or settlement. They cannot be set or mutated.
     */
    @SerializedName("payer_email")
    String payerEmail;

    /** PayPal account PayerID. This identifier uniquely identifies the PayPal customer. */
    @SerializedName("payer_id")
    String payerId;

    /**
     * Owner's verified email. Values are verified or provided by PayPal directly (if supported) at
     * the time of authorization or settlement. They cannot be set or mutated.
     */
    @SerializedName("verified_email")
    String verifiedEmail;
  }

  /**
   * For more details about Paypay, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Paypay extends StripeObject {}

  /**
   * For more details about Payto, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Payto extends StripeObject {
    /** Bank-State-Branch number of the bank account. */
    @SerializedName("bsb_number")
    String bsbNumber;

    /** Last four digits of the bank account number. */
    @SerializedName("last4")
    String last4;

    /** The PayID alias for the bank account. */
    @SerializedName("pay_id")
    String payId;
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
     * Uniquely identifies this particular Pix account. You can use this attribute to check whether
     * two Pix accounts are the same.
     */
    @SerializedName("fingerprint")
    String fingerprint;
  }

  /**
   * For more details about Promptpay, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Promptpay extends StripeObject {}

  /**
   * For more details about Qris, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Qris extends StripeObject {}

  /**
   * Options to configure Radar. See <a href="https://docs.stripe.com/radar/radar-session">Radar
   * Session</a> for more information.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class RadarOptions extends StripeObject {
    /**
     * A <a href="https://docs.stripe.com/radar/radar-session">Radar Session</a> is a snapshot of
     * the browser metadata and device details that help Radar make more accurate predictions on
     * your payments.
     */
    @SerializedName("session")
    String session;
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
   * For more details about Rechnung, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Rechnung extends StripeObject {
    @SerializedName("dob")
    Dob dob;

    /**
     * For more details about Dob, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Dob extends StripeObject {
      /** The day of birth, between 1 and 31. */
      @SerializedName("day")
      Long day;

      /** The month of birth, between 1 and 12. */
      @SerializedName("month")
      Long month;

      /** The four-digit year of birth. */
      @SerializedName("year")
      Long year;
    }
  }

  /**
   * For more details about Redaction, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Redaction extends StripeObject {
    /**
     * Indicates whether this object and its related objects have been redacted or not.
     *
     * <p>One of {@code processing}, {@code redacted}, or {@code validated}.
     */
    @SerializedName("status")
    String status;
  }

  /**
   * For more details about RevolutPay, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class RevolutPay extends StripeObject {}

  /**
   * For more details about SamsungPay, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class SamsungPay extends StripeObject {}

  /**
   * For more details about Satispay, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Satispay extends StripeObject {}

  /**
   * For more details about Scalapay, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Scalapay extends StripeObject {}

  /**
   * For more details about SepaDebit, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class SepaDebit extends StripeObject implements StripeActiveObject {
    /** Bank code of bank associated with the bank account. */
    @SerializedName("bank_code")
    String bankCode;

    /** Branch code of bank associated with the bank account. */
    @SerializedName("branch_code")
    String branchCode;

    /** Two-letter ISO code representing the country the bank account is located in. */
    @SerializedName("country")
    String country;

    /**
     * Uniquely identifies this particular bank account. You can use this attribute to check whether
     * two bank accounts are the same.
     */
    @SerializedName("fingerprint")
    String fingerprint;

    /** Information about the object that generated this PaymentMethod. */
    @SerializedName("generated_from")
    GeneratedFrom generatedFrom;

    /** Last four characters of the IBAN. */
    @SerializedName("last4")
    String last4;

    /**
     * For more details about GeneratedFrom, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class GeneratedFrom extends StripeObject implements StripeActiveObject {
      /** The ID of the Charge that generated this PaymentMethod, if any. */
      @SerializedName("charge")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<Charge> charge;

      /** The ID of the PaymentMethod that generated this PaymentMethod, if any. */
      @SerializedName("payment_method")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<PaymentMethod> paymentMethod;

      /** The ID of the SetupAttempt that generated this PaymentMethod, if any. */
      @SerializedName("setup_attempt")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<SetupAttempt> setupAttempt;

      /** Get ID of expandable {@code charge} object. */
      public String getCharge() {
        return (this.charge != null) ? this.charge.getId() : null;
      }

      public void setCharge(String id) {
        this.charge = ApiResource.setExpandableFieldId(id, this.charge);
      }

      /** Get expanded {@code charge}. */
      public Charge getChargeObject() {
        return (this.charge != null) ? this.charge.getExpanded() : null;
      }

      public void setChargeObject(Charge expandableObject) {
        this.charge = new ExpandableField<Charge>(expandableObject.getId(), expandableObject);
      }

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

      /** Get ID of expandable {@code setupAttempt} object. */
      public String getSetupAttempt() {
        return (this.setupAttempt != null) ? this.setupAttempt.getId() : null;
      }

      public void setSetupAttempt(String id) {
        this.setupAttempt = ApiResource.setExpandableFieldId(id, this.setupAttempt);
      }

      /** Get expanded {@code setupAttempt}. */
      public SetupAttempt getSetupAttemptObject() {
        return (this.setupAttempt != null) ? this.setupAttempt.getExpanded() : null;
      }

      public void setSetupAttemptObject(SetupAttempt expandableObject) {
        this.setupAttempt =
            new ExpandableField<SetupAttempt>(expandableObject.getId(), expandableObject);
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(charge, visitor);
        visitActiveChild(paymentMethod, visitor);
        visitActiveChild(setupAttempt, visitor);
      }
    }

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      visitActiveChild(generatedFrom, visitor);
    }
  }

  /**
   * For more details about Sequra, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Sequra extends StripeObject {}

  /**
   * For more details about Sezzle, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Sezzle extends StripeObject {}

  /**
   * For more details about Shopeepay, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Shopeepay extends StripeObject {}

  /**
   * For more details about Sofort, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Sofort extends StripeObject {
    /** Two-letter ISO code representing the country the bank account is located in. */
    @SerializedName("country")
    String country;
  }

  /**
   * For more details about StripeBalance, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class StripeBalance extends StripeObject {
    /** The connected account ID whose Stripe balance to use as the source of payment. */
    @SerializedName("account")
    String account;
  }

  /**
   * For more details about Sunbit, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Sunbit extends StripeObject {}

  /**
   * For more details about Swish, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Swish extends StripeObject {}

  /**
   * For more details about Tamara, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Tamara extends StripeObject {}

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
    /** Customer's unique Virtual Payment Address. */
    @SerializedName("vpa")
    String vpa;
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
     * Account holder type: individual or company.
     *
     * <p>One of {@code company}, or {@code individual}.
     */
    @SerializedName("account_holder_type")
    String accountHolderType;

    /** Account number of the bank account. */
    @SerializedName("account_number")
    String accountNumber;

    /**
     * Account type: checkings or savings. Defaults to checking if omitted.
     *
     * <p>One of {@code checking}, or {@code savings}.
     */
    @SerializedName("account_type")
    String accountType;

    /** The name of the bank. */
    @SerializedName("bank_name")
    String bankName;

    /** The ID of the Financial Connections Account used to create the payment method. */
    @SerializedName("financial_connections_account")
    String financialConnectionsAccount;

    /**
     * Uniquely identifies this particular bank account. You can use this attribute to check whether
     * two bank accounts are the same.
     */
    @SerializedName("fingerprint")
    String fingerprint;

    /** Last four digits of the bank account number. */
    @SerializedName("last4")
    String last4;

    /** Contains information about US bank account networks that can be used. */
    @SerializedName("networks")
    Networks networks;

    /** Routing number of the bank account. */
    @SerializedName("routing_number")
    String routingNumber;

    /** Contains information about the future reusability of this PaymentMethod. */
    @SerializedName("status_details")
    StatusDetails statusDetails;

    /**
     * For more details about Networks, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Networks extends StripeObject {
      /** The preferred network. */
      @SerializedName("preferred")
      String preferred;

      /** All supported networks. */
      @SerializedName("supported")
      List<String> supported;
    }

    /**
     * For more details about StatusDetails, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class StatusDetails extends StripeObject {
      @SerializedName("blocked")
      Blocked blocked;

      /**
       * For more details about Blocked, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Blocked extends StripeObject {
        /**
         * The ACH network code that resulted in this block.
         *
         * <p>One of {@code R02}, {@code R03}, {@code R04}, {@code R05}, {@code R07}, {@code R08},
         * {@code R10}, {@code R11}, {@code R16}, {@code R20}, {@code R29}, or {@code R31}.
         */
        @SerializedName("network_code")
        String networkCode;

        /**
         * The reason why this PaymentMethod's fingerprint has been blocked
         *
         * <p>One of {@code bank_account_closed}, {@code bank_account_frozen}, {@code
         * bank_account_invalid_details}, {@code bank_account_restricted}, {@code
         * bank_account_unusable}, {@code debit_not_authorized}, or {@code
         * tokenized_account_number_deactivated}.
         */
        @SerializedName("reason")
        String reason;
      }
    }
  }

  /**
   * For more details about Vipps, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Vipps extends StripeObject {}

  /**
   * For more details about WechatPay, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class WechatPay extends StripeObject {}

  /**
   * For more details about Zip, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Zip extends StripeObject {}

  @Override
  public void forEachActiveChild(
      java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
    visitActiveChild(billingDetails, visitor);
    visitActiveChild(card, visitor);
    visitActiveChild(customer, visitor);
    visitActiveChild(latestActiveMandate, visitor);
    visitActiveChild(sepaDebit, visitor);
  }
}
