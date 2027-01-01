// File generated from our OpenAPI spec
package com.stripe.model.sharedpayment;

import com.google.gson.annotations.SerializedName;
import com.stripe.exception.StripeException;
import com.stripe.model.HasId;
import com.stripe.model.StripeObject;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.param.sharedpayment.IssuedTokenCreateParams;
import com.stripe.param.sharedpayment.IssuedTokenRetrieveParams;
import com.stripe.param.sharedpayment.IssuedTokenRevokeParams;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * A SharedPaymentIssuedToken is a limited-use reference to a PaymentMethod that you create on your
 * server. Sharing it with another Stripe account (the seller) lets that account process a payment
 * on Stripe with your account's PaymentMethod, or forward a usable credential to process the
 * payment off-Stripe.
 *
 * <p>{% if $features.spt_issuer_scoped_creation_lifecycle %} With Vault for agents you can also
 * create a token that you resolve yourself. To do this, omit {@code seller_details} or supply your
 * account's own network business profile. {% /if %}
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class IssuedToken extends ApiResource implements HasId {
  /** Time at which the object was created. Measured in seconds since the Unix epoch. */
  @SerializedName("created")
  Long created;

  /** Time at which this SharedPaymentIssuedToken was deactivated. */
  @SerializedName("deactivated_at")
  Long deactivatedAt;

  /**
   * The reason why the SharedPaymentIssuedToken has been deactivated.
   *
   * <p>One of {@code consumed}, {@code expired}, {@code resolved}, or {@code revoked}.
   */
  @SerializedName("deactivated_reason")
  String deactivatedReason;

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
   * If present, describes the action required to make this {@code SharedPaymentIssuedToken} usable
   * for payments. Present when the token is in {@code requires_action} state.
   */
  @SerializedName("next_action")
  NextAction nextAction;

  /**
   * String representing the object's type. Objects of the same type share the same value.
   *
   * <p>Equal to {@code shared_payment.issued_token}.
   */
  @SerializedName("object")
  String object;

  /** ID of an existing PaymentMethod. */
  @SerializedName("payment_method")
  String paymentMethod;

  /** Referral fee details of the SharedPaymentIssuedToken. */
  @SerializedName("referral_fee_details")
  ReferralFeeDetails referralFeeDetails;

  /**
   * If the customer does not exit their browser while authenticating, they will be redirected to
   * this specified URL after completion.
   */
  @SerializedName("return_url")
  String returnUrl;

  /** Risk details of the SharedPaymentIssuedToken. */
  @SerializedName("risk_details")
  RiskDetails riskDetails;

  /** Seller details of the SharedPaymentIssuedToken, including network_id and external_id. */
  @SerializedName("seller_details")
  SellerDetails sellerDetails;

  /**
   * Indicates that you intend to save the PaymentMethod of this SharedPaymentToken to a customer
   * later.
   *
   * <p>Equal to {@code on_session}.
   */
  @SerializedName("setup_future_usage")
  String setupFutureUsage;

  /** Metadata about the SharedPaymentIssuedToken. */
  @SerializedName("shared_metadata")
  Map<String, String> sharedMetadata;

  /**
   * Status of this SharedPaymentIssuedToken, one of {@code active}, {@code requires_action}, or
   * {@code deactivated}.
   */
  @SerializedName("status")
  String status;

  /** Usage details of the SharedPaymentIssuedToken. */
  @SerializedName("usage_details")
  UsageDetails usageDetails;

  /** Usage limits of the SharedPaymentIssuedToken. */
  @SerializedName("usage_limits")
  UsageLimits usageLimits;

  /** Set to true when using Stripe.js, iOS, or Android client-side SDKs to handle next actions. */
  @SerializedName("use_stripe_sdk")
  Boolean useStripeSdk;

  /** Creates a SharedPaymentIssuedToken. */
  public static IssuedToken create(Map<String, Object> params) throws StripeException {
    return create(params, (RequestOptions) null);
  }

  /** Creates a SharedPaymentIssuedToken. */
  public static IssuedToken create(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = "/v1/shared_payment/issued_tokens";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getGlobalResponseGetter().request(request, IssuedToken.class);
  }

  /** Creates a SharedPaymentIssuedToken. */
  public static IssuedToken create(IssuedTokenCreateParams params) throws StripeException {
    return create(params, (RequestOptions) null);
  }

  /** Creates a SharedPaymentIssuedToken. */
  public static IssuedToken create(IssuedTokenCreateParams params, RequestOptions options)
      throws StripeException {
    String path = "/v1/shared_payment/issued_tokens";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, IssuedToken.class);
  }

  /** Retrieves an existing SharedPaymentIssuedToken object. */
  public static IssuedToken retrieve(String sharedPaymentIssuedToken) throws StripeException {
    return retrieve(sharedPaymentIssuedToken, (Map<String, Object>) null, (RequestOptions) null);
  }

  /** Retrieves an existing SharedPaymentIssuedToken object. */
  public static IssuedToken retrieve(String sharedPaymentIssuedToken, RequestOptions options)
      throws StripeException {
    return retrieve(sharedPaymentIssuedToken, (Map<String, Object>) null, options);
  }

  /** Retrieves an existing SharedPaymentIssuedToken object. */
  public static IssuedToken retrieve(
      String sharedPaymentIssuedToken, Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/shared_payment/issued_tokens/%s",
            ApiResource.urlEncodeId(sharedPaymentIssuedToken));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, IssuedToken.class);
  }

  /** Retrieves an existing SharedPaymentIssuedToken object. */
  public static IssuedToken retrieve(
      String sharedPaymentIssuedToken, IssuedTokenRetrieveParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/shared_payment/issued_tokens/%s",
            ApiResource.urlEncodeId(sharedPaymentIssuedToken));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, IssuedToken.class);
  }

  /** Revokes a SharedPaymentIssuedToken. */
  public IssuedToken revoke() throws StripeException {
    return revoke((Map<String, Object>) null, (RequestOptions) null);
  }

  /** Revokes a SharedPaymentIssuedToken. */
  public IssuedToken revoke(RequestOptions options) throws StripeException {
    return revoke((Map<String, Object>) null, options);
  }

  /** Revokes a SharedPaymentIssuedToken. */
  public IssuedToken revoke(Map<String, Object> params) throws StripeException {
    return revoke(params, (RequestOptions) null);
  }

  /** Revokes a SharedPaymentIssuedToken. */
  public IssuedToken revoke(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/shared_payment/issued_tokens/%s/revoke", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, IssuedToken.class);
  }

  /** Revokes a SharedPaymentIssuedToken. */
  public IssuedToken revoke(IssuedTokenRevokeParams params) throws StripeException {
    return revoke(params, (RequestOptions) null);
  }

  /** Revokes a SharedPaymentIssuedToken. */
  public IssuedToken revoke(IssuedTokenRevokeParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/shared_payment/issued_tokens/%s/revoke", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, IssuedToken.class);
  }

  /**
   * For more details about NextAction, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class NextAction extends StripeObject {
    /** The selected verification method when {@code next_action.type} is {@code confirm_otp}. */
    @SerializedName("confirm_otp")
    ConfirmOtp confirmOtp;

    /** Available verification methods when {@code next_action.type} is {@code initiate_otp}. */
    @SerializedName("initiate_otp")
    InitiateOtp initiateOtp;

    /**
     * Contains details for handling the next action by redirecting the customer. Present when
     * {@code next_action.type} is {@code redirect_to_url}.
     */
    @SerializedName("redirect_to_url")
    RedirectToUrl redirectToUrl;

    /**
     * Specifies the type of next action required. Determines which child attribute contains action
     * details.
     *
     * <p>One of {@code confirm_otp}, {@code initiate_otp}, {@code redirect_to_url}, or {@code
     * use_stripe_sdk}.
     */
    @SerializedName("type")
    String type;

    /**
     * Contains details for handling the next action using Stripe.js, iOS, or Android SDKs. Present
     * when {@code next_action.type} is {@code use_stripe_sdk}.
     */
    @SerializedName("use_stripe_sdk")
    UseStripeSdk useStripeSdk;

    /**
     * For more details about ConfirmOtp, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class ConfirmOtp extends StripeObject {
      /** The selected authentication method ID. */
      @SerializedName("auth_method_id")
      String authMethodId;
    }

    /**
     * For more details about InitiateOtp, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class InitiateOtp extends StripeObject {
      /** The available issuer-provided methods for receiving a verification code. */
      @SerializedName("auth_methods")
      List<IssuedToken.NextAction.InitiateOtp.AuthMethod> authMethods;

      /**
       * For more details about AuthMethod, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class AuthMethod extends StripeObject implements HasId {
        /** The opaque partner authentication method ID. */
        @Getter(onMethod_ = {@Override})
        @SerializedName("id")
        String id;

        /** The masked phone number or email address supplied by the issuer. */
        @SerializedName("masked_destination")
        String maskedDestination;

        /**
         * The verification code delivery channel.
         *
         * <p>One of {@code email}, or {@code sms}.
         */
        @SerializedName("type")
        String type;
      }
    }

    /**
     * For more details about RedirectToUrl, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class RedirectToUrl extends StripeObject {
      /**
       * If the customer does not exit their browser while authenticating, they will be redirected
       * to this specified URL after completion.
       */
      @SerializedName("return_url")
      String returnUrl;

      /** The URL you must redirect your customer to in order to authenticate the payment. */
      @SerializedName("url")
      String url;
    }

    /**
     * For more details about UseStripeSdk, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class UseStripeSdk extends StripeObject {
      /**
       * A base64-encoded string used by Stripe.js and the iOS and Android client SDKs to handle the
       * next action. Its content is subject to change.
       */
      @SerializedName("value")
      String value;
    }
  }

  /**
   * For more details about ReferralFeeDetails, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class ReferralFeeDetails extends StripeObject {
    /** The Customer to be invoiced for fees assessed. */
    @SerializedName("customer")
    String customer;

    /** The account to be invoiced for fees assessed. */
    @SerializedName("customer_account")
    String customerAccount;

    /** The percentage of the payment charged as a referral fee. */
    @SerializedName("referral_fee_percent")
    BigDecimal referralFeePercent;
  }

  /**
   * For more details about RiskDetails, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class RiskDetails extends StripeObject {
    /**
     * Risk insights for this token, including scores and recommended actions for each risk type.
     */
    @SerializedName("insights")
    Insights insights;

    /**
     * Risk insights for this token, including scores and recommended actions for each risk type.
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Insights extends StripeObject {
      /** Bot risk insight. */
      @SerializedName("bot")
      Bot bot;

      /** Card issuer decline risk insight. */
      @SerializedName("card_issuer_decline")
      CardIssuerDecline cardIssuerDecline;

      /** Card testing risk insight. */
      @SerializedName("card_testing")
      CardTesting cardTesting;

      /** Fraudulent dispute risk insight. */
      @SerializedName("fraudulent_dispute")
      FraudulentDispute fraudulentDispute;

      /** Stolen card risk insight. */
      @SerializedName("stolen_card")
      StolenCard stolenCard;

      /** Risk insight with a float score and recommended action. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Bot extends StripeObject {
        /** Recommended action for this insight. */
        @SerializedName("recommended_action")
        String recommendedAction;

        /** Risk score for this insight. */
        @SerializedName("score")
        BigDecimal score;
      }

      /** Risk insight with a float score and recommended action. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class CardIssuerDecline extends StripeObject {
        /** Recommended action for this insight. */
        @SerializedName("recommended_action")
        String recommendedAction;

        /** Risk score for this insight. */
        @SerializedName("score")
        BigDecimal score;
      }

      /** Risk insight with a float score and recommended action. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class CardTesting extends StripeObject {
        /** Recommended action for this insight. */
        @SerializedName("recommended_action")
        String recommendedAction;

        /** Risk score for this insight. */
        @SerializedName("score")
        BigDecimal score;
      }

      /** Risk insight with an integer score and recommended action. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class FraudulentDispute extends StripeObject {
        /** Recommended action for this insight. */
        @SerializedName("recommended_action")
        String recommendedAction;

        /** Risk score for this insight. */
        @SerializedName("score")
        Long score;
      }

      /** Risk insight with an integer score and recommended action. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class StolenCard extends StripeObject {
        /** Recommended action for this insight. */
        @SerializedName("recommended_action")
        String recommendedAction;

        /** Risk score for this insight. */
        @SerializedName("score")
        Long score;
      }
    }
  }

  /**
   * For more details about SellerDetails, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class SellerDetails extends StripeObject {
    /**
     * A unique id within a network that identifies a logical seller. This should usually be the
     * merchant id on the seller platform.
     */
    @SerializedName("external_id")
    String externalId;

    /**
     * The unique and logical string that identifies the seller platform that this SharedToken is
     * being created for.
     */
    @SerializedName("network_business_profile")
    String networkBusinessProfile;
  }

  /** Some details on how the SharedPaymentGrantedToken has been used so far. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class UsageDetails extends StripeObject {
    /** The total amount captured using this SharedPaymentToken. */
    @SerializedName("amount_captured")
    AmountCaptured amountCaptured;

    /** A representation of an amount of money, consisting of an amount and a currency. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class AmountCaptured extends StripeObject {
      /**
       * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency
       * code</a>, in lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported
       * currency</a>.
       */
      @SerializedName("currency")
      String currency;

      /** Integer value of the amount in the smallest currency unit. */
      @SerializedName("value")
      Long value;
    }
  }

  /** Limits on how this SharedPaymentGrantedToken can be used. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class UsageLimits extends StripeObject {
    /**
     * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency
     * code</a>, in lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported
     * currency</a>.
     */
    @SerializedName("currency")
    String currency;

    /**
     * Time at which this SharedPaymentToken expires and can no longer be used to confirm a
     * PaymentIntent.
     */
    @SerializedName("expires_at")
    Long expiresAt;

    /** Max amount that can be captured using this SharedPaymentToken. */
    @SerializedName("max_amount")
    Long maxAmount;

    /** The recurring schedule for the shared payment token's amount usage restrictions. */
    @SerializedName("recurring")
    Recurring recurring;

    /**
     * The recurring interval at which the shared payment token's amount usage restrictions reset.
     *
     * <p>One of {@code month}, {@code week}, or {@code year}.
     */
    @SerializedName("recurring_interval")
    String recurringInterval;

    /**
     * For more details about Recurring, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Recurring extends StripeObject {
      /**
       * The interval at which the shared payment token's amount usage restrictions reset.
       *
       * <p>One of {@code day}, {@code hour}, {@code month}, {@code week}, or {@code year}.
       */
      @SerializedName("interval")
      String interval;

      /** The number of intervals between each reset. */
      @SerializedName("interval_count")
      Long intervalCount;
    }
  }
}
