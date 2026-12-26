// File generated from our OpenAPI spec
package com.stripe.param.v2.billing;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.stripe.model.StringInt64TypeAdapter;
import com.stripe.net.ApiRequestParams;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class ContractCreateParams extends ApiRequestParams {
  /**
   * The reference time that sets the billing times of the contract's recurring prices. For example,
   * use {@code {type: "config", config: {day_of_month: 1}}} to bill on the first day of each month.
   * If you omit it, each recurring price term bills from its own start time. The anchor applies to
   * all {@code recurring_price} terms of the contract.
   */
  @SerializedName("billing_cycle_anchor")
  BillingCycleAnchor billingCycleAnchor;

  /**
   * Customize how Stripe calculates and collects the contract's invoices. All settings are
   * optional. If you omit {@code collection_method}, Stripe charges the customer's payment method
   * automatically ({@code charge_automatically}). Settings that you omit fall back to the defaults
   * of the customer and your account, where they apply. If you omit {@code tax}, Stripe doesn't
   * calculate tax ({@code off}).
   */
  @SerializedName("billing_settings")
  BillingSettings billingSettings;

  /**
   * <strong>Required.</strong> Your own reference number for the contract, for example {@code
   * C-2026-0001}. It must be unique among your {@code draft} and {@code active} contracts. When a
   * contract ends or is canceled, you can use its number again. Maximum length of 200 characters.
   */
  @SerializedName("contract_number")
  String contractNumber;

  /**
   * <strong>Required.</strong> Three-letter <a
   * href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency code</a>, in lowercase,
   * for example {@code usd}. All prices on the contract must support this currency. You can't
   * change it later.
   */
  @SerializedName("currency")
  String currency;

  /** <strong>Required.</strong> The contract's customer ID, for example {@code cus_123}. */
  @SerializedName("customer")
  String customer;

  /**
   * Map of extra parameters for custom features not available in this client library. The content
   * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
   * key/value pair is serialized as if the key is a root-level field (serialized) name in this
   * param object. Effectively, this map is flattened to its parent instance.
   */
  @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
  Map<String, Object> extraParams;

  /**
   * Extra data to add to the response. The response doesn't contain the contract's terms or billing
   * settings unless you include them. For example, pass {@code include: ["terms"]} to get the
   * terms.
   */
  @SerializedName("include")
  List<ContractCreateParams.Include> include;

  /**
   * Set of <a href="https://stripe.com/docs/api/metadata">key-value pairs</a> that you can attach
   * to an object.
   */
  @SerializedName("metadata")
  Map<String, String> metadata;

  /**
   * The terms of the agreement. Each term is one part of the deal. For example, to bill 50 seats at
   * a monthly price for one year with 20% off the first three months, send two terms: a {@code
   * recurring_price} term with a {@code quantity} of {@code "50"} that ends one year after it
   * starts, and a {@code pricing_override} term of type {@code multiply} with a {@code factor} of
   * {@code "0.8"} that ends three months after it starts. You can add, change, and remove terms
   * later with the Update contract endpoint.
   */
  @SerializedName("terms")
  List<ContractCreateParams.Term> terms;

  private ContractCreateParams(
      BillingCycleAnchor billingCycleAnchor,
      BillingSettings billingSettings,
      String contractNumber,
      String currency,
      String customer,
      Map<String, Object> extraParams,
      List<ContractCreateParams.Include> include,
      Map<String, String> metadata,
      List<ContractCreateParams.Term> terms) {
    this.billingCycleAnchor = billingCycleAnchor;
    this.billingSettings = billingSettings;
    this.contractNumber = contractNumber;
    this.currency = currency;
    this.customer = customer;
    this.extraParams = extraParams;
    this.include = include;
    this.metadata = metadata;
    this.terms = terms;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private BillingCycleAnchor billingCycleAnchor;

    private BillingSettings billingSettings;

    private String contractNumber;

    private String currency;

    private String customer;

    private Map<String, Object> extraParams;

    private List<ContractCreateParams.Include> include;

    private Map<String, String> metadata;

    private List<ContractCreateParams.Term> terms;

    /** Finalize and obtain parameter instance from this builder. */
    public ContractCreateParams build() {
      return new ContractCreateParams(
          this.billingCycleAnchor,
          this.billingSettings,
          this.contractNumber,
          this.currency,
          this.customer,
          this.extraParams,
          this.include,
          this.metadata,
          this.terms);
    }

    /**
     * The reference time that sets the billing times of the contract's recurring prices. For
     * example, use {@code {type: "config", config: {day_of_month: 1}}} to bill on the first day of
     * each month. If you omit it, each recurring price term bills from its own start time. The
     * anchor applies to all {@code recurring_price} terms of the contract.
     */
    public Builder setBillingCycleAnchor(
        ContractCreateParams.BillingCycleAnchor billingCycleAnchor) {
      this.billingCycleAnchor = billingCycleAnchor;
      return this;
    }

    /**
     * Customize how Stripe calculates and collects the contract's invoices. All settings are
     * optional. If you omit {@code collection_method}, Stripe charges the customer's payment method
     * automatically ({@code charge_automatically}). Settings that you omit fall back to the
     * defaults of the customer and your account, where they apply. If you omit {@code tax}, Stripe
     * doesn't calculate tax ({@code off}).
     */
    public Builder setBillingSettings(ContractCreateParams.BillingSettings billingSettings) {
      this.billingSettings = billingSettings;
      return this;
    }

    /**
     * <strong>Required.</strong> Your own reference number for the contract, for example {@code
     * C-2026-0001}. It must be unique among your {@code draft} and {@code active} contracts. When a
     * contract ends or is canceled, you can use its number again. Maximum length of 200 characters.
     */
    public Builder setContractNumber(String contractNumber) {
      this.contractNumber = contractNumber;
      return this;
    }

    /**
     * <strong>Required.</strong> Three-letter <a
     * href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency code</a>, in lowercase,
     * for example {@code usd}. All prices on the contract must support this currency. You can't
     * change it later.
     */
    public Builder setCurrency(String currency) {
      this.currency = currency;
      return this;
    }

    /** <strong>Required.</strong> The contract's customer ID, for example {@code cus_123}. */
    public Builder setCustomer(String customer) {
      this.customer = customer;
      return this;
    }

    /**
     * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
     * call, and subsequent calls add additional key/value pairs to the original map. See {@link
     * ContractCreateParams#extraParams} for the field documentation.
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
     * See {@link ContractCreateParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /**
     * Add an element to `include` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * ContractCreateParams#include} for the field documentation.
     */
    public Builder addInclude(ContractCreateParams.Include element) {
      if (this.include == null) {
        this.include = new ArrayList<>();
      }
      this.include.add(element);
      return this;
    }

    /**
     * Add all elements to `include` list. A list is initialized for the first `add/addAll` call,
     * and subsequent calls adds additional elements to the original list. See {@link
     * ContractCreateParams#include} for the field documentation.
     */
    public Builder addAllInclude(List<ContractCreateParams.Include> elements) {
      if (this.include == null) {
        this.include = new ArrayList<>();
      }
      this.include.addAll(elements);
      return this;
    }

    /**
     * Add a key/value pair to `metadata` map. A map is initialized for the first `put/putAll` call,
     * and subsequent calls add additional key/value pairs to the original map. See {@link
     * ContractCreateParams#metadata} for the field documentation.
     */
    public Builder putMetadata(String key, String value) {
      if (this.metadata == null) {
        this.metadata = new HashMap<>();
      }
      this.metadata.put(key, value);
      return this;
    }

    /**
     * Add all map key/value pairs to `metadata` map. A map is initialized for the first
     * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
     * See {@link ContractCreateParams#metadata} for the field documentation.
     */
    public Builder putAllMetadata(Map<String, String> map) {
      if (this.metadata == null) {
        this.metadata = new HashMap<>();
      }
      this.metadata.putAll(map);
      return this;
    }

    /**
     * Add an element to `terms` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * ContractCreateParams#terms} for the field documentation.
     */
    public Builder addTerm(ContractCreateParams.Term element) {
      if (this.terms == null) {
        this.terms = new ArrayList<>();
      }
      this.terms.add(element);
      return this;
    }

    /**
     * Add all elements to `terms` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * ContractCreateParams#terms} for the field documentation.
     */
    public Builder addAllTerm(List<ContractCreateParams.Term> elements) {
      if (this.terms == null) {
        this.terms = new ArrayList<>();
      }
      this.terms.addAll(elements);
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class BillingCycleAnchor {
    /**
     * Calendar values for the anchor, for example {@code {day_of_month: 1}} to bill on the first
     * day of each month. Required when {@code type} is {@code config}.
     */
    @SerializedName("config")
    Config config;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /**
     * The exact anchor time. It must be within one billing interval of the contract's start.
     * Required when {@code type} is {@code timestamp}.
     */
    @SerializedName("timestamp")
    Instant timestamp;

    /**
     * <strong>Required.</strong> How you set the anchor: {@code timestamp} for an exact time, or
     * {@code config} for calendar values.
     */
    @SerializedName("type")
    Type type;

    private BillingCycleAnchor(
        Config config, Map<String, Object> extraParams, Instant timestamp, Type type) {
      this.config = config;
      this.extraParams = extraParams;
      this.timestamp = timestamp;
      this.type = type;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Config config;

      private Map<String, Object> extraParams;

      private Instant timestamp;

      private Type type;

      /** Finalize and obtain parameter instance from this builder. */
      public ContractCreateParams.BillingCycleAnchor build() {
        return new ContractCreateParams.BillingCycleAnchor(
            this.config, this.extraParams, this.timestamp, this.type);
      }

      /**
       * Calendar values for the anchor, for example {@code {day_of_month: 1}} to bill on the first
       * day of each month. Required when {@code type} is {@code config}.
       */
      public Builder setConfig(ContractCreateParams.BillingCycleAnchor.Config config) {
        this.config = config;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * ContractCreateParams.BillingCycleAnchor#extraParams} for the field documentation.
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
       * See {@link ContractCreateParams.BillingCycleAnchor#extraParams} for the field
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
       * The exact anchor time. It must be within one billing interval of the contract's start.
       * Required when {@code type} is {@code timestamp}.
       */
      public Builder setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
        return this;
      }

      /**
       * <strong>Required.</strong> How you set the anchor: {@code timestamp} for an exact time, or
       * {@code config} for calendar values.
       */
      public Builder setType(ContractCreateParams.BillingCycleAnchor.Type type) {
        this.type = type;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Config {
      /**
       * <strong>Required.</strong> The day of the month to bill on, from 1 to 31. In months with
       * fewer days, Stripe bills on the last day of the month. For example, {@code 31} bills on
       * February 28 in a non-leap year.
       */
      @SerializedName("day_of_month")
      Long dayOfMonth;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** The hour of the day to bill at, from 0 to 23, in UTC. */
      @SerializedName("hour")
      Long hour;

      /** The minute of the hour to bill at, from 0 to 59. */
      @SerializedName("minute")
      Long minute;

      /**
       * The month of the year to bill on, from 1 (January) to 12 (December). Use this for yearly
       * prices.
       */
      @SerializedName("month_of_year")
      Long monthOfYear;

      /** The second of the minute to bill at, from 0 to 59. */
      @SerializedName("second")
      Long second;

      private Config(
          Long dayOfMonth,
          Map<String, Object> extraParams,
          Long hour,
          Long minute,
          Long monthOfYear,
          Long second) {
        this.dayOfMonth = dayOfMonth;
        this.extraParams = extraParams;
        this.hour = hour;
        this.minute = minute;
        this.monthOfYear = monthOfYear;
        this.second = second;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Long dayOfMonth;

        private Map<String, Object> extraParams;

        private Long hour;

        private Long minute;

        private Long monthOfYear;

        private Long second;

        /** Finalize and obtain parameter instance from this builder. */
        public ContractCreateParams.BillingCycleAnchor.Config build() {
          return new ContractCreateParams.BillingCycleAnchor.Config(
              this.dayOfMonth,
              this.extraParams,
              this.hour,
              this.minute,
              this.monthOfYear,
              this.second);
        }

        /**
         * <strong>Required.</strong> The day of the month to bill on, from 1 to 31. In months with
         * fewer days, Stripe bills on the last day of the month. For example, {@code 31} bills on
         * February 28 in a non-leap year.
         */
        public Builder setDayOfMonth(Long dayOfMonth) {
          this.dayOfMonth = dayOfMonth;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link ContractCreateParams.BillingCycleAnchor.Config#extraParams} for the field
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
         * map. See {@link ContractCreateParams.BillingCycleAnchor.Config#extraParams} for the field
         * documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** The hour of the day to bill at, from 0 to 23, in UTC. */
        public Builder setHour(Long hour) {
          this.hour = hour;
          return this;
        }

        /** The minute of the hour to bill at, from 0 to 59. */
        public Builder setMinute(Long minute) {
          this.minute = minute;
          return this;
        }

        /**
         * The month of the year to bill on, from 1 (January) to 12 (December). Use this for yearly
         * prices.
         */
        public Builder setMonthOfYear(Long monthOfYear) {
          this.monthOfYear = monthOfYear;
          return this;
        }

        /** The second of the minute to bill at, from 0 to 59. */
        public Builder setSecond(Long second) {
          this.second = second;
          return this;
        }
      }
    }

    public enum Type implements ApiRequestParams.EnumParam {
      @SerializedName("config")
      CONFIG("config"),

      @SerializedName("timestamp")
      TIMESTAMP("timestamp");

      @Getter(onMethod_ = {@Override})
      private final String value;

      Type(String value) {
        this.value = value;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class BillingSettings {
    /**
     * How Stripe collects payment. With {@code charge_automatically}, Stripe charges the customer's
     * payment method, so the contract or the customer must have a default payment method. With
     * {@code send_invoice}, Stripe emails the invoice and the customer pays it by the due date.
     * Defaults to {@code charge_automatically}.
     */
    @SerializedName("collection_method")
    CollectionMethod collectionMethod;

    /**
     * The ID of the payment method to charge for the contract's invoices, for example {@code
     * pm_123}. It must belong to the contract's customer. If you omit it, Stripe uses the
     * customer's default payment method.
     */
    @SerializedName("default_payment_method")
    String defaultPaymentMethod;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /**
     * How long the customer has to pay an invoice before it's past due. For example, {@code
     * {interval: "day", interval_count: 30}} gives the customer 30 days. You can set this only when
     * {@code collection_method} is {@code send_invoice}.
     */
    @SerializedName("invoice_time_until_due")
    InvoiceTimeUntilDue invoiceTimeUntilDue;

    /**
     * The ID of a payment method configuration, for example {@code pmc_123}. It controls which
     * payment methods the customer can use to pay invoices.
     */
    @SerializedName("payment_method_configuration")
    String paymentMethodConfiguration;

    /**
     * How Stripe calculates tax on the contract's invoices. For example, use {@code {type:
     * "automatic"}} to let Stripe Tax calculate tax. Defaults to {@code off} when omitted.
     */
    @SerializedName("tax")
    Tax tax;

    private BillingSettings(
        CollectionMethod collectionMethod,
        String defaultPaymentMethod,
        Map<String, Object> extraParams,
        InvoiceTimeUntilDue invoiceTimeUntilDue,
        String paymentMethodConfiguration,
        Tax tax) {
      this.collectionMethod = collectionMethod;
      this.defaultPaymentMethod = defaultPaymentMethod;
      this.extraParams = extraParams;
      this.invoiceTimeUntilDue = invoiceTimeUntilDue;
      this.paymentMethodConfiguration = paymentMethodConfiguration;
      this.tax = tax;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private CollectionMethod collectionMethod;

      private String defaultPaymentMethod;

      private Map<String, Object> extraParams;

      private InvoiceTimeUntilDue invoiceTimeUntilDue;

      private String paymentMethodConfiguration;

      private Tax tax;

      /** Finalize and obtain parameter instance from this builder. */
      public ContractCreateParams.BillingSettings build() {
        return new ContractCreateParams.BillingSettings(
            this.collectionMethod,
            this.defaultPaymentMethod,
            this.extraParams,
            this.invoiceTimeUntilDue,
            this.paymentMethodConfiguration,
            this.tax);
      }

      /**
       * How Stripe collects payment. With {@code charge_automatically}, Stripe charges the
       * customer's payment method, so the contract or the customer must have a default payment
       * method. With {@code send_invoice}, Stripe emails the invoice and the customer pays it by
       * the due date. Defaults to {@code charge_automatically}.
       */
      public Builder setCollectionMethod(
          ContractCreateParams.BillingSettings.CollectionMethod collectionMethod) {
        this.collectionMethod = collectionMethod;
        return this;
      }

      /**
       * The ID of the payment method to charge for the contract's invoices, for example {@code
       * pm_123}. It must belong to the contract's customer. If you omit it, Stripe uses the
       * customer's default payment method.
       */
      public Builder setDefaultPaymentMethod(String defaultPaymentMethod) {
        this.defaultPaymentMethod = defaultPaymentMethod;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * ContractCreateParams.BillingSettings#extraParams} for the field documentation.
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
       * See {@link ContractCreateParams.BillingSettings#extraParams} for the field documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /**
       * How long the customer has to pay an invoice before it's past due. For example, {@code
       * {interval: "day", interval_count: 30}} gives the customer 30 days. You can set this only
       * when {@code collection_method} is {@code send_invoice}.
       */
      public Builder setInvoiceTimeUntilDue(
          ContractCreateParams.BillingSettings.InvoiceTimeUntilDue invoiceTimeUntilDue) {
        this.invoiceTimeUntilDue = invoiceTimeUntilDue;
        return this;
      }

      /**
       * The ID of a payment method configuration, for example {@code pmc_123}. It controls which
       * payment methods the customer can use to pay invoices.
       */
      public Builder setPaymentMethodConfiguration(String paymentMethodConfiguration) {
        this.paymentMethodConfiguration = paymentMethodConfiguration;
        return this;
      }

      /**
       * How Stripe calculates tax on the contract's invoices. For example, use {@code {type:
       * "automatic"}} to let Stripe Tax calculate tax. Defaults to {@code off} when omitted.
       */
      public Builder setTax(ContractCreateParams.BillingSettings.Tax tax) {
        this.tax = tax;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class InvoiceTimeUntilDue {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * <strong>Required.</strong> The unit of time: {@code day}, {@code week}, {@code month}, or
       * {@code year}.
       */
      @SerializedName("interval")
      Interval interval;

      /**
       * <strong>Required.</strong> The number of units. For example, {@code 30} with an {@code
       * interval} of {@code day} is 30 days.
       */
      @SerializedName("interval_count")
      Long intervalCount;

      private InvoiceTimeUntilDue(
          Map<String, Object> extraParams, Interval interval, Long intervalCount) {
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
        public ContractCreateParams.BillingSettings.InvoiceTimeUntilDue build() {
          return new ContractCreateParams.BillingSettings.InvoiceTimeUntilDue(
              this.extraParams, this.interval, this.intervalCount);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link ContractCreateParams.BillingSettings.InvoiceTimeUntilDue#extraParams} for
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
         * map. See {@link ContractCreateParams.BillingSettings.InvoiceTimeUntilDue#extraParams} for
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
         * <strong>Required.</strong> The unit of time: {@code day}, {@code week}, {@code month}, or
         * {@code year}.
         */
        public Builder setInterval(
            ContractCreateParams.BillingSettings.InvoiceTimeUntilDue.Interval interval) {
          this.interval = interval;
          return this;
        }

        /**
         * <strong>Required.</strong> The number of units. For example, {@code 30} with an {@code
         * interval} of {@code day} is 30 days.
         */
        public Builder setIntervalCount(Long intervalCount) {
          this.intervalCount = intervalCount;
          return this;
        }
      }

      public enum Interval implements ApiRequestParams.EnumParam {
        @SerializedName("day")
        DAY("day"),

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

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Tax {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * <strong>Required.</strong> How Stripe calculates tax. Use {@code automatic} to let Stripe
       * Tax calculate tax based on the customer's information.
       */
      @SerializedName("type")
      Type type;

      private Tax(Map<String, Object> extraParams, Type type) {
        this.extraParams = extraParams;
        this.type = type;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private Type type;

        /** Finalize and obtain parameter instance from this builder. */
        public ContractCreateParams.BillingSettings.Tax build() {
          return new ContractCreateParams.BillingSettings.Tax(this.extraParams, this.type);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link ContractCreateParams.BillingSettings.Tax#extraParams} for the field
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
         * map. See {@link ContractCreateParams.BillingSettings.Tax#extraParams} for the field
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
         * <strong>Required.</strong> How Stripe calculates tax. Use {@code automatic} to let Stripe
         * Tax calculate tax based on the customer's information.
         */
        public Builder setType(ContractCreateParams.BillingSettings.Tax.Type type) {
          this.type = type;
          return this;
        }
      }

      public enum Type implements ApiRequestParams.EnumParam {
        @SerializedName("automatic")
        AUTOMATIC("automatic"),

        @SerializedName("off")
        OFF("off");

        @Getter(onMethod_ = {@Override})
        private final String value;

        Type(String value) {
          this.value = value;
        }
      }
    }

    public enum CollectionMethod implements ApiRequestParams.EnumParam {
      @SerializedName("charge_automatically")
      CHARGE_AUTOMATICALLY("charge_automatically"),

      @SerializedName("send_invoice")
      SEND_INVOICE("send_invoice");

      @Getter(onMethod_ = {@Override})
      private final String value;

      CollectionMethod(String value) {
        this.value = value;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class Term {
    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /**
     * Your own unique name for the term, for example {@code platform_fee}. It must be unique among
     * all terms on the contract. You can use it instead of the term ID to refer to the term in
     * later requests, such as in an {@code update_term} action or in pricing override {@code
     * criteria}. You can't change it after you create the term.
     */
    @SerializedName("lookup_key")
    String lookupKey;

    /**
     * Set of <a href="https://stripe.com/docs/api/metadata">key-value pairs</a> that you can attach
     * to an object.
     */
    @SerializedName("metadata")
    Map<String, String> metadata;

    /** Details of the pricing override. Required when {@code type} is {@code pricing_override}. */
    @SerializedName("pricing_override")
    PricingOverride pricingOverride;

    /** Details of the recurring price. Required when {@code type} is {@code recurring_price}. */
    @SerializedName("recurring_price")
    RecurringPrice recurringPrice;

    /** Details of the scheduled fee. Required when {@code type} is {@code scheduled_fee}. */
    @SerializedName("scheduled_fee")
    ScheduledFee scheduledFee;

    /** Required when {@code type} is {@code time_commitment}. */
    @SerializedName("time_commitment")
    TimeCommitment timeCommitment;

    /**
     * <strong>Required.</strong> The kind of term. You must also send the attribute with the same
     * name. For example, if {@code type} is {@code scheduled_fee}, send {@code scheduled_fee}. You
     * can't change it after you create the term.
     */
    @SerializedName("type")
    Type type;

    private Term(
        Map<String, Object> extraParams,
        String lookupKey,
        Map<String, String> metadata,
        PricingOverride pricingOverride,
        RecurringPrice recurringPrice,
        ScheduledFee scheduledFee,
        TimeCommitment timeCommitment,
        Type type) {
      this.extraParams = extraParams;
      this.lookupKey = lookupKey;
      this.metadata = metadata;
      this.pricingOverride = pricingOverride;
      this.recurringPrice = recurringPrice;
      this.scheduledFee = scheduledFee;
      this.timeCommitment = timeCommitment;
      this.type = type;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Map<String, Object> extraParams;

      private String lookupKey;

      private Map<String, String> metadata;

      private PricingOverride pricingOverride;

      private RecurringPrice recurringPrice;

      private ScheduledFee scheduledFee;

      private TimeCommitment timeCommitment;

      private Type type;

      /** Finalize and obtain parameter instance from this builder. */
      public ContractCreateParams.Term build() {
        return new ContractCreateParams.Term(
            this.extraParams,
            this.lookupKey,
            this.metadata,
            this.pricingOverride,
            this.recurringPrice,
            this.scheduledFee,
            this.timeCommitment,
            this.type);
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * ContractCreateParams.Term#extraParams} for the field documentation.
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
       * See {@link ContractCreateParams.Term#extraParams} for the field documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /**
       * Your own unique name for the term, for example {@code platform_fee}. It must be unique
       * among all terms on the contract. You can use it instead of the term ID to refer to the term
       * in later requests, such as in an {@code update_term} action or in pricing override {@code
       * criteria}. You can't change it after you create the term.
       */
      public Builder setLookupKey(String lookupKey) {
        this.lookupKey = lookupKey;
        return this;
      }

      /**
       * Add a key/value pair to `metadata` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * ContractCreateParams.Term#metadata} for the field documentation.
       */
      public Builder putMetadata(String key, String value) {
        if (this.metadata == null) {
          this.metadata = new HashMap<>();
        }
        this.metadata.put(key, value);
        return this;
      }

      /**
       * Add all map key/value pairs to `metadata` map. A map is initialized for the first
       * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
       * See {@link ContractCreateParams.Term#metadata} for the field documentation.
       */
      public Builder putAllMetadata(Map<String, String> map) {
        if (this.metadata == null) {
          this.metadata = new HashMap<>();
        }
        this.metadata.putAll(map);
        return this;
      }

      /**
       * Details of the pricing override. Required when {@code type} is {@code pricing_override}.
       */
      public Builder setPricingOverride(ContractCreateParams.Term.PricingOverride pricingOverride) {
        this.pricingOverride = pricingOverride;
        return this;
      }

      /** Details of the recurring price. Required when {@code type} is {@code recurring_price}. */
      public Builder setRecurringPrice(ContractCreateParams.Term.RecurringPrice recurringPrice) {
        this.recurringPrice = recurringPrice;
        return this;
      }

      /** Details of the scheduled fee. Required when {@code type} is {@code scheduled_fee}. */
      public Builder setScheduledFee(ContractCreateParams.Term.ScheduledFee scheduledFee) {
        this.scheduledFee = scheduledFee;
        return this;
      }

      /** Required when {@code type} is {@code time_commitment}. */
      public Builder setTimeCommitment(ContractCreateParams.Term.TimeCommitment timeCommitment) {
        this.timeCommitment = timeCommitment;
        return this;
      }

      /**
       * <strong>Required.</strong> The kind of term. You must also send the attribute with the same
       * name. For example, if {@code type} is {@code scheduled_fee}, send {@code scheduled_fee}.
       * You can't change it after you create the term.
       */
      public Builder setType(ContractCreateParams.Term.Type type) {
        this.type = type;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class PricingOverride {
      /**
       * Rules that choose which terms the override applies to. For example, {@code [{type:
       * "include", terms: [{type: "lookup_key", lookup_key: "seats"}]}]} applies the override to
       * the term with the lookup key {@code seats} only. If you omit it, the override applies to
       * all {@code recurring_price} and {@code scheduled_fee} terms on the contract. You can't
       * change it after you create the term.
       */
      @SerializedName("criteria")
      List<ContractCreateParams.Term.PricingOverride.Criterion> criteria;

      /**
       * When the override stops changing prices. For example, to give a discount for the first
       * three months, set a timestamp three months after {@code starts_at}. If you omit it, the
       * override is open-ended.
       */
      @SerializedName("ends_at")
      EndsAt endsAt;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * How much to multiply the price by. Required when {@code type} is {@code multiply}. You
       * can't change it after you create the term.
       */
      @SerializedName("multiply")
      Multiply multiply;

      /**
       * The new price. Required when {@code type} is {@code overwrite}. You can't change it after
       * you create the term.
       */
      @SerializedName("overwrite")
      Overwrite overwrite;

      /**
       * Decides which override wins when more than one override applies to the same term at the
       * same time. Lower numbers win, so {@code 1} wins over {@code 50}. Must be from 0 to 100. If
       * you omit it, Stripe treats the override as having the lowest priority: it loses to any
       * override that has a priority. Overrides don't combine: only the winning override changes
       * the price. You can't change it after you create the term.
       */
      @SerializedName("priority")
      Long priority;

      /**
       * <strong>Required.</strong> When the override starts to change prices. Use {@code now} or
       * {@code timestamp}.
       */
      @SerializedName("starts_at")
      StartsAt startsAt;

      /**
       * <strong>Required.</strong> How the override changes the price: {@code multiply} or {@code
       * overwrite}. You must also send the attribute with the same name. You can't change it after
       * you create the term.
       */
      @SerializedName("type")
      Type type;

      private PricingOverride(
          List<ContractCreateParams.Term.PricingOverride.Criterion> criteria,
          EndsAt endsAt,
          Map<String, Object> extraParams,
          Multiply multiply,
          Overwrite overwrite,
          Long priority,
          StartsAt startsAt,
          Type type) {
        this.criteria = criteria;
        this.endsAt = endsAt;
        this.extraParams = extraParams;
        this.multiply = multiply;
        this.overwrite = overwrite;
        this.priority = priority;
        this.startsAt = startsAt;
        this.type = type;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private List<ContractCreateParams.Term.PricingOverride.Criterion> criteria;

        private EndsAt endsAt;

        private Map<String, Object> extraParams;

        private Multiply multiply;

        private Overwrite overwrite;

        private Long priority;

        private StartsAt startsAt;

        private Type type;

        /** Finalize and obtain parameter instance from this builder. */
        public ContractCreateParams.Term.PricingOverride build() {
          return new ContractCreateParams.Term.PricingOverride(
              this.criteria,
              this.endsAt,
              this.extraParams,
              this.multiply,
              this.overwrite,
              this.priority,
              this.startsAt,
              this.type);
        }

        /**
         * Add an element to `criteria` list. A list is initialized for the first `add/addAll` call,
         * and subsequent calls adds additional elements to the original list. See {@link
         * ContractCreateParams.Term.PricingOverride#criteria} for the field documentation.
         */
        public Builder addCriterion(ContractCreateParams.Term.PricingOverride.Criterion element) {
          if (this.criteria == null) {
            this.criteria = new ArrayList<>();
          }
          this.criteria.add(element);
          return this;
        }

        /**
         * Add all elements to `criteria` list. A list is initialized for the first `add/addAll`
         * call, and subsequent calls adds additional elements to the original list. See {@link
         * ContractCreateParams.Term.PricingOverride#criteria} for the field documentation.
         */
        public Builder addAllCriterion(
            List<ContractCreateParams.Term.PricingOverride.Criterion> elements) {
          if (this.criteria == null) {
            this.criteria = new ArrayList<>();
          }
          this.criteria.addAll(elements);
          return this;
        }

        /**
         * When the override stops changing prices. For example, to give a discount for the first
         * three months, set a timestamp three months after {@code starts_at}. If you omit it, the
         * override is open-ended.
         */
        public Builder setEndsAt(ContractCreateParams.Term.PricingOverride.EndsAt endsAt) {
          this.endsAt = endsAt;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link ContractCreateParams.Term.PricingOverride#extraParams} for the field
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
         * map. See {@link ContractCreateParams.Term.PricingOverride#extraParams} for the field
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
         * How much to multiply the price by. Required when {@code type} is {@code multiply}. You
         * can't change it after you create the term.
         */
        public Builder setMultiply(ContractCreateParams.Term.PricingOverride.Multiply multiply) {
          this.multiply = multiply;
          return this;
        }

        /**
         * The new price. Required when {@code type} is {@code overwrite}. You can't change it after
         * you create the term.
         */
        public Builder setOverwrite(ContractCreateParams.Term.PricingOverride.Overwrite overwrite) {
          this.overwrite = overwrite;
          return this;
        }

        /**
         * Decides which override wins when more than one override applies to the same term at the
         * same time. Lower numbers win, so {@code 1} wins over {@code 50}. Must be from 0 to 100.
         * If you omit it, Stripe treats the override as having the lowest priority: it loses to any
         * override that has a priority. Overrides don't combine: only the winning override changes
         * the price. You can't change it after you create the term.
         */
        public Builder setPriority(Long priority) {
          this.priority = priority;
          return this;
        }

        /**
         * <strong>Required.</strong> When the override starts to change prices. Use {@code now} or
         * {@code timestamp}.
         */
        public Builder setStartsAt(ContractCreateParams.Term.PricingOverride.StartsAt startsAt) {
          this.startsAt = startsAt;
          return this;
        }

        /**
         * <strong>Required.</strong> How the override changes the price: {@code multiply} or {@code
         * overwrite}. You must also send the attribute with the same name. You can't change it
         * after you create the term.
         */
        public Builder setType(ContractCreateParams.Term.PricingOverride.Type type) {
          this.type = type;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Criterion {
        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /**
         * The terms that the rule names, by ID or {@code lookup_key}. For example, {@code [{type:
         * "lookup_key", lookup_key: "seats"}]}. Each entry must name a {@code recurring_price} or
         * {@code scheduled_fee} term. A pricing override can't apply to another pricing override.
         * If you omit it, the rule selects all {@code recurring_price} and {@code scheduled_fee}
         * terms.
         */
        @SerializedName("terms")
        List<ContractCreateParams.Term.PricingOverride.Criterion.InnerTerm> terms;

        /**
         * <strong>Required.</strong> Whether the rule selects terms ({@code include}) or removes
         * them from the selection ({@code exclude}).
         */
        @SerializedName("type")
        Type type;

        private Criterion(
            Map<String, Object> extraParams,
            List<ContractCreateParams.Term.PricingOverride.Criterion.InnerTerm> terms,
            Type type) {
          this.extraParams = extraParams;
          this.terms = terms;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private List<ContractCreateParams.Term.PricingOverride.Criterion.InnerTerm> terms;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public ContractCreateParams.Term.PricingOverride.Criterion build() {
            return new ContractCreateParams.Term.PricingOverride.Criterion(
                this.extraParams, this.terms, this.type);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link ContractCreateParams.Term.PricingOverride.Criterion#extraParams} for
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
           * map. See {@link ContractCreateParams.Term.PricingOverride.Criterion#extraParams} for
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
           * Add an element to `terms` list. A list is initialized for the first `add/addAll` call,
           * and subsequent calls adds additional elements to the original list. See {@link
           * ContractCreateParams.Term.PricingOverride.Criterion#terms} for the field documentation.
           */
          public Builder addTerm(
              ContractCreateParams.Term.PricingOverride.Criterion.InnerTerm element) {
            if (this.terms == null) {
              this.terms = new ArrayList<>();
            }
            this.terms.add(element);
            return this;
          }

          /**
           * Add all elements to `terms` list. A list is initialized for the first `add/addAll`
           * call, and subsequent calls adds additional elements to the original list. See {@link
           * ContractCreateParams.Term.PricingOverride.Criterion#terms} for the field documentation.
           */
          public Builder addAllTerm(
              List<ContractCreateParams.Term.PricingOverride.Criterion.InnerTerm> elements) {
            if (this.terms == null) {
              this.terms = new ArrayList<>();
            }
            this.terms.addAll(elements);
            return this;
          }

          /**
           * <strong>Required.</strong> Whether the rule selects terms ({@code include}) or removes
           * them from the selection ({@code exclude}).
           */
          public Builder setType(ContractCreateParams.Term.PricingOverride.Criterion.Type type) {
            this.type = type;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class InnerTerm {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /**
           * The ID of the term, for example {@code ctrm_123}. Required when {@code type} is {@code
           * id}.
           */
          @SerializedName("id")
          String id;

          /**
           * The {@code lookup_key} of the term, for example {@code seats}. Required when {@code
           * type} is {@code lookup_key}.
           */
          @SerializedName("lookup_key")
          String lookupKey;

          /**
           * <strong>Required.</strong> How you identify the term: {@code id} or {@code lookup_key}.
           */
          @SerializedName("type")
          Type type;

          private InnerTerm(
              Map<String, Object> extraParams, String id, String lookupKey, Type type) {
            this.extraParams = extraParams;
            this.id = id;
            this.lookupKey = lookupKey;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private String id;

            private String lookupKey;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractCreateParams.Term.PricingOverride.Criterion.InnerTerm build() {
              return new ContractCreateParams.Term.PricingOverride.Criterion.InnerTerm(
                  this.extraParams, this.id, this.lookupKey, this.type);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractCreateParams.Term.PricingOverride.Criterion.InnerTerm#extraParams} for the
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractCreateParams.Term.PricingOverride.Criterion.InnerTerm#extraParams} for the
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
             * The ID of the term, for example {@code ctrm_123}. Required when {@code type} is
             * {@code id}.
             */
            public Builder setId(String id) {
              this.id = id;
              return this;
            }

            /**
             * The {@code lookup_key} of the term, for example {@code seats}. Required when {@code
             * type} is {@code lookup_key}.
             */
            public Builder setLookupKey(String lookupKey) {
              this.lookupKey = lookupKey;
              return this;
            }

            /**
             * <strong>Required.</strong> How you identify the term: {@code id} or {@code
             * lookup_key}.
             */
            public Builder setType(
                ContractCreateParams.Term.PricingOverride.Criterion.InnerTerm.Type type) {
              this.type = type;
              return this;
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("id")
            ID("id"),

            @SerializedName("lookup_key")
            LOOKUP_KEY("lookup_key");

            @Getter(onMethod_ = {@Override})
            private final String value;

            Type(String value) {
              this.value = value;
            }
          }
        }

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("exclude")
          EXCLUDE("exclude"),

          @SerializedName("include")
          INCLUDE("include");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Type(String value) {
            this.value = value;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class EndsAt {
        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /**
         * The end time. The term stops immediately before this time. Required when {@code type} is
         * {@code timestamp}.
         */
        @SerializedName("timestamp")
        Instant timestamp;

        /**
         * <strong>Required.</strong> How to set the end time. Use {@code timestamp} to end at a
         * specific time, {@code now} to end at the current time, or {@code never} for no end date.
         */
        @SerializedName("type")
        Type type;

        private EndsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
          this.extraParams = extraParams;
          this.timestamp = timestamp;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private Instant timestamp;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public ContractCreateParams.Term.PricingOverride.EndsAt build() {
            return new ContractCreateParams.Term.PricingOverride.EndsAt(
                this.extraParams, this.timestamp, this.type);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link ContractCreateParams.Term.PricingOverride.EndsAt#extraParams} for the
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
           * map. See {@link ContractCreateParams.Term.PricingOverride.EndsAt#extraParams} for the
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
           * The end time. The term stops immediately before this time. Required when {@code type}
           * is {@code timestamp}.
           */
          public Builder setTimestamp(Instant timestamp) {
            this.timestamp = timestamp;
            return this;
          }

          /**
           * <strong>Required.</strong> How to set the end time. Use {@code timestamp} to end at a
           * specific time, {@code now} to end at the current time, or {@code never} for no end
           * date.
           */
          public Builder setType(ContractCreateParams.Term.PricingOverride.EndsAt.Type type) {
            this.type = type;
            return this;
          }
        }

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("never")
          NEVER("never"),

          @SerializedName("now")
          NOW("now"),

          @SerializedName("timestamp")
          TIMESTAMP("timestamp");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Type(String value) {
            this.value = value;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Multiply {
        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /**
         * <strong>Required.</strong> The number to multiply the original price by, as a decimal
         * string. For example, {@code "0.85"} gives 15% off, {@code "1.1"} adds 10%, and {@code
         * "0"} makes the item free. Must not be negative.
         */
        @SerializedName("factor")
        BigDecimal factor;

        private Multiply(Map<String, Object> extraParams, BigDecimal factor) {
          this.extraParams = extraParams;
          this.factor = factor;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private BigDecimal factor;

          /** Finalize and obtain parameter instance from this builder. */
          public ContractCreateParams.Term.PricingOverride.Multiply build() {
            return new ContractCreateParams.Term.PricingOverride.Multiply(
                this.extraParams, this.factor);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link ContractCreateParams.Term.PricingOverride.Multiply#extraParams} for the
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
           * map. See {@link ContractCreateParams.Term.PricingOverride.Multiply#extraParams} for the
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
           * <strong>Required.</strong> The number to multiply the original price by, as a decimal
           * string. For example, {@code "0.85"} gives 15% off, {@code "1.1"} adds 10%, and {@code
           * "0"} makes the item free. Must not be negative.
           */
          public Builder setFactor(BigDecimal factor) {
            this.factor = factor;
            return this;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Overwrite {
        /**
         * How the new price calculates the amount. With {@code per_unit}, each unit costs {@code
         * unit_amount_decimal}. With {@code tiered}, the price depends on the quantity, as set in
         * {@code tiers}.
         */
        @SerializedName("billing_scheme")
        BillingScheme billingScheme;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /**
         * The price tiers, from the lowest quantity to the highest. Leave out {@code up_to} on the
         * last tier.
         */
        @SerializedName("tiers")
        List<ContractCreateParams.Term.PricingOverride.Overwrite.Tier> tiers;

        /**
         * How Stripe uses {@code tiers}: {@code graduated} or {@code volume}. Required when {@code
         * billing_scheme} is {@code tiered}. For more information, see <a
         * href="https://stripe.com/docs/subscriptions/pricing-models/tiered-pricing">tiered
         * pricing</a>.
         */
        @SerializedName("tiers_mode")
        TiersMode tiersMode;

        /**
         * The new price of one unit in the smallest currency unit, as a decimal string. For
         * example, {@code "1500"} in {@code usd} is $15.00 per unit. Must not be negative.
         */
        @SerializedName("unit_amount_decimal")
        BigDecimal unitAmountDecimal;

        private Overwrite(
            BillingScheme billingScheme,
            Map<String, Object> extraParams,
            List<ContractCreateParams.Term.PricingOverride.Overwrite.Tier> tiers,
            TiersMode tiersMode,
            BigDecimal unitAmountDecimal) {
          this.billingScheme = billingScheme;
          this.extraParams = extraParams;
          this.tiers = tiers;
          this.tiersMode = tiersMode;
          this.unitAmountDecimal = unitAmountDecimal;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private BillingScheme billingScheme;

          private Map<String, Object> extraParams;

          private List<ContractCreateParams.Term.PricingOverride.Overwrite.Tier> tiers;

          private TiersMode tiersMode;

          private BigDecimal unitAmountDecimal;

          /** Finalize and obtain parameter instance from this builder. */
          public ContractCreateParams.Term.PricingOverride.Overwrite build() {
            return new ContractCreateParams.Term.PricingOverride.Overwrite(
                this.billingScheme,
                this.extraParams,
                this.tiers,
                this.tiersMode,
                this.unitAmountDecimal);
          }

          /**
           * How the new price calculates the amount. With {@code per_unit}, each unit costs {@code
           * unit_amount_decimal}. With {@code tiered}, the price depends on the quantity, as set in
           * {@code tiers}.
           */
          public Builder setBillingScheme(
              ContractCreateParams.Term.PricingOverride.Overwrite.BillingScheme billingScheme) {
            this.billingScheme = billingScheme;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link ContractCreateParams.Term.PricingOverride.Overwrite#extraParams} for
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
           * map. See {@link ContractCreateParams.Term.PricingOverride.Overwrite#extraParams} for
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
           * Add an element to `tiers` list. A list is initialized for the first `add/addAll` call,
           * and subsequent calls adds additional elements to the original list. See {@link
           * ContractCreateParams.Term.PricingOverride.Overwrite#tiers} for the field documentation.
           */
          public Builder addTier(ContractCreateParams.Term.PricingOverride.Overwrite.Tier element) {
            if (this.tiers == null) {
              this.tiers = new ArrayList<>();
            }
            this.tiers.add(element);
            return this;
          }

          /**
           * Add all elements to `tiers` list. A list is initialized for the first `add/addAll`
           * call, and subsequent calls adds additional elements to the original list. See {@link
           * ContractCreateParams.Term.PricingOverride.Overwrite#tiers} for the field documentation.
           */
          public Builder addAllTier(
              List<ContractCreateParams.Term.PricingOverride.Overwrite.Tier> elements) {
            if (this.tiers == null) {
              this.tiers = new ArrayList<>();
            }
            this.tiers.addAll(elements);
            return this;
          }

          /**
           * How Stripe uses {@code tiers}: {@code graduated} or {@code volume}. Required when
           * {@code billing_scheme} is {@code tiered}. For more information, see <a
           * href="https://stripe.com/docs/subscriptions/pricing-models/tiered-pricing">tiered
           * pricing</a>.
           */
          public Builder setTiersMode(
              ContractCreateParams.Term.PricingOverride.Overwrite.TiersMode tiersMode) {
            this.tiersMode = tiersMode;
            return this;
          }

          /**
           * The new price of one unit in the smallest currency unit, as a decimal string. For
           * example, {@code "1500"} in {@code usd} is $15.00 per unit. Must not be negative.
           */
          public Builder setUnitAmountDecimal(BigDecimal unitAmountDecimal) {
            this.unitAmountDecimal = unitAmountDecimal;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Tier {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /**
           * A fixed amount for the tier in the smallest currency unit, as a decimal string. With
           * {@code graduated}, Stripe adds the flat amount of each tier that the quantity reaches.
           * With {@code volume}, Stripe adds only the flat amount of the selected tier. Must not be
           * negative.
           */
          @SerializedName("flat_amount_decimal")
          BigDecimal flatAmountDecimal;

          /**
           * The price of each unit in this tier in the smallest currency unit, as a decimal string.
           * Must not be negative.
           */
          @SerializedName("unit_amount_decimal")
          BigDecimal unitAmountDecimal;

          /**
           * The largest quantity in this tier, as a positive whole number. The tier includes this
           * quantity. Leave it out on the last tier, which has no upper limit.
           */
          @SerializedName("up_to")
          @JsonAdapter(StringInt64TypeAdapter.class)
          Long upTo;

          private Tier(
              Map<String, Object> extraParams,
              BigDecimal flatAmountDecimal,
              BigDecimal unitAmountDecimal,
              Long upTo) {
            this.extraParams = extraParams;
            this.flatAmountDecimal = flatAmountDecimal;
            this.unitAmountDecimal = unitAmountDecimal;
            this.upTo = upTo;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private BigDecimal flatAmountDecimal;

            private BigDecimal unitAmountDecimal;

            private Long upTo;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractCreateParams.Term.PricingOverride.Overwrite.Tier build() {
              return new ContractCreateParams.Term.PricingOverride.Overwrite.Tier(
                  this.extraParams, this.flatAmountDecimal, this.unitAmountDecimal, this.upTo);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractCreateParams.Term.PricingOverride.Overwrite.Tier#extraParams} for the field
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractCreateParams.Term.PricingOverride.Overwrite.Tier#extraParams} for the field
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
             * A fixed amount for the tier in the smallest currency unit, as a decimal string. With
             * {@code graduated}, Stripe adds the flat amount of each tier that the quantity
             * reaches. With {@code volume}, Stripe adds only the flat amount of the selected tier.
             * Must not be negative.
             */
            public Builder setFlatAmountDecimal(BigDecimal flatAmountDecimal) {
              this.flatAmountDecimal = flatAmountDecimal;
              return this;
            }

            /**
             * The price of each unit in this tier in the smallest currency unit, as a decimal
             * string. Must not be negative.
             */
            public Builder setUnitAmountDecimal(BigDecimal unitAmountDecimal) {
              this.unitAmountDecimal = unitAmountDecimal;
              return this;
            }

            /**
             * The largest quantity in this tier, as a positive whole number. The tier includes this
             * quantity. Leave it out on the last tier, which has no upper limit.
             */
            public Builder setUpTo(Long upTo) {
              this.upTo = upTo;
              return this;
            }
          }
        }

        public enum BillingScheme implements ApiRequestParams.EnumParam {
          @SerializedName("per_unit")
          PER_UNIT("per_unit"),

          @SerializedName("tiered")
          TIERED("tiered");

          @Getter(onMethod_ = {@Override})
          private final String value;

          BillingScheme(String value) {
            this.value = value;
          }
        }

        public enum TiersMode implements ApiRequestParams.EnumParam {
          @SerializedName("graduated")
          GRADUATED("graduated"),

          @SerializedName("volume")
          VOLUME("volume");

          @Getter(onMethod_ = {@Override})
          private final String value;

          TiersMode(String value) {
            this.value = value;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class StartsAt {
        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** The start time. Required when {@code type} is {@code timestamp}. */
        @SerializedName("timestamp")
        Instant timestamp;

        /**
         * <strong>Required.</strong> How to set the start time. Use {@code now} to start at the
         * current time, or {@code timestamp} to start at a specific time.
         */
        @SerializedName("type")
        Type type;

        private StartsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
          this.extraParams = extraParams;
          this.timestamp = timestamp;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private Instant timestamp;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public ContractCreateParams.Term.PricingOverride.StartsAt build() {
            return new ContractCreateParams.Term.PricingOverride.StartsAt(
                this.extraParams, this.timestamp, this.type);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link ContractCreateParams.Term.PricingOverride.StartsAt#extraParams} for the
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
           * map. See {@link ContractCreateParams.Term.PricingOverride.StartsAt#extraParams} for the
           * field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** The start time. Required when {@code type} is {@code timestamp}. */
          public Builder setTimestamp(Instant timestamp) {
            this.timestamp = timestamp;
            return this;
          }

          /**
           * <strong>Required.</strong> How to set the start time. Use {@code now} to start at the
           * current time, or {@code timestamp} to start at a specific time.
           */
          public Builder setType(ContractCreateParams.Term.PricingOverride.StartsAt.Type type) {
            this.type = type;
            return this;
          }
        }

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("now")
          NOW("now"),

          @SerializedName("timestamp")
          TIMESTAMP("timestamp");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Type(String value) {
            this.value = value;
          }
        }
      }

      public enum Type implements ApiRequestParams.EnumParam {
        @SerializedName("multiply")
        MULTIPLY("multiply"),

        @SerializedName("overwrite")
        OVERWRITE("overwrite");

        @Getter(onMethod_ = {@Override})
        private final String value;

        Type(String value) {
          this.value = value;
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class RecurringPrice {
      /**
       * When the term ends. If you omit it, the term is open-ended and continues until you manually
       * end it or cancel the contract.
       */
      @SerializedName("ends_at")
      EndsAt endsAt;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * <strong>Required.</strong> The ID of a recurring price, for example {@code price_123}. The
       * price sets the amount and the billing interval, such as $20 per seat each month. The price
       * must support the contract's currency. You can't change the price after you create the term.
       * To bill a different price, add a new term and end this one.
       */
      @SerializedName("price")
      String price;

      /** The number of units, for example {@code "50"} for 50 seats. Defaults to {@code "1"}. */
      @SerializedName("quantity")
      BigDecimal quantity;

      /**
       * <strong>Required.</strong> When the term starts. Use {@code now} to start at the current
       * time, or {@code timestamp} to start at a specific time.
       */
      @SerializedName("starts_at")
      StartsAt startsAt;

      private RecurringPrice(
          EndsAt endsAt,
          Map<String, Object> extraParams,
          String price,
          BigDecimal quantity,
          StartsAt startsAt) {
        this.endsAt = endsAt;
        this.extraParams = extraParams;
        this.price = price;
        this.quantity = quantity;
        this.startsAt = startsAt;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private EndsAt endsAt;

        private Map<String, Object> extraParams;

        private String price;

        private BigDecimal quantity;

        private StartsAt startsAt;

        /** Finalize and obtain parameter instance from this builder. */
        public ContractCreateParams.Term.RecurringPrice build() {
          return new ContractCreateParams.Term.RecurringPrice(
              this.endsAt, this.extraParams, this.price, this.quantity, this.startsAt);
        }

        /**
         * When the term ends. If you omit it, the term is open-ended and continues until you
         * manually end it or cancel the contract.
         */
        public Builder setEndsAt(ContractCreateParams.Term.RecurringPrice.EndsAt endsAt) {
          this.endsAt = endsAt;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link ContractCreateParams.Term.RecurringPrice#extraParams} for the field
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
         * map. See {@link ContractCreateParams.Term.RecurringPrice#extraParams} for the field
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
         * <strong>Required.</strong> The ID of a recurring price, for example {@code price_123}.
         * The price sets the amount and the billing interval, such as $20 per seat each month. The
         * price must support the contract's currency. You can't change the price after you create
         * the term. To bill a different price, add a new term and end this one.
         */
        public Builder setPrice(String price) {
          this.price = price;
          return this;
        }

        /** The number of units, for example {@code "50"} for 50 seats. Defaults to {@code "1"}. */
        public Builder setQuantity(BigDecimal quantity) {
          this.quantity = quantity;
          return this;
        }

        /**
         * <strong>Required.</strong> When the term starts. Use {@code now} to start at the current
         * time, or {@code timestamp} to start at a specific time.
         */
        public Builder setStartsAt(ContractCreateParams.Term.RecurringPrice.StartsAt startsAt) {
          this.startsAt = startsAt;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class EndsAt {
        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /**
         * The end time. The term stops immediately before this time. Required when {@code type} is
         * {@code timestamp}.
         */
        @SerializedName("timestamp")
        Instant timestamp;

        /**
         * <strong>Required.</strong> How to set the end time. Use {@code timestamp} to end at a
         * specific time, {@code now} to end at the current time, or {@code never} for no end date.
         */
        @SerializedName("type")
        Type type;

        private EndsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
          this.extraParams = extraParams;
          this.timestamp = timestamp;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private Instant timestamp;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public ContractCreateParams.Term.RecurringPrice.EndsAt build() {
            return new ContractCreateParams.Term.RecurringPrice.EndsAt(
                this.extraParams, this.timestamp, this.type);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link ContractCreateParams.Term.RecurringPrice.EndsAt#extraParams} for the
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
           * map. See {@link ContractCreateParams.Term.RecurringPrice.EndsAt#extraParams} for the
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
           * The end time. The term stops immediately before this time. Required when {@code type}
           * is {@code timestamp}.
           */
          public Builder setTimestamp(Instant timestamp) {
            this.timestamp = timestamp;
            return this;
          }

          /**
           * <strong>Required.</strong> How to set the end time. Use {@code timestamp} to end at a
           * specific time, {@code now} to end at the current time, or {@code never} for no end
           * date.
           */
          public Builder setType(ContractCreateParams.Term.RecurringPrice.EndsAt.Type type) {
            this.type = type;
            return this;
          }
        }

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("never")
          NEVER("never"),

          @SerializedName("now")
          NOW("now"),

          @SerializedName("timestamp")
          TIMESTAMP("timestamp");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Type(String value) {
            this.value = value;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class StartsAt {
        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** The start time. Required when {@code type} is {@code timestamp}. */
        @SerializedName("timestamp")
        Instant timestamp;

        /**
         * <strong>Required.</strong> How to set the start time. Use {@code now} to start at the
         * current time, or {@code timestamp} to start at a specific time.
         */
        @SerializedName("type")
        Type type;

        private StartsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
          this.extraParams = extraParams;
          this.timestamp = timestamp;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private Instant timestamp;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public ContractCreateParams.Term.RecurringPrice.StartsAt build() {
            return new ContractCreateParams.Term.RecurringPrice.StartsAt(
                this.extraParams, this.timestamp, this.type);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link ContractCreateParams.Term.RecurringPrice.StartsAt#extraParams} for the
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
           * map. See {@link ContractCreateParams.Term.RecurringPrice.StartsAt#extraParams} for the
           * field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** The start time. Required when {@code type} is {@code timestamp}. */
          public Builder setTimestamp(Instant timestamp) {
            this.timestamp = timestamp;
            return this;
          }

          /**
           * <strong>Required.</strong> How to set the start time. Use {@code now} to start at the
           * current time, or {@code timestamp} to start at a specific time.
           */
          public Builder setType(ContractCreateParams.Term.RecurringPrice.StartsAt.Type type) {
            this.type = type;
            return this;
          }
        }

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("now")
          NOW("now"),

          @SerializedName("timestamp")
          TIMESTAMP("timestamp");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Type(String value) {
            this.value = value;
          }
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class ScheduledFee {
      /**
       * <strong>Required.</strong> The payments of the fee, with the amount and bill time of each.
       */
      @SerializedName("bill_schedule")
      BillSchedule billSchedule;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * <strong>Required.</strong> The ID of the product to bill, for example {@code prod_123}. You
       * can't change the product after you create the term.
       */
      @SerializedName("product")
      String product;

      /**
       * The period that the fee pays for, for example the year of onboarding support that a setup
       * fee covers. Stripe shows this period on the invoice and uses it for revenue recognition.
       */
      @SerializedName("service_period")
      ServicePeriod servicePeriod;

      private ScheduledFee(
          BillSchedule billSchedule,
          Map<String, Object> extraParams,
          String product,
          ServicePeriod servicePeriod) {
        this.billSchedule = billSchedule;
        this.extraParams = extraParams;
        this.product = product;
        this.servicePeriod = servicePeriod;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private BillSchedule billSchedule;

        private Map<String, Object> extraParams;

        private String product;

        private ServicePeriod servicePeriod;

        /** Finalize and obtain parameter instance from this builder. */
        public ContractCreateParams.Term.ScheduledFee build() {
          return new ContractCreateParams.Term.ScheduledFee(
              this.billSchedule, this.extraParams, this.product, this.servicePeriod);
        }

        /**
         * <strong>Required.</strong> The payments of the fee, with the amount and bill time of
         * each.
         */
        public Builder setBillSchedule(
            ContractCreateParams.Term.ScheduledFee.BillSchedule billSchedule) {
          this.billSchedule = billSchedule;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link ContractCreateParams.Term.ScheduledFee#extraParams} for the field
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
         * map. See {@link ContractCreateParams.Term.ScheduledFee#extraParams} for the field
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
         * <strong>Required.</strong> The ID of the product to bill, for example {@code prod_123}.
         * You can't change the product after you create the term.
         */
        public Builder setProduct(String product) {
          this.product = product;
          return this;
        }

        /**
         * The period that the fee pays for, for example the year of onboarding support that a setup
         * fee covers. Stripe shows this period on the invoice and uses it for revenue recognition.
         */
        public Builder setServicePeriod(
            ContractCreateParams.Term.ScheduledFee.ServicePeriod servicePeriod) {
          this.servicePeriod = servicePeriod;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class BillSchedule {
        /** The payments, from 1 to 10. Each payment has an amount and a bill time. */
        @SerializedName("custom")
        List<ContractCreateParams.Term.ScheduledFee.BillSchedule.Custom> custom;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /**
         * <strong>Required.</strong> The kind of schedule. Use {@code custom} and list each payment
         * in {@code custom}.
         */
        @SerializedName("type")
        Type type;

        private BillSchedule(
            List<ContractCreateParams.Term.ScheduledFee.BillSchedule.Custom> custom,
            Map<String, Object> extraParams,
            Type type) {
          this.custom = custom;
          this.extraParams = extraParams;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private List<ContractCreateParams.Term.ScheduledFee.BillSchedule.Custom> custom;

          private Map<String, Object> extraParams;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public ContractCreateParams.Term.ScheduledFee.BillSchedule build() {
            return new ContractCreateParams.Term.ScheduledFee.BillSchedule(
                this.custom, this.extraParams, this.type);
          }

          /**
           * Add an element to `custom` list. A list is initialized for the first `add/addAll` call,
           * and subsequent calls adds additional elements to the original list. See {@link
           * ContractCreateParams.Term.ScheduledFee.BillSchedule#custom} for the field
           * documentation.
           */
          public Builder addCustom(
              ContractCreateParams.Term.ScheduledFee.BillSchedule.Custom element) {
            if (this.custom == null) {
              this.custom = new ArrayList<>();
            }
            this.custom.add(element);
            return this;
          }

          /**
           * Add all elements to `custom` list. A list is initialized for the first `add/addAll`
           * call, and subsequent calls adds additional elements to the original list. See {@link
           * ContractCreateParams.Term.ScheduledFee.BillSchedule#custom} for the field
           * documentation.
           */
          public Builder addAllCustom(
              List<ContractCreateParams.Term.ScheduledFee.BillSchedule.Custom> elements) {
            if (this.custom == null) {
              this.custom = new ArrayList<>();
            }
            this.custom.addAll(elements);
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link ContractCreateParams.Term.ScheduledFee.BillSchedule#extraParams} for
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
           * map. See {@link ContractCreateParams.Term.ScheduledFee.BillSchedule#extraParams} for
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
           * <strong>Required.</strong> The kind of schedule. Use {@code custom} and list each
           * payment in {@code custom}.
           */
          public Builder setType(ContractCreateParams.Term.ScheduledFee.BillSchedule.Type type) {
            this.type = type;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Custom {
          /**
           * <strong>Required.</strong> When Stripe bills this payment. Use type {@code now} to bill
           * at the current time, or provide a specific timestamp. Stripe sets the time once per
           * request, so a retry with the same idempotency key keeps the same time.
           */
          @SerializedName("bill_at")
          BillAt billAt;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /**
           * The number of units, as a decimal string. Must be greater than zero. Defaults to {@code
           * "1"}.
           */
          @SerializedName("quantity")
          BigDecimal quantity;

          /**
           * <strong>Required.</strong> The price of one unit in the smallest currency unit, as a
           * decimal string. For example, {@code "250000"} in {@code usd} is $2,500.00. Must be
           * greater than zero.
           */
          @SerializedName("unit_amount_decimal")
          BigDecimal unitAmountDecimal;

          private Custom(
              BillAt billAt,
              Map<String, Object> extraParams,
              BigDecimal quantity,
              BigDecimal unitAmountDecimal) {
            this.billAt = billAt;
            this.extraParams = extraParams;
            this.quantity = quantity;
            this.unitAmountDecimal = unitAmountDecimal;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private BillAt billAt;

            private Map<String, Object> extraParams;

            private BigDecimal quantity;

            private BigDecimal unitAmountDecimal;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractCreateParams.Term.ScheduledFee.BillSchedule.Custom build() {
              return new ContractCreateParams.Term.ScheduledFee.BillSchedule.Custom(
                  this.billAt, this.extraParams, this.quantity, this.unitAmountDecimal);
            }

            /**
             * <strong>Required.</strong> When Stripe bills this payment. Use type {@code now} to
             * bill at the current time, or provide a specific timestamp. Stripe sets the time once
             * per request, so a retry with the same idempotency key keeps the same time.
             */
            public Builder setBillAt(
                ContractCreateParams.Term.ScheduledFee.BillSchedule.Custom.BillAt billAt) {
              this.billAt = billAt;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractCreateParams.Term.ScheduledFee.BillSchedule.Custom#extraParams} for the field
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractCreateParams.Term.ScheduledFee.BillSchedule.Custom#extraParams} for the field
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
             * The number of units, as a decimal string. Must be greater than zero. Defaults to
             * {@code "1"}.
             */
            public Builder setQuantity(BigDecimal quantity) {
              this.quantity = quantity;
              return this;
            }

            /**
             * <strong>Required.</strong> The price of one unit in the smallest currency unit, as a
             * decimal string. For example, {@code "250000"} in {@code usd} is $2,500.00. Must be
             * greater than zero.
             */
            public Builder setUnitAmountDecimal(BigDecimal unitAmountDecimal) {
              this.unitAmountDecimal = unitAmountDecimal;
              return this;
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class BillAt {
            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /**
             * The timestamp at which the entry should be billed. Required if {@code type} is {@code
             * timestamp}.
             */
            @SerializedName("timestamp")
            Instant timestamp;

            /**
             * <strong>Required.</strong> How to set the bill time. Use {@code now} to bill at the
             * current time, or {@code timestamp} to bill at a specific time.
             */
            @SerializedName("type")
            Type type;

            private BillAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
              this.extraParams = extraParams;
              this.timestamp = timestamp;
              this.type = type;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private Map<String, Object> extraParams;

              private Instant timestamp;

              private Type type;

              /** Finalize and obtain parameter instance from this builder. */
              public ContractCreateParams.Term.ScheduledFee.BillSchedule.Custom.BillAt build() {
                return new ContractCreateParams.Term.ScheduledFee.BillSchedule.Custom.BillAt(
                    this.extraParams, this.timestamp, this.type);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * ContractCreateParams.Term.ScheduledFee.BillSchedule.Custom.BillAt#extraParams} for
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * ContractCreateParams.Term.ScheduledFee.BillSchedule.Custom.BillAt#extraParams} for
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
               * The timestamp at which the entry should be billed. Required if {@code type} is
               * {@code timestamp}.
               */
              public Builder setTimestamp(Instant timestamp) {
                this.timestamp = timestamp;
                return this;
              }

              /**
               * <strong>Required.</strong> How to set the bill time. Use {@code now} to bill at the
               * current time, or {@code timestamp} to bill at a specific time.
               */
              public Builder setType(
                  ContractCreateParams.Term.ScheduledFee.BillSchedule.Custom.BillAt.Type type) {
                this.type = type;
                return this;
              }
            }

            public enum Type implements ApiRequestParams.EnumParam {
              @SerializedName("now")
              NOW("now"),

              @SerializedName("timestamp")
              TIMESTAMP("timestamp");

              @Getter(onMethod_ = {@Override})
              private final String value;

              Type(String value) {
                this.value = value;
              }
            }
          }
        }

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("custom")
          CUSTOM("custom");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Type(String value) {
            this.value = value;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class ServicePeriod {
        /**
         * <strong>Required.</strong> The exclusive end of the service period. Must be after {@code
         * starts_at}.
         */
        @SerializedName("ends_at")
        EndsAt endsAt;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** <strong>Required.</strong> The inclusive start of the service period. */
        @SerializedName("starts_at")
        StartsAt startsAt;

        private ServicePeriod(EndsAt endsAt, Map<String, Object> extraParams, StartsAt startsAt) {
          this.endsAt = endsAt;
          this.extraParams = extraParams;
          this.startsAt = startsAt;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private EndsAt endsAt;

          private Map<String, Object> extraParams;

          private StartsAt startsAt;

          /** Finalize and obtain parameter instance from this builder. */
          public ContractCreateParams.Term.ScheduledFee.ServicePeriod build() {
            return new ContractCreateParams.Term.ScheduledFee.ServicePeriod(
                this.endsAt, this.extraParams, this.startsAt);
          }

          /**
           * <strong>Required.</strong> The exclusive end of the service period. Must be after
           * {@code starts_at}.
           */
          public Builder setEndsAt(
              ContractCreateParams.Term.ScheduledFee.ServicePeriod.EndsAt endsAt) {
            this.endsAt = endsAt;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link ContractCreateParams.Term.ScheduledFee.ServicePeriod#extraParams} for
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
           * map. See {@link ContractCreateParams.Term.ScheduledFee.ServicePeriod#extraParams} for
           * the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** <strong>Required.</strong> The inclusive start of the service period. */
          public Builder setStartsAt(
              ContractCreateParams.Term.ScheduledFee.ServicePeriod.StartsAt startsAt) {
            this.startsAt = startsAt;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class EndsAt {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** The start time. Required when {@code type} is {@code timestamp}. */
          @SerializedName("timestamp")
          Instant timestamp;

          /**
           * <strong>Required.</strong> How to set the start time. Use {@code now} to start at the
           * current time, or {@code timestamp} to start at a specific time.
           */
          @SerializedName("type")
          Type type;

          private EndsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
            this.extraParams = extraParams;
            this.timestamp = timestamp;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Instant timestamp;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractCreateParams.Term.ScheduledFee.ServicePeriod.EndsAt build() {
              return new ContractCreateParams.Term.ScheduledFee.ServicePeriod.EndsAt(
                  this.extraParams, this.timestamp, this.type);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractCreateParams.Term.ScheduledFee.ServicePeriod.EndsAt#extraParams} for the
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractCreateParams.Term.ScheduledFee.ServicePeriod.EndsAt#extraParams} for the
             * field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** The start time. Required when {@code type} is {@code timestamp}. */
            public Builder setTimestamp(Instant timestamp) {
              this.timestamp = timestamp;
              return this;
            }

            /**
             * <strong>Required.</strong> How to set the start time. Use {@code now} to start at the
             * current time, or {@code timestamp} to start at a specific time.
             */
            public Builder setType(
                ContractCreateParams.Term.ScheduledFee.ServicePeriod.EndsAt.Type type) {
              this.type = type;
              return this;
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("now")
            NOW("now"),

            @SerializedName("timestamp")
            TIMESTAMP("timestamp");

            @Getter(onMethod_ = {@Override})
            private final String value;

            Type(String value) {
              this.value = value;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class StartsAt {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** The start time. Required when {@code type} is {@code timestamp}. */
          @SerializedName("timestamp")
          Instant timestamp;

          /**
           * <strong>Required.</strong> How to set the start time. Use {@code now} to start at the
           * current time, or {@code timestamp} to start at a specific time.
           */
          @SerializedName("type")
          Type type;

          private StartsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
            this.extraParams = extraParams;
            this.timestamp = timestamp;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Instant timestamp;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractCreateParams.Term.ScheduledFee.ServicePeriod.StartsAt build() {
              return new ContractCreateParams.Term.ScheduledFee.ServicePeriod.StartsAt(
                  this.extraParams, this.timestamp, this.type);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractCreateParams.Term.ScheduledFee.ServicePeriod.StartsAt#extraParams} for the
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractCreateParams.Term.ScheduledFee.ServicePeriod.StartsAt#extraParams} for the
             * field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** The start time. Required when {@code type} is {@code timestamp}. */
            public Builder setTimestamp(Instant timestamp) {
              this.timestamp = timestamp;
              return this;
            }

            /**
             * <strong>Required.</strong> How to set the start time. Use {@code now} to start at the
             * current time, or {@code timestamp} to start at a specific time.
             */
            public Builder setType(
                ContractCreateParams.Term.ScheduledFee.ServicePeriod.StartsAt.Type type) {
              this.type = type;
              return this;
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("now")
            NOW("now"),

            @SerializedName("timestamp")
            TIMESTAMP("timestamp");

            @Getter(onMethod_ = {@Override})
            private final String value;

            Type(String value) {
              this.value = value;
            }
          }
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class TimeCommitment {
      /** When the commitment ends. Omission means no end. */
      @SerializedName("ends_at")
      EndsAt endsAt;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** Required when {@code type} is {@code notice_period}. */
      @SerializedName("notice_period")
      NoticePeriod noticePeriod;

      /** Required when {@code type} is {@code recurring_interval}. */
      @SerializedName("recurring_interval")
      RecurringInterval recurringInterval;

      /** <strong>Required.</strong> When the commitment starts. */
      @SerializedName("starts_at")
      StartsAt startsAt;

      /** <strong>Required.</strong> The type of cancellation restriction to impose. */
      @SerializedName("type")
      Type type;

      private TimeCommitment(
          EndsAt endsAt,
          Map<String, Object> extraParams,
          NoticePeriod noticePeriod,
          RecurringInterval recurringInterval,
          StartsAt startsAt,
          Type type) {
        this.endsAt = endsAt;
        this.extraParams = extraParams;
        this.noticePeriod = noticePeriod;
        this.recurringInterval = recurringInterval;
        this.startsAt = startsAt;
        this.type = type;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private EndsAt endsAt;

        private Map<String, Object> extraParams;

        private NoticePeriod noticePeriod;

        private RecurringInterval recurringInterval;

        private StartsAt startsAt;

        private Type type;

        /** Finalize and obtain parameter instance from this builder. */
        public ContractCreateParams.Term.TimeCommitment build() {
          return new ContractCreateParams.Term.TimeCommitment(
              this.endsAt,
              this.extraParams,
              this.noticePeriod,
              this.recurringInterval,
              this.startsAt,
              this.type);
        }

        /** When the commitment ends. Omission means no end. */
        public Builder setEndsAt(ContractCreateParams.Term.TimeCommitment.EndsAt endsAt) {
          this.endsAt = endsAt;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link ContractCreateParams.Term.TimeCommitment#extraParams} for the field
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
         * map. See {@link ContractCreateParams.Term.TimeCommitment#extraParams} for the field
         * documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** Required when {@code type} is {@code notice_period}. */
        public Builder setNoticePeriod(
            ContractCreateParams.Term.TimeCommitment.NoticePeriod noticePeriod) {
          this.noticePeriod = noticePeriod;
          return this;
        }

        /** Required when {@code type} is {@code recurring_interval}. */
        public Builder setRecurringInterval(
            ContractCreateParams.Term.TimeCommitment.RecurringInterval recurringInterval) {
          this.recurringInterval = recurringInterval;
          return this;
        }

        /** <strong>Required.</strong> When the commitment starts. */
        public Builder setStartsAt(ContractCreateParams.Term.TimeCommitment.StartsAt startsAt) {
          this.startsAt = startsAt;
          return this;
        }

        /** <strong>Required.</strong> The type of cancellation restriction to impose. */
        public Builder setType(ContractCreateParams.Term.TimeCommitment.Type type) {
          this.type = type;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class EndsAt {
        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** The end timestamp. Required only when {@code type} is {@code timestamp}. */
        @SerializedName("timestamp")
        Instant timestamp;

        /** <strong>Required.</strong> The type of {@code ends_at}. */
        @SerializedName("type")
        Type type;

        private EndsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
          this.extraParams = extraParams;
          this.timestamp = timestamp;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private Instant timestamp;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public ContractCreateParams.Term.TimeCommitment.EndsAt build() {
            return new ContractCreateParams.Term.TimeCommitment.EndsAt(
                this.extraParams, this.timestamp, this.type);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link ContractCreateParams.Term.TimeCommitment.EndsAt#extraParams} for the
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
           * map. See {@link ContractCreateParams.Term.TimeCommitment.EndsAt#extraParams} for the
           * field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** The end timestamp. Required only when {@code type} is {@code timestamp}. */
          public Builder setTimestamp(Instant timestamp) {
            this.timestamp = timestamp;
            return this;
          }

          /** <strong>Required.</strong> The type of {@code ends_at}. */
          public Builder setType(ContractCreateParams.Term.TimeCommitment.EndsAt.Type type) {
            this.type = type;
            return this;
          }
        }

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("never")
          NEVER("never"),

          @SerializedName("timestamp")
          TIMESTAMP("timestamp");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Type(String value) {
            this.value = value;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class NoticePeriod {
        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** <strong>Required.</strong> The interval type of notice period commitment. */
        @SerializedName("interval")
        Interval interval;

        /** The number of intervals in the notice period. Defaults to 1 when omitted. */
        @SerializedName("interval_count")
        Long intervalCount;

        private NoticePeriod(
            Map<String, Object> extraParams, Interval interval, Long intervalCount) {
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
          public ContractCreateParams.Term.TimeCommitment.NoticePeriod build() {
            return new ContractCreateParams.Term.TimeCommitment.NoticePeriod(
                this.extraParams, this.interval, this.intervalCount);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link ContractCreateParams.Term.TimeCommitment.NoticePeriod#extraParams} for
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
           * map. See {@link ContractCreateParams.Term.TimeCommitment.NoticePeriod#extraParams} for
           * the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** <strong>Required.</strong> The interval type of notice period commitment. */
          public Builder setInterval(
              ContractCreateParams.Term.TimeCommitment.NoticePeriod.Interval interval) {
            this.interval = interval;
            return this;
          }

          /** The number of intervals in the notice period. Defaults to 1 when omitted. */
          public Builder setIntervalCount(Long intervalCount) {
            this.intervalCount = intervalCount;
            return this;
          }
        }

        public enum Interval implements ApiRequestParams.EnumParam {
          @SerializedName("day")
          DAY("day"),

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

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class RecurringInterval {
        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** <strong>Required.</strong> The interval type of recurring interval commitment. */
        @SerializedName("interval")
        Interval interval;

        /** The number of intervals in the recurring interval. Defaults to 1 when omitted. */
        @SerializedName("interval_count")
        Long intervalCount;

        private RecurringInterval(
            Map<String, Object> extraParams, Interval interval, Long intervalCount) {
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
          public ContractCreateParams.Term.TimeCommitment.RecurringInterval build() {
            return new ContractCreateParams.Term.TimeCommitment.RecurringInterval(
                this.extraParams, this.interval, this.intervalCount);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link ContractCreateParams.Term.TimeCommitment.RecurringInterval#extraParams}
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
           * map. See {@link ContractCreateParams.Term.TimeCommitment.RecurringInterval#extraParams}
           * for the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** <strong>Required.</strong> The interval type of recurring interval commitment. */
          public Builder setInterval(
              ContractCreateParams.Term.TimeCommitment.RecurringInterval.Interval interval) {
            this.interval = interval;
            return this;
          }

          /** The number of intervals in the recurring interval. Defaults to 1 when omitted. */
          public Builder setIntervalCount(Long intervalCount) {
            this.intervalCount = intervalCount;
            return this;
          }
        }

        public enum Interval implements ApiRequestParams.EnumParam {
          @SerializedName("day")
          DAY("day"),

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

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class StartsAt {
        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** The start timestamp. Required only when {@code type} is {@code timestamp}. */
        @SerializedName("timestamp")
        Instant timestamp;

        /** <strong>Required.</strong> The type of {@code starts_at}. */
        @SerializedName("type")
        Type type;

        private StartsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
          this.extraParams = extraParams;
          this.timestamp = timestamp;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private Instant timestamp;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public ContractCreateParams.Term.TimeCommitment.StartsAt build() {
            return new ContractCreateParams.Term.TimeCommitment.StartsAt(
                this.extraParams, this.timestamp, this.type);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link ContractCreateParams.Term.TimeCommitment.StartsAt#extraParams} for the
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
           * map. See {@link ContractCreateParams.Term.TimeCommitment.StartsAt#extraParams} for the
           * field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** The start timestamp. Required only when {@code type} is {@code timestamp}. */
          public Builder setTimestamp(Instant timestamp) {
            this.timestamp = timestamp;
            return this;
          }

          /** <strong>Required.</strong> The type of {@code starts_at}. */
          public Builder setType(ContractCreateParams.Term.TimeCommitment.StartsAt.Type type) {
            this.type = type;
            return this;
          }
        }

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("activation")
          ACTIVATION("activation"),

          @SerializedName("now")
          NOW("now"),

          @SerializedName("timestamp")
          TIMESTAMP("timestamp");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Type(String value) {
            this.value = value;
          }
        }
      }

      public enum Type implements ApiRequestParams.EnumParam {
        @SerializedName("billing_period")
        BILLING_PERIOD("billing_period"),

        @SerializedName("full_term")
        FULL_TERM("full_term"),

        @SerializedName("notice_period")
        NOTICE_PERIOD("notice_period"),

        @SerializedName("recurring_interval")
        RECURRING_INTERVAL("recurring_interval");

        @Getter(onMethod_ = {@Override})
        private final String value;

        Type(String value) {
          this.value = value;
        }
      }
    }

    public enum Type implements ApiRequestParams.EnumParam {
      @SerializedName("pricing_override")
      PRICING_OVERRIDE("pricing_override"),

      @SerializedName("recurring_price")
      RECURRING_PRICE("recurring_price"),

      @SerializedName("scheduled_fee")
      SCHEDULED_FEE("scheduled_fee"),

      @SerializedName("time_commitment")
      TIME_COMMITMENT("time_commitment");

      @Getter(onMethod_ = {@Override})
      private final String value;

      Type(String value) {
        this.value = value;
      }
    }
  }

  public enum Include implements ApiRequestParams.EnumParam {
    @SerializedName("billing_settings")
    BILLING_SETTINGS("billing_settings"),

    @SerializedName("terms")
    TERMS("terms");

    @Getter(onMethod_ = {@Override})
    private final String value;

    Include(String value) {
      this.value = value;
    }
  }
}
