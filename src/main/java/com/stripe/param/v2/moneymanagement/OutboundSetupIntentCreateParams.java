// File generated from our OpenAPI spec
package com.stripe.param.v2.moneymanagement;

import com.google.gson.annotations.SerializedName;
import com.stripe.net.ApiRequestParams;
import java.util.HashMap;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class OutboundSetupIntentCreateParams extends ApiRequestParams {
  /**
   * Map of extra parameters for custom features not available in this client library. The content
   * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
   * key/value pair is serialized as if the key is a root-level field (serialized) name in this
   * param object. Effectively, this map is flattened to its parent instance.
   */
  @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
  Map<String, Object> extraParams;

  /** An existing resource to use as the source for setting up outbound credentials. */
  @SerializedName("from_resource")
  FromResource fromResource;

  /**
   * If provided, the existing payout method resource to link to this setup intent. Any
   * payout_method_data provided is used to update information on this linked payout method
   * resource.
   */
  @SerializedName("payout_method")
  String payoutMethod;

  /**
   * If no payout_method provided, used to create the underlying credential that is set up for
   * outbound money movement. If a payout_method provided, used to update data on the credential
   * linked to this setup intent.
   */
  @SerializedName("payout_method_data")
  PayoutMethodData payoutMethodData;

  /**
   * Specify which type of outbound money movement this credential should be set up for (payment |
   * transfer). If not provided, defaults to payment.
   */
  @SerializedName("usage_intent")
  UsageIntent usageIntent;

  private OutboundSetupIntentCreateParams(
      Map<String, Object> extraParams,
      FromResource fromResource,
      String payoutMethod,
      PayoutMethodData payoutMethodData,
      UsageIntent usageIntent) {
    this.extraParams = extraParams;
    this.fromResource = fromResource;
    this.payoutMethod = payoutMethod;
    this.payoutMethodData = payoutMethodData;
    this.usageIntent = usageIntent;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private Map<String, Object> extraParams;

    private FromResource fromResource;

    private String payoutMethod;

    private PayoutMethodData payoutMethodData;

    private UsageIntent usageIntent;

    /** Finalize and obtain parameter instance from this builder. */
    public OutboundSetupIntentCreateParams build() {
      return new OutboundSetupIntentCreateParams(
          this.extraParams,
          this.fromResource,
          this.payoutMethod,
          this.payoutMethodData,
          this.usageIntent);
    }

    /**
     * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
     * call, and subsequent calls add additional key/value pairs to the original map. See {@link
     * OutboundSetupIntentCreateParams#extraParams} for the field documentation.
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
     * See {@link OutboundSetupIntentCreateParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /** An existing resource to use as the source for setting up outbound credentials. */
    public Builder setFromResource(OutboundSetupIntentCreateParams.FromResource fromResource) {
      this.fromResource = fromResource;
      return this;
    }

    /**
     * If provided, the existing payout method resource to link to this setup intent. Any
     * payout_method_data provided is used to update information on this linked payout method
     * resource.
     */
    public Builder setPayoutMethod(String payoutMethod) {
      this.payoutMethod = payoutMethod;
      return this;
    }

    /**
     * If no payout_method provided, used to create the underlying credential that is set up for
     * outbound money movement. If a payout_method provided, used to update data on the credential
     * linked to this setup intent.
     */
    public Builder setPayoutMethodData(
        OutboundSetupIntentCreateParams.PayoutMethodData payoutMethodData) {
      this.payoutMethodData = payoutMethodData;
      return this;
    }

    /**
     * Specify which type of outbound money movement this credential should be set up for (payment |
     * transfer). If not provided, defaults to payment.
     */
    public Builder setUsageIntent(OutboundSetupIntentCreateParams.UsageIntent usageIntent) {
      this.usageIntent = usageIntent;
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class FromResource {
    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** <strong>Required.</strong> The identifier of the source resource. */
    @SerializedName("id")
    String id;

    /** <strong>Required.</strong> The type of the source resource. */
    @SerializedName("type")
    Type type;

    private FromResource(Map<String, Object> extraParams, String id, Type type) {
      this.extraParams = extraParams;
      this.id = id;
      this.type = type;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Map<String, Object> extraParams;

      private String id;

      private Type type;

      /** Finalize and obtain parameter instance from this builder. */
      public OutboundSetupIntentCreateParams.FromResource build() {
        return new OutboundSetupIntentCreateParams.FromResource(
            this.extraParams, this.id, this.type);
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * OutboundSetupIntentCreateParams.FromResource#extraParams} for the field documentation.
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
       * See {@link OutboundSetupIntentCreateParams.FromResource#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** <strong>Required.</strong> The identifier of the source resource. */
      public Builder setId(String id) {
        this.id = id;
        return this;
      }

      /** <strong>Required.</strong> The type of the source resource. */
      public Builder setType(OutboundSetupIntentCreateParams.FromResource.Type type) {
        this.type = type;
        return this;
      }
    }

    public enum Type implements ApiRequestParams.EnumParam {
      @SerializedName("payment_method")
      PAYMENT_METHOD("payment_method");

      @Getter(onMethod_ = {@Override})
      private final String value;

      Type(String value) {
        this.value = value;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class PayoutMethodData {
    /** The type specific details of the Apple Pay payout method. */
    @SerializedName("apple_pay")
    ApplePay applePay;

    /** The type specific details of the bank account payout method. */
    @SerializedName("bank_account")
    BankAccount bankAccount;

    /** The type specific details of the card payout method. */
    @SerializedName("card")
    Card card;

    /** The type specific details of the check send payout method. */
    @SerializedName("check_send")
    CheckSend checkSend;

    /** The type specific details of the crypto wallet payout method. */
    @SerializedName("crypto_wallet")
    CryptoWallet cryptoWallet;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** The type specific details of the PIX payout method. */
    @SerializedName("pix")
    Pix pix;

    /** <strong>Required.</strong> Open Enum. The type of payout method to be created. */
    @SerializedName("type")
    Type type;

    private PayoutMethodData(
        ApplePay applePay,
        BankAccount bankAccount,
        Card card,
        CheckSend checkSend,
        CryptoWallet cryptoWallet,
        Map<String, Object> extraParams,
        Pix pix,
        Type type) {
      this.applePay = applePay;
      this.bankAccount = bankAccount;
      this.card = card;
      this.checkSend = checkSend;
      this.cryptoWallet = cryptoWallet;
      this.extraParams = extraParams;
      this.pix = pix;
      this.type = type;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private ApplePay applePay;

      private BankAccount bankAccount;

      private Card card;

      private CheckSend checkSend;

      private CryptoWallet cryptoWallet;

      private Map<String, Object> extraParams;

      private Pix pix;

      private Type type;

      /** Finalize and obtain parameter instance from this builder. */
      public OutboundSetupIntentCreateParams.PayoutMethodData build() {
        return new OutboundSetupIntentCreateParams.PayoutMethodData(
            this.applePay,
            this.bankAccount,
            this.card,
            this.checkSend,
            this.cryptoWallet,
            this.extraParams,
            this.pix,
            this.type);
      }

      /** The type specific details of the Apple Pay payout method. */
      public Builder setApplePay(
          OutboundSetupIntentCreateParams.PayoutMethodData.ApplePay applePay) {
        this.applePay = applePay;
        return this;
      }

      /** The type specific details of the bank account payout method. */
      public Builder setBankAccount(
          OutboundSetupIntentCreateParams.PayoutMethodData.BankAccount bankAccount) {
        this.bankAccount = bankAccount;
        return this;
      }

      /** The type specific details of the card payout method. */
      public Builder setCard(OutboundSetupIntentCreateParams.PayoutMethodData.Card card) {
        this.card = card;
        return this;
      }

      /** The type specific details of the check send payout method. */
      public Builder setCheckSend(
          OutboundSetupIntentCreateParams.PayoutMethodData.CheckSend checkSend) {
        this.checkSend = checkSend;
        return this;
      }

      /** The type specific details of the crypto wallet payout method. */
      public Builder setCryptoWallet(
          OutboundSetupIntentCreateParams.PayoutMethodData.CryptoWallet cryptoWallet) {
        this.cryptoWallet = cryptoWallet;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * OutboundSetupIntentCreateParams.PayoutMethodData#extraParams} for the field documentation.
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
       * See {@link OutboundSetupIntentCreateParams.PayoutMethodData#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** The type specific details of the PIX payout method. */
      public Builder setPix(OutboundSetupIntentCreateParams.PayoutMethodData.Pix pix) {
        this.pix = pix;
        return this;
      }

      /** <strong>Required.</strong> Open Enum. The type of payout method to be created. */
      public Builder setType(OutboundSetupIntentCreateParams.PayoutMethodData.Type type) {
        this.type = type;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class ApplePay {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * The paymentData property of the Apple-provided PKPaymentToken (or ApplePayPaymentToken, for
       * Apple Pay on the Web) as a UTF-8 encoded serialization of a JSON dictionary.
       */
      @SerializedName("pk_token")
      String pkToken;

      /**
       * <strong>Required.</strong> The paymentMethod.displayName property of the Apple-provided
       * PKPaymentToken (or ApplePayPaymentToken, for Apple Pay on the Web), e.g. &quot;Visa
       * 1234&quot;.
       */
      @SerializedName("pk_token_display_name")
      String pkTokenDisplayName;

      private ApplePay(Map<String, Object> extraParams, String pkToken, String pkTokenDisplayName) {
        this.extraParams = extraParams;
        this.pkToken = pkToken;
        this.pkTokenDisplayName = pkTokenDisplayName;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private String pkToken;

        private String pkTokenDisplayName;

        /** Finalize and obtain parameter instance from this builder. */
        public OutboundSetupIntentCreateParams.PayoutMethodData.ApplePay build() {
          return new OutboundSetupIntentCreateParams.PayoutMethodData.ApplePay(
              this.extraParams, this.pkToken, this.pkTokenDisplayName);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link OutboundSetupIntentCreateParams.PayoutMethodData.ApplePay#extraParams}
         * for the field documentation.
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
         * map. See {@link OutboundSetupIntentCreateParams.PayoutMethodData.ApplePay#extraParams}
         * for the field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /**
         * The paymentData property of the Apple-provided PKPaymentToken (or ApplePayPaymentToken,
         * for Apple Pay on the Web) as a UTF-8 encoded serialization of a JSON dictionary.
         */
        public Builder setPkToken(String pkToken) {
          this.pkToken = pkToken;
          return this;
        }

        /**
         * <strong>Required.</strong> The paymentMethod.displayName property of the Apple-provided
         * PKPaymentToken (or ApplePayPaymentToken, for Apple Pay on the Web), e.g. &quot;Visa
         * 1234&quot;.
         */
        public Builder setPkTokenDisplayName(String pkTokenDisplayName) {
          this.pkTokenDisplayName = pkTokenDisplayName;
          return this;
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class BankAccount {
      /** <strong>Required.</strong> The account number or IBAN of the bank account. */
      @SerializedName("account_number")
      String accountNumber;

      /**
       * Closed Enum. The type of the bank account. {@code futsu} and {@code toza} are
       * Japan-specific types.
       */
      @SerializedName("bank_account_type")
      BankAccountType bankAccountType;

      /** The branch number of the bank account, if present. */
      @SerializedName("branch_number")
      String branchNumber;

      /** <strong>Required.</strong> The country code of the bank account. */
      @SerializedName("country")
      String country;

      /** <strong>Required.</strong> The currency of the bank account. */
      @SerializedName("currency")
      String currency;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** The routing number of the bank account, if present. */
      @SerializedName("routing_number")
      String routingNumber;

      /** The swift code of the bank account, if present. */
      @SerializedName("swift_code")
      String swiftCode;

      private BankAccount(
          String accountNumber,
          BankAccountType bankAccountType,
          String branchNumber,
          String country,
          String currency,
          Map<String, Object> extraParams,
          String routingNumber,
          String swiftCode) {
        this.accountNumber = accountNumber;
        this.bankAccountType = bankAccountType;
        this.branchNumber = branchNumber;
        this.country = country;
        this.currency = currency;
        this.extraParams = extraParams;
        this.routingNumber = routingNumber;
        this.swiftCode = swiftCode;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private String accountNumber;

        private BankAccountType bankAccountType;

        private String branchNumber;

        private String country;

        private String currency;

        private Map<String, Object> extraParams;

        private String routingNumber;

        private String swiftCode;

        /** Finalize and obtain parameter instance from this builder. */
        public OutboundSetupIntentCreateParams.PayoutMethodData.BankAccount build() {
          return new OutboundSetupIntentCreateParams.PayoutMethodData.BankAccount(
              this.accountNumber,
              this.bankAccountType,
              this.branchNumber,
              this.country,
              this.currency,
              this.extraParams,
              this.routingNumber,
              this.swiftCode);
        }

        /** <strong>Required.</strong> The account number or IBAN of the bank account. */
        public Builder setAccountNumber(String accountNumber) {
          this.accountNumber = accountNumber;
          return this;
        }

        /**
         * Closed Enum. The type of the bank account. {@code futsu} and {@code toza} are
         * Japan-specific types.
         */
        public Builder setBankAccountType(
            OutboundSetupIntentCreateParams.PayoutMethodData.BankAccount.BankAccountType
                bankAccountType) {
          this.bankAccountType = bankAccountType;
          return this;
        }

        /** The branch number of the bank account, if present. */
        public Builder setBranchNumber(String branchNumber) {
          this.branchNumber = branchNumber;
          return this;
        }

        /** <strong>Required.</strong> The country code of the bank account. */
        public Builder setCountry(String country) {
          this.country = country;
          return this;
        }

        /** <strong>Required.</strong> The currency of the bank account. */
        public Builder setCurrency(String currency) {
          this.currency = currency;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link OutboundSetupIntentCreateParams.PayoutMethodData.BankAccount#extraParams}
         * for the field documentation.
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
         * map. See {@link OutboundSetupIntentCreateParams.PayoutMethodData.BankAccount#extraParams}
         * for the field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** The routing number of the bank account, if present. */
        public Builder setRoutingNumber(String routingNumber) {
          this.routingNumber = routingNumber;
          return this;
        }

        /** The swift code of the bank account, if present. */
        public Builder setSwiftCode(String swiftCode) {
          this.swiftCode = swiftCode;
          return this;
        }
      }

      public enum BankAccountType implements ApiRequestParams.EnumParam {
        @SerializedName("checking")
        CHECKING("checking"),

        @SerializedName("futsu")
        FUTSU("futsu"),

        @SerializedName("savings")
        SAVINGS("savings"),

        @SerializedName("toza")
        TOZA("toza");

        @Getter(onMethod_ = {@Override})
        private final String value;

        BankAccountType(String value) {
          this.value = value;
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Card {
      /** <strong>Required.</strong> The currency of the card. */
      @SerializedName("currency")
      String currency;

      /** <strong>Required.</strong> The expiration month of the card. */
      @SerializedName("exp_month")
      String expMonth;

      /** <strong>Required.</strong> The expiration year of the card. */
      @SerializedName("exp_year")
      String expYear;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** <strong>Required.</strong> The card number. */
      @SerializedName("number")
      String number;

      private Card(
          String currency,
          String expMonth,
          String expYear,
          Map<String, Object> extraParams,
          String number) {
        this.currency = currency;
        this.expMonth = expMonth;
        this.expYear = expYear;
        this.extraParams = extraParams;
        this.number = number;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private String currency;

        private String expMonth;

        private String expYear;

        private Map<String, Object> extraParams;

        private String number;

        /** Finalize and obtain parameter instance from this builder. */
        public OutboundSetupIntentCreateParams.PayoutMethodData.Card build() {
          return new OutboundSetupIntentCreateParams.PayoutMethodData.Card(
              this.currency, this.expMonth, this.expYear, this.extraParams, this.number);
        }

        /** <strong>Required.</strong> The currency of the card. */
        public Builder setCurrency(String currency) {
          this.currency = currency;
          return this;
        }

        /** <strong>Required.</strong> The expiration month of the card. */
        public Builder setExpMonth(String expMonth) {
          this.expMonth = expMonth;
          return this;
        }

        /** <strong>Required.</strong> The expiration year of the card. */
        public Builder setExpYear(String expYear) {
          this.expYear = expYear;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link OutboundSetupIntentCreateParams.PayoutMethodData.Card#extraParams} for
         * the field documentation.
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
         * map. See {@link OutboundSetupIntentCreateParams.PayoutMethodData.Card#extraParams} for
         * the field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** <strong>Required.</strong> The card number. */
        public Builder setNumber(String number) {
          this.number = number;
          return this;
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class CheckSend {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** <strong>Required.</strong> The US mailing address the check is sent to. */
      @SerializedName("mailing_address")
      MailingAddress mailingAddress;

      /** <strong>Required.</strong> The name printed on the check's payee line. */
      @SerializedName("payee_name")
      String payeeName;

      private CheckSend(
          Map<String, Object> extraParams, MailingAddress mailingAddress, String payeeName) {
        this.extraParams = extraParams;
        this.mailingAddress = mailingAddress;
        this.payeeName = payeeName;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private MailingAddress mailingAddress;

        private String payeeName;

        /** Finalize and obtain parameter instance from this builder. */
        public OutboundSetupIntentCreateParams.PayoutMethodData.CheckSend build() {
          return new OutboundSetupIntentCreateParams.PayoutMethodData.CheckSend(
              this.extraParams, this.mailingAddress, this.payeeName);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link OutboundSetupIntentCreateParams.PayoutMethodData.CheckSend#extraParams}
         * for the field documentation.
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
         * map. See {@link OutboundSetupIntentCreateParams.PayoutMethodData.CheckSend#extraParams}
         * for the field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** <strong>Required.</strong> The US mailing address the check is sent to. */
        public Builder setMailingAddress(
            OutboundSetupIntentCreateParams.PayoutMethodData.CheckSend.MailingAddress
                mailingAddress) {
          this.mailingAddress = mailingAddress;
          return this;
        }

        /** <strong>Required.</strong> The name printed on the check's payee line. */
        public Builder setPayeeName(String payeeName) {
          this.payeeName = payeeName;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class MailingAddress {
        /** <strong>Required.</strong> City. */
        @SerializedName("city")
        String city;

        /**
         * <strong>Required.</strong> Two-letter country code (<a
         * href="https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2">ISO 3166-1 alpha-2</a>).
         */
        @SerializedName("country")
        String country;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** <strong>Required.</strong> Address line 1 (e.g., street, PO Box, or company name). */
        @SerializedName("line1")
        String line1;

        /** Address line 2 (e.g., apartment, suite, unit, or building). */
        @SerializedName("line2")
        String line2;

        /** <strong>Required.</strong> ZIP or postal code. */
        @SerializedName("postal_code")
        String postalCode;

        /** <strong>Required.</strong> State. */
        @SerializedName("state")
        String state;

        private MailingAddress(
            String city,
            String country,
            Map<String, Object> extraParams,
            String line1,
            String line2,
            String postalCode,
            String state) {
          this.city = city;
          this.country = country;
          this.extraParams = extraParams;
          this.line1 = line1;
          this.line2 = line2;
          this.postalCode = postalCode;
          this.state = state;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private String city;

          private String country;

          private Map<String, Object> extraParams;

          private String line1;

          private String line2;

          private String postalCode;

          private String state;

          /** Finalize and obtain parameter instance from this builder. */
          public OutboundSetupIntentCreateParams.PayoutMethodData.CheckSend.MailingAddress build() {
            return new OutboundSetupIntentCreateParams.PayoutMethodData.CheckSend.MailingAddress(
                this.city,
                this.country,
                this.extraParams,
                this.line1,
                this.line2,
                this.postalCode,
                this.state);
          }

          /** <strong>Required.</strong> City. */
          public Builder setCity(String city) {
            this.city = city;
            return this;
          }

          /**
           * <strong>Required.</strong> Two-letter country code (<a
           * href="https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2">ISO 3166-1 alpha-2</a>).
           */
          public Builder setCountry(String country) {
            this.country = country;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * OutboundSetupIntentCreateParams.PayoutMethodData.CheckSend.MailingAddress#extraParams}
           * for the field documentation.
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
           * map. See {@link
           * OutboundSetupIntentCreateParams.PayoutMethodData.CheckSend.MailingAddress#extraParams}
           * for the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** <strong>Required.</strong> Address line 1 (e.g., street, PO Box, or company name). */
          public Builder setLine1(String line1) {
            this.line1 = line1;
            return this;
          }

          /** Address line 2 (e.g., apartment, suite, unit, or building). */
          public Builder setLine2(String line2) {
            this.line2 = line2;
            return this;
          }

          /** <strong>Required.</strong> ZIP or postal code. */
          public Builder setPostalCode(String postalCode) {
            this.postalCode = postalCode;
            return this;
          }

          /** <strong>Required.</strong> State. */
          public Builder setState(String state) {
            this.state = state;
            return this;
          }
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class CryptoWallet {
      /** <strong>Required.</strong> Crypto wallet address. */
      @SerializedName("address")
      String address;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * Optional field, required if network supports memos (only &quot;stellar&quot; currently).
       */
      @SerializedName("memo")
      String memo;

      /**
       * <strong>Required.</strong> Which rail we should use to make an Outbound money movement to
       * this wallet.
       */
      @SerializedName("network")
      Network network;

      private CryptoWallet(
          String address, Map<String, Object> extraParams, String memo, Network network) {
        this.address = address;
        this.extraParams = extraParams;
        this.memo = memo;
        this.network = network;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private String address;

        private Map<String, Object> extraParams;

        private String memo;

        private Network network;

        /** Finalize and obtain parameter instance from this builder. */
        public OutboundSetupIntentCreateParams.PayoutMethodData.CryptoWallet build() {
          return new OutboundSetupIntentCreateParams.PayoutMethodData.CryptoWallet(
              this.address, this.extraParams, this.memo, this.network);
        }

        /** <strong>Required.</strong> Crypto wallet address. */
        public Builder setAddress(String address) {
          this.address = address;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link
         * OutboundSetupIntentCreateParams.PayoutMethodData.CryptoWallet#extraParams} for the field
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
         * map. See {@link
         * OutboundSetupIntentCreateParams.PayoutMethodData.CryptoWallet#extraParams} for the field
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
         * Optional field, required if network supports memos (only &quot;stellar&quot; currently).
         */
        public Builder setMemo(String memo) {
          this.memo = memo;
          return this;
        }

        /**
         * <strong>Required.</strong> Which rail we should use to make an Outbound money movement to
         * this wallet.
         */
        public Builder setNetwork(
            OutboundSetupIntentCreateParams.PayoutMethodData.CryptoWallet.Network network) {
          this.network = network;
          return this;
        }
      }

      public enum Network implements ApiRequestParams.EnumParam {
        @SerializedName("arbitrum")
        ARBITRUM("arbitrum"),

        @SerializedName("avalanche_c_chain")
        AVALANCHE_C_CHAIN("avalanche_c_chain"),

        @SerializedName("base")
        BASE("base"),

        @SerializedName("ethereum")
        ETHEREUM("ethereum"),

        @SerializedName("optimism")
        OPTIMISM("optimism"),

        @SerializedName("polygon")
        POLYGON("polygon"),

        @SerializedName("solana")
        SOLANA("solana"),

        @SerializedName("stellar")
        STELLAR("stellar"),

        @SerializedName("tempo")
        TEMPO("tempo");

        @Getter(onMethod_ = {@Override})
        private final String value;

        Network(String value) {
          this.value = value;
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Pix {
      /**
       * A static PIX QR code payload generated by the destination bank. Exactly one of pix_key or
       * br_code must be set.
       */
      @SerializedName("br_code")
      String brCode;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * The PIX key for the destination. May be a phone number, email address, CPF, CNPJ, or random
       * key. Exactly one of pix_key or br_code must be set.
       */
      @SerializedName("pix_key")
      String pixKey;

      private Pix(String brCode, Map<String, Object> extraParams, String pixKey) {
        this.brCode = brCode;
        this.extraParams = extraParams;
        this.pixKey = pixKey;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private String brCode;

        private Map<String, Object> extraParams;

        private String pixKey;

        /** Finalize and obtain parameter instance from this builder. */
        public OutboundSetupIntentCreateParams.PayoutMethodData.Pix build() {
          return new OutboundSetupIntentCreateParams.PayoutMethodData.Pix(
              this.brCode, this.extraParams, this.pixKey);
        }

        /**
         * A static PIX QR code payload generated by the destination bank. Exactly one of pix_key or
         * br_code must be set.
         */
        public Builder setBrCode(String brCode) {
          this.brCode = brCode;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link OutboundSetupIntentCreateParams.PayoutMethodData.Pix#extraParams} for the
         * field documentation.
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
         * map. See {@link OutboundSetupIntentCreateParams.PayoutMethodData.Pix#extraParams} for the
         * field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /**
         * The PIX key for the destination. May be a phone number, email address, CPF, CNPJ, or
         * random key. Exactly one of pix_key or br_code must be set.
         */
        public Builder setPixKey(String pixKey) {
          this.pixKey = pixKey;
          return this;
        }
      }
    }

    public enum Type implements ApiRequestParams.EnumParam {
      @SerializedName("apple_pay")
      APPLE_PAY("apple_pay"),

      @SerializedName("bank_account")
      BANK_ACCOUNT("bank_account"),

      @SerializedName("card")
      CARD("card"),

      @SerializedName("check_send")
      CHECK_SEND("check_send"),

      @SerializedName("crypto_wallet")
      CRYPTO_WALLET("crypto_wallet"),

      @SerializedName("network_business_profile_wallet")
      NETWORK_BUSINESS_PROFILE_WALLET("network_business_profile_wallet"),

      @SerializedName("pix")
      PIX("pix");

      @Getter(onMethod_ = {@Override})
      private final String value;

      Type(String value) {
        this.value = value;
      }
    }
  }

  public enum UsageIntent implements ApiRequestParams.EnumParam {
    @SerializedName("payment")
    PAYMENT("payment"),

    @SerializedName("transfer")
    TRANSFER("transfer");

    @Getter(onMethod_ = {@Override})
    private final String value;

    UsageIntent(String value) {
      this.value = value;
    }
  }
}
