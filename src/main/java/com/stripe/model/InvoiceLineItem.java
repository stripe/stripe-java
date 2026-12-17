// File generated from our OpenAPI spec
package com.stripe.model;

import com.google.gson.annotations.SerializedName;
import com.stripe.exception.StripeException;
import com.stripe.model.billing.CreditBalanceTransaction;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.param.InvoiceLineItemUpdateParams;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * Invoice Line Items represent the individual lines within an <a
 * href="https://docs.stripe.com/api/invoices">invoice</a> and only exist within the context of an
 * invoice.
 *
 * <p>Each line item is backed by either an <a
 * href="https://docs.stripe.com/api/invoiceitems">invoice item</a> or a <a
 * href="https://docs.stripe.com/api/subscription_items">subscription item</a>.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class InvoiceLineItem extends ApiResource implements HasId, MetadataStore<InvoiceLineItem> {
  /** The amount, in cents (or local equivalent). */
  @SerializedName("amount")
  Long amount;

  /**
   * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency code</a>,
   * in lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported currency</a>.
   */
  @SerializedName("currency")
  String currency;

  /** An arbitrary string attached to the object. Often useful for displaying to users. */
  @SerializedName("description")
  String description;

  /** The amount of discount calculated per discount for this line item. */
  @SerializedName("discount_amounts")
  List<InvoiceLineItem.DiscountAmount> discountAmounts;

  /** If true, discounts will apply to this line item. Always false for prorations. */
  @SerializedName("discountable")
  Boolean discountable;

  /**
   * The discounts applied to the invoice line item. Line item discounts are applied before invoice
   * discounts. Use {@code expand[]=discounts} to expand each discount.
   */
  @SerializedName("discounts")
  List<ExpandableField<Discount>> discounts;

  /** Unique identifier for the object. */
  @Getter(onMethod_ = {@Override})
  @SerializedName("id")
  String id;

  /** The ID of the invoice that contains this line item. */
  @SerializedName("invoice")
  String invoice;

  /**
   * If the object exists in live mode, the value is {@code true}. Otherwise, the value is {@code
   * false}, including for objects in a sandbox.
   */
  @SerializedName("livemode")
  Boolean livemode;

  /** The amount of margin calculated per margin for this line item. */
  @SerializedName("margin_amounts")
  List<InvoiceLineItem.MarginAmount> marginAmounts;

  /**
   * The margins applied to the line item. When set, the {@code default_margins} on the invoice do
   * not apply to the line item. Use {@code expand[]=margins} to expand each margin.
   */
  @SerializedName("margins")
  List<ExpandableField<Margin>> margins;

  /**
   * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can attach
   * to an object. This can be useful for storing additional information about the object in a
   * structured format. Note that for line items whose {@code parent.type} is {@code
   * subscription_item_details} and that weren't generated from an invoice item ({@code
   * parent.subscription_item_details.invoice_item} is null), {@code metadata} reflects the current
   * metadata from the subscription associated with the line item, unless the invoice line was
   * directly updated with different metadata after creation.
   */
  @Getter(onMethod_ = {@Override})
  @SerializedName("metadata")
  Map<String, String> metadata;

  /**
   * String representing the object's type. Objects of the same type share the same value.
   *
   * <p>Equal to {@code line_item}.
   */
  @SerializedName("object")
  String object;

  /** The parent that generated this line item. */
  @SerializedName("parent")
  Parent parent;

  @SerializedName("period")
  Period period;

  /**
   * Contains pretax credit amounts (ex: discount, credit grants, etc) that apply to this line item.
   */
  @SerializedName("pretax_credit_amounts")
  List<InvoiceLineItem.PretaxCreditAmount> pretaxCreditAmounts;

  /** The pricing information of the line item. */
  @SerializedName("pricing")
  Pricing pricing;

  /**
   * Quantity of units for the invoice line item in integer format, with any decimal precision
   * truncated. For the line item's full-precision decimal quantity, use {@code quantity_decimal}.
   * This field will be deprecated in favor of {@code quantity_decimal} in a future version. If the
   * line item is a proration or subscription, the quantity of the subscription that the proration
   * was computed for.
   */
  @SerializedName("quantity")
  Long quantity;

  /**
   * Non-negative decimal with at most 12 decimal places. The quantity of units for the line item.
   */
  @SerializedName("quantity_decimal")
  BigDecimal quantityDecimal;

  @SerializedName("subscription")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<Subscription> subscription;

  /**
   * The subtotal of the line item, in cents (or local equivalent), before any discounts or taxes.
   */
  @SerializedName("subtotal")
  Long subtotal;

  /** The tax calculation identifiers of the line item. */
  @SerializedName("tax_calculation_reference")
  TaxCalculationReference taxCalculationReference;

  /** The tax information of the line item. */
  @SerializedName("taxes")
  List<InvoiceLineItem.Tax> taxes;

  /** Get ID of expandable {@code subscription} object. */
  public String getSubscription() {
    return (this.subscription != null) ? this.subscription.getId() : null;
  }

  public void setSubscription(String id) {
    this.subscription = ApiResource.setExpandableFieldId(id, this.subscription);
  }

  /** Get expanded {@code subscription}. */
  public Subscription getSubscriptionObject() {
    return (this.subscription != null) ? this.subscription.getExpanded() : null;
  }

  public void setSubscriptionObject(Subscription expandableObject) {
    this.subscription =
        new ExpandableField<Subscription>(expandableObject.getId(), expandableObject);
  }

  /** Get IDs of expandable {@code discounts} object list. */
  public List<String> getDiscounts() {
    return (this.discounts != null)
        ? this.discounts.stream().map(x -> x.getId()).collect(Collectors.toList())
        : null;
  }

  public void setDiscounts(List<String> ids) {
    if (ids == null) {
      this.discounts = null;
      return;
    }
    if (this.discounts != null
        && this.discounts.stream().map(x -> x.getId()).collect(Collectors.toList()).equals(ids)) {
      // noop if the ids are equal to what are already present
      return;
    }
    this.discounts =
        (ids != null)
            ? ids.stream()
                .map(id -> new ExpandableField<Discount>(id, null))
                .collect(Collectors.toList())
            : null;
  }

  /** Get expanded {@code discounts}. */
  public List<Discount> getDiscountObjects() {
    return (this.discounts != null)
        ? this.discounts.stream().map(x -> x.getExpanded()).collect(Collectors.toList())
        : null;
  }

  public void setDiscountObjects(List<Discount> objs) {
    this.discounts =
        objs != null
            ? objs.stream()
                .map(x -> new ExpandableField<Discount>(x.getId(), x))
                .collect(Collectors.toList())
            : null;
  }

  /** Get IDs of expandable {@code margins} object list. */
  public List<String> getMargins() {
    return (this.margins != null)
        ? this.margins.stream().map(x -> x.getId()).collect(Collectors.toList())
        : null;
  }

  public void setMargins(List<String> ids) {
    if (ids == null) {
      this.margins = null;
      return;
    }
    if (this.margins != null
        && this.margins.stream().map(x -> x.getId()).collect(Collectors.toList()).equals(ids)) {
      // noop if the ids are equal to what are already present
      return;
    }
    this.margins =
        (ids != null)
            ? ids.stream()
                .map(id -> new ExpandableField<Margin>(id, null))
                .collect(Collectors.toList())
            : null;
  }

  /** Get expanded {@code margins}. */
  public List<Margin> getMarginObjects() {
    return (this.margins != null)
        ? this.margins.stream().map(x -> x.getExpanded()).collect(Collectors.toList())
        : null;
  }

  public void setMarginObjects(List<Margin> objs) {
    this.margins =
        objs != null
            ? objs.stream()
                .map(x -> new ExpandableField<Margin>(x.getId(), x))
                .collect(Collectors.toList())
            : null;
  }

  /**
   * Updates an invoice’s line item. Some fields, such as {@code tax_amounts}, only live on the
   * invoice line item, so they can only be updated through this endpoint. Other fields, such as
   * {@code amount}, live on both the invoice item and the invoice line item, so updates on this
   * endpoint will propagate to the invoice item as well. Updating an invoice’s line item is only
   * possible before the invoice is finalized.
   */
  @Override
  public InvoiceLineItem update(Map<String, Object> params) throws StripeException {
    return update(params, (RequestOptions) null);
  }

  /**
   * Updates an invoice’s line item. Some fields, such as {@code tax_amounts}, only live on the
   * invoice line item, so they can only be updated through this endpoint. Other fields, such as
   * {@code amount}, live on both the invoice item and the invoice line item, so updates on this
   * endpoint will propagate to the invoice item as well. Updating an invoice’s line item is only
   * possible before the invoice is finalized.
   */
  @Override
  public InvoiceLineItem update(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/invoices/%s/lines/%s",
            ApiResource.urlEncodeId(this.getInvoice()), ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, InvoiceLineItem.class);
  }

  /**
   * Updates an invoice’s line item. Some fields, such as {@code tax_amounts}, only live on the
   * invoice line item, so they can only be updated through this endpoint. Other fields, such as
   * {@code amount}, live on both the invoice item and the invoice line item, so updates on this
   * endpoint will propagate to the invoice item as well. Updating an invoice’s line item is only
   * possible before the invoice is finalized.
   */
  public InvoiceLineItem update(InvoiceLineItemUpdateParams params) throws StripeException {
    return update(params, (RequestOptions) null);
  }

  /**
   * Updates an invoice’s line item. Some fields, such as {@code tax_amounts}, only live on the
   * invoice line item, so they can only be updated through this endpoint. Other fields, such as
   * {@code amount}, live on both the invoice item and the invoice line item, so updates on this
   * endpoint will propagate to the invoice item as well. Updating an invoice’s line item is only
   * possible before the invoice is finalized.
   */
  public InvoiceLineItem update(InvoiceLineItemUpdateParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/invoices/%s/lines/%s",
            ApiResource.urlEncodeId(this.getInvoice()), ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, InvoiceLineItem.class);
  }

  /**
   * For more details about DiscountAmount, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class DiscountAmount extends StripeObject implements StripeActiveObject {
    /** The amount, in cents (or local equivalent), of the discount. */
    @SerializedName("amount")
    Long amount;

    /** The discount that was applied to get this discount amount. */
    @SerializedName("discount")
    @Getter(lombok.AccessLevel.NONE)
    @Setter(lombok.AccessLevel.NONE)
    ExpandableField<Discount> discount;

    /** Get ID of expandable {@code discount} object. */
    public String getDiscount() {
      return (this.discount != null) ? this.discount.getId() : null;
    }

    public void setDiscount(String id) {
      this.discount = ApiResource.setExpandableFieldId(id, this.discount);
    }

    /** Get expanded {@code discount}. */
    public Discount getDiscountObject() {
      return (this.discount != null) ? this.discount.getExpanded() : null;
    }

    public void setDiscountObject(Discount expandableObject) {
      this.discount = new ExpandableField<Discount>(expandableObject.getId(), expandableObject);
    }

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      visitActiveChild(discount, visitor);
    }
  }

  /**
   * For more details about MarginAmount, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class MarginAmount extends StripeObject implements StripeActiveObject {
    /** The amount, in cents (or local equivalent), of the reduction in line item amount. */
    @SerializedName("amount")
    Long amount;

    /** The margin that was applied to get this margin amount. */
    @SerializedName("margin")
    @Getter(lombok.AccessLevel.NONE)
    @Setter(lombok.AccessLevel.NONE)
    ExpandableField<Margin> margin;

    /** Get ID of expandable {@code margin} object. */
    public String getMargin() {
      return (this.margin != null) ? this.margin.getId() : null;
    }

    public void setMargin(String id) {
      this.margin = ApiResource.setExpandableFieldId(id, this.margin);
    }

    /** Get expanded {@code margin}. */
    public Margin getMarginObject() {
      return (this.margin != null) ? this.margin.getExpanded() : null;
    }

    public void setMarginObject(Margin expandableObject) {
      this.margin = new ExpandableField<Margin>(expandableObject.getId(), expandableObject);
    }

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      visitActiveChild(margin, visitor);
    }
  }

  /**
   * For more details about Parent, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Parent extends StripeObject {
    /** Details about the contract that generated this line item. */
    @SerializedName("contract_details")
    ContractDetails contractDetails;

    /** Details about the invoice item that generated this line item. */
    @SerializedName("invoice_item_details")
    InvoiceItemDetails invoiceItemDetails;

    /** Details about the pricing plan subscription that generated this line item. */
    @SerializedName("pricing_plan_subscription_details")
    PricingPlanSubscriptionDetails pricingPlanSubscriptionDetails;

    /** Details about the rate card subscription that generated this line item. */
    @SerializedName("rate_card_subscription_details")
    RateCardSubscriptionDetails rateCardSubscriptionDetails;

    /** Details about the subscription schedule that generated this line item. */
    @SerializedName("schedule_details")
    ScheduleDetails scheduleDetails;

    /** Details about the subscription item that generated this line item. */
    @SerializedName("subscription_item_details")
    SubscriptionItemDetails subscriptionItemDetails;

    /**
     * The type of parent that generated this line item
     *
     * <p>One of {@code contract_details}, {@code invoice_item_details}, {@code
     * pricing_plan_subscription_details}, {@code rate_card_subscription_details}, {@code
     * schedule_details}, or {@code subscription_item_details}.
     */
    @SerializedName("type")
    String type;

    /**
     * For more details about ContractDetails, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class ContractDetails extends StripeObject {
      /** The contract that generated this line item. */
      @SerializedName("contract")
      String contract;

      /** The invoice item that generated this line item. */
      @SerializedName("invoice_item")
      String invoiceItem;

      /**
       * The saved source term followed by applied override terms, or null when references were not
       * recorded.
       */
      @SerializedName("terms")
      List<InvoiceLineItem.Parent.ContractDetails.Term> terms;

      /**
       * For more details about Term, please refer to the <a href="https://docs.stripe.com/api">API
       * Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Term extends StripeObject {
        /**
         * Whether the term supplies the source price or an applied override.
         *
         * <p>One of {@code override}, or {@code source}.
         */
        @SerializedName("role")
        String role;

        /** The contract term applied to this item. */
        @SerializedName("term")
        String term;
      }
    }

    /**
     * For more details about InvoiceItemDetails, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class InvoiceItemDetails extends StripeObject {
      /** The invoice item that generated this line item. */
      @SerializedName("invoice_item")
      String invoiceItem;

      /** Whether this is a proration. */
      @SerializedName("proration")
      Boolean proration;

      /** Additional details for proration line items. */
      @SerializedName("proration_details")
      ProrationDetails prorationDetails;

      /** The subscription that the invoice item belongs to. */
      @SerializedName("subscription")
      String subscription;

      /**
       * For more details about ProrationDetails, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class ProrationDetails extends StripeObject {
        /**
         * For a credit proration {@code line_item}, the original debit line_items to which the
         * credit proration applies.
         */
        @SerializedName("credited_items")
        CreditedItems creditedItems;

        /**
         * For more details about CreditedItems, please refer to the <a
         * href="https://docs.stripe.com/api">API Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class CreditedItems extends StripeObject {
          /** Invoice containing the credited invoice line items. */
          @SerializedName("invoice")
          String invoice;

          /** Credited invoice line items. */
          @SerializedName("invoice_line_items")
          List<String> invoiceLineItems;
        }
      }
    }

    /**
     * For more details about PricingPlanSubscriptionDetails, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class PricingPlanSubscriptionDetails extends StripeObject {
      /** The invoice item that generated this line item. */
      @SerializedName("invoice_item")
      String invoiceItem;

      /** The pricing plan subscription that manages this charge. */
      @SerializedName("pricing_plan_subscription")
      String pricingPlanSubscription;

      /** The pricing plan version at the time this charge was generated. */
      @SerializedName("pricing_plan_version")
      String pricingPlanVersion;
    }

    /**
     * For more details about RateCardSubscriptionDetails, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class RateCardSubscriptionDetails extends StripeObject {
      /** The invoice item that generated this line item. */
      @SerializedName("invoice_item")
      String invoiceItem;

      /** The rate card subscription that generated this line item. */
      @SerializedName("rate_card_subscription")
      String rateCardSubscription;

      /** The rate card version at the time this line item was generated. */
      @SerializedName("rate_card_version")
      String rateCardVersion;
    }

    /**
     * For more details about ScheduleDetails, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class ScheduleDetails extends StripeObject {
      /** The invoice item that generated this line item. */
      @SerializedName("invoice_item")
      String invoiceItem;

      /** Whether this is a proration. */
      @SerializedName("proration")
      Boolean proration;

      /** Additional details for proration line items. */
      @SerializedName("proration_details")
      ProrationDetails prorationDetails;

      /** The subscription schedule that generated this line item. */
      @SerializedName("schedule")
      String schedule;

      /** The subscription that the schedule belongs to. */
      @SerializedName("subscription")
      String subscription;

      /**
       * For more details about ProrationDetails, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class ProrationDetails extends StripeObject {
        /**
         * For a credit proration {@code line_item}, the original debit line_items to which the
         * credit proration applies.
         */
        @SerializedName("credited_items")
        CreditedItems creditedItems;

        /**
         * For more details about CreditedItems, please refer to the <a
         * href="https://docs.stripe.com/api">API Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class CreditedItems extends StripeObject {
          /** Invoice containing the credited invoice line items. */
          @SerializedName("invoice")
          String invoice;

          /** Credited invoice line items. */
          @SerializedName("invoice_line_items")
          List<String> invoiceLineItems;
        }
      }
    }

    /**
     * For more details about SubscriptionItemDetails, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class SubscriptionItemDetails extends StripeObject {
      /** The invoice item that generated this line item. */
      @SerializedName("invoice_item")
      String invoiceItem;

      /** Whether this is a proration. */
      @SerializedName("proration")
      Boolean proration;

      /** Additional details for proration line items. */
      @SerializedName("proration_details")
      ProrationDetails prorationDetails;

      /** The subscription that the subscription item belongs to. */
      @SerializedName("subscription")
      String subscription;

      /** The subscription item that generated this line item. */
      @SerializedName("subscription_item")
      String subscriptionItem;

      /**
       * For more details about ProrationDetails, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class ProrationDetails extends StripeObject {
        /**
         * For a credit proration {@code line_item}, the original debit line_items to which the
         * credit proration applies.
         */
        @SerializedName("credited_items")
        CreditedItems creditedItems;

        /**
         * For more details about CreditedItems, please refer to the <a
         * href="https://docs.stripe.com/api">API Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class CreditedItems extends StripeObject {
          /** Invoice containing the credited invoice line items. */
          @SerializedName("invoice")
          String invoice;

          /** Credited invoice line items. */
          @SerializedName("invoice_line_items")
          List<String> invoiceLineItems;
        }
      }
    }
  }

  /**
   * For more details about Period, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Period extends StripeObject {
    /**
     * The end of the period, which must be greater than or equal to the start. This value is
     * inclusive.
     */
    @SerializedName("end")
    Long end;

    /** The start of the period. This value is inclusive. */
    @SerializedName("start")
    Long start;
  }

  /**
   * For more details about PretaxCreditAmount, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class PretaxCreditAmount extends StripeObject implements StripeActiveObject {
    /** The amount, in cents (or local equivalent), of the pretax credit amount. */
    @SerializedName("amount")
    Long amount;

    /** The credit balance transaction that was applied to get this pretax credit amount. */
    @SerializedName("credit_balance_transaction")
    @Getter(lombok.AccessLevel.NONE)
    @Setter(lombok.AccessLevel.NONE)
    ExpandableField<CreditBalanceTransaction> creditBalanceTransaction;

    /** The discount that was applied to get this pretax credit amount. */
    @SerializedName("discount")
    @Getter(lombok.AccessLevel.NONE)
    @Setter(lombok.AccessLevel.NONE)
    ExpandableField<Discount> discount;

    /** The margin that was applied to get this pretax credit amount. */
    @SerializedName("margin")
    @Getter(lombok.AccessLevel.NONE)
    @Setter(lombok.AccessLevel.NONE)
    ExpandableField<Margin> margin;

    /**
     * Type of the pretax credit amount referenced.
     *
     * <p>One of {@code credit_balance_transaction}, {@code discount}, or {@code margin}.
     */
    @SerializedName("type")
    String type;

    /** Get ID of expandable {@code creditBalanceTransaction} object. */
    public String getCreditBalanceTransaction() {
      return (this.creditBalanceTransaction != null) ? this.creditBalanceTransaction.getId() : null;
    }

    public void setCreditBalanceTransaction(String id) {
      this.creditBalanceTransaction =
          ApiResource.setExpandableFieldId(id, this.creditBalanceTransaction);
    }

    /** Get expanded {@code creditBalanceTransaction}. */
    public CreditBalanceTransaction getCreditBalanceTransactionObject() {
      return (this.creditBalanceTransaction != null)
          ? this.creditBalanceTransaction.getExpanded()
          : null;
    }

    public void setCreditBalanceTransactionObject(CreditBalanceTransaction expandableObject) {
      this.creditBalanceTransaction =
          new ExpandableField<CreditBalanceTransaction>(expandableObject.getId(), expandableObject);
    }

    /** Get ID of expandable {@code discount} object. */
    public String getDiscount() {
      return (this.discount != null) ? this.discount.getId() : null;
    }

    public void setDiscount(String id) {
      this.discount = ApiResource.setExpandableFieldId(id, this.discount);
    }

    /** Get expanded {@code discount}. */
    public Discount getDiscountObject() {
      return (this.discount != null) ? this.discount.getExpanded() : null;
    }

    public void setDiscountObject(Discount expandableObject) {
      this.discount = new ExpandableField<Discount>(expandableObject.getId(), expandableObject);
    }

    /** Get ID of expandable {@code margin} object. */
    public String getMargin() {
      return (this.margin != null) ? this.margin.getId() : null;
    }

    public void setMargin(String id) {
      this.margin = ApiResource.setExpandableFieldId(id, this.margin);
    }

    /** Get expanded {@code margin}. */
    public Margin getMarginObject() {
      return (this.margin != null) ? this.margin.getExpanded() : null;
    }

    public void setMarginObject(Margin expandableObject) {
      this.margin = new ExpandableField<Margin>(expandableObject.getId(), expandableObject);
    }

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      visitActiveChild(creditBalanceTransaction, visitor);
      visitActiveChild(discount, visitor);
      visitActiveChild(margin, visitor);
    }
  }

  /**
   * For more details about Pricing, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Pricing extends StripeObject implements StripeActiveObject {
    @SerializedName("license_fee_details")
    LicenseFeeDetails licenseFeeDetails;

    @SerializedName("price_details")
    PriceDetails priceDetails;

    @SerializedName("rate_card_custom_pricing_unit_overage_rate_details")
    RateCardCustomPricingUnitOverageRateDetails rateCardCustomPricingUnitOverageRateDetails;

    @SerializedName("rate_card_rate_details")
    RateCardRateDetails rateCardRateDetails;

    /**
     * The type of the pricing details.
     *
     * <p>One of {@code license_fee_details}, {@code price_details}, {@code
     * rate_card_custom_pricing_unit_overage_rate_details}, or {@code rate_card_rate_details}.
     */
    @SerializedName("type")
    String type;

    /**
     * The unit amount (in the {@code currency} specified) of the item which contains a decimal
     * value with at most 12 decimal places.
     */
    @SerializedName("unit_amount_decimal")
    BigDecimal unitAmountDecimal;

    /**
     * For more details about LicenseFeeDetails, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class LicenseFeeDetails extends StripeObject {
      /** The ID of the license fee this item is associated with. */
      @SerializedName("license_fee")
      String licenseFee;

      /** The version of the license fee this item is associated with. */
      @SerializedName("license_fee_version")
      String licenseFeeVersion;

      /** The ID of the licensed item this item is associated with. */
      @SerializedName("licensed_item")
      String licensedItem;
    }

    /**
     * For more details about PriceDetails, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class PriceDetails extends StripeObject implements StripeActiveObject {
      /** The ID of the price this item is associated with. */
      @SerializedName("price")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<Price> price;

      /** The ID of the product this item is associated with. */
      @SerializedName("product")
      String product;

      /** Get ID of expandable {@code price} object. */
      public String getPrice() {
        return (this.price != null) ? this.price.getId() : null;
      }

      public void setPrice(String id) {
        this.price = ApiResource.setExpandableFieldId(id, this.price);
      }

      /** Get expanded {@code price}. */
      public Price getPriceObject() {
        return (this.price != null) ? this.price.getExpanded() : null;
      }

      public void setPriceObject(Price expandableObject) {
        this.price = new ExpandableField<Price>(expandableObject.getId(), expandableObject);
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(price, visitor);
      }
    }

    /**
     * For more details about RateCardCustomPricingUnitOverageRateDetails, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class RateCardCustomPricingUnitOverageRateDetails extends StripeObject {
      /** The ID of the custom pricing unit this item is associated with. */
      @SerializedName("custom_pricing_unit")
      String customPricingUnit;

      /** The ID of the custom pricing unit overage rate this item is associated with. */
      @SerializedName("custom_pricing_unit_overage_rate")
      String customPricingUnitOverageRate;

      /** The ID of the one-time item this custom pricing unit overage rate is associated with. */
      @SerializedName("one_time_item")
      String oneTimeItem;

      /** The ID of the rate card this item is associated with. */
      @SerializedName("rate_card")
      String rateCard;
    }

    /**
     * For more details about RateCardRateDetails, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class RateCardRateDetails extends StripeObject {
      /** The ID of billable item this item is associated with. */
      @SerializedName("metered_item")
      String meteredItem;

      /** The ID of the rate card this item is associated with. */
      @SerializedName("rate_card")
      String rateCard;

      /** The ID of the rate card rate this item is associated with. */
      @SerializedName("rate_card_rate")
      String rateCardRate;
    }

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      visitActiveChild(priceDetails, visitor);
    }
  }

  /**
   * For more details about Tax, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Tax extends StripeObject implements StripeActiveObject {
    /** The amount of the tax, in cents (or local equivalent). */
    @SerializedName("amount")
    Long amount;

    /**
     * Whether this tax is inclusive or exclusive.
     *
     * <p>One of {@code exclusive}, or {@code inclusive}.
     */
    @SerializedName("tax_behavior")
    String taxBehavior;

    /**
     * Additional details about the tax rate. Only present when {@code type} is {@code
     * tax_rate_details}.
     */
    @SerializedName("tax_rate_details")
    TaxRateDetails taxRateDetails;

    /**
     * The reasoning behind this tax, for example, if the product is tax exempt. The possible values
     * for this field may be extended as new tax rules are supported.
     *
     * <p>One of {@code customer_exempt}, {@code not_available}, {@code not_collecting}, {@code
     * not_subject_to_tax}, {@code not_supported}, {@code portion_product_exempt}, {@code
     * portion_reduced_rated}, {@code portion_standard_rated}, {@code product_exempt}, {@code
     * product_exempt_holiday}, {@code proportionally_rated}, {@code reduced_rated}, {@code
     * reverse_charge}, {@code standard_rated}, {@code taxable_basis_reduced}, or {@code
     * zero_rated}.
     */
    @SerializedName("taxability_reason")
    String taxabilityReason;

    /** The amount on which tax is calculated, in cents (or local equivalent). */
    @SerializedName("taxable_amount")
    Long taxableAmount;

    /**
     * The type of tax information.
     *
     * <p>Equal to {@code tax_rate_details}.
     */
    @SerializedName("type")
    String type;

    /**
     * For more details about TaxRateDetails, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class TaxRateDetails extends StripeObject implements StripeActiveObject {
      /** ID of the tax rate. */
      @SerializedName("tax_rate")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<TaxRate> taxRate;

      /** Get ID of expandable {@code taxRate} object. */
      public String getTaxRate() {
        return (this.taxRate != null) ? this.taxRate.getId() : null;
      }

      public void setTaxRate(String id) {
        this.taxRate = ApiResource.setExpandableFieldId(id, this.taxRate);
      }

      /** Get expanded {@code taxRate}. */
      public TaxRate getTaxRateObject() {
        return (this.taxRate != null) ? this.taxRate.getExpanded() : null;
      }

      public void setTaxRateObject(TaxRate expandableObject) {
        this.taxRate = new ExpandableField<TaxRate>(expandableObject.getId(), expandableObject);
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(taxRate, visitor);
      }
    }

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      visitActiveChild(taxRateDetails, visitor);
    }
  }

  /**
   * For more details about TaxCalculationReference, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class TaxCalculationReference extends StripeObject {
    /** The calculation identifier for tax calculation response. */
    @SerializedName("calculation_id")
    String calculationId;

    /** The calculation identifier for tax calculation response line item. */
    @SerializedName("calculation_item_id")
    String calculationItemId;
  }

  @Override
  public void forEachActiveChild(
      java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
    if (discountAmounts != null) {
      discountAmounts.forEach(x -> visitActiveChild(x, visitor));
    }
    if (discounts != null) {
      discounts.forEach(x -> visitActiveChild(x, visitor));
    }
    if (marginAmounts != null) {
      marginAmounts.forEach(x -> visitActiveChild(x, visitor));
    }
    if (margins != null) {
      margins.forEach(x -> visitActiveChild(x, visitor));
    }
    if (pretaxCreditAmounts != null) {
      pretaxCreditAmounts.forEach(x -> visitActiveChild(x, visitor));
    }
    visitActiveChild(pricing, visitor);
    visitActiveChild(subscription, visitor);
    if (taxes != null) {
      taxes.forEach(x -> visitActiveChild(x, visitor));
    }
  }
}
