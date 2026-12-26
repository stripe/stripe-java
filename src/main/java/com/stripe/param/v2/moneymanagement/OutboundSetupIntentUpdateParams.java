// File generated from our OpenAPI spec
package com.stripe.param.v2.moneymanagement;

import com.google.gson.annotations.SerializedName;
import com.stripe.net.ApiRequestParams;
import com.stripe.param.common.EmptyParam;
import java.util.HashMap;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class OutboundSetupIntentUpdateParams extends ApiRequestParams {
  /**
   * Map of extra parameters for custom features not available in this client library. The content
   * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
   * key/value pair is serialized as if the key is a root-level field (serialized) name in this
   * param object. Effectively, this map is flattened to its parent instance.
   */
  @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
  Map<String, Object> extraParams;

  /** If provided, the existing payout method resource to link to this outbound setup intent. */
  @SerializedName("payout_method")
  Object payoutMethod;

  /**
   * If no payout_method provided, used to create the underlying credential that is set up for
   * outbound money movement. If a payout_method provided, used to update data on the credential
   * linked to this setup intent. Only card expiry (exp_month, exp_year) can be updated in the case
   * where payout_method is provided.
   */
  @SerializedName("payout_method_data")
  PayoutMethodData payoutMethodData;

  private OutboundSetupIntentUpdateParams(
      Map<String, Object> extraParams, Object payoutMethod, PayoutMethodData payoutMethodData) {
    this.extraParams = extraParams;
    this.payoutMethod = payoutMethod;
    this.payoutMethodData = payoutMethodData;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private Map<String, Object> extraParams;

    private Object payoutMethod;

    private PayoutMethodData payoutMethodData;

    /** Finalize and obtain parameter instance from this builder. */
    public OutboundSetupIntentUpdateParams build() {
      return new OutboundSetupIntentUpdateParams(
          this.extraParams, this.payoutMethod, this.payoutMethodData);
    }

    /**
     * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
     * call, and subsequent calls add additional key/value pairs to the original map. See {@link
     * OutboundSetupIntentUpdateParams#extraParams} for the field documentation.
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
     * See {@link OutboundSetupIntentUpdateParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /** If provided, the existing payout method resource to link to this outbound setup intent. */
    public Builder setPayoutMethod(String payoutMethod) {
      this.payoutMethod = payoutMethod;
      return this;
    }

    /** If provided, the existing payout method resource to link to this outbound setup intent. */
    public Builder setPayoutMethod(EmptyParam payoutMethod) {
      this.payoutMethod = payoutMethod;
      return this;
    }

    /**
     * If no payout_method provided, used to create the underlying credential that is set up for
     * outbound money movement. If a payout_method provided, used to update data on the credential
     * linked to this setup intent. Only card expiry (exp_month, exp_year) can be updated in the
     * case where payout_method is provided.
     */
    public Builder setPayoutMethodData(
        OutboundSetupIntentUpdateParams.PayoutMethodData payoutMethodData) {
      this.payoutMethodData = payoutMethodData;
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class PayoutMethodData {
    /** The type specific details of the bank account payout method. */
    @SerializedName("bank_account")
    BankAccount bankAccount;

    /** The type specific details of the card payout method. */
    @SerializedName("card")
    Card card;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** <strong>Required.</strong> Open Enum. The type of payout method to be created/updated. */
    @SerializedName("type")
    Type type;

    private PayoutMethodData(
        BankAccount bankAccount, Card card, Map<String, Object> extraParams, Type type) {
      this.bankAccount = bankAccount;
      this.card = card;
      this.extraParams = extraParams;
      this.type = type;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private BankAccount bankAccount;

      private Card card;

      private Map<String, Object> extraParams;

      private Type type;

      /** Finalize and obtain parameter instance from this builder. */
      public OutboundSetupIntentUpdateParams.PayoutMethodData build() {
        return new OutboundSetupIntentUpdateParams.PayoutMethodData(
            this.bankAccount, this.card, this.extraParams, this.type);
      }

      /** The type specific details of the bank account payout method. */
      public Builder setBankAccount(
          OutboundSetupIntentUpdateParams.PayoutMethodData.BankAccount bankAccount) {
        this.bankAccount = bankAccount;
        return this;
      }

      /** The type specific details of the card payout method. */
      public Builder setCard(OutboundSetupIntentUpdateParams.PayoutMethodData.Card card) {
        this.card = card;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * OutboundSetupIntentUpdateParams.PayoutMethodData#extraParams} for the field documentation.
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
       * See {@link OutboundSetupIntentUpdateParams.PayoutMethodData#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** <strong>Required.</strong> Open Enum. The type of payout method to be created/updated. */
      public Builder setType(OutboundSetupIntentUpdateParams.PayoutMethodData.Type type) {
        this.type = type;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class BankAccount {
      /** <strong>Required.</strong> The account number or IBAN of the bank account. */
      @SerializedName("account_number")
      Object accountNumber;

      /**
       * Closed Enum. The type of the bank account. {@code futsu} and {@code toza} are
       * Japan-specific types.
       */
      @SerializedName("bank_account_type")
      BankAccountType bankAccountType;

      /** The branch number of the bank account, if present. */
      @SerializedName("branch_number")
      Object branchNumber;

      /** <strong>Required.</strong> The country code of the bank account. */
      @SerializedName("country")
      Object country;

      /** <strong>Required.</strong> The currency of the bank account. */
      @SerializedName("currency")
      Object currency;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** The SWIFT code of the intermediary bank, if present. */
      @SerializedName("intermediary_swift_code")
      Object intermediarySwiftCode;

      /** The routing number of the bank account, if present. */
      @SerializedName("routing_number")
      Object routingNumber;

      /** The swift code of the bank account, if present. */
      @SerializedName("swift_code")
      Object swiftCode;

      private BankAccount(
          Object accountNumber,
          BankAccountType bankAccountType,
          Object branchNumber,
          Object country,
          Object currency,
          Map<String, Object> extraParams,
          Object intermediarySwiftCode,
          Object routingNumber,
          Object swiftCode) {
        this.accountNumber = accountNumber;
        this.bankAccountType = bankAccountType;
        this.branchNumber = branchNumber;
        this.country = country;
        this.currency = currency;
        this.extraParams = extraParams;
        this.intermediarySwiftCode = intermediarySwiftCode;
        this.routingNumber = routingNumber;
        this.swiftCode = swiftCode;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Object accountNumber;

        private BankAccountType bankAccountType;

        private Object branchNumber;

        private Object country;

        private Object currency;

        private Map<String, Object> extraParams;

        private Object intermediarySwiftCode;

        private Object routingNumber;

        private Object swiftCode;

        /** Finalize and obtain parameter instance from this builder. */
        public OutboundSetupIntentUpdateParams.PayoutMethodData.BankAccount build() {
          return new OutboundSetupIntentUpdateParams.PayoutMethodData.BankAccount(
              this.accountNumber,
              this.bankAccountType,
              this.branchNumber,
              this.country,
              this.currency,
              this.extraParams,
              this.intermediarySwiftCode,
              this.routingNumber,
              this.swiftCode);
        }

        /** <strong>Required.</strong> The account number or IBAN of the bank account. */
        public Builder setAccountNumber(String accountNumber) {
          this.accountNumber = accountNumber;
          return this;
        }

        /** <strong>Required.</strong> The account number or IBAN of the bank account. */
        public Builder setAccountNumber(EmptyParam accountNumber) {
          this.accountNumber = accountNumber;
          return this;
        }

        /**
         * Closed Enum. The type of the bank account. {@code futsu} and {@code toza} are
         * Japan-specific types.
         */
        public Builder setBankAccountType(
            OutboundSetupIntentUpdateParams.PayoutMethodData.BankAccount.BankAccountType
                bankAccountType) {
          this.bankAccountType = bankAccountType;
          return this;
        }

        /** The branch number of the bank account, if present. */
        public Builder setBranchNumber(String branchNumber) {
          this.branchNumber = branchNumber;
          return this;
        }

        /** The branch number of the bank account, if present. */
        public Builder setBranchNumber(EmptyParam branchNumber) {
          this.branchNumber = branchNumber;
          return this;
        }

        /** <strong>Required.</strong> The country code of the bank account. */
        public Builder setCountry(String country) {
          this.country = country;
          return this;
        }

        /** <strong>Required.</strong> The country code of the bank account. */
        public Builder setCountry(EmptyParam country) {
          this.country = country;
          return this;
        }

        /** <strong>Required.</strong> The currency of the bank account. */
        public Builder setCurrency(String currency) {
          this.currency = currency;
          return this;
        }

        /** <strong>Required.</strong> The currency of the bank account. */
        public Builder setCurrency(EmptyParam currency) {
          this.currency = currency;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link OutboundSetupIntentUpdateParams.PayoutMethodData.BankAccount#extraParams}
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
         * map. See {@link OutboundSetupIntentUpdateParams.PayoutMethodData.BankAccount#extraParams}
         * for the field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** The SWIFT code of the intermediary bank, if present. */
        public Builder setIntermediarySwiftCode(String intermediarySwiftCode) {
          this.intermediarySwiftCode = intermediarySwiftCode;
          return this;
        }

        /** The SWIFT code of the intermediary bank, if present. */
        public Builder setIntermediarySwiftCode(EmptyParam intermediarySwiftCode) {
          this.intermediarySwiftCode = intermediarySwiftCode;
          return this;
        }

        /** The routing number of the bank account, if present. */
        public Builder setRoutingNumber(String routingNumber) {
          this.routingNumber = routingNumber;
          return this;
        }

        /** The routing number of the bank account, if present. */
        public Builder setRoutingNumber(EmptyParam routingNumber) {
          this.routingNumber = routingNumber;
          return this;
        }

        /** The swift code of the bank account, if present. */
        public Builder setSwiftCode(String swiftCode) {
          this.swiftCode = swiftCode;
          return this;
        }

        /** The swift code of the bank account, if present. */
        public Builder setSwiftCode(EmptyParam swiftCode) {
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
      /** The currency of the card. */
      @SerializedName("currency")
      Object currency;

      /** The expiration month of the card. */
      @SerializedName("exp_month")
      Object expMonth;

      /** The expiration year of the card. */
      @SerializedName("exp_year")
      Object expYear;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * The card number. This can only be passed when creating a new credential on an outbound
       * setup intent in the requires_payout_method state.
       */
      @SerializedName("number")
      Object number;

      private Card(
          Object currency,
          Object expMonth,
          Object expYear,
          Map<String, Object> extraParams,
          Object number) {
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
        private Object currency;

        private Object expMonth;

        private Object expYear;

        private Map<String, Object> extraParams;

        private Object number;

        /** Finalize and obtain parameter instance from this builder. */
        public OutboundSetupIntentUpdateParams.PayoutMethodData.Card build() {
          return new OutboundSetupIntentUpdateParams.PayoutMethodData.Card(
              this.currency, this.expMonth, this.expYear, this.extraParams, this.number);
        }

        /** The currency of the card. */
        public Builder setCurrency(String currency) {
          this.currency = currency;
          return this;
        }

        /** The currency of the card. */
        public Builder setCurrency(EmptyParam currency) {
          this.currency = currency;
          return this;
        }

        /** The expiration month of the card. */
        public Builder setExpMonth(String expMonth) {
          this.expMonth = expMonth;
          return this;
        }

        /** The expiration month of the card. */
        public Builder setExpMonth(EmptyParam expMonth) {
          this.expMonth = expMonth;
          return this;
        }

        /** The expiration year of the card. */
        public Builder setExpYear(String expYear) {
          this.expYear = expYear;
          return this;
        }

        /** The expiration year of the card. */
        public Builder setExpYear(EmptyParam expYear) {
          this.expYear = expYear;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link OutboundSetupIntentUpdateParams.PayoutMethodData.Card#extraParams} for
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
         * map. See {@link OutboundSetupIntentUpdateParams.PayoutMethodData.Card#extraParams} for
         * the field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /**
         * The card number. This can only be passed when creating a new credential on an outbound
         * setup intent in the requires_payout_method state.
         */
        public Builder setNumber(String number) {
          this.number = number;
          return this;
        }

        /**
         * The card number. This can only be passed when creating a new credential on an outbound
         * setup intent in the requires_payout_method state.
         */
        public Builder setNumber(EmptyParam number) {
          this.number = number;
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

      @SerializedName("crypto_wallet")
      CRYPTO_WALLET("crypto_wallet");

      @Getter(onMethod_ = {@Override})
      private final String value;

      Type(String value) {
        this.value = value;
      }
    }
  }
}
