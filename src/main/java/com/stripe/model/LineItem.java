// File generated from our OpenAPI spec
package com.stripe.model;

import com.google.gson.annotations.SerializedName;
import com.stripe.net.ApiResource;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/** A line item. */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class LineItem extends StripeObject implements HasId, StripeActiveObject {
  @SerializedName("adjustable_quantity")
  AdjustableQuantity adjustableQuantity;

  /** Total discount amount applied. If no discounts were applied, defaults to 0. */
  @SerializedName("amount_discount")
  Long amountDiscount;

  /** Total before any discounts or taxes are applied. */
  @SerializedName("amount_subtotal")
  Long amountSubtotal;

  /** Total tax amount applied. If no tax was applied, defaults to 0. */
  @SerializedName("amount_tax")
  Long amountTax;

  /** Total after discounts and taxes. */
  @SerializedName("amount_total")
  Long amountTotal;

  /**
   * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency code</a>,
   * in lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported currency</a>.
   */
  @SerializedName("currency")
  String currency;

  /**
   * An arbitrary string attached to the object. Often useful for displaying to users. Defaults to
   * product name.
   */
  @SerializedName("description")
  String description;

  /** The discounts applied to the line item. */
  @SerializedName("discounts")
  List<LineItem.Discount> discounts;

  @SerializedName("display")
  Display display;

  /** Unique identifier for the object. */
  @Getter(onMethod_ = {@Override})
  @SerializedName("id")
  String id;

  /**
   * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can attach
   * to an object. This can be useful for storing additional information about the object in a
   * structured format.
   */
  @SerializedName("metadata")
  Map<String, String> metadata;

  /**
   * String representing the object's type. Objects of the same type share the same value.
   *
   * <p>Equal to {@code item}.
   */
  @SerializedName("object")
  String object;

  /** The price used to generate the line item. */
  @SerializedName("price")
  Price price;

  /**
   * The ID of the product for this line item.
   *
   * <p>This will always be the same as {@code price.product}.
   */
  @SerializedName("product")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<Product> product;

  /** The quantity of products being purchased. */
  @SerializedName("quantity")
  Long quantity;

  /** The tax calculation identifiers of the line item. */
  @SerializedName("tax_calculation_reference")
  TaxCalculationReference taxCalculationReference;

  /** The taxes applied to the line item. */
  @SerializedName("taxes")
  List<LineItem.Tax> taxes;

  /** Get ID of expandable {@code product} object. */
  public String getProduct() {
    return (this.product != null) ? this.product.getId() : null;
  }

  public void setProduct(String id) {
    this.product = ApiResource.setExpandableFieldId(id, this.product);
  }

  /** Get expanded {@code product}. */
  public Product getProductObject() {
    return (this.product != null) ? this.product.getExpanded() : null;
  }

  public void setProductObject(Product expandableObject) {
    this.product = new ExpandableField<Product>(expandableObject.getId(), expandableObject);
  }

  /**
   * For more details about AdjustableQuantity, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class AdjustableQuantity extends StripeObject {
    @SerializedName("enabled")
    Boolean enabled;

    @SerializedName("maximum")
    Long maximum;

    @SerializedName("minimum")
    Long minimum;
  }

  /**
   * For more details about Discount, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Discount extends StripeObject implements StripeActiveObject {
    /** The amount discounted. */
    @SerializedName("amount")
    Long amount;

    /**
     * A discount represents the actual application of a <a
     * href="https://docs.stripe.com/api#coupons">coupon</a> or <a
     * href="https://docs.stripe.com/api#promotion_codes">promotion code</a>. It contains
     * information about when the discount began, when it will end, and what it is applied to.
     *
     * <p>Related guide: <a href="https://docs.stripe.com/billing/subscriptions/discounts">Applying
     * discounts to subscriptions</a>
     */
    @SerializedName("discount")
    com.stripe.model.Discount discount;

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      visitActiveChild(discount, visitor);
    }
  }

  /**
   * For more details about Display, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Display extends StripeObject {
    @SerializedName("description")
    String description;

    @SerializedName("images")
    List<String> images;

    @SerializedName("name")
    String name;
  }

  /**
   * For more details about Tax, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Tax extends StripeObject implements StripeActiveObject {
    /** Amount of tax applied for this rate. */
    @SerializedName("amount")
    Long amount;

    /**
     * Tax rates can be applied to <a
     * href="https://stripe.com/invoicing/taxes/tax-rates">invoices</a>, <a
     * href="https://stripe.com/billing/taxes/tax-rates">subscriptions</a> and <a
     * href="https://stripe.com/payments/checkout/use-manual-tax-rates">Checkout Sessions</a> to
     * collect tax.
     *
     * <p>Related guide: <a href="https://stripe.com/billing/taxes/tax-rates">Tax rates</a>
     */
    @SerializedName("rate")
    TaxRate rate;

    /**
     * The reasoning behind this tax, for example, if the product is tax exempt. The possible values
     * for this field may be extended as new tax rules are supported.
     *
     * <p>One of {@code customer_exempt}, {@code not_collecting}, {@code not_subject_to_tax}, {@code
     * not_supported}, {@code portion_product_exempt}, {@code portion_reduced_rated}, {@code
     * portion_standard_rated}, {@code product_exempt}, {@code product_exempt_holiday}, {@code
     * proportionally_rated}, {@code reduced_rated}, {@code reverse_charge}, {@code standard_rated},
     * {@code taxable_basis_reduced}, or {@code zero_rated}.
     */
    @SerializedName("taxability_reason")
    String taxabilityReason;

    /** The amount on which tax is calculated, in cents (or local equivalent). */
    @SerializedName("taxable_amount")
    Long taxableAmount;

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      visitActiveChild(rate, visitor);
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
    if (discounts != null) {
      discounts.forEach(x -> visitActiveChild(x, visitor));
    }
    visitActiveChild(price, visitor);
    visitActiveChild(product, visitor);
    if (taxes != null) {
      taxes.forEach(x -> visitActiveChild(x, visitor));
    }
  }
}
