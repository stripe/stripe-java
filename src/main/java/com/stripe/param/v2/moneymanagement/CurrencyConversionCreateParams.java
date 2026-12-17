// File generated from our OpenAPI spec
package com.stripe.param.v2.moneymanagement;

import com.google.gson.annotations.SerializedName;
import com.stripe.net.ApiRequestParams;
import com.stripe.v2.Amount;
import java.util.HashMap;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class CurrencyConversionCreateParams extends ApiRequestParams {
  /** The type of balance to use for the conversion. Defaults to {@code financial_account}. */
  @SerializedName("balance_type")
  BalanceType balanceType;

  /**
   * Map of extra parameters for custom features not available in this client library. The content
   * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
   * key/value pair is serialized as if the key is a root-level field (serialized) name in this
   * param object. Effectively, this map is flattened to its parent instance.
   */
  @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
  Map<String, Object> extraParams;

  /**
   * The ID of the Financial Account in which the Currency Conversion should be created. Required
   * when {@code balance_type} is {@code financial_account} (the default). Must not be provided when
   * {@code balance_type} is {@code payments}.
   */
  @SerializedName("financial_account")
  String financialAccount;

  /**
   * <strong>Required.</strong> The source currency to debit, optionally including an amount. Either
   * {@code from} or {@code to} must contain a specific amount (but not both).
   */
  @SerializedName("from")
  From from;

  /**
   * The ID of the <a href="https://docs.stripe.com/api/fx_quotes">FX Quote</a> to use to lock the
   * exchange rate.
   */
  @SerializedName("fx_quote")
  String fxQuote;

  /**
   * <strong>Required.</strong> The destination currency to credit, optionally including an amount.
   */
  @SerializedName("to")
  To to;

  private CurrencyConversionCreateParams(
      BalanceType balanceType,
      Map<String, Object> extraParams,
      String financialAccount,
      From from,
      String fxQuote,
      To to) {
    this.balanceType = balanceType;
    this.extraParams = extraParams;
    this.financialAccount = financialAccount;
    this.from = from;
    this.fxQuote = fxQuote;
    this.to = to;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private BalanceType balanceType;

    private Map<String, Object> extraParams;

    private String financialAccount;

    private From from;

    private String fxQuote;

    private To to;

    /** Finalize and obtain parameter instance from this builder. */
    public CurrencyConversionCreateParams build() {
      return new CurrencyConversionCreateParams(
          this.balanceType,
          this.extraParams,
          this.financialAccount,
          this.from,
          this.fxQuote,
          this.to);
    }

    /** The type of balance to use for the conversion. Defaults to {@code financial_account}. */
    public Builder setBalanceType(CurrencyConversionCreateParams.BalanceType balanceType) {
      this.balanceType = balanceType;
      return this;
    }

    /**
     * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
     * call, and subsequent calls add additional key/value pairs to the original map. See {@link
     * CurrencyConversionCreateParams#extraParams} for the field documentation.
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
     * See {@link CurrencyConversionCreateParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /**
     * The ID of the Financial Account in which the Currency Conversion should be created. Required
     * when {@code balance_type} is {@code financial_account} (the default). Must not be provided
     * when {@code balance_type} is {@code payments}.
     */
    public Builder setFinancialAccount(String financialAccount) {
      this.financialAccount = financialAccount;
      return this;
    }

    /**
     * <strong>Required.</strong> The source currency to debit, optionally including an amount.
     * Either {@code from} or {@code to} must contain a specific amount (but not both).
     */
    public Builder setFrom(CurrencyConversionCreateParams.From from) {
      this.from = from;
      return this;
    }

    /**
     * The ID of the <a href="https://docs.stripe.com/api/fx_quotes">FX Quote</a> to use to lock the
     * exchange rate.
     */
    public Builder setFxQuote(String fxQuote) {
      this.fxQuote = fxQuote;
      return this;
    }

    /**
     * <strong>Required.</strong> The destination currency to credit, optionally including an
     * amount.
     */
    public Builder setTo(CurrencyConversionCreateParams.To to) {
      this.to = to;
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class From {
    /** An amount specified for conversion. */
    @SerializedName("amount")
    Amount amount;

    /**
     * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency
     * code</a>, in lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported
     * currency</a>.
     */
    @SerializedName("currency")
    String currency;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    private From(Amount amount, String currency, Map<String, Object> extraParams) {
      this.amount = amount;
      this.currency = currency;
      this.extraParams = extraParams;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Amount amount;

      private String currency;

      private Map<String, Object> extraParams;

      /** Finalize and obtain parameter instance from this builder. */
      public CurrencyConversionCreateParams.From build() {
        return new CurrencyConversionCreateParams.From(
            this.amount, this.currency, this.extraParams);
      }

      /** An amount specified for conversion. */
      public Builder setAmount(Amount amount) {
        this.amount = amount;
        return this;
      }

      /**
       * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency
       * code</a>, in lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported
       * currency</a>.
       */
      public Builder setCurrency(String currency) {
        this.currency = currency;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * CurrencyConversionCreateParams.From#extraParams} for the field documentation.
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
       * See {@link CurrencyConversionCreateParams.From#extraParams} for the field documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class To {
    /** An amount specified for conversion. */
    @SerializedName("amount")
    Amount amount;

    /**
     * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency
     * code</a>, in lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported
     * currency</a>.
     */
    @SerializedName("currency")
    String currency;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    private To(Amount amount, String currency, Map<String, Object> extraParams) {
      this.amount = amount;
      this.currency = currency;
      this.extraParams = extraParams;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Amount amount;

      private String currency;

      private Map<String, Object> extraParams;

      /** Finalize and obtain parameter instance from this builder. */
      public CurrencyConversionCreateParams.To build() {
        return new CurrencyConversionCreateParams.To(this.amount, this.currency, this.extraParams);
      }

      /** An amount specified for conversion. */
      public Builder setAmount(Amount amount) {
        this.amount = amount;
        return this;
      }

      /**
       * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency
       * code</a>, in lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported
       * currency</a>.
       */
      public Builder setCurrency(String currency) {
        this.currency = currency;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * CurrencyConversionCreateParams.To#extraParams} for the field documentation.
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
       * See {@link CurrencyConversionCreateParams.To#extraParams} for the field documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }
    }
  }

  public enum BalanceType implements ApiRequestParams.EnumParam {
    @SerializedName("financial_account")
    FINANCIAL_ACCOUNT("financial_account"),

    @SerializedName("payments")
    PAYMENTS("payments");

    @Getter(onMethod_ = {@Override})
    private final String value;

    BalanceType(String value) {
      this.value = value;
    }
  }
}
