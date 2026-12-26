// File generated from our OpenAPI spec
package com.stripe.param.sharedpayment;

import com.google.gson.annotations.SerializedName;
import com.stripe.net.ApiRequestParams;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class IssuedTokenCreateParams extends ApiRequestParams {
  /** Specifies which fields in the response should be expanded. */
  @SerializedName("expand")
  List<String> expand;

  /**
   * Map of extra parameters for custom features not available in this client library. The content
   * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
   * key/value pair is serialized as if the key is a root-level field (serialized) name in this
   * param object. Effectively, this map is flattened to its parent instance.
   */
  @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
  Map<String, Object> extraParams;

  /** The ID of an Issuing card ({@code ic_...}) associated with this SharedPaymentToken. */
  @SerializedName("issuing_card")
  String issuingCard;

  /** The PaymentMethod that is going to be shared by the SharedPaymentIssuedToken. */
  @SerializedName("payment_method")
  String paymentMethod;

  /** Referral fee details for this SharedPaymentToken. */
  @SerializedName("referral_fee_details")
  ReferralFeeDetails referralFeeDetails;

  /**
   * If the customer does not exit their browser while authenticating, they will be redirected to
   * this specified URL after completion.
   */
  @SerializedName("return_url")
  String returnUrl;

  /**
   * {% if $features.spt_issuer_scoped_creation_lifecycle %} The recipient of the
   * SharedPaymentIssuedToken. Omit this parameter or set {@code
   * seller_details.network_business_profile} to your account's own business profile to create a
   * token that you resolve yourself. {% else /%} Seller details of the SharedPaymentIssuedToken,
   * including network_id and external_id. {% /if %}
   */
  @SerializedName("seller_details")
  SellerDetails sellerDetails;

  /**
   * Indicates that you intend to save the PaymentMethod of this SharedPaymentToken to a customer
   * later.
   */
  @SerializedName("setup_future_usage")
  SetupFutureUsage setupFutureUsage;

  /**
   * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can attach
   * to the SharedPaymentIssuedToken. The values here are visible by default with the party that you
   * share this SharedPaymentIssuedToken with.
   */
  @SerializedName("shared_metadata")
  Map<String, String> sharedMetadata;

  /**
   * {% if $features.spt_issuer_scoped_creation_lifecycle %} Limits on how this SharedPaymentToken
   * can be used. Tokens created without usage limits expire after 10 minutes. You can't resolve
   * these tokens. {% else /%} Limits on how this SharedPaymentToken can be used. {% /if %}
   */
  @SerializedName("usage_limits")
  UsageLimits usageLimits;

  /** Set to true when using Stripe.js, iOS, or Android client-side SDKs to handle next actions. */
  @SerializedName("use_stripe_sdk")
  Boolean useStripeSdk;

  private IssuedTokenCreateParams(
      List<String> expand,
      Map<String, Object> extraParams,
      String issuingCard,
      String paymentMethod,
      ReferralFeeDetails referralFeeDetails,
      String returnUrl,
      SellerDetails sellerDetails,
      SetupFutureUsage setupFutureUsage,
      Map<String, String> sharedMetadata,
      UsageLimits usageLimits,
      Boolean useStripeSdk) {
    this.expand = expand;
    this.extraParams = extraParams;
    this.issuingCard = issuingCard;
    this.paymentMethod = paymentMethod;
    this.referralFeeDetails = referralFeeDetails;
    this.returnUrl = returnUrl;
    this.sellerDetails = sellerDetails;
    this.setupFutureUsage = setupFutureUsage;
    this.sharedMetadata = sharedMetadata;
    this.usageLimits = usageLimits;
    this.useStripeSdk = useStripeSdk;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private List<String> expand;

    private Map<String, Object> extraParams;

    private String issuingCard;

    private String paymentMethod;

    private ReferralFeeDetails referralFeeDetails;

    private String returnUrl;

    private SellerDetails sellerDetails;

    private SetupFutureUsage setupFutureUsage;

    private Map<String, String> sharedMetadata;

    private UsageLimits usageLimits;

    private Boolean useStripeSdk;

    /** Finalize and obtain parameter instance from this builder. */
    public IssuedTokenCreateParams build() {
      return new IssuedTokenCreateParams(
          this.expand,
          this.extraParams,
          this.issuingCard,
          this.paymentMethod,
          this.referralFeeDetails,
          this.returnUrl,
          this.sellerDetails,
          this.setupFutureUsage,
          this.sharedMetadata,
          this.usageLimits,
          this.useStripeSdk);
    }

    /**
     * Add an element to `expand` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * IssuedTokenCreateParams#expand} for the field documentation.
     */
    public Builder addExpand(String element) {
      if (this.expand == null) {
        this.expand = new ArrayList<>();
      }
      this.expand.add(element);
      return this;
    }

    /**
     * Add all elements to `expand` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * IssuedTokenCreateParams#expand} for the field documentation.
     */
    public Builder addAllExpand(List<String> elements) {
      if (this.expand == null) {
        this.expand = new ArrayList<>();
      }
      this.expand.addAll(elements);
      return this;
    }

    /**
     * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
     * call, and subsequent calls add additional key/value pairs to the original map. See {@link
     * IssuedTokenCreateParams#extraParams} for the field documentation.
     */
    public Builder putExtraParam(String key, Object value) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.put(key, value);
      return this;
    }

    /**
     * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
     * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
     * See {@link IssuedTokenCreateParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /** The ID of an Issuing card ({@code ic_...}) associated with this SharedPaymentToken. */
    public Builder setIssuingCard(String issuingCard) {
      this.issuingCard = issuingCard;
      return this;
    }

    /** The PaymentMethod that is going to be shared by the SharedPaymentIssuedToken. */
    public Builder setPaymentMethod(String paymentMethod) {
      this.paymentMethod = paymentMethod;
      return this;
    }

    /** Referral fee details for this SharedPaymentToken. */
    public Builder setReferralFeeDetails(
        IssuedTokenCreateParams.ReferralFeeDetails referralFeeDetails) {
      this.referralFeeDetails = referralFeeDetails;
      return this;
    }

    /**
     * If the customer does not exit their browser while authenticating, they will be redirected to
     * this specified URL after completion.
     */
    public Builder setReturnUrl(String returnUrl) {
      this.returnUrl = returnUrl;
      return this;
    }

    /**
     * {% if $features.spt_issuer_scoped_creation_lifecycle %} The recipient of the
     * SharedPaymentIssuedToken. Omit this parameter or set {@code
     * seller_details.network_business_profile} to your account's own business profile to create a
     * token that you resolve yourself. {% else /%} Seller details of the SharedPaymentIssuedToken,
     * including network_id and external_id. {% /if %}
     */
    public Builder setSellerDetails(IssuedTokenCreateParams.SellerDetails sellerDetails) {
      this.sellerDetails = sellerDetails;
      return this;
    }

    /**
     * Indicates that you intend to save the PaymentMethod of this SharedPaymentToken to a customer
     * later.
     */
    public Builder setSetupFutureUsage(IssuedTokenCreateParams.SetupFutureUsage setupFutureUsage) {
      this.setupFutureUsage = setupFutureUsage;
      return this;
    }

    /**
     * Add a key/value pair to `sharedMetadata` map. A map is initialized for the first `put/putAll`
     * call, and subsequent calls add additional key/value pairs to the original map. See {@link
     * IssuedTokenCreateParams#sharedMetadata} for the field documentation.
     */
    public Builder putSharedMetadata(String key, String value) {
      if (this.sharedMetadata == null) {
        this.sharedMetadata = new HashMap<>();
      }
      this.sharedMetadata.put(key, value);
      return this;
    }

    /**
     * Add all map key/value pairs to `sharedMetadata` map. A map is initialized for the first
     * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
     * See {@link IssuedTokenCreateParams#sharedMetadata} for the field documentation.
     */
    public Builder putAllSharedMetadata(Map<String, String> map) {
      if (this.sharedMetadata == null) {
        this.sharedMetadata = new HashMap<>();
      }
      this.sharedMetadata.putAll(map);
      return this;
    }

    /**
     * {% if $features.spt_issuer_scoped_creation_lifecycle %} Limits on how this SharedPaymentToken
     * can be used. Tokens created without usage limits expire after 10 minutes. You can't resolve
     * these tokens. {% else /%} Limits on how this SharedPaymentToken can be used. {% /if %}
     */
    public Builder setUsageLimits(IssuedTokenCreateParams.UsageLimits usageLimits) {
      this.usageLimits = usageLimits;
      return this;
    }

    /**
     * Set to true when using Stripe.js, iOS, or Android client-side SDKs to handle next actions.
     */
    public Builder setUseStripeSdk(Boolean useStripeSdk) {
      this.useStripeSdk = useStripeSdk;
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class ReferralFeeDetails {
    /** The Customer to be invoiced for fees assessed. */
    @SerializedName("customer")
    String customer;

    /** The account with a Customer configuration to be invoiced for fees assessed. */
    @SerializedName("customer_account")
    String customerAccount;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /**
     * <strong>Required.</strong> The percentage of the payment to charge as a referral fee, from 0
     * through 50 with at most two decimal places.
     */
    @SerializedName("referral_fee_percent")
    BigDecimal referralFeePercent;

    private ReferralFeeDetails(
        String customer,
        String customerAccount,
        Map<String, Object> extraParams,
        BigDecimal referralFeePercent) {
      this.customer = customer;
      this.customerAccount = customerAccount;
      this.extraParams = extraParams;
      this.referralFeePercent = referralFeePercent;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private String customer;

      private String customerAccount;

      private Map<String, Object> extraParams;

      private BigDecimal referralFeePercent;

      /** Finalize and obtain parameter instance from this builder. */
      public IssuedTokenCreateParams.ReferralFeeDetails build() {
        return new IssuedTokenCreateParams.ReferralFeeDetails(
            this.customer, this.customerAccount, this.extraParams, this.referralFeePercent);
      }

      /** The Customer to be invoiced for fees assessed. */
      public Builder setCustomer(String customer) {
        this.customer = customer;
        return this;
      }

      /** The account with a Customer configuration to be invoiced for fees assessed. */
      public Builder setCustomerAccount(String customerAccount) {
        this.customerAccount = customerAccount;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * IssuedTokenCreateParams.ReferralFeeDetails#extraParams} for the field documentation.
       */
      public Builder putExtraParam(String key, Object value) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.put(key, value);
        return this;
      }

      /**
       * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
       * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
       * See {@link IssuedTokenCreateParams.ReferralFeeDetails#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /**
       * <strong>Required.</strong> The percentage of the payment to charge as a referral fee, from
       * 0 through 50 with at most two decimal places.
       */
      public Builder setReferralFeePercent(BigDecimal referralFeePercent) {
        this.referralFeePercent = referralFeePercent;
        return this;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class SellerDetails {
    /**
     * A unique id within a network that identifies a logical seller, usually this would be the
     * unique merchant id.
     */
    @SerializedName("external_id")
    String externalId;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** A string that identifies the network that this SharedToken is being created for. */
    @SerializedName("network_business_profile")
    String networkBusinessProfile;

    private SellerDetails(
        String externalId, Map<String, Object> extraParams, String networkBusinessProfile) {
      this.externalId = externalId;
      this.extraParams = extraParams;
      this.networkBusinessProfile = networkBusinessProfile;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private String externalId;

      private Map<String, Object> extraParams;

      private String networkBusinessProfile;

      /** Finalize and obtain parameter instance from this builder. */
      public IssuedTokenCreateParams.SellerDetails build() {
        return new IssuedTokenCreateParams.SellerDetails(
            this.externalId, this.extraParams, this.networkBusinessProfile);
      }

      /**
       * A unique id within a network that identifies a logical seller, usually this would be the
       * unique merchant id.
       */
      public Builder setExternalId(String externalId) {
        this.externalId = externalId;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * IssuedTokenCreateParams.SellerDetails#extraParams} for the field documentation.
       */
      public Builder putExtraParam(String key, Object value) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.put(key, value);
        return this;
      }

      /**
       * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
       * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
       * See {@link IssuedTokenCreateParams.SellerDetails#extraParams} for the field documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** A string that identifies the network that this SharedToken is being created for. */
      public Builder setNetworkBusinessProfile(String networkBusinessProfile) {
        this.networkBusinessProfile = networkBusinessProfile;
        return this;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class UsageLimits {
    /**
     * <strong>Required.</strong> Three-letter <a
     * href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency code</a>, in lowercase.
     * Must be a <a href="https://stripe.com/docs/currencies">supported currency</a>.
     */
    @SerializedName("currency")
    String currency;

    /**
     * Time at which this SharedPaymentToken expires and can no longer be used to confirm a
     * PaymentIntent.
     */
    @SerializedName("expires_at")
    Long expiresAt;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** <strong>Required.</strong> Max amount that can be captured using this SharedPaymentToken */
    @SerializedName("max_amount")
    Long maxAmount;

    /** The recurring schedule for the shared payment token's amount usage restrictions. */
    @SerializedName("recurring")
    Recurring recurring;

    /**
     * The recurring interval at which the shared payment token's amount usage restrictions reset.
     */
    @SerializedName("recurring_interval")
    RecurringInterval recurringInterval;

    private UsageLimits(
        String currency,
        Long expiresAt,
        Map<String, Object> extraParams,
        Long maxAmount,
        Recurring recurring,
        RecurringInterval recurringInterval) {
      this.currency = currency;
      this.expiresAt = expiresAt;
      this.extraParams = extraParams;
      this.maxAmount = maxAmount;
      this.recurring = recurring;
      this.recurringInterval = recurringInterval;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private String currency;

      private Long expiresAt;

      private Map<String, Object> extraParams;

      private Long maxAmount;

      private Recurring recurring;

      private RecurringInterval recurringInterval;

      /** Finalize and obtain parameter instance from this builder. */
      public IssuedTokenCreateParams.UsageLimits build() {
        return new IssuedTokenCreateParams.UsageLimits(
            this.currency,
            this.expiresAt,
            this.extraParams,
            this.maxAmount,
            this.recurring,
            this.recurringInterval);
      }

      /**
       * <strong>Required.</strong> Three-letter <a
       * href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency code</a>, in
       * lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported currency</a>.
       */
      public Builder setCurrency(String currency) {
        this.currency = currency;
        return this;
      }

      /**
       * Time at which this SharedPaymentToken expires and can no longer be used to confirm a
       * PaymentIntent.
       */
      public Builder setExpiresAt(Long expiresAt) {
        this.expiresAt = expiresAt;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * IssuedTokenCreateParams.UsageLimits#extraParams} for the field documentation.
       */
      public Builder putExtraParam(String key, Object value) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.put(key, value);
        return this;
      }

      /**
       * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
       * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
       * See {@link IssuedTokenCreateParams.UsageLimits#extraParams} for the field documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /**
       * <strong>Required.</strong> Max amount that can be captured using this SharedPaymentToken
       */
      public Builder setMaxAmount(Long maxAmount) {
        this.maxAmount = maxAmount;
        return this;
      }

      /** The recurring schedule for the shared payment token's amount usage restrictions. */
      public Builder setRecurring(IssuedTokenCreateParams.UsageLimits.Recurring recurring) {
        this.recurring = recurring;
        return this;
      }

      /**
       * The recurring interval at which the shared payment token's amount usage restrictions reset.
       */
      public Builder setRecurringInterval(
          IssuedTokenCreateParams.UsageLimits.RecurringInterval recurringInterval) {
        this.recurringInterval = recurringInterval;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Recurring {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * <strong>Required.</strong> The interval at which the shared payment token's amount usage
       * restrictions reset.
       */
      @SerializedName("interval")
      Interval interval;

      /** The number of intervals between each reset. Defaults to 1. */
      @SerializedName("interval_count")
      Long intervalCount;

      private Recurring(Map<String, Object> extraParams, Interval interval, Long intervalCount) {
        this.extraParams = extraParams;
        this.interval = interval;
        this.intervalCount = intervalCount;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private Interval interval;

        private Long intervalCount;

        /** Finalize and obtain parameter instance from this builder. */
        public IssuedTokenCreateParams.UsageLimits.Recurring build() {
          return new IssuedTokenCreateParams.UsageLimits.Recurring(
              this.extraParams, this.interval, this.intervalCount);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link IssuedTokenCreateParams.UsageLimits.Recurring#extraParams} for the field
         * documentation.
         */
        public Builder putExtraParam(String key, Object value) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.put(key, value);
          return this;
        }

        /**
         * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link IssuedTokenCreateParams.UsageLimits.Recurring#extraParams} for the field
         * documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /**
         * <strong>Required.</strong> The interval at which the shared payment token's amount usage
         * restrictions reset.
         */
        public Builder setInterval(
            IssuedTokenCreateParams.UsageLimits.Recurring.Interval interval) {
          this.interval = interval;
          return this;
        }

        /** The number of intervals between each reset. Defaults to 1. */
        public Builder setIntervalCount(Long intervalCount) {
          this.intervalCount = intervalCount;
          return this;
        }
      }

      public enum Interval implements ApiRequestParams.EnumParam {
        @SerializedName("day")
        DAY("day"),

        @SerializedName("hour")
        HOUR("hour"),

        @SerializedName("month")
        MONTH("month"),

        @SerializedName("week")
        WEEK("week"),

        @SerializedName("year")
        YEAR("year");

        @Getter(onMethod_ = {@Override})
        private final String value;

        Interval(String value) {
          this.value = value;
        }
      }
    }

    public enum RecurringInterval implements ApiRequestParams.EnumParam {
      @SerializedName("month")
      MONTH("month"),

      @SerializedName("week")
      WEEK("week"),

      @SerializedName("year")
      YEAR("year");

      @Getter(onMethod_ = {@Override})
      private final String value;

      RecurringInterval(String value) {
        this.value = value;
      }
    }
  }

  public enum SetupFutureUsage implements ApiRequestParams.EnumParam {
    @SerializedName("on_session")
    ON_SESSION("on_session");

    @Getter(onMethod_ = {@Override})
    private final String value;

    SetupFutureUsage(String value) {
      this.value = value;
    }
  }
}
