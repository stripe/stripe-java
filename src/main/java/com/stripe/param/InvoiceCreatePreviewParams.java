// File generated from our OpenAPI spec
package com.stripe.param;

import com.google.gson.annotations.SerializedName;
import com.stripe.net.ApiRequestParams;
import com.stripe.param.common.EmptyParam;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class InvoiceCreatePreviewParams extends ApiRequestParams {
  /** Settings for automatic tax lookup for this invoice preview. */
  @SerializedName("automatic_tax")
  AutomaticTax automaticTax;

  /**
   * The identifier of the billing group for which you’d like to retrieve the upcoming invoice.
   * Cannot be provided when {@code subscription}, {@code schedule}, {@code subscription_details} or
   * {@code schedule_details} are provided.
   */
  @SerializedName("billing_group")
  String billingGroup;

  /**
   * The identifier of the contract for which you'd like to retrieve the upcoming invoice. Cannot be
   * provided when {@code subscription}, {@code schedule}, {@code subscription_details}, {@code
   * schedule_details}, or {@code billing_group} are provided.
   */
  @SerializedName("contract")
  String contract;

  /**
   * The currency to preview this invoice in. Defaults to that of {@code customer} if not specified.
   */
  @SerializedName("currency")
  String currency;

  /**
   * The identifier of the customer whose upcoming invoice you're retrieving. If {@code
   * automatic_tax} is enabled then one of {@code customer}, {@code customer_details}, {@code
   * subscription}, or {@code schedule} must be set.
   */
  @SerializedName("customer")
  String customer;

  /**
   * The identifier of the account representing the customer whose upcoming invoice you're
   * retrieving. If {@code automatic_tax} is enabled then one of {@code customer}, {@code
   * customer_account}, {@code customer_details}, {@code subscription}, or {@code schedule} must be
   * set.
   */
  @SerializedName("customer_account")
  String customerAccount;

  /**
   * Details about the customer you want to invoice or overrides for an existing customer. If {@code
   * automatic_tax} is enabled then one of {@code customer}, {@code customer_details}, {@code
   * subscription}, or {@code schedule} must be set.
   */
  @SerializedName("customer_details")
  CustomerDetails customerDetails;

  /**
   * The coupons to redeem into discounts for the invoice preview. If not specified, inherits the
   * discount from the subscription or customer. This works for both coupons directly applied to an
   * invoice and coupons applied to a subscription. Pass an empty string to avoid inheriting any
   * discounts.
   */
  @SerializedName("discounts")
  Object discounts;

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

  /** List of invoice items to add or update in the upcoming invoice preview (up to 250). */
  @SerializedName("invoice_items")
  List<InvoiceCreatePreviewParams.InvoiceItem> invoiceItems;

  /**
   * The connected account that issues the invoice. The invoice is presented with the branding and
   * support information of the specified account.
   */
  @SerializedName("issuer")
  Issuer issuer;

  /**
   * The account (if any) for which the funds of the invoice payment are intended. If set, the
   * invoice will be presented with the branding and support information of the specified account.
   * See the <a href="https://docs.stripe.com/billing/invoices/connect">Invoices with Connect</a>
   * documentation for details.
   */
  @SerializedName("on_behalf_of")
  Object onBehalfOf;

  /**
   * Customizes the types of values to include when calculating the invoice. Defaults to {@code
   * next} if unspecified.
   */
  @SerializedName("preview_mode")
  PreviewMode previewMode;

  /**
   * A pricing token whose presentment currency and exchange rate are used to convert the amounts on
   * the previewed invoice into the customer-facing presentment currency. When omitted, amounts are
   * returned in the settlement currency.
   */
  @SerializedName("pricing_token")
  String pricingToken;

  /**
   * The identifier of the schedule whose upcoming invoice you'd like to retrieve. Cannot be used
   * with subscription or subscription fields.
   */
  @SerializedName("schedule")
  String schedule;

  /**
   * The schedule creation or modification params to apply as a preview. Cannot be used with {@code
   * subscription} or {@code subscription_} prefixed fields.
   */
  @SerializedName("schedule_details")
  ScheduleDetails scheduleDetails;

  /**
   * The identifier of the subscription for which you'd like to retrieve the upcoming invoice. If
   * not provided, but a {@code subscription_details.items} is provided, you will preview creating a
   * subscription with those items. If neither {@code subscription} nor {@code
   * subscription_details.items} is provided, you will retrieve the next upcoming invoice from among
   * the customer's subscriptions.
   */
  @SerializedName("subscription")
  String subscription;

  /**
   * The subscription creation or modification params to apply as a preview. Cannot be used with
   * {@code schedule} or {@code schedule_details} fields.
   */
  @SerializedName("subscription_details")
  SubscriptionDetails subscriptionDetails;

  private InvoiceCreatePreviewParams(
      AutomaticTax automaticTax,
      String billingGroup,
      String contract,
      String currency,
      String customer,
      String customerAccount,
      CustomerDetails customerDetails,
      Object discounts,
      List<String> expand,
      Map<String, Object> extraParams,
      List<InvoiceCreatePreviewParams.InvoiceItem> invoiceItems,
      Issuer issuer,
      Object onBehalfOf,
      PreviewMode previewMode,
      String pricingToken,
      String schedule,
      ScheduleDetails scheduleDetails,
      String subscription,
      SubscriptionDetails subscriptionDetails) {
    this.automaticTax = automaticTax;
    this.billingGroup = billingGroup;
    this.contract = contract;
    this.currency = currency;
    this.customer = customer;
    this.customerAccount = customerAccount;
    this.customerDetails = customerDetails;
    this.discounts = discounts;
    this.expand = expand;
    this.extraParams = extraParams;
    this.invoiceItems = invoiceItems;
    this.issuer = issuer;
    this.onBehalfOf = onBehalfOf;
    this.previewMode = previewMode;
    this.pricingToken = pricingToken;
    this.schedule = schedule;
    this.scheduleDetails = scheduleDetails;
    this.subscription = subscription;
    this.subscriptionDetails = subscriptionDetails;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private AutomaticTax automaticTax;

    private String billingGroup;

    private String contract;

    private String currency;

    private String customer;

    private String customerAccount;

    private CustomerDetails customerDetails;

    private Object discounts;

    private List<String> expand;

    private Map<String, Object> extraParams;

    private List<InvoiceCreatePreviewParams.InvoiceItem> invoiceItems;

    private Issuer issuer;

    private Object onBehalfOf;

    private PreviewMode previewMode;

    private String pricingToken;

    private String schedule;

    private ScheduleDetails scheduleDetails;

    private String subscription;

    private SubscriptionDetails subscriptionDetails;

    /** Finalize and obtain parameter instance from this builder. */
    public InvoiceCreatePreviewParams build() {
      return new InvoiceCreatePreviewParams(
          this.automaticTax,
          this.billingGroup,
          this.contract,
          this.currency,
          this.customer,
          this.customerAccount,
          this.customerDetails,
          this.discounts,
          this.expand,
          this.extraParams,
          this.invoiceItems,
          this.issuer,
          this.onBehalfOf,
          this.previewMode,
          this.pricingToken,
          this.schedule,
          this.scheduleDetails,
          this.subscription,
          this.subscriptionDetails);
    }

    /** Settings for automatic tax lookup for this invoice preview. */
    public Builder setAutomaticTax(InvoiceCreatePreviewParams.AutomaticTax automaticTax) {
      this.automaticTax = automaticTax;
      return this;
    }

    /**
     * The identifier of the billing group for which you’d like to retrieve the upcoming invoice.
     * Cannot be provided when {@code subscription}, {@code schedule}, {@code subscription_details}
     * or {@code schedule_details} are provided.
     */
    public Builder setBillingGroup(String billingGroup) {
      this.billingGroup = billingGroup;
      return this;
    }

    /**
     * The identifier of the contract for which you'd like to retrieve the upcoming invoice. Cannot
     * be provided when {@code subscription}, {@code schedule}, {@code subscription_details}, {@code
     * schedule_details}, or {@code billing_group} are provided.
     */
    public Builder setContract(String contract) {
      this.contract = contract;
      return this;
    }

    /**
     * The currency to preview this invoice in. Defaults to that of {@code customer} if not
     * specified.
     */
    public Builder setCurrency(String currency) {
      this.currency = currency;
      return this;
    }

    /**
     * The identifier of the customer whose upcoming invoice you're retrieving. If {@code
     * automatic_tax} is enabled then one of {@code customer}, {@code customer_details}, {@code
     * subscription}, or {@code schedule} must be set.
     */
    public Builder setCustomer(String customer) {
      this.customer = customer;
      return this;
    }

    /**
     * The identifier of the account representing the customer whose upcoming invoice you're
     * retrieving. If {@code automatic_tax} is enabled then one of {@code customer}, {@code
     * customer_account}, {@code customer_details}, {@code subscription}, or {@code schedule} must
     * be set.
     */
    public Builder setCustomerAccount(String customerAccount) {
      this.customerAccount = customerAccount;
      return this;
    }

    /**
     * Details about the customer you want to invoice or overrides for an existing customer. If
     * {@code automatic_tax} is enabled then one of {@code customer}, {@code customer_details},
     * {@code subscription}, or {@code schedule} must be set.
     */
    public Builder setCustomerDetails(InvoiceCreatePreviewParams.CustomerDetails customerDetails) {
      this.customerDetails = customerDetails;
      return this;
    }

    /**
     * Add an element to `discounts` list. A list is initialized for the first `add/addAll` call,
     * and subsequent calls adds additional elements to the original list. See {@link
     * InvoiceCreatePreviewParams#discounts} for the field documentation.
     */
    @SuppressWarnings("unchecked")
    public Builder addDiscount(InvoiceCreatePreviewParams.Discount element) {
      if (this.discounts == null || this.discounts instanceof EmptyParam) {
        this.discounts = new ArrayList<InvoiceCreatePreviewParams.Discount>();
      }
      ((List<InvoiceCreatePreviewParams.Discount>) this.discounts).add(element);
      return this;
    }

    /**
     * Add all elements to `discounts` list. A list is initialized for the first `add/addAll` call,
     * and subsequent calls adds additional elements to the original list. See {@link
     * InvoiceCreatePreviewParams#discounts} for the field documentation.
     */
    @SuppressWarnings("unchecked")
    public Builder addAllDiscount(List<InvoiceCreatePreviewParams.Discount> elements) {
      if (this.discounts == null || this.discounts instanceof EmptyParam) {
        this.discounts = new ArrayList<InvoiceCreatePreviewParams.Discount>();
      }
      ((List<InvoiceCreatePreviewParams.Discount>) this.discounts).addAll(elements);
      return this;
    }

    /**
     * The coupons to redeem into discounts for the invoice preview. If not specified, inherits the
     * discount from the subscription or customer. This works for both coupons directly applied to
     * an invoice and coupons applied to a subscription. Pass an empty string to avoid inheriting
     * any discounts.
     */
    public Builder setDiscounts(EmptyParam discounts) {
      this.discounts = discounts;
      return this;
    }

    /**
     * The coupons to redeem into discounts for the invoice preview. If not specified, inherits the
     * discount from the subscription or customer. This works for both coupons directly applied to
     * an invoice and coupons applied to a subscription. Pass an empty string to avoid inheriting
     * any discounts.
     */
    public Builder setDiscounts(List<InvoiceCreatePreviewParams.Discount> discounts) {
      this.discounts = discounts;
      return this;
    }

    /**
     * Add an element to `expand` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * InvoiceCreatePreviewParams#expand} for the field documentation.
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
     * InvoiceCreatePreviewParams#expand} for the field documentation.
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
     * InvoiceCreatePreviewParams#extraParams} for the field documentation.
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
     * See {@link InvoiceCreatePreviewParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /**
     * Add an element to `invoiceItems` list. A list is initialized for the first `add/addAll` call,
     * and subsequent calls adds additional elements to the original list. See {@link
     * InvoiceCreatePreviewParams#invoiceItems} for the field documentation.
     */
    public Builder addInvoiceItem(InvoiceCreatePreviewParams.InvoiceItem element) {
      if (this.invoiceItems == null) {
        this.invoiceItems = new ArrayList<>();
      }
      this.invoiceItems.add(element);
      return this;
    }

    /**
     * Add all elements to `invoiceItems` list. A list is initialized for the first `add/addAll`
     * call, and subsequent calls adds additional elements to the original list. See {@link
     * InvoiceCreatePreviewParams#invoiceItems} for the field documentation.
     */
    public Builder addAllInvoiceItem(List<InvoiceCreatePreviewParams.InvoiceItem> elements) {
      if (this.invoiceItems == null) {
        this.invoiceItems = new ArrayList<>();
      }
      this.invoiceItems.addAll(elements);
      return this;
    }

    /**
     * The connected account that issues the invoice. The invoice is presented with the branding and
     * support information of the specified account.
     */
    public Builder setIssuer(InvoiceCreatePreviewParams.Issuer issuer) {
      this.issuer = issuer;
      return this;
    }

    /**
     * The account (if any) for which the funds of the invoice payment are intended. If set, the
     * invoice will be presented with the branding and support information of the specified account.
     * See the <a href="https://docs.stripe.com/billing/invoices/connect">Invoices with Connect</a>
     * documentation for details.
     */
    public Builder setOnBehalfOf(String onBehalfOf) {
      this.onBehalfOf = onBehalfOf;
      return this;
    }

    /**
     * The account (if any) for which the funds of the invoice payment are intended. If set, the
     * invoice will be presented with the branding and support information of the specified account.
     * See the <a href="https://docs.stripe.com/billing/invoices/connect">Invoices with Connect</a>
     * documentation for details.
     */
    public Builder setOnBehalfOf(EmptyParam onBehalfOf) {
      this.onBehalfOf = onBehalfOf;
      return this;
    }

    /**
     * Customizes the types of values to include when calculating the invoice. Defaults to {@code
     * next} if unspecified.
     */
    public Builder setPreviewMode(InvoiceCreatePreviewParams.PreviewMode previewMode) {
      this.previewMode = previewMode;
      return this;
    }

    /**
     * A pricing token whose presentment currency and exchange rate are used to convert the amounts
     * on the previewed invoice into the customer-facing presentment currency. When omitted, amounts
     * are returned in the settlement currency.
     */
    public Builder setPricingToken(String pricingToken) {
      this.pricingToken = pricingToken;
      return this;
    }

    /**
     * The identifier of the schedule whose upcoming invoice you'd like to retrieve. Cannot be used
     * with subscription or subscription fields.
     */
    public Builder setSchedule(String schedule) {
      this.schedule = schedule;
      return this;
    }

    /**
     * The schedule creation or modification params to apply as a preview. Cannot be used with
     * {@code subscription} or {@code subscription_} prefixed fields.
     */
    public Builder setScheduleDetails(InvoiceCreatePreviewParams.ScheduleDetails scheduleDetails) {
      this.scheduleDetails = scheduleDetails;
      return this;
    }

    /**
     * The identifier of the subscription for which you'd like to retrieve the upcoming invoice. If
     * not provided, but a {@code subscription_details.items} is provided, you will preview creating
     * a subscription with those items. If neither {@code subscription} nor {@code
     * subscription_details.items} is provided, you will retrieve the next upcoming invoice from
     * among the customer's subscriptions.
     */
    public Builder setSubscription(String subscription) {
      this.subscription = subscription;
      return this;
    }

    /**
     * The subscription creation or modification params to apply as a preview. Cannot be used with
     * {@code schedule} or {@code schedule_details} fields.
     */
    public Builder setSubscriptionDetails(
        InvoiceCreatePreviewParams.SubscriptionDetails subscriptionDetails) {
      this.subscriptionDetails = subscriptionDetails;
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class AutomaticTax {
    /**
     * <strong>Required.</strong> Whether Stripe automatically computes tax on this invoice. Note
     * that incompatible invoice items (invoice items with manually specified <a
     * href="https://docs.stripe.com/api/tax_rates">tax rates</a>, negative amounts, or {@code
     * tax_behavior=unspecified}) cannot be added to automatic tax invoices.
     */
    @SerializedName("enabled")
    Boolean enabled;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /**
     * The account that's liable for tax. If set, the business address and tax registrations
     * required to perform the tax calculation are loaded from this account. The tax transaction is
     * returned in the report of the connected account.
     */
    @SerializedName("liability")
    Liability liability;

    private AutomaticTax(Boolean enabled, Map<String, Object> extraParams, Liability liability) {
      this.enabled = enabled;
      this.extraParams = extraParams;
      this.liability = liability;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Boolean enabled;

      private Map<String, Object> extraParams;

      private Liability liability;

      /** Finalize and obtain parameter instance from this builder. */
      public InvoiceCreatePreviewParams.AutomaticTax build() {
        return new InvoiceCreatePreviewParams.AutomaticTax(
            this.enabled, this.extraParams, this.liability);
      }

      /**
       * <strong>Required.</strong> Whether Stripe automatically computes tax on this invoice. Note
       * that incompatible invoice items (invoice items with manually specified <a
       * href="https://docs.stripe.com/api/tax_rates">tax rates</a>, negative amounts, or {@code
       * tax_behavior=unspecified}) cannot be added to automatic tax invoices.
       */
      public Builder setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * InvoiceCreatePreviewParams.AutomaticTax#extraParams} for the field documentation.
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
       * See {@link InvoiceCreatePreviewParams.AutomaticTax#extraParams} for the field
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
       * The account that's liable for tax. If set, the business address and tax registrations
       * required to perform the tax calculation are loaded from this account. The tax transaction
       * is returned in the report of the connected account.
       */
      public Builder setLiability(InvoiceCreatePreviewParams.AutomaticTax.Liability liability) {
        this.liability = liability;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Liability {
      /** The connected account being referenced when {@code type} is {@code account}. */
      @SerializedName("account")
      String account;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** <strong>Required.</strong> Type of the account referenced in the request. */
      @SerializedName("type")
      Type type;

      private Liability(String account, Map<String, Object> extraParams, Type type) {
        this.account = account;
        this.extraParams = extraParams;
        this.type = type;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private String account;

        private Map<String, Object> extraParams;

        private Type type;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceCreatePreviewParams.AutomaticTax.Liability build() {
          return new InvoiceCreatePreviewParams.AutomaticTax.Liability(
              this.account, this.extraParams, this.type);
        }

        /** The connected account being referenced when {@code type} is {@code account}. */
        public Builder setAccount(String account) {
          this.account = account;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link InvoiceCreatePreviewParams.AutomaticTax.Liability#extraParams} for the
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
         * map. See {@link InvoiceCreatePreviewParams.AutomaticTax.Liability#extraParams} for the
         * field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** <strong>Required.</strong> Type of the account referenced in the request. */
        public Builder setType(InvoiceCreatePreviewParams.AutomaticTax.Liability.Type type) {
          this.type = type;
          return this;
        }
      }

      public enum Type implements ApiRequestParams.EnumParam {
        @SerializedName("account")
        ACCOUNT("account"),

        @SerializedName("application")
        APPLICATION("application"),

        @SerializedName("self")
        SELF("self");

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
  public static class CustomerDetails {
    /**
     * The customer's address. Learn about <a
     * href="https://stripe.com/invoicing/taxes?dashboard-or-api=dashboard#set-up-customer">country-specific
     * requirements for calculating tax</a>.
     */
    @SerializedName("address")
    Object address;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** The customer's shipping information. Appears on invoices emailed to this customer. */
    @SerializedName("shipping")
    Object shipping;

    /** Tax details about the customer. */
    @SerializedName("tax")
    Tax tax;

    /** The customer's tax exemption. One of {@code none}, {@code exempt}, or {@code reverse}. */
    @SerializedName("tax_exempt")
    ApiRequestParams.EnumParam taxExempt;

    /** The customer's tax IDs. */
    @SerializedName("tax_ids")
    List<InvoiceCreatePreviewParams.CustomerDetails.TaxId> taxIds;

    private CustomerDetails(
        Object address,
        Map<String, Object> extraParams,
        Object shipping,
        Tax tax,
        ApiRequestParams.EnumParam taxExempt,
        List<InvoiceCreatePreviewParams.CustomerDetails.TaxId> taxIds) {
      this.address = address;
      this.extraParams = extraParams;
      this.shipping = shipping;
      this.tax = tax;
      this.taxExempt = taxExempt;
      this.taxIds = taxIds;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Object address;

      private Map<String, Object> extraParams;

      private Object shipping;

      private Tax tax;

      private ApiRequestParams.EnumParam taxExempt;

      private List<InvoiceCreatePreviewParams.CustomerDetails.TaxId> taxIds;

      /** Finalize and obtain parameter instance from this builder. */
      public InvoiceCreatePreviewParams.CustomerDetails build() {
        return new InvoiceCreatePreviewParams.CustomerDetails(
            this.address, this.extraParams, this.shipping, this.tax, this.taxExempt, this.taxIds);
      }

      /**
       * The customer's address. Learn about <a
       * href="https://stripe.com/invoicing/taxes?dashboard-or-api=dashboard#set-up-customer">country-specific
       * requirements for calculating tax</a>.
       */
      public Builder setAddress(InvoiceCreatePreviewParams.CustomerDetails.Address address) {
        this.address = address;
        return this;
      }

      /**
       * The customer's address. Learn about <a
       * href="https://stripe.com/invoicing/taxes?dashboard-or-api=dashboard#set-up-customer">country-specific
       * requirements for calculating tax</a>.
       */
      public Builder setAddress(EmptyParam address) {
        this.address = address;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * InvoiceCreatePreviewParams.CustomerDetails#extraParams} for the field documentation.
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
       * See {@link InvoiceCreatePreviewParams.CustomerDetails#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** The customer's shipping information. Appears on invoices emailed to this customer. */
      public Builder setShipping(InvoiceCreatePreviewParams.CustomerDetails.Shipping shipping) {
        this.shipping = shipping;
        return this;
      }

      /** The customer's shipping information. Appears on invoices emailed to this customer. */
      public Builder setShipping(EmptyParam shipping) {
        this.shipping = shipping;
        return this;
      }

      /** Tax details about the customer. */
      public Builder setTax(InvoiceCreatePreviewParams.CustomerDetails.Tax tax) {
        this.tax = tax;
        return this;
      }

      /** The customer's tax exemption. One of {@code none}, {@code exempt}, or {@code reverse}. */
      public Builder setTaxExempt(InvoiceCreatePreviewParams.CustomerDetails.TaxExempt taxExempt) {
        this.taxExempt = taxExempt;
        return this;
      }

      /** The customer's tax exemption. One of {@code none}, {@code exempt}, or {@code reverse}. */
      public Builder setTaxExempt(EmptyParam taxExempt) {
        this.taxExempt = taxExempt;
        return this;
      }

      /**
       * Add an element to `taxIds` list. A list is initialized for the first `add/addAll` call, and
       * subsequent calls adds additional elements to the original list. See {@link
       * InvoiceCreatePreviewParams.CustomerDetails#taxIds} for the field documentation.
       */
      public Builder addTaxId(InvoiceCreatePreviewParams.CustomerDetails.TaxId element) {
        if (this.taxIds == null) {
          this.taxIds = new ArrayList<>();
        }
        this.taxIds.add(element);
        return this;
      }

      /**
       * Add all elements to `taxIds` list. A list is initialized for the first `add/addAll` call,
       * and subsequent calls adds additional elements to the original list. See {@link
       * InvoiceCreatePreviewParams.CustomerDetails#taxIds} for the field documentation.
       */
      public Builder addAllTaxId(List<InvoiceCreatePreviewParams.CustomerDetails.TaxId> elements) {
        if (this.taxIds == null) {
          this.taxIds = new ArrayList<>();
        }
        this.taxIds.addAll(elements);
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Address {
      /** City, district, suburb, town, or village. */
      @SerializedName("city")
      String city;

      /**
       * Two-letter country code (<a href="https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2">ISO
       * 3166-1 alpha-2</a>).
       */
      @SerializedName("country")
      String country;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** Address line 1, such as the street, PO Box, or company name. */
      @SerializedName("line1")
      String line1;

      /** Address line 2, such as the apartment, suite, unit, or building. */
      @SerializedName("line2")
      String line2;

      /** ZIP or postal code. */
      @SerializedName("postal_code")
      String postalCode;

      /**
       * State, county, province, or region (<a href="https://en.wikipedia.org/wiki/ISO_3166-2">ISO
       * 3166-2</a>).
       */
      @SerializedName("state")
      String state;

      private Address(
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
        public InvoiceCreatePreviewParams.CustomerDetails.Address build() {
          return new InvoiceCreatePreviewParams.CustomerDetails.Address(
              this.city,
              this.country,
              this.extraParams,
              this.line1,
              this.line2,
              this.postalCode,
              this.state);
        }

        /** City, district, suburb, town, or village. */
        public Builder setCity(String city) {
          this.city = city;
          return this;
        }

        /**
         * Two-letter country code (<a href="https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2">ISO
         * 3166-1 alpha-2</a>).
         */
        public Builder setCountry(String country) {
          this.country = country;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link InvoiceCreatePreviewParams.CustomerDetails.Address#extraParams} for the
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
         * map. See {@link InvoiceCreatePreviewParams.CustomerDetails.Address#extraParams} for the
         * field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** Address line 1, such as the street, PO Box, or company name. */
        public Builder setLine1(String line1) {
          this.line1 = line1;
          return this;
        }

        /** Address line 2, such as the apartment, suite, unit, or building. */
        public Builder setLine2(String line2) {
          this.line2 = line2;
          return this;
        }

        /** ZIP or postal code. */
        public Builder setPostalCode(String postalCode) {
          this.postalCode = postalCode;
          return this;
        }

        /**
         * State, county, province, or region (<a
         * href="https://en.wikipedia.org/wiki/ISO_3166-2">ISO 3166-2</a>).
         */
        public Builder setState(String state) {
          this.state = state;
          return this;
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Shipping {
      /** <strong>Required.</strong> Customer shipping address. */
      @SerializedName("address")
      Address address;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** <strong>Required.</strong> Customer name. */
      @SerializedName("name")
      String name;

      /** Customer phone (including extension). */
      @SerializedName("phone")
      String phone;

      private Shipping(
          Address address, Map<String, Object> extraParams, String name, String phone) {
        this.address = address;
        this.extraParams = extraParams;
        this.name = name;
        this.phone = phone;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Address address;

        private Map<String, Object> extraParams;

        private String name;

        private String phone;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceCreatePreviewParams.CustomerDetails.Shipping build() {
          return new InvoiceCreatePreviewParams.CustomerDetails.Shipping(
              this.address, this.extraParams, this.name, this.phone);
        }

        /** <strong>Required.</strong> Customer shipping address. */
        public Builder setAddress(
            InvoiceCreatePreviewParams.CustomerDetails.Shipping.Address address) {
          this.address = address;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link InvoiceCreatePreviewParams.CustomerDetails.Shipping#extraParams} for the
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
         * map. See {@link InvoiceCreatePreviewParams.CustomerDetails.Shipping#extraParams} for the
         * field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** <strong>Required.</strong> Customer name. */
        public Builder setName(String name) {
          this.name = name;
          return this;
        }

        /** Customer phone (including extension). */
        public Builder setPhone(String phone) {
          this.phone = phone;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Address {
        /** City, district, suburb, town, or village. */
        @SerializedName("city")
        String city;

        /**
         * A freeform text field for the country. However, in order to activate some tax features,
         * the format should be a two-letter country code (<a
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

        /** Address line 1, such as the street, PO Box, or company name. */
        @SerializedName("line1")
        String line1;

        /** Address line 2, such as the apartment, suite, unit, or building. */
        @SerializedName("line2")
        String line2;

        /** ZIP or postal code. */
        @SerializedName("postal_code")
        String postalCode;

        /**
         * State, county, province, or region (<a
         * href="https://en.wikipedia.org/wiki/ISO_3166-2">ISO 3166-2</a>).
         */
        @SerializedName("state")
        String state;

        private Address(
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
          public InvoiceCreatePreviewParams.CustomerDetails.Shipping.Address build() {
            return new InvoiceCreatePreviewParams.CustomerDetails.Shipping.Address(
                this.city,
                this.country,
                this.extraParams,
                this.line1,
                this.line2,
                this.postalCode,
                this.state);
          }

          /** City, district, suburb, town, or village. */
          public Builder setCity(String city) {
            this.city = city;
            return this;
          }

          /**
           * A freeform text field for the country. However, in order to activate some tax features,
           * the format should be a two-letter country code (<a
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
           * InvoiceCreatePreviewParams.CustomerDetails.Shipping.Address#extraParams} for the field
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
           * InvoiceCreatePreviewParams.CustomerDetails.Shipping.Address#extraParams} for the field
           * documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** Address line 1, such as the street, PO Box, or company name. */
          public Builder setLine1(String line1) {
            this.line1 = line1;
            return this;
          }

          /** Address line 2, such as the apartment, suite, unit, or building. */
          public Builder setLine2(String line2) {
            this.line2 = line2;
            return this;
          }

          /** ZIP or postal code. */
          public Builder setPostalCode(String postalCode) {
            this.postalCode = postalCode;
            return this;
          }

          /**
           * State, county, province, or region (<a
           * href="https://en.wikipedia.org/wiki/ISO_3166-2">ISO 3166-2</a>).
           */
          public Builder setState(String state) {
            this.state = state;
            return this;
          }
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
       * A recent IP address of the customer used for tax reporting and tax location inference.
       * Stripe recommends updating the IP address when a new PaymentMethod is attached or the
       * address field on the customer is updated. We recommend against updating this field more
       * frequently since it could result in unexpected tax location/reporting outcomes.
       */
      @SerializedName("ip_address")
      Object ipAddress;

      private Tax(Map<String, Object> extraParams, Object ipAddress) {
        this.extraParams = extraParams;
        this.ipAddress = ipAddress;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private Object ipAddress;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceCreatePreviewParams.CustomerDetails.Tax build() {
          return new InvoiceCreatePreviewParams.CustomerDetails.Tax(
              this.extraParams, this.ipAddress);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link InvoiceCreatePreviewParams.CustomerDetails.Tax#extraParams} for the field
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
         * map. See {@link InvoiceCreatePreviewParams.CustomerDetails.Tax#extraParams} for the field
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
         * A recent IP address of the customer used for tax reporting and tax location inference.
         * Stripe recommends updating the IP address when a new PaymentMethod is attached or the
         * address field on the customer is updated. We recommend against updating this field more
         * frequently since it could result in unexpected tax location/reporting outcomes.
         */
        public Builder setIpAddress(String ipAddress) {
          this.ipAddress = ipAddress;
          return this;
        }

        /**
         * A recent IP address of the customer used for tax reporting and tax location inference.
         * Stripe recommends updating the IP address when a new PaymentMethod is attached or the
         * address field on the customer is updated. We recommend against updating this field more
         * frequently since it could result in unexpected tax location/reporting outcomes.
         */
        public Builder setIpAddress(EmptyParam ipAddress) {
          this.ipAddress = ipAddress;
          return this;
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class TaxId {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * <strong>Required.</strong> Type of the tax ID, one of {@code ad_nrt}, {@code ae_trn},
       * {@code al_tin}, {@code am_tin}, {@code ao_tin}, {@code ar_cuit}, {@code au_abn}, {@code
       * au_acn}, {@code au_arn}, {@code au_wpn}, {@code aw_tin}, {@code az_tin}, {@code ba_tin},
       * {@code bb_tin}, {@code bd_bin}, {@code bf_ifu}, {@code bg_uic}, {@code bh_vat}, {@code
       * bj_ifu}, {@code bo_tin}, {@code br_cnpj}, {@code br_cpf}, {@code bs_tin}, {@code bw_vat},
       * {@code by_tin}, {@code ca_bn}, {@code ca_gst_hst}, {@code ca_pst_bc}, {@code ca_pst_mb},
       * {@code ca_pst_sk}, {@code ca_qst}, {@code cd_nif}, {@code ch_uid}, {@code ch_vat}, {@code
       * ci_vat}, {@code cl_tin}, {@code cm_niu}, {@code cn_tin}, {@code co_nit}, {@code cr_tin},
       * {@code cv_nif}, {@code cz_dic}, {@code de_stn}, {@code do_rcn}, {@code ec_ruc}, {@code
       * eg_tin}, {@code es_cif}, {@code et_tin}, {@code eu_oss_vat}, {@code eu_vat}, {@code
       * fo_vat}, {@code fr_siren}, {@code fr_siret}, {@code fr_spi}, {@code gb_vat}, {@code
       * ge_vat}, {@code gh_tin}, {@code gi_tin}, {@code gn_nif}, {@code hk_br}, {@code hr_oib},
       * {@code hu_tin}, {@code ic_nif}, {@code id_npwp}, {@code il_vat}, {@code in_gst}, {@code
       * is_kt}, {@code is_vat}, {@code it_cf}, {@code jp_cn}, {@code jp_rn}, {@code jp_trn}, {@code
       * ke_pin}, {@code kg_tin}, {@code kh_tin}, {@code kr_brn}, {@code kz_bin}, {@code la_tin},
       * {@code li_uid}, {@code li_vat}, {@code lk_vat}, {@code ma_vat}, {@code md_cf}, {@code
       * md_vat}, {@code me_pib}, {@code mk_vat}, {@code mr_nif}, {@code mu_vat}, {@code mx_rfc},
       * {@code my_frp}, {@code my_itn}, {@code my_sst}, {@code mz_nuit}, {@code ng_tin}, {@code
       * no_vat}, {@code no_voec}, {@code np_pan}, {@code nz_bn}, {@code nz_gst}, {@code om_vat},
       * {@code pe_ruc}, {@code ph_tin}, {@code pl_nip}, {@code pt_nif}, {@code py_ruc}, {@code
       * ro_tin}, {@code rs_pib}, {@code ru_inn}, {@code ru_kpp}, {@code sa_vat}, {@code sg_gst},
       * {@code sg_uen}, {@code si_tin}, {@code sm_coe}, {@code sn_ninea}, {@code sr_fin}, {@code
       * sv_nit}, {@code th_vat}, {@code tj_tin}, {@code tr_tin}, {@code tt_bir}, {@code tt_vat},
       * {@code tw_vat}, {@code tz_vat}, {@code ua_vat}, {@code ug_tin}, {@code us_ein}, {@code
       * uy_ruc}, {@code uz_tin}, {@code uz_vat}, {@code ve_rif}, {@code vn_tin}, {@code za_vat},
       * {@code zm_tin}, or {@code zw_tin}
       */
      @SerializedName("type")
      Type type;

      /** <strong>Required.</strong> Value of the tax ID. */
      @SerializedName("value")
      String value;

      private TaxId(Map<String, Object> extraParams, Type type, String value) {
        this.extraParams = extraParams;
        this.type = type;
        this.value = value;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private Type type;

        private String value;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceCreatePreviewParams.CustomerDetails.TaxId build() {
          return new InvoiceCreatePreviewParams.CustomerDetails.TaxId(
              this.extraParams, this.type, this.value);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link InvoiceCreatePreviewParams.CustomerDetails.TaxId#extraParams} for the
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
         * map. See {@link InvoiceCreatePreviewParams.CustomerDetails.TaxId#extraParams} for the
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
         * <strong>Required.</strong> Type of the tax ID, one of {@code ad_nrt}, {@code ae_trn},
         * {@code al_tin}, {@code am_tin}, {@code ao_tin}, {@code ar_cuit}, {@code au_abn}, {@code
         * au_acn}, {@code au_arn}, {@code au_wpn}, {@code aw_tin}, {@code az_tin}, {@code ba_tin},
         * {@code bb_tin}, {@code bd_bin}, {@code bf_ifu}, {@code bg_uic}, {@code bh_vat}, {@code
         * bj_ifu}, {@code bo_tin}, {@code br_cnpj}, {@code br_cpf}, {@code bs_tin}, {@code bw_vat},
         * {@code by_tin}, {@code ca_bn}, {@code ca_gst_hst}, {@code ca_pst_bc}, {@code ca_pst_mb},
         * {@code ca_pst_sk}, {@code ca_qst}, {@code cd_nif}, {@code ch_uid}, {@code ch_vat}, {@code
         * ci_vat}, {@code cl_tin}, {@code cm_niu}, {@code cn_tin}, {@code co_nit}, {@code cr_tin},
         * {@code cv_nif}, {@code cz_dic}, {@code de_stn}, {@code do_rcn}, {@code ec_ruc}, {@code
         * eg_tin}, {@code es_cif}, {@code et_tin}, {@code eu_oss_vat}, {@code eu_vat}, {@code
         * fo_vat}, {@code fr_siren}, {@code fr_siret}, {@code fr_spi}, {@code gb_vat}, {@code
         * ge_vat}, {@code gh_tin}, {@code gi_tin}, {@code gn_nif}, {@code hk_br}, {@code hr_oib},
         * {@code hu_tin}, {@code ic_nif}, {@code id_npwp}, {@code il_vat}, {@code in_gst}, {@code
         * is_kt}, {@code is_vat}, {@code it_cf}, {@code jp_cn}, {@code jp_rn}, {@code jp_trn},
         * {@code ke_pin}, {@code kg_tin}, {@code kh_tin}, {@code kr_brn}, {@code kz_bin}, {@code
         * la_tin}, {@code li_uid}, {@code li_vat}, {@code lk_vat}, {@code ma_vat}, {@code md_cf},
         * {@code md_vat}, {@code me_pib}, {@code mk_vat}, {@code mr_nif}, {@code mu_vat}, {@code
         * mx_rfc}, {@code my_frp}, {@code my_itn}, {@code my_sst}, {@code mz_nuit}, {@code ng_tin},
         * {@code no_vat}, {@code no_voec}, {@code np_pan}, {@code nz_bn}, {@code nz_gst}, {@code
         * om_vat}, {@code pe_ruc}, {@code ph_tin}, {@code pl_nip}, {@code pt_nif}, {@code py_ruc},
         * {@code ro_tin}, {@code rs_pib}, {@code ru_inn}, {@code ru_kpp}, {@code sa_vat}, {@code
         * sg_gst}, {@code sg_uen}, {@code si_tin}, {@code sm_coe}, {@code sn_ninea}, {@code
         * sr_fin}, {@code sv_nit}, {@code th_vat}, {@code tj_tin}, {@code tr_tin}, {@code tt_bir},
         * {@code tt_vat}, {@code tw_vat}, {@code tz_vat}, {@code ua_vat}, {@code ug_tin}, {@code
         * us_ein}, {@code uy_ruc}, {@code uz_tin}, {@code uz_vat}, {@code ve_rif}, {@code vn_tin},
         * {@code za_vat}, {@code zm_tin}, or {@code zw_tin}
         */
        public Builder setType(InvoiceCreatePreviewParams.CustomerDetails.TaxId.Type type) {
          this.type = type;
          return this;
        }

        /** <strong>Required.</strong> Value of the tax ID. */
        public Builder setValue(String value) {
          this.value = value;
          return this;
        }
      }

      public enum Type implements ApiRequestParams.EnumParam {
        @SerializedName("ad_nrt")
        AD_NRT("ad_nrt"),

        @SerializedName("ae_trn")
        AE_TRN("ae_trn"),

        @SerializedName("al_tin")
        AL_TIN("al_tin"),

        @SerializedName("am_tin")
        AM_TIN("am_tin"),

        @SerializedName("ao_tin")
        AO_TIN("ao_tin"),

        @SerializedName("ar_cuit")
        AR_CUIT("ar_cuit"),

        @SerializedName("au_abn")
        AU_ABN("au_abn"),

        @SerializedName("au_acn")
        AU_ACN("au_acn"),

        @SerializedName("au_arn")
        AU_ARN("au_arn"),

        @SerializedName("au_wpn")
        AU_WPN("au_wpn"),

        @SerializedName("aw_tin")
        AW_TIN("aw_tin"),

        @SerializedName("az_tin")
        AZ_TIN("az_tin"),

        @SerializedName("ba_tin")
        BA_TIN("ba_tin"),

        @SerializedName("bb_tin")
        BB_TIN("bb_tin"),

        @SerializedName("bd_bin")
        BD_BIN("bd_bin"),

        @SerializedName("bf_ifu")
        BF_IFU("bf_ifu"),

        @SerializedName("bg_uic")
        BG_UIC("bg_uic"),

        @SerializedName("bh_vat")
        BH_VAT("bh_vat"),

        @SerializedName("bj_ifu")
        BJ_IFU("bj_ifu"),

        @SerializedName("bo_tin")
        BO_TIN("bo_tin"),

        @SerializedName("br_cnpj")
        BR_CNPJ("br_cnpj"),

        @SerializedName("br_cpf")
        BR_CPF("br_cpf"),

        @SerializedName("bs_tin")
        BS_TIN("bs_tin"),

        @SerializedName("bw_vat")
        BW_VAT("bw_vat"),

        @SerializedName("by_tin")
        BY_TIN("by_tin"),

        @SerializedName("ca_bn")
        CA_BN("ca_bn"),

        @SerializedName("ca_gst_hst")
        CA_GST_HST("ca_gst_hst"),

        @SerializedName("ca_pst_bc")
        CA_PST_BC("ca_pst_bc"),

        @SerializedName("ca_pst_mb")
        CA_PST_MB("ca_pst_mb"),

        @SerializedName("ca_pst_sk")
        CA_PST_SK("ca_pst_sk"),

        @SerializedName("ca_qst")
        CA_QST("ca_qst"),

        @SerializedName("cd_nif")
        CD_NIF("cd_nif"),

        @SerializedName("ch_uid")
        CH_UID("ch_uid"),

        @SerializedName("ch_vat")
        CH_VAT("ch_vat"),

        @SerializedName("ci_vat")
        CI_VAT("ci_vat"),

        @SerializedName("cl_tin")
        CL_TIN("cl_tin"),

        @SerializedName("cm_niu")
        CM_NIU("cm_niu"),

        @SerializedName("cn_tin")
        CN_TIN("cn_tin"),

        @SerializedName("co_nit")
        CO_NIT("co_nit"),

        @SerializedName("cr_tin")
        CR_TIN("cr_tin"),

        @SerializedName("cv_nif")
        CV_NIF("cv_nif"),

        @SerializedName("cz_dic")
        CZ_DIC("cz_dic"),

        @SerializedName("de_stn")
        DE_STN("de_stn"),

        @SerializedName("do_rcn")
        DO_RCN("do_rcn"),

        @SerializedName("ec_ruc")
        EC_RUC("ec_ruc"),

        @SerializedName("eg_tin")
        EG_TIN("eg_tin"),

        @SerializedName("es_cif")
        ES_CIF("es_cif"),

        @SerializedName("et_tin")
        ET_TIN("et_tin"),

        @SerializedName("eu_oss_vat")
        EU_OSS_VAT("eu_oss_vat"),

        @SerializedName("eu_vat")
        EU_VAT("eu_vat"),

        @SerializedName("fo_vat")
        FO_VAT("fo_vat"),

        @SerializedName("fr_siren")
        FR_SIREN("fr_siren"),

        @SerializedName("fr_siret")
        FR_SIRET("fr_siret"),

        @SerializedName("fr_spi")
        FR_SPI("fr_spi"),

        @SerializedName("gb_vat")
        GB_VAT("gb_vat"),

        @SerializedName("ge_vat")
        GE_VAT("ge_vat"),

        @SerializedName("gh_tin")
        GH_TIN("gh_tin"),

        @SerializedName("gi_tin")
        GI_TIN("gi_tin"),

        @SerializedName("gn_nif")
        GN_NIF("gn_nif"),

        @SerializedName("hk_br")
        HK_BR("hk_br"),

        @SerializedName("hr_oib")
        HR_OIB("hr_oib"),

        @SerializedName("hu_tin")
        HU_TIN("hu_tin"),

        @SerializedName("ic_nif")
        IC_NIF("ic_nif"),

        @SerializedName("id_npwp")
        ID_NPWP("id_npwp"),

        @SerializedName("il_vat")
        IL_VAT("il_vat"),

        @SerializedName("in_gst")
        IN_GST("in_gst"),

        @SerializedName("is_kt")
        IS_KT("is_kt"),

        @SerializedName("is_vat")
        IS_VAT("is_vat"),

        @SerializedName("it_cf")
        IT_CF("it_cf"),

        @SerializedName("jp_cn")
        JP_CN("jp_cn"),

        @SerializedName("jp_rn")
        JP_RN("jp_rn"),

        @SerializedName("jp_trn")
        JP_TRN("jp_trn"),

        @SerializedName("ke_pin")
        KE_PIN("ke_pin"),

        @SerializedName("kg_tin")
        KG_TIN("kg_tin"),

        @SerializedName("kh_tin")
        KH_TIN("kh_tin"),

        @SerializedName("kr_brn")
        KR_BRN("kr_brn"),

        @SerializedName("kz_bin")
        KZ_BIN("kz_bin"),

        @SerializedName("la_tin")
        LA_TIN("la_tin"),

        @SerializedName("li_uid")
        LI_UID("li_uid"),

        @SerializedName("li_vat")
        LI_VAT("li_vat"),

        @SerializedName("lk_vat")
        LK_VAT("lk_vat"),

        @SerializedName("ma_vat")
        MA_VAT("ma_vat"),

        @SerializedName("md_cf")
        MD_CF("md_cf"),

        @SerializedName("md_vat")
        MD_VAT("md_vat"),

        @SerializedName("me_pib")
        ME_PIB("me_pib"),

        @SerializedName("mk_vat")
        MK_VAT("mk_vat"),

        @SerializedName("mr_nif")
        MR_NIF("mr_nif"),

        @SerializedName("mu_vat")
        MU_VAT("mu_vat"),

        @SerializedName("mx_rfc")
        MX_RFC("mx_rfc"),

        @SerializedName("my_frp")
        MY_FRP("my_frp"),

        @SerializedName("my_itn")
        MY_ITN("my_itn"),

        @SerializedName("my_sst")
        MY_SST("my_sst"),

        @SerializedName("mz_nuit")
        MZ_NUIT("mz_nuit"),

        @SerializedName("ng_tin")
        NG_TIN("ng_tin"),

        @SerializedName("no_vat")
        NO_VAT("no_vat"),

        @SerializedName("no_voec")
        NO_VOEC("no_voec"),

        @SerializedName("np_pan")
        NP_PAN("np_pan"),

        @SerializedName("nz_bn")
        NZ_BN("nz_bn"),

        @SerializedName("nz_gst")
        NZ_GST("nz_gst"),

        @SerializedName("om_vat")
        OM_VAT("om_vat"),

        @SerializedName("pe_ruc")
        PE_RUC("pe_ruc"),

        @SerializedName("ph_tin")
        PH_TIN("ph_tin"),

        @SerializedName("pl_nip")
        PL_NIP("pl_nip"),

        @SerializedName("pt_nif")
        PT_NIF("pt_nif"),

        @SerializedName("py_ruc")
        PY_RUC("py_ruc"),

        @SerializedName("ro_tin")
        RO_TIN("ro_tin"),

        @SerializedName("rs_pib")
        RS_PIB("rs_pib"),

        @SerializedName("ru_inn")
        RU_INN("ru_inn"),

        @SerializedName("ru_kpp")
        RU_KPP("ru_kpp"),

        @SerializedName("sa_vat")
        SA_VAT("sa_vat"),

        @SerializedName("sg_gst")
        SG_GST("sg_gst"),

        @SerializedName("sg_uen")
        SG_UEN("sg_uen"),

        @SerializedName("si_tin")
        SI_TIN("si_tin"),

        @SerializedName("sm_coe")
        SM_COE("sm_coe"),

        @SerializedName("sn_ninea")
        SN_NINEA("sn_ninea"),

        @SerializedName("sr_fin")
        SR_FIN("sr_fin"),

        @SerializedName("sv_nit")
        SV_NIT("sv_nit"),

        @SerializedName("th_vat")
        TH_VAT("th_vat"),

        @SerializedName("tj_tin")
        TJ_TIN("tj_tin"),

        @SerializedName("tr_tin")
        TR_TIN("tr_tin"),

        @SerializedName("tt_bir")
        TT_BIR("tt_bir"),

        @SerializedName("tt_vat")
        TT_VAT("tt_vat"),

        @SerializedName("tw_vat")
        TW_VAT("tw_vat"),

        @SerializedName("tz_vat")
        TZ_VAT("tz_vat"),

        @SerializedName("ua_vat")
        UA_VAT("ua_vat"),

        @SerializedName("ug_tin")
        UG_TIN("ug_tin"),

        @SerializedName("us_ein")
        US_EIN("us_ein"),

        @SerializedName("uy_ruc")
        UY_RUC("uy_ruc"),

        @SerializedName("uz_tin")
        UZ_TIN("uz_tin"),

        @SerializedName("uz_vat")
        UZ_VAT("uz_vat"),

        @SerializedName("ve_rif")
        VE_RIF("ve_rif"),

        @SerializedName("vn_tin")
        VN_TIN("vn_tin"),

        @SerializedName("za_vat")
        ZA_VAT("za_vat"),

        @SerializedName("zm_tin")
        ZM_TIN("zm_tin"),

        @SerializedName("zw_tin")
        ZW_TIN("zw_tin");

        @Getter(onMethod_ = {@Override})
        private final String value;

        Type(String value) {
          this.value = value;
        }
      }
    }

    public enum TaxExempt implements ApiRequestParams.EnumParam {
      @SerializedName("exempt")
      EXEMPT("exempt"),

      @SerializedName("none")
      NONE("none"),

      @SerializedName("reverse")
      REVERSE("reverse");

      @Getter(onMethod_ = {@Override})
      private final String value;

      TaxExempt(String value) {
        this.value = value;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class Discount {
    /** ID of the coupon to create a new discount for. */
    @SerializedName("coupon")
    String coupon;

    /** ID of an existing discount on the object (or one of its ancestors) to reuse. */
    @SerializedName("discount")
    String discount;

    /** Details to determine how long the discount should be applied for. */
    @SerializedName("discount_end")
    DiscountEnd discountEnd;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** ID of the promotion code to create a new discount for. */
    @SerializedName("promotion_code")
    String promotionCode;

    /** Settings for discount application including service period anchoring. */
    @SerializedName("settings")
    Settings settings;

    private Discount(
        String coupon,
        String discount,
        DiscountEnd discountEnd,
        Map<String, Object> extraParams,
        String promotionCode,
        Settings settings) {
      this.coupon = coupon;
      this.discount = discount;
      this.discountEnd = discountEnd;
      this.extraParams = extraParams;
      this.promotionCode = promotionCode;
      this.settings = settings;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private String coupon;

      private String discount;

      private DiscountEnd discountEnd;

      private Map<String, Object> extraParams;

      private String promotionCode;

      private Settings settings;

      /** Finalize and obtain parameter instance from this builder. */
      public InvoiceCreatePreviewParams.Discount build() {
        return new InvoiceCreatePreviewParams.Discount(
            this.coupon,
            this.discount,
            this.discountEnd,
            this.extraParams,
            this.promotionCode,
            this.settings);
      }

      /** ID of the coupon to create a new discount for. */
      public Builder setCoupon(String coupon) {
        this.coupon = coupon;
        return this;
      }

      /** ID of an existing discount on the object (or one of its ancestors) to reuse. */
      public Builder setDiscount(String discount) {
        this.discount = discount;
        return this;
      }

      /** Details to determine how long the discount should be applied for. */
      public Builder setDiscountEnd(InvoiceCreatePreviewParams.Discount.DiscountEnd discountEnd) {
        this.discountEnd = discountEnd;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * InvoiceCreatePreviewParams.Discount#extraParams} for the field documentation.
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
       * See {@link InvoiceCreatePreviewParams.Discount#extraParams} for the field documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** ID of the promotion code to create a new discount for. */
      public Builder setPromotionCode(String promotionCode) {
        this.promotionCode = promotionCode;
        return this;
      }

      /** Settings for discount application including service period anchoring. */
      public Builder setSettings(InvoiceCreatePreviewParams.Discount.Settings settings) {
        this.settings = settings;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class DiscountEnd {
      /** Time span for the redeemed discount. */
      @SerializedName("duration")
      Duration duration;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** A precise Unix timestamp for the discount to end. Must be in the future. */
      @SerializedName("timestamp")
      Long timestamp;

      /**
       * <strong>Required.</strong> The type of calculation made to determine when the discount
       * ends.
       */
      @SerializedName("type")
      Type type;

      private DiscountEnd(
          Duration duration, Map<String, Object> extraParams, Long timestamp, Type type) {
        this.duration = duration;
        this.extraParams = extraParams;
        this.timestamp = timestamp;
        this.type = type;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Duration duration;

        private Map<String, Object> extraParams;

        private Long timestamp;

        private Type type;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceCreatePreviewParams.Discount.DiscountEnd build() {
          return new InvoiceCreatePreviewParams.Discount.DiscountEnd(
              this.duration, this.extraParams, this.timestamp, this.type);
        }

        /** Time span for the redeemed discount. */
        public Builder setDuration(
            InvoiceCreatePreviewParams.Discount.DiscountEnd.Duration duration) {
          this.duration = duration;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link InvoiceCreatePreviewParams.Discount.DiscountEnd#extraParams} for the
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
         * map. See {@link InvoiceCreatePreviewParams.Discount.DiscountEnd#extraParams} for the
         * field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** A precise Unix timestamp for the discount to end. Must be in the future. */
        public Builder setTimestamp(Long timestamp) {
          this.timestamp = timestamp;
          return this;
        }

        /**
         * <strong>Required.</strong> The type of calculation made to determine when the discount
         * ends.
         */
        public Builder setType(InvoiceCreatePreviewParams.Discount.DiscountEnd.Type type) {
          this.type = type;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Duration {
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
         * <strong>Required.</strong> Specifies a type of interval unit. Either {@code day}, {@code
         * week}, {@code month} or {@code year}.
         */
        @SerializedName("interval")
        Interval interval;

        /**
         * <strong>Required.</strong> The number of intervals, as an whole number greater than 0.
         * Stripe multiplies this by the interval type to get the overall duration.
         */
        @SerializedName("interval_count")
        Long intervalCount;

        private Duration(Map<String, Object> extraParams, Interval interval, Long intervalCount) {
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
          public InvoiceCreatePreviewParams.Discount.DiscountEnd.Duration build() {
            return new InvoiceCreatePreviewParams.Discount.DiscountEnd.Duration(
                this.extraParams, this.interval, this.intervalCount);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link InvoiceCreatePreviewParams.Discount.DiscountEnd.Duration#extraParams}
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
           * map. See {@link InvoiceCreatePreviewParams.Discount.DiscountEnd.Duration#extraParams}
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
           * <strong>Required.</strong> Specifies a type of interval unit. Either {@code day},
           * {@code week}, {@code month} or {@code year}.
           */
          public Builder setInterval(
              InvoiceCreatePreviewParams.Discount.DiscountEnd.Duration.Interval interval) {
            this.interval = interval;
            return this;
          }

          /**
           * <strong>Required.</strong> The number of intervals, as an whole number greater than 0.
           * Stripe multiplies this by the interval type to get the overall duration.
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

      public enum Type implements ApiRequestParams.EnumParam {
        @SerializedName("duration")
        DURATION("duration"),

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
    public static class Settings {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** Configures service period cycle anchoring. */
      @SerializedName("service_period_anchor_config")
      ServicePeriodAnchorConfig servicePeriodAnchorConfig;

      /**
       * The start date of the discount's service period when applying a coupon or promotion code
       * with a service period duration. Defaults to {@code now} if omitted.
       */
      @SerializedName("start_date")
      StartDate startDate;

      private Settings(
          Map<String, Object> extraParams,
          ServicePeriodAnchorConfig servicePeriodAnchorConfig,
          StartDate startDate) {
        this.extraParams = extraParams;
        this.servicePeriodAnchorConfig = servicePeriodAnchorConfig;
        this.startDate = startDate;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private ServicePeriodAnchorConfig servicePeriodAnchorConfig;

        private StartDate startDate;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceCreatePreviewParams.Discount.Settings build() {
          return new InvoiceCreatePreviewParams.Discount.Settings(
              this.extraParams, this.servicePeriodAnchorConfig, this.startDate);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link InvoiceCreatePreviewParams.Discount.Settings#extraParams} for the field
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
         * map. See {@link InvoiceCreatePreviewParams.Discount.Settings#extraParams} for the field
         * documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** Configures service period cycle anchoring. */
        public Builder setServicePeriodAnchorConfig(
            InvoiceCreatePreviewParams.Discount.Settings.ServicePeriodAnchorConfig
                servicePeriodAnchorConfig) {
          this.servicePeriodAnchorConfig = servicePeriodAnchorConfig;
          return this;
        }

        /**
         * The start date of the discount's service period when applying a coupon or promotion code
         * with a service period duration. Defaults to {@code now} if omitted.
         */
        public Builder setStartDate(
            InvoiceCreatePreviewParams.Discount.Settings.StartDate startDate) {
          this.startDate = startDate;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class ServicePeriodAnchorConfig {
        /** Anchor the service period to a custom date. Type must be {@code custom} to specify. */
        @SerializedName("custom")
        Custom custom;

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
         * The type of service period anchor config. Defaults to {@code
         * subscription_service_cycle_anchor} if omitted.
         */
        @SerializedName("type")
        Type type;

        private ServicePeriodAnchorConfig(
            Custom custom, Map<String, Object> extraParams, Type type) {
          this.custom = custom;
          this.extraParams = extraParams;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Custom custom;

          private Map<String, Object> extraParams;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.Discount.Settings.ServicePeriodAnchorConfig build() {
            return new InvoiceCreatePreviewParams.Discount.Settings.ServicePeriodAnchorConfig(
                this.custom, this.extraParams, this.type);
          }

          /** Anchor the service period to a custom date. Type must be {@code custom} to specify. */
          public Builder setCustom(
              InvoiceCreatePreviewParams.Discount.Settings.ServicePeriodAnchorConfig.Custom
                  custom) {
            this.custom = custom;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.Discount.Settings.ServicePeriodAnchorConfig#extraParams} for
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
           * map. See {@link
           * InvoiceCreatePreviewParams.Discount.Settings.ServicePeriodAnchorConfig#extraParams} for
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
           * The type of service period anchor config. Defaults to {@code
           * subscription_service_cycle_anchor} if omitted.
           */
          public Builder setType(
              InvoiceCreatePreviewParams.Discount.Settings.ServicePeriodAnchorConfig.Type type) {
            this.type = type;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Custom {
          /**
           * <strong>Required.</strong> The day of the month the anchor should be. Ranges from 1 to
           * 31.
           */
          @SerializedName("day_of_month")
          Long dayOfMonth;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** The hour of the day the anchor should be. Ranges from 0 to 23. */
          @SerializedName("hour")
          Long hour;

          /** The minute of the hour the anchor should be. Ranges from 0 to 59. */
          @SerializedName("minute")
          Long minute;

          /** The month to start full cycle periods. Ranges from 1 to 12. */
          @SerializedName("month")
          Long month;

          /** The second of the minute the anchor should be. Ranges from 0 to 59. */
          @SerializedName("second")
          Long second;

          private Custom(
              Long dayOfMonth,
              Map<String, Object> extraParams,
              Long hour,
              Long minute,
              Long month,
              Long second) {
            this.dayOfMonth = dayOfMonth;
            this.extraParams = extraParams;
            this.hour = hour;
            this.minute = minute;
            this.month = month;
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

            private Long month;

            private Long second;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.Discount.Settings.ServicePeriodAnchorConfig.Custom
                build() {
              return new InvoiceCreatePreviewParams.Discount.Settings.ServicePeriodAnchorConfig
                  .Custom(
                  this.dayOfMonth,
                  this.extraParams,
                  this.hour,
                  this.minute,
                  this.month,
                  this.second);
            }

            /**
             * <strong>Required.</strong> The day of the month the anchor should be. Ranges from 1
             * to 31.
             */
            public Builder setDayOfMonth(Long dayOfMonth) {
              this.dayOfMonth = dayOfMonth;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.Discount.Settings.ServicePeriodAnchorConfig.Custom#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.Discount.Settings.ServicePeriodAnchorConfig.Custom#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** The hour of the day the anchor should be. Ranges from 0 to 23. */
            public Builder setHour(Long hour) {
              this.hour = hour;
              return this;
            }

            /** The minute of the hour the anchor should be. Ranges from 0 to 59. */
            public Builder setMinute(Long minute) {
              this.minute = minute;
              return this;
            }

            /** The month to start full cycle periods. Ranges from 1 to 12. */
            public Builder setMonth(Long month) {
              this.month = month;
              return this;
            }

            /** The second of the minute the anchor should be. Ranges from 0 to 59. */
            public Builder setSecond(Long second) {
              this.second = second;
              return this;
            }
          }
        }

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("custom")
          CUSTOM("custom"),

          @SerializedName("subscription_service_cycle_anchor")
          SUBSCRIPTION_SERVICE_CYCLE_ANCHOR("subscription_service_cycle_anchor");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Type(String value) {
            this.value = value;
          }
        }
      }

      public enum StartDate implements ApiRequestParams.EnumParam {
        @SerializedName("current_period_end")
        CURRENT_PERIOD_END("current_period_end"),

        @SerializedName("current_period_start")
        CURRENT_PERIOD_START("current_period_start"),

        @SerializedName("now")
        NOW("now");

        @Getter(onMethod_ = {@Override})
        private final String value;

        StartDate(String value) {
          this.value = value;
        }
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class InvoiceItem {
    /** The integer amount in cents (or local equivalent) of previewed invoice item. */
    @SerializedName("amount")
    Long amount;

    /**
     * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency
     * code</a>, in lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported
     * currency</a>. Only applicable to new invoice items.
     */
    @SerializedName("currency")
    String currency;

    /**
     * An arbitrary string which you can attach to the invoice item. The description is displayed in
     * the invoice for easy tracking.
     */
    @SerializedName("description")
    String description;

    /**
     * Explicitly controls whether discounts apply to this invoice item. Defaults to true, except
     * for negative invoice items.
     */
    @SerializedName("discountable")
    Boolean discountable;

    /** The coupons to redeem into discounts for the invoice item in the preview. */
    @SerializedName("discounts")
    Object discounts;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /**
     * The ID of the invoice item to update in preview. If not specified, a new invoice item will be
     * added to the preview of the upcoming invoice.
     */
    @SerializedName("invoiceitem")
    String invoiceitem;

    /**
     * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can attach
     * to an object. This can be useful for storing additional information about the object in a
     * structured format. Individual keys can be unset by posting an empty value to them. All keys
     * can be unset by posting an empty value to {@code metadata}.
     */
    @SerializedName("metadata")
    Object metadata;

    /**
     * The period associated with this invoice item. When set to different values, the period will
     * be rendered on the invoice. If you have <a
     * href="https://docs.stripe.com/revenue-recognition">Stripe Revenue Recognition</a> enabled,
     * the period will be used to recognize and defer revenue. See the <a
     * href="https://docs.stripe.com/revenue-recognition/methodology/subscriptions-and-invoicing">Revenue
     * Recognition documentation</a> for details.
     */
    @SerializedName("period")
    Period period;

    /** The ID of the price object. */
    @SerializedName("price")
    String price;

    /**
     * Data used to generate a new <a href="https://docs.stripe.com/api/prices">Price</a> object
     * inline.
     */
    @SerializedName("price_data")
    PriceData priceData;

    /**
     * Non-negative integer. The quantity of units for the invoice item. Use {@code
     * quantity_decimal} instead to provide decimal precision. This field will be deprecated in
     * favor of {@code quantity_decimal} in a future version.
     */
    @SerializedName("quantity")
    Long quantity;

    /**
     * Non-negative decimal with at most 12 decimal places. The quantity of units for the invoice
     * item.
     */
    @SerializedName("quantity_decimal")
    BigDecimal quantityDecimal;

    /**
     * Only required if a <a
     * href="https://docs.stripe.com/tax/products-prices-tax-codes-tax-behavior#set-default-tax-behavior">default
     * tax behavior</a> was not provided in the Stripe Tax settings. Specifies whether the price is
     * considered inclusive of taxes or exclusive of taxes. One of {@code inclusive}, {@code
     * exclusive}, or {@code unspecified}. Once specified as either {@code inclusive} or {@code
     * exclusive}, it cannot be changed.
     */
    @SerializedName("tax_behavior")
    TaxBehavior taxBehavior;

    /** A <a href="https://docs.stripe.com/tax/tax-categories">tax code</a> ID. */
    @SerializedName("tax_code")
    Object taxCode;

    /**
     * The tax rates that apply to the item. When set, any {@code default_tax_rates} do not apply to
     * this item.
     */
    @SerializedName("tax_rates")
    Object taxRates;

    /**
     * The integer unit amount in cents (or local equivalent) of the charge to be applied to the
     * upcoming invoice. This unit_amount will be multiplied by the quantity to get the full amount.
     * If you want to apply a credit to the customer's account, pass a negative unit_amount.
     */
    @SerializedName("unit_amount")
    Long unitAmount;

    /**
     * Same as {@code unit_amount}, but accepts a decimal value in cents (or local equivalent) with
     * at most 12 decimal places. Only one of {@code unit_amount} and {@code unit_amount_decimal}
     * can be set.
     */
    @SerializedName("unit_amount_decimal")
    BigDecimal unitAmountDecimal;

    private InvoiceItem(
        Long amount,
        String currency,
        String description,
        Boolean discountable,
        Object discounts,
        Map<String, Object> extraParams,
        String invoiceitem,
        Object metadata,
        Period period,
        String price,
        PriceData priceData,
        Long quantity,
        BigDecimal quantityDecimal,
        TaxBehavior taxBehavior,
        Object taxCode,
        Object taxRates,
        Long unitAmount,
        BigDecimal unitAmountDecimal) {
      this.amount = amount;
      this.currency = currency;
      this.description = description;
      this.discountable = discountable;
      this.discounts = discounts;
      this.extraParams = extraParams;
      this.invoiceitem = invoiceitem;
      this.metadata = metadata;
      this.period = period;
      this.price = price;
      this.priceData = priceData;
      this.quantity = quantity;
      this.quantityDecimal = quantityDecimal;
      this.taxBehavior = taxBehavior;
      this.taxCode = taxCode;
      this.taxRates = taxRates;
      this.unitAmount = unitAmount;
      this.unitAmountDecimal = unitAmountDecimal;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Long amount;

      private String currency;

      private String description;

      private Boolean discountable;

      private Object discounts;

      private Map<String, Object> extraParams;

      private String invoiceitem;

      private Object metadata;

      private Period period;

      private String price;

      private PriceData priceData;

      private Long quantity;

      private BigDecimal quantityDecimal;

      private TaxBehavior taxBehavior;

      private Object taxCode;

      private Object taxRates;

      private Long unitAmount;

      private BigDecimal unitAmountDecimal;

      /** Finalize and obtain parameter instance from this builder. */
      public InvoiceCreatePreviewParams.InvoiceItem build() {
        return new InvoiceCreatePreviewParams.InvoiceItem(
            this.amount,
            this.currency,
            this.description,
            this.discountable,
            this.discounts,
            this.extraParams,
            this.invoiceitem,
            this.metadata,
            this.period,
            this.price,
            this.priceData,
            this.quantity,
            this.quantityDecimal,
            this.taxBehavior,
            this.taxCode,
            this.taxRates,
            this.unitAmount,
            this.unitAmountDecimal);
      }

      /** The integer amount in cents (or local equivalent) of previewed invoice item. */
      public Builder setAmount(Long amount) {
        this.amount = amount;
        return this;
      }

      /**
       * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency
       * code</a>, in lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported
       * currency</a>. Only applicable to new invoice items.
       */
      public Builder setCurrency(String currency) {
        this.currency = currency;
        return this;
      }

      /**
       * An arbitrary string which you can attach to the invoice item. The description is displayed
       * in the invoice for easy tracking.
       */
      public Builder setDescription(String description) {
        this.description = description;
        return this;
      }

      /**
       * Explicitly controls whether discounts apply to this invoice item. Defaults to true, except
       * for negative invoice items.
       */
      public Builder setDiscountable(Boolean discountable) {
        this.discountable = discountable;
        return this;
      }

      /**
       * Add an element to `discounts` list. A list is initialized for the first `add/addAll` call,
       * and subsequent calls adds additional elements to the original list. See {@link
       * InvoiceCreatePreviewParams.InvoiceItem#discounts} for the field documentation.
       */
      @SuppressWarnings("unchecked")
      public Builder addDiscount(InvoiceCreatePreviewParams.InvoiceItem.Discount element) {
        if (this.discounts == null || this.discounts instanceof EmptyParam) {
          this.discounts = new ArrayList<InvoiceCreatePreviewParams.InvoiceItem.Discount>();
        }
        ((List<InvoiceCreatePreviewParams.InvoiceItem.Discount>) this.discounts).add(element);
        return this;
      }

      /**
       * Add all elements to `discounts` list. A list is initialized for the first `add/addAll`
       * call, and subsequent calls adds additional elements to the original list. See {@link
       * InvoiceCreatePreviewParams.InvoiceItem#discounts} for the field documentation.
       */
      @SuppressWarnings("unchecked")
      public Builder addAllDiscount(
          List<InvoiceCreatePreviewParams.InvoiceItem.Discount> elements) {
        if (this.discounts == null || this.discounts instanceof EmptyParam) {
          this.discounts = new ArrayList<InvoiceCreatePreviewParams.InvoiceItem.Discount>();
        }
        ((List<InvoiceCreatePreviewParams.InvoiceItem.Discount>) this.discounts).addAll(elements);
        return this;
      }

      /** The coupons to redeem into discounts for the invoice item in the preview. */
      public Builder setDiscounts(EmptyParam discounts) {
        this.discounts = discounts;
        return this;
      }

      /** The coupons to redeem into discounts for the invoice item in the preview. */
      public Builder setDiscounts(List<InvoiceCreatePreviewParams.InvoiceItem.Discount> discounts) {
        this.discounts = discounts;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * InvoiceCreatePreviewParams.InvoiceItem#extraParams} for the field documentation.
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
       * See {@link InvoiceCreatePreviewParams.InvoiceItem#extraParams} for the field documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /**
       * The ID of the invoice item to update in preview. If not specified, a new invoice item will
       * be added to the preview of the upcoming invoice.
       */
      public Builder setInvoiceitem(String invoiceitem) {
        this.invoiceitem = invoiceitem;
        return this;
      }

      /**
       * Add a key/value pair to `metadata` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * InvoiceCreatePreviewParams.InvoiceItem#metadata} for the field documentation.
       */
      @SuppressWarnings("unchecked")
      public Builder putMetadata(String key, String value) {
        if (this.metadata == null || this.metadata instanceof EmptyParam) {
          this.metadata = new HashMap<String, String>();
        }
        ((Map<String, String>) this.metadata).put(key, value);
        return this;
      }

      /**
       * Add all map key/value pairs to `metadata` map. A map is initialized for the first
       * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
       * See {@link InvoiceCreatePreviewParams.InvoiceItem#metadata} for the field documentation.
       */
      @SuppressWarnings("unchecked")
      public Builder putAllMetadata(Map<String, String> map) {
        if (this.metadata == null || this.metadata instanceof EmptyParam) {
          this.metadata = new HashMap<String, String>();
        }
        ((Map<String, String>) this.metadata).putAll(map);
        return this;
      }

      /**
       * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can
       * attach to an object. This can be useful for storing additional information about the object
       * in a structured format. Individual keys can be unset by posting an empty value to them. All
       * keys can be unset by posting an empty value to {@code metadata}.
       */
      public Builder setMetadata(EmptyParam metadata) {
        this.metadata = metadata;
        return this;
      }

      /**
       * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can
       * attach to an object. This can be useful for storing additional information about the object
       * in a structured format. Individual keys can be unset by posting an empty value to them. All
       * keys can be unset by posting an empty value to {@code metadata}.
       */
      public Builder setMetadata(Map<String, String> metadata) {
        this.metadata = metadata;
        return this;
      }

      /**
       * The period associated with this invoice item. When set to different values, the period will
       * be rendered on the invoice. If you have <a
       * href="https://docs.stripe.com/revenue-recognition">Stripe Revenue Recognition</a> enabled,
       * the period will be used to recognize and defer revenue. See the <a
       * href="https://docs.stripe.com/revenue-recognition/methodology/subscriptions-and-invoicing">Revenue
       * Recognition documentation</a> for details.
       */
      public Builder setPeriod(InvoiceCreatePreviewParams.InvoiceItem.Period period) {
        this.period = period;
        return this;
      }

      /** The ID of the price object. */
      public Builder setPrice(String price) {
        this.price = price;
        return this;
      }

      /**
       * Data used to generate a new <a href="https://docs.stripe.com/api/prices">Price</a> object
       * inline.
       */
      public Builder setPriceData(InvoiceCreatePreviewParams.InvoiceItem.PriceData priceData) {
        this.priceData = priceData;
        return this;
      }

      /**
       * Non-negative integer. The quantity of units for the invoice item. Use {@code
       * quantity_decimal} instead to provide decimal precision. This field will be deprecated in
       * favor of {@code quantity_decimal} in a future version.
       */
      public Builder setQuantity(Long quantity) {
        this.quantity = quantity;
        return this;
      }

      /**
       * Non-negative decimal with at most 12 decimal places. The quantity of units for the invoice
       * item.
       */
      public Builder setQuantityDecimal(BigDecimal quantityDecimal) {
        this.quantityDecimal = quantityDecimal;
        return this;
      }

      /**
       * Only required if a <a
       * href="https://docs.stripe.com/tax/products-prices-tax-codes-tax-behavior#set-default-tax-behavior">default
       * tax behavior</a> was not provided in the Stripe Tax settings. Specifies whether the price
       * is considered inclusive of taxes or exclusive of taxes. One of {@code inclusive}, {@code
       * exclusive}, or {@code unspecified}. Once specified as either {@code inclusive} or {@code
       * exclusive}, it cannot be changed.
       */
      public Builder setTaxBehavior(
          InvoiceCreatePreviewParams.InvoiceItem.TaxBehavior taxBehavior) {
        this.taxBehavior = taxBehavior;
        return this;
      }

      /** A <a href="https://docs.stripe.com/tax/tax-categories">tax code</a> ID. */
      public Builder setTaxCode(String taxCode) {
        this.taxCode = taxCode;
        return this;
      }

      /** A <a href="https://docs.stripe.com/tax/tax-categories">tax code</a> ID. */
      public Builder setTaxCode(EmptyParam taxCode) {
        this.taxCode = taxCode;
        return this;
      }

      /**
       * Add an element to `taxRates` list. A list is initialized for the first `add/addAll` call,
       * and subsequent calls adds additional elements to the original list. See {@link
       * InvoiceCreatePreviewParams.InvoiceItem#taxRates} for the field documentation.
       */
      @SuppressWarnings("unchecked")
      public Builder addTaxRate(String element) {
        if (this.taxRates == null || this.taxRates instanceof EmptyParam) {
          this.taxRates = new ArrayList<String>();
        }
        ((List<String>) this.taxRates).add(element);
        return this;
      }

      /**
       * Add all elements to `taxRates` list. A list is initialized for the first `add/addAll` call,
       * and subsequent calls adds additional elements to the original list. See {@link
       * InvoiceCreatePreviewParams.InvoiceItem#taxRates} for the field documentation.
       */
      @SuppressWarnings("unchecked")
      public Builder addAllTaxRate(List<String> elements) {
        if (this.taxRates == null || this.taxRates instanceof EmptyParam) {
          this.taxRates = new ArrayList<String>();
        }
        ((List<String>) this.taxRates).addAll(elements);
        return this;
      }

      /**
       * The tax rates that apply to the item. When set, any {@code default_tax_rates} do not apply
       * to this item.
       */
      public Builder setTaxRates(EmptyParam taxRates) {
        this.taxRates = taxRates;
        return this;
      }

      /**
       * The tax rates that apply to the item. When set, any {@code default_tax_rates} do not apply
       * to this item.
       */
      public Builder setTaxRates(List<String> taxRates) {
        this.taxRates = taxRates;
        return this;
      }

      /**
       * The integer unit amount in cents (or local equivalent) of the charge to be applied to the
       * upcoming invoice. This unit_amount will be multiplied by the quantity to get the full
       * amount. If you want to apply a credit to the customer's account, pass a negative
       * unit_amount.
       */
      public Builder setUnitAmount(Long unitAmount) {
        this.unitAmount = unitAmount;
        return this;
      }

      /**
       * Same as {@code unit_amount}, but accepts a decimal value in cents (or local equivalent)
       * with at most 12 decimal places. Only one of {@code unit_amount} and {@code
       * unit_amount_decimal} can be set.
       */
      public Builder setUnitAmountDecimal(BigDecimal unitAmountDecimal) {
        this.unitAmountDecimal = unitAmountDecimal;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Discount {
      /** ID of the coupon to create a new discount for. */
      @SerializedName("coupon")
      String coupon;

      /** ID of an existing discount on the object (or one of its ancestors) to reuse. */
      @SerializedName("discount")
      String discount;

      /** Details to determine how long the discount should be applied for. */
      @SerializedName("discount_end")
      DiscountEnd discountEnd;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** ID of the promotion code to create a new discount for. */
      @SerializedName("promotion_code")
      String promotionCode;

      private Discount(
          String coupon,
          String discount,
          DiscountEnd discountEnd,
          Map<String, Object> extraParams,
          String promotionCode) {
        this.coupon = coupon;
        this.discount = discount;
        this.discountEnd = discountEnd;
        this.extraParams = extraParams;
        this.promotionCode = promotionCode;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private String coupon;

        private String discount;

        private DiscountEnd discountEnd;

        private Map<String, Object> extraParams;

        private String promotionCode;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceCreatePreviewParams.InvoiceItem.Discount build() {
          return new InvoiceCreatePreviewParams.InvoiceItem.Discount(
              this.coupon, this.discount, this.discountEnd, this.extraParams, this.promotionCode);
        }

        /** ID of the coupon to create a new discount for. */
        public Builder setCoupon(String coupon) {
          this.coupon = coupon;
          return this;
        }

        /** ID of an existing discount on the object (or one of its ancestors) to reuse. */
        public Builder setDiscount(String discount) {
          this.discount = discount;
          return this;
        }

        /** Details to determine how long the discount should be applied for. */
        public Builder setDiscountEnd(
            InvoiceCreatePreviewParams.InvoiceItem.Discount.DiscountEnd discountEnd) {
          this.discountEnd = discountEnd;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link InvoiceCreatePreviewParams.InvoiceItem.Discount#extraParams} for the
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
         * map. See {@link InvoiceCreatePreviewParams.InvoiceItem.Discount#extraParams} for the
         * field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** ID of the promotion code to create a new discount for. */
        public Builder setPromotionCode(String promotionCode) {
          this.promotionCode = promotionCode;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class DiscountEnd {
        /** Time span for the redeemed discount. */
        @SerializedName("duration")
        Duration duration;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** A precise Unix timestamp for the discount to end. Must be in the future. */
        @SerializedName("timestamp")
        Long timestamp;

        /**
         * <strong>Required.</strong> The type of calculation made to determine when the discount
         * ends.
         */
        @SerializedName("type")
        Type type;

        private DiscountEnd(
            Duration duration, Map<String, Object> extraParams, Long timestamp, Type type) {
          this.duration = duration;
          this.extraParams = extraParams;
          this.timestamp = timestamp;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Duration duration;

          private Map<String, Object> extraParams;

          private Long timestamp;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.InvoiceItem.Discount.DiscountEnd build() {
            return new InvoiceCreatePreviewParams.InvoiceItem.Discount.DiscountEnd(
                this.duration, this.extraParams, this.timestamp, this.type);
          }

          /** Time span for the redeemed discount. */
          public Builder setDuration(
              InvoiceCreatePreviewParams.InvoiceItem.Discount.DiscountEnd.Duration duration) {
            this.duration = duration;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.InvoiceItem.Discount.DiscountEnd#extraParams} for the field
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
           * InvoiceCreatePreviewParams.InvoiceItem.Discount.DiscountEnd#extraParams} for the field
           * documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** A precise Unix timestamp for the discount to end. Must be in the future. */
          public Builder setTimestamp(Long timestamp) {
            this.timestamp = timestamp;
            return this;
          }

          /**
           * <strong>Required.</strong> The type of calculation made to determine when the discount
           * ends.
           */
          public Builder setType(
              InvoiceCreatePreviewParams.InvoiceItem.Discount.DiscountEnd.Type type) {
            this.type = type;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Duration {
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
           * <strong>Required.</strong> Specifies a type of interval unit. Either {@code day},
           * {@code week}, {@code month} or {@code year}.
           */
          @SerializedName("interval")
          Interval interval;

          /**
           * <strong>Required.</strong> The number of intervals, as an whole number greater than 0.
           * Stripe multiplies this by the interval type to get the overall duration.
           */
          @SerializedName("interval_count")
          Long intervalCount;

          private Duration(Map<String, Object> extraParams, Interval interval, Long intervalCount) {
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
            public InvoiceCreatePreviewParams.InvoiceItem.Discount.DiscountEnd.Duration build() {
              return new InvoiceCreatePreviewParams.InvoiceItem.Discount.DiscountEnd.Duration(
                  this.extraParams, this.interval, this.intervalCount);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.InvoiceItem.Discount.DiscountEnd.Duration#extraParams} for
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.InvoiceItem.Discount.DiscountEnd.Duration#extraParams} for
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
             * <strong>Required.</strong> Specifies a type of interval unit. Either {@code day},
             * {@code week}, {@code month} or {@code year}.
             */
            public Builder setInterval(
                InvoiceCreatePreviewParams.InvoiceItem.Discount.DiscountEnd.Duration.Interval
                    interval) {
              this.interval = interval;
              return this;
            }

            /**
             * <strong>Required.</strong> The number of intervals, as an whole number greater than
             * 0. Stripe multiplies this by the interval type to get the overall duration.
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

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("duration")
          DURATION("duration"),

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
    public static class Period {
      /**
       * <strong>Required.</strong> The end of the period, which must be greater than or equal to
       * the start. This value is inclusive.
       */
      @SerializedName("end")
      Long end;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** <strong>Required.</strong> The start of the period. This value is inclusive. */
      @SerializedName("start")
      Long start;

      private Period(Long end, Map<String, Object> extraParams, Long start) {
        this.end = end;
        this.extraParams = extraParams;
        this.start = start;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Long end;

        private Map<String, Object> extraParams;

        private Long start;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceCreatePreviewParams.InvoiceItem.Period build() {
          return new InvoiceCreatePreviewParams.InvoiceItem.Period(
              this.end, this.extraParams, this.start);
        }

        /**
         * <strong>Required.</strong> The end of the period, which must be greater than or equal to
         * the start. This value is inclusive.
         */
        public Builder setEnd(Long end) {
          this.end = end;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link InvoiceCreatePreviewParams.InvoiceItem.Period#extraParams} for the field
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
         * map. See {@link InvoiceCreatePreviewParams.InvoiceItem.Period#extraParams} for the field
         * documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** <strong>Required.</strong> The start of the period. This value is inclusive. */
        public Builder setStart(Long start) {
          this.start = start;
          return this;
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class PriceData {
      /**
       * <strong>Required.</strong> Three-letter <a
       * href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency code</a>, in
       * lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported currency</a>.
       */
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

      /**
       * <strong>Required.</strong> The ID of the <a
       * href="https://docs.stripe.com/api/products">Product</a> that this <a
       * href="https://docs.stripe.com/api/prices">Price</a> will belong to.
       */
      @SerializedName("product")
      String product;

      /**
       * Only required if a <a
       * href="https://docs.stripe.com/tax/products-prices-tax-codes-tax-behavior#set-default-tax-behavior">default
       * tax behavior</a> was not provided in the Stripe Tax settings. Specifies whether the price
       * is considered inclusive of taxes or exclusive of taxes. One of {@code inclusive}, {@code
       * exclusive}, or {@code unspecified}. Once specified as either {@code inclusive} or {@code
       * exclusive}, it cannot be changed.
       */
      @SerializedName("tax_behavior")
      TaxBehavior taxBehavior;

      /**
       * A positive integer in cents (or local equivalent) (or 0 for a free price) representing how
       * much to charge.
       */
      @SerializedName("unit_amount")
      Long unitAmount;

      /**
       * Same as {@code unit_amount}, but accepts a decimal value in cents (or local equivalent)
       * with at most 12 decimal places. Only one of {@code unit_amount} and {@code
       * unit_amount_decimal} can be set.
       */
      @SerializedName("unit_amount_decimal")
      BigDecimal unitAmountDecimal;

      private PriceData(
          String currency,
          Map<String, Object> extraParams,
          String product,
          TaxBehavior taxBehavior,
          Long unitAmount,
          BigDecimal unitAmountDecimal) {
        this.currency = currency;
        this.extraParams = extraParams;
        this.product = product;
        this.taxBehavior = taxBehavior;
        this.unitAmount = unitAmount;
        this.unitAmountDecimal = unitAmountDecimal;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private String currency;

        private Map<String, Object> extraParams;

        private String product;

        private TaxBehavior taxBehavior;

        private Long unitAmount;

        private BigDecimal unitAmountDecimal;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceCreatePreviewParams.InvoiceItem.PriceData build() {
          return new InvoiceCreatePreviewParams.InvoiceItem.PriceData(
              this.currency,
              this.extraParams,
              this.product,
              this.taxBehavior,
              this.unitAmount,
              this.unitAmountDecimal);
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
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link InvoiceCreatePreviewParams.InvoiceItem.PriceData#extraParams} for the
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
         * map. See {@link InvoiceCreatePreviewParams.InvoiceItem.PriceData#extraParams} for the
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
         * <strong>Required.</strong> The ID of the <a
         * href="https://docs.stripe.com/api/products">Product</a> that this <a
         * href="https://docs.stripe.com/api/prices">Price</a> will belong to.
         */
        public Builder setProduct(String product) {
          this.product = product;
          return this;
        }

        /**
         * Only required if a <a
         * href="https://docs.stripe.com/tax/products-prices-tax-codes-tax-behavior#set-default-tax-behavior">default
         * tax behavior</a> was not provided in the Stripe Tax settings. Specifies whether the price
         * is considered inclusive of taxes or exclusive of taxes. One of {@code inclusive}, {@code
         * exclusive}, or {@code unspecified}. Once specified as either {@code inclusive} or {@code
         * exclusive}, it cannot be changed.
         */
        public Builder setTaxBehavior(
            InvoiceCreatePreviewParams.InvoiceItem.PriceData.TaxBehavior taxBehavior) {
          this.taxBehavior = taxBehavior;
          return this;
        }

        /**
         * A positive integer in cents (or local equivalent) (or 0 for a free price) representing
         * how much to charge.
         */
        public Builder setUnitAmount(Long unitAmount) {
          this.unitAmount = unitAmount;
          return this;
        }

        /**
         * Same as {@code unit_amount}, but accepts a decimal value in cents (or local equivalent)
         * with at most 12 decimal places. Only one of {@code unit_amount} and {@code
         * unit_amount_decimal} can be set.
         */
        public Builder setUnitAmountDecimal(BigDecimal unitAmountDecimal) {
          this.unitAmountDecimal = unitAmountDecimal;
          return this;
        }
      }

      public enum TaxBehavior implements ApiRequestParams.EnumParam {
        @SerializedName("exclusive")
        EXCLUSIVE("exclusive"),

        @SerializedName("inclusive")
        INCLUSIVE("inclusive"),

        @SerializedName("unspecified")
        UNSPECIFIED("unspecified");

        @Getter(onMethod_ = {@Override})
        private final String value;

        TaxBehavior(String value) {
          this.value = value;
        }
      }
    }

    public enum TaxBehavior implements ApiRequestParams.EnumParam {
      @SerializedName("exclusive")
      EXCLUSIVE("exclusive"),

      @SerializedName("inclusive")
      INCLUSIVE("inclusive"),

      @SerializedName("unspecified")
      UNSPECIFIED("unspecified");

      @Getter(onMethod_ = {@Override})
      private final String value;

      TaxBehavior(String value) {
        this.value = value;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class Issuer {
    /** The connected account being referenced when {@code type} is {@code account}. */
    @SerializedName("account")
    String account;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** <strong>Required.</strong> Type of the account referenced in the request. */
    @SerializedName("type")
    Type type;

    private Issuer(String account, Map<String, Object> extraParams, Type type) {
      this.account = account;
      this.extraParams = extraParams;
      this.type = type;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private String account;

      private Map<String, Object> extraParams;

      private Type type;

      /** Finalize and obtain parameter instance from this builder. */
      public InvoiceCreatePreviewParams.Issuer build() {
        return new InvoiceCreatePreviewParams.Issuer(this.account, this.extraParams, this.type);
      }

      /** The connected account being referenced when {@code type} is {@code account}. */
      public Builder setAccount(String account) {
        this.account = account;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * InvoiceCreatePreviewParams.Issuer#extraParams} for the field documentation.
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
       * See {@link InvoiceCreatePreviewParams.Issuer#extraParams} for the field documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** <strong>Required.</strong> Type of the account referenced in the request. */
      public Builder setType(InvoiceCreatePreviewParams.Issuer.Type type) {
        this.type = type;
        return this;
      }
    }

    public enum Type implements ApiRequestParams.EnumParam {
      @SerializedName("account")
      ACCOUNT("account"),

      @SerializedName("application")
      APPLICATION("application"),

      @SerializedName("self")
      SELF("self");

      @Getter(onMethod_ = {@Override})
      private final String value;

      Type(String value) {
        this.value = value;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class ScheduleDetails {
    /** Changes to apply to the phases of the subscription schedule, in the order provided. */
    @SerializedName("amendments")
    List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment> amendments;

    /**
     * Configures when the subscription schedule generates prorations for phase transitions.
     * Possible values are {@code prorate_on_next_phase} or {@code prorate_up_front} with the
     * default being {@code prorate_on_next_phase}. {@code prorate_on_next_phase} will apply phase
     * changes and generate prorations at transition time. {@code prorate_up_front} will bill for
     * all phases within the current billing cycle up front.
     */
    @SerializedName("billing_behavior")
    BillingBehavior billingBehavior;

    /** Controls how prorations and invoices for subscriptions are calculated and orchestrated. */
    @SerializedName("billing_mode")
    BillingMode billingMode;

    /** Sets the billing schedules for the subscription schedule. */
    @SerializedName("billing_schedules")
    Object billingSchedules;

    /** Object representing the subscription schedule's default settings. */
    @SerializedName("default_settings")
    DefaultSettings defaultSettings;

    /**
     * Behavior of the subscription schedule and underlying subscription when it ends. Possible
     * values are {@code release} or {@code cancel} with the default being {@code release}. {@code
     * release} will end the subscription schedule and keep the underlying subscription running.
     * {@code cancel} will end the subscription schedule and cancel the underlying subscription.
     */
    @SerializedName("end_behavior")
    EndBehavior endBehavior;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /**
     * The subscription's pause behavior and optional resume behavior. You can provide one entry.
     * Include its {@code key} to update an existing pause schedule. Omit {@code pause_schedules} to
     * leave the existing schedule unchanged, or pass an empty string ({@code ""}) to clear it.
     */
    @SerializedName("pause_schedules")
    Object pauseSchedules;

    /**
     * List representing phases of the subscription schedule. Each phase can be customized to have
     * different durations, plans, and coupons. If there are multiple phases, the {@code end_date}
     * of one phase will always equal the {@code start_date} of the next phase.
     */
    @SerializedName("phases")
    List<InvoiceCreatePreviewParams.ScheduleDetails.Phase> phases;

    /** Provide any time periods to bill in advance. */
    @SerializedName("prebilling")
    Object prebilling;

    /**
     * In cases where the {@code schedule_details} params update the currently active phase,
     * specifies if and how to prorate at the time of the request.
     */
    @SerializedName("proration_behavior")
    ProrationBehavior prorationBehavior;

    private ScheduleDetails(
        List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment> amendments,
        BillingBehavior billingBehavior,
        BillingMode billingMode,
        Object billingSchedules,
        DefaultSettings defaultSettings,
        EndBehavior endBehavior,
        Map<String, Object> extraParams,
        Object pauseSchedules,
        List<InvoiceCreatePreviewParams.ScheduleDetails.Phase> phases,
        Object prebilling,
        ProrationBehavior prorationBehavior) {
      this.amendments = amendments;
      this.billingBehavior = billingBehavior;
      this.billingMode = billingMode;
      this.billingSchedules = billingSchedules;
      this.defaultSettings = defaultSettings;
      this.endBehavior = endBehavior;
      this.extraParams = extraParams;
      this.pauseSchedules = pauseSchedules;
      this.phases = phases;
      this.prebilling = prebilling;
      this.prorationBehavior = prorationBehavior;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment> amendments;

      private BillingBehavior billingBehavior;

      private BillingMode billingMode;

      private Object billingSchedules;

      private DefaultSettings defaultSettings;

      private EndBehavior endBehavior;

      private Map<String, Object> extraParams;

      private Object pauseSchedules;

      private List<InvoiceCreatePreviewParams.ScheduleDetails.Phase> phases;

      private Object prebilling;

      private ProrationBehavior prorationBehavior;

      /** Finalize and obtain parameter instance from this builder. */
      public InvoiceCreatePreviewParams.ScheduleDetails build() {
        return new InvoiceCreatePreviewParams.ScheduleDetails(
            this.amendments,
            this.billingBehavior,
            this.billingMode,
            this.billingSchedules,
            this.defaultSettings,
            this.endBehavior,
            this.extraParams,
            this.pauseSchedules,
            this.phases,
            this.prebilling,
            this.prorationBehavior);
      }

      /**
       * Add an element to `amendments` list. A list is initialized for the first `add/addAll` call,
       * and subsequent calls adds additional elements to the original list. See {@link
       * InvoiceCreatePreviewParams.ScheduleDetails#amendments} for the field documentation.
       */
      public Builder addAmendment(InvoiceCreatePreviewParams.ScheduleDetails.Amendment element) {
        if (this.amendments == null) {
          this.amendments = new ArrayList<>();
        }
        this.amendments.add(element);
        return this;
      }

      /**
       * Add all elements to `amendments` list. A list is initialized for the first `add/addAll`
       * call, and subsequent calls adds additional elements to the original list. See {@link
       * InvoiceCreatePreviewParams.ScheduleDetails#amendments} for the field documentation.
       */
      public Builder addAllAmendment(
          List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment> elements) {
        if (this.amendments == null) {
          this.amendments = new ArrayList<>();
        }
        this.amendments.addAll(elements);
        return this;
      }

      /**
       * Configures when the subscription schedule generates prorations for phase transitions.
       * Possible values are {@code prorate_on_next_phase} or {@code prorate_up_front} with the
       * default being {@code prorate_on_next_phase}. {@code prorate_on_next_phase} will apply phase
       * changes and generate prorations at transition time. {@code prorate_up_front} will bill for
       * all phases within the current billing cycle up front.
       */
      public Builder setBillingBehavior(
          InvoiceCreatePreviewParams.ScheduleDetails.BillingBehavior billingBehavior) {
        this.billingBehavior = billingBehavior;
        return this;
      }

      /** Controls how prorations and invoices for subscriptions are calculated and orchestrated. */
      public Builder setBillingMode(
          InvoiceCreatePreviewParams.ScheduleDetails.BillingMode billingMode) {
        this.billingMode = billingMode;
        return this;
      }

      /**
       * Add an element to `billingSchedules` list. A list is initialized for the first `add/addAll`
       * call, and subsequent calls adds additional elements to the original list. See {@link
       * InvoiceCreatePreviewParams.ScheduleDetails#billingSchedules} for the field documentation.
       */
      @SuppressWarnings("unchecked")
      public Builder addBillingSchedule(
          InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule element) {
        if (this.billingSchedules == null || this.billingSchedules instanceof EmptyParam) {
          this.billingSchedules =
              new ArrayList<InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule>();
        }
        ((List<InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule>) this.billingSchedules)
            .add(element);
        return this;
      }

      /**
       * Add all elements to `billingSchedules` list. A list is initialized for the first
       * `add/addAll` call, and subsequent calls adds additional elements to the original list. See
       * {@link InvoiceCreatePreviewParams.ScheduleDetails#billingSchedules} for the field
       * documentation.
       */
      @SuppressWarnings("unchecked")
      public Builder addAllBillingSchedule(
          List<InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule> elements) {
        if (this.billingSchedules == null || this.billingSchedules instanceof EmptyParam) {
          this.billingSchedules =
              new ArrayList<InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule>();
        }
        ((List<InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule>) this.billingSchedules)
            .addAll(elements);
        return this;
      }

      /** Sets the billing schedules for the subscription schedule. */
      public Builder setBillingSchedules(EmptyParam billingSchedules) {
        this.billingSchedules = billingSchedules;
        return this;
      }

      /** Sets the billing schedules for the subscription schedule. */
      public Builder setBillingSchedules(
          List<InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule> billingSchedules) {
        this.billingSchedules = billingSchedules;
        return this;
      }

      /** Object representing the subscription schedule's default settings. */
      public Builder setDefaultSettings(
          InvoiceCreatePreviewParams.ScheduleDetails.DefaultSettings defaultSettings) {
        this.defaultSettings = defaultSettings;
        return this;
      }

      /**
       * Behavior of the subscription schedule and underlying subscription when it ends. Possible
       * values are {@code release} or {@code cancel} with the default being {@code release}. {@code
       * release} will end the subscription schedule and keep the underlying subscription running.
       * {@code cancel} will end the subscription schedule and cancel the underlying subscription.
       */
      public Builder setEndBehavior(
          InvoiceCreatePreviewParams.ScheduleDetails.EndBehavior endBehavior) {
        this.endBehavior = endBehavior;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * InvoiceCreatePreviewParams.ScheduleDetails#extraParams} for the field documentation.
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
       * See {@link InvoiceCreatePreviewParams.ScheduleDetails#extraParams} for the field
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
       * Add an element to `pauseSchedules` list. A list is initialized for the first `add/addAll`
       * call, and subsequent calls adds additional elements to the original list. See {@link
       * InvoiceCreatePreviewParams.ScheduleDetails#pauseSchedules} for the field documentation.
       */
      @SuppressWarnings("unchecked")
      public Builder addPauseSchedule(
          InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule element) {
        if (this.pauseSchedules == null || this.pauseSchedules instanceof EmptyParam) {
          this.pauseSchedules =
              new ArrayList<InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule>();
        }
        ((List<InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule>) this.pauseSchedules)
            .add(element);
        return this;
      }

      /**
       * Add all elements to `pauseSchedules` list. A list is initialized for the first `add/addAll`
       * call, and subsequent calls adds additional elements to the original list. See {@link
       * InvoiceCreatePreviewParams.ScheduleDetails#pauseSchedules} for the field documentation.
       */
      @SuppressWarnings("unchecked")
      public Builder addAllPauseSchedule(
          List<InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule> elements) {
        if (this.pauseSchedules == null || this.pauseSchedules instanceof EmptyParam) {
          this.pauseSchedules =
              new ArrayList<InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule>();
        }
        ((List<InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule>) this.pauseSchedules)
            .addAll(elements);
        return this;
      }

      /**
       * The subscription's pause behavior and optional resume behavior. You can provide one entry.
       * Include its {@code key} to update an existing pause schedule. Omit {@code pause_schedules}
       * to leave the existing schedule unchanged, or pass an empty string ({@code ""}) to clear it.
       */
      public Builder setPauseSchedules(EmptyParam pauseSchedules) {
        this.pauseSchedules = pauseSchedules;
        return this;
      }

      /**
       * The subscription's pause behavior and optional resume behavior. You can provide one entry.
       * Include its {@code key} to update an existing pause schedule. Omit {@code pause_schedules}
       * to leave the existing schedule unchanged, or pass an empty string ({@code ""}) to clear it.
       */
      public Builder setPauseSchedules(
          List<InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule> pauseSchedules) {
        this.pauseSchedules = pauseSchedules;
        return this;
      }

      /**
       * Add an element to `phases` list. A list is initialized for the first `add/addAll` call, and
       * subsequent calls adds additional elements to the original list. See {@link
       * InvoiceCreatePreviewParams.ScheduleDetails#phases} for the field documentation.
       */
      public Builder addPhase(InvoiceCreatePreviewParams.ScheduleDetails.Phase element) {
        if (this.phases == null) {
          this.phases = new ArrayList<>();
        }
        this.phases.add(element);
        return this;
      }

      /**
       * Add all elements to `phases` list. A list is initialized for the first `add/addAll` call,
       * and subsequent calls adds additional elements to the original list. See {@link
       * InvoiceCreatePreviewParams.ScheduleDetails#phases} for the field documentation.
       */
      public Builder addAllPhase(List<InvoiceCreatePreviewParams.ScheduleDetails.Phase> elements) {
        if (this.phases == null) {
          this.phases = new ArrayList<>();
        }
        this.phases.addAll(elements);
        return this;
      }

      /**
       * Add an element to `prebilling` list. A list is initialized for the first `add/addAll` call,
       * and subsequent calls adds additional elements to the original list. See {@link
       * InvoiceCreatePreviewParams.ScheduleDetails#prebilling} for the field documentation.
       */
      @SuppressWarnings("unchecked")
      public Builder addPrebilling(InvoiceCreatePreviewParams.ScheduleDetails.Prebilling element) {
        if (this.prebilling == null || this.prebilling instanceof EmptyParam) {
          this.prebilling = new ArrayList<InvoiceCreatePreviewParams.ScheduleDetails.Prebilling>();
        }
        ((List<InvoiceCreatePreviewParams.ScheduleDetails.Prebilling>) this.prebilling)
            .add(element);
        return this;
      }

      /**
       * Add all elements to `prebilling` list. A list is initialized for the first `add/addAll`
       * call, and subsequent calls adds additional elements to the original list. See {@link
       * InvoiceCreatePreviewParams.ScheduleDetails#prebilling} for the field documentation.
       */
      @SuppressWarnings("unchecked")
      public Builder addAllPrebilling(
          List<InvoiceCreatePreviewParams.ScheduleDetails.Prebilling> elements) {
        if (this.prebilling == null || this.prebilling instanceof EmptyParam) {
          this.prebilling = new ArrayList<InvoiceCreatePreviewParams.ScheduleDetails.Prebilling>();
        }
        ((List<InvoiceCreatePreviewParams.ScheduleDetails.Prebilling>) this.prebilling)
            .addAll(elements);
        return this;
      }

      /** Provide any time periods to bill in advance. */
      public Builder setPrebilling(EmptyParam prebilling) {
        this.prebilling = prebilling;
        return this;
      }

      /** Provide any time periods to bill in advance. */
      public Builder setPrebilling(
          List<InvoiceCreatePreviewParams.ScheduleDetails.Prebilling> prebilling) {
        this.prebilling = prebilling;
        return this;
      }

      /**
       * In cases where the {@code schedule_details} params update the currently active phase,
       * specifies if and how to prorate at the time of the request.
       */
      public Builder setProrationBehavior(
          InvoiceCreatePreviewParams.ScheduleDetails.ProrationBehavior prorationBehavior) {
        this.prorationBehavior = prorationBehavior;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Amendment {
      /**
       * Details to identify the end of the time range modified by the proposed change. If not
       * supplied, the amendment is considered a point-in-time operation that only affects the exact
       * timestamp at {@code amendment_start}, and a restricted set of attributes is supported on
       * the amendment.
       */
      @SerializedName("amendment_end")
      AmendmentEnd amendmentEnd;

      /**
       * <strong>Required.</strong> Details to identify the earliest timestamp where the proposed
       * change should take effect.
       */
      @SerializedName("amendment_start")
      AmendmentStart amendmentStart;

      /**
       * For point-in-time amendments (having no {@code amendment_end}), this attribute lets you set
       * or remove whether the subscription's billing cycle anchor is reset at the {@code
       * amendment_start} timestamp. For time-span based amendments (having both {@code
       * amendment_start} and {@code amendment_end}), the only value valid is {@code automatic},
       * which removes any previously configured billing cycle anchor resets scheduled to occur
       * during the window of time spanned by the amendment.
       */
      @SerializedName("billing_cycle_anchor")
      BillingCycleAnchor billingCycleAnchor;

      /** Actions to apply to the billing schedules. */
      @SerializedName("billing_schedules_actions")
      List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment.BillingSchedulesAction>
          billingSchedulesActions;

      /**
       * Changes to the coupons being redeemed or discounts being applied during the amendment time
       * span.
       */
      @SerializedName("discount_actions")
      List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction> discountActions;

      /** Configures how the subscription schedule handles billing for phase transitions. */
      @SerializedName("effective_at")
      EffectiveAt effectiveAt;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** Changes to the subscription items during the amendment time span. */
      @SerializedName("item_actions")
      List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction> itemActions;

      /** Instructions for how to modify phase metadata. */
      @SerializedName("metadata_actions")
      List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment.MetadataAction> metadataActions;

      /**
       * Changes to how Stripe handles prorations during the amendment time span. Affects if and how
       * prorations are created when a future phase starts. In cases where the amendment changes the
       * currently active phase, it is used to determine whether or how to prorate now, at the time
       * of the request. Also supported as a point-in-time operation when {@code amendment_end} is
       * {@code null}.
       */
      @SerializedName("proration_behavior")
      ProrationBehavior prorationBehavior;

      /**
       * Defines how to pause collection for the underlying subscription throughout the duration of
       * the amendment.
       */
      @SerializedName("set_pause_collection")
      SetPauseCollection setPauseCollection;

      /**
       * Ends the subscription schedule early as dictated by either the accompanying amendment's
       * start or end.
       */
      @SerializedName("set_schedule_end")
      SetScheduleEnd setScheduleEnd;

      /** Settings related to subscription trials. */
      @SerializedName("trial_settings")
      TrialSettings trialSettings;

      private Amendment(
          AmendmentEnd amendmentEnd,
          AmendmentStart amendmentStart,
          BillingCycleAnchor billingCycleAnchor,
          List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment.BillingSchedulesAction>
              billingSchedulesActions,
          List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction> discountActions,
          EffectiveAt effectiveAt,
          Map<String, Object> extraParams,
          List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction> itemActions,
          List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment.MetadataAction> metadataActions,
          ProrationBehavior prorationBehavior,
          SetPauseCollection setPauseCollection,
          SetScheduleEnd setScheduleEnd,
          TrialSettings trialSettings) {
        this.amendmentEnd = amendmentEnd;
        this.amendmentStart = amendmentStart;
        this.billingCycleAnchor = billingCycleAnchor;
        this.billingSchedulesActions = billingSchedulesActions;
        this.discountActions = discountActions;
        this.effectiveAt = effectiveAt;
        this.extraParams = extraParams;
        this.itemActions = itemActions;
        this.metadataActions = metadataActions;
        this.prorationBehavior = prorationBehavior;
        this.setPauseCollection = setPauseCollection;
        this.setScheduleEnd = setScheduleEnd;
        this.trialSettings = trialSettings;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private AmendmentEnd amendmentEnd;

        private AmendmentStart amendmentStart;

        private BillingCycleAnchor billingCycleAnchor;

        private List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment.BillingSchedulesAction>
            billingSchedulesActions;

        private List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction>
            discountActions;

        private EffectiveAt effectiveAt;

        private Map<String, Object> extraParams;

        private List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction> itemActions;

        private List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment.MetadataAction>
            metadataActions;

        private ProrationBehavior prorationBehavior;

        private SetPauseCollection setPauseCollection;

        private SetScheduleEnd setScheduleEnd;

        private TrialSettings trialSettings;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceCreatePreviewParams.ScheduleDetails.Amendment build() {
          return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment(
              this.amendmentEnd,
              this.amendmentStart,
              this.billingCycleAnchor,
              this.billingSchedulesActions,
              this.discountActions,
              this.effectiveAt,
              this.extraParams,
              this.itemActions,
              this.metadataActions,
              this.prorationBehavior,
              this.setPauseCollection,
              this.setScheduleEnd,
              this.trialSettings);
        }

        /**
         * Details to identify the end of the time range modified by the proposed change. If not
         * supplied, the amendment is considered a point-in-time operation that only affects the
         * exact timestamp at {@code amendment_start}, and a restricted set of attributes is
         * supported on the amendment.
         */
        public Builder setAmendmentEnd(
            InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentEnd amendmentEnd) {
          this.amendmentEnd = amendmentEnd;
          return this;
        }

        /**
         * <strong>Required.</strong> Details to identify the earliest timestamp where the proposed
         * change should take effect.
         */
        public Builder setAmendmentStart(
            InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentStart amendmentStart) {
          this.amendmentStart = amendmentStart;
          return this;
        }

        /**
         * For point-in-time amendments (having no {@code amendment_end}), this attribute lets you
         * set or remove whether the subscription's billing cycle anchor is reset at the {@code
         * amendment_start} timestamp. For time-span based amendments (having both {@code
         * amendment_start} and {@code amendment_end}), the only value valid is {@code automatic},
         * which removes any previously configured billing cycle anchor resets scheduled to occur
         * during the window of time spanned by the amendment.
         */
        public Builder setBillingCycleAnchor(
            InvoiceCreatePreviewParams.ScheduleDetails.Amendment.BillingCycleAnchor
                billingCycleAnchor) {
          this.billingCycleAnchor = billingCycleAnchor;
          return this;
        }

        /**
         * Add an element to `billingSchedulesActions` list. A list is initialized for the first
         * `add/addAll` call, and subsequent calls adds additional elements to the original list.
         * See {@link InvoiceCreatePreviewParams.ScheduleDetails.Amendment#billingSchedulesActions}
         * for the field documentation.
         */
        public Builder addBillingSchedulesAction(
            InvoiceCreatePreviewParams.ScheduleDetails.Amendment.BillingSchedulesAction element) {
          if (this.billingSchedulesActions == null) {
            this.billingSchedulesActions = new ArrayList<>();
          }
          this.billingSchedulesActions.add(element);
          return this;
        }

        /**
         * Add all elements to `billingSchedulesActions` list. A list is initialized for the first
         * `add/addAll` call, and subsequent calls adds additional elements to the original list.
         * See {@link InvoiceCreatePreviewParams.ScheduleDetails.Amendment#billingSchedulesActions}
         * for the field documentation.
         */
        public Builder addAllBillingSchedulesAction(
            List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment.BillingSchedulesAction>
                elements) {
          if (this.billingSchedulesActions == null) {
            this.billingSchedulesActions = new ArrayList<>();
          }
          this.billingSchedulesActions.addAll(elements);
          return this;
        }

        /**
         * Add an element to `discountActions` list. A list is initialized for the first
         * `add/addAll` call, and subsequent calls adds additional elements to the original list.
         * See {@link InvoiceCreatePreviewParams.ScheduleDetails.Amendment#discountActions} for the
         * field documentation.
         */
        public Builder addDiscountAction(
            InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction element) {
          if (this.discountActions == null) {
            this.discountActions = new ArrayList<>();
          }
          this.discountActions.add(element);
          return this;
        }

        /**
         * Add all elements to `discountActions` list. A list is initialized for the first
         * `add/addAll` call, and subsequent calls adds additional elements to the original list.
         * See {@link InvoiceCreatePreviewParams.ScheduleDetails.Amendment#discountActions} for the
         * field documentation.
         */
        public Builder addAllDiscountAction(
            List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction> elements) {
          if (this.discountActions == null) {
            this.discountActions = new ArrayList<>();
          }
          this.discountActions.addAll(elements);
          return this;
        }

        /** Configures how the subscription schedule handles billing for phase transitions. */
        public Builder setEffectiveAt(
            InvoiceCreatePreviewParams.ScheduleDetails.Amendment.EffectiveAt effectiveAt) {
          this.effectiveAt = effectiveAt;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link InvoiceCreatePreviewParams.ScheduleDetails.Amendment#extraParams} for the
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
         * map. See {@link InvoiceCreatePreviewParams.ScheduleDetails.Amendment#extraParams} for the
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
         * Add an element to `itemActions` list. A list is initialized for the first `add/addAll`
         * call, and subsequent calls adds additional elements to the original list. See {@link
         * InvoiceCreatePreviewParams.ScheduleDetails.Amendment#itemActions} for the field
         * documentation.
         */
        public Builder addItemAction(
            InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction element) {
          if (this.itemActions == null) {
            this.itemActions = new ArrayList<>();
          }
          this.itemActions.add(element);
          return this;
        }

        /**
         * Add all elements to `itemActions` list. A list is initialized for the first `add/addAll`
         * call, and subsequent calls adds additional elements to the original list. See {@link
         * InvoiceCreatePreviewParams.ScheduleDetails.Amendment#itemActions} for the field
         * documentation.
         */
        public Builder addAllItemAction(
            List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction> elements) {
          if (this.itemActions == null) {
            this.itemActions = new ArrayList<>();
          }
          this.itemActions.addAll(elements);
          return this;
        }

        /**
         * Add an element to `metadataActions` list. A list is initialized for the first
         * `add/addAll` call, and subsequent calls adds additional elements to the original list.
         * See {@link InvoiceCreatePreviewParams.ScheduleDetails.Amendment#metadataActions} for the
         * field documentation.
         */
        public Builder addMetadataAction(
            InvoiceCreatePreviewParams.ScheduleDetails.Amendment.MetadataAction element) {
          if (this.metadataActions == null) {
            this.metadataActions = new ArrayList<>();
          }
          this.metadataActions.add(element);
          return this;
        }

        /**
         * Add all elements to `metadataActions` list. A list is initialized for the first
         * `add/addAll` call, and subsequent calls adds additional elements to the original list.
         * See {@link InvoiceCreatePreviewParams.ScheduleDetails.Amendment#metadataActions} for the
         * field documentation.
         */
        public Builder addAllMetadataAction(
            List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment.MetadataAction> elements) {
          if (this.metadataActions == null) {
            this.metadataActions = new ArrayList<>();
          }
          this.metadataActions.addAll(elements);
          return this;
        }

        /**
         * Changes to how Stripe handles prorations during the amendment time span. Affects if and
         * how prorations are created when a future phase starts. In cases where the amendment
         * changes the currently active phase, it is used to determine whether or how to prorate
         * now, at the time of the request. Also supported as a point-in-time operation when {@code
         * amendment_end} is {@code null}.
         */
        public Builder setProrationBehavior(
            InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ProrationBehavior
                prorationBehavior) {
          this.prorationBehavior = prorationBehavior;
          return this;
        }

        /**
         * Defines how to pause collection for the underlying subscription throughout the duration
         * of the amendment.
         */
        public Builder setSetPauseCollection(
            InvoiceCreatePreviewParams.ScheduleDetails.Amendment.SetPauseCollection
                setPauseCollection) {
          this.setPauseCollection = setPauseCollection;
          return this;
        }

        /**
         * Ends the subscription schedule early as dictated by either the accompanying amendment's
         * start or end.
         */
        public Builder setSetScheduleEnd(
            InvoiceCreatePreviewParams.ScheduleDetails.Amendment.SetScheduleEnd setScheduleEnd) {
          this.setScheduleEnd = setScheduleEnd;
          return this;
        }

        /** Settings related to subscription trials. */
        public Builder setTrialSettings(
            InvoiceCreatePreviewParams.ScheduleDetails.Amendment.TrialSettings trialSettings) {
          this.trialSettings = trialSettings;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class AmendmentEnd {
        /** Use the {@code end} time of a given discount. */
        @SerializedName("discount_end")
        DiscountEnd discountEnd;

        /** Time span for the amendment starting from the {@code amendment_start}. */
        @SerializedName("duration")
        Duration duration;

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
         * A precise Unix timestamp for the amendment to end. Must be after the {@code
         * amendment_start}.
         */
        @SerializedName("timestamp")
        Long timestamp;

        /**
         * <strong>Required.</strong> Select one of three ways to pass the {@code amendment_end}.
         */
        @SerializedName("type")
        Type type;

        private AmendmentEnd(
            DiscountEnd discountEnd,
            Duration duration,
            Map<String, Object> extraParams,
            Long timestamp,
            Type type) {
          this.discountEnd = discountEnd;
          this.duration = duration;
          this.extraParams = extraParams;
          this.timestamp = timestamp;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private DiscountEnd discountEnd;

          private Duration duration;

          private Map<String, Object> extraParams;

          private Long timestamp;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentEnd build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentEnd(
                this.discountEnd, this.duration, this.extraParams, this.timestamp, this.type);
          }

          /** Use the {@code end} time of a given discount. */
          public Builder setDiscountEnd(
              InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentEnd.DiscountEnd
                  discountEnd) {
            this.discountEnd = discountEnd;
            return this;
          }

          /** Time span for the amendment starting from the {@code amendment_start}. */
          public Builder setDuration(
              InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentEnd.Duration duration) {
            this.duration = duration;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentEnd#extraParams} for the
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
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentEnd#extraParams} for the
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
           * A precise Unix timestamp for the amendment to end. Must be after the {@code
           * amendment_start}.
           */
          public Builder setTimestamp(Long timestamp) {
            this.timestamp = timestamp;
            return this;
          }

          /**
           * <strong>Required.</strong> Select one of three ways to pass the {@code amendment_end}.
           */
          public Builder setType(
              InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentEnd.Type type) {
            this.type = type;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class DiscountEnd {
          /** <strong>Required.</strong> The ID of a specific discount. */
          @SerializedName("discount")
          String discount;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          private DiscountEnd(String discount, Map<String, Object> extraParams) {
            this.discount = discount;
            this.extraParams = extraParams;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private String discount;

            private Map<String, Object> extraParams;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentEnd.DiscountEnd
                build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentEnd
                  .DiscountEnd(this.discount, this.extraParams);
            }

            /** <strong>Required.</strong> The ID of a specific discount. */
            public Builder setDiscount(String discount) {
              this.discount = discount;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentEnd.DiscountEnd#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentEnd.DiscountEnd#extraParams}
             * for the field documentation.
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
        public static class Duration {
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
           * <strong>Required.</strong> Specifies a type of interval unit. Either {@code day},
           * {@code week}, {@code month} or {@code year}.
           */
          @SerializedName("interval")
          Interval interval;

          /**
           * <strong>Required.</strong> The number of intervals, as an whole number greater than 0.
           * Stripe multiplies this by the interval type to get the overall duration.
           */
          @SerializedName("interval_count")
          Long intervalCount;

          private Duration(Map<String, Object> extraParams, Interval interval, Long intervalCount) {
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
            public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentEnd.Duration
                build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentEnd.Duration(
                  this.extraParams, this.interval, this.intervalCount);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentEnd.Duration#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentEnd.Duration#extraParams}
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
             * <strong>Required.</strong> Specifies a type of interval unit. Either {@code day},
             * {@code week}, {@code month} or {@code year}.
             */
            public Builder setInterval(
                InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentEnd.Duration.Interval
                    interval) {
              this.interval = interval;
              return this;
            }

            /**
             * <strong>Required.</strong> The number of intervals, as an whole number greater than
             * 0. Stripe multiplies this by the interval type to get the overall duration.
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

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("discount_end")
          DISCOUNT_END("discount_end"),

          @SerializedName("duration")
          DURATION("duration"),

          @SerializedName("schedule_end")
          SCHEDULE_END("schedule_end"),

          @SerializedName("timestamp")
          TIMESTAMP("timestamp"),

          @SerializedName("trial_end")
          TRIAL_END("trial_end"),

          @SerializedName("trial_start")
          TRIAL_START("trial_start"),

          @SerializedName("upcoming_invoice")
          UPCOMING_INVOICE("upcoming_invoice");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Type(String value) {
            this.value = value;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class AmendmentStart {
        /**
         * Details of another amendment in the same array, immediately after which this amendment
         * should begin.
         */
        @SerializedName("amendment_end")
        AmendmentEnd amendmentEnd;

        /** Use the {@code end} time of a given discount. */
        @SerializedName("discount_end")
        DiscountEnd discountEnd;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** A precise Unix timestamp for the amendment to start. */
        @SerializedName("timestamp")
        Long timestamp;

        /**
         * <strong>Required.</strong> Select one of three ways to pass the {@code amendment_start}.
         */
        @SerializedName("type")
        Type type;

        private AmendmentStart(
            AmendmentEnd amendmentEnd,
            DiscountEnd discountEnd,
            Map<String, Object> extraParams,
            Long timestamp,
            Type type) {
          this.amendmentEnd = amendmentEnd;
          this.discountEnd = discountEnd;
          this.extraParams = extraParams;
          this.timestamp = timestamp;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private AmendmentEnd amendmentEnd;

          private DiscountEnd discountEnd;

          private Map<String, Object> extraParams;

          private Long timestamp;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentStart build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentStart(
                this.amendmentEnd, this.discountEnd, this.extraParams, this.timestamp, this.type);
          }

          /**
           * Details of another amendment in the same array, immediately after which this amendment
           * should begin.
           */
          public Builder setAmendmentEnd(
              InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentStart.AmendmentEnd
                  amendmentEnd) {
            this.amendmentEnd = amendmentEnd;
            return this;
          }

          /** Use the {@code end} time of a given discount. */
          public Builder setDiscountEnd(
              InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentStart.DiscountEnd
                  discountEnd) {
            this.discountEnd = discountEnd;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentStart#extraParams} for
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
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentStart#extraParams} for
           * the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** A precise Unix timestamp for the amendment to start. */
          public Builder setTimestamp(Long timestamp) {
            this.timestamp = timestamp;
            return this;
          }

          /**
           * <strong>Required.</strong> Select one of three ways to pass the {@code
           * amendment_start}.
           */
          public Builder setType(
              InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentStart.Type type) {
            this.type = type;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class AmendmentEnd {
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
           * <strong>Required.</strong> The position of the previous amendment in the {@code
           * amendments} array after which this amendment should begin. Indexes start from 0 and
           * must be less than the index of the current amendment in the array.
           */
          @SerializedName("index")
          Long index;

          private AmendmentEnd(Map<String, Object> extraParams, Long index) {
            this.extraParams = extraParams;
            this.index = index;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Long index;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentStart.AmendmentEnd
                build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentStart
                  .AmendmentEnd(this.extraParams, this.index);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentStart.AmendmentEnd#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentStart.AmendmentEnd#extraParams}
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
             * <strong>Required.</strong> The position of the previous amendment in the {@code
             * amendments} array after which this amendment should begin. Indexes start from 0 and
             * must be less than the index of the current amendment in the array.
             */
            public Builder setIndex(Long index) {
              this.index = index;
              return this;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class DiscountEnd {
          /** <strong>Required.</strong> The ID of a specific discount. */
          @SerializedName("discount")
          String discount;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          private DiscountEnd(String discount, Map<String, Object> extraParams) {
            this.discount = discount;
            this.extraParams = extraParams;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private String discount;

            private Map<String, Object> extraParams;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentStart.DiscountEnd
                build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentStart
                  .DiscountEnd(this.discount, this.extraParams);
            }

            /** <strong>Required.</strong> The ID of a specific discount. */
            public Builder setDiscount(String discount) {
              this.discount = discount;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentStart.DiscountEnd#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.AmendmentStart.DiscountEnd#extraParams}
             * for the field documentation.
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

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("amendment_end")
          AMENDMENT_END("amendment_end"),

          @SerializedName("discount_end")
          DISCOUNT_END("discount_end"),

          @SerializedName("now")
          NOW("now"),

          @SerializedName("schedule_end")
          SCHEDULE_END("schedule_end"),

          @SerializedName("timestamp")
          TIMESTAMP("timestamp"),

          @SerializedName("trial_end")
          TRIAL_END("trial_end"),

          @SerializedName("trial_start")
          TRIAL_START("trial_start"),

          @SerializedName("upcoming_invoice")
          UPCOMING_INVOICE("upcoming_invoice");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Type(String value) {
            this.value = value;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class BillingSchedulesAction {
        /** Specify which subscription items the billing schedule applies to. */
        @SerializedName("applies_to")
        List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment.BillingSchedulesAction.AppliesTo>
            appliesTo;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** <strong>Required.</strong> Select the action. */
        @SerializedName("type")
        Type type;

        private BillingSchedulesAction(
            List<
                    InvoiceCreatePreviewParams.ScheduleDetails.Amendment.BillingSchedulesAction
                        .AppliesTo>
                appliesTo,
            Map<String, Object> extraParams,
            Type type) {
          this.appliesTo = appliesTo;
          this.extraParams = extraParams;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private List<
                  InvoiceCreatePreviewParams.ScheduleDetails.Amendment.BillingSchedulesAction
                      .AppliesTo>
              appliesTo;

          private Map<String, Object> extraParams;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.BillingSchedulesAction
              build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.BillingSchedulesAction(
                this.appliesTo, this.extraParams, this.type);
          }

          /**
           * Add an element to `appliesTo` list. A list is initialized for the first `add/addAll`
           * call, and subsequent calls adds additional elements to the original list. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.BillingSchedulesAction#appliesTo}
           * for the field documentation.
           */
          public Builder addAppliesTo(
              InvoiceCreatePreviewParams.ScheduleDetails.Amendment.BillingSchedulesAction.AppliesTo
                  element) {
            if (this.appliesTo == null) {
              this.appliesTo = new ArrayList<>();
            }
            this.appliesTo.add(element);
            return this;
          }

          /**
           * Add all elements to `appliesTo` list. A list is initialized for the first `add/addAll`
           * call, and subsequent calls adds additional elements to the original list. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.BillingSchedulesAction#appliesTo}
           * for the field documentation.
           */
          public Builder addAllAppliesTo(
              List<
                      InvoiceCreatePreviewParams.ScheduleDetails.Amendment.BillingSchedulesAction
                          .AppliesTo>
                  elements) {
            if (this.appliesTo == null) {
              this.appliesTo = new ArrayList<>();
            }
            this.appliesTo.addAll(elements);
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.BillingSchedulesAction#extraParams}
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
           * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.BillingSchedulesAction#extraParams}
           * for the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** <strong>Required.</strong> Select the action. */
          public Builder setType(
              InvoiceCreatePreviewParams.ScheduleDetails.Amendment.BillingSchedulesAction.Type
                  type) {
            this.type = type;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class AppliesTo {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** The ID of the price object. */
          @SerializedName("price")
          String price;

          /**
           * <strong>Required.</strong> Controls which subscription items the billing schedule
           * applies to.
           */
          @SerializedName("type")
          Type type;

          private AppliesTo(Map<String, Object> extraParams, String price, Type type) {
            this.extraParams = extraParams;
            this.price = price;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private String price;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.BillingSchedulesAction
                    .AppliesTo
                build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.BillingSchedulesAction
                  .AppliesTo(this.extraParams, this.price, this.type);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.BillingSchedulesAction.AppliesTo#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.BillingSchedulesAction.AppliesTo#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** The ID of the price object. */
            public Builder setPrice(String price) {
              this.price = price;
              return this;
            }

            /**
             * <strong>Required.</strong> Controls which subscription items the billing schedule
             * applies to.
             */
            public Builder setType(
                InvoiceCreatePreviewParams.ScheduleDetails.Amendment.BillingSchedulesAction
                        .AppliesTo.Type
                    type) {
              this.type = type;
              return this;
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("price")
            PRICE("price");

            @Getter(onMethod_ = {@Override})
            private final String value;

            Type(String value) {
              this.value = value;
            }
          }
        }

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("remove")
          REMOVE("remove"),

          @SerializedName("set")
          SET("set");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Type(String value) {
            this.value = value;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class DiscountAction {
        /** Details of the discount to add. */
        @SerializedName("add")
        Add add;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** Details of the discount to remove. */
        @SerializedName("remove")
        Remove remove;

        /** Details of the discount to replace the existing discounts with. */
        @SerializedName("set")
        Set set;

        /** <strong>Required.</strong> Determines the type of discount action. */
        @SerializedName("type")
        Type type;

        private DiscountAction(
            Add add, Map<String, Object> extraParams, Remove remove, Set set, Type type) {
          this.add = add;
          this.extraParams = extraParams;
          this.remove = remove;
          this.set = set;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Add add;

          private Map<String, Object> extraParams;

          private Remove remove;

          private Set set;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction(
                this.add, this.extraParams, this.remove, this.set, this.type);
          }

          /** Details of the discount to add. */
          public Builder setAdd(
              InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add add) {
            this.add = add;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction#extraParams} for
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
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction#extraParams} for
           * the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** Details of the discount to remove. */
          public Builder setRemove(
              InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Remove remove) {
            this.remove = remove;
            return this;
          }

          /** Details of the discount to replace the existing discounts with. */
          public Builder setSet(
              InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Set set) {
            this.set = set;
            return this;
          }

          /** <strong>Required.</strong> Determines the type of discount action. */
          public Builder setType(
              InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Type type) {
            this.type = type;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Add {
          /** The coupon code to redeem. */
          @SerializedName("coupon")
          String coupon;

          /** An ID of an existing discount for a coupon that was already redeemed. */
          @SerializedName("discount")
          String discount;

          /** Details to determine how long the discount should be applied for. */
          @SerializedName("discount_end")
          DiscountEnd discountEnd;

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
           * The index, starting at 0, at which to position the new discount. When not supplied,
           * Stripe defaults to appending the discount to the end of the {@code discounts} array.
           */
          @SerializedName("index")
          Long index;

          /** The promotion code to redeem. */
          @SerializedName("promotion_code")
          String promotionCode;

          /** Settings for discount application including service period anchoring. */
          @SerializedName("settings")
          Settings settings;

          private Add(
              String coupon,
              String discount,
              DiscountEnd discountEnd,
              Map<String, Object> extraParams,
              Long index,
              String promotionCode,
              Settings settings) {
            this.coupon = coupon;
            this.discount = discount;
            this.discountEnd = discountEnd;
            this.extraParams = extraParams;
            this.index = index;
            this.promotionCode = promotionCode;
            this.settings = settings;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private String coupon;

            private String discount;

            private DiscountEnd discountEnd;

            private Map<String, Object> extraParams;

            private Long index;

            private String promotionCode;

            private Settings settings;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add(
                  this.coupon,
                  this.discount,
                  this.discountEnd,
                  this.extraParams,
                  this.index,
                  this.promotionCode,
                  this.settings);
            }

            /** The coupon code to redeem. */
            public Builder setCoupon(String coupon) {
              this.coupon = coupon;
              return this;
            }

            /** An ID of an existing discount for a coupon that was already redeemed. */
            public Builder setDiscount(String discount) {
              this.discount = discount;
              return this;
            }

            /** Details to determine how long the discount should be applied for. */
            public Builder setDiscountEnd(
                InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add.DiscountEnd
                    discountEnd) {
              this.discountEnd = discountEnd;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add#extraParams}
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
             * The index, starting at 0, at which to position the new discount. When not supplied,
             * Stripe defaults to appending the discount to the end of the {@code discounts} array.
             */
            public Builder setIndex(Long index) {
              this.index = index;
              return this;
            }

            /** The promotion code to redeem. */
            public Builder setPromotionCode(String promotionCode) {
              this.promotionCode = promotionCode;
              return this;
            }

            /** Settings for discount application including service period anchoring. */
            public Builder setSettings(
                InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add.Settings
                    settings) {
              this.settings = settings;
              return this;
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class DiscountEnd {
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
             * <strong>Required.</strong> The type of calculation made to determine when the
             * discount ends.
             */
            @SerializedName("type")
            Type type;

            private DiscountEnd(Map<String, Object> extraParams, Type type) {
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
              public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add
                      .DiscountEnd
                  build() {
                return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add
                    .DiscountEnd(this.extraParams, this.type);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add.DiscountEnd#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add.DiscountEnd#extraParams}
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
               * <strong>Required.</strong> The type of calculation made to determine when the
               * discount ends.
               */
              public Builder setType(
                  InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add
                          .DiscountEnd.Type
                      type) {
                this.type = type;
                return this;
              }
            }

            public enum Type implements ApiRequestParams.EnumParam {
              @SerializedName("amendment_end")
              AMENDMENT_END("amendment_end");

              @Getter(onMethod_ = {@Override})
              private final String value;

              Type(String value) {
                this.value = value;
              }
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class Settings {
            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /** Configures service period cycle anchoring. */
            @SerializedName("service_period_anchor_config")
            ServicePeriodAnchorConfig servicePeriodAnchorConfig;

            /**
             * The start date of the discount's service period when applying a coupon or promotion
             * code with a service period duration. Defaults to {@code amendment_start} if omitted.
             */
            @SerializedName("start_date")
            StartDate startDate;

            private Settings(
                Map<String, Object> extraParams,
                ServicePeriodAnchorConfig servicePeriodAnchorConfig,
                StartDate startDate) {
              this.extraParams = extraParams;
              this.servicePeriodAnchorConfig = servicePeriodAnchorConfig;
              this.startDate = startDate;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private Map<String, Object> extraParams;

              private ServicePeriodAnchorConfig servicePeriodAnchorConfig;

              private StartDate startDate;

              /** Finalize and obtain parameter instance from this builder. */
              public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add
                      .Settings
                  build() {
                return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add
                    .Settings(this.extraParams, this.servicePeriodAnchorConfig, this.startDate);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add.Settings#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add.Settings#extraParams}
               * for the field documentation.
               */
              public Builder putAllExtraParam(Map<String, Object> map) {
                if (this.extraParams == null) {
                  this.extraParams = new HashMap<>();
                }
                this.extraParams.putAll(map);
                return this;
              }

              /** Configures service period cycle anchoring. */
              public Builder setServicePeriodAnchorConfig(
                  InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add.Settings
                          .ServicePeriodAnchorConfig
                      servicePeriodAnchorConfig) {
                this.servicePeriodAnchorConfig = servicePeriodAnchorConfig;
                return this;
              }

              /**
               * The start date of the discount's service period when applying a coupon or promotion
               * code with a service period duration. Defaults to {@code amendment_start} if
               * omitted.
               */
              public Builder setStartDate(
                  InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add.Settings
                          .StartDate
                      startDate) {
                this.startDate = startDate;
                return this;
              }
            }

            @Getter
            @EqualsAndHashCode(callSuper = false)
            public static class ServicePeriodAnchorConfig {
              /**
               * Anchor the service period to a custom date. Type must be {@code custom} to specify.
               */
              @SerializedName("custom")
              Custom custom;

              /**
               * Map of extra parameters for custom features not available in this client library.
               * The content in this map is not serialized under this field's
               * {@code @SerializedName} value. Instead, each key/value pair is serialized as if the
               * key is a root-level field (serialized) name in this param object. Effectively, this
               * map is flattened to its parent instance.
               */
              @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
              Map<String, Object> extraParams;

              /**
               * The type of service period anchor config. Defaults to {@code inherit} if omitted.
               */
              @SerializedName("type")
              Type type;

              private ServicePeriodAnchorConfig(
                  Custom custom, Map<String, Object> extraParams, Type type) {
                this.custom = custom;
                this.extraParams = extraParams;
                this.type = type;
              }

              public static Builder builder() {
                return new Builder();
              }

              public static class Builder {
                private Custom custom;

                private Map<String, Object> extraParams;

                private Type type;

                /** Finalize and obtain parameter instance from this builder. */
                public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add
                        .Settings.ServicePeriodAnchorConfig
                    build() {
                  return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add
                      .Settings.ServicePeriodAnchorConfig(this.custom, this.extraParams, this.type);
                }

                /**
                 * Anchor the service period to a custom date. Type must be {@code custom} to
                 * specify.
                 */
                public Builder setCustom(
                    InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add.Settings
                            .ServicePeriodAnchorConfig.Custom
                        custom) {
                  this.custom = custom;
                  return this;
                }

                /**
                 * Add a key/value pair to `extraParams` map. A map is initialized for the first
                 * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                 * original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add.Settings.ServicePeriodAnchorConfig#extraParams}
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
                 * Add all map key/value pairs to `extraParams` map. A map is initialized for the
                 * first `put/putAll` call, and subsequent calls add additional key/value pairs to
                 * the original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add.Settings.ServicePeriodAnchorConfig#extraParams}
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
                 * The type of service period anchor config. Defaults to {@code inherit} if omitted.
                 */
                public Builder setType(
                    InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add.Settings
                            .ServicePeriodAnchorConfig.Type
                        type) {
                  this.type = type;
                  return this;
                }
              }

              @Getter
              @EqualsAndHashCode(callSuper = false)
              public static class Custom {
                /**
                 * <strong>Required.</strong> The day of the month the anchor should be. Ranges from
                 * 1 to 31.
                 */
                @SerializedName("day_of_month")
                Long dayOfMonth;

                /**
                 * Map of extra parameters for custom features not available in this client library.
                 * The content in this map is not serialized under this field's
                 * {@code @SerializedName} value. Instead, each key/value pair is serialized as if
                 * the key is a root-level field (serialized) name in this param object.
                 * Effectively, this map is flattened to its parent instance.
                 */
                @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
                Map<String, Object> extraParams;

                /** The hour of the day the anchor should be. Ranges from 0 to 23. */
                @SerializedName("hour")
                Long hour;

                /** The minute of the hour the anchor should be. Ranges from 0 to 59. */
                @SerializedName("minute")
                Long minute;

                /** The month to start full cycle periods. Ranges from 1 to 12. */
                @SerializedName("month")
                Long month;

                /** The second of the minute the anchor should be. Ranges from 0 to 59. */
                @SerializedName("second")
                Long second;

                private Custom(
                    Long dayOfMonth,
                    Map<String, Object> extraParams,
                    Long hour,
                    Long minute,
                    Long month,
                    Long second) {
                  this.dayOfMonth = dayOfMonth;
                  this.extraParams = extraParams;
                  this.hour = hour;
                  this.minute = minute;
                  this.month = month;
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

                  private Long month;

                  private Long second;

                  /** Finalize and obtain parameter instance from this builder. */
                  public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add
                          .Settings.ServicePeriodAnchorConfig.Custom
                      build() {
                    return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction
                        .Add.Settings.ServicePeriodAnchorConfig.Custom(
                        this.dayOfMonth,
                        this.extraParams,
                        this.hour,
                        this.minute,
                        this.month,
                        this.second);
                  }

                  /**
                   * <strong>Required.</strong> The day of the month the anchor should be. Ranges
                   * from 1 to 31.
                   */
                  public Builder setDayOfMonth(Long dayOfMonth) {
                    this.dayOfMonth = dayOfMonth;
                    return this;
                  }

                  /**
                   * Add a key/value pair to `extraParams` map. A map is initialized for the first
                   * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                   * original map. See {@link
                   * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add.Settings.ServicePeriodAnchorConfig.Custom#extraParams}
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
                   * Add all map key/value pairs to `extraParams` map. A map is initialized for the
                   * first `put/putAll` call, and subsequent calls add additional key/value pairs to
                   * the original map. See {@link
                   * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Add.Settings.ServicePeriodAnchorConfig.Custom#extraParams}
                   * for the field documentation.
                   */
                  public Builder putAllExtraParam(Map<String, Object> map) {
                    if (this.extraParams == null) {
                      this.extraParams = new HashMap<>();
                    }
                    this.extraParams.putAll(map);
                    return this;
                  }

                  /** The hour of the day the anchor should be. Ranges from 0 to 23. */
                  public Builder setHour(Long hour) {
                    this.hour = hour;
                    return this;
                  }

                  /** The minute of the hour the anchor should be. Ranges from 0 to 59. */
                  public Builder setMinute(Long minute) {
                    this.minute = minute;
                    return this;
                  }

                  /** The month to start full cycle periods. Ranges from 1 to 12. */
                  public Builder setMonth(Long month) {
                    this.month = month;
                    return this;
                  }

                  /** The second of the minute the anchor should be. Ranges from 0 to 59. */
                  public Builder setSecond(Long second) {
                    this.second = second;
                    return this;
                  }
                }
              }

              public enum Type implements ApiRequestParams.EnumParam {
                @SerializedName("custom")
                CUSTOM("custom"),

                @SerializedName("inherit")
                INHERIT("inherit");

                @Getter(onMethod_ = {@Override})
                private final String value;

                Type(String value) {
                  this.value = value;
                }
              }
            }

            public enum StartDate implements ApiRequestParams.EnumParam {
              @SerializedName("amendment_start")
              AMENDMENT_START("amendment_start"),

              @SerializedName("current_period_end")
              CURRENT_PERIOD_END("current_period_end"),

              @SerializedName("current_period_start")
              CURRENT_PERIOD_START("current_period_start");

              @Getter(onMethod_ = {@Override})
              private final String value;

              StartDate(String value) {
                this.value = value;
              }
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Remove {
          /** The coupon code to remove from the {@code discounts} array. */
          @SerializedName("coupon")
          String coupon;

          /** The ID of a discount to remove from the {@code discounts} array. */
          @SerializedName("discount")
          String discount;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** The ID of a promotion code to remove from the {@code discounts} array. */
          @SerializedName("promotion_code")
          String promotionCode;

          private Remove(
              String coupon,
              String discount,
              Map<String, Object> extraParams,
              String promotionCode) {
            this.coupon = coupon;
            this.discount = discount;
            this.extraParams = extraParams;
            this.promotionCode = promotionCode;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private String coupon;

            private String discount;

            private Map<String, Object> extraParams;

            private String promotionCode;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Remove
                build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Remove(
                  this.coupon, this.discount, this.extraParams, this.promotionCode);
            }

            /** The coupon code to remove from the {@code discounts} array. */
            public Builder setCoupon(String coupon) {
              this.coupon = coupon;
              return this;
            }

            /** The ID of a discount to remove from the {@code discounts} array. */
            public Builder setDiscount(String discount) {
              this.discount = discount;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Remove#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Remove#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** The ID of a promotion code to remove from the {@code discounts} array. */
            public Builder setPromotionCode(String promotionCode) {
              this.promotionCode = promotionCode;
              return this;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Set {
          /** The coupon code to replace the {@code discounts} array with. */
          @SerializedName("coupon")
          String coupon;

          /** An ID of an existing discount to replace the {@code discounts} array with. */
          @SerializedName("discount")
          String discount;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** An ID of an existing promotion code to replace the {@code discounts} array with. */
          @SerializedName("promotion_code")
          String promotionCode;

          /** Settings for discount application including service period anchoring. */
          @SerializedName("settings")
          Settings settings;

          private Set(
              String coupon,
              String discount,
              Map<String, Object> extraParams,
              String promotionCode,
              Settings settings) {
            this.coupon = coupon;
            this.discount = discount;
            this.extraParams = extraParams;
            this.promotionCode = promotionCode;
            this.settings = settings;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private String coupon;

            private String discount;

            private Map<String, Object> extraParams;

            private String promotionCode;

            private Settings settings;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Set build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Set(
                  this.coupon, this.discount, this.extraParams, this.promotionCode, this.settings);
            }

            /** The coupon code to replace the {@code discounts} array with. */
            public Builder setCoupon(String coupon) {
              this.coupon = coupon;
              return this;
            }

            /** An ID of an existing discount to replace the {@code discounts} array with. */
            public Builder setDiscount(String discount) {
              this.discount = discount;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Set#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Set#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** An ID of an existing promotion code to replace the {@code discounts} array with. */
            public Builder setPromotionCode(String promotionCode) {
              this.promotionCode = promotionCode;
              return this;
            }

            /** Settings for discount application including service period anchoring. */
            public Builder setSettings(
                InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Set.Settings
                    settings) {
              this.settings = settings;
              return this;
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class Settings {
            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /** Configures service period cycle anchoring. */
            @SerializedName("service_period_anchor_config")
            ServicePeriodAnchorConfig servicePeriodAnchorConfig;

            /**
             * The start date of the discount's service period when applying a coupon or promotion
             * code with a service period duration. Defaults to {@code amendment_start} if omitted.
             */
            @SerializedName("start_date")
            StartDate startDate;

            private Settings(
                Map<String, Object> extraParams,
                ServicePeriodAnchorConfig servicePeriodAnchorConfig,
                StartDate startDate) {
              this.extraParams = extraParams;
              this.servicePeriodAnchorConfig = servicePeriodAnchorConfig;
              this.startDate = startDate;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private Map<String, Object> extraParams;

              private ServicePeriodAnchorConfig servicePeriodAnchorConfig;

              private StartDate startDate;

              /** Finalize and obtain parameter instance from this builder. */
              public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Set
                      .Settings
                  build() {
                return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Set
                    .Settings(this.extraParams, this.servicePeriodAnchorConfig, this.startDate);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Set.Settings#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Set.Settings#extraParams}
               * for the field documentation.
               */
              public Builder putAllExtraParam(Map<String, Object> map) {
                if (this.extraParams == null) {
                  this.extraParams = new HashMap<>();
                }
                this.extraParams.putAll(map);
                return this;
              }

              /** Configures service period cycle anchoring. */
              public Builder setServicePeriodAnchorConfig(
                  InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Set.Settings
                          .ServicePeriodAnchorConfig
                      servicePeriodAnchorConfig) {
                this.servicePeriodAnchorConfig = servicePeriodAnchorConfig;
                return this;
              }

              /**
               * The start date of the discount's service period when applying a coupon or promotion
               * code with a service period duration. Defaults to {@code amendment_start} if
               * omitted.
               */
              public Builder setStartDate(
                  InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Set.Settings
                          .StartDate
                      startDate) {
                this.startDate = startDate;
                return this;
              }
            }

            @Getter
            @EqualsAndHashCode(callSuper = false)
            public static class ServicePeriodAnchorConfig {
              /**
               * Anchor the service period to a custom date. Type must be {@code custom} to specify.
               */
              @SerializedName("custom")
              Custom custom;

              /**
               * Map of extra parameters for custom features not available in this client library.
               * The content in this map is not serialized under this field's
               * {@code @SerializedName} value. Instead, each key/value pair is serialized as if the
               * key is a root-level field (serialized) name in this param object. Effectively, this
               * map is flattened to its parent instance.
               */
              @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
              Map<String, Object> extraParams;

              /**
               * The type of service period anchor config. Defaults to {@code inherit} if omitted.
               */
              @SerializedName("type")
              Type type;

              private ServicePeriodAnchorConfig(
                  Custom custom, Map<String, Object> extraParams, Type type) {
                this.custom = custom;
                this.extraParams = extraParams;
                this.type = type;
              }

              public static Builder builder() {
                return new Builder();
              }

              public static class Builder {
                private Custom custom;

                private Map<String, Object> extraParams;

                private Type type;

                /** Finalize and obtain parameter instance from this builder. */
                public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Set
                        .Settings.ServicePeriodAnchorConfig
                    build() {
                  return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Set
                      .Settings.ServicePeriodAnchorConfig(this.custom, this.extraParams, this.type);
                }

                /**
                 * Anchor the service period to a custom date. Type must be {@code custom} to
                 * specify.
                 */
                public Builder setCustom(
                    InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Set.Settings
                            .ServicePeriodAnchorConfig.Custom
                        custom) {
                  this.custom = custom;
                  return this;
                }

                /**
                 * Add a key/value pair to `extraParams` map. A map is initialized for the first
                 * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                 * original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Set.Settings.ServicePeriodAnchorConfig#extraParams}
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
                 * Add all map key/value pairs to `extraParams` map. A map is initialized for the
                 * first `put/putAll` call, and subsequent calls add additional key/value pairs to
                 * the original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Set.Settings.ServicePeriodAnchorConfig#extraParams}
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
                 * The type of service period anchor config. Defaults to {@code inherit} if omitted.
                 */
                public Builder setType(
                    InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Set.Settings
                            .ServicePeriodAnchorConfig.Type
                        type) {
                  this.type = type;
                  return this;
                }
              }

              @Getter
              @EqualsAndHashCode(callSuper = false)
              public static class Custom {
                /**
                 * <strong>Required.</strong> The day of the month the anchor should be. Ranges from
                 * 1 to 31.
                 */
                @SerializedName("day_of_month")
                Long dayOfMonth;

                /**
                 * Map of extra parameters for custom features not available in this client library.
                 * The content in this map is not serialized under this field's
                 * {@code @SerializedName} value. Instead, each key/value pair is serialized as if
                 * the key is a root-level field (serialized) name in this param object.
                 * Effectively, this map is flattened to its parent instance.
                 */
                @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
                Map<String, Object> extraParams;

                /** The hour of the day the anchor should be. Ranges from 0 to 23. */
                @SerializedName("hour")
                Long hour;

                /** The minute of the hour the anchor should be. Ranges from 0 to 59. */
                @SerializedName("minute")
                Long minute;

                /** The month to start full cycle periods. Ranges from 1 to 12. */
                @SerializedName("month")
                Long month;

                /** The second of the minute the anchor should be. Ranges from 0 to 59. */
                @SerializedName("second")
                Long second;

                private Custom(
                    Long dayOfMonth,
                    Map<String, Object> extraParams,
                    Long hour,
                    Long minute,
                    Long month,
                    Long second) {
                  this.dayOfMonth = dayOfMonth;
                  this.extraParams = extraParams;
                  this.hour = hour;
                  this.minute = minute;
                  this.month = month;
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

                  private Long month;

                  private Long second;

                  /** Finalize and obtain parameter instance from this builder. */
                  public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Set
                          .Settings.ServicePeriodAnchorConfig.Custom
                      build() {
                    return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction
                        .Set.Settings.ServicePeriodAnchorConfig.Custom(
                        this.dayOfMonth,
                        this.extraParams,
                        this.hour,
                        this.minute,
                        this.month,
                        this.second);
                  }

                  /**
                   * <strong>Required.</strong> The day of the month the anchor should be. Ranges
                   * from 1 to 31.
                   */
                  public Builder setDayOfMonth(Long dayOfMonth) {
                    this.dayOfMonth = dayOfMonth;
                    return this;
                  }

                  /**
                   * Add a key/value pair to `extraParams` map. A map is initialized for the first
                   * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                   * original map. See {@link
                   * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Set.Settings.ServicePeriodAnchorConfig.Custom#extraParams}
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
                   * Add all map key/value pairs to `extraParams` map. A map is initialized for the
                   * first `put/putAll` call, and subsequent calls add additional key/value pairs to
                   * the original map. See {@link
                   * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.DiscountAction.Set.Settings.ServicePeriodAnchorConfig.Custom#extraParams}
                   * for the field documentation.
                   */
                  public Builder putAllExtraParam(Map<String, Object> map) {
                    if (this.extraParams == null) {
                      this.extraParams = new HashMap<>();
                    }
                    this.extraParams.putAll(map);
                    return this;
                  }

                  /** The hour of the day the anchor should be. Ranges from 0 to 23. */
                  public Builder setHour(Long hour) {
                    this.hour = hour;
                    return this;
                  }

                  /** The minute of the hour the anchor should be. Ranges from 0 to 59. */
                  public Builder setMinute(Long minute) {
                    this.minute = minute;
                    return this;
                  }

                  /** The month to start full cycle periods. Ranges from 1 to 12. */
                  public Builder setMonth(Long month) {
                    this.month = month;
                    return this;
                  }

                  /** The second of the minute the anchor should be. Ranges from 0 to 59. */
                  public Builder setSecond(Long second) {
                    this.second = second;
                    return this;
                  }
                }
              }

              public enum Type implements ApiRequestParams.EnumParam {
                @SerializedName("custom")
                CUSTOM("custom"),

                @SerializedName("inherit")
                INHERIT("inherit");

                @Getter(onMethod_ = {@Override})
                private final String value;

                Type(String value) {
                  this.value = value;
                }
              }
            }

            public enum StartDate implements ApiRequestParams.EnumParam {
              @SerializedName("amendment_start")
              AMENDMENT_START("amendment_start"),

              @SerializedName("current_period_end")
              CURRENT_PERIOD_END("current_period_end"),

              @SerializedName("current_period_start")
              CURRENT_PERIOD_START("current_period_start");

              @Getter(onMethod_ = {@Override})
              private final String value;

              StartDate(String value) {
                this.value = value;
              }
            }
          }
        }

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("add")
          ADD("add"),

          @SerializedName("remove")
          REMOVE("remove"),

          @SerializedName("set")
          SET("set");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Type(String value) {
            this.value = value;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class ItemAction {
        /**
         * Details of the subscription item to add. If an item with the same {@code price} exists,
         * it will be replaced by this new item. Otherwise, it adds the new item.
         */
        @SerializedName("add")
        Add add;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** Details of the subscription item to remove. */
        @SerializedName("remove")
        Remove remove;

        /**
         * Details of the subscription item to replace the existing items with. If an item with the
         * {@code set[price]} already exists, the {@code items} array is not cleared. Instead, all
         * of the other {@code set} properties that are passed in this request will replace the
         * existing values for the configuration item.
         */
        @SerializedName("set")
        Set set;

        /** <strong>Required.</strong> Determines the type of item action. */
        @SerializedName("type")
        Type type;

        private ItemAction(
            Add add, Map<String, Object> extraParams, Remove remove, Set set, Type type) {
          this.add = add;
          this.extraParams = extraParams;
          this.remove = remove;
          this.set = set;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Add add;

          private Map<String, Object> extraParams;

          private Remove remove;

          private Set set;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction(
                this.add, this.extraParams, this.remove, this.set, this.type);
          }

          /**
           * Details of the subscription item to add. If an item with the same {@code price} exists,
           * it will be replaced by this new item. Otherwise, it adds the new item.
           */
          public Builder setAdd(
              InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add add) {
            this.add = add;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction#extraParams} for the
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
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction#extraParams} for the
           * field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** Details of the subscription item to remove. */
          public Builder setRemove(
              InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Remove remove) {
            this.remove = remove;
            return this;
          }

          /**
           * Details of the subscription item to replace the existing items with. If an item with
           * the {@code set[price]} already exists, the {@code items} array is not cleared. Instead,
           * all of the other {@code set} properties that are passed in this request will replace
           * the existing values for the configuration item.
           */
          public Builder setSet(
              InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set set) {
            this.set = set;
            return this;
          }

          /** <strong>Required.</strong> Determines the type of item action. */
          public Builder setType(
              InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Type type) {
            this.type = type;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Add {
          /**
           * The discounts applied to the item. Subscription item discounts are applied before
           * subscription discounts.
           */
          @SerializedName("discounts")
          List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount>
              discounts;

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
           * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can
           * attach to an object. This can be useful for storing additional information about the
           * object in a structured format. Individual keys can be unset by posting an empty value
           * to them. All keys can be unset by posting an empty value to {@code metadata}.
           */
          @SerializedName("metadata")
          Map<String, String> metadata;

          /** <strong>Required.</strong> The ID of the price object. */
          @SerializedName("price")
          String price;

          /** Quantity for this item. */
          @SerializedName("quantity")
          Long quantity;

          /**
           * The tax rates that apply to this subscription item. When set, the {@code
           * default_tax_rates} on the subscription do not apply to this {@code subscription_item}.
           */
          @SerializedName("tax_rates")
          List<String> taxRates;

          /** Options that configure the trial on the subscription item. */
          @SerializedName("trial")
          Trial trial;

          /** The ID of the trial offer to apply to the configuration item. */
          @SerializedName("trial_offer")
          String trialOffer;

          private Add(
              List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount>
                  discounts,
              Map<String, Object> extraParams,
              Map<String, String> metadata,
              String price,
              Long quantity,
              List<String> taxRates,
              Trial trial,
              String trialOffer) {
            this.discounts = discounts;
            this.extraParams = extraParams;
            this.metadata = metadata;
            this.price = price;
            this.quantity = quantity;
            this.taxRates = taxRates;
            this.trial = trial;
            this.trialOffer = trialOffer;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private List<
                    InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount>
                discounts;

            private Map<String, Object> extraParams;

            private Map<String, String> metadata;

            private String price;

            private Long quantity;

            private List<String> taxRates;

            private Trial trial;

            private String trialOffer;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add(
                  this.discounts,
                  this.extraParams,
                  this.metadata,
                  this.price,
                  this.quantity,
                  this.taxRates,
                  this.trial,
                  this.trialOffer);
            }

            /**
             * Add an element to `discounts` list. A list is initialized for the first `add/addAll`
             * call, and subsequent calls adds additional elements to the original list. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add#discounts} for
             * the field documentation.
             */
            public Builder addDiscount(
                InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount
                    element) {
              if (this.discounts == null) {
                this.discounts = new ArrayList<>();
              }
              this.discounts.add(element);
              return this;
            }

            /**
             * Add all elements to `discounts` list. A list is initialized for the first
             * `add/addAll` call, and subsequent calls adds additional elements to the original
             * list. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add#discounts} for
             * the field documentation.
             */
            public Builder addAllDiscount(
                List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount>
                    elements) {
              if (this.discounts == null) {
                this.discounts = new ArrayList<>();
              }
              this.discounts.addAll(elements);
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add#extraParams} for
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add#extraParams} for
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
             * Add a key/value pair to `metadata` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add#metadata} for the
             * field documentation.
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add#metadata} for the
             * field documentation.
             */
            public Builder putAllMetadata(Map<String, String> map) {
              if (this.metadata == null) {
                this.metadata = new HashMap<>();
              }
              this.metadata.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> The ID of the price object. */
            public Builder setPrice(String price) {
              this.price = price;
              return this;
            }

            /** Quantity for this item. */
            public Builder setQuantity(Long quantity) {
              this.quantity = quantity;
              return this;
            }

            /**
             * Add an element to `taxRates` list. A list is initialized for the first `add/addAll`
             * call, and subsequent calls adds additional elements to the original list. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add#taxRates} for the
             * field documentation.
             */
            public Builder addTaxRate(String element) {
              if (this.taxRates == null) {
                this.taxRates = new ArrayList<>();
              }
              this.taxRates.add(element);
              return this;
            }

            /**
             * Add all elements to `taxRates` list. A list is initialized for the first `add/addAll`
             * call, and subsequent calls adds additional elements to the original list. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add#taxRates} for the
             * field documentation.
             */
            public Builder addAllTaxRate(List<String> elements) {
              if (this.taxRates == null) {
                this.taxRates = new ArrayList<>();
              }
              this.taxRates.addAll(elements);
              return this;
            }

            /** Options that configure the trial on the subscription item. */
            public Builder setTrial(
                InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Trial trial) {
              this.trial = trial;
              return this;
            }

            /** The ID of the trial offer to apply to the configuration item. */
            public Builder setTrialOffer(String trialOffer) {
              this.trialOffer = trialOffer;
              return this;
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class Discount {
            /** ID of the coupon to create a new discount for. */
            @SerializedName("coupon")
            String coupon;

            /** ID of an existing discount on the object (or one of its ancestors) to reuse. */
            @SerializedName("discount")
            String discount;

            /** Details to determine how long the discount should be applied for. */
            @SerializedName("discount_end")
            DiscountEnd discountEnd;

            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /** ID of the promotion code to create a new discount for. */
            @SerializedName("promotion_code")
            String promotionCode;

            /** Settings for discount application including service period anchoring. */
            @SerializedName("settings")
            Settings settings;

            private Discount(
                String coupon,
                String discount,
                DiscountEnd discountEnd,
                Map<String, Object> extraParams,
                String promotionCode,
                Settings settings) {
              this.coupon = coupon;
              this.discount = discount;
              this.discountEnd = discountEnd;
              this.extraParams = extraParams;
              this.promotionCode = promotionCode;
              this.settings = settings;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private String coupon;

              private String discount;

              private DiscountEnd discountEnd;

              private Map<String, Object> extraParams;

              private String promotionCode;

              private Settings settings;

              /** Finalize and obtain parameter instance from this builder. */
              public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount
                  build() {
                return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add
                    .Discount(
                    this.coupon,
                    this.discount,
                    this.discountEnd,
                    this.extraParams,
                    this.promotionCode,
                    this.settings);
              }

              /** ID of the coupon to create a new discount for. */
              public Builder setCoupon(String coupon) {
                this.coupon = coupon;
                return this;
              }

              /** ID of an existing discount on the object (or one of its ancestors) to reuse. */
              public Builder setDiscount(String discount) {
                this.discount = discount;
                return this;
              }

              /** Details to determine how long the discount should be applied for. */
              public Builder setDiscountEnd(
                  InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount
                          .DiscountEnd
                      discountEnd) {
                this.discountEnd = discountEnd;
                return this;
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount#extraParams}
               * for the field documentation.
               */
              public Builder putAllExtraParam(Map<String, Object> map) {
                if (this.extraParams == null) {
                  this.extraParams = new HashMap<>();
                }
                this.extraParams.putAll(map);
                return this;
              }

              /** ID of the promotion code to create a new discount for. */
              public Builder setPromotionCode(String promotionCode) {
                this.promotionCode = promotionCode;
                return this;
              }

              /** Settings for discount application including service period anchoring. */
              public Builder setSettings(
                  InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount
                          .Settings
                      settings) {
                this.settings = settings;
                return this;
              }
            }

            @Getter
            @EqualsAndHashCode(callSuper = false)
            public static class DiscountEnd {
              /** Time span for the redeemed discount. */
              @SerializedName("duration")
              Duration duration;

              /**
               * Map of extra parameters for custom features not available in this client library.
               * The content in this map is not serialized under this field's
               * {@code @SerializedName} value. Instead, each key/value pair is serialized as if the
               * key is a root-level field (serialized) name in this param object. Effectively, this
               * map is flattened to its parent instance.
               */
              @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
              Map<String, Object> extraParams;

              /** A precise Unix timestamp for the discount to end. Must be in the future. */
              @SerializedName("timestamp")
              Long timestamp;

              /**
               * <strong>Required.</strong> The type of calculation made to determine when the
               * discount ends.
               */
              @SerializedName("type")
              Type type;

              private DiscountEnd(
                  Duration duration, Map<String, Object> extraParams, Long timestamp, Type type) {
                this.duration = duration;
                this.extraParams = extraParams;
                this.timestamp = timestamp;
                this.type = type;
              }

              public static Builder builder() {
                return new Builder();
              }

              public static class Builder {
                private Duration duration;

                private Map<String, Object> extraParams;

                private Long timestamp;

                private Type type;

                /** Finalize and obtain parameter instance from this builder. */
                public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount
                        .DiscountEnd
                    build() {
                  return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add
                      .Discount.DiscountEnd(
                      this.duration, this.extraParams, this.timestamp, this.type);
                }

                /** Time span for the redeemed discount. */
                public Builder setDuration(
                    InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount
                            .DiscountEnd.Duration
                        duration) {
                  this.duration = duration;
                  return this;
                }

                /**
                 * Add a key/value pair to `extraParams` map. A map is initialized for the first
                 * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                 * original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount.DiscountEnd#extraParams}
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
                 * Add all map key/value pairs to `extraParams` map. A map is initialized for the
                 * first `put/putAll` call, and subsequent calls add additional key/value pairs to
                 * the original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount.DiscountEnd#extraParams}
                 * for the field documentation.
                 */
                public Builder putAllExtraParam(Map<String, Object> map) {
                  if (this.extraParams == null) {
                    this.extraParams = new HashMap<>();
                  }
                  this.extraParams.putAll(map);
                  return this;
                }

                /** A precise Unix timestamp for the discount to end. Must be in the future. */
                public Builder setTimestamp(Long timestamp) {
                  this.timestamp = timestamp;
                  return this;
                }

                /**
                 * <strong>Required.</strong> The type of calculation made to determine when the
                 * discount ends.
                 */
                public Builder setType(
                    InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount
                            .DiscountEnd.Type
                        type) {
                  this.type = type;
                  return this;
                }
              }

              @Getter
              @EqualsAndHashCode(callSuper = false)
              public static class Duration {
                /**
                 * Map of extra parameters for custom features not available in this client library.
                 * The content in this map is not serialized under this field's
                 * {@code @SerializedName} value. Instead, each key/value pair is serialized as if
                 * the key is a root-level field (serialized) name in this param object.
                 * Effectively, this map is flattened to its parent instance.
                 */
                @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
                Map<String, Object> extraParams;

                /**
                 * <strong>Required.</strong> Specifies a type of interval unit. Either {@code day},
                 * {@code week}, {@code month} or {@code year}.
                 */
                @SerializedName("interval")
                Interval interval;

                /**
                 * <strong>Required.</strong> The number of intervals, as an whole number greater
                 * than 0. Stripe multiplies this by the interval type to get the overall duration.
                 */
                @SerializedName("interval_count")
                Long intervalCount;

                private Duration(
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
                  public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add
                          .Discount.DiscountEnd.Duration
                      build() {
                    return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add
                        .Discount.DiscountEnd.Duration(
                        this.extraParams, this.interval, this.intervalCount);
                  }

                  /**
                   * Add a key/value pair to `extraParams` map. A map is initialized for the first
                   * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                   * original map. See {@link
                   * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount.DiscountEnd.Duration#extraParams}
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
                   * Add all map key/value pairs to `extraParams` map. A map is initialized for the
                   * first `put/putAll` call, and subsequent calls add additional key/value pairs to
                   * the original map. See {@link
                   * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount.DiscountEnd.Duration#extraParams}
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
                   * <strong>Required.</strong> Specifies a type of interval unit. Either {@code
                   * day}, {@code week}, {@code month} or {@code year}.
                   */
                  public Builder setInterval(
                      InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount
                              .DiscountEnd.Duration.Interval
                          interval) {
                    this.interval = interval;
                    return this;
                  }

                  /**
                   * <strong>Required.</strong> The number of intervals, as an whole number greater
                   * than 0. Stripe multiplies this by the interval type to get the overall
                   * duration.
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

              public enum Type implements ApiRequestParams.EnumParam {
                @SerializedName("duration")
                DURATION("duration"),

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
            public static class Settings {
              /**
               * Map of extra parameters for custom features not available in this client library.
               * The content in this map is not serialized under this field's
               * {@code @SerializedName} value. Instead, each key/value pair is serialized as if the
               * key is a root-level field (serialized) name in this param object. Effectively, this
               * map is flattened to its parent instance.
               */
              @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
              Map<String, Object> extraParams;

              /** Configures service period cycle anchoring. */
              @SerializedName("service_period_anchor_config")
              ServicePeriodAnchorConfig servicePeriodAnchorConfig;

              /**
               * The start date of the discount's service period when applying a coupon or promotion
               * code with a service period duration. Defaults to {@code amendment_start} if
               * omitted.
               */
              @SerializedName("start_date")
              StartDate startDate;

              private Settings(
                  Map<String, Object> extraParams,
                  ServicePeriodAnchorConfig servicePeriodAnchorConfig,
                  StartDate startDate) {
                this.extraParams = extraParams;
                this.servicePeriodAnchorConfig = servicePeriodAnchorConfig;
                this.startDate = startDate;
              }

              public static Builder builder() {
                return new Builder();
              }

              public static class Builder {
                private Map<String, Object> extraParams;

                private ServicePeriodAnchorConfig servicePeriodAnchorConfig;

                private StartDate startDate;

                /** Finalize and obtain parameter instance from this builder. */
                public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount
                        .Settings
                    build() {
                  return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add
                      .Discount.Settings(
                      this.extraParams, this.servicePeriodAnchorConfig, this.startDate);
                }

                /**
                 * Add a key/value pair to `extraParams` map. A map is initialized for the first
                 * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                 * original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount.Settings#extraParams}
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
                 * Add all map key/value pairs to `extraParams` map. A map is initialized for the
                 * first `put/putAll` call, and subsequent calls add additional key/value pairs to
                 * the original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount.Settings#extraParams}
                 * for the field documentation.
                 */
                public Builder putAllExtraParam(Map<String, Object> map) {
                  if (this.extraParams == null) {
                    this.extraParams = new HashMap<>();
                  }
                  this.extraParams.putAll(map);
                  return this;
                }

                /** Configures service period cycle anchoring. */
                public Builder setServicePeriodAnchorConfig(
                    InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount
                            .Settings.ServicePeriodAnchorConfig
                        servicePeriodAnchorConfig) {
                  this.servicePeriodAnchorConfig = servicePeriodAnchorConfig;
                  return this;
                }

                /**
                 * The start date of the discount's service period when applying a coupon or
                 * promotion code with a service period duration. Defaults to {@code
                 * amendment_start} if omitted.
                 */
                public Builder setStartDate(
                    InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount
                            .Settings.StartDate
                        startDate) {
                  this.startDate = startDate;
                  return this;
                }
              }

              @Getter
              @EqualsAndHashCode(callSuper = false)
              public static class ServicePeriodAnchorConfig {
                /**
                 * Anchor the service period to a custom date. Type must be {@code custom} to
                 * specify.
                 */
                @SerializedName("custom")
                Custom custom;

                /**
                 * Map of extra parameters for custom features not available in this client library.
                 * The content in this map is not serialized under this field's
                 * {@code @SerializedName} value. Instead, each key/value pair is serialized as if
                 * the key is a root-level field (serialized) name in this param object.
                 * Effectively, this map is flattened to its parent instance.
                 */
                @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
                Map<String, Object> extraParams;

                /**
                 * The type of service period anchor config. Defaults to {@code inherit} if omitted.
                 */
                @SerializedName("type")
                Type type;

                private ServicePeriodAnchorConfig(
                    Custom custom, Map<String, Object> extraParams, Type type) {
                  this.custom = custom;
                  this.extraParams = extraParams;
                  this.type = type;
                }

                public static Builder builder() {
                  return new Builder();
                }

                public static class Builder {
                  private Custom custom;

                  private Map<String, Object> extraParams;

                  private Type type;

                  /** Finalize and obtain parameter instance from this builder. */
                  public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add
                          .Discount.Settings.ServicePeriodAnchorConfig
                      build() {
                    return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add
                        .Discount.Settings.ServicePeriodAnchorConfig(
                        this.custom, this.extraParams, this.type);
                  }

                  /**
                   * Anchor the service period to a custom date. Type must be {@code custom} to
                   * specify.
                   */
                  public Builder setCustom(
                      InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount
                              .Settings.ServicePeriodAnchorConfig.Custom
                          custom) {
                    this.custom = custom;
                    return this;
                  }

                  /**
                   * Add a key/value pair to `extraParams` map. A map is initialized for the first
                   * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                   * original map. See {@link
                   * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount.Settings.ServicePeriodAnchorConfig#extraParams}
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
                   * Add all map key/value pairs to `extraParams` map. A map is initialized for the
                   * first `put/putAll` call, and subsequent calls add additional key/value pairs to
                   * the original map. See {@link
                   * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount.Settings.ServicePeriodAnchorConfig#extraParams}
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
                   * The type of service period anchor config. Defaults to {@code inherit} if
                   * omitted.
                   */
                  public Builder setType(
                      InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount
                              .Settings.ServicePeriodAnchorConfig.Type
                          type) {
                    this.type = type;
                    return this;
                  }
                }

                @Getter
                @EqualsAndHashCode(callSuper = false)
                public static class Custom {
                  /**
                   * <strong>Required.</strong> The day of the month the anchor should be. Ranges
                   * from 1 to 31.
                   */
                  @SerializedName("day_of_month")
                  Long dayOfMonth;

                  /**
                   * Map of extra parameters for custom features not available in this client
                   * library. The content in this map is not serialized under this field's
                   * {@code @SerializedName} value. Instead, each key/value pair is serialized as if
                   * the key is a root-level field (serialized) name in this param object.
                   * Effectively, this map is flattened to its parent instance.
                   */
                  @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
                  Map<String, Object> extraParams;

                  /** The hour of the day the anchor should be. Ranges from 0 to 23. */
                  @SerializedName("hour")
                  Long hour;

                  /** The minute of the hour the anchor should be. Ranges from 0 to 59. */
                  @SerializedName("minute")
                  Long minute;

                  /** The month to start full cycle periods. Ranges from 1 to 12. */
                  @SerializedName("month")
                  Long month;

                  /** The second of the minute the anchor should be. Ranges from 0 to 59. */
                  @SerializedName("second")
                  Long second;

                  private Custom(
                      Long dayOfMonth,
                      Map<String, Object> extraParams,
                      Long hour,
                      Long minute,
                      Long month,
                      Long second) {
                    this.dayOfMonth = dayOfMonth;
                    this.extraParams = extraParams;
                    this.hour = hour;
                    this.minute = minute;
                    this.month = month;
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

                    private Long month;

                    private Long second;

                    /** Finalize and obtain parameter instance from this builder. */
                    public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add
                            .Discount.Settings.ServicePeriodAnchorConfig.Custom
                        build() {
                      return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add
                          .Discount.Settings.ServicePeriodAnchorConfig.Custom(
                          this.dayOfMonth,
                          this.extraParams,
                          this.hour,
                          this.minute,
                          this.month,
                          this.second);
                    }

                    /**
                     * <strong>Required.</strong> The day of the month the anchor should be. Ranges
                     * from 1 to 31.
                     */
                    public Builder setDayOfMonth(Long dayOfMonth) {
                      this.dayOfMonth = dayOfMonth;
                      return this;
                    }

                    /**
                     * Add a key/value pair to `extraParams` map. A map is initialized for the first
                     * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                     * original map. See {@link
                     * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount.Settings.ServicePeriodAnchorConfig.Custom#extraParams}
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
                     * Add all map key/value pairs to `extraParams` map. A map is initialized for
                     * the first `put/putAll` call, and subsequent calls add additional key/value
                     * pairs to the original map. See {@link
                     * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Discount.Settings.ServicePeriodAnchorConfig.Custom#extraParams}
                     * for the field documentation.
                     */
                    public Builder putAllExtraParam(Map<String, Object> map) {
                      if (this.extraParams == null) {
                        this.extraParams = new HashMap<>();
                      }
                      this.extraParams.putAll(map);
                      return this;
                    }

                    /** The hour of the day the anchor should be. Ranges from 0 to 23. */
                    public Builder setHour(Long hour) {
                      this.hour = hour;
                      return this;
                    }

                    /** The minute of the hour the anchor should be. Ranges from 0 to 59. */
                    public Builder setMinute(Long minute) {
                      this.minute = minute;
                      return this;
                    }

                    /** The month to start full cycle periods. Ranges from 1 to 12. */
                    public Builder setMonth(Long month) {
                      this.month = month;
                      return this;
                    }

                    /** The second of the minute the anchor should be. Ranges from 0 to 59. */
                    public Builder setSecond(Long second) {
                      this.second = second;
                      return this;
                    }
                  }
                }

                public enum Type implements ApiRequestParams.EnumParam {
                  @SerializedName("custom")
                  CUSTOM("custom"),

                  @SerializedName("inherit")
                  INHERIT("inherit");

                  @Getter(onMethod_ = {@Override})
                  private final String value;

                  Type(String value) {
                    this.value = value;
                  }
                }
              }

              public enum StartDate implements ApiRequestParams.EnumParam {
                @SerializedName("amendment_start")
                AMENDMENT_START("amendment_start"),

                @SerializedName("current_period_end")
                CURRENT_PERIOD_END("current_period_end"),

                @SerializedName("current_period_start")
                CURRENT_PERIOD_START("current_period_start");

                @Getter(onMethod_ = {@Override})
                private final String value;

                StartDate(String value) {
                  this.value = value;
                }
              }
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class Trial {
            /**
             * List of price IDs which, if present on the subscription following a paid trial,
             * constitute opting-in to the paid trial. Currently only supports at most 1 price ID.
             */
            @SerializedName("converts_to")
            List<String> convertsTo;

            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /** <strong>Required.</strong> Determines the type of trial for this item. */
            @SerializedName("type")
            Type type;

            private Trial(List<String> convertsTo, Map<String, Object> extraParams, Type type) {
              this.convertsTo = convertsTo;
              this.extraParams = extraParams;
              this.type = type;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private List<String> convertsTo;

              private Map<String, Object> extraParams;

              private Type type;

              /** Finalize and obtain parameter instance from this builder. */
              public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Trial
                  build() {
                return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add
                    .Trial(this.convertsTo, this.extraParams, this.type);
              }

              /**
               * Add an element to `convertsTo` list. A list is initialized for the first
               * `add/addAll` call, and subsequent calls adds additional elements to the original
               * list. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Trial#convertsTo}
               * for the field documentation.
               */
              public Builder addConvertsTo(String element) {
                if (this.convertsTo == null) {
                  this.convertsTo = new ArrayList<>();
                }
                this.convertsTo.add(element);
                return this;
              }

              /**
               * Add all elements to `convertsTo` list. A list is initialized for the first
               * `add/addAll` call, and subsequent calls adds additional elements to the original
               * list. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Trial#convertsTo}
               * for the field documentation.
               */
              public Builder addAllConvertsTo(List<String> elements) {
                if (this.convertsTo == null) {
                  this.convertsTo = new ArrayList<>();
                }
                this.convertsTo.addAll(elements);
                return this;
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Trial#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Trial#extraParams}
               * for the field documentation.
               */
              public Builder putAllExtraParam(Map<String, Object> map) {
                if (this.extraParams == null) {
                  this.extraParams = new HashMap<>();
                }
                this.extraParams.putAll(map);
                return this;
              }

              /** <strong>Required.</strong> Determines the type of trial for this item. */
              public Builder setType(
                  InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Add.Trial.Type
                      type) {
                this.type = type;
                return this;
              }
            }

            public enum Type implements ApiRequestParams.EnumParam {
              @SerializedName("free")
              FREE("free"),

              @SerializedName("paid")
              PAID("paid");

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
        public static class Remove {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> ID of a price to remove. */
          @SerializedName("price")
          String price;

          private Remove(Map<String, Object> extraParams, String price) {
            this.extraParams = extraParams;
            this.price = price;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private String price;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Remove build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Remove(
                  this.extraParams, this.price);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Remove#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Remove#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> ID of a price to remove. */
            public Builder setPrice(String price) {
              this.price = price;
              return this;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Set {
          /**
           * If an item with the {@code price} already exists, passing this will override the {@code
           * discounts} array on the subscription item that matches that price. Otherwise, the
           * {@code items} array is cleared and a single new item is added with the supplied {@code
           * discounts}.
           */
          @SerializedName("discounts")
          List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount>
              discounts;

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
           * If an item with the {@code price} already exists, passing this will override the {@code
           * metadata} on the subscription item that matches that price. Otherwise, the {@code
           * items} array is cleared and a single new item is added with the supplied {@code
           * metadata}.
           */
          @SerializedName("metadata")
          Map<String, String> metadata;

          /** <strong>Required.</strong> The ID of the price object. */
          @SerializedName("price")
          String price;

          /**
           * If an item with the {@code price} already exists, passing this will override the
           * quantity on the subscription item that matches that price. Otherwise, the {@code items}
           * array is cleared and a single new item is added with the supplied {@code quantity}.
           */
          @SerializedName("quantity")
          Long quantity;

          /**
           * If an item with the {@code price} already exists, passing this will override the {@code
           * tax_rates} array on the subscription item that matches that price. Otherwise, the
           * {@code items} array is cleared and a single new item is added with the supplied {@code
           * tax_rates}.
           */
          @SerializedName("tax_rates")
          List<String> taxRates;

          /**
           * If an item with the {@code price} already exists, passing this will override the {@code
           * trial} configuration on the subscription item that matches that price. Otherwise, the
           * {@code items} array is cleared and a single new item is added with the supplied {@code
           * trial}.
           */
          @SerializedName("trial")
          Trial trial;

          /** The ID of the trial offer to apply to the configuration item. */
          @SerializedName("trial_offer")
          String trialOffer;

          private Set(
              List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount>
                  discounts,
              Map<String, Object> extraParams,
              Map<String, String> metadata,
              String price,
              Long quantity,
              List<String> taxRates,
              Trial trial,
              String trialOffer) {
            this.discounts = discounts;
            this.extraParams = extraParams;
            this.metadata = metadata;
            this.price = price;
            this.quantity = quantity;
            this.taxRates = taxRates;
            this.trial = trial;
            this.trialOffer = trialOffer;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private List<
                    InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount>
                discounts;

            private Map<String, Object> extraParams;

            private Map<String, String> metadata;

            private String price;

            private Long quantity;

            private List<String> taxRates;

            private Trial trial;

            private String trialOffer;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set(
                  this.discounts,
                  this.extraParams,
                  this.metadata,
                  this.price,
                  this.quantity,
                  this.taxRates,
                  this.trial,
                  this.trialOffer);
            }

            /**
             * Add an element to `discounts` list. A list is initialized for the first `add/addAll`
             * call, and subsequent calls adds additional elements to the original list. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set#discounts} for
             * the field documentation.
             */
            public Builder addDiscount(
                InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount
                    element) {
              if (this.discounts == null) {
                this.discounts = new ArrayList<>();
              }
              this.discounts.add(element);
              return this;
            }

            /**
             * Add all elements to `discounts` list. A list is initialized for the first
             * `add/addAll` call, and subsequent calls adds additional elements to the original
             * list. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set#discounts} for
             * the field documentation.
             */
            public Builder addAllDiscount(
                List<InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount>
                    elements) {
              if (this.discounts == null) {
                this.discounts = new ArrayList<>();
              }
              this.discounts.addAll(elements);
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set#extraParams} for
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set#extraParams} for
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
             * Add a key/value pair to `metadata` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set#metadata} for the
             * field documentation.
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set#metadata} for the
             * field documentation.
             */
            public Builder putAllMetadata(Map<String, String> map) {
              if (this.metadata == null) {
                this.metadata = new HashMap<>();
              }
              this.metadata.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> The ID of the price object. */
            public Builder setPrice(String price) {
              this.price = price;
              return this;
            }

            /**
             * If an item with the {@code price} already exists, passing this will override the
             * quantity on the subscription item that matches that price. Otherwise, the {@code
             * items} array is cleared and a single new item is added with the supplied {@code
             * quantity}.
             */
            public Builder setQuantity(Long quantity) {
              this.quantity = quantity;
              return this;
            }

            /**
             * Add an element to `taxRates` list. A list is initialized for the first `add/addAll`
             * call, and subsequent calls adds additional elements to the original list. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set#taxRates} for the
             * field documentation.
             */
            public Builder addTaxRate(String element) {
              if (this.taxRates == null) {
                this.taxRates = new ArrayList<>();
              }
              this.taxRates.add(element);
              return this;
            }

            /**
             * Add all elements to `taxRates` list. A list is initialized for the first `add/addAll`
             * call, and subsequent calls adds additional elements to the original list. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set#taxRates} for the
             * field documentation.
             */
            public Builder addAllTaxRate(List<String> elements) {
              if (this.taxRates == null) {
                this.taxRates = new ArrayList<>();
              }
              this.taxRates.addAll(elements);
              return this;
            }

            /**
             * If an item with the {@code price} already exists, passing this will override the
             * {@code trial} configuration on the subscription item that matches that price.
             * Otherwise, the {@code items} array is cleared and a single new item is added with the
             * supplied {@code trial}.
             */
            public Builder setTrial(
                InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Trial trial) {
              this.trial = trial;
              return this;
            }

            /** The ID of the trial offer to apply to the configuration item. */
            public Builder setTrialOffer(String trialOffer) {
              this.trialOffer = trialOffer;
              return this;
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class Discount {
            /** ID of the coupon to create a new discount for. */
            @SerializedName("coupon")
            String coupon;

            /** ID of an existing discount on the object (or one of its ancestors) to reuse. */
            @SerializedName("discount")
            String discount;

            /** Details to determine how long the discount should be applied for. */
            @SerializedName("discount_end")
            DiscountEnd discountEnd;

            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /** ID of the promotion code to create a new discount for. */
            @SerializedName("promotion_code")
            String promotionCode;

            /** Settings for discount application including service period anchoring. */
            @SerializedName("settings")
            Settings settings;

            private Discount(
                String coupon,
                String discount,
                DiscountEnd discountEnd,
                Map<String, Object> extraParams,
                String promotionCode,
                Settings settings) {
              this.coupon = coupon;
              this.discount = discount;
              this.discountEnd = discountEnd;
              this.extraParams = extraParams;
              this.promotionCode = promotionCode;
              this.settings = settings;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private String coupon;

              private String discount;

              private DiscountEnd discountEnd;

              private Map<String, Object> extraParams;

              private String promotionCode;

              private Settings settings;

              /** Finalize and obtain parameter instance from this builder. */
              public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount
                  build() {
                return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set
                    .Discount(
                    this.coupon,
                    this.discount,
                    this.discountEnd,
                    this.extraParams,
                    this.promotionCode,
                    this.settings);
              }

              /** ID of the coupon to create a new discount for. */
              public Builder setCoupon(String coupon) {
                this.coupon = coupon;
                return this;
              }

              /** ID of an existing discount on the object (or one of its ancestors) to reuse. */
              public Builder setDiscount(String discount) {
                this.discount = discount;
                return this;
              }

              /** Details to determine how long the discount should be applied for. */
              public Builder setDiscountEnd(
                  InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount
                          .DiscountEnd
                      discountEnd) {
                this.discountEnd = discountEnd;
                return this;
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount#extraParams}
               * for the field documentation.
               */
              public Builder putAllExtraParam(Map<String, Object> map) {
                if (this.extraParams == null) {
                  this.extraParams = new HashMap<>();
                }
                this.extraParams.putAll(map);
                return this;
              }

              /** ID of the promotion code to create a new discount for. */
              public Builder setPromotionCode(String promotionCode) {
                this.promotionCode = promotionCode;
                return this;
              }

              /** Settings for discount application including service period anchoring. */
              public Builder setSettings(
                  InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount
                          .Settings
                      settings) {
                this.settings = settings;
                return this;
              }
            }

            @Getter
            @EqualsAndHashCode(callSuper = false)
            public static class DiscountEnd {
              /** Time span for the redeemed discount. */
              @SerializedName("duration")
              Duration duration;

              /**
               * Map of extra parameters for custom features not available in this client library.
               * The content in this map is not serialized under this field's
               * {@code @SerializedName} value. Instead, each key/value pair is serialized as if the
               * key is a root-level field (serialized) name in this param object. Effectively, this
               * map is flattened to its parent instance.
               */
              @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
              Map<String, Object> extraParams;

              /** A precise Unix timestamp for the discount to end. Must be in the future. */
              @SerializedName("timestamp")
              Long timestamp;

              /**
               * <strong>Required.</strong> The type of calculation made to determine when the
               * discount ends.
               */
              @SerializedName("type")
              Type type;

              private DiscountEnd(
                  Duration duration, Map<String, Object> extraParams, Long timestamp, Type type) {
                this.duration = duration;
                this.extraParams = extraParams;
                this.timestamp = timestamp;
                this.type = type;
              }

              public static Builder builder() {
                return new Builder();
              }

              public static class Builder {
                private Duration duration;

                private Map<String, Object> extraParams;

                private Long timestamp;

                private Type type;

                /** Finalize and obtain parameter instance from this builder. */
                public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount
                        .DiscountEnd
                    build() {
                  return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set
                      .Discount.DiscountEnd(
                      this.duration, this.extraParams, this.timestamp, this.type);
                }

                /** Time span for the redeemed discount. */
                public Builder setDuration(
                    InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount
                            .DiscountEnd.Duration
                        duration) {
                  this.duration = duration;
                  return this;
                }

                /**
                 * Add a key/value pair to `extraParams` map. A map is initialized for the first
                 * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                 * original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount.DiscountEnd#extraParams}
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
                 * Add all map key/value pairs to `extraParams` map. A map is initialized for the
                 * first `put/putAll` call, and subsequent calls add additional key/value pairs to
                 * the original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount.DiscountEnd#extraParams}
                 * for the field documentation.
                 */
                public Builder putAllExtraParam(Map<String, Object> map) {
                  if (this.extraParams == null) {
                    this.extraParams = new HashMap<>();
                  }
                  this.extraParams.putAll(map);
                  return this;
                }

                /** A precise Unix timestamp for the discount to end. Must be in the future. */
                public Builder setTimestamp(Long timestamp) {
                  this.timestamp = timestamp;
                  return this;
                }

                /**
                 * <strong>Required.</strong> The type of calculation made to determine when the
                 * discount ends.
                 */
                public Builder setType(
                    InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount
                            .DiscountEnd.Type
                        type) {
                  this.type = type;
                  return this;
                }
              }

              @Getter
              @EqualsAndHashCode(callSuper = false)
              public static class Duration {
                /**
                 * Map of extra parameters for custom features not available in this client library.
                 * The content in this map is not serialized under this field's
                 * {@code @SerializedName} value. Instead, each key/value pair is serialized as if
                 * the key is a root-level field (serialized) name in this param object.
                 * Effectively, this map is flattened to its parent instance.
                 */
                @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
                Map<String, Object> extraParams;

                /**
                 * <strong>Required.</strong> Specifies a type of interval unit. Either {@code day},
                 * {@code week}, {@code month} or {@code year}.
                 */
                @SerializedName("interval")
                Interval interval;

                /**
                 * <strong>Required.</strong> The number of intervals, as an whole number greater
                 * than 0. Stripe multiplies this by the interval type to get the overall duration.
                 */
                @SerializedName("interval_count")
                Long intervalCount;

                private Duration(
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
                  public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set
                          .Discount.DiscountEnd.Duration
                      build() {
                    return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set
                        .Discount.DiscountEnd.Duration(
                        this.extraParams, this.interval, this.intervalCount);
                  }

                  /**
                   * Add a key/value pair to `extraParams` map. A map is initialized for the first
                   * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                   * original map. See {@link
                   * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount.DiscountEnd.Duration#extraParams}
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
                   * Add all map key/value pairs to `extraParams` map. A map is initialized for the
                   * first `put/putAll` call, and subsequent calls add additional key/value pairs to
                   * the original map. See {@link
                   * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount.DiscountEnd.Duration#extraParams}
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
                   * <strong>Required.</strong> Specifies a type of interval unit. Either {@code
                   * day}, {@code week}, {@code month} or {@code year}.
                   */
                  public Builder setInterval(
                      InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount
                              .DiscountEnd.Duration.Interval
                          interval) {
                    this.interval = interval;
                    return this;
                  }

                  /**
                   * <strong>Required.</strong> The number of intervals, as an whole number greater
                   * than 0. Stripe multiplies this by the interval type to get the overall
                   * duration.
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

              public enum Type implements ApiRequestParams.EnumParam {
                @SerializedName("duration")
                DURATION("duration"),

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
            public static class Settings {
              /**
               * Map of extra parameters for custom features not available in this client library.
               * The content in this map is not serialized under this field's
               * {@code @SerializedName} value. Instead, each key/value pair is serialized as if the
               * key is a root-level field (serialized) name in this param object. Effectively, this
               * map is flattened to its parent instance.
               */
              @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
              Map<String, Object> extraParams;

              /** Configures service period cycle anchoring. */
              @SerializedName("service_period_anchor_config")
              ServicePeriodAnchorConfig servicePeriodAnchorConfig;

              /**
               * The start date of the discount's service period when applying a coupon or promotion
               * code with a service period duration. Defaults to {@code amendment_start} if
               * omitted.
               */
              @SerializedName("start_date")
              StartDate startDate;

              private Settings(
                  Map<String, Object> extraParams,
                  ServicePeriodAnchorConfig servicePeriodAnchorConfig,
                  StartDate startDate) {
                this.extraParams = extraParams;
                this.servicePeriodAnchorConfig = servicePeriodAnchorConfig;
                this.startDate = startDate;
              }

              public static Builder builder() {
                return new Builder();
              }

              public static class Builder {
                private Map<String, Object> extraParams;

                private ServicePeriodAnchorConfig servicePeriodAnchorConfig;

                private StartDate startDate;

                /** Finalize and obtain parameter instance from this builder. */
                public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount
                        .Settings
                    build() {
                  return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set
                      .Discount.Settings(
                      this.extraParams, this.servicePeriodAnchorConfig, this.startDate);
                }

                /**
                 * Add a key/value pair to `extraParams` map. A map is initialized for the first
                 * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                 * original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount.Settings#extraParams}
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
                 * Add all map key/value pairs to `extraParams` map. A map is initialized for the
                 * first `put/putAll` call, and subsequent calls add additional key/value pairs to
                 * the original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount.Settings#extraParams}
                 * for the field documentation.
                 */
                public Builder putAllExtraParam(Map<String, Object> map) {
                  if (this.extraParams == null) {
                    this.extraParams = new HashMap<>();
                  }
                  this.extraParams.putAll(map);
                  return this;
                }

                /** Configures service period cycle anchoring. */
                public Builder setServicePeriodAnchorConfig(
                    InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount
                            .Settings.ServicePeriodAnchorConfig
                        servicePeriodAnchorConfig) {
                  this.servicePeriodAnchorConfig = servicePeriodAnchorConfig;
                  return this;
                }

                /**
                 * The start date of the discount's service period when applying a coupon or
                 * promotion code with a service period duration. Defaults to {@code
                 * amendment_start} if omitted.
                 */
                public Builder setStartDate(
                    InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount
                            .Settings.StartDate
                        startDate) {
                  this.startDate = startDate;
                  return this;
                }
              }

              @Getter
              @EqualsAndHashCode(callSuper = false)
              public static class ServicePeriodAnchorConfig {
                /**
                 * Anchor the service period to a custom date. Type must be {@code custom} to
                 * specify.
                 */
                @SerializedName("custom")
                Custom custom;

                /**
                 * Map of extra parameters for custom features not available in this client library.
                 * The content in this map is not serialized under this field's
                 * {@code @SerializedName} value. Instead, each key/value pair is serialized as if
                 * the key is a root-level field (serialized) name in this param object.
                 * Effectively, this map is flattened to its parent instance.
                 */
                @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
                Map<String, Object> extraParams;

                /**
                 * The type of service period anchor config. Defaults to {@code inherit} if omitted.
                 */
                @SerializedName("type")
                Type type;

                private ServicePeriodAnchorConfig(
                    Custom custom, Map<String, Object> extraParams, Type type) {
                  this.custom = custom;
                  this.extraParams = extraParams;
                  this.type = type;
                }

                public static Builder builder() {
                  return new Builder();
                }

                public static class Builder {
                  private Custom custom;

                  private Map<String, Object> extraParams;

                  private Type type;

                  /** Finalize and obtain parameter instance from this builder. */
                  public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set
                          .Discount.Settings.ServicePeriodAnchorConfig
                      build() {
                    return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set
                        .Discount.Settings.ServicePeriodAnchorConfig(
                        this.custom, this.extraParams, this.type);
                  }

                  /**
                   * Anchor the service period to a custom date. Type must be {@code custom} to
                   * specify.
                   */
                  public Builder setCustom(
                      InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount
                              .Settings.ServicePeriodAnchorConfig.Custom
                          custom) {
                    this.custom = custom;
                    return this;
                  }

                  /**
                   * Add a key/value pair to `extraParams` map. A map is initialized for the first
                   * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                   * original map. See {@link
                   * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount.Settings.ServicePeriodAnchorConfig#extraParams}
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
                   * Add all map key/value pairs to `extraParams` map. A map is initialized for the
                   * first `put/putAll` call, and subsequent calls add additional key/value pairs to
                   * the original map. See {@link
                   * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount.Settings.ServicePeriodAnchorConfig#extraParams}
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
                   * The type of service period anchor config. Defaults to {@code inherit} if
                   * omitted.
                   */
                  public Builder setType(
                      InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount
                              .Settings.ServicePeriodAnchorConfig.Type
                          type) {
                    this.type = type;
                    return this;
                  }
                }

                @Getter
                @EqualsAndHashCode(callSuper = false)
                public static class Custom {
                  /**
                   * <strong>Required.</strong> The day of the month the anchor should be. Ranges
                   * from 1 to 31.
                   */
                  @SerializedName("day_of_month")
                  Long dayOfMonth;

                  /**
                   * Map of extra parameters for custom features not available in this client
                   * library. The content in this map is not serialized under this field's
                   * {@code @SerializedName} value. Instead, each key/value pair is serialized as if
                   * the key is a root-level field (serialized) name in this param object.
                   * Effectively, this map is flattened to its parent instance.
                   */
                  @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
                  Map<String, Object> extraParams;

                  /** The hour of the day the anchor should be. Ranges from 0 to 23. */
                  @SerializedName("hour")
                  Long hour;

                  /** The minute of the hour the anchor should be. Ranges from 0 to 59. */
                  @SerializedName("minute")
                  Long minute;

                  /** The month to start full cycle periods. Ranges from 1 to 12. */
                  @SerializedName("month")
                  Long month;

                  /** The second of the minute the anchor should be. Ranges from 0 to 59. */
                  @SerializedName("second")
                  Long second;

                  private Custom(
                      Long dayOfMonth,
                      Map<String, Object> extraParams,
                      Long hour,
                      Long minute,
                      Long month,
                      Long second) {
                    this.dayOfMonth = dayOfMonth;
                    this.extraParams = extraParams;
                    this.hour = hour;
                    this.minute = minute;
                    this.month = month;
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

                    private Long month;

                    private Long second;

                    /** Finalize and obtain parameter instance from this builder. */
                    public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set
                            .Discount.Settings.ServicePeriodAnchorConfig.Custom
                        build() {
                      return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set
                          .Discount.Settings.ServicePeriodAnchorConfig.Custom(
                          this.dayOfMonth,
                          this.extraParams,
                          this.hour,
                          this.minute,
                          this.month,
                          this.second);
                    }

                    /**
                     * <strong>Required.</strong> The day of the month the anchor should be. Ranges
                     * from 1 to 31.
                     */
                    public Builder setDayOfMonth(Long dayOfMonth) {
                      this.dayOfMonth = dayOfMonth;
                      return this;
                    }

                    /**
                     * Add a key/value pair to `extraParams` map. A map is initialized for the first
                     * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                     * original map. See {@link
                     * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount.Settings.ServicePeriodAnchorConfig.Custom#extraParams}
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
                     * Add all map key/value pairs to `extraParams` map. A map is initialized for
                     * the first `put/putAll` call, and subsequent calls add additional key/value
                     * pairs to the original map. See {@link
                     * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Discount.Settings.ServicePeriodAnchorConfig.Custom#extraParams}
                     * for the field documentation.
                     */
                    public Builder putAllExtraParam(Map<String, Object> map) {
                      if (this.extraParams == null) {
                        this.extraParams = new HashMap<>();
                      }
                      this.extraParams.putAll(map);
                      return this;
                    }

                    /** The hour of the day the anchor should be. Ranges from 0 to 23. */
                    public Builder setHour(Long hour) {
                      this.hour = hour;
                      return this;
                    }

                    /** The minute of the hour the anchor should be. Ranges from 0 to 59. */
                    public Builder setMinute(Long minute) {
                      this.minute = minute;
                      return this;
                    }

                    /** The month to start full cycle periods. Ranges from 1 to 12. */
                    public Builder setMonth(Long month) {
                      this.month = month;
                      return this;
                    }

                    /** The second of the minute the anchor should be. Ranges from 0 to 59. */
                    public Builder setSecond(Long second) {
                      this.second = second;
                      return this;
                    }
                  }
                }

                public enum Type implements ApiRequestParams.EnumParam {
                  @SerializedName("custom")
                  CUSTOM("custom"),

                  @SerializedName("inherit")
                  INHERIT("inherit");

                  @Getter(onMethod_ = {@Override})
                  private final String value;

                  Type(String value) {
                    this.value = value;
                  }
                }
              }

              public enum StartDate implements ApiRequestParams.EnumParam {
                @SerializedName("amendment_start")
                AMENDMENT_START("amendment_start"),

                @SerializedName("current_period_end")
                CURRENT_PERIOD_END("current_period_end"),

                @SerializedName("current_period_start")
                CURRENT_PERIOD_START("current_period_start");

                @Getter(onMethod_ = {@Override})
                private final String value;

                StartDate(String value) {
                  this.value = value;
                }
              }
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class Trial {
            /**
             * List of price IDs which, if present on the subscription following a paid trial,
             * constitute opting-in to the paid trial. Currently only supports at most 1 price ID.
             */
            @SerializedName("converts_to")
            List<String> convertsTo;

            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /** <strong>Required.</strong> Determines the type of trial for this item. */
            @SerializedName("type")
            Type type;

            private Trial(List<String> convertsTo, Map<String, Object> extraParams, Type type) {
              this.convertsTo = convertsTo;
              this.extraParams = extraParams;
              this.type = type;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private List<String> convertsTo;

              private Map<String, Object> extraParams;

              private Type type;

              /** Finalize and obtain parameter instance from this builder. */
              public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Trial
                  build() {
                return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set
                    .Trial(this.convertsTo, this.extraParams, this.type);
              }

              /**
               * Add an element to `convertsTo` list. A list is initialized for the first
               * `add/addAll` call, and subsequent calls adds additional elements to the original
               * list. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Trial#convertsTo}
               * for the field documentation.
               */
              public Builder addConvertsTo(String element) {
                if (this.convertsTo == null) {
                  this.convertsTo = new ArrayList<>();
                }
                this.convertsTo.add(element);
                return this;
              }

              /**
               * Add all elements to `convertsTo` list. A list is initialized for the first
               * `add/addAll` call, and subsequent calls adds additional elements to the original
               * list. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Trial#convertsTo}
               * for the field documentation.
               */
              public Builder addAllConvertsTo(List<String> elements) {
                if (this.convertsTo == null) {
                  this.convertsTo = new ArrayList<>();
                }
                this.convertsTo.addAll(elements);
                return this;
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Trial#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Trial#extraParams}
               * for the field documentation.
               */
              public Builder putAllExtraParam(Map<String, Object> map) {
                if (this.extraParams == null) {
                  this.extraParams = new HashMap<>();
                }
                this.extraParams.putAll(map);
                return this;
              }

              /** <strong>Required.</strong> Determines the type of trial for this item. */
              public Builder setType(
                  InvoiceCreatePreviewParams.ScheduleDetails.Amendment.ItemAction.Set.Trial.Type
                      type) {
                this.type = type;
                return this;
              }
            }

            public enum Type implements ApiRequestParams.EnumParam {
              @SerializedName("free")
              FREE("free"),

              @SerializedName("paid")
              PAID("paid");

              @Getter(onMethod_ = {@Override})
              private final String value;

              Type(String value) {
                this.value = value;
              }
            }
          }
        }

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("add")
          ADD("add"),

          @SerializedName("remove")
          REMOVE("remove"),

          @SerializedName("set")
          SET("set");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Type(String value) {
            this.value = value;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class MetadataAction {
        /**
         * Key-value pairs to add to schedule phase metadata. These values will merge with existing
         * schedule phase metadata.
         */
        @SerializedName("add")
        Map<String, String> add;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** Keys to remove from schedule phase metadata. */
        @SerializedName("remove")
        List<String> remove;

        /**
         * Key-value pairs to set as schedule phase metadata. Existing schedule phase metadata will
         * be overwritten.
         */
        @SerializedName("set")
        Object set;

        /**
         * <strong>Required.</strong> Select one of three ways to update phase-level {@code
         * metadata} on subscription schedules.
         */
        @SerializedName("type")
        Type type;

        private MetadataAction(
            Map<String, String> add,
            Map<String, Object> extraParams,
            List<String> remove,
            Object set,
            Type type) {
          this.add = add;
          this.extraParams = extraParams;
          this.remove = remove;
          this.set = set;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, String> add;

          private Map<String, Object> extraParams;

          private List<String> remove;

          private Object set;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.MetadataAction build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.MetadataAction(
                this.add, this.extraParams, this.remove, this.set, this.type);
          }

          /**
           * Add a key/value pair to `add` map. A map is initialized for the first `put/putAll`
           * call, and subsequent calls add additional key/value pairs to the original map. See
           * {@link InvoiceCreatePreviewParams.ScheduleDetails.Amendment.MetadataAction#add} for the
           * field documentation.
           */
          public Builder putAdd(String key, String value) {
            if (this.add == null) {
              this.add = new HashMap<>();
            }
            this.add.put(key, value);
            return this;
          }

          /**
           * Add all map key/value pairs to `add` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.MetadataAction#add} for the field
           * documentation.
           */
          public Builder putAllAdd(Map<String, String> map) {
            if (this.add == null) {
              this.add = new HashMap<>();
            }
            this.add.putAll(map);
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.MetadataAction#extraParams} for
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
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.MetadataAction#extraParams} for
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
           * Add an element to `remove` list. A list is initialized for the first `add/addAll` call,
           * and subsequent calls adds additional elements to the original list. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.MetadataAction#remove} for the
           * field documentation.
           */
          public Builder addRemove(String element) {
            if (this.remove == null) {
              this.remove = new ArrayList<>();
            }
            this.remove.add(element);
            return this;
          }

          /**
           * Add all elements to `remove` list. A list is initialized for the first `add/addAll`
           * call, and subsequent calls adds additional elements to the original list. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.MetadataAction#remove} for the
           * field documentation.
           */
          public Builder addAllRemove(List<String> elements) {
            if (this.remove == null) {
              this.remove = new ArrayList<>();
            }
            this.remove.addAll(elements);
            return this;
          }

          /**
           * Add a key/value pair to `set` map. A map is initialized for the first `put/putAll`
           * call, and subsequent calls add additional key/value pairs to the original map. See
           * {@link InvoiceCreatePreviewParams.ScheduleDetails.Amendment.MetadataAction#set} for the
           * field documentation.
           */
          @SuppressWarnings("unchecked")
          public Builder putSet(String key, String value) {
            if (this.set == null || this.set instanceof EmptyParam) {
              this.set = new HashMap<String, String>();
            }
            ((Map<String, String>) this.set).put(key, value);
            return this;
          }

          /**
           * Add all map key/value pairs to `set` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.MetadataAction#set} for the field
           * documentation.
           */
          @SuppressWarnings("unchecked")
          public Builder putAllSet(Map<String, String> map) {
            if (this.set == null || this.set instanceof EmptyParam) {
              this.set = new HashMap<String, String>();
            }
            ((Map<String, String>) this.set).putAll(map);
            return this;
          }

          /**
           * Key-value pairs to set as schedule phase metadata. Existing schedule phase metadata
           * will be overwritten.
           */
          public Builder setSet(EmptyParam set) {
            this.set = set;
            return this;
          }

          /**
           * Key-value pairs to set as schedule phase metadata. Existing schedule phase metadata
           * will be overwritten.
           */
          public Builder setSet(Map<String, String> set) {
            this.set = set;
            return this;
          }

          /**
           * <strong>Required.</strong> Select one of three ways to update phase-level {@code
           * metadata} on subscription schedules.
           */
          public Builder setType(
              InvoiceCreatePreviewParams.ScheduleDetails.Amendment.MetadataAction.Type type) {
            this.type = type;
            return this;
          }
        }

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("add")
          ADD("add"),

          @SerializedName("remove")
          REMOVE("remove"),

          @SerializedName("set")
          SET("set");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Type(String value) {
            this.value = value;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class SetPauseCollection {
        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** Details of the pause_collection behavior to apply to the amendment. */
        @SerializedName("set")
        Set set;

        /** <strong>Required.</strong> Determines the type of the pause_collection amendment. */
        @SerializedName("type")
        Type type;

        private SetPauseCollection(Map<String, Object> extraParams, Set set, Type type) {
          this.extraParams = extraParams;
          this.set = set;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private Set set;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.SetPauseCollection build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.SetPauseCollection(
                this.extraParams, this.set, this.type);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.SetPauseCollection#extraParams}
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
           * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.SetPauseCollection#extraParams}
           * for the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** Details of the pause_collection behavior to apply to the amendment. */
          public Builder setSet(
              InvoiceCreatePreviewParams.ScheduleDetails.Amendment.SetPauseCollection.Set set) {
            this.set = set;
            return this;
          }

          /** <strong>Required.</strong> Determines the type of the pause_collection amendment. */
          public Builder setType(
              InvoiceCreatePreviewParams.ScheduleDetails.Amendment.SetPauseCollection.Type type) {
            this.type = type;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Set {
          /**
           * <strong>Required.</strong> The payment collection behavior for this subscription while
           * paused.
           */
          @SerializedName("behavior")
          Behavior behavior;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          private Set(Behavior behavior, Map<String, Object> extraParams) {
            this.behavior = behavior;
            this.extraParams = extraParams;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Behavior behavior;

            private Map<String, Object> extraParams;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.SetPauseCollection.Set
                build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.SetPauseCollection
                  .Set(this.behavior, this.extraParams);
            }

            /**
             * <strong>Required.</strong> The payment collection behavior for this subscription
             * while paused.
             */
            public Builder setBehavior(
                InvoiceCreatePreviewParams.ScheduleDetails.Amendment.SetPauseCollection.Set.Behavior
                    behavior) {
              this.behavior = behavior;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.SetPauseCollection.Set#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.SetPauseCollection.Set#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }
          }

          public enum Behavior implements ApiRequestParams.EnumParam {
            @SerializedName("keep_as_draft")
            KEEP_AS_DRAFT("keep_as_draft"),

            @SerializedName("mark_uncollectible")
            MARK_UNCOLLECTIBLE("mark_uncollectible"),

            @SerializedName("void")
            VOID("void");

            @Getter(onMethod_ = {@Override})
            private final String value;

            Behavior(String value) {
              this.value = value;
            }
          }
        }

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("remove")
          REMOVE("remove"),

          @SerializedName("set")
          SET("set");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Type(String value) {
            this.value = value;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class TrialSettings {
        /** Defines how the subscription should behave when a trial ends. */
        @SerializedName("end_behavior")
        EndBehavior endBehavior;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        private TrialSettings(EndBehavior endBehavior, Map<String, Object> extraParams) {
          this.endBehavior = endBehavior;
          this.extraParams = extraParams;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private EndBehavior endBehavior;

          private Map<String, Object> extraParams;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.TrialSettings build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.TrialSettings(
                this.endBehavior, this.extraParams);
          }

          /** Defines how the subscription should behave when a trial ends. */
          public Builder setEndBehavior(
              InvoiceCreatePreviewParams.ScheduleDetails.Amendment.TrialSettings.EndBehavior
                  endBehavior) {
            this.endBehavior = endBehavior;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.TrialSettings#extraParams} for the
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
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.TrialSettings#extraParams} for the
           * field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class EndBehavior {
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
           * Configure how an opt-in following a paid trial is billed when using {@code
           * billing_behavior: prorate_up_front}.
           */
          @SerializedName("prorate_up_front")
          ProrateUpFront prorateUpFront;

          private EndBehavior(Map<String, Object> extraParams, ProrateUpFront prorateUpFront) {
            this.extraParams = extraParams;
            this.prorateUpFront = prorateUpFront;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private ProrateUpFront prorateUpFront;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Amendment.TrialSettings.EndBehavior
                build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Amendment.TrialSettings
                  .EndBehavior(this.extraParams, this.prorateUpFront);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.TrialSettings.EndBehavior#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Amendment.TrialSettings.EndBehavior#extraParams}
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
             * Configure how an opt-in following a paid trial is billed when using {@code
             * billing_behavior: prorate_up_front}.
             */
            public Builder setProrateUpFront(
                InvoiceCreatePreviewParams.ScheduleDetails.Amendment.TrialSettings.EndBehavior
                        .ProrateUpFront
                    prorateUpFront) {
              this.prorateUpFront = prorateUpFront;
              return this;
            }
          }

          public enum ProrateUpFront implements ApiRequestParams.EnumParam {
            @SerializedName("defer")
            DEFER("defer"),

            @SerializedName("include")
            INCLUDE("include");

            @Getter(onMethod_ = {@Override})
            private final String value;

            ProrateUpFront(String value) {
              this.value = value;
            }
          }
        }
      }

      public enum BillingCycleAnchor implements ApiRequestParams.EnumParam {
        @SerializedName("amendment_start")
        AMENDMENT_START("amendment_start"),

        @SerializedName("automatic")
        AUTOMATIC("automatic");

        @Getter(onMethod_ = {@Override})
        private final String value;

        BillingCycleAnchor(String value) {
          this.value = value;
        }
      }

      public enum EffectiveAt implements ApiRequestParams.EnumParam {
        @SerializedName("amendment_start")
        AMENDMENT_START("amendment_start"),

        @SerializedName("billing_period_start")
        BILLING_PERIOD_START("billing_period_start");

        @Getter(onMethod_ = {@Override})
        private final String value;

        EffectiveAt(String value) {
          this.value = value;
        }
      }

      public enum ProrationBehavior implements ApiRequestParams.EnumParam {
        @SerializedName("always_invoice")
        ALWAYS_INVOICE("always_invoice"),

        @SerializedName("create_prorations")
        CREATE_PRORATIONS("create_prorations"),

        @SerializedName("none")
        NONE("none");

        @Getter(onMethod_ = {@Override})
        private final String value;

        ProrationBehavior(String value) {
          this.value = value;
        }
      }

      public enum SetScheduleEnd implements ApiRequestParams.EnumParam {
        @SerializedName("amendment_end")
        AMENDMENT_END("amendment_end"),

        @SerializedName("amendment_start")
        AMENDMENT_START("amendment_start");

        @Getter(onMethod_ = {@Override})
        private final String value;

        SetScheduleEnd(String value) {
          this.value = value;
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class BillingMode {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** Configure behavior for flexible billing mode. */
      @SerializedName("flexible")
      Flexible flexible;

      /**
       * <strong>Required.</strong> Controls the calculation and orchestration of prorations and
       * invoices for subscriptions. If no value is passed, the default is {@code flexible}.
       */
      @SerializedName("type")
      Type type;

      private BillingMode(Map<String, Object> extraParams, Flexible flexible, Type type) {
        this.extraParams = extraParams;
        this.flexible = flexible;
        this.type = type;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private Flexible flexible;

        private Type type;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceCreatePreviewParams.ScheduleDetails.BillingMode build() {
          return new InvoiceCreatePreviewParams.ScheduleDetails.BillingMode(
              this.extraParams, this.flexible, this.type);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link InvoiceCreatePreviewParams.ScheduleDetails.BillingMode#extraParams} for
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
         * map. See {@link InvoiceCreatePreviewParams.ScheduleDetails.BillingMode#extraParams} for
         * the field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** Configure behavior for flexible billing mode. */
        public Builder setFlexible(
            InvoiceCreatePreviewParams.ScheduleDetails.BillingMode.Flexible flexible) {
          this.flexible = flexible;
          return this;
        }

        /**
         * <strong>Required.</strong> Controls the calculation and orchestration of prorations and
         * invoices for subscriptions. If no value is passed, the default is {@code flexible}.
         */
        public Builder setType(InvoiceCreatePreviewParams.ScheduleDetails.BillingMode.Type type) {
          this.type = type;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Flexible {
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
         * Controls how invoices and invoice items display proration amounts and discount amounts.
         */
        @SerializedName("proration_discounts")
        ProrationDiscounts prorationDiscounts;

        private Flexible(Map<String, Object> extraParams, ProrationDiscounts prorationDiscounts) {
          this.extraParams = extraParams;
          this.prorationDiscounts = prorationDiscounts;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private ProrationDiscounts prorationDiscounts;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.ScheduleDetails.BillingMode.Flexible build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.BillingMode.Flexible(
                this.extraParams, this.prorationDiscounts);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.BillingMode.Flexible#extraParams} for the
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
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.BillingMode.Flexible#extraParams} for the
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
           * Controls how invoices and invoice items display proration amounts and discount amounts.
           */
          public Builder setProrationDiscounts(
              InvoiceCreatePreviewParams.ScheduleDetails.BillingMode.Flexible.ProrationDiscounts
                  prorationDiscounts) {
            this.prorationDiscounts = prorationDiscounts;
            return this;
          }
        }

        public enum ProrationDiscounts implements ApiRequestParams.EnumParam {
          @SerializedName("included")
          INCLUDED("included"),

          @SerializedName("itemized")
          ITEMIZED("itemized");

          @Getter(onMethod_ = {@Override})
          private final String value;

          ProrationDiscounts(String value) {
            this.value = value;
          }
        }
      }

      public enum Type implements ApiRequestParams.EnumParam {
        @SerializedName("classic")
        CLASSIC("classic"),

        @SerializedName("flexible")
        FLEXIBLE("flexible");

        @Getter(onMethod_ = {@Override})
        private final String value;

        Type(String value) {
          this.value = value;
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class BillingSchedule {
      /** Configure billing schedule differently for individual subscription items. */
      @SerializedName("applies_to")
      List<InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule.AppliesTo> appliesTo;

      /**
       * The end date for the billing schedule. You must not set this earlier than current period
       * end for every applicable subscription item.
       */
      @SerializedName("bill_until")
      BillUntil billUntil;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * Specify a key for the billing schedule. Must be unique to this field, alphanumeric, and up
       * to 200 characters. If not provided, a unique key will be generated.
       */
      @SerializedName("key")
      String key;

      private BillingSchedule(
          List<InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule.AppliesTo> appliesTo,
          BillUntil billUntil,
          Map<String, Object> extraParams,
          String key) {
        this.appliesTo = appliesTo;
        this.billUntil = billUntil;
        this.extraParams = extraParams;
        this.key = key;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private List<InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule.AppliesTo>
            appliesTo;

        private BillUntil billUntil;

        private Map<String, Object> extraParams;

        private String key;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule build() {
          return new InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule(
              this.appliesTo, this.billUntil, this.extraParams, this.key);
        }

        /**
         * Add an element to `appliesTo` list. A list is initialized for the first `add/addAll`
         * call, and subsequent calls adds additional elements to the original list. See {@link
         * InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule#appliesTo} for the field
         * documentation.
         */
        public Builder addAppliesTo(
            InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule.AppliesTo element) {
          if (this.appliesTo == null) {
            this.appliesTo = new ArrayList<>();
          }
          this.appliesTo.add(element);
          return this;
        }

        /**
         * Add all elements to `appliesTo` list. A list is initialized for the first `add/addAll`
         * call, and subsequent calls adds additional elements to the original list. See {@link
         * InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule#appliesTo} for the field
         * documentation.
         */
        public Builder addAllAppliesTo(
            List<InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule.AppliesTo> elements) {
          if (this.appliesTo == null) {
            this.appliesTo = new ArrayList<>();
          }
          this.appliesTo.addAll(elements);
          return this;
        }

        /**
         * The end date for the billing schedule. You must not set this earlier than current period
         * end for every applicable subscription item.
         */
        public Builder setBillUntil(
            InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule.BillUntil billUntil) {
          this.billUntil = billUntil;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule#extraParams}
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
         * map. See {@link InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule#extraParams}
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
         * Specify a key for the billing schedule. Must be unique to this field, alphanumeric, and
         * up to 200 characters. If not provided, a unique key will be generated.
         */
        public Builder setKey(String key) {
          this.key = key;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class AppliesTo {
        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** The ID of the price object. */
        @SerializedName("price")
        String price;

        /**
         * <strong>Required.</strong> Controls which subscription items the billing schedule applies
         * to.
         */
        @SerializedName("type")
        Type type;

        private AppliesTo(Map<String, Object> extraParams, String price, Type type) {
          this.extraParams = extraParams;
          this.price = price;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private String price;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule.AppliesTo build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule.AppliesTo(
                this.extraParams, this.price, this.type);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule.AppliesTo#extraParams} for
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
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule.AppliesTo#extraParams} for
           * the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** The ID of the price object. */
          public Builder setPrice(String price) {
            this.price = price;
            return this;
          }

          /**
           * <strong>Required.</strong> Controls which subscription items the billing schedule
           * applies to.
           */
          public Builder setType(
              InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule.AppliesTo.Type type) {
            this.type = type;
            return this;
          }
        }

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("price")
          PRICE("price");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Type(String value) {
            this.value = value;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class BillUntil {
        /** Specifies the billing period. */
        @SerializedName("duration")
        Duration duration;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** The end date of the billing schedule. */
        @SerializedName("timestamp")
        Long timestamp;

        /**
         * <strong>Required.</strong> Describes how the billing schedule will determine the end
         * date. Either {@code duration} or {@code timestamp}.
         */
        @SerializedName("type")
        Type type;

        private BillUntil(
            Duration duration, Map<String, Object> extraParams, Long timestamp, Type type) {
          this.duration = duration;
          this.extraParams = extraParams;
          this.timestamp = timestamp;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Duration duration;

          private Map<String, Object> extraParams;

          private Long timestamp;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule.BillUntil build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule.BillUntil(
                this.duration, this.extraParams, this.timestamp, this.type);
          }

          /** Specifies the billing period. */
          public Builder setDuration(
              InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule.BillUntil.Duration
                  duration) {
            this.duration = duration;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule.BillUntil#extraParams} for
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
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule.BillUntil#extraParams} for
           * the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** The end date of the billing schedule. */
          public Builder setTimestamp(Long timestamp) {
            this.timestamp = timestamp;
            return this;
          }

          /**
           * <strong>Required.</strong> Describes how the billing schedule will determine the end
           * date. Either {@code duration} or {@code timestamp}.
           */
          public Builder setType(
              InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule.BillUntil.Type type) {
            this.type = type;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Duration {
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
           * <strong>Required.</strong> Specifies billing duration. Either {@code day}, {@code
           * week}, {@code month} or {@code year}.
           */
          @SerializedName("interval")
          Interval interval;

          /** The multiplier applied to the interval. */
          @SerializedName("interval_count")
          Long intervalCount;

          private Duration(Map<String, Object> extraParams, Interval interval, Long intervalCount) {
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
            public InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule.BillUntil.Duration
                build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule.BillUntil
                  .Duration(this.extraParams, this.interval, this.intervalCount);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule.BillUntil.Duration#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule.BillUntil.Duration#extraParams}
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
             * <strong>Required.</strong> Specifies billing duration. Either {@code day}, {@code
             * week}, {@code month} or {@code year}.
             */
            public Builder setInterval(
                InvoiceCreatePreviewParams.ScheduleDetails.BillingSchedule.BillUntil.Duration
                        .Interval
                    interval) {
              this.interval = interval;
              return this;
            }

            /** The multiplier applied to the interval. */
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

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("duration")
          DURATION("duration"),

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
    public static class DefaultSettings {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** Configures how the subscription schedule handles billing for phase transitions. */
      @SerializedName("phase_effective_at")
      PhaseEffectiveAt phaseEffectiveAt;

      private DefaultSettings(Map<String, Object> extraParams, PhaseEffectiveAt phaseEffectiveAt) {
        this.extraParams = extraParams;
        this.phaseEffectiveAt = phaseEffectiveAt;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private PhaseEffectiveAt phaseEffectiveAt;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceCreatePreviewParams.ScheduleDetails.DefaultSettings build() {
          return new InvoiceCreatePreviewParams.ScheduleDetails.DefaultSettings(
              this.extraParams, this.phaseEffectiveAt);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link InvoiceCreatePreviewParams.ScheduleDetails.DefaultSettings#extraParams}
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
         * map. See {@link InvoiceCreatePreviewParams.ScheduleDetails.DefaultSettings#extraParams}
         * for the field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** Configures how the subscription schedule handles billing for phase transitions. */
        public Builder setPhaseEffectiveAt(
            InvoiceCreatePreviewParams.ScheduleDetails.DefaultSettings.PhaseEffectiveAt
                phaseEffectiveAt) {
          this.phaseEffectiveAt = phaseEffectiveAt;
          return this;
        }
      }

      public enum PhaseEffectiveAt implements ApiRequestParams.EnumParam {
        @SerializedName("billing_period_start")
        BILLING_PERIOD_START("billing_period_start"),

        @SerializedName("phase_start")
        PHASE_START("phase_start");

        @Getter(onMethod_ = {@Override})
        private final String value;

        PhaseEffectiveAt(String value) {
          this.value = value;
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class PauseSchedule {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** A unique identifier for this pause schedule entry. */
      @SerializedName("key")
      String key;

      /** Configuration for when and how the subscription pauses. */
      @SerializedName("pause")
      Pause pause;

      /** Configuration for when and how the subscription resumes. */
      @SerializedName("resume")
      Object resume;

      private PauseSchedule(
          Map<String, Object> extraParams, String key, Pause pause, Object resume) {
        this.extraParams = extraParams;
        this.key = key;
        this.pause = pause;
        this.resume = resume;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private String key;

        private Pause pause;

        private Object resume;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule build() {
          return new InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule(
              this.extraParams, this.key, this.pause, this.resume);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule#extraParams} for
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
         * map. See {@link InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule#extraParams} for
         * the field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** A unique identifier for this pause schedule entry. */
        public Builder setKey(String key) {
          this.key = key;
          return this;
        }

        /** Configuration for when and how the subscription pauses. */
        public Builder setPause(
            InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause pause) {
          this.pause = pause;
          return this;
        }

        /** Configuration for when and how the subscription resumes. */
        public Builder setResume(
            InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume resume) {
          this.resume = resume;
          return this;
        }

        /** Configuration for when and how the subscription resumes. */
        public Builder setResume(EmptyParam resume) {
          this.resume = resume;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Pause {
        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** When to pause the subscription. */
        @SerializedName("pause_at")
        PauseAt pauseAt;

        /** Settings controlling billing behavior during the pause. */
        @SerializedName("settings")
        Settings settings;

        private Pause(Map<String, Object> extraParams, PauseAt pauseAt, Settings settings) {
          this.extraParams = extraParams;
          this.pauseAt = pauseAt;
          this.settings = settings;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private PauseAt pauseAt;

          private Settings settings;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause(
                this.extraParams, this.pauseAt, this.settings);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause#extraParams} for the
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
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause#extraParams} for the
           * field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** When to pause the subscription. */
          public Builder setPauseAt(
              InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.PauseAt pauseAt) {
            this.pauseAt = pauseAt;
            return this;
          }

          /** Settings controlling billing behavior during the pause. */
          public Builder setSettings(
              InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings settings) {
            this.settings = settings;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class PauseAt {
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
           * The Unix timestamp at which to pause the subscription. Required when {@code type} is
           * {@code timestamp}.
           */
          @SerializedName("timestamp")
          Long timestamp;

          /**
           * <strong>Required.</strong> When to pause the subscription. Use {@code now} to pause
           * immediately or {@code timestamp} to pause at a specific time.
           */
          @SerializedName("type")
          Type type;

          private PauseAt(Map<String, Object> extraParams, Long timestamp, Type type) {
            this.extraParams = extraParams;
            this.timestamp = timestamp;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Long timestamp;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.PauseAt build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.PauseAt(
                  this.extraParams, this.timestamp, this.type);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.PauseAt#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.PauseAt#extraParams}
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
             * The Unix timestamp at which to pause the subscription. Required when {@code type} is
             * {@code timestamp}.
             */
            public Builder setTimestamp(Long timestamp) {
              this.timestamp = timestamp;
              return this;
            }

            /**
             * <strong>Required.</strong> When to pause the subscription. Use {@code now} to pause
             * immediately or {@code timestamp} to pause at a specific time.
             */
            public Builder setType(
                InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.PauseAt.Type type) {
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
        public static class Settings {
          /** Controls what to bill for when pausing the subscription. */
          @SerializedName("bill_for")
          BillFor billFor;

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
           * Determines whether to generate an invoice for outstanding amounts when pausing. When
           * adding a pause schedule, defaults to {@code pending_invoice_item}. On updates, the
           * existing value is preserved if not provided.
           */
          @SerializedName("invoicing_behavior")
          InvoicingBehavior invoicingBehavior;

          /** The pause type. Currently only {@code subscription} is supported. */
          @SerializedName("type")
          Type type;

          private Settings(
              BillFor billFor,
              Map<String, Object> extraParams,
              InvoicingBehavior invoicingBehavior,
              Type type) {
            this.billFor = billFor;
            this.extraParams = extraParams;
            this.invoicingBehavior = invoicingBehavior;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private BillFor billFor;

            private Map<String, Object> extraParams;

            private InvoicingBehavior invoicingBehavior;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings(
                  this.billFor, this.extraParams, this.invoicingBehavior, this.type);
            }

            /** Controls what to bill for when pausing the subscription. */
            public Builder setBillFor(
                InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings.BillFor
                    billFor) {
              this.billFor = billFor;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings#extraParams}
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
             * Determines whether to generate an invoice for outstanding amounts when pausing. When
             * adding a pause schedule, defaults to {@code pending_invoice_item}. On updates, the
             * existing value is preserved if not provided.
             */
            public Builder setInvoicingBehavior(
                InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings
                        .InvoicingBehavior
                    invoicingBehavior) {
              this.invoicingBehavior = invoicingBehavior;
              return this;
            }

            /** The pause type. Currently only {@code subscription} is supported. */
            public Builder setType(
                InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings.Type type) {
              this.type = type;
              return this;
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class BillFor {
            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /** Controls whether to collect metered usage accrued up to the pause date. */
            @SerializedName("outstanding_usage_through")
            OutstandingUsageThrough outstandingUsageThrough;

            /** Controls how unused time on subscription items is credited when pausing. */
            @SerializedName("unused_time_from")
            UnusedTimeFrom unusedTimeFrom;

            private BillFor(
                Map<String, Object> extraParams,
                OutstandingUsageThrough outstandingUsageThrough,
                UnusedTimeFrom unusedTimeFrom) {
              this.extraParams = extraParams;
              this.outstandingUsageThrough = outstandingUsageThrough;
              this.unusedTimeFrom = unusedTimeFrom;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private Map<String, Object> extraParams;

              private OutstandingUsageThrough outstandingUsageThrough;

              private UnusedTimeFrom unusedTimeFrom;

              /** Finalize and obtain parameter instance from this builder. */
              public InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings.BillFor
                  build() {
                return new InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings
                    .BillFor(this.extraParams, this.outstandingUsageThrough, this.unusedTimeFrom);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings.BillFor#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings.BillFor#extraParams}
               * for the field documentation.
               */
              public Builder putAllExtraParam(Map<String, Object> map) {
                if (this.extraParams == null) {
                  this.extraParams = new HashMap<>();
                }
                this.extraParams.putAll(map);
                return this;
              }

              /** Controls whether to collect metered usage accrued up to the pause date. */
              public Builder setOutstandingUsageThrough(
                  InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings.BillFor
                          .OutstandingUsageThrough
                      outstandingUsageThrough) {
                this.outstandingUsageThrough = outstandingUsageThrough;
                return this;
              }

              /** Controls how unused time on subscription items is credited when pausing. */
              public Builder setUnusedTimeFrom(
                  InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings.BillFor
                          .UnusedTimeFrom
                      unusedTimeFrom) {
                this.unusedTimeFrom = unusedTimeFrom;
                return this;
              }
            }

            @Getter
            @EqualsAndHashCode(callSuper = false)
            public static class OutstandingUsageThrough {
              /**
               * Map of extra parameters for custom features not available in this client library.
               * The content in this map is not serialized under this field's
               * {@code @SerializedName} value. Instead, each key/value pair is serialized as if the
               * key is a root-level field (serialized) name in this param object. Effectively, this
               * map is flattened to its parent instance.
               */
              @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
              Map<String, Object> extraParams;

              /**
               * Determines whether to collect metered usage accrued up to the pause date. When
               * adding a pause schedule, defaults to {@code pause_at}. On updates, the existing
               * value is preserved if not provided.
               */
              @SerializedName("type")
              Type type;

              private OutstandingUsageThrough(Map<String, Object> extraParams, Type type) {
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
                public InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings
                        .BillFor.OutstandingUsageThrough
                    build() {
                  return new InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings
                      .BillFor.OutstandingUsageThrough(this.extraParams, this.type);
                }

                /**
                 * Add a key/value pair to `extraParams` map. A map is initialized for the first
                 * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                 * original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings.BillFor.OutstandingUsageThrough#extraParams}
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
                 * Add all map key/value pairs to `extraParams` map. A map is initialized for the
                 * first `put/putAll` call, and subsequent calls add additional key/value pairs to
                 * the original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings.BillFor.OutstandingUsageThrough#extraParams}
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
                 * Determines whether to collect metered usage accrued up to the pause date. When
                 * adding a pause schedule, defaults to {@code pause_at}. On updates, the existing
                 * value is preserved if not provided.
                 */
                public Builder setType(
                    InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings.BillFor
                            .OutstandingUsageThrough.Type
                        type) {
                  this.type = type;
                  return this;
                }
              }

              public enum Type implements ApiRequestParams.EnumParam {
                @SerializedName("none")
                NONE("none"),

                @SerializedName("pause_at")
                PAUSE_AT("pause_at");

                @Getter(onMethod_ = {@Override})
                private final String value;

                Type(String value) {
                  this.value = value;
                }
              }
            }

            @Getter
            @EqualsAndHashCode(callSuper = false)
            public static class UnusedTimeFrom {
              /**
               * Map of extra parameters for custom features not available in this client library.
               * The content in this map is not serialized under this field's
               * {@code @SerializedName} value. Instead, each key/value pair is serialized as if the
               * key is a root-level field (serialized) name in this param object. Effectively, this
               * map is flattened to its parent instance.
               */
              @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
              Map<String, Object> extraParams;

              /**
               * Determines which point in the billing period unused time is credited from. When
               * adding a pause schedule, defaults to {@code pause_at}. On updates, the existing
               * value is preserved if not provided.
               */
              @SerializedName("type")
              Type type;

              private UnusedTimeFrom(Map<String, Object> extraParams, Type type) {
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
                public InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings
                        .BillFor.UnusedTimeFrom
                    build() {
                  return new InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings
                      .BillFor.UnusedTimeFrom(this.extraParams, this.type);
                }

                /**
                 * Add a key/value pair to `extraParams` map. A map is initialized for the first
                 * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                 * original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings.BillFor.UnusedTimeFrom#extraParams}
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
                 * Add all map key/value pairs to `extraParams` map. A map is initialized for the
                 * first `put/putAll` call, and subsequent calls add additional key/value pairs to
                 * the original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings.BillFor.UnusedTimeFrom#extraParams}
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
                 * Determines which point in the billing period unused time is credited from. When
                 * adding a pause schedule, defaults to {@code pause_at}. On updates, the existing
                 * value is preserved if not provided.
                 */
                public Builder setType(
                    InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Pause.Settings.BillFor
                            .UnusedTimeFrom.Type
                        type) {
                  this.type = type;
                  return this;
                }
              }

              public enum Type implements ApiRequestParams.EnumParam {
                @SerializedName("item_current_period_start")
                ITEM_CURRENT_PERIOD_START("item_current_period_start"),

                @SerializedName("none")
                NONE("none"),

                @SerializedName("pause_at")
                PAUSE_AT("pause_at");

                @Getter(onMethod_ = {@Override})
                private final String value;

                Type(String value) {
                  this.value = value;
                }
              }
            }
          }

          public enum InvoicingBehavior implements ApiRequestParams.EnumParam {
            @SerializedName("invoice")
            INVOICE("invoice"),

            @SerializedName("pending_invoice_item")
            PENDING_INVOICE_ITEM("pending_invoice_item");

            @Getter(onMethod_ = {@Override})
            private final String value;

            InvoicingBehavior(String value) {
              this.value = value;
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("subscription")
            SUBSCRIPTION("subscription");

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
      public static class Resume {
        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** When to resume the subscription. */
        @SerializedName("resume_at")
        ResumeAt resumeAt;

        /** Settings controlling how the subscription resumes. */
        @SerializedName("settings")
        Settings settings;

        private Resume(Map<String, Object> extraParams, ResumeAt resumeAt, Settings settings) {
          this.extraParams = extraParams;
          this.resumeAt = resumeAt;
          this.settings = settings;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private ResumeAt resumeAt;

          private Settings settings;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume(
                this.extraParams, this.resumeAt, this.settings);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume#extraParams} for the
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
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume#extraParams} for the
           * field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** When to resume the subscription. */
          public Builder setResumeAt(
              InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume.ResumeAt resumeAt) {
            this.resumeAt = resumeAt;
            return this;
          }

          /** Settings controlling how the subscription resumes. */
          public Builder setSettings(
              InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume.Settings settings) {
            this.settings = settings;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class ResumeAt {
          /**
           * The duration after which to resume the subscription. Required when {@code type} is
           * {@code duration}.
           */
          @SerializedName("duration")
          Duration duration;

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
           * The Unix timestamp at which to resume the subscription. Required when {@code type} is
           * {@code timestamp}.
           */
          @SerializedName("timestamp")
          Long timestamp;

          /**
           * <strong>Required.</strong> When to resume the subscription. Use {@code now} to resume
           * immediately, {@code duration} to resume after a set duration, or {@code timestamp} to
           * resume at a specific time.
           */
          @SerializedName("type")
          Type type;

          private ResumeAt(
              Duration duration, Map<String, Object> extraParams, Long timestamp, Type type) {
            this.duration = duration;
            this.extraParams = extraParams;
            this.timestamp = timestamp;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Duration duration;

            private Map<String, Object> extraParams;

            private Long timestamp;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume.ResumeAt
                build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume.ResumeAt(
                  this.duration, this.extraParams, this.timestamp, this.type);
            }

            /**
             * The duration after which to resume the subscription. Required when {@code type} is
             * {@code duration}.
             */
            public Builder setDuration(
                InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume.ResumeAt.Duration
                    duration) {
              this.duration = duration;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume.ResumeAt#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume.ResumeAt#extraParams}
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
             * The Unix timestamp at which to resume the subscription. Required when {@code type} is
             * {@code timestamp}.
             */
            public Builder setTimestamp(Long timestamp) {
              this.timestamp = timestamp;
              return this;
            }

            /**
             * <strong>Required.</strong> When to resume the subscription. Use {@code now} to resume
             * immediately, {@code duration} to resume after a set duration, or {@code timestamp} to
             * resume at a specific time.
             */
            public Builder setType(
                InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume.ResumeAt.Type
                    type) {
              this.type = type;
              return this;
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class Duration {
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
             * <strong>Required.</strong> The time unit for the resume duration. One of {@code day},
             * {@code week}, {@code month}, or {@code year}.
             */
            @SerializedName("interval")
            Interval interval;

            /** The number of intervals after which the subscription resumes. */
            @SerializedName("interval_count")
            Long intervalCount;

            private Duration(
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
              public InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume.ResumeAt
                      .Duration
                  build() {
                return new InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume.ResumeAt
                    .Duration(this.extraParams, this.interval, this.intervalCount);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume.ResumeAt.Duration#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume.ResumeAt.Duration#extraParams}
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
               * <strong>Required.</strong> The time unit for the resume duration. One of {@code
               * day}, {@code week}, {@code month}, or {@code year}.
               */
              public Builder setInterval(
                  InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume.ResumeAt.Duration
                          .Interval
                      interval) {
                this.interval = interval;
                return this;
              }

              /** The number of intervals after which the subscription resumes. */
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

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("duration")
            DURATION("duration"),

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
        public static class Settings {
          /**
           * Controls the billing cycle anchor when the subscription resumes. When adding a pause
           * schedule, defaults to {@code resume_at}. On updates, the existing value is preserved if
           * not provided.
           */
          @SerializedName("billing_cycle_anchor")
          BillingCycleAnchor billingCycleAnchor;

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
           * Controls whether Stripe attempts payment on the resumption invoice and how payment
           * affects the subscription's status. When adding a pause schedule, defaults to {@code
           * resume_on_payment_success}. On updates, the existing value is preserved if not
           * provided.
           */
          @SerializedName("payment_behavior")
          PaymentBehavior paymentBehavior;

          /**
           * Determines how to handle prorations when the subscription resumes. When adding a pause
           * schedule, defaults to {@code create_prorations}. On updates, the existing value is
           * preserved if not provided.
           */
          @SerializedName("proration_behavior")
          ProrationBehavior prorationBehavior;

          private Settings(
              BillingCycleAnchor billingCycleAnchor,
              Map<String, Object> extraParams,
              PaymentBehavior paymentBehavior,
              ProrationBehavior prorationBehavior) {
            this.billingCycleAnchor = billingCycleAnchor;
            this.extraParams = extraParams;
            this.paymentBehavior = paymentBehavior;
            this.prorationBehavior = prorationBehavior;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private BillingCycleAnchor billingCycleAnchor;

            private Map<String, Object> extraParams;

            private PaymentBehavior paymentBehavior;

            private ProrationBehavior prorationBehavior;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume.Settings
                build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume.Settings(
                  this.billingCycleAnchor,
                  this.extraParams,
                  this.paymentBehavior,
                  this.prorationBehavior);
            }

            /**
             * Controls the billing cycle anchor when the subscription resumes. When adding a pause
             * schedule, defaults to {@code resume_at}. On updates, the existing value is preserved
             * if not provided.
             */
            public Builder setBillingCycleAnchor(
                InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume.Settings
                        .BillingCycleAnchor
                    billingCycleAnchor) {
              this.billingCycleAnchor = billingCycleAnchor;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume.Settings#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume.Settings#extraParams}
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
             * Controls whether Stripe attempts payment on the resumption invoice and how payment
             * affects the subscription's status. When adding a pause schedule, defaults to {@code
             * resume_on_payment_success}. On updates, the existing value is preserved if not
             * provided.
             */
            public Builder setPaymentBehavior(
                InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume.Settings
                        .PaymentBehavior
                    paymentBehavior) {
              this.paymentBehavior = paymentBehavior;
              return this;
            }

            /**
             * Determines how to handle prorations when the subscription resumes. When adding a
             * pause schedule, defaults to {@code create_prorations}. On updates, the existing value
             * is preserved if not provided.
             */
            public Builder setProrationBehavior(
                InvoiceCreatePreviewParams.ScheduleDetails.PauseSchedule.Resume.Settings
                        .ProrationBehavior
                    prorationBehavior) {
              this.prorationBehavior = prorationBehavior;
              return this;
            }
          }

          public enum BillingCycleAnchor implements ApiRequestParams.EnumParam {
            @SerializedName("resume_at")
            RESUME_AT("resume_at"),

            @SerializedName("unchanged")
            UNCHANGED("unchanged");

            @Getter(onMethod_ = {@Override})
            private final String value;

            BillingCycleAnchor(String value) {
              this.value = value;
            }
          }

          public enum PaymentBehavior implements ApiRequestParams.EnumParam {
            @SerializedName("resume_on_payment_attempt")
            RESUME_ON_PAYMENT_ATTEMPT("resume_on_payment_attempt"),

            @SerializedName("resume_on_payment_success")
            RESUME_ON_PAYMENT_SUCCESS("resume_on_payment_success");

            @Getter(onMethod_ = {@Override})
            private final String value;

            PaymentBehavior(String value) {
              this.value = value;
            }
          }

          public enum ProrationBehavior implements ApiRequestParams.EnumParam {
            @SerializedName("always_invoice")
            ALWAYS_INVOICE("always_invoice"),

            @SerializedName("create_prorations")
            CREATE_PRORATIONS("create_prorations"),

            @SerializedName("none")
            NONE("none");

            @Getter(onMethod_ = {@Override})
            private final String value;

            ProrationBehavior(String value) {
              this.value = value;
            }
          }
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Phase {
      /**
       * A list of prices and quantities that will generate invoice items appended to the next
       * invoice for this phase. You may pass up to 20 items.
       */
      @SerializedName("add_invoice_items")
      List<InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem> addInvoiceItems;

      /**
       * A non-negative decimal between 0 and 100, with at most two decimal places. This represents
       * the percentage of the subscription invoice total that will be transferred to the
       * application owner's Stripe account. The request must be made by a platform account on a
       * connected account in order to set an application fee percentage. For more information, see
       * the application fees <a
       * href="https://docs.stripe.com/connect/subscriptions#collect-fees">documentation</a>.
       */
      @SerializedName("application_fee_percent")
      BigDecimal applicationFeePercent;

      /** Automatic tax settings for this phase. */
      @SerializedName("automatic_tax")
      AutomaticTax automaticTax;

      /**
       * Can be set to {@code phase_start} to set the anchor to the start of the phase or {@code
       * automatic} to automatically change it if needed. Cannot be set to {@code phase_start} if
       * this phase specifies a trial. For more information, see the billing cycle <a
       * href="https://docs.stripe.com/billing/subscriptions/billing-cycle">documentation</a>.
       */
      @SerializedName("billing_cycle_anchor")
      BillingCycleAnchor billingCycleAnchor;

      /**
       * Define thresholds at which an invoice will be sent, and the subscription advanced to a new
       * billing period. Pass an empty string to remove previously-defined thresholds.
       */
      @SerializedName("billing_thresholds")
      Object billingThresholds;

      /**
       * Either {@code charge_automatically}, or {@code send_invoice}. When charging automatically,
       * Stripe will attempt to pay the underlying subscription at the end of each billing cycle
       * using the default source attached to the customer. When sending an invoice, Stripe will
       * email your customer an invoice with payment instructions and mark the subscription as
       * {@code active}. Defaults to {@code charge_automatically} on creation.
       */
      @SerializedName("collection_method")
      CollectionMethod collectionMethod;

      /**
       * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency
       * code</a>, in lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported
       * currency</a>.
       */
      @SerializedName("currency")
      String currency;

      /**
       * ID of the default payment method for the subscription schedule. It must belong to the
       * customer associated with the subscription schedule. If not set, invoices will use the
       * default payment method in the customer's invoice settings.
       */
      @SerializedName("default_payment_method")
      String defaultPaymentMethod;

      /**
       * A list of <a href="https://docs.stripe.com/api/tax_rates">Tax Rate</a> ids. These Tax Rates
       * will set the Subscription's <a
       * href="https://docs.stripe.com/api/subscriptions/create#create_subscription-default_tax_rates">{@code
       * default_tax_rates}</a>, which means they will be the Invoice's <a
       * href="https://docs.stripe.com/api/invoices/create#create-default_tax_rates">{@code
       * default_tax_rates}</a> for any Invoices issued by the Subscription during this Phase.
       */
      @SerializedName("default_tax_rates")
      Object defaultTaxRates;

      /**
       * Subscription description, meant to be displayable to the customer. Use this field to
       * optionally store an explanation of the subscription for rendering in Stripe surfaces and
       * certain local payment methods UIs.
       */
      @SerializedName("description")
      Object description;

      /**
       * The coupons to redeem into discounts for the schedule phase. If not specified, inherits the
       * discount from the subscription's customer. Pass an empty string to avoid inheriting any
       * discounts.
       */
      @SerializedName("discounts")
      Object discounts;

      /**
       * The number of intervals the phase should last. If set, {@code end_date} must not be set.
       */
      @SerializedName("duration")
      Duration duration;

      /** Configures how the subscription schedule handles billing for phase transitions. */
      @SerializedName("effective_at")
      EffectiveAt effectiveAt;

      /**
       * The date at which this phase of the subscription schedule ends. If set, {@code duration}
       * must not be set.
       */
      @SerializedName("end_date")
      Object endDate;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** All invoices will be billed using the specified settings. */
      @SerializedName("invoice_settings")
      InvoiceSettings invoiceSettings;

      /**
       * <strong>Required.</strong> List of configuration items, each with an attached price, to
       * apply during this phase of the subscription schedule.
       */
      @SerializedName("items")
      List<InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item> items;

      /**
       * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can
       * attach to a phase. Metadata on a schedule's phase will update the underlying subscription's
       * {@code metadata} when the phase is entered, adding new keys and replacing existing keys in
       * the subscription's {@code metadata}. Individual keys in the subscription's {@code metadata}
       * can be unset by posting an empty value to them in the phase's {@code metadata}. To unset
       * all keys in the subscription's {@code metadata}, update the subscription directly or unset
       * every key individually from the phase's {@code metadata}.
       */
      @SerializedName("metadata")
      Map<String, String> metadata;

      /**
       * The account on behalf of which to charge, for each of the associated subscription's
       * invoices.
       */
      @SerializedName("on_behalf_of")
      String onBehalfOf;

      /**
       * If specified, payment collection for this subscription will be paused. Note that the
       * subscription status will be unchanged and will not be updated to {@code paused}. Learn more
       * about <a href="https://docs.stripe.com/billing/subscriptions/pause-payment">pausing
       * collection</a>.
       */
      @SerializedName("pause_collection")
      PauseCollection pauseCollection;

      /**
       * Controls whether the subscription schedule should create <a
       * href="https://docs.stripe.com/billing/subscriptions/prorations">prorations</a> when
       * transitioning to this phase if there is a difference in billing configuration. It's
       * different from the request-level <a
       * href="https://docs.stripe.com/api/subscription_schedules/update#update_subscription_schedule-proration_behavior">proration_behavior</a>
       * parameter which controls what happens if the update request affects the billing
       * configuration (item price, quantity, etc.) of the current phase.
       */
      @SerializedName("proration_behavior")
      ProrationBehavior prorationBehavior;

      /**
       * The date at which this phase of the subscription schedule starts or {@code now}. Must be
       * set on the first phase. Prefer to specify {@code now} over an explicit timestamp when
       * appropriate to avoid unexpected behavior due to request delays or clock skew resulting in
       * the phase being slightly backdated or postdated.
       */
      @SerializedName("start_date")
      Object startDate;

      /**
       * The data with which to automatically create a Transfer for each of the associated
       * subscription's invoices.
       */
      @SerializedName("transfer_data")
      TransferData transferData;

      /**
       * If set to true the entire phase is counted as a trial and the customer will not be charged
       * for any fees.
       */
      @SerializedName("trial")
      Boolean trial;

      /** Specify trial behavior when crossing phase boundaries. */
      @SerializedName("trial_continuation")
      TrialContinuation trialContinuation;

      /**
       * Sets the phase to trialing from the start date to this date. Must be within the phase. When
       * previewing an update, if combined with {@code trial=true}, it must match the phase end
       * date.
       */
      @SerializedName("trial_end")
      Object trialEnd;

      /** Settings related to subscription trials. */
      @SerializedName("trial_settings")
      TrialSettings trialSettings;

      private Phase(
          List<InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem> addInvoiceItems,
          BigDecimal applicationFeePercent,
          AutomaticTax automaticTax,
          BillingCycleAnchor billingCycleAnchor,
          Object billingThresholds,
          CollectionMethod collectionMethod,
          String currency,
          String defaultPaymentMethod,
          Object defaultTaxRates,
          Object description,
          Object discounts,
          Duration duration,
          EffectiveAt effectiveAt,
          Object endDate,
          Map<String, Object> extraParams,
          InvoiceSettings invoiceSettings,
          List<InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item> items,
          Map<String, String> metadata,
          String onBehalfOf,
          PauseCollection pauseCollection,
          ProrationBehavior prorationBehavior,
          Object startDate,
          TransferData transferData,
          Boolean trial,
          TrialContinuation trialContinuation,
          Object trialEnd,
          TrialSettings trialSettings) {
        this.addInvoiceItems = addInvoiceItems;
        this.applicationFeePercent = applicationFeePercent;
        this.automaticTax = automaticTax;
        this.billingCycleAnchor = billingCycleAnchor;
        this.billingThresholds = billingThresholds;
        this.collectionMethod = collectionMethod;
        this.currency = currency;
        this.defaultPaymentMethod = defaultPaymentMethod;
        this.defaultTaxRates = defaultTaxRates;
        this.description = description;
        this.discounts = discounts;
        this.duration = duration;
        this.effectiveAt = effectiveAt;
        this.endDate = endDate;
        this.extraParams = extraParams;
        this.invoiceSettings = invoiceSettings;
        this.items = items;
        this.metadata = metadata;
        this.onBehalfOf = onBehalfOf;
        this.pauseCollection = pauseCollection;
        this.prorationBehavior = prorationBehavior;
        this.startDate = startDate;
        this.transferData = transferData;
        this.trial = trial;
        this.trialContinuation = trialContinuation;
        this.trialEnd = trialEnd;
        this.trialSettings = trialSettings;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private List<InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem>
            addInvoiceItems;

        private BigDecimal applicationFeePercent;

        private AutomaticTax automaticTax;

        private BillingCycleAnchor billingCycleAnchor;

        private Object billingThresholds;

        private CollectionMethod collectionMethod;

        private String currency;

        private String defaultPaymentMethod;

        private Object defaultTaxRates;

        private Object description;

        private Object discounts;

        private Duration duration;

        private EffectiveAt effectiveAt;

        private Object endDate;

        private Map<String, Object> extraParams;

        private InvoiceSettings invoiceSettings;

        private List<InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item> items;

        private Map<String, String> metadata;

        private String onBehalfOf;

        private PauseCollection pauseCollection;

        private ProrationBehavior prorationBehavior;

        private Object startDate;

        private TransferData transferData;

        private Boolean trial;

        private TrialContinuation trialContinuation;

        private Object trialEnd;

        private TrialSettings trialSettings;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceCreatePreviewParams.ScheduleDetails.Phase build() {
          return new InvoiceCreatePreviewParams.ScheduleDetails.Phase(
              this.addInvoiceItems,
              this.applicationFeePercent,
              this.automaticTax,
              this.billingCycleAnchor,
              this.billingThresholds,
              this.collectionMethod,
              this.currency,
              this.defaultPaymentMethod,
              this.defaultTaxRates,
              this.description,
              this.discounts,
              this.duration,
              this.effectiveAt,
              this.endDate,
              this.extraParams,
              this.invoiceSettings,
              this.items,
              this.metadata,
              this.onBehalfOf,
              this.pauseCollection,
              this.prorationBehavior,
              this.startDate,
              this.transferData,
              this.trial,
              this.trialContinuation,
              this.trialEnd,
              this.trialSettings);
        }

        /**
         * Add an element to `addInvoiceItems` list. A list is initialized for the first
         * `add/addAll` call, and subsequent calls adds additional elements to the original list.
         * See {@link InvoiceCreatePreviewParams.ScheduleDetails.Phase#addInvoiceItems} for the
         * field documentation.
         */
        public Builder addAddInvoiceItem(
            InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem element) {
          if (this.addInvoiceItems == null) {
            this.addInvoiceItems = new ArrayList<>();
          }
          this.addInvoiceItems.add(element);
          return this;
        }

        /**
         * Add all elements to `addInvoiceItems` list. A list is initialized for the first
         * `add/addAll` call, and subsequent calls adds additional elements to the original list.
         * See {@link InvoiceCreatePreviewParams.ScheduleDetails.Phase#addInvoiceItems} for the
         * field documentation.
         */
        public Builder addAllAddInvoiceItem(
            List<InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem> elements) {
          if (this.addInvoiceItems == null) {
            this.addInvoiceItems = new ArrayList<>();
          }
          this.addInvoiceItems.addAll(elements);
          return this;
        }

        /**
         * A non-negative decimal between 0 and 100, with at most two decimal places. This
         * represents the percentage of the subscription invoice total that will be transferred to
         * the application owner's Stripe account. The request must be made by a platform account on
         * a connected account in order to set an application fee percentage. For more information,
         * see the application fees <a
         * href="https://docs.stripe.com/connect/subscriptions#collect-fees">documentation</a>.
         */
        public Builder setApplicationFeePercent(BigDecimal applicationFeePercent) {
          this.applicationFeePercent = applicationFeePercent;
          return this;
        }

        /** Automatic tax settings for this phase. */
        public Builder setAutomaticTax(
            InvoiceCreatePreviewParams.ScheduleDetails.Phase.AutomaticTax automaticTax) {
          this.automaticTax = automaticTax;
          return this;
        }

        /**
         * Can be set to {@code phase_start} to set the anchor to the start of the phase or {@code
         * automatic} to automatically change it if needed. Cannot be set to {@code phase_start} if
         * this phase specifies a trial. For more information, see the billing cycle <a
         * href="https://docs.stripe.com/billing/subscriptions/billing-cycle">documentation</a>.
         */
        public Builder setBillingCycleAnchor(
            InvoiceCreatePreviewParams.ScheduleDetails.Phase.BillingCycleAnchor
                billingCycleAnchor) {
          this.billingCycleAnchor = billingCycleAnchor;
          return this;
        }

        /**
         * Define thresholds at which an invoice will be sent, and the subscription advanced to a
         * new billing period. Pass an empty string to remove previously-defined thresholds.
         */
        public Builder setBillingThresholds(
            InvoiceCreatePreviewParams.ScheduleDetails.Phase.BillingThresholds billingThresholds) {
          this.billingThresholds = billingThresholds;
          return this;
        }

        /**
         * Define thresholds at which an invoice will be sent, and the subscription advanced to a
         * new billing period. Pass an empty string to remove previously-defined thresholds.
         */
        public Builder setBillingThresholds(EmptyParam billingThresholds) {
          this.billingThresholds = billingThresholds;
          return this;
        }

        /**
         * Either {@code charge_automatically}, or {@code send_invoice}. When charging
         * automatically, Stripe will attempt to pay the underlying subscription at the end of each
         * billing cycle using the default source attached to the customer. When sending an invoice,
         * Stripe will email your customer an invoice with payment instructions and mark the
         * subscription as {@code active}. Defaults to {@code charge_automatically} on creation.
         */
        public Builder setCollectionMethod(
            InvoiceCreatePreviewParams.ScheduleDetails.Phase.CollectionMethod collectionMethod) {
          this.collectionMethod = collectionMethod;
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
         * ID of the default payment method for the subscription schedule. It must belong to the
         * customer associated with the subscription schedule. If not set, invoices will use the
         * default payment method in the customer's invoice settings.
         */
        public Builder setDefaultPaymentMethod(String defaultPaymentMethod) {
          this.defaultPaymentMethod = defaultPaymentMethod;
          return this;
        }

        /**
         * Add an element to `defaultTaxRates` list. A list is initialized for the first
         * `add/addAll` call, and subsequent calls adds additional elements to the original list.
         * See {@link InvoiceCreatePreviewParams.ScheduleDetails.Phase#defaultTaxRates} for the
         * field documentation.
         */
        @SuppressWarnings("unchecked")
        public Builder addDefaultTaxRate(String element) {
          if (this.defaultTaxRates == null || this.defaultTaxRates instanceof EmptyParam) {
            this.defaultTaxRates = new ArrayList<String>();
          }
          ((List<String>) this.defaultTaxRates).add(element);
          return this;
        }

        /**
         * Add all elements to `defaultTaxRates` list. A list is initialized for the first
         * `add/addAll` call, and subsequent calls adds additional elements to the original list.
         * See {@link InvoiceCreatePreviewParams.ScheduleDetails.Phase#defaultTaxRates} for the
         * field documentation.
         */
        @SuppressWarnings("unchecked")
        public Builder addAllDefaultTaxRate(List<String> elements) {
          if (this.defaultTaxRates == null || this.defaultTaxRates instanceof EmptyParam) {
            this.defaultTaxRates = new ArrayList<String>();
          }
          ((List<String>) this.defaultTaxRates).addAll(elements);
          return this;
        }

        /**
         * A list of <a href="https://docs.stripe.com/api/tax_rates">Tax Rate</a> ids. These Tax
         * Rates will set the Subscription's <a
         * href="https://docs.stripe.com/api/subscriptions/create#create_subscription-default_tax_rates">{@code
         * default_tax_rates}</a>, which means they will be the Invoice's <a
         * href="https://docs.stripe.com/api/invoices/create#create-default_tax_rates">{@code
         * default_tax_rates}</a> for any Invoices issued by the Subscription during this Phase.
         */
        public Builder setDefaultTaxRates(EmptyParam defaultTaxRates) {
          this.defaultTaxRates = defaultTaxRates;
          return this;
        }

        /**
         * A list of <a href="https://docs.stripe.com/api/tax_rates">Tax Rate</a> ids. These Tax
         * Rates will set the Subscription's <a
         * href="https://docs.stripe.com/api/subscriptions/create#create_subscription-default_tax_rates">{@code
         * default_tax_rates}</a>, which means they will be the Invoice's <a
         * href="https://docs.stripe.com/api/invoices/create#create-default_tax_rates">{@code
         * default_tax_rates}</a> for any Invoices issued by the Subscription during this Phase.
         */
        public Builder setDefaultTaxRates(List<String> defaultTaxRates) {
          this.defaultTaxRates = defaultTaxRates;
          return this;
        }

        /**
         * Subscription description, meant to be displayable to the customer. Use this field to
         * optionally store an explanation of the subscription for rendering in Stripe surfaces and
         * certain local payment methods UIs.
         */
        public Builder setDescription(String description) {
          this.description = description;
          return this;
        }

        /**
         * Subscription description, meant to be displayable to the customer. Use this field to
         * optionally store an explanation of the subscription for rendering in Stripe surfaces and
         * certain local payment methods UIs.
         */
        public Builder setDescription(EmptyParam description) {
          this.description = description;
          return this;
        }

        /**
         * Add an element to `discounts` list. A list is initialized for the first `add/addAll`
         * call, and subsequent calls adds additional elements to the original list. See {@link
         * InvoiceCreatePreviewParams.ScheduleDetails.Phase#discounts} for the field documentation.
         */
        @SuppressWarnings("unchecked")
        public Builder addDiscount(
            InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount element) {
          if (this.discounts == null || this.discounts instanceof EmptyParam) {
            this.discounts =
                new ArrayList<InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount>();
          }
          ((List<InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount>) this.discounts)
              .add(element);
          return this;
        }

        /**
         * Add all elements to `discounts` list. A list is initialized for the first `add/addAll`
         * call, and subsequent calls adds additional elements to the original list. See {@link
         * InvoiceCreatePreviewParams.ScheduleDetails.Phase#discounts} for the field documentation.
         */
        @SuppressWarnings("unchecked")
        public Builder addAllDiscount(
            List<InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount> elements) {
          if (this.discounts == null || this.discounts instanceof EmptyParam) {
            this.discounts =
                new ArrayList<InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount>();
          }
          ((List<InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount>) this.discounts)
              .addAll(elements);
          return this;
        }

        /**
         * The coupons to redeem into discounts for the schedule phase. If not specified, inherits
         * the discount from the subscription's customer. Pass an empty string to avoid inheriting
         * any discounts.
         */
        public Builder setDiscounts(EmptyParam discounts) {
          this.discounts = discounts;
          return this;
        }

        /**
         * The coupons to redeem into discounts for the schedule phase. If not specified, inherits
         * the discount from the subscription's customer. Pass an empty string to avoid inheriting
         * any discounts.
         */
        public Builder setDiscounts(
            List<InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount> discounts) {
          this.discounts = discounts;
          return this;
        }

        /**
         * The number of intervals the phase should last. If set, {@code end_date} must not be set.
         */
        public Builder setDuration(
            InvoiceCreatePreviewParams.ScheduleDetails.Phase.Duration duration) {
          this.duration = duration;
          return this;
        }

        /** Configures how the subscription schedule handles billing for phase transitions. */
        public Builder setEffectiveAt(
            InvoiceCreatePreviewParams.ScheduleDetails.Phase.EffectiveAt effectiveAt) {
          this.effectiveAt = effectiveAt;
          return this;
        }

        /**
         * The date at which this phase of the subscription schedule ends. If set, {@code duration}
         * must not be set.
         */
        public Builder setEndDate(Long endDate) {
          this.endDate = endDate;
          return this;
        }

        /**
         * The date at which this phase of the subscription schedule ends. If set, {@code duration}
         * must not be set.
         */
        public Builder setEndDate(
            InvoiceCreatePreviewParams.ScheduleDetails.Phase.EndDate endDate) {
          this.endDate = endDate;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link InvoiceCreatePreviewParams.ScheduleDetails.Phase#extraParams} for the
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
         * map. See {@link InvoiceCreatePreviewParams.ScheduleDetails.Phase#extraParams} for the
         * field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** All invoices will be billed using the specified settings. */
        public Builder setInvoiceSettings(
            InvoiceCreatePreviewParams.ScheduleDetails.Phase.InvoiceSettings invoiceSettings) {
          this.invoiceSettings = invoiceSettings;
          return this;
        }

        /**
         * Add an element to `items` list. A list is initialized for the first `add/addAll` call,
         * and subsequent calls adds additional elements to the original list. See {@link
         * InvoiceCreatePreviewParams.ScheduleDetails.Phase#items} for the field documentation.
         */
        public Builder addItem(InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item element) {
          if (this.items == null) {
            this.items = new ArrayList<>();
          }
          this.items.add(element);
          return this;
        }

        /**
         * Add all elements to `items` list. A list is initialized for the first `add/addAll` call,
         * and subsequent calls adds additional elements to the original list. See {@link
         * InvoiceCreatePreviewParams.ScheduleDetails.Phase#items} for the field documentation.
         */
        public Builder addAllItem(
            List<InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item> elements) {
          if (this.items == null) {
            this.items = new ArrayList<>();
          }
          this.items.addAll(elements);
          return this;
        }

        /**
         * Add a key/value pair to `metadata` map. A map is initialized for the first `put/putAll`
         * call, and subsequent calls add additional key/value pairs to the original map. See {@link
         * InvoiceCreatePreviewParams.ScheduleDetails.Phase#metadata} for the field documentation.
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
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link InvoiceCreatePreviewParams.ScheduleDetails.Phase#metadata} for the field
         * documentation.
         */
        public Builder putAllMetadata(Map<String, String> map) {
          if (this.metadata == null) {
            this.metadata = new HashMap<>();
          }
          this.metadata.putAll(map);
          return this;
        }

        /**
         * The account on behalf of which to charge, for each of the associated subscription's
         * invoices.
         */
        public Builder setOnBehalfOf(String onBehalfOf) {
          this.onBehalfOf = onBehalfOf;
          return this;
        }

        /**
         * If specified, payment collection for this subscription will be paused. Note that the
         * subscription status will be unchanged and will not be updated to {@code paused}. Learn
         * more about <a href="https://docs.stripe.com/billing/subscriptions/pause-payment">pausing
         * collection</a>.
         */
        public Builder setPauseCollection(
            InvoiceCreatePreviewParams.ScheduleDetails.Phase.PauseCollection pauseCollection) {
          this.pauseCollection = pauseCollection;
          return this;
        }

        /**
         * Controls whether the subscription schedule should create <a
         * href="https://docs.stripe.com/billing/subscriptions/prorations">prorations</a> when
         * transitioning to this phase if there is a difference in billing configuration. It's
         * different from the request-level <a
         * href="https://docs.stripe.com/api/subscription_schedules/update#update_subscription_schedule-proration_behavior">proration_behavior</a>
         * parameter which controls what happens if the update request affects the billing
         * configuration (item price, quantity, etc.) of the current phase.
         */
        public Builder setProrationBehavior(
            InvoiceCreatePreviewParams.ScheduleDetails.Phase.ProrationBehavior prorationBehavior) {
          this.prorationBehavior = prorationBehavior;
          return this;
        }

        /**
         * The date at which this phase of the subscription schedule starts or {@code now}. Must be
         * set on the first phase. Prefer to specify {@code now} over an explicit timestamp when
         * appropriate to avoid unexpected behavior due to request delays or clock skew resulting in
         * the phase being slightly backdated or postdated.
         */
        public Builder setStartDate(Long startDate) {
          this.startDate = startDate;
          return this;
        }

        /**
         * The date at which this phase of the subscription schedule starts or {@code now}. Must be
         * set on the first phase. Prefer to specify {@code now} over an explicit timestamp when
         * appropriate to avoid unexpected behavior due to request delays or clock skew resulting in
         * the phase being slightly backdated or postdated.
         */
        public Builder setStartDate(
            InvoiceCreatePreviewParams.ScheduleDetails.Phase.StartDate startDate) {
          this.startDate = startDate;
          return this;
        }

        /**
         * The data with which to automatically create a Transfer for each of the associated
         * subscription's invoices.
         */
        public Builder setTransferData(
            InvoiceCreatePreviewParams.ScheduleDetails.Phase.TransferData transferData) {
          this.transferData = transferData;
          return this;
        }

        /**
         * If set to true the entire phase is counted as a trial and the customer will not be
         * charged for any fees.
         */
        public Builder setTrial(Boolean trial) {
          this.trial = trial;
          return this;
        }

        /** Specify trial behavior when crossing phase boundaries. */
        public Builder setTrialContinuation(
            InvoiceCreatePreviewParams.ScheduleDetails.Phase.TrialContinuation trialContinuation) {
          this.trialContinuation = trialContinuation;
          return this;
        }

        /**
         * Sets the phase to trialing from the start date to this date. Must be within the phase.
         * When previewing an update, if combined with {@code trial=true}, it must match the phase
         * end date.
         */
        public Builder setTrialEnd(Long trialEnd) {
          this.trialEnd = trialEnd;
          return this;
        }

        /**
         * Sets the phase to trialing from the start date to this date. Must be within the phase.
         * When previewing an update, if combined with {@code trial=true}, it must match the phase
         * end date.
         */
        public Builder setTrialEnd(
            InvoiceCreatePreviewParams.ScheduleDetails.Phase.TrialEnd trialEnd) {
          this.trialEnd = trialEnd;
          return this;
        }

        /** Settings related to subscription trials. */
        public Builder setTrialSettings(
            InvoiceCreatePreviewParams.ScheduleDetails.Phase.TrialSettings trialSettings) {
          this.trialSettings = trialSettings;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class AddInvoiceItem {
        /**
         * Controls whether discounts apply to this invoice item. Defaults to true if no value is
         * provided.
         */
        @SerializedName("discountable")
        Boolean discountable;

        /** The coupons to redeem into discounts for the item. */
        @SerializedName("discounts")
        List<InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Discount> discounts;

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
         * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can
         * attach to an object. This can be useful for storing additional information about the
         * object in a structured format. Individual keys can be unset by posting an empty value to
         * them. All keys can be unset by posting an empty value to {@code metadata}.
         */
        @SerializedName("metadata")
        Map<String, String> metadata;

        /**
         * The period associated with this invoice item. If not set, {@code period.start.type}
         * defaults to {@code max_item_period_start} and {@code period.end.type} defaults to {@code
         * min_item_period_end}.
         */
        @SerializedName("period")
        Period period;

        /** The ID of the price object. One of {@code price} or {@code price_data} is required. */
        @SerializedName("price")
        String price;

        /**
         * Data used to generate a new <a href="https://docs.stripe.com/api/prices">Price</a> object
         * inline. One of {@code price} or {@code price_data} is required.
         */
        @SerializedName("price_data")
        PriceData priceData;

        /** Quantity for this item. Defaults to 1. */
        @SerializedName("quantity")
        Long quantity;

        /**
         * The tax rates which apply to the item. When set, the {@code default_tax_rates} do not
         * apply to this item.
         */
        @SerializedName("tax_rates")
        Object taxRates;

        private AddInvoiceItem(
            Boolean discountable,
            List<InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Discount>
                discounts,
            Map<String, Object> extraParams,
            Map<String, String> metadata,
            Period period,
            String price,
            PriceData priceData,
            Long quantity,
            Object taxRates) {
          this.discountable = discountable;
          this.discounts = discounts;
          this.extraParams = extraParams;
          this.metadata = metadata;
          this.period = period;
          this.price = price;
          this.priceData = priceData;
          this.quantity = quantity;
          this.taxRates = taxRates;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Boolean discountable;

          private List<InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Discount>
              discounts;

          private Map<String, Object> extraParams;

          private Map<String, String> metadata;

          private Period period;

          private String price;

          private PriceData priceData;

          private Long quantity;

          private Object taxRates;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem(
                this.discountable,
                this.discounts,
                this.extraParams,
                this.metadata,
                this.period,
                this.price,
                this.priceData,
                this.quantity,
                this.taxRates);
          }

          /**
           * Controls whether discounts apply to this invoice item. Defaults to true if no value is
           * provided.
           */
          public Builder setDiscountable(Boolean discountable) {
            this.discountable = discountable;
            return this;
          }

          /**
           * Add an element to `discounts` list. A list is initialized for the first `add/addAll`
           * call, and subsequent calls adds additional elements to the original list. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem#discounts} for the
           * field documentation.
           */
          public Builder addDiscount(
              InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Discount element) {
            if (this.discounts == null) {
              this.discounts = new ArrayList<>();
            }
            this.discounts.add(element);
            return this;
          }

          /**
           * Add all elements to `discounts` list. A list is initialized for the first `add/addAll`
           * call, and subsequent calls adds additional elements to the original list. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem#discounts} for the
           * field documentation.
           */
          public Builder addAllDiscount(
              List<InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Discount>
                  elements) {
            if (this.discounts == null) {
              this.discounts = new ArrayList<>();
            }
            this.discounts.addAll(elements);
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem#extraParams} for the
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
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem#extraParams} for the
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
           * Add a key/value pair to `metadata` map. A map is initialized for the first `put/putAll`
           * call, and subsequent calls add additional key/value pairs to the original map. See
           * {@link InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem#metadata} for
           * the field documentation.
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
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem#metadata} for the field
           * documentation.
           */
          public Builder putAllMetadata(Map<String, String> map) {
            if (this.metadata == null) {
              this.metadata = new HashMap<>();
            }
            this.metadata.putAll(map);
            return this;
          }

          /**
           * The period associated with this invoice item. If not set, {@code period.start.type}
           * defaults to {@code max_item_period_start} and {@code period.end.type} defaults to
           * {@code min_item_period_end}.
           */
          public Builder setPeriod(
              InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Period period) {
            this.period = period;
            return this;
          }

          /** The ID of the price object. One of {@code price} or {@code price_data} is required. */
          public Builder setPrice(String price) {
            this.price = price;
            return this;
          }

          /**
           * Data used to generate a new <a href="https://docs.stripe.com/api/prices">Price</a>
           * object inline. One of {@code price} or {@code price_data} is required.
           */
          public Builder setPriceData(
              InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.PriceData priceData) {
            this.priceData = priceData;
            return this;
          }

          /** Quantity for this item. Defaults to 1. */
          public Builder setQuantity(Long quantity) {
            this.quantity = quantity;
            return this;
          }

          /**
           * Add an element to `taxRates` list. A list is initialized for the first `add/addAll`
           * call, and subsequent calls adds additional elements to the original list. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem#taxRates} for the field
           * documentation.
           */
          @SuppressWarnings("unchecked")
          public Builder addTaxRate(String element) {
            if (this.taxRates == null || this.taxRates instanceof EmptyParam) {
              this.taxRates = new ArrayList<String>();
            }
            ((List<String>) this.taxRates).add(element);
            return this;
          }

          /**
           * Add all elements to `taxRates` list. A list is initialized for the first `add/addAll`
           * call, and subsequent calls adds additional elements to the original list. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem#taxRates} for the field
           * documentation.
           */
          @SuppressWarnings("unchecked")
          public Builder addAllTaxRate(List<String> elements) {
            if (this.taxRates == null || this.taxRates instanceof EmptyParam) {
              this.taxRates = new ArrayList<String>();
            }
            ((List<String>) this.taxRates).addAll(elements);
            return this;
          }

          /**
           * The tax rates which apply to the item. When set, the {@code default_tax_rates} do not
           * apply to this item.
           */
          public Builder setTaxRates(EmptyParam taxRates) {
            this.taxRates = taxRates;
            return this;
          }

          /**
           * The tax rates which apply to the item. When set, the {@code default_tax_rates} do not
           * apply to this item.
           */
          public Builder setTaxRates(List<String> taxRates) {
            this.taxRates = taxRates;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Discount {
          /** ID of the coupon to create a new discount for. */
          @SerializedName("coupon")
          String coupon;

          /** ID of an existing discount on the object (or one of its ancestors) to reuse. */
          @SerializedName("discount")
          String discount;

          /** Details to determine how long the discount should be applied for. */
          @SerializedName("discount_end")
          DiscountEnd discountEnd;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** ID of the promotion code to create a new discount for. */
          @SerializedName("promotion_code")
          String promotionCode;

          private Discount(
              String coupon,
              String discount,
              DiscountEnd discountEnd,
              Map<String, Object> extraParams,
              String promotionCode) {
            this.coupon = coupon;
            this.discount = discount;
            this.discountEnd = discountEnd;
            this.extraParams = extraParams;
            this.promotionCode = promotionCode;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private String coupon;

            private String discount;

            private DiscountEnd discountEnd;

            private Map<String, Object> extraParams;

            private String promotionCode;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Discount
                build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Discount(
                  this.coupon,
                  this.discount,
                  this.discountEnd,
                  this.extraParams,
                  this.promotionCode);
            }

            /** ID of the coupon to create a new discount for. */
            public Builder setCoupon(String coupon) {
              this.coupon = coupon;
              return this;
            }

            /** ID of an existing discount on the object (or one of its ancestors) to reuse. */
            public Builder setDiscount(String discount) {
              this.discount = discount;
              return this;
            }

            /** Details to determine how long the discount should be applied for. */
            public Builder setDiscountEnd(
                InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Discount.DiscountEnd
                    discountEnd) {
              this.discountEnd = discountEnd;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Discount#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Discount#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** ID of the promotion code to create a new discount for. */
            public Builder setPromotionCode(String promotionCode) {
              this.promotionCode = promotionCode;
              return this;
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class DiscountEnd {
            /** Time span for the redeemed discount. */
            @SerializedName("duration")
            Duration duration;

            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /** A precise Unix timestamp for the discount to end. Must be in the future. */
            @SerializedName("timestamp")
            Long timestamp;

            /**
             * <strong>Required.</strong> The type of calculation made to determine when the
             * discount ends.
             */
            @SerializedName("type")
            Type type;

            private DiscountEnd(
                Duration duration, Map<String, Object> extraParams, Long timestamp, Type type) {
              this.duration = duration;
              this.extraParams = extraParams;
              this.timestamp = timestamp;
              this.type = type;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private Duration duration;

              private Map<String, Object> extraParams;

              private Long timestamp;

              private Type type;

              /** Finalize and obtain parameter instance from this builder. */
              public InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Discount
                      .DiscountEnd
                  build() {
                return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Discount
                    .DiscountEnd(this.duration, this.extraParams, this.timestamp, this.type);
              }

              /** Time span for the redeemed discount. */
              public Builder setDuration(
                  InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Discount
                          .DiscountEnd.Duration
                      duration) {
                this.duration = duration;
                return this;
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Discount.DiscountEnd#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Discount.DiscountEnd#extraParams}
               * for the field documentation.
               */
              public Builder putAllExtraParam(Map<String, Object> map) {
                if (this.extraParams == null) {
                  this.extraParams = new HashMap<>();
                }
                this.extraParams.putAll(map);
                return this;
              }

              /** A precise Unix timestamp for the discount to end. Must be in the future. */
              public Builder setTimestamp(Long timestamp) {
                this.timestamp = timestamp;
                return this;
              }

              /**
               * <strong>Required.</strong> The type of calculation made to determine when the
               * discount ends.
               */
              public Builder setType(
                  InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Discount
                          .DiscountEnd.Type
                      type) {
                this.type = type;
                return this;
              }
            }

            @Getter
            @EqualsAndHashCode(callSuper = false)
            public static class Duration {
              /**
               * Map of extra parameters for custom features not available in this client library.
               * The content in this map is not serialized under this field's
               * {@code @SerializedName} value. Instead, each key/value pair is serialized as if the
               * key is a root-level field (serialized) name in this param object. Effectively, this
               * map is flattened to its parent instance.
               */
              @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
              Map<String, Object> extraParams;

              /**
               * <strong>Required.</strong> Specifies a type of interval unit. Either {@code day},
               * {@code week}, {@code month} or {@code year}.
               */
              @SerializedName("interval")
              Interval interval;

              /**
               * <strong>Required.</strong> The number of intervals, as an whole number greater than
               * 0. Stripe multiplies this by the interval type to get the overall duration.
               */
              @SerializedName("interval_count")
              Long intervalCount;

              private Duration(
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
                public InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Discount
                        .DiscountEnd.Duration
                    build() {
                  return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem
                      .Discount.DiscountEnd.Duration(
                      this.extraParams, this.interval, this.intervalCount);
                }

                /**
                 * Add a key/value pair to `extraParams` map. A map is initialized for the first
                 * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                 * original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Discount.DiscountEnd.Duration#extraParams}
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
                 * Add all map key/value pairs to `extraParams` map. A map is initialized for the
                 * first `put/putAll` call, and subsequent calls add additional key/value pairs to
                 * the original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Discount.DiscountEnd.Duration#extraParams}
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
                 * <strong>Required.</strong> Specifies a type of interval unit. Either {@code day},
                 * {@code week}, {@code month} or {@code year}.
                 */
                public Builder setInterval(
                    InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Discount
                            .DiscountEnd.Duration.Interval
                        interval) {
                  this.interval = interval;
                  return this;
                }

                /**
                 * <strong>Required.</strong> The number of intervals, as an whole number greater
                 * than 0. Stripe multiplies this by the interval type to get the overall duration.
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

            public enum Type implements ApiRequestParams.EnumParam {
              @SerializedName("duration")
              DURATION("duration"),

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
        public static class Period {
          /** <strong>Required.</strong> End of the invoice item period. */
          @SerializedName("end")
          End end;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> Start of the invoice item period. */
          @SerializedName("start")
          Start start;

          private Period(End end, Map<String, Object> extraParams, Start start) {
            this.end = end;
            this.extraParams = extraParams;
            this.start = start;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private End end;

            private Map<String, Object> extraParams;

            private Start start;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Period build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Period(
                  this.end, this.extraParams, this.start);
            }

            /** <strong>Required.</strong> End of the invoice item period. */
            public Builder setEnd(
                InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Period.End end) {
              this.end = end;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Period#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Period#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> Start of the invoice item period. */
            public Builder setStart(
                InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Period.Start
                    start) {
              this.start = start;
              return this;
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class End {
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
             * A precise Unix timestamp for the end of the invoice item period. Must be greater than
             * or equal to {@code period.start}.
             */
            @SerializedName("timestamp")
            Long timestamp;

            /**
             * <strong>Required.</strong> Select how to calculate the end of the invoice item
             * period.
             */
            @SerializedName("type")
            Type type;

            private End(Map<String, Object> extraParams, Long timestamp, Type type) {
              this.extraParams = extraParams;
              this.timestamp = timestamp;
              this.type = type;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private Map<String, Object> extraParams;

              private Long timestamp;

              private Type type;

              /** Finalize and obtain parameter instance from this builder. */
              public InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Period.End
                  build() {
                return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Period
                    .End(this.extraParams, this.timestamp, this.type);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Period.End#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Period.End#extraParams}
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
               * A precise Unix timestamp for the end of the invoice item period. Must be greater
               * than or equal to {@code period.start}.
               */
              public Builder setTimestamp(Long timestamp) {
                this.timestamp = timestamp;
                return this;
              }

              /**
               * <strong>Required.</strong> Select how to calculate the end of the invoice item
               * period.
               */
              public Builder setType(
                  InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Period.End.Type
                      type) {
                this.type = type;
                return this;
              }
            }

            public enum Type implements ApiRequestParams.EnumParam {
              @SerializedName("min_item_period_end")
              MIN_ITEM_PERIOD_END("min_item_period_end"),

              @SerializedName("phase_end")
              PHASE_END("phase_end"),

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
          public static class Start {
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
             * A precise Unix timestamp for the start of the invoice item period. Must be less than
             * or equal to {@code period.end}.
             */
            @SerializedName("timestamp")
            Long timestamp;

            /**
             * <strong>Required.</strong> Select how to calculate the start of the invoice item
             * period.
             */
            @SerializedName("type")
            Type type;

            private Start(Map<String, Object> extraParams, Long timestamp, Type type) {
              this.extraParams = extraParams;
              this.timestamp = timestamp;
              this.type = type;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private Map<String, Object> extraParams;

              private Long timestamp;

              private Type type;

              /** Finalize and obtain parameter instance from this builder. */
              public InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Period.Start
                  build() {
                return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Period
                    .Start(this.extraParams, this.timestamp, this.type);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Period.Start#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Period.Start#extraParams}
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
               * A precise Unix timestamp for the start of the invoice item period. Must be less
               * than or equal to {@code period.end}.
               */
              public Builder setTimestamp(Long timestamp) {
                this.timestamp = timestamp;
                return this;
              }

              /**
               * <strong>Required.</strong> Select how to calculate the start of the invoice item
               * period.
               */
              public Builder setType(
                  InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.Period.Start.Type
                      type) {
                this.type = type;
                return this;
              }
            }

            public enum Type implements ApiRequestParams.EnumParam {
              @SerializedName("max_item_period_start")
              MAX_ITEM_PERIOD_START("max_item_period_start"),

              @SerializedName("phase_start")
              PHASE_START("phase_start"),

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
        public static class PriceData {
          /**
           * <strong>Required.</strong> Three-letter <a
           * href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency code</a>, in
           * lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported
           * currency</a>.
           */
          @SerializedName("currency")
          String currency;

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
           * <strong>Required.</strong> The ID of the <a
           * href="https://docs.stripe.com/api/products">Product</a> that this <a
           * href="https://docs.stripe.com/api/prices">Price</a> will belong to.
           */
          @SerializedName("product")
          String product;

          /**
           * Only required if a <a
           * href="https://docs.stripe.com/tax/products-prices-tax-codes-tax-behavior#set-default-tax-behavior">default
           * tax behavior</a> was not provided in the Stripe Tax settings. Specifies whether the
           * price is considered inclusive of taxes or exclusive of taxes. One of {@code inclusive},
           * {@code exclusive}, or {@code unspecified}. Once specified as either {@code inclusive}
           * or {@code exclusive}, it cannot be changed.
           */
          @SerializedName("tax_behavior")
          TaxBehavior taxBehavior;

          /**
           * A positive integer in cents (or local equivalent) (or 0 for a free price) representing
           * how much to charge or a negative integer representing the amount to credit to the
           * customer.
           */
          @SerializedName("unit_amount")
          Long unitAmount;

          /**
           * Same as {@code unit_amount}, but accepts a decimal value in cents (or local equivalent)
           * with at most 12 decimal places. Only one of {@code unit_amount} and {@code
           * unit_amount_decimal} can be set.
           */
          @SerializedName("unit_amount_decimal")
          BigDecimal unitAmountDecimal;

          private PriceData(
              String currency,
              Map<String, Object> extraParams,
              String product,
              TaxBehavior taxBehavior,
              Long unitAmount,
              BigDecimal unitAmountDecimal) {
            this.currency = currency;
            this.extraParams = extraParams;
            this.product = product;
            this.taxBehavior = taxBehavior;
            this.unitAmount = unitAmount;
            this.unitAmountDecimal = unitAmountDecimal;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private String currency;

            private Map<String, Object> extraParams;

            private String product;

            private TaxBehavior taxBehavior;

            private Long unitAmount;

            private BigDecimal unitAmountDecimal;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.PriceData
                build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.PriceData(
                  this.currency,
                  this.extraParams,
                  this.product,
                  this.taxBehavior,
                  this.unitAmount,
                  this.unitAmountDecimal);
            }

            /**
             * <strong>Required.</strong> Three-letter <a
             * href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency code</a>, in
             * lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported
             * currency</a>.
             */
            public Builder setCurrency(String currency) {
              this.currency = currency;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.PriceData#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.PriceData#extraParams}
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
             * <strong>Required.</strong> The ID of the <a
             * href="https://docs.stripe.com/api/products">Product</a> that this <a
             * href="https://docs.stripe.com/api/prices">Price</a> will belong to.
             */
            public Builder setProduct(String product) {
              this.product = product;
              return this;
            }

            /**
             * Only required if a <a
             * href="https://docs.stripe.com/tax/products-prices-tax-codes-tax-behavior#set-default-tax-behavior">default
             * tax behavior</a> was not provided in the Stripe Tax settings. Specifies whether the
             * price is considered inclusive of taxes or exclusive of taxes. One of {@code
             * inclusive}, {@code exclusive}, or {@code unspecified}. Once specified as either
             * {@code inclusive} or {@code exclusive}, it cannot be changed.
             */
            public Builder setTaxBehavior(
                InvoiceCreatePreviewParams.ScheduleDetails.Phase.AddInvoiceItem.PriceData
                        .TaxBehavior
                    taxBehavior) {
              this.taxBehavior = taxBehavior;
              return this;
            }

            /**
             * A positive integer in cents (or local equivalent) (or 0 for a free price)
             * representing how much to charge or a negative integer representing the amount to
             * credit to the customer.
             */
            public Builder setUnitAmount(Long unitAmount) {
              this.unitAmount = unitAmount;
              return this;
            }

            /**
             * Same as {@code unit_amount}, but accepts a decimal value in cents (or local
             * equivalent) with at most 12 decimal places. Only one of {@code unit_amount} and
             * {@code unit_amount_decimal} can be set.
             */
            public Builder setUnitAmountDecimal(BigDecimal unitAmountDecimal) {
              this.unitAmountDecimal = unitAmountDecimal;
              return this;
            }
          }

          public enum TaxBehavior implements ApiRequestParams.EnumParam {
            @SerializedName("exclusive")
            EXCLUSIVE("exclusive"),

            @SerializedName("inclusive")
            INCLUSIVE("inclusive"),

            @SerializedName("unspecified")
            UNSPECIFIED("unspecified");

            @Getter(onMethod_ = {@Override})
            private final String value;

            TaxBehavior(String value) {
              this.value = value;
            }
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class AutomaticTax {
        /**
         * <strong>Required.</strong> Enabled automatic tax calculation which will automatically
         * compute tax rates on all invoices generated by the subscription.
         */
        @SerializedName("enabled")
        Boolean enabled;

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
         * The account that's liable for tax. If set, the business address and tax registrations
         * required to perform the tax calculation are loaded from this account. The tax transaction
         * is returned in the report of the connected account.
         */
        @SerializedName("liability")
        Liability liability;

        private AutomaticTax(
            Boolean enabled, Map<String, Object> extraParams, Liability liability) {
          this.enabled = enabled;
          this.extraParams = extraParams;
          this.liability = liability;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Boolean enabled;

          private Map<String, Object> extraParams;

          private Liability liability;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.ScheduleDetails.Phase.AutomaticTax build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.AutomaticTax(
                this.enabled, this.extraParams, this.liability);
          }

          /**
           * <strong>Required.</strong> Enabled automatic tax calculation which will automatically
           * compute tax rates on all invoices generated by the subscription.
           */
          public Builder setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AutomaticTax#extraParams} for the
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
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AutomaticTax#extraParams} for the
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
           * The account that's liable for tax. If set, the business address and tax registrations
           * required to perform the tax calculation are loaded from this account. The tax
           * transaction is returned in the report of the connected account.
           */
          public Builder setLiability(
              InvoiceCreatePreviewParams.ScheduleDetails.Phase.AutomaticTax.Liability liability) {
            this.liability = liability;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Liability {
          /** The connected account being referenced when {@code type} is {@code account}. */
          @SerializedName("account")
          String account;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> Type of the account referenced in the request. */
          @SerializedName("type")
          Type type;

          private Liability(String account, Map<String, Object> extraParams, Type type) {
            this.account = account;
            this.extraParams = extraParams;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private String account;

            private Map<String, Object> extraParams;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Phase.AutomaticTax.Liability build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.AutomaticTax.Liability(
                  this.account, this.extraParams, this.type);
            }

            /** The connected account being referenced when {@code type} is {@code account}. */
            public Builder setAccount(String account) {
              this.account = account;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AutomaticTax.Liability#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.AutomaticTax.Liability#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> Type of the account referenced in the request. */
            public Builder setType(
                InvoiceCreatePreviewParams.ScheduleDetails.Phase.AutomaticTax.Liability.Type type) {
              this.type = type;
              return this;
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("account")
            ACCOUNT("account"),

            @SerializedName("application")
            APPLICATION("application"),

            @SerializedName("self")
            SELF("self");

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
      public static class BillingThresholds {
        /** Monetary threshold that triggers the subscription to advance to a new billing period. */
        @SerializedName("amount_gte")
        Long amountGte;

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
         * Indicates if the {@code billing_cycle_anchor} should be reset when a threshold is
         * reached. If true, {@code billing_cycle_anchor} will be updated to the date/time the
         * threshold was last reached; otherwise, the value will remain unchanged.
         */
        @SerializedName("reset_billing_cycle_anchor")
        Boolean resetBillingCycleAnchor;

        private BillingThresholds(
            Long amountGte, Map<String, Object> extraParams, Boolean resetBillingCycleAnchor) {
          this.amountGte = amountGte;
          this.extraParams = extraParams;
          this.resetBillingCycleAnchor = resetBillingCycleAnchor;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Long amountGte;

          private Map<String, Object> extraParams;

          private Boolean resetBillingCycleAnchor;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.ScheduleDetails.Phase.BillingThresholds build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.BillingThresholds(
                this.amountGte, this.extraParams, this.resetBillingCycleAnchor);
          }

          /**
           * Monetary threshold that triggers the subscription to advance to a new billing period.
           */
          public Builder setAmountGte(Long amountGte) {
            this.amountGte = amountGte;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.BillingThresholds#extraParams} for the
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
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.BillingThresholds#extraParams} for the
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
           * Indicates if the {@code billing_cycle_anchor} should be reset when a threshold is
           * reached. If true, {@code billing_cycle_anchor} will be updated to the date/time the
           * threshold was last reached; otherwise, the value will remain unchanged.
           */
          public Builder setResetBillingCycleAnchor(Boolean resetBillingCycleAnchor) {
            this.resetBillingCycleAnchor = resetBillingCycleAnchor;
            return this;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Discount {
        /** ID of the coupon to create a new discount for. */
        @SerializedName("coupon")
        String coupon;

        /** ID of an existing discount on the object (or one of its ancestors) to reuse. */
        @SerializedName("discount")
        String discount;

        /** Details to determine how long the discount should be applied for. */
        @SerializedName("discount_end")
        DiscountEnd discountEnd;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** ID of the promotion code to create a new discount for. */
        @SerializedName("promotion_code")
        String promotionCode;

        /** Settings for discount application including service period anchoring. */
        @SerializedName("settings")
        Settings settings;

        private Discount(
            String coupon,
            String discount,
            DiscountEnd discountEnd,
            Map<String, Object> extraParams,
            String promotionCode,
            Settings settings) {
          this.coupon = coupon;
          this.discount = discount;
          this.discountEnd = discountEnd;
          this.extraParams = extraParams;
          this.promotionCode = promotionCode;
          this.settings = settings;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private String coupon;

          private String discount;

          private DiscountEnd discountEnd;

          private Map<String, Object> extraParams;

          private String promotionCode;

          private Settings settings;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount(
                this.coupon,
                this.discount,
                this.discountEnd,
                this.extraParams,
                this.promotionCode,
                this.settings);
          }

          /** ID of the coupon to create a new discount for. */
          public Builder setCoupon(String coupon) {
            this.coupon = coupon;
            return this;
          }

          /** ID of an existing discount on the object (or one of its ancestors) to reuse. */
          public Builder setDiscount(String discount) {
            this.discount = discount;
            return this;
          }

          /** Details to determine how long the discount should be applied for. */
          public Builder setDiscountEnd(
              InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.DiscountEnd discountEnd) {
            this.discountEnd = discountEnd;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount#extraParams}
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
           * map. See {@link InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount#extraParams}
           * for the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** ID of the promotion code to create a new discount for. */
          public Builder setPromotionCode(String promotionCode) {
            this.promotionCode = promotionCode;
            return this;
          }

          /** Settings for discount application including service period anchoring. */
          public Builder setSettings(
              InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.Settings settings) {
            this.settings = settings;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class DiscountEnd {
          /** Time span for the redeemed discount. */
          @SerializedName("duration")
          Duration duration;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** A precise Unix timestamp for the discount to end. Must be in the future. */
          @SerializedName("timestamp")
          Long timestamp;

          /**
           * <strong>Required.</strong> The type of calculation made to determine when the discount
           * ends.
           */
          @SerializedName("type")
          Type type;

          private DiscountEnd(
              Duration duration, Map<String, Object> extraParams, Long timestamp, Type type) {
            this.duration = duration;
            this.extraParams = extraParams;
            this.timestamp = timestamp;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Duration duration;

            private Map<String, Object> extraParams;

            private Long timestamp;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.DiscountEnd build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.DiscountEnd(
                  this.duration, this.extraParams, this.timestamp, this.type);
            }

            /** Time span for the redeemed discount. */
            public Builder setDuration(
                InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.DiscountEnd.Duration
                    duration) {
              this.duration = duration;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.DiscountEnd#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.DiscountEnd#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** A precise Unix timestamp for the discount to end. Must be in the future. */
            public Builder setTimestamp(Long timestamp) {
              this.timestamp = timestamp;
              return this;
            }

            /**
             * <strong>Required.</strong> The type of calculation made to determine when the
             * discount ends.
             */
            public Builder setType(
                InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.DiscountEnd.Type type) {
              this.type = type;
              return this;
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class Duration {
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
             * <strong>Required.</strong> Specifies a type of interval unit. Either {@code day},
             * {@code week}, {@code month} or {@code year}.
             */
            @SerializedName("interval")
            Interval interval;

            /**
             * <strong>Required.</strong> The number of intervals, as an whole number greater than
             * 0. Stripe multiplies this by the interval type to get the overall duration.
             */
            @SerializedName("interval_count")
            Long intervalCount;

            private Duration(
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
              public InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.DiscountEnd.Duration
                  build() {
                return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.DiscountEnd
                    .Duration(this.extraParams, this.interval, this.intervalCount);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.DiscountEnd.Duration#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.DiscountEnd.Duration#extraParams}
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
               * <strong>Required.</strong> Specifies a type of interval unit. Either {@code day},
               * {@code week}, {@code month} or {@code year}.
               */
              public Builder setInterval(
                  InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.DiscountEnd.Duration
                          .Interval
                      interval) {
                this.interval = interval;
                return this;
              }

              /**
               * <strong>Required.</strong> The number of intervals, as an whole number greater than
               * 0. Stripe multiplies this by the interval type to get the overall duration.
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

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("duration")
            DURATION("duration"),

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
        public static class Settings {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** Configures service period cycle anchoring. */
          @SerializedName("service_period_anchor_config")
          ServicePeriodAnchorConfig servicePeriodAnchorConfig;

          /**
           * The start date of the discount's service period when applying a coupon or promotion
           * code with a service period duration. Defaults to {@code phase_start} if omitted.
           */
          @SerializedName("start_date")
          StartDate startDate;

          private Settings(
              Map<String, Object> extraParams,
              ServicePeriodAnchorConfig servicePeriodAnchorConfig,
              StartDate startDate) {
            this.extraParams = extraParams;
            this.servicePeriodAnchorConfig = servicePeriodAnchorConfig;
            this.startDate = startDate;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private ServicePeriodAnchorConfig servicePeriodAnchorConfig;

            private StartDate startDate;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.Settings build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.Settings(
                  this.extraParams, this.servicePeriodAnchorConfig, this.startDate);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.Settings#extraParams} for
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.Settings#extraParams} for
             * the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** Configures service period cycle anchoring. */
            public Builder setServicePeriodAnchorConfig(
                InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.Settings
                        .ServicePeriodAnchorConfig
                    servicePeriodAnchorConfig) {
              this.servicePeriodAnchorConfig = servicePeriodAnchorConfig;
              return this;
            }

            /**
             * The start date of the discount's service period when applying a coupon or promotion
             * code with a service period duration. Defaults to {@code phase_start} if omitted.
             */
            public Builder setStartDate(
                InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.Settings.StartDate
                    startDate) {
              this.startDate = startDate;
              return this;
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class ServicePeriodAnchorConfig {
            /**
             * Anchor the service period to a custom date. Type must be {@code custom} to specify.
             */
            @SerializedName("custom")
            Custom custom;

            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /** The type of service period anchor config. Defaults to {@code inherit} if omitted. */
            @SerializedName("type")
            Type type;

            private ServicePeriodAnchorConfig(
                Custom custom, Map<String, Object> extraParams, Type type) {
              this.custom = custom;
              this.extraParams = extraParams;
              this.type = type;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private Custom custom;

              private Map<String, Object> extraParams;

              private Type type;

              /** Finalize and obtain parameter instance from this builder. */
              public InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.Settings
                      .ServicePeriodAnchorConfig
                  build() {
                return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.Settings
                    .ServicePeriodAnchorConfig(this.custom, this.extraParams, this.type);
              }

              /**
               * Anchor the service period to a custom date. Type must be {@code custom} to specify.
               */
              public Builder setCustom(
                  InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.Settings
                          .ServicePeriodAnchorConfig.Custom
                      custom) {
                this.custom = custom;
                return this;
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.Settings.ServicePeriodAnchorConfig#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.Settings.ServicePeriodAnchorConfig#extraParams}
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
               * The type of service period anchor config. Defaults to {@code inherit} if omitted.
               */
              public Builder setType(
                  InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.Settings
                          .ServicePeriodAnchorConfig.Type
                      type) {
                this.type = type;
                return this;
              }
            }

            @Getter
            @EqualsAndHashCode(callSuper = false)
            public static class Custom {
              /**
               * <strong>Required.</strong> The day of the month the anchor should be. Ranges from 1
               * to 31.
               */
              @SerializedName("day_of_month")
              Long dayOfMonth;

              /**
               * Map of extra parameters for custom features not available in this client library.
               * The content in this map is not serialized under this field's
               * {@code @SerializedName} value. Instead, each key/value pair is serialized as if the
               * key is a root-level field (serialized) name in this param object. Effectively, this
               * map is flattened to its parent instance.
               */
              @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
              Map<String, Object> extraParams;

              /** The hour of the day the anchor should be. Ranges from 0 to 23. */
              @SerializedName("hour")
              Long hour;

              /** The minute of the hour the anchor should be. Ranges from 0 to 59. */
              @SerializedName("minute")
              Long minute;

              /** The month to start full cycle periods. Ranges from 1 to 12. */
              @SerializedName("month")
              Long month;

              /** The second of the minute the anchor should be. Ranges from 0 to 59. */
              @SerializedName("second")
              Long second;

              private Custom(
                  Long dayOfMonth,
                  Map<String, Object> extraParams,
                  Long hour,
                  Long minute,
                  Long month,
                  Long second) {
                this.dayOfMonth = dayOfMonth;
                this.extraParams = extraParams;
                this.hour = hour;
                this.minute = minute;
                this.month = month;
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

                private Long month;

                private Long second;

                /** Finalize and obtain parameter instance from this builder. */
                public InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.Settings
                        .ServicePeriodAnchorConfig.Custom
                    build() {
                  return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.Settings
                      .ServicePeriodAnchorConfig.Custom(
                      this.dayOfMonth,
                      this.extraParams,
                      this.hour,
                      this.minute,
                      this.month,
                      this.second);
                }

                /**
                 * <strong>Required.</strong> The day of the month the anchor should be. Ranges from
                 * 1 to 31.
                 */
                public Builder setDayOfMonth(Long dayOfMonth) {
                  this.dayOfMonth = dayOfMonth;
                  return this;
                }

                /**
                 * Add a key/value pair to `extraParams` map. A map is initialized for the first
                 * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                 * original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.Settings.ServicePeriodAnchorConfig.Custom#extraParams}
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
                 * Add all map key/value pairs to `extraParams` map. A map is initialized for the
                 * first `put/putAll` call, and subsequent calls add additional key/value pairs to
                 * the original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Discount.Settings.ServicePeriodAnchorConfig.Custom#extraParams}
                 * for the field documentation.
                 */
                public Builder putAllExtraParam(Map<String, Object> map) {
                  if (this.extraParams == null) {
                    this.extraParams = new HashMap<>();
                  }
                  this.extraParams.putAll(map);
                  return this;
                }

                /** The hour of the day the anchor should be. Ranges from 0 to 23. */
                public Builder setHour(Long hour) {
                  this.hour = hour;
                  return this;
                }

                /** The minute of the hour the anchor should be. Ranges from 0 to 59. */
                public Builder setMinute(Long minute) {
                  this.minute = minute;
                  return this;
                }

                /** The month to start full cycle periods. Ranges from 1 to 12. */
                public Builder setMonth(Long month) {
                  this.month = month;
                  return this;
                }

                /** The second of the minute the anchor should be. Ranges from 0 to 59. */
                public Builder setSecond(Long second) {
                  this.second = second;
                  return this;
                }
              }
            }

            public enum Type implements ApiRequestParams.EnumParam {
              @SerializedName("custom")
              CUSTOM("custom"),

              @SerializedName("inherit")
              INHERIT("inherit");

              @Getter(onMethod_ = {@Override})
              private final String value;

              Type(String value) {
                this.value = value;
              }
            }
          }

          public enum StartDate implements ApiRequestParams.EnumParam {
            @SerializedName("current_period_end")
            CURRENT_PERIOD_END("current_period_end"),

            @SerializedName("current_period_start")
            CURRENT_PERIOD_START("current_period_start"),

            @SerializedName("phase_start")
            PHASE_START("phase_start");

            @Getter(onMethod_ = {@Override})
            private final String value;

            StartDate(String value) {
              this.value = value;
            }
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Duration {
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
         * <strong>Required.</strong> Specifies phase duration. Either {@code day}, {@code week},
         * {@code month} or {@code year}.
         */
        @SerializedName("interval")
        Interval interval;

        /** The multiplier applied to the interval. */
        @SerializedName("interval_count")
        Long intervalCount;

        private Duration(Map<String, Object> extraParams, Interval interval, Long intervalCount) {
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
          public InvoiceCreatePreviewParams.ScheduleDetails.Phase.Duration build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.Duration(
                this.extraParams, this.interval, this.intervalCount);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link InvoiceCreatePreviewParams.ScheduleDetails.Phase.Duration#extraParams}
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
           * map. See {@link InvoiceCreatePreviewParams.ScheduleDetails.Phase.Duration#extraParams}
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
           * <strong>Required.</strong> Specifies phase duration. Either {@code day}, {@code week},
           * {@code month} or {@code year}.
           */
          public Builder setInterval(
              InvoiceCreatePreviewParams.ScheduleDetails.Phase.Duration.Interval interval) {
            this.interval = interval;
            return this;
          }

          /** The multiplier applied to the interval. */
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
      public static class InvoiceSettings {
        /**
         * The account tax IDs associated with this phase of the subscription schedule. Will be set
         * on invoices generated by this phase of the subscription schedule.
         */
        @SerializedName("account_tax_ids")
        Object accountTaxIds;

        /**
         * Number of days within which a customer must pay invoices generated by this subscription
         * schedule. This value will be {@code null} for subscription schedules where {@code
         * collection_method=charge_automatically}.
         */
        @SerializedName("days_until_due")
        Long daysUntilDue;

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
         * The connected account that issues the invoice. The invoice is presented with the branding
         * and support information of the specified account.
         */
        @SerializedName("issuer")
        Issuer issuer;

        private InvoiceSettings(
            Object accountTaxIds,
            Long daysUntilDue,
            Map<String, Object> extraParams,
            Issuer issuer) {
          this.accountTaxIds = accountTaxIds;
          this.daysUntilDue = daysUntilDue;
          this.extraParams = extraParams;
          this.issuer = issuer;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Object accountTaxIds;

          private Long daysUntilDue;

          private Map<String, Object> extraParams;

          private Issuer issuer;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.ScheduleDetails.Phase.InvoiceSettings build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.InvoiceSettings(
                this.accountTaxIds, this.daysUntilDue, this.extraParams, this.issuer);
          }

          /**
           * Add an element to `accountTaxIds` list. A list is initialized for the first
           * `add/addAll` call, and subsequent calls adds additional elements to the original list.
           * See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.InvoiceSettings#accountTaxIds} for the
           * field documentation.
           */
          @SuppressWarnings("unchecked")
          public Builder addAccountTaxId(String element) {
            if (this.accountTaxIds == null || this.accountTaxIds instanceof EmptyParam) {
              this.accountTaxIds = new ArrayList<String>();
            }
            ((List<String>) this.accountTaxIds).add(element);
            return this;
          }

          /**
           * Add all elements to `accountTaxIds` list. A list is initialized for the first
           * `add/addAll` call, and subsequent calls adds additional elements to the original list.
           * See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.InvoiceSettings#accountTaxIds} for the
           * field documentation.
           */
          @SuppressWarnings("unchecked")
          public Builder addAllAccountTaxId(List<String> elements) {
            if (this.accountTaxIds == null || this.accountTaxIds instanceof EmptyParam) {
              this.accountTaxIds = new ArrayList<String>();
            }
            ((List<String>) this.accountTaxIds).addAll(elements);
            return this;
          }

          /**
           * The account tax IDs associated with this phase of the subscription schedule. Will be
           * set on invoices generated by this phase of the subscription schedule.
           */
          public Builder setAccountTaxIds(EmptyParam accountTaxIds) {
            this.accountTaxIds = accountTaxIds;
            return this;
          }

          /**
           * The account tax IDs associated with this phase of the subscription schedule. Will be
           * set on invoices generated by this phase of the subscription schedule.
           */
          public Builder setAccountTaxIds(List<String> accountTaxIds) {
            this.accountTaxIds = accountTaxIds;
            return this;
          }

          /**
           * Number of days within which a customer must pay invoices generated by this subscription
           * schedule. This value will be {@code null} for subscription schedules where {@code
           * collection_method=charge_automatically}.
           */
          public Builder setDaysUntilDue(Long daysUntilDue) {
            this.daysUntilDue = daysUntilDue;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.InvoiceSettings#extraParams} for the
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
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.InvoiceSettings#extraParams} for the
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
           * The connected account that issues the invoice. The invoice is presented with the
           * branding and support information of the specified account.
           */
          public Builder setIssuer(
              InvoiceCreatePreviewParams.ScheduleDetails.Phase.InvoiceSettings.Issuer issuer) {
            this.issuer = issuer;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Issuer {
          /** The connected account being referenced when {@code type} is {@code account}. */
          @SerializedName("account")
          String account;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> Type of the account referenced in the request. */
          @SerializedName("type")
          Type type;

          private Issuer(String account, Map<String, Object> extraParams, Type type) {
            this.account = account;
            this.extraParams = extraParams;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private String account;

            private Map<String, Object> extraParams;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Phase.InvoiceSettings.Issuer build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.InvoiceSettings.Issuer(
                  this.account, this.extraParams, this.type);
            }

            /** The connected account being referenced when {@code type} is {@code account}. */
            public Builder setAccount(String account) {
              this.account = account;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.InvoiceSettings.Issuer#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.InvoiceSettings.Issuer#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> Type of the account referenced in the request. */
            public Builder setType(
                InvoiceCreatePreviewParams.ScheduleDetails.Phase.InvoiceSettings.Issuer.Type type) {
              this.type = type;
              return this;
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("account")
            ACCOUNT("account"),

            @SerializedName("application")
            APPLICATION("application"),

            @SerializedName("self")
            SELF("self");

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
      public static class Item {
        /**
         * Define thresholds at which an invoice will be sent, and the subscription advanced to a
         * new billing period. Pass an empty string to remove previously-defined thresholds.
         */
        @SerializedName("billing_thresholds")
        Object billingThresholds;

        /** The coupons to redeem into discounts for the subscription item. */
        @SerializedName("discounts")
        Object discounts;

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
         * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can
         * attach to a configuration item. Metadata on a configuration item will update the
         * underlying subscription item's {@code metadata} when the phase is entered, adding new
         * keys and replacing existing keys. Individual keys in the subscription item's {@code
         * metadata} can be unset by posting an empty value to them in the configuration item's
         * {@code metadata}. To unset all keys in the subscription item's {@code metadata}, update
         * the subscription item directly or unset every key individually from the configuration
         * item's {@code metadata}.
         */
        @SerializedName("metadata")
        Map<String, String> metadata;

        /**
         * The plan ID to subscribe to. You may specify the same ID in {@code plan} and {@code
         * price}.
         */
        @SerializedName("plan")
        String plan;

        /** The ID of the price object. */
        @SerializedName("price")
        String price;

        /**
         * Data used to generate a new <a href="https://docs.stripe.com/api/prices">Price</a> object
         * inline.
         */
        @SerializedName("price_data")
        PriceData priceData;

        /**
         * Quantity for the given price. Can be set only if the price's {@code usage_type} is {@code
         * licensed} and not {@code metered}.
         */
        @SerializedName("quantity")
        Long quantity;

        /**
         * A list of <a href="https://docs.stripe.com/api/tax_rates">Tax Rate</a> ids. These Tax
         * Rates will override the <a
         * href="https://docs.stripe.com/api/subscriptions/create#create_subscription-default_tax_rates">{@code
         * default_tax_rates}</a> on the Subscription. When updating, pass an empty string to remove
         * previously-defined tax rates.
         */
        @SerializedName("tax_rates")
        Object taxRates;

        /** Options that configure the trial on the subscription item. */
        @SerializedName("trial")
        Trial trial;

        /** The ID of the trial offer to apply to the configuration item. */
        @SerializedName("trial_offer")
        String trialOffer;

        private Item(
            Object billingThresholds,
            Object discounts,
            Map<String, Object> extraParams,
            Map<String, String> metadata,
            String plan,
            String price,
            PriceData priceData,
            Long quantity,
            Object taxRates,
            Trial trial,
            String trialOffer) {
          this.billingThresholds = billingThresholds;
          this.discounts = discounts;
          this.extraParams = extraParams;
          this.metadata = metadata;
          this.plan = plan;
          this.price = price;
          this.priceData = priceData;
          this.quantity = quantity;
          this.taxRates = taxRates;
          this.trial = trial;
          this.trialOffer = trialOffer;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Object billingThresholds;

          private Object discounts;

          private Map<String, Object> extraParams;

          private Map<String, String> metadata;

          private String plan;

          private String price;

          private PriceData priceData;

          private Long quantity;

          private Object taxRates;

          private Trial trial;

          private String trialOffer;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item(
                this.billingThresholds,
                this.discounts,
                this.extraParams,
                this.metadata,
                this.plan,
                this.price,
                this.priceData,
                this.quantity,
                this.taxRates,
                this.trial,
                this.trialOffer);
          }

          /**
           * Define thresholds at which an invoice will be sent, and the subscription advanced to a
           * new billing period. Pass an empty string to remove previously-defined thresholds.
           */
          public Builder setBillingThresholds(
              InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.BillingThresholds
                  billingThresholds) {
            this.billingThresholds = billingThresholds;
            return this;
          }

          /**
           * Define thresholds at which an invoice will be sent, and the subscription advanced to a
           * new billing period. Pass an empty string to remove previously-defined thresholds.
           */
          public Builder setBillingThresholds(EmptyParam billingThresholds) {
            this.billingThresholds = billingThresholds;
            return this;
          }

          /**
           * Add an element to `discounts` list. A list is initialized for the first `add/addAll`
           * call, and subsequent calls adds additional elements to the original list. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item#discounts} for the field
           * documentation.
           */
          @SuppressWarnings("unchecked")
          public Builder addDiscount(
              InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount element) {
            if (this.discounts == null || this.discounts instanceof EmptyParam) {
              this.discounts =
                  new ArrayList<InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount>();
            }
            ((List<InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount>) this.discounts)
                .add(element);
            return this;
          }

          /**
           * Add all elements to `discounts` list. A list is initialized for the first `add/addAll`
           * call, and subsequent calls adds additional elements to the original list. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item#discounts} for the field
           * documentation.
           */
          @SuppressWarnings("unchecked")
          public Builder addAllDiscount(
              List<InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount> elements) {
            if (this.discounts == null || this.discounts instanceof EmptyParam) {
              this.discounts =
                  new ArrayList<InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount>();
            }
            ((List<InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount>) this.discounts)
                .addAll(elements);
            return this;
          }

          /** The coupons to redeem into discounts for the subscription item. */
          public Builder setDiscounts(EmptyParam discounts) {
            this.discounts = discounts;
            return this;
          }

          /** The coupons to redeem into discounts for the subscription item. */
          public Builder setDiscounts(
              List<InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount> discounts) {
            this.discounts = discounts;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item#extraParams} for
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
           * map. See {@link InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item#extraParams} for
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
           * Add a key/value pair to `metadata` map. A map is initialized for the first `put/putAll`
           * call, and subsequent calls add additional key/value pairs to the original map. See
           * {@link InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item#metadata} for the field
           * documentation.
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
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item#metadata} for the
           * field documentation.
           */
          public Builder putAllMetadata(Map<String, String> map) {
            if (this.metadata == null) {
              this.metadata = new HashMap<>();
            }
            this.metadata.putAll(map);
            return this;
          }

          /**
           * The plan ID to subscribe to. You may specify the same ID in {@code plan} and {@code
           * price}.
           */
          public Builder setPlan(String plan) {
            this.plan = plan;
            return this;
          }

          /** The ID of the price object. */
          public Builder setPrice(String price) {
            this.price = price;
            return this;
          }

          /**
           * Data used to generate a new <a href="https://docs.stripe.com/api/prices">Price</a>
           * object inline.
           */
          public Builder setPriceData(
              InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.PriceData priceData) {
            this.priceData = priceData;
            return this;
          }

          /**
           * Quantity for the given price. Can be set only if the price's {@code usage_type} is
           * {@code licensed} and not {@code metered}.
           */
          public Builder setQuantity(Long quantity) {
            this.quantity = quantity;
            return this;
          }

          /**
           * Add an element to `taxRates` list. A list is initialized for the first `add/addAll`
           * call, and subsequent calls adds additional elements to the original list. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item#taxRates} for the field
           * documentation.
           */
          @SuppressWarnings("unchecked")
          public Builder addTaxRate(String element) {
            if (this.taxRates == null || this.taxRates instanceof EmptyParam) {
              this.taxRates = new ArrayList<String>();
            }
            ((List<String>) this.taxRates).add(element);
            return this;
          }

          /**
           * Add all elements to `taxRates` list. A list is initialized for the first `add/addAll`
           * call, and subsequent calls adds additional elements to the original list. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item#taxRates} for the field
           * documentation.
           */
          @SuppressWarnings("unchecked")
          public Builder addAllTaxRate(List<String> elements) {
            if (this.taxRates == null || this.taxRates instanceof EmptyParam) {
              this.taxRates = new ArrayList<String>();
            }
            ((List<String>) this.taxRates).addAll(elements);
            return this;
          }

          /**
           * A list of <a href="https://docs.stripe.com/api/tax_rates">Tax Rate</a> ids. These Tax
           * Rates will override the <a
           * href="https://docs.stripe.com/api/subscriptions/create#create_subscription-default_tax_rates">{@code
           * default_tax_rates}</a> on the Subscription. When updating, pass an empty string to
           * remove previously-defined tax rates.
           */
          public Builder setTaxRates(EmptyParam taxRates) {
            this.taxRates = taxRates;
            return this;
          }

          /**
           * A list of <a href="https://docs.stripe.com/api/tax_rates">Tax Rate</a> ids. These Tax
           * Rates will override the <a
           * href="https://docs.stripe.com/api/subscriptions/create#create_subscription-default_tax_rates">{@code
           * default_tax_rates}</a> on the Subscription. When updating, pass an empty string to
           * remove previously-defined tax rates.
           */
          public Builder setTaxRates(List<String> taxRates) {
            this.taxRates = taxRates;
            return this;
          }

          /** Options that configure the trial on the subscription item. */
          public Builder setTrial(
              InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Trial trial) {
            this.trial = trial;
            return this;
          }

          /** The ID of the trial offer to apply to the configuration item. */
          public Builder setTrialOffer(String trialOffer) {
            this.trialOffer = trialOffer;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class BillingThresholds {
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
           * <strong>Required.</strong> Number of units that meets the billing threshold to advance
           * the subscription to a new billing period (e.g., it takes 10 $5 units to meet a $50 <a
           * href="https://docs.stripe.com/api/subscriptions/update#update_subscription-billing_thresholds-amount_gte">monetary
           * threshold</a>)
           */
          @SerializedName("usage_gte")
          Long usageGte;

          private BillingThresholds(Map<String, Object> extraParams, Long usageGte) {
            this.extraParams = extraParams;
            this.usageGte = usageGte;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Long usageGte;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.BillingThresholds build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.BillingThresholds(
                  this.extraParams, this.usageGte);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.BillingThresholds#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.BillingThresholds#extraParams}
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
             * <strong>Required.</strong> Number of units that meets the billing threshold to
             * advance the subscription to a new billing period (e.g., it takes 10 $5 units to meet
             * a $50 <a
             * href="https://docs.stripe.com/api/subscriptions/update#update_subscription-billing_thresholds-amount_gte">monetary
             * threshold</a>)
             */
            public Builder setUsageGte(Long usageGte) {
              this.usageGte = usageGte;
              return this;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Discount {
          /** ID of the coupon to create a new discount for. */
          @SerializedName("coupon")
          String coupon;

          /** ID of an existing discount on the object (or one of its ancestors) to reuse. */
          @SerializedName("discount")
          String discount;

          /** Details to determine how long the discount should be applied for. */
          @SerializedName("discount_end")
          DiscountEnd discountEnd;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** ID of the promotion code to create a new discount for. */
          @SerializedName("promotion_code")
          String promotionCode;

          /** Settings for discount application including service period anchoring. */
          @SerializedName("settings")
          Settings settings;

          private Discount(
              String coupon,
              String discount,
              DiscountEnd discountEnd,
              Map<String, Object> extraParams,
              String promotionCode,
              Settings settings) {
            this.coupon = coupon;
            this.discount = discount;
            this.discountEnd = discountEnd;
            this.extraParams = extraParams;
            this.promotionCode = promotionCode;
            this.settings = settings;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private String coupon;

            private String discount;

            private DiscountEnd discountEnd;

            private Map<String, Object> extraParams;

            private String promotionCode;

            private Settings settings;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount(
                  this.coupon,
                  this.discount,
                  this.discountEnd,
                  this.extraParams,
                  this.promotionCode,
                  this.settings);
            }

            /** ID of the coupon to create a new discount for. */
            public Builder setCoupon(String coupon) {
              this.coupon = coupon;
              return this;
            }

            /** ID of an existing discount on the object (or one of its ancestors) to reuse. */
            public Builder setDiscount(String discount) {
              this.discount = discount;
              return this;
            }

            /** Details to determine how long the discount should be applied for. */
            public Builder setDiscountEnd(
                InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.DiscountEnd
                    discountEnd) {
              this.discountEnd = discountEnd;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount#extraParams} for the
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
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount#extraParams} for the
             * field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** ID of the promotion code to create a new discount for. */
            public Builder setPromotionCode(String promotionCode) {
              this.promotionCode = promotionCode;
              return this;
            }

            /** Settings for discount application including service period anchoring. */
            public Builder setSettings(
                InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.Settings settings) {
              this.settings = settings;
              return this;
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class DiscountEnd {
            /** Time span for the redeemed discount. */
            @SerializedName("duration")
            Duration duration;

            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /** A precise Unix timestamp for the discount to end. Must be in the future. */
            @SerializedName("timestamp")
            Long timestamp;

            /**
             * <strong>Required.</strong> The type of calculation made to determine when the
             * discount ends.
             */
            @SerializedName("type")
            Type type;

            private DiscountEnd(
                Duration duration, Map<String, Object> extraParams, Long timestamp, Type type) {
              this.duration = duration;
              this.extraParams = extraParams;
              this.timestamp = timestamp;
              this.type = type;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private Duration duration;

              private Map<String, Object> extraParams;

              private Long timestamp;

              private Type type;

              /** Finalize and obtain parameter instance from this builder. */
              public InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.DiscountEnd
                  build() {
                return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount
                    .DiscountEnd(this.duration, this.extraParams, this.timestamp, this.type);
              }

              /** Time span for the redeemed discount. */
              public Builder setDuration(
                  InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.DiscountEnd
                          .Duration
                      duration) {
                this.duration = duration;
                return this;
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.DiscountEnd#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.DiscountEnd#extraParams}
               * for the field documentation.
               */
              public Builder putAllExtraParam(Map<String, Object> map) {
                if (this.extraParams == null) {
                  this.extraParams = new HashMap<>();
                }
                this.extraParams.putAll(map);
                return this;
              }

              /** A precise Unix timestamp for the discount to end. Must be in the future. */
              public Builder setTimestamp(Long timestamp) {
                this.timestamp = timestamp;
                return this;
              }

              /**
               * <strong>Required.</strong> The type of calculation made to determine when the
               * discount ends.
               */
              public Builder setType(
                  InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.DiscountEnd.Type
                      type) {
                this.type = type;
                return this;
              }
            }

            @Getter
            @EqualsAndHashCode(callSuper = false)
            public static class Duration {
              /**
               * Map of extra parameters for custom features not available in this client library.
               * The content in this map is not serialized under this field's
               * {@code @SerializedName} value. Instead, each key/value pair is serialized as if the
               * key is a root-level field (serialized) name in this param object. Effectively, this
               * map is flattened to its parent instance.
               */
              @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
              Map<String, Object> extraParams;

              /**
               * <strong>Required.</strong> Specifies a type of interval unit. Either {@code day},
               * {@code week}, {@code month} or {@code year}.
               */
              @SerializedName("interval")
              Interval interval;

              /**
               * <strong>Required.</strong> The number of intervals, as an whole number greater than
               * 0. Stripe multiplies this by the interval type to get the overall duration.
               */
              @SerializedName("interval_count")
              Long intervalCount;

              private Duration(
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
                public InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.DiscountEnd
                        .Duration
                    build() {
                  return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount
                      .DiscountEnd.Duration(this.extraParams, this.interval, this.intervalCount);
                }

                /**
                 * Add a key/value pair to `extraParams` map. A map is initialized for the first
                 * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                 * original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.DiscountEnd.Duration#extraParams}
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
                 * Add all map key/value pairs to `extraParams` map. A map is initialized for the
                 * first `put/putAll` call, and subsequent calls add additional key/value pairs to
                 * the original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.DiscountEnd.Duration#extraParams}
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
                 * <strong>Required.</strong> Specifies a type of interval unit. Either {@code day},
                 * {@code week}, {@code month} or {@code year}.
                 */
                public Builder setInterval(
                    InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.DiscountEnd
                            .Duration.Interval
                        interval) {
                  this.interval = interval;
                  return this;
                }

                /**
                 * <strong>Required.</strong> The number of intervals, as an whole number greater
                 * than 0. Stripe multiplies this by the interval type to get the overall duration.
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

            public enum Type implements ApiRequestParams.EnumParam {
              @SerializedName("duration")
              DURATION("duration"),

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
          public static class Settings {
            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /** Configures service period cycle anchoring. */
            @SerializedName("service_period_anchor_config")
            ServicePeriodAnchorConfig servicePeriodAnchorConfig;

            /**
             * The start date of the discount's service period when applying a coupon or promotion
             * code with a service period duration. Defaults to {@code phase_start} if omitted.
             */
            @SerializedName("start_date")
            StartDate startDate;

            private Settings(
                Map<String, Object> extraParams,
                ServicePeriodAnchorConfig servicePeriodAnchorConfig,
                StartDate startDate) {
              this.extraParams = extraParams;
              this.servicePeriodAnchorConfig = servicePeriodAnchorConfig;
              this.startDate = startDate;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private Map<String, Object> extraParams;

              private ServicePeriodAnchorConfig servicePeriodAnchorConfig;

              private StartDate startDate;

              /** Finalize and obtain parameter instance from this builder. */
              public InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.Settings
                  build() {
                return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.Settings(
                    this.extraParams, this.servicePeriodAnchorConfig, this.startDate);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.Settings#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.Settings#extraParams}
               * for the field documentation.
               */
              public Builder putAllExtraParam(Map<String, Object> map) {
                if (this.extraParams == null) {
                  this.extraParams = new HashMap<>();
                }
                this.extraParams.putAll(map);
                return this;
              }

              /** Configures service period cycle anchoring. */
              public Builder setServicePeriodAnchorConfig(
                  InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.Settings
                          .ServicePeriodAnchorConfig
                      servicePeriodAnchorConfig) {
                this.servicePeriodAnchorConfig = servicePeriodAnchorConfig;
                return this;
              }

              /**
               * The start date of the discount's service period when applying a coupon or promotion
               * code with a service period duration. Defaults to {@code phase_start} if omitted.
               */
              public Builder setStartDate(
                  InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.Settings.StartDate
                      startDate) {
                this.startDate = startDate;
                return this;
              }
            }

            @Getter
            @EqualsAndHashCode(callSuper = false)
            public static class ServicePeriodAnchorConfig {
              /**
               * Anchor the service period to a custom date. Type must be {@code custom} to specify.
               */
              @SerializedName("custom")
              Custom custom;

              /**
               * Map of extra parameters for custom features not available in this client library.
               * The content in this map is not serialized under this field's
               * {@code @SerializedName} value. Instead, each key/value pair is serialized as if the
               * key is a root-level field (serialized) name in this param object. Effectively, this
               * map is flattened to its parent instance.
               */
              @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
              Map<String, Object> extraParams;

              /**
               * The type of service period anchor config. Defaults to {@code inherit} if omitted.
               */
              @SerializedName("type")
              Type type;

              private ServicePeriodAnchorConfig(
                  Custom custom, Map<String, Object> extraParams, Type type) {
                this.custom = custom;
                this.extraParams = extraParams;
                this.type = type;
              }

              public static Builder builder() {
                return new Builder();
              }

              public static class Builder {
                private Custom custom;

                private Map<String, Object> extraParams;

                private Type type;

                /** Finalize and obtain parameter instance from this builder. */
                public InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.Settings
                        .ServicePeriodAnchorConfig
                    build() {
                  return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.Settings
                      .ServicePeriodAnchorConfig(this.custom, this.extraParams, this.type);
                }

                /**
                 * Anchor the service period to a custom date. Type must be {@code custom} to
                 * specify.
                 */
                public Builder setCustom(
                    InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.Settings
                            .ServicePeriodAnchorConfig.Custom
                        custom) {
                  this.custom = custom;
                  return this;
                }

                /**
                 * Add a key/value pair to `extraParams` map. A map is initialized for the first
                 * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                 * original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.Settings.ServicePeriodAnchorConfig#extraParams}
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
                 * Add all map key/value pairs to `extraParams` map. A map is initialized for the
                 * first `put/putAll` call, and subsequent calls add additional key/value pairs to
                 * the original map. See {@link
                 * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.Settings.ServicePeriodAnchorConfig#extraParams}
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
                 * The type of service period anchor config. Defaults to {@code inherit} if omitted.
                 */
                public Builder setType(
                    InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.Settings
                            .ServicePeriodAnchorConfig.Type
                        type) {
                  this.type = type;
                  return this;
                }
              }

              @Getter
              @EqualsAndHashCode(callSuper = false)
              public static class Custom {
                /**
                 * <strong>Required.</strong> The day of the month the anchor should be. Ranges from
                 * 1 to 31.
                 */
                @SerializedName("day_of_month")
                Long dayOfMonth;

                /**
                 * Map of extra parameters for custom features not available in this client library.
                 * The content in this map is not serialized under this field's
                 * {@code @SerializedName} value. Instead, each key/value pair is serialized as if
                 * the key is a root-level field (serialized) name in this param object.
                 * Effectively, this map is flattened to its parent instance.
                 */
                @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
                Map<String, Object> extraParams;

                /** The hour of the day the anchor should be. Ranges from 0 to 23. */
                @SerializedName("hour")
                Long hour;

                /** The minute of the hour the anchor should be. Ranges from 0 to 59. */
                @SerializedName("minute")
                Long minute;

                /** The month to start full cycle periods. Ranges from 1 to 12. */
                @SerializedName("month")
                Long month;

                /** The second of the minute the anchor should be. Ranges from 0 to 59. */
                @SerializedName("second")
                Long second;

                private Custom(
                    Long dayOfMonth,
                    Map<String, Object> extraParams,
                    Long hour,
                    Long minute,
                    Long month,
                    Long second) {
                  this.dayOfMonth = dayOfMonth;
                  this.extraParams = extraParams;
                  this.hour = hour;
                  this.minute = minute;
                  this.month = month;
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

                  private Long month;

                  private Long second;

                  /** Finalize and obtain parameter instance from this builder. */
                  public InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.Settings
                          .ServicePeriodAnchorConfig.Custom
                      build() {
                    return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount
                        .Settings.ServicePeriodAnchorConfig.Custom(
                        this.dayOfMonth,
                        this.extraParams,
                        this.hour,
                        this.minute,
                        this.month,
                        this.second);
                  }

                  /**
                   * <strong>Required.</strong> The day of the month the anchor should be. Ranges
                   * from 1 to 31.
                   */
                  public Builder setDayOfMonth(Long dayOfMonth) {
                    this.dayOfMonth = dayOfMonth;
                    return this;
                  }

                  /**
                   * Add a key/value pair to `extraParams` map. A map is initialized for the first
                   * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                   * original map. See {@link
                   * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.Settings.ServicePeriodAnchorConfig.Custom#extraParams}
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
                   * Add all map key/value pairs to `extraParams` map. A map is initialized for the
                   * first `put/putAll` call, and subsequent calls add additional key/value pairs to
                   * the original map. See {@link
                   * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Discount.Settings.ServicePeriodAnchorConfig.Custom#extraParams}
                   * for the field documentation.
                   */
                  public Builder putAllExtraParam(Map<String, Object> map) {
                    if (this.extraParams == null) {
                      this.extraParams = new HashMap<>();
                    }
                    this.extraParams.putAll(map);
                    return this;
                  }

                  /** The hour of the day the anchor should be. Ranges from 0 to 23. */
                  public Builder setHour(Long hour) {
                    this.hour = hour;
                    return this;
                  }

                  /** The minute of the hour the anchor should be. Ranges from 0 to 59. */
                  public Builder setMinute(Long minute) {
                    this.minute = minute;
                    return this;
                  }

                  /** The month to start full cycle periods. Ranges from 1 to 12. */
                  public Builder setMonth(Long month) {
                    this.month = month;
                    return this;
                  }

                  /** The second of the minute the anchor should be. Ranges from 0 to 59. */
                  public Builder setSecond(Long second) {
                    this.second = second;
                    return this;
                  }
                }
              }

              public enum Type implements ApiRequestParams.EnumParam {
                @SerializedName("custom")
                CUSTOM("custom"),

                @SerializedName("inherit")
                INHERIT("inherit");

                @Getter(onMethod_ = {@Override})
                private final String value;

                Type(String value) {
                  this.value = value;
                }
              }
            }

            public enum StartDate implements ApiRequestParams.EnumParam {
              @SerializedName("current_period_end")
              CURRENT_PERIOD_END("current_period_end"),

              @SerializedName("current_period_start")
              CURRENT_PERIOD_START("current_period_start"),

              @SerializedName("phase_start")
              PHASE_START("phase_start");

              @Getter(onMethod_ = {@Override})
              private final String value;

              StartDate(String value) {
                this.value = value;
              }
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class PriceData {
          /**
           * <strong>Required.</strong> Three-letter <a
           * href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency code</a>, in
           * lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported
           * currency</a>.
           */
          @SerializedName("currency")
          String currency;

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
           * <strong>Required.</strong> The ID of the <a
           * href="https://docs.stripe.com/api/products">Product</a> that this <a
           * href="https://docs.stripe.com/api/prices">Price</a> will belong to.
           */
          @SerializedName("product")
          String product;

          /**
           * <strong>Required.</strong> The recurring components of a price such as {@code interval}
           * and {@code interval_count}.
           */
          @SerializedName("recurring")
          Recurring recurring;

          /**
           * Only required if a <a
           * href="https://docs.stripe.com/tax/products-prices-tax-codes-tax-behavior#set-default-tax-behavior">default
           * tax behavior</a> was not provided in the Stripe Tax settings. Specifies whether the
           * price is considered inclusive of taxes or exclusive of taxes. One of {@code inclusive},
           * {@code exclusive}, or {@code unspecified}. Once specified as either {@code inclusive}
           * or {@code exclusive}, it cannot be changed.
           */
          @SerializedName("tax_behavior")
          TaxBehavior taxBehavior;

          /**
           * A positive integer in cents (or local equivalent) (or 0 for a free price) representing
           * how much to charge.
           */
          @SerializedName("unit_amount")
          Long unitAmount;

          /**
           * Same as {@code unit_amount}, but accepts a decimal value in cents (or local equivalent)
           * with at most 12 decimal places. Only one of {@code unit_amount} and {@code
           * unit_amount_decimal} can be set.
           */
          @SerializedName("unit_amount_decimal")
          BigDecimal unitAmountDecimal;

          private PriceData(
              String currency,
              Map<String, Object> extraParams,
              String product,
              Recurring recurring,
              TaxBehavior taxBehavior,
              Long unitAmount,
              BigDecimal unitAmountDecimal) {
            this.currency = currency;
            this.extraParams = extraParams;
            this.product = product;
            this.recurring = recurring;
            this.taxBehavior = taxBehavior;
            this.unitAmount = unitAmount;
            this.unitAmountDecimal = unitAmountDecimal;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private String currency;

            private Map<String, Object> extraParams;

            private String product;

            private Recurring recurring;

            private TaxBehavior taxBehavior;

            private Long unitAmount;

            private BigDecimal unitAmountDecimal;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.PriceData build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.PriceData(
                  this.currency,
                  this.extraParams,
                  this.product,
                  this.recurring,
                  this.taxBehavior,
                  this.unitAmount,
                  this.unitAmountDecimal);
            }

            /**
             * <strong>Required.</strong> Three-letter <a
             * href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency code</a>, in
             * lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported
             * currency</a>.
             */
            public Builder setCurrency(String currency) {
              this.currency = currency;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.PriceData#extraParams} for the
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
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.PriceData#extraParams} for the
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
             * <strong>Required.</strong> The ID of the <a
             * href="https://docs.stripe.com/api/products">Product</a> that this <a
             * href="https://docs.stripe.com/api/prices">Price</a> will belong to.
             */
            public Builder setProduct(String product) {
              this.product = product;
              return this;
            }

            /**
             * <strong>Required.</strong> The recurring components of a price such as {@code
             * interval} and {@code interval_count}.
             */
            public Builder setRecurring(
                InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.PriceData.Recurring
                    recurring) {
              this.recurring = recurring;
              return this;
            }

            /**
             * Only required if a <a
             * href="https://docs.stripe.com/tax/products-prices-tax-codes-tax-behavior#set-default-tax-behavior">default
             * tax behavior</a> was not provided in the Stripe Tax settings. Specifies whether the
             * price is considered inclusive of taxes or exclusive of taxes. One of {@code
             * inclusive}, {@code exclusive}, or {@code unspecified}. Once specified as either
             * {@code inclusive} or {@code exclusive}, it cannot be changed.
             */
            public Builder setTaxBehavior(
                InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.PriceData.TaxBehavior
                    taxBehavior) {
              this.taxBehavior = taxBehavior;
              return this;
            }

            /**
             * A positive integer in cents (or local equivalent) (or 0 for a free price)
             * representing how much to charge.
             */
            public Builder setUnitAmount(Long unitAmount) {
              this.unitAmount = unitAmount;
              return this;
            }

            /**
             * Same as {@code unit_amount}, but accepts a decimal value in cents (or local
             * equivalent) with at most 12 decimal places. Only one of {@code unit_amount} and
             * {@code unit_amount_decimal} can be set.
             */
            public Builder setUnitAmountDecimal(BigDecimal unitAmountDecimal) {
              this.unitAmountDecimal = unitAmountDecimal;
              return this;
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class Recurring {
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
             * <strong>Required.</strong> Specifies billing frequency. Either {@code day}, {@code
             * week}, {@code month} or {@code year}.
             */
            @SerializedName("interval")
            Interval interval;

            /**
             * The number of intervals between subscription billings. For example, {@code
             * interval=month} and {@code interval_count=3} bills every 3 months. Maximum of three
             * years interval allowed (3 years, 36 months, or 156 weeks).
             */
            @SerializedName("interval_count")
            Long intervalCount;

            private Recurring(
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
              public InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.PriceData.Recurring
                  build() {
                return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.PriceData
                    .Recurring(this.extraParams, this.interval, this.intervalCount);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.PriceData.Recurring#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.PriceData.Recurring#extraParams}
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
               * <strong>Required.</strong> Specifies billing frequency. Either {@code day}, {@code
               * week}, {@code month} or {@code year}.
               */
              public Builder setInterval(
                  InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.PriceData.Recurring.Interval
                      interval) {
                this.interval = interval;
                return this;
              }

              /**
               * The number of intervals between subscription billings. For example, {@code
               * interval=month} and {@code interval_count=3} bills every 3 months. Maximum of three
               * years interval allowed (3 years, 36 months, or 156 weeks).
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

          public enum TaxBehavior implements ApiRequestParams.EnumParam {
            @SerializedName("exclusive")
            EXCLUSIVE("exclusive"),

            @SerializedName("inclusive")
            INCLUSIVE("inclusive"),

            @SerializedName("unspecified")
            UNSPECIFIED("unspecified");

            @Getter(onMethod_ = {@Override})
            private final String value;

            TaxBehavior(String value) {
              this.value = value;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Trial {
          /**
           * List of price IDs which, if present on the subscription following a paid trial,
           * constitute opting-in to the paid trial. Currently only supports at most 1 price ID.
           */
          @SerializedName("converts_to")
          List<String> convertsTo;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> Determines the type of trial for this item. */
          @SerializedName("type")
          Type type;

          private Trial(List<String> convertsTo, Map<String, Object> extraParams, Type type) {
            this.convertsTo = convertsTo;
            this.extraParams = extraParams;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private List<String> convertsTo;

            private Map<String, Object> extraParams;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Trial build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Trial(
                  this.convertsTo, this.extraParams, this.type);
            }

            /**
             * Add an element to `convertsTo` list. A list is initialized for the first `add/addAll`
             * call, and subsequent calls adds additional elements to the original list. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Trial#convertsTo} for the field
             * documentation.
             */
            public Builder addConvertsTo(String element) {
              if (this.convertsTo == null) {
                this.convertsTo = new ArrayList<>();
              }
              this.convertsTo.add(element);
              return this;
            }

            /**
             * Add all elements to `convertsTo` list. A list is initialized for the first
             * `add/addAll` call, and subsequent calls adds additional elements to the original
             * list. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Trial#convertsTo} for the field
             * documentation.
             */
            public Builder addAllConvertsTo(List<String> elements) {
              if (this.convertsTo == null) {
                this.convertsTo = new ArrayList<>();
              }
              this.convertsTo.addAll(elements);
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Trial#extraParams} for the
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
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Trial#extraParams} for the
             * field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> Determines the type of trial for this item. */
            public Builder setType(
                InvoiceCreatePreviewParams.ScheduleDetails.Phase.Item.Trial.Type type) {
              this.type = type;
              return this;
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("free")
            FREE("free"),

            @SerializedName("paid")
            PAID("paid");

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
      public static class PauseCollection {
        /**
         * <strong>Required.</strong> The payment collection behavior for this subscription while
         * paused.
         */
        @SerializedName("behavior")
        Behavior behavior;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        private PauseCollection(Behavior behavior, Map<String, Object> extraParams) {
          this.behavior = behavior;
          this.extraParams = extraParams;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Behavior behavior;

          private Map<String, Object> extraParams;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.ScheduleDetails.Phase.PauseCollection build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.PauseCollection(
                this.behavior, this.extraParams);
          }

          /**
           * <strong>Required.</strong> The payment collection behavior for this subscription while
           * paused.
           */
          public Builder setBehavior(
              InvoiceCreatePreviewParams.ScheduleDetails.Phase.PauseCollection.Behavior behavior) {
            this.behavior = behavior;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.PauseCollection#extraParams} for the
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
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.PauseCollection#extraParams} for the
           * field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }
        }

        public enum Behavior implements ApiRequestParams.EnumParam {
          @SerializedName("keep_as_draft")
          KEEP_AS_DRAFT("keep_as_draft"),

          @SerializedName("mark_uncollectible")
          MARK_UNCOLLECTIBLE("mark_uncollectible"),

          @SerializedName("void")
          VOID("void");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Behavior(String value) {
            this.value = value;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class TransferData {
        /**
         * A non-negative decimal between 0 and 100, with at most two decimal places. This
         * represents the percentage of the subscription invoice total that will be transferred to
         * the destination account. By default, the entire amount is transferred to the destination.
         */
        @SerializedName("amount_percent")
        BigDecimal amountPercent;

        /** <strong>Required.</strong> ID of an existing, connected Stripe account. */
        @SerializedName("destination")
        String destination;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        private TransferData(
            BigDecimal amountPercent, String destination, Map<String, Object> extraParams) {
          this.amountPercent = amountPercent;
          this.destination = destination;
          this.extraParams = extraParams;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private BigDecimal amountPercent;

          private String destination;

          private Map<String, Object> extraParams;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.ScheduleDetails.Phase.TransferData build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.TransferData(
                this.amountPercent, this.destination, this.extraParams);
          }

          /**
           * A non-negative decimal between 0 and 100, with at most two decimal places. This
           * represents the percentage of the subscription invoice total that will be transferred to
           * the destination account. By default, the entire amount is transferred to the
           * destination.
           */
          public Builder setAmountPercent(BigDecimal amountPercent) {
            this.amountPercent = amountPercent;
            return this;
          }

          /** <strong>Required.</strong> ID of an existing, connected Stripe account. */
          public Builder setDestination(String destination) {
            this.destination = destination;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.TransferData#extraParams} for the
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
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.TransferData#extraParams} for the
           * field documentation.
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
      public static class TrialSettings {
        /** Defines how the subscription should behave when a trial ends. */
        @SerializedName("end_behavior")
        EndBehavior endBehavior;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        private TrialSettings(EndBehavior endBehavior, Map<String, Object> extraParams) {
          this.endBehavior = endBehavior;
          this.extraParams = extraParams;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private EndBehavior endBehavior;

          private Map<String, Object> extraParams;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.ScheduleDetails.Phase.TrialSettings build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.TrialSettings(
                this.endBehavior, this.extraParams);
          }

          /** Defines how the subscription should behave when a trial ends. */
          public Builder setEndBehavior(
              InvoiceCreatePreviewParams.ScheduleDetails.Phase.TrialSettings.EndBehavior
                  endBehavior) {
            this.endBehavior = endBehavior;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.TrialSettings#extraParams} for the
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
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Phase.TrialSettings#extraParams} for the
           * field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class EndBehavior {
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
           * Configure how an opt-in following a paid trial is billed when using {@code
           * billing_behavior: prorate_up_front}.
           */
          @SerializedName("prorate_up_front")
          ProrateUpFront prorateUpFront;

          private EndBehavior(Map<String, Object> extraParams, ProrateUpFront prorateUpFront) {
            this.extraParams = extraParams;
            this.prorateUpFront = prorateUpFront;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private ProrateUpFront prorateUpFront;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Phase.TrialSettings.EndBehavior
                build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Phase.TrialSettings.EndBehavior(
                  this.extraParams, this.prorateUpFront);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.TrialSettings.EndBehavior#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Phase.TrialSettings.EndBehavior#extraParams}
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
             * Configure how an opt-in following a paid trial is billed when using {@code
             * billing_behavior: prorate_up_front}.
             */
            public Builder setProrateUpFront(
                InvoiceCreatePreviewParams.ScheduleDetails.Phase.TrialSettings.EndBehavior
                        .ProrateUpFront
                    prorateUpFront) {
              this.prorateUpFront = prorateUpFront;
              return this;
            }
          }

          public enum ProrateUpFront implements ApiRequestParams.EnumParam {
            @SerializedName("defer")
            DEFER("defer"),

            @SerializedName("include")
            INCLUDE("include");

            @Getter(onMethod_ = {@Override})
            private final String value;

            ProrateUpFront(String value) {
              this.value = value;
            }
          }
        }
      }

      public enum BillingCycleAnchor implements ApiRequestParams.EnumParam {
        @SerializedName("automatic")
        AUTOMATIC("automatic"),

        @SerializedName("phase_start")
        PHASE_START("phase_start");

        @Getter(onMethod_ = {@Override})
        private final String value;

        BillingCycleAnchor(String value) {
          this.value = value;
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

      public enum EffectiveAt implements ApiRequestParams.EnumParam {
        @SerializedName("billing_period_start")
        BILLING_PERIOD_START("billing_period_start"),

        @SerializedName("phase_start")
        PHASE_START("phase_start");

        @Getter(onMethod_ = {@Override})
        private final String value;

        EffectiveAt(String value) {
          this.value = value;
        }
      }

      public enum EndDate implements ApiRequestParams.EnumParam {
        @SerializedName("now")
        NOW("now");

        @Getter(onMethod_ = {@Override})
        private final String value;

        EndDate(String value) {
          this.value = value;
        }
      }

      public enum ProrationBehavior implements ApiRequestParams.EnumParam {
        @SerializedName("always_invoice")
        ALWAYS_INVOICE("always_invoice"),

        @SerializedName("create_prorations")
        CREATE_PRORATIONS("create_prorations"),

        @SerializedName("none")
        NONE("none");

        @Getter(onMethod_ = {@Override})
        private final String value;

        ProrationBehavior(String value) {
          this.value = value;
        }
      }

      public enum StartDate implements ApiRequestParams.EnumParam {
        @SerializedName("now")
        NOW("now");

        @Getter(onMethod_ = {@Override})
        private final String value;

        StartDate(String value) {
          this.value = value;
        }
      }

      public enum TrialContinuation implements ApiRequestParams.EnumParam {
        @SerializedName("continue")
        CONTINUE("continue"),

        @SerializedName("none")
        NONE("none");

        @Getter(onMethod_ = {@Override})
        private final String value;

        TrialContinuation(String value) {
          this.value = value;
        }
      }

      public enum TrialEnd implements ApiRequestParams.EnumParam {
        @SerializedName("now")
        NOW("now");

        @Getter(onMethod_ = {@Override})
        private final String value;

        TrialEnd(String value) {
          this.value = value;
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Prebilling {
      /** The end of the prebilled time period. */
      @SerializedName("bill_until")
      BillUntil billUntil;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** This is used to determine the number of billing cycles to prebill. */
      @SerializedName("iterations")
      Long iterations;

      private Prebilling(BillUntil billUntil, Map<String, Object> extraParams, Long iterations) {
        this.billUntil = billUntil;
        this.extraParams = extraParams;
        this.iterations = iterations;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private BillUntil billUntil;

        private Map<String, Object> extraParams;

        private Long iterations;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceCreatePreviewParams.ScheduleDetails.Prebilling build() {
          return new InvoiceCreatePreviewParams.ScheduleDetails.Prebilling(
              this.billUntil, this.extraParams, this.iterations);
        }

        /** The end of the prebilled time period. */
        public Builder setBillUntil(
            InvoiceCreatePreviewParams.ScheduleDetails.Prebilling.BillUntil billUntil) {
          this.billUntil = billUntil;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link InvoiceCreatePreviewParams.ScheduleDetails.Prebilling#extraParams} for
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
         * map. See {@link InvoiceCreatePreviewParams.ScheduleDetails.Prebilling#extraParams} for
         * the field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** This is used to determine the number of billing cycles to prebill. */
        public Builder setIterations(Long iterations) {
          this.iterations = iterations;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class BillUntil {
        /** End the prebilled period when a specified amendment ends. */
        @SerializedName("amendment_end")
        AmendmentEnd amendmentEnd;

        /** Time span for prebilling, starting from {@code bill_from}. */
        @SerializedName("duration")
        Duration duration;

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
         * End the prebilled period at a precise integer timestamp, starting from the Unix epoch.
         */
        @SerializedName("timestamp")
        Long timestamp;

        /**
         * <strong>Required.</strong> Select one of several ways to pass the {@code bill_until}
         * value.
         */
        @SerializedName("type")
        Type type;

        private BillUntil(
            AmendmentEnd amendmentEnd,
            Duration duration,
            Map<String, Object> extraParams,
            Long timestamp,
            Type type) {
          this.amendmentEnd = amendmentEnd;
          this.duration = duration;
          this.extraParams = extraParams;
          this.timestamp = timestamp;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private AmendmentEnd amendmentEnd;

          private Duration duration;

          private Map<String, Object> extraParams;

          private Long timestamp;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.ScheduleDetails.Prebilling.BillUntil build() {
            return new InvoiceCreatePreviewParams.ScheduleDetails.Prebilling.BillUntil(
                this.amendmentEnd, this.duration, this.extraParams, this.timestamp, this.type);
          }

          /** End the prebilled period when a specified amendment ends. */
          public Builder setAmendmentEnd(
              InvoiceCreatePreviewParams.ScheduleDetails.Prebilling.BillUntil.AmendmentEnd
                  amendmentEnd) {
            this.amendmentEnd = amendmentEnd;
            return this;
          }

          /** Time span for prebilling, starting from {@code bill_from}. */
          public Builder setDuration(
              InvoiceCreatePreviewParams.ScheduleDetails.Prebilling.BillUntil.Duration duration) {
            this.duration = duration;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Prebilling.BillUntil#extraParams} for the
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
           * map. See {@link
           * InvoiceCreatePreviewParams.ScheduleDetails.Prebilling.BillUntil#extraParams} for the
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
           * End the prebilled period at a precise integer timestamp, starting from the Unix epoch.
           */
          public Builder setTimestamp(Long timestamp) {
            this.timestamp = timestamp;
            return this;
          }

          /**
           * <strong>Required.</strong> Select one of several ways to pass the {@code bill_until}
           * value.
           */
          public Builder setType(
              InvoiceCreatePreviewParams.ScheduleDetails.Prebilling.BillUntil.Type type) {
            this.type = type;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class AmendmentEnd {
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
           * <strong>Required.</strong> The position of the amendment in the {@code amendments}
           * array at which prebilling should end. Indexes start from 0 and must be less than the
           * total number of supplied amendments.
           */
          @SerializedName("index")
          Long index;

          private AmendmentEnd(Map<String, Object> extraParams, Long index) {
            this.extraParams = extraParams;
            this.index = index;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Long index;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.ScheduleDetails.Prebilling.BillUntil.AmendmentEnd
                build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Prebilling.BillUntil
                  .AmendmentEnd(this.extraParams, this.index);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Prebilling.BillUntil.AmendmentEnd#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Prebilling.BillUntil.AmendmentEnd#extraParams}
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
             * <strong>Required.</strong> The position of the amendment in the {@code amendments}
             * array at which prebilling should end. Indexes start from 0 and must be less than the
             * total number of supplied amendments.
             */
            public Builder setIndex(Long index) {
              this.index = index;
              return this;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Duration {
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
           * <strong>Required.</strong> Specifies a type of interval unit. Either {@code day},
           * {@code week}, {@code month} or {@code year}.
           */
          @SerializedName("interval")
          Interval interval;

          /**
           * <strong>Required.</strong> The number of intervals, as an whole number greater than 0.
           * Stripe multiplies this by the interval type to get the overall duration.
           */
          @SerializedName("interval_count")
          Long intervalCount;

          private Duration(Map<String, Object> extraParams, Interval interval, Long intervalCount) {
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
            public InvoiceCreatePreviewParams.ScheduleDetails.Prebilling.BillUntil.Duration
                build() {
              return new InvoiceCreatePreviewParams.ScheduleDetails.Prebilling.BillUntil.Duration(
                  this.extraParams, this.interval, this.intervalCount);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Prebilling.BillUntil.Duration#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.ScheduleDetails.Prebilling.BillUntil.Duration#extraParams}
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
             * <strong>Required.</strong> Specifies a type of interval unit. Either {@code day},
             * {@code week}, {@code month} or {@code year}.
             */
            public Builder setInterval(
                InvoiceCreatePreviewParams.ScheduleDetails.Prebilling.BillUntil.Duration.Interval
                    interval) {
              this.interval = interval;
              return this;
            }

            /**
             * <strong>Required.</strong> The number of intervals, as an whole number greater than
             * 0. Stripe multiplies this by the interval type to get the overall duration.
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

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("amendment_end")
          AMENDMENT_END("amendment_end"),

          @SerializedName("duration")
          DURATION("duration"),

          @SerializedName("schedule_end")
          SCHEDULE_END("schedule_end"),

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

    public enum BillingBehavior implements ApiRequestParams.EnumParam {
      @SerializedName("prorate_on_next_phase")
      PRORATE_ON_NEXT_PHASE("prorate_on_next_phase"),

      @SerializedName("prorate_up_front")
      PRORATE_UP_FRONT("prorate_up_front");

      @Getter(onMethod_ = {@Override})
      private final String value;

      BillingBehavior(String value) {
        this.value = value;
      }
    }

    public enum EndBehavior implements ApiRequestParams.EnumParam {
      @SerializedName("cancel")
      CANCEL("cancel"),

      @SerializedName("release")
      RELEASE("release");

      @Getter(onMethod_ = {@Override})
      private final String value;

      EndBehavior(String value) {
        this.value = value;
      }
    }

    public enum ProrationBehavior implements ApiRequestParams.EnumParam {
      @SerializedName("always_invoice")
      ALWAYS_INVOICE("always_invoice"),

      @SerializedName("create_prorations")
      CREATE_PRORATIONS("create_prorations"),

      @SerializedName("none")
      NONE("none");

      @Getter(onMethod_ = {@Override})
      private final String value;

      ProrationBehavior(String value) {
        this.value = value;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class SubscriptionDetails {
    /**
     * For new subscriptions, a future timestamp to anchor the subscription's <a
     * href="https://docs.stripe.com/subscriptions/billing-cycle">billing cycle</a>. This is used to
     * determine the date of the first full invoice, and, for plans with {@code month} or {@code
     * year} intervals, the day of the month for subsequent invoices. For existing subscriptions,
     * the value can only be set to {@code now} or {@code unchanged}.
     */
    @SerializedName("billing_cycle_anchor")
    BillingCycleAnchor billingCycleAnchor;

    /** Controls how prorations and invoices for subscriptions are calculated and orchestrated. */
    @SerializedName("billing_mode")
    BillingMode billingMode;

    /** Sets the billing schedules for the subscription. */
    @SerializedName("billing_schedules")
    Object billingSchedules;

    /**
     * A timestamp at which the subscription should cancel. If set to a date before the current
     * period ends, this will cause a proration if prorations have been enabled using {@code
     * proration_behavior}. If set during a future period, this will always cause a proration for
     * that period.
     */
    @SerializedName("cancel_at")
    Object cancelAt;

    /**
     * Indicate whether this subscription should cancel at the end of the current period ({@code
     * current_period_end}). Defaults to {@code false}.
     */
    @SerializedName("cancel_at_period_end")
    Boolean cancelAtPeriodEnd;

    /** This simulates the subscription being canceled or expired immediately. */
    @SerializedName("cancel_now")
    Boolean cancelNow;

    /**
     * If provided, the invoice returned will preview updating or creating a subscription with these
     * default tax rates. The default tax rates will apply to any line item that does not have
     * {@code tax_rates} set.
     */
    @SerializedName("default_tax_rates")
    Object defaultTaxRates;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** A list of up to 20 subscription items, each with an attached price. */
    @SerializedName("items")
    List<InvoiceCreatePreviewParams.SubscriptionDetails.Item> items;

    /**
     * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can attach
     * to an object. This can be useful for storing additional information about the object in a
     * structured format. Individual keys can be unset by posting an empty value to them. All keys
     * can be unset by posting an empty value to {@code metadata}.
     */
    @SerializedName("metadata")
    Object metadata;

    /**
     * Previews the invoice that would be generated when pausing the subscription. Passing an empty
     * hash won't preview pausing and instead returns the next invoice.
     *
     * <p>To receive a preview invoice, set {@code invoicing_behavior} to {@code invoice}. A preview
     * isn't available if the {@code bill_for} options produce no billable amounts.
     *
     * <p>{@code pending_invoice_item} never has a preview available because pausing wouldn't
     * generate an invoice, and paused subscriptions don't generate invoices either.
     */
    @SerializedName("pause")
    Pause pause;

    /** The pre-billing to apply to the subscription as a preview. */
    @SerializedName("prebilling")
    Prebilling prebilling;

    /**
     * Determines how to handle <a
     * href="https://docs.stripe.com/billing/subscriptions/prorations">prorations</a> when the
     * billing cycle changes (e.g., when switching plans, resetting {@code
     * billing_cycle_anchor=now}, or starting a trial), or if an item's {@code quantity} changes.
     * The default value is {@code create_prorations}.
     */
    @SerializedName("proration_behavior")
    ProrationBehavior prorationBehavior;

    /**
     * If previewing an update to a subscription, and doing proration, {@code
     * subscription_details.proration_date} forces the proration to be calculated as though the
     * update was done at the specified time. The time given must be within the current subscription
     * period and within the current phase of the schedule backing this subscription, if the
     * schedule exists. If set, {@code subscription}, and one of {@code subscription_details.items},
     * or {@code subscription_details.trial_end} are required. Also, {@code
     * subscription_details.proration_behavior} cannot be set to 'none'.
     */
    @SerializedName("proration_date")
    Long prorationDate;

    /**
     * For paused subscriptions, setting {@code subscription_details.resume_at} to {@code now} will
     * preview the invoice that will be generated if the subscription is resumed.
     */
    @SerializedName("resume_at")
    ResumeAt resumeAt;

    /** Date a subscription is intended to start (can be future or past). */
    @SerializedName("start_date")
    Long startDate;

    /**
     * If provided, the invoice returned will preview updating or creating a subscription with that
     * trial end. If set, one of {@code subscription_details.items} or {@code subscription} is
     * required.
     */
    @SerializedName("trial_end")
    Object trialEnd;

    private SubscriptionDetails(
        BillingCycleAnchor billingCycleAnchor,
        BillingMode billingMode,
        Object billingSchedules,
        Object cancelAt,
        Boolean cancelAtPeriodEnd,
        Boolean cancelNow,
        Object defaultTaxRates,
        Map<String, Object> extraParams,
        List<InvoiceCreatePreviewParams.SubscriptionDetails.Item> items,
        Object metadata,
        Pause pause,
        Prebilling prebilling,
        ProrationBehavior prorationBehavior,
        Long prorationDate,
        ResumeAt resumeAt,
        Long startDate,
        Object trialEnd) {
      this.billingCycleAnchor = billingCycleAnchor;
      this.billingMode = billingMode;
      this.billingSchedules = billingSchedules;
      this.cancelAt = cancelAt;
      this.cancelAtPeriodEnd = cancelAtPeriodEnd;
      this.cancelNow = cancelNow;
      this.defaultTaxRates = defaultTaxRates;
      this.extraParams = extraParams;
      this.items = items;
      this.metadata = metadata;
      this.pause = pause;
      this.prebilling = prebilling;
      this.prorationBehavior = prorationBehavior;
      this.prorationDate = prorationDate;
      this.resumeAt = resumeAt;
      this.startDate = startDate;
      this.trialEnd = trialEnd;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private BillingCycleAnchor billingCycleAnchor;

      private BillingMode billingMode;

      private Object billingSchedules;

      private Object cancelAt;

      private Boolean cancelAtPeriodEnd;

      private Boolean cancelNow;

      private Object defaultTaxRates;

      private Map<String, Object> extraParams;

      private List<InvoiceCreatePreviewParams.SubscriptionDetails.Item> items;

      private Object metadata;

      private Pause pause;

      private Prebilling prebilling;

      private ProrationBehavior prorationBehavior;

      private Long prorationDate;

      private ResumeAt resumeAt;

      private Long startDate;

      private Object trialEnd;

      /** Finalize and obtain parameter instance from this builder. */
      public InvoiceCreatePreviewParams.SubscriptionDetails build() {
        return new InvoiceCreatePreviewParams.SubscriptionDetails(
            this.billingCycleAnchor,
            this.billingMode,
            this.billingSchedules,
            this.cancelAt,
            this.cancelAtPeriodEnd,
            this.cancelNow,
            this.defaultTaxRates,
            this.extraParams,
            this.items,
            this.metadata,
            this.pause,
            this.prebilling,
            this.prorationBehavior,
            this.prorationDate,
            this.resumeAt,
            this.startDate,
            this.trialEnd);
      }

      /**
       * For new subscriptions, a future timestamp to anchor the subscription's <a
       * href="https://docs.stripe.com/subscriptions/billing-cycle">billing cycle</a>. This is used
       * to determine the date of the first full invoice, and, for plans with {@code month} or
       * {@code year} intervals, the day of the month for subsequent invoices. For existing
       * subscriptions, the value can only be set to {@code now} or {@code unchanged}.
       */
      public Builder setBillingCycleAnchor(
          InvoiceCreatePreviewParams.SubscriptionDetails.BillingCycleAnchor billingCycleAnchor) {
        this.billingCycleAnchor = billingCycleAnchor;
        return this;
      }

      /** Controls how prorations and invoices for subscriptions are calculated and orchestrated. */
      public Builder setBillingMode(
          InvoiceCreatePreviewParams.SubscriptionDetails.BillingMode billingMode) {
        this.billingMode = billingMode;
        return this;
      }

      /**
       * Add an element to `billingSchedules` list. A list is initialized for the first `add/addAll`
       * call, and subsequent calls adds additional elements to the original list. See {@link
       * InvoiceCreatePreviewParams.SubscriptionDetails#billingSchedules} for the field
       * documentation.
       */
      @SuppressWarnings("unchecked")
      public Builder addBillingSchedule(
          InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule element) {
        if (this.billingSchedules == null || this.billingSchedules instanceof EmptyParam) {
          this.billingSchedules =
              new ArrayList<InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule>();
        }
        ((List<InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule>)
                this.billingSchedules)
            .add(element);
        return this;
      }

      /**
       * Add all elements to `billingSchedules` list. A list is initialized for the first
       * `add/addAll` call, and subsequent calls adds additional elements to the original list. See
       * {@link InvoiceCreatePreviewParams.SubscriptionDetails#billingSchedules} for the field
       * documentation.
       */
      @SuppressWarnings("unchecked")
      public Builder addAllBillingSchedule(
          List<InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule> elements) {
        if (this.billingSchedules == null || this.billingSchedules instanceof EmptyParam) {
          this.billingSchedules =
              new ArrayList<InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule>();
        }
        ((List<InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule>)
                this.billingSchedules)
            .addAll(elements);
        return this;
      }

      /** Sets the billing schedules for the subscription. */
      public Builder setBillingSchedules(EmptyParam billingSchedules) {
        this.billingSchedules = billingSchedules;
        return this;
      }

      /** Sets the billing schedules for the subscription. */
      public Builder setBillingSchedules(
          List<InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule> billingSchedules) {
        this.billingSchedules = billingSchedules;
        return this;
      }

      /**
       * A timestamp at which the subscription should cancel. If set to a date before the current
       * period ends, this will cause a proration if prorations have been enabled using {@code
       * proration_behavior}. If set during a future period, this will always cause a proration for
       * that period.
       */
      public Builder setCancelAt(Long cancelAt) {
        this.cancelAt = cancelAt;
        return this;
      }

      /**
       * A timestamp at which the subscription should cancel. If set to a date before the current
       * period ends, this will cause a proration if prorations have been enabled using {@code
       * proration_behavior}. If set during a future period, this will always cause a proration for
       * that period.
       */
      public Builder setCancelAt(InvoiceCreatePreviewParams.SubscriptionDetails.CancelAt cancelAt) {
        this.cancelAt = cancelAt;
        return this;
      }

      /**
       * A timestamp at which the subscription should cancel. If set to a date before the current
       * period ends, this will cause a proration if prorations have been enabled using {@code
       * proration_behavior}. If set during a future period, this will always cause a proration for
       * that period.
       */
      public Builder setCancelAt(EmptyParam cancelAt) {
        this.cancelAt = cancelAt;
        return this;
      }

      /**
       * Indicate whether this subscription should cancel at the end of the current period ({@code
       * current_period_end}). Defaults to {@code false}.
       */
      public Builder setCancelAtPeriodEnd(Boolean cancelAtPeriodEnd) {
        this.cancelAtPeriodEnd = cancelAtPeriodEnd;
        return this;
      }

      /** This simulates the subscription being canceled or expired immediately. */
      public Builder setCancelNow(Boolean cancelNow) {
        this.cancelNow = cancelNow;
        return this;
      }

      /**
       * Add an element to `defaultTaxRates` list. A list is initialized for the first `add/addAll`
       * call, and subsequent calls adds additional elements to the original list. See {@link
       * InvoiceCreatePreviewParams.SubscriptionDetails#defaultTaxRates} for the field
       * documentation.
       */
      @SuppressWarnings("unchecked")
      public Builder addDefaultTaxRate(String element) {
        if (this.defaultTaxRates == null || this.defaultTaxRates instanceof EmptyParam) {
          this.defaultTaxRates = new ArrayList<String>();
        }
        ((List<String>) this.defaultTaxRates).add(element);
        return this;
      }

      /**
       * Add all elements to `defaultTaxRates` list. A list is initialized for the first
       * `add/addAll` call, and subsequent calls adds additional elements to the original list. See
       * {@link InvoiceCreatePreviewParams.SubscriptionDetails#defaultTaxRates} for the field
       * documentation.
       */
      @SuppressWarnings("unchecked")
      public Builder addAllDefaultTaxRate(List<String> elements) {
        if (this.defaultTaxRates == null || this.defaultTaxRates instanceof EmptyParam) {
          this.defaultTaxRates = new ArrayList<String>();
        }
        ((List<String>) this.defaultTaxRates).addAll(elements);
        return this;
      }

      /**
       * If provided, the invoice returned will preview updating or creating a subscription with
       * these default tax rates. The default tax rates will apply to any line item that does not
       * have {@code tax_rates} set.
       */
      public Builder setDefaultTaxRates(EmptyParam defaultTaxRates) {
        this.defaultTaxRates = defaultTaxRates;
        return this;
      }

      /**
       * If provided, the invoice returned will preview updating or creating a subscription with
       * these default tax rates. The default tax rates will apply to any line item that does not
       * have {@code tax_rates} set.
       */
      public Builder setDefaultTaxRates(List<String> defaultTaxRates) {
        this.defaultTaxRates = defaultTaxRates;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * InvoiceCreatePreviewParams.SubscriptionDetails#extraParams} for the field documentation.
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
       * See {@link InvoiceCreatePreviewParams.SubscriptionDetails#extraParams} for the field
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
       * Add an element to `items` list. A list is initialized for the first `add/addAll` call, and
       * subsequent calls adds additional elements to the original list. See {@link
       * InvoiceCreatePreviewParams.SubscriptionDetails#items} for the field documentation.
       */
      public Builder addItem(InvoiceCreatePreviewParams.SubscriptionDetails.Item element) {
        if (this.items == null) {
          this.items = new ArrayList<>();
        }
        this.items.add(element);
        return this;
      }

      /**
       * Add all elements to `items` list. A list is initialized for the first `add/addAll` call,
       * and subsequent calls adds additional elements to the original list. See {@link
       * InvoiceCreatePreviewParams.SubscriptionDetails#items} for the field documentation.
       */
      public Builder addAllItem(
          List<InvoiceCreatePreviewParams.SubscriptionDetails.Item> elements) {
        if (this.items == null) {
          this.items = new ArrayList<>();
        }
        this.items.addAll(elements);
        return this;
      }

      /**
       * Add a key/value pair to `metadata` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * InvoiceCreatePreviewParams.SubscriptionDetails#metadata} for the field documentation.
       */
      @SuppressWarnings("unchecked")
      public Builder putMetadata(String key, String value) {
        if (this.metadata == null || this.metadata instanceof EmptyParam) {
          this.metadata = new HashMap<String, String>();
        }
        ((Map<String, String>) this.metadata).put(key, value);
        return this;
      }

      /**
       * Add all map key/value pairs to `metadata` map. A map is initialized for the first
       * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
       * See {@link InvoiceCreatePreviewParams.SubscriptionDetails#metadata} for the field
       * documentation.
       */
      @SuppressWarnings("unchecked")
      public Builder putAllMetadata(Map<String, String> map) {
        if (this.metadata == null || this.metadata instanceof EmptyParam) {
          this.metadata = new HashMap<String, String>();
        }
        ((Map<String, String>) this.metadata).putAll(map);
        return this;
      }

      /**
       * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can
       * attach to an object. This can be useful for storing additional information about the object
       * in a structured format. Individual keys can be unset by posting an empty value to them. All
       * keys can be unset by posting an empty value to {@code metadata}.
       */
      public Builder setMetadata(EmptyParam metadata) {
        this.metadata = metadata;
        return this;
      }

      /**
       * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can
       * attach to an object. This can be useful for storing additional information about the object
       * in a structured format. Individual keys can be unset by posting an empty value to them. All
       * keys can be unset by posting an empty value to {@code metadata}.
       */
      public Builder setMetadata(Map<String, String> metadata) {
        this.metadata = metadata;
        return this;
      }

      /**
       * Previews the invoice that would be generated when pausing the subscription. Passing an
       * empty hash won't preview pausing and instead returns the next invoice.
       *
       * <p>To receive a preview invoice, set {@code invoicing_behavior} to {@code invoice}. A
       * preview isn't available if the {@code bill_for} options produce no billable amounts.
       *
       * <p>{@code pending_invoice_item} never has a preview available because pausing wouldn't
       * generate an invoice, and paused subscriptions don't generate invoices either.
       */
      public Builder setPause(InvoiceCreatePreviewParams.SubscriptionDetails.Pause pause) {
        this.pause = pause;
        return this;
      }

      /** The pre-billing to apply to the subscription as a preview. */
      public Builder setPrebilling(
          InvoiceCreatePreviewParams.SubscriptionDetails.Prebilling prebilling) {
        this.prebilling = prebilling;
        return this;
      }

      /**
       * Determines how to handle <a
       * href="https://docs.stripe.com/billing/subscriptions/prorations">prorations</a> when the
       * billing cycle changes (e.g., when switching plans, resetting {@code
       * billing_cycle_anchor=now}, or starting a trial), or if an item's {@code quantity} changes.
       * The default value is {@code create_prorations}.
       */
      public Builder setProrationBehavior(
          InvoiceCreatePreviewParams.SubscriptionDetails.ProrationBehavior prorationBehavior) {
        this.prorationBehavior = prorationBehavior;
        return this;
      }

      /**
       * If previewing an update to a subscription, and doing proration, {@code
       * subscription_details.proration_date} forces the proration to be calculated as though the
       * update was done at the specified time. The time given must be within the current
       * subscription period and within the current phase of the schedule backing this subscription,
       * if the schedule exists. If set, {@code subscription}, and one of {@code
       * subscription_details.items}, or {@code subscription_details.trial_end} are required. Also,
       * {@code subscription_details.proration_behavior} cannot be set to 'none'.
       */
      public Builder setProrationDate(Long prorationDate) {
        this.prorationDate = prorationDate;
        return this;
      }

      /**
       * For paused subscriptions, setting {@code subscription_details.resume_at} to {@code now}
       * will preview the invoice that will be generated if the subscription is resumed.
       */
      public Builder setResumeAt(InvoiceCreatePreviewParams.SubscriptionDetails.ResumeAt resumeAt) {
        this.resumeAt = resumeAt;
        return this;
      }

      /** Date a subscription is intended to start (can be future or past). */
      public Builder setStartDate(Long startDate) {
        this.startDate = startDate;
        return this;
      }

      /**
       * If provided, the invoice returned will preview updating or creating a subscription with
       * that trial end. If set, one of {@code subscription_details.items} or {@code subscription}
       * is required.
       */
      public Builder setTrialEnd(InvoiceCreatePreviewParams.SubscriptionDetails.TrialEnd trialEnd) {
        this.trialEnd = trialEnd;
        return this;
      }

      /**
       * If provided, the invoice returned will preview updating or creating a subscription with
       * that trial end. If set, one of {@code subscription_details.items} or {@code subscription}
       * is required.
       */
      public Builder setTrialEnd(Long trialEnd) {
        this.trialEnd = trialEnd;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class BillingCycleAnchor {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * A Unix timestamp to use as the subscription's billing cycle anchor in the preview. For a
       * new subscription, the timestamp must be in the future. For an existing subscription, the
       * timestamp must be within one price interval of the current time. If the existing
       * subscription has multiple items, Stripe considers the smallest interval among the recurring
       * prices in the preview. Only valid when {@code type} is {@code timestamp}.
       */
      @SerializedName("timestamp")
      Long timestamp;

      /**
       * <strong>Required.</strong> Determines how the subscription's billing cycle anchor behaves
       * for the invoice preview.
       */
      @SerializedName("type")
      Type type;

      private BillingCycleAnchor(Map<String, Object> extraParams, Long timestamp, Type type) {
        this.extraParams = extraParams;
        this.timestamp = timestamp;
        this.type = type;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private Long timestamp;

        private Type type;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceCreatePreviewParams.SubscriptionDetails.BillingCycleAnchor build() {
          return new InvoiceCreatePreviewParams.SubscriptionDetails.BillingCycleAnchor(
              this.extraParams, this.timestamp, this.type);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link
         * InvoiceCreatePreviewParams.SubscriptionDetails.BillingCycleAnchor#extraParams} for the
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
         * map. See {@link
         * InvoiceCreatePreviewParams.SubscriptionDetails.BillingCycleAnchor#extraParams} for the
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
         * A Unix timestamp to use as the subscription's billing cycle anchor in the preview. For a
         * new subscription, the timestamp must be in the future. For an existing subscription, the
         * timestamp must be within one price interval of the current time. If the existing
         * subscription has multiple items, Stripe considers the smallest interval among the
         * recurring prices in the preview. Only valid when {@code type} is {@code timestamp}.
         */
        public Builder setTimestamp(Long timestamp) {
          this.timestamp = timestamp;
          return this;
        }

        /**
         * <strong>Required.</strong> Determines how the subscription's billing cycle anchor behaves
         * for the invoice preview.
         */
        public Builder setType(
            InvoiceCreatePreviewParams.SubscriptionDetails.BillingCycleAnchor.Type type) {
          this.type = type;
          return this;
        }
      }

      public enum Type implements ApiRequestParams.EnumParam {
        @SerializedName("now")
        NOW("now"),

        @SerializedName("timestamp")
        TIMESTAMP("timestamp"),

        @SerializedName("unchanged")
        UNCHANGED("unchanged");

        @Getter(onMethod_ = {@Override})
        private final String value;

        Type(String value) {
          this.value = value;
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class BillingMode {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** Configure behavior for flexible billing mode. */
      @SerializedName("flexible")
      Flexible flexible;

      /**
       * <strong>Required.</strong> Controls the calculation and orchestration of prorations and
       * invoices for subscriptions. If no value is passed, the default is {@code flexible}.
       */
      @SerializedName("type")
      Type type;

      private BillingMode(Map<String, Object> extraParams, Flexible flexible, Type type) {
        this.extraParams = extraParams;
        this.flexible = flexible;
        this.type = type;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private Flexible flexible;

        private Type type;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceCreatePreviewParams.SubscriptionDetails.BillingMode build() {
          return new InvoiceCreatePreviewParams.SubscriptionDetails.BillingMode(
              this.extraParams, this.flexible, this.type);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link InvoiceCreatePreviewParams.SubscriptionDetails.BillingMode#extraParams}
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
         * map. See {@link InvoiceCreatePreviewParams.SubscriptionDetails.BillingMode#extraParams}
         * for the field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** Configure behavior for flexible billing mode. */
        public Builder setFlexible(
            InvoiceCreatePreviewParams.SubscriptionDetails.BillingMode.Flexible flexible) {
          this.flexible = flexible;
          return this;
        }

        /**
         * <strong>Required.</strong> Controls the calculation and orchestration of prorations and
         * invoices for subscriptions. If no value is passed, the default is {@code flexible}.
         */
        public Builder setType(
            InvoiceCreatePreviewParams.SubscriptionDetails.BillingMode.Type type) {
          this.type = type;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Flexible {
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
         * Controls how invoices and invoice items display proration amounts and discount amounts.
         */
        @SerializedName("proration_discounts")
        ProrationDiscounts prorationDiscounts;

        private Flexible(Map<String, Object> extraParams, ProrationDiscounts prorationDiscounts) {
          this.extraParams = extraParams;
          this.prorationDiscounts = prorationDiscounts;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private ProrationDiscounts prorationDiscounts;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.SubscriptionDetails.BillingMode.Flexible build() {
            return new InvoiceCreatePreviewParams.SubscriptionDetails.BillingMode.Flexible(
                this.extraParams, this.prorationDiscounts);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.SubscriptionDetails.BillingMode.Flexible#extraParams} for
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
           * map. See {@link
           * InvoiceCreatePreviewParams.SubscriptionDetails.BillingMode.Flexible#extraParams} for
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
           * Controls how invoices and invoice items display proration amounts and discount amounts.
           */
          public Builder setProrationDiscounts(
              InvoiceCreatePreviewParams.SubscriptionDetails.BillingMode.Flexible.ProrationDiscounts
                  prorationDiscounts) {
            this.prorationDiscounts = prorationDiscounts;
            return this;
          }
        }

        public enum ProrationDiscounts implements ApiRequestParams.EnumParam {
          @SerializedName("included")
          INCLUDED("included"),

          @SerializedName("itemized")
          ITEMIZED("itemized");

          @Getter(onMethod_ = {@Override})
          private final String value;

          ProrationDiscounts(String value) {
            this.value = value;
          }
        }
      }

      public enum Type implements ApiRequestParams.EnumParam {
        @SerializedName("classic")
        CLASSIC("classic"),

        @SerializedName("flexible")
        FLEXIBLE("flexible");

        @Getter(onMethod_ = {@Override})
        private final String value;

        Type(String value) {
          this.value = value;
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class BillingSchedule {
      /** Configure billing schedule differently for individual subscription items. */
      @SerializedName("applies_to")
      List<InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule.AppliesTo> appliesTo;

      /**
       * The end date for the billing schedule. You must not set this earlier than current period
       * end for every applicable subscription item.
       */
      @SerializedName("bill_until")
      BillUntil billUntil;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * Specify a key for the billing schedule. Must be unique to this field, alphanumeric, and up
       * to 200 characters. If not provided, a unique key will be generated.
       */
      @SerializedName("key")
      String key;

      private BillingSchedule(
          List<InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule.AppliesTo> appliesTo,
          BillUntil billUntil,
          Map<String, Object> extraParams,
          String key) {
        this.appliesTo = appliesTo;
        this.billUntil = billUntil;
        this.extraParams = extraParams;
        this.key = key;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private List<InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule.AppliesTo>
            appliesTo;

        private BillUntil billUntil;

        private Map<String, Object> extraParams;

        private String key;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule build() {
          return new InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule(
              this.appliesTo, this.billUntil, this.extraParams, this.key);
        }

        /**
         * Add an element to `appliesTo` list. A list is initialized for the first `add/addAll`
         * call, and subsequent calls adds additional elements to the original list. See {@link
         * InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule#appliesTo} for the field
         * documentation.
         */
        public Builder addAppliesTo(
            InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule.AppliesTo element) {
          if (this.appliesTo == null) {
            this.appliesTo = new ArrayList<>();
          }
          this.appliesTo.add(element);
          return this;
        }

        /**
         * Add all elements to `appliesTo` list. A list is initialized for the first `add/addAll`
         * call, and subsequent calls adds additional elements to the original list. See {@link
         * InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule#appliesTo} for the field
         * documentation.
         */
        public Builder addAllAppliesTo(
            List<InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule.AppliesTo>
                elements) {
          if (this.appliesTo == null) {
            this.appliesTo = new ArrayList<>();
          }
          this.appliesTo.addAll(elements);
          return this;
        }

        /**
         * The end date for the billing schedule. You must not set this earlier than current period
         * end for every applicable subscription item.
         */
        public Builder setBillUntil(
            InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule.BillUntil billUntil) {
          this.billUntil = billUntil;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link
         * InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule#extraParams} for the field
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
         * InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule#extraParams} for the field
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
         * Specify a key for the billing schedule. Must be unique to this field, alphanumeric, and
         * up to 200 characters. If not provided, a unique key will be generated.
         */
        public Builder setKey(String key) {
          this.key = key;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class AppliesTo {
        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** The ID of the price object. */
        @SerializedName("price")
        String price;

        /**
         * <strong>Required.</strong> Controls which subscription items the billing schedule applies
         * to.
         */
        @SerializedName("type")
        Type type;

        private AppliesTo(Map<String, Object> extraParams, String price, Type type) {
          this.extraParams = extraParams;
          this.price = price;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private String price;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule.AppliesTo build() {
            return new InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule.AppliesTo(
                this.extraParams, this.price, this.type);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule.AppliesTo#extraParams}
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
           * InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule.AppliesTo#extraParams}
           * for the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** The ID of the price object. */
          public Builder setPrice(String price) {
            this.price = price;
            return this;
          }

          /**
           * <strong>Required.</strong> Controls which subscription items the billing schedule
           * applies to.
           */
          public Builder setType(
              InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule.AppliesTo.Type type) {
            this.type = type;
            return this;
          }
        }

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("price")
          PRICE("price");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Type(String value) {
            this.value = value;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class BillUntil {
        /** Specifies the billing period. */
        @SerializedName("duration")
        Duration duration;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** The end date of the billing schedule. */
        @SerializedName("timestamp")
        Long timestamp;

        /**
         * <strong>Required.</strong> Describes how the billing schedule will determine the end
         * date. Either {@code duration} or {@code timestamp}.
         */
        @SerializedName("type")
        Type type;

        private BillUntil(
            Duration duration, Map<String, Object> extraParams, Long timestamp, Type type) {
          this.duration = duration;
          this.extraParams = extraParams;
          this.timestamp = timestamp;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Duration duration;

          private Map<String, Object> extraParams;

          private Long timestamp;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule.BillUntil build() {
            return new InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule.BillUntil(
                this.duration, this.extraParams, this.timestamp, this.type);
          }

          /** Specifies the billing period. */
          public Builder setDuration(
              InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule.BillUntil.Duration
                  duration) {
            this.duration = duration;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule.BillUntil#extraParams}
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
           * InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule.BillUntil#extraParams}
           * for the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** The end date of the billing schedule. */
          public Builder setTimestamp(Long timestamp) {
            this.timestamp = timestamp;
            return this;
          }

          /**
           * <strong>Required.</strong> Describes how the billing schedule will determine the end
           * date. Either {@code duration} or {@code timestamp}.
           */
          public Builder setType(
              InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule.BillUntil.Type type) {
            this.type = type;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Duration {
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
           * <strong>Required.</strong> Specifies billing duration. Either {@code day}, {@code
           * week}, {@code month} or {@code year}.
           */
          @SerializedName("interval")
          Interval interval;

          /** The multiplier applied to the interval. */
          @SerializedName("interval_count")
          Long intervalCount;

          private Duration(Map<String, Object> extraParams, Interval interval, Long intervalCount) {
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
            public InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule.BillUntil.Duration
                build() {
              return new InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule.BillUntil
                  .Duration(this.extraParams, this.interval, this.intervalCount);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule.BillUntil.Duration#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule.BillUntil.Duration#extraParams}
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
             * <strong>Required.</strong> Specifies billing duration. Either {@code day}, {@code
             * week}, {@code month} or {@code year}.
             */
            public Builder setInterval(
                InvoiceCreatePreviewParams.SubscriptionDetails.BillingSchedule.BillUntil.Duration
                        .Interval
                    interval) {
              this.interval = interval;
              return this;
            }

            /** The multiplier applied to the interval. */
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

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("duration")
          DURATION("duration"),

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
    public static class Item {
      /**
       * Define thresholds at which an invoice will be sent, and the subscription advanced to a new
       * billing period. Pass an empty string to remove previously-defined thresholds.
       */
      @SerializedName("billing_thresholds")
      Object billingThresholds;

      /**
       * Delete all usage for a given subscription item. You must pass this when deleting a usage
       * records subscription item. {@code clear_usage} has no effect if the plan has a billing
       * meter attached.
       */
      @SerializedName("clear_usage")
      Boolean clearUsage;

      /** The trial offer to apply to this subscription item. */
      @SerializedName("current_trial")
      CurrentTrial currentTrial;

      /** A flag that, if set to {@code true}, will delete the specified item. */
      @SerializedName("deleted")
      Boolean deleted;

      /** The coupons to redeem into discounts for the subscription item. */
      @SerializedName("discounts")
      Object discounts;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * Subscription item to update. If you omit {@code id}, the API adds a new subscription item
       * rather than updating the existing one. See <a
       * href="https://docs.stripe.com/billing/subscriptions/change-price#changing">Changing a
       * subscription's price</a>.
       */
      @SerializedName("id")
      String id;

      /**
       * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can
       * attach to an object. This can be useful for storing additional information about the object
       * in a structured format. Individual keys can be unset by posting an empty value to them. All
       * keys can be unset by posting an empty value to {@code metadata}.
       */
      @SerializedName("metadata")
      Object metadata;

      /** Plan ID for this item, as a string. */
      @SerializedName("plan")
      String plan;

      /**
       * The ID of the price object. You can use either {@code price} or {@code price_data}, but not
       * both, to set or change this item's price. If you're updating an existing item without
       * changing its price, omit both. When changing a subscription item's price, {@code quantity}
       * is set to 1 unless a {@code quantity} parameter is provided.
       */
      @SerializedName("price")
      String price;

      /**
       * Data used to generate a new <a href="https://docs.stripe.com/api/prices">Price</a> object
       * inline. You can use either {@code price} or {@code price_data}, but not both, to set or
       * change this item's price. If you're updating an existing item without changing its price,
       * omit both.
       */
      @SerializedName("price_data")
      PriceData priceData;

      /** Quantity for this item. */
      @SerializedName("quantity")
      Long quantity;

      /**
       * A list of <a href="https://docs.stripe.com/api/tax_rates">Tax Rate</a> ids. These Tax Rates
       * will override the <a
       * href="https://docs.stripe.com/api/subscriptions/create#create_subscription-default_tax_rates">{@code
       * default_tax_rates}</a> on the Subscription. When updating, pass an empty string to remove
       * previously-defined tax rates.
       */
      @SerializedName("tax_rates")
      Object taxRates;

      private Item(
          Object billingThresholds,
          Boolean clearUsage,
          CurrentTrial currentTrial,
          Boolean deleted,
          Object discounts,
          Map<String, Object> extraParams,
          String id,
          Object metadata,
          String plan,
          String price,
          PriceData priceData,
          Long quantity,
          Object taxRates) {
        this.billingThresholds = billingThresholds;
        this.clearUsage = clearUsage;
        this.currentTrial = currentTrial;
        this.deleted = deleted;
        this.discounts = discounts;
        this.extraParams = extraParams;
        this.id = id;
        this.metadata = metadata;
        this.plan = plan;
        this.price = price;
        this.priceData = priceData;
        this.quantity = quantity;
        this.taxRates = taxRates;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Object billingThresholds;

        private Boolean clearUsage;

        private CurrentTrial currentTrial;

        private Boolean deleted;

        private Object discounts;

        private Map<String, Object> extraParams;

        private String id;

        private Object metadata;

        private String plan;

        private String price;

        private PriceData priceData;

        private Long quantity;

        private Object taxRates;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceCreatePreviewParams.SubscriptionDetails.Item build() {
          return new InvoiceCreatePreviewParams.SubscriptionDetails.Item(
              this.billingThresholds,
              this.clearUsage,
              this.currentTrial,
              this.deleted,
              this.discounts,
              this.extraParams,
              this.id,
              this.metadata,
              this.plan,
              this.price,
              this.priceData,
              this.quantity,
              this.taxRates);
        }

        /**
         * Define thresholds at which an invoice will be sent, and the subscription advanced to a
         * new billing period. Pass an empty string to remove previously-defined thresholds.
         */
        public Builder setBillingThresholds(
            InvoiceCreatePreviewParams.SubscriptionDetails.Item.BillingThresholds
                billingThresholds) {
          this.billingThresholds = billingThresholds;
          return this;
        }

        /**
         * Define thresholds at which an invoice will be sent, and the subscription advanced to a
         * new billing period. Pass an empty string to remove previously-defined thresholds.
         */
        public Builder setBillingThresholds(EmptyParam billingThresholds) {
          this.billingThresholds = billingThresholds;
          return this;
        }

        /**
         * Delete all usage for a given subscription item. You must pass this when deleting a usage
         * records subscription item. {@code clear_usage} has no effect if the plan has a billing
         * meter attached.
         */
        public Builder setClearUsage(Boolean clearUsage) {
          this.clearUsage = clearUsage;
          return this;
        }

        /** The trial offer to apply to this subscription item. */
        public Builder setCurrentTrial(
            InvoiceCreatePreviewParams.SubscriptionDetails.Item.CurrentTrial currentTrial) {
          this.currentTrial = currentTrial;
          return this;
        }

        /** A flag that, if set to {@code true}, will delete the specified item. */
        public Builder setDeleted(Boolean deleted) {
          this.deleted = deleted;
          return this;
        }

        /**
         * Add an element to `discounts` list. A list is initialized for the first `add/addAll`
         * call, and subsequent calls adds additional elements to the original list. See {@link
         * InvoiceCreatePreviewParams.SubscriptionDetails.Item#discounts} for the field
         * documentation.
         */
        @SuppressWarnings("unchecked")
        public Builder addDiscount(
            InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount element) {
          if (this.discounts == null || this.discounts instanceof EmptyParam) {
            this.discounts =
                new ArrayList<InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount>();
          }
          ((List<InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount>) this.discounts)
              .add(element);
          return this;
        }

        /**
         * Add all elements to `discounts` list. A list is initialized for the first `add/addAll`
         * call, and subsequent calls adds additional elements to the original list. See {@link
         * InvoiceCreatePreviewParams.SubscriptionDetails.Item#discounts} for the field
         * documentation.
         */
        @SuppressWarnings("unchecked")
        public Builder addAllDiscount(
            List<InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount> elements) {
          if (this.discounts == null || this.discounts instanceof EmptyParam) {
            this.discounts =
                new ArrayList<InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount>();
          }
          ((List<InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount>) this.discounts)
              .addAll(elements);
          return this;
        }

        /** The coupons to redeem into discounts for the subscription item. */
        public Builder setDiscounts(EmptyParam discounts) {
          this.discounts = discounts;
          return this;
        }

        /** The coupons to redeem into discounts for the subscription item. */
        public Builder setDiscounts(
            List<InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount> discounts) {
          this.discounts = discounts;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link InvoiceCreatePreviewParams.SubscriptionDetails.Item#extraParams} for the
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
         * map. See {@link InvoiceCreatePreviewParams.SubscriptionDetails.Item#extraParams} for the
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
         * Subscription item to update. If you omit {@code id}, the API adds a new subscription item
         * rather than updating the existing one. See <a
         * href="https://docs.stripe.com/billing/subscriptions/change-price#changing">Changing a
         * subscription's price</a>.
         */
        public Builder setId(String id) {
          this.id = id;
          return this;
        }

        /**
         * Add a key/value pair to `metadata` map. A map is initialized for the first `put/putAll`
         * call, and subsequent calls add additional key/value pairs to the original map. See {@link
         * InvoiceCreatePreviewParams.SubscriptionDetails.Item#metadata} for the field
         * documentation.
         */
        @SuppressWarnings("unchecked")
        public Builder putMetadata(String key, String value) {
          if (this.metadata == null || this.metadata instanceof EmptyParam) {
            this.metadata = new HashMap<String, String>();
          }
          ((Map<String, String>) this.metadata).put(key, value);
          return this;
        }

        /**
         * Add all map key/value pairs to `metadata` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link InvoiceCreatePreviewParams.SubscriptionDetails.Item#metadata} for the
         * field documentation.
         */
        @SuppressWarnings("unchecked")
        public Builder putAllMetadata(Map<String, String> map) {
          if (this.metadata == null || this.metadata instanceof EmptyParam) {
            this.metadata = new HashMap<String, String>();
          }
          ((Map<String, String>) this.metadata).putAll(map);
          return this;
        }

        /**
         * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can
         * attach to an object. This can be useful for storing additional information about the
         * object in a structured format. Individual keys can be unset by posting an empty value to
         * them. All keys can be unset by posting an empty value to {@code metadata}.
         */
        public Builder setMetadata(EmptyParam metadata) {
          this.metadata = metadata;
          return this;
        }

        /**
         * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can
         * attach to an object. This can be useful for storing additional information about the
         * object in a structured format. Individual keys can be unset by posting an empty value to
         * them. All keys can be unset by posting an empty value to {@code metadata}.
         */
        public Builder setMetadata(Map<String, String> metadata) {
          this.metadata = metadata;
          return this;
        }

        /** Plan ID for this item, as a string. */
        public Builder setPlan(String plan) {
          this.plan = plan;
          return this;
        }

        /**
         * The ID of the price object. You can use either {@code price} or {@code price_data}, but
         * not both, to set or change this item's price. If you're updating an existing item without
         * changing its price, omit both. When changing a subscription item's price, {@code
         * quantity} is set to 1 unless a {@code quantity} parameter is provided.
         */
        public Builder setPrice(String price) {
          this.price = price;
          return this;
        }

        /**
         * Data used to generate a new <a href="https://docs.stripe.com/api/prices">Price</a> object
         * inline. You can use either {@code price} or {@code price_data}, but not both, to set or
         * change this item's price. If you're updating an existing item without changing its price,
         * omit both.
         */
        public Builder setPriceData(
            InvoiceCreatePreviewParams.SubscriptionDetails.Item.PriceData priceData) {
          this.priceData = priceData;
          return this;
        }

        /** Quantity for this item. */
        public Builder setQuantity(Long quantity) {
          this.quantity = quantity;
          return this;
        }

        /**
         * Add an element to `taxRates` list. A list is initialized for the first `add/addAll` call,
         * and subsequent calls adds additional elements to the original list. See {@link
         * InvoiceCreatePreviewParams.SubscriptionDetails.Item#taxRates} for the field
         * documentation.
         */
        @SuppressWarnings("unchecked")
        public Builder addTaxRate(String element) {
          if (this.taxRates == null || this.taxRates instanceof EmptyParam) {
            this.taxRates = new ArrayList<String>();
          }
          ((List<String>) this.taxRates).add(element);
          return this;
        }

        /**
         * Add all elements to `taxRates` list. A list is initialized for the first `add/addAll`
         * call, and subsequent calls adds additional elements to the original list. See {@link
         * InvoiceCreatePreviewParams.SubscriptionDetails.Item#taxRates} for the field
         * documentation.
         */
        @SuppressWarnings("unchecked")
        public Builder addAllTaxRate(List<String> elements) {
          if (this.taxRates == null || this.taxRates instanceof EmptyParam) {
            this.taxRates = new ArrayList<String>();
          }
          ((List<String>) this.taxRates).addAll(elements);
          return this;
        }

        /**
         * A list of <a href="https://docs.stripe.com/api/tax_rates">Tax Rate</a> ids. These Tax
         * Rates will override the <a
         * href="https://docs.stripe.com/api/subscriptions/create#create_subscription-default_tax_rates">{@code
         * default_tax_rates}</a> on the Subscription. When updating, pass an empty string to remove
         * previously-defined tax rates.
         */
        public Builder setTaxRates(EmptyParam taxRates) {
          this.taxRates = taxRates;
          return this;
        }

        /**
         * A list of <a href="https://docs.stripe.com/api/tax_rates">Tax Rate</a> ids. These Tax
         * Rates will override the <a
         * href="https://docs.stripe.com/api/subscriptions/create#create_subscription-default_tax_rates">{@code
         * default_tax_rates}</a> on the Subscription. When updating, pass an empty string to remove
         * previously-defined tax rates.
         */
        public Builder setTaxRates(List<String> taxRates) {
          this.taxRates = taxRates;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class BillingThresholds {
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
         * <strong>Required.</strong> Number of units that meets the billing threshold to advance
         * the subscription to a new billing period (e.g., it takes 10 $5 units to meet a $50 <a
         * href="https://docs.stripe.com/api/subscriptions/update#update_subscription-billing_thresholds-amount_gte">monetary
         * threshold</a>)
         */
        @SerializedName("usage_gte")
        Long usageGte;

        private BillingThresholds(Map<String, Object> extraParams, Long usageGte) {
          this.extraParams = extraParams;
          this.usageGte = usageGte;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private Long usageGte;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.SubscriptionDetails.Item.BillingThresholds build() {
            return new InvoiceCreatePreviewParams.SubscriptionDetails.Item.BillingThresholds(
                this.extraParams, this.usageGte);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.SubscriptionDetails.Item.BillingThresholds#extraParams} for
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
           * map. See {@link
           * InvoiceCreatePreviewParams.SubscriptionDetails.Item.BillingThresholds#extraParams} for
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
           * <strong>Required.</strong> Number of units that meets the billing threshold to advance
           * the subscription to a new billing period (e.g., it takes 10 $5 units to meet a $50 <a
           * href="https://docs.stripe.com/api/subscriptions/update#update_subscription-billing_thresholds-amount_gte">monetary
           * threshold</a>)
           */
          public Builder setUsageGte(Long usageGte) {
            this.usageGte = usageGte;
            return this;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class CurrentTrial {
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
         * Unix timestamp representing the end of the trial offer period. Required when the trial
         * offer has {@code duration.type=timestamp}. Cannot be specified when {@code
         * duration.type=relative}.
         */
        @SerializedName("trial_end")
        Long trialEnd;

        /**
         * <strong>Required.</strong> The ID of the trial offer to apply to the subscription item.
         */
        @SerializedName("trial_offer")
        String trialOffer;

        private CurrentTrial(Map<String, Object> extraParams, Long trialEnd, String trialOffer) {
          this.extraParams = extraParams;
          this.trialEnd = trialEnd;
          this.trialOffer = trialOffer;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private Long trialEnd;

          private String trialOffer;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.SubscriptionDetails.Item.CurrentTrial build() {
            return new InvoiceCreatePreviewParams.SubscriptionDetails.Item.CurrentTrial(
                this.extraParams, this.trialEnd, this.trialOffer);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.SubscriptionDetails.Item.CurrentTrial#extraParams} for the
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
           * map. See {@link
           * InvoiceCreatePreviewParams.SubscriptionDetails.Item.CurrentTrial#extraParams} for the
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
           * Unix timestamp representing the end of the trial offer period. Required when the trial
           * offer has {@code duration.type=timestamp}. Cannot be specified when {@code
           * duration.type=relative}.
           */
          public Builder setTrialEnd(Long trialEnd) {
            this.trialEnd = trialEnd;
            return this;
          }

          /**
           * <strong>Required.</strong> The ID of the trial offer to apply to the subscription item.
           */
          public Builder setTrialOffer(String trialOffer) {
            this.trialOffer = trialOffer;
            return this;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Discount {
        /** ID of the coupon to create a new discount for. */
        @SerializedName("coupon")
        String coupon;

        /** ID of an existing discount on the object (or one of its ancestors) to reuse. */
        @SerializedName("discount")
        String discount;

        /** Details to determine how long the discount should be applied for. */
        @SerializedName("discount_end")
        DiscountEnd discountEnd;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** ID of the promotion code to create a new discount for. */
        @SerializedName("promotion_code")
        String promotionCode;

        /** Settings for discount application including service period anchoring. */
        @SerializedName("settings")
        Settings settings;

        private Discount(
            String coupon,
            String discount,
            DiscountEnd discountEnd,
            Map<String, Object> extraParams,
            String promotionCode,
            Settings settings) {
          this.coupon = coupon;
          this.discount = discount;
          this.discountEnd = discountEnd;
          this.extraParams = extraParams;
          this.promotionCode = promotionCode;
          this.settings = settings;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private String coupon;

          private String discount;

          private DiscountEnd discountEnd;

          private Map<String, Object> extraParams;

          private String promotionCode;

          private Settings settings;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount build() {
            return new InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount(
                this.coupon,
                this.discount,
                this.discountEnd,
                this.extraParams,
                this.promotionCode,
                this.settings);
          }

          /** ID of the coupon to create a new discount for. */
          public Builder setCoupon(String coupon) {
            this.coupon = coupon;
            return this;
          }

          /** ID of an existing discount on the object (or one of its ancestors) to reuse. */
          public Builder setDiscount(String discount) {
            this.discount = discount;
            return this;
          }

          /** Details to determine how long the discount should be applied for. */
          public Builder setDiscountEnd(
              InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.DiscountEnd
                  discountEnd) {
            this.discountEnd = discountEnd;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount#extraParams} for the field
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
           * InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount#extraParams} for the field
           * documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** ID of the promotion code to create a new discount for. */
          public Builder setPromotionCode(String promotionCode) {
            this.promotionCode = promotionCode;
            return this;
          }

          /** Settings for discount application including service period anchoring. */
          public Builder setSettings(
              InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.Settings settings) {
            this.settings = settings;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class DiscountEnd {
          /** Time span for the redeemed discount. */
          @SerializedName("duration")
          Duration duration;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** A precise Unix timestamp for the discount to end. Must be in the future. */
          @SerializedName("timestamp")
          Long timestamp;

          /**
           * <strong>Required.</strong> The type of calculation made to determine when the discount
           * ends.
           */
          @SerializedName("type")
          Type type;

          private DiscountEnd(
              Duration duration, Map<String, Object> extraParams, Long timestamp, Type type) {
            this.duration = duration;
            this.extraParams = extraParams;
            this.timestamp = timestamp;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Duration duration;

            private Map<String, Object> extraParams;

            private Long timestamp;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.DiscountEnd
                build() {
              return new InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.DiscountEnd(
                  this.duration, this.extraParams, this.timestamp, this.type);
            }

            /** Time span for the redeemed discount. */
            public Builder setDuration(
                InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.DiscountEnd.Duration
                    duration) {
              this.duration = duration;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.DiscountEnd#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.DiscountEnd#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** A precise Unix timestamp for the discount to end. Must be in the future. */
            public Builder setTimestamp(Long timestamp) {
              this.timestamp = timestamp;
              return this;
            }

            /**
             * <strong>Required.</strong> The type of calculation made to determine when the
             * discount ends.
             */
            public Builder setType(
                InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.DiscountEnd.Type
                    type) {
              this.type = type;
              return this;
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class Duration {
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
             * <strong>Required.</strong> Specifies a type of interval unit. Either {@code day},
             * {@code week}, {@code month} or {@code year}.
             */
            @SerializedName("interval")
            Interval interval;

            /**
             * <strong>Required.</strong> The number of intervals, as an whole number greater than
             * 0. Stripe multiplies this by the interval type to get the overall duration.
             */
            @SerializedName("interval_count")
            Long intervalCount;

            private Duration(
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
              public InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.DiscountEnd
                      .Duration
                  build() {
                return new InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.DiscountEnd
                    .Duration(this.extraParams, this.interval, this.intervalCount);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.DiscountEnd.Duration#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.DiscountEnd.Duration#extraParams}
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
               * <strong>Required.</strong> Specifies a type of interval unit. Either {@code day},
               * {@code week}, {@code month} or {@code year}.
               */
              public Builder setInterval(
                  InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.DiscountEnd.Duration
                          .Interval
                      interval) {
                this.interval = interval;
                return this;
              }

              /**
               * <strong>Required.</strong> The number of intervals, as an whole number greater than
               * 0. Stripe multiplies this by the interval type to get the overall duration.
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

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("duration")
            DURATION("duration"),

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
        public static class Settings {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** Configures service period cycle anchoring. */
          @SerializedName("service_period_anchor_config")
          ServicePeriodAnchorConfig servicePeriodAnchorConfig;

          /**
           * The start date of the discount's service period when applying a coupon or promotion
           * code with a service period duration. Defaults to {@code now} if omitted.
           */
          @SerializedName("start_date")
          StartDate startDate;

          private Settings(
              Map<String, Object> extraParams,
              ServicePeriodAnchorConfig servicePeriodAnchorConfig,
              StartDate startDate) {
            this.extraParams = extraParams;
            this.servicePeriodAnchorConfig = servicePeriodAnchorConfig;
            this.startDate = startDate;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private ServicePeriodAnchorConfig servicePeriodAnchorConfig;

            private StartDate startDate;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.Settings build() {
              return new InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.Settings(
                  this.extraParams, this.servicePeriodAnchorConfig, this.startDate);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.Settings#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.Settings#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** Configures service period cycle anchoring. */
            public Builder setServicePeriodAnchorConfig(
                InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.Settings
                        .ServicePeriodAnchorConfig
                    servicePeriodAnchorConfig) {
              this.servicePeriodAnchorConfig = servicePeriodAnchorConfig;
              return this;
            }

            /**
             * The start date of the discount's service period when applying a coupon or promotion
             * code with a service period duration. Defaults to {@code now} if omitted.
             */
            public Builder setStartDate(
                InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.Settings.StartDate
                    startDate) {
              this.startDate = startDate;
              return this;
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class ServicePeriodAnchorConfig {
            /**
             * Anchor the service period to a custom date. Type must be {@code custom} to specify.
             */
            @SerializedName("custom")
            Custom custom;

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
             * The type of service period anchor config. Defaults to {@code
             * subscription_service_cycle_anchor} if omitted.
             */
            @SerializedName("type")
            Type type;

            private ServicePeriodAnchorConfig(
                Custom custom, Map<String, Object> extraParams, Type type) {
              this.custom = custom;
              this.extraParams = extraParams;
              this.type = type;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private Custom custom;

              private Map<String, Object> extraParams;

              private Type type;

              /** Finalize and obtain parameter instance from this builder. */
              public InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.Settings
                      .ServicePeriodAnchorConfig
                  build() {
                return new InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.Settings
                    .ServicePeriodAnchorConfig(this.custom, this.extraParams, this.type);
              }

              /**
               * Anchor the service period to a custom date. Type must be {@code custom} to specify.
               */
              public Builder setCustom(
                  InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.Settings
                          .ServicePeriodAnchorConfig.Custom
                      custom) {
                this.custom = custom;
                return this;
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.Settings.ServicePeriodAnchorConfig#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.Settings.ServicePeriodAnchorConfig#extraParams}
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
               * The type of service period anchor config. Defaults to {@code
               * subscription_service_cycle_anchor} if omitted.
               */
              public Builder setType(
                  InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.Settings
                          .ServicePeriodAnchorConfig.Type
                      type) {
                this.type = type;
                return this;
              }
            }

            @Getter
            @EqualsAndHashCode(callSuper = false)
            public static class Custom {
              /**
               * <strong>Required.</strong> The day of the month the anchor should be. Ranges from 1
               * to 31.
               */
              @SerializedName("day_of_month")
              Long dayOfMonth;

              /**
               * Map of extra parameters for custom features not available in this client library.
               * The content in this map is not serialized under this field's
               * {@code @SerializedName} value. Instead, each key/value pair is serialized as if the
               * key is a root-level field (serialized) name in this param object. Effectively, this
               * map is flattened to its parent instance.
               */
              @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
              Map<String, Object> extraParams;

              /** The hour of the day the anchor should be. Ranges from 0 to 23. */
              @SerializedName("hour")
              Long hour;

              /** The minute of the hour the anchor should be. Ranges from 0 to 59. */
              @SerializedName("minute")
              Long minute;

              /** The month to start full cycle periods. Ranges from 1 to 12. */
              @SerializedName("month")
              Long month;

              /** The second of the minute the anchor should be. Ranges from 0 to 59. */
              @SerializedName("second")
              Long second;

              private Custom(
                  Long dayOfMonth,
                  Map<String, Object> extraParams,
                  Long hour,
                  Long minute,
                  Long month,
                  Long second) {
                this.dayOfMonth = dayOfMonth;
                this.extraParams = extraParams;
                this.hour = hour;
                this.minute = minute;
                this.month = month;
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

                private Long month;

                private Long second;

                /** Finalize and obtain parameter instance from this builder. */
                public InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.Settings
                        .ServicePeriodAnchorConfig.Custom
                    build() {
                  return new InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.Settings
                      .ServicePeriodAnchorConfig.Custom(
                      this.dayOfMonth,
                      this.extraParams,
                      this.hour,
                      this.minute,
                      this.month,
                      this.second);
                }

                /**
                 * <strong>Required.</strong> The day of the month the anchor should be. Ranges from
                 * 1 to 31.
                 */
                public Builder setDayOfMonth(Long dayOfMonth) {
                  this.dayOfMonth = dayOfMonth;
                  return this;
                }

                /**
                 * Add a key/value pair to `extraParams` map. A map is initialized for the first
                 * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                 * original map. See {@link
                 * InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.Settings.ServicePeriodAnchorConfig.Custom#extraParams}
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
                 * Add all map key/value pairs to `extraParams` map. A map is initialized for the
                 * first `put/putAll` call, and subsequent calls add additional key/value pairs to
                 * the original map. See {@link
                 * InvoiceCreatePreviewParams.SubscriptionDetails.Item.Discount.Settings.ServicePeriodAnchorConfig.Custom#extraParams}
                 * for the field documentation.
                 */
                public Builder putAllExtraParam(Map<String, Object> map) {
                  if (this.extraParams == null) {
                    this.extraParams = new HashMap<>();
                  }
                  this.extraParams.putAll(map);
                  return this;
                }

                /** The hour of the day the anchor should be. Ranges from 0 to 23. */
                public Builder setHour(Long hour) {
                  this.hour = hour;
                  return this;
                }

                /** The minute of the hour the anchor should be. Ranges from 0 to 59. */
                public Builder setMinute(Long minute) {
                  this.minute = minute;
                  return this;
                }

                /** The month to start full cycle periods. Ranges from 1 to 12. */
                public Builder setMonth(Long month) {
                  this.month = month;
                  return this;
                }

                /** The second of the minute the anchor should be. Ranges from 0 to 59. */
                public Builder setSecond(Long second) {
                  this.second = second;
                  return this;
                }
              }
            }

            public enum Type implements ApiRequestParams.EnumParam {
              @SerializedName("custom")
              CUSTOM("custom"),

              @SerializedName("subscription_service_cycle_anchor")
              SUBSCRIPTION_SERVICE_CYCLE_ANCHOR("subscription_service_cycle_anchor");

              @Getter(onMethod_ = {@Override})
              private final String value;

              Type(String value) {
                this.value = value;
              }
            }
          }

          public enum StartDate implements ApiRequestParams.EnumParam {
            @SerializedName("current_period_end")
            CURRENT_PERIOD_END("current_period_end"),

            @SerializedName("current_period_start")
            CURRENT_PERIOD_START("current_period_start"),

            @SerializedName("now")
            NOW("now");

            @Getter(onMethod_ = {@Override})
            private final String value;

            StartDate(String value) {
              this.value = value;
            }
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class PriceData {
        /**
         * <strong>Required.</strong> Three-letter <a
         * href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency code</a>, in
         * lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported currency</a>.
         */
        @SerializedName("currency")
        String currency;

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
         * <strong>Required.</strong> The ID of the <a
         * href="https://docs.stripe.com/api/products">Product</a> that this <a
         * href="https://docs.stripe.com/api/prices">Price</a> will belong to.
         */
        @SerializedName("product")
        String product;

        /**
         * <strong>Required.</strong> The recurring components of a price such as {@code interval}
         * and {@code interval_count}.
         */
        @SerializedName("recurring")
        Recurring recurring;

        /**
         * Only required if a <a
         * href="https://docs.stripe.com/tax/products-prices-tax-codes-tax-behavior#set-default-tax-behavior">default
         * tax behavior</a> was not provided in the Stripe Tax settings. Specifies whether the price
         * is considered inclusive of taxes or exclusive of taxes. One of {@code inclusive}, {@code
         * exclusive}, or {@code unspecified}. Once specified as either {@code inclusive} or {@code
         * exclusive}, it cannot be changed.
         */
        @SerializedName("tax_behavior")
        TaxBehavior taxBehavior;

        /**
         * A positive integer in cents (or local equivalent) (or 0 for a free price) representing
         * how much to charge.
         */
        @SerializedName("unit_amount")
        Long unitAmount;

        /**
         * Same as {@code unit_amount}, but accepts a decimal value in cents (or local equivalent)
         * with at most 12 decimal places. Only one of {@code unit_amount} and {@code
         * unit_amount_decimal} can be set.
         */
        @SerializedName("unit_amount_decimal")
        BigDecimal unitAmountDecimal;

        private PriceData(
            String currency,
            Map<String, Object> extraParams,
            String product,
            Recurring recurring,
            TaxBehavior taxBehavior,
            Long unitAmount,
            BigDecimal unitAmountDecimal) {
          this.currency = currency;
          this.extraParams = extraParams;
          this.product = product;
          this.recurring = recurring;
          this.taxBehavior = taxBehavior;
          this.unitAmount = unitAmount;
          this.unitAmountDecimal = unitAmountDecimal;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private String currency;

          private Map<String, Object> extraParams;

          private String product;

          private Recurring recurring;

          private TaxBehavior taxBehavior;

          private Long unitAmount;

          private BigDecimal unitAmountDecimal;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.SubscriptionDetails.Item.PriceData build() {
            return new InvoiceCreatePreviewParams.SubscriptionDetails.Item.PriceData(
                this.currency,
                this.extraParams,
                this.product,
                this.recurring,
                this.taxBehavior,
                this.unitAmount,
                this.unitAmountDecimal);
          }

          /**
           * <strong>Required.</strong> Three-letter <a
           * href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency code</a>, in
           * lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported
           * currency</a>.
           */
          public Builder setCurrency(String currency) {
            this.currency = currency;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.SubscriptionDetails.Item.PriceData#extraParams} for the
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
           * map. See {@link
           * InvoiceCreatePreviewParams.SubscriptionDetails.Item.PriceData#extraParams} for the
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
           * <strong>Required.</strong> The ID of the <a
           * href="https://docs.stripe.com/api/products">Product</a> that this <a
           * href="https://docs.stripe.com/api/prices">Price</a> will belong to.
           */
          public Builder setProduct(String product) {
            this.product = product;
            return this;
          }

          /**
           * <strong>Required.</strong> The recurring components of a price such as {@code interval}
           * and {@code interval_count}.
           */
          public Builder setRecurring(
              InvoiceCreatePreviewParams.SubscriptionDetails.Item.PriceData.Recurring recurring) {
            this.recurring = recurring;
            return this;
          }

          /**
           * Only required if a <a
           * href="https://docs.stripe.com/tax/products-prices-tax-codes-tax-behavior#set-default-tax-behavior">default
           * tax behavior</a> was not provided in the Stripe Tax settings. Specifies whether the
           * price is considered inclusive of taxes or exclusive of taxes. One of {@code inclusive},
           * {@code exclusive}, or {@code unspecified}. Once specified as either {@code inclusive}
           * or {@code exclusive}, it cannot be changed.
           */
          public Builder setTaxBehavior(
              InvoiceCreatePreviewParams.SubscriptionDetails.Item.PriceData.TaxBehavior
                  taxBehavior) {
            this.taxBehavior = taxBehavior;
            return this;
          }

          /**
           * A positive integer in cents (or local equivalent) (or 0 for a free price) representing
           * how much to charge.
           */
          public Builder setUnitAmount(Long unitAmount) {
            this.unitAmount = unitAmount;
            return this;
          }

          /**
           * Same as {@code unit_amount}, but accepts a decimal value in cents (or local equivalent)
           * with at most 12 decimal places. Only one of {@code unit_amount} and {@code
           * unit_amount_decimal} can be set.
           */
          public Builder setUnitAmountDecimal(BigDecimal unitAmountDecimal) {
            this.unitAmountDecimal = unitAmountDecimal;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Recurring {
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
           * <strong>Required.</strong> Specifies billing frequency. Either {@code day}, {@code
           * week}, {@code month} or {@code year}.
           */
          @SerializedName("interval")
          Interval interval;

          /**
           * The number of intervals between subscription billings. For example, {@code
           * interval=month} and {@code interval_count=3} bills every 3 months. Maximum of three
           * years interval allowed (3 years, 36 months, or 156 weeks).
           */
          @SerializedName("interval_count")
          Long intervalCount;

          private Recurring(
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
            public InvoiceCreatePreviewParams.SubscriptionDetails.Item.PriceData.Recurring build() {
              return new InvoiceCreatePreviewParams.SubscriptionDetails.Item.PriceData.Recurring(
                  this.extraParams, this.interval, this.intervalCount);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.SubscriptionDetails.Item.PriceData.Recurring#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.SubscriptionDetails.Item.PriceData.Recurring#extraParams}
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
             * <strong>Required.</strong> Specifies billing frequency. Either {@code day}, {@code
             * week}, {@code month} or {@code year}.
             */
            public Builder setInterval(
                InvoiceCreatePreviewParams.SubscriptionDetails.Item.PriceData.Recurring.Interval
                    interval) {
              this.interval = interval;
              return this;
            }

            /**
             * The number of intervals between subscription billings. For example, {@code
             * interval=month} and {@code interval_count=3} bills every 3 months. Maximum of three
             * years interval allowed (3 years, 36 months, or 156 weeks).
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

        public enum TaxBehavior implements ApiRequestParams.EnumParam {
          @SerializedName("exclusive")
          EXCLUSIVE("exclusive"),

          @SerializedName("inclusive")
          INCLUSIVE("inclusive"),

          @SerializedName("unspecified")
          UNSPECIFIED("unspecified");

          @Getter(onMethod_ = {@Override})
          private final String value;

          TaxBehavior(String value) {
            this.value = value;
          }
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Pause {
      /** Controls what to bill for when pausing the subscription. */
      @SerializedName("bill_for")
      BillFor billFor;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * Determines how to handle debits and credits when pausing. Defaults to {@code
       * pending_invoice_item}.
       */
      @SerializedName("invoicing_behavior")
      InvoicingBehavior invoicingBehavior;

      /** The type of pause to apply. Defaults to {@code subscription}. */
      @SerializedName("type")
      Type type;

      private Pause(
          BillFor billFor,
          Map<String, Object> extraParams,
          InvoicingBehavior invoicingBehavior,
          Type type) {
        this.billFor = billFor;
        this.extraParams = extraParams;
        this.invoicingBehavior = invoicingBehavior;
        this.type = type;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private BillFor billFor;

        private Map<String, Object> extraParams;

        private InvoicingBehavior invoicingBehavior;

        private Type type;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceCreatePreviewParams.SubscriptionDetails.Pause build() {
          return new InvoiceCreatePreviewParams.SubscriptionDetails.Pause(
              this.billFor, this.extraParams, this.invoicingBehavior, this.type);
        }

        /** Controls what to bill for when pausing the subscription. */
        public Builder setBillFor(
            InvoiceCreatePreviewParams.SubscriptionDetails.Pause.BillFor billFor) {
          this.billFor = billFor;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link InvoiceCreatePreviewParams.SubscriptionDetails.Pause#extraParams} for the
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
         * map. See {@link InvoiceCreatePreviewParams.SubscriptionDetails.Pause#extraParams} for the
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
         * Determines how to handle debits and credits when pausing. Defaults to {@code
         * pending_invoice_item}.
         */
        public Builder setInvoicingBehavior(
            InvoiceCreatePreviewParams.SubscriptionDetails.Pause.InvoicingBehavior
                invoicingBehavior) {
          this.invoicingBehavior = invoicingBehavior;
          return this;
        }

        /** The type of pause to apply. Defaults to {@code subscription}. */
        public Builder setType(InvoiceCreatePreviewParams.SubscriptionDetails.Pause.Type type) {
          this.type = type;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class BillFor {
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
         * Controls when to bill for metered usage in the current period. Defaults to {@code { type:
         * "now" }}.
         */
        @SerializedName("outstanding_usage_through")
        OutstandingUsageThrough outstandingUsageThrough;

        /**
         * Controls when to credit for unused time on licensed items. Defaults to {@code { type:
         * "now" }}.
         */
        @SerializedName("unused_time_from")
        UnusedTimeFrom unusedTimeFrom;

        private BillFor(
            Map<String, Object> extraParams,
            OutstandingUsageThrough outstandingUsageThrough,
            UnusedTimeFrom unusedTimeFrom) {
          this.extraParams = extraParams;
          this.outstandingUsageThrough = outstandingUsageThrough;
          this.unusedTimeFrom = unusedTimeFrom;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private OutstandingUsageThrough outstandingUsageThrough;

          private UnusedTimeFrom unusedTimeFrom;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceCreatePreviewParams.SubscriptionDetails.Pause.BillFor build() {
            return new InvoiceCreatePreviewParams.SubscriptionDetails.Pause.BillFor(
                this.extraParams, this.outstandingUsageThrough, this.unusedTimeFrom);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceCreatePreviewParams.SubscriptionDetails.Pause.BillFor#extraParams} for the field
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
           * InvoiceCreatePreviewParams.SubscriptionDetails.Pause.BillFor#extraParams} for the field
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
           * Controls when to bill for metered usage in the current period. Defaults to {@code {
           * type: "now" }}.
           */
          public Builder setOutstandingUsageThrough(
              InvoiceCreatePreviewParams.SubscriptionDetails.Pause.BillFor.OutstandingUsageThrough
                  outstandingUsageThrough) {
            this.outstandingUsageThrough = outstandingUsageThrough;
            return this;
          }

          /**
           * Controls when to credit for unused time on licensed items. Defaults to {@code { type:
           * "now" }}.
           */
          public Builder setUnusedTimeFrom(
              InvoiceCreatePreviewParams.SubscriptionDetails.Pause.BillFor.UnusedTimeFrom
                  unusedTimeFrom) {
            this.unusedTimeFrom = unusedTimeFrom;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class OutstandingUsageThrough {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> When to bill metered usage in the current period. */
          @SerializedName("type")
          Type type;

          private OutstandingUsageThrough(Map<String, Object> extraParams, Type type) {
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
            public InvoiceCreatePreviewParams.SubscriptionDetails.Pause.BillFor
                    .OutstandingUsageThrough
                build() {
              return new InvoiceCreatePreviewParams.SubscriptionDetails.Pause.BillFor
                  .OutstandingUsageThrough(this.extraParams, this.type);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.SubscriptionDetails.Pause.BillFor.OutstandingUsageThrough#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.SubscriptionDetails.Pause.BillFor.OutstandingUsageThrough#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> When to bill metered usage in the current period. */
            public Builder setType(
                InvoiceCreatePreviewParams.SubscriptionDetails.Pause.BillFor.OutstandingUsageThrough
                        .Type
                    type) {
              this.type = type;
              return this;
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("none")
            NONE("none"),

            @SerializedName("now")
            NOW("now");

            @Getter(onMethod_ = {@Override})
            private final String value;

            Type(String value) {
              this.value = value;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class UnusedTimeFrom {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> When to credit for unused time. */
          @SerializedName("type")
          Type type;

          private UnusedTimeFrom(Map<String, Object> extraParams, Type type) {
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
            public InvoiceCreatePreviewParams.SubscriptionDetails.Pause.BillFor.UnusedTimeFrom
                build() {
              return new InvoiceCreatePreviewParams.SubscriptionDetails.Pause.BillFor
                  .UnusedTimeFrom(this.extraParams, this.type);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.SubscriptionDetails.Pause.BillFor.UnusedTimeFrom#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceCreatePreviewParams.SubscriptionDetails.Pause.BillFor.UnusedTimeFrom#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> When to credit for unused time. */
            public Builder setType(
                InvoiceCreatePreviewParams.SubscriptionDetails.Pause.BillFor.UnusedTimeFrom.Type
                    type) {
              this.type = type;
              return this;
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("item_current_period_start")
            ITEM_CURRENT_PERIOD_START("item_current_period_start"),

            @SerializedName("none")
            NONE("none"),

            @SerializedName("now")
            NOW("now");

            @Getter(onMethod_ = {@Override})
            private final String value;

            Type(String value) {
              this.value = value;
            }
          }
        }
      }

      public enum InvoicingBehavior implements ApiRequestParams.EnumParam {
        @SerializedName("invoice")
        INVOICE("invoice"),

        @SerializedName("pending_invoice_item")
        PENDING_INVOICE_ITEM("pending_invoice_item");

        @Getter(onMethod_ = {@Override})
        private final String value;

        InvoicingBehavior(String value) {
          this.value = value;
        }
      }

      public enum Type implements ApiRequestParams.EnumParam {
        @SerializedName("subscription")
        SUBSCRIPTION("subscription");

        @Getter(onMethod_ = {@Override})
        private final String value;

        Type(String value) {
          this.value = value;
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Prebilling {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * <strong>Required.</strong> This is used to determine the number of billing cycles to
       * prebill.
       */
      @SerializedName("iterations")
      Long iterations;

      private Prebilling(Map<String, Object> extraParams, Long iterations) {
        this.extraParams = extraParams;
        this.iterations = iterations;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private Long iterations;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceCreatePreviewParams.SubscriptionDetails.Prebilling build() {
          return new InvoiceCreatePreviewParams.SubscriptionDetails.Prebilling(
              this.extraParams, this.iterations);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link InvoiceCreatePreviewParams.SubscriptionDetails.Prebilling#extraParams}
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
         * map. See {@link InvoiceCreatePreviewParams.SubscriptionDetails.Prebilling#extraParams}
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
         * <strong>Required.</strong> This is used to determine the number of billing cycles to
         * prebill.
         */
        public Builder setIterations(Long iterations) {
          this.iterations = iterations;
          return this;
        }
      }
    }

    public enum CancelAt implements ApiRequestParams.EnumParam {
      @SerializedName("max_billed_until")
      MAX_BILLED_UNTIL("max_billed_until"),

      @SerializedName("max_period_end")
      MAX_PERIOD_END("max_period_end"),

      @SerializedName("min_period_end")
      MIN_PERIOD_END("min_period_end");

      @Getter(onMethod_ = {@Override})
      private final String value;

      CancelAt(String value) {
        this.value = value;
      }
    }

    public enum ProrationBehavior implements ApiRequestParams.EnumParam {
      @SerializedName("always_invoice")
      ALWAYS_INVOICE("always_invoice"),

      @SerializedName("create_prorations")
      CREATE_PRORATIONS("create_prorations"),

      @SerializedName("none")
      NONE("none");

      @Getter(onMethod_ = {@Override})
      private final String value;

      ProrationBehavior(String value) {
        this.value = value;
      }
    }

    public enum ResumeAt implements ApiRequestParams.EnumParam {
      @SerializedName("now")
      NOW("now");

      @Getter(onMethod_ = {@Override})
      private final String value;

      ResumeAt(String value) {
        this.value = value;
      }
    }

    public enum TrialEnd implements ApiRequestParams.EnumParam {
      @SerializedName("now")
      NOW("now");

      @Getter(onMethod_ = {@Override})
      private final String value;

      TrialEnd(String value) {
        this.value = value;
      }
    }
  }

  public enum PreviewMode implements ApiRequestParams.EnumParam {
    @SerializedName("next")
    NEXT("next"),

    @SerializedName("recurring")
    RECURRING("recurring");

    @Getter(onMethod_ = {@Override})
    private final String value;

    PreviewMode(String value) {
      this.value = value;
    }
  }
}
