// File generated from our OpenAPI spec
package com.stripe.model.tax;

import com.google.gson.annotations.SerializedName;
import com.stripe.model.HasId;
import com.stripe.model.StripeObject;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/** A Tax Calculation Line Item represents a single item in a tax calculation. */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class CalculationLineItem extends StripeObject implements HasId {
  /**
   * The line item amount in the <a href="https://docs.stripe.com/currencies#minor-units">smallest
   * currency unit</a>. If {@code tax_behavior=inclusive}, then this amount includes taxes.
   * Otherwise, taxes were calculated on top of this amount.
   */
  @SerializedName("amount")
  Long amount;

  /**
   * The amount of tax calculated for this line item, in the <a
   * href="https://docs.stripe.com/currencies#minor-units">smallest currency unit</a>.
   */
  @SerializedName("amount_tax")
  Long amountTax;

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
   * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can attach
   * to an object. This can be useful for storing additional information about the object in a
   * structured format.
   */
  @SerializedName("metadata")
  Map<String, String> metadata;

  /**
   * String representing the object's type. Objects of the same type share the same value.
   *
   * <p>Equal to {@code tax.calculation_line_item}.
   */
  @SerializedName("object")
  String object;

  /**
   * Indicates the line item represents a performance where the venue location might determine the
   * tax, not the customer address. Leave empty if the tax code doesn't require a tax location. If
   * you provide this value for tax codes with an {@code optional} location requirement, it
   * overrides the customer address.
   */
  @SerializedName("performance_location")
  String performanceLocation;

  /**
   * The address of the location where this line item's event or service takes place. Depending on
   * the <a href="https://stripe.com/tax/tax-codes">tax code</a>, providing a performance location
   * is required, optional, or not supported. Use this to provide the address inline without
   * pre-creating a <a href="https://stripe.com/api/tax/location">TaxLocation</a> object. Can't be
   * used with {@code performance_location}.
   */
  @SerializedName("performance_location_details")
  PerformanceLocationDetails performanceLocationDetails;

  /** The ID of an existing <a href="https://docs.stripe.com/api/products/object">Product</a>. */
  @SerializedName("product")
  String product;

  /**
   * The number of units of the item being purchased. For reversals, this is the quantity reversed.
   */
  @SerializedName("quantity")
  Long quantity;

  /** A custom identifier for this line item. */
  @SerializedName("reference")
  String reference;

  /**
   * Specifies whether the {@code amount} includes taxes. If {@code tax_behavior=inclusive}, then
   * the amount includes taxes.
   *
   * <p>One of {@code exclusive}, or {@code inclusive}.
   */
  @SerializedName("tax_behavior")
  String taxBehavior;

  /** Detailed account of taxes relevant to this line item. */
  @SerializedName("tax_breakdown")
  List<CalculationLineItem.TaxBreakdown> taxBreakdown;

  /**
   * The <a href="https://docs.stripe.com/tax/tax-categories">tax code</a> ID used for this
   * resource.
   */
  @SerializedName("tax_code")
  String taxCode;

  /**
   * For more details about PerformanceLocationDetails, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class PerformanceLocationDetails extends StripeObject {
    @SerializedName("address")
    Address address;

    /**
     * For more details about Address, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Address extends StripeObject {
      /** City, district, suburb, town, or village. */
      @SerializedName("city")
      String city;

      /**
       * Two-letter country code (<a href="https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2">ISO
       * 3166-1 alpha-2</a>).
       */
      @SerializedName("country")
      String country;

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
       * State/province as an <a href="https://en.wikipedia.org/wiki/ISO_3166-2">ISO 3166-2</a>
       * subdivision code, without country prefix, such as &quot;NY&quot; or &quot;TX&quot;.
       */
      @SerializedName("state")
      String state;
    }
  }

  /**
   * For more details about TaxBreakdown, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class TaxBreakdown extends StripeObject {
    /**
     * The amount of tax, in the <a href="https://docs.stripe.com/currencies#minor-units">smallest
     * currency unit</a>.
     */
    @SerializedName("amount")
    Long amount;

    /**
     * The ID of the <a href="https://stripe.com/api/tax/exemptions">customer tax exemption</a> that
     * was applied to this tax breakdown.
     */
    @SerializedName("customer_tax_exemption")
    String customerTaxExemption;

    @SerializedName("jurisdiction")
    Jurisdiction jurisdiction;

    /**
     * Indicates whether the jurisdiction was determined by the origin (merchant's address) or
     * destination (customer's address).
     *
     * <p>One of {@code destination}, {@code origin}, or {@code performance}.
     */
    @SerializedName("sourcing")
    String sourcing;

    /**
     * Details regarding the rate for this tax. This field will be {@code null} when the tax is not
     * imposed, for example if the product is exempt from tax.
     */
    @SerializedName("tax_rate_details")
    TaxRateDetails taxRateDetails;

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

    /**
     * The amount on which tax is calculated, in the <a
     * href="https://docs.stripe.com/currencies#minor-units">smallest currency unit</a>.
     */
    @SerializedName("taxable_amount")
    Long taxableAmount;

    /**
     * For more details about Jurisdiction, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Jurisdiction extends StripeObject {
      /**
       * Two-letter country code (<a href="https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2">ISO
       * 3166-1 alpha-2</a>).
       */
      @SerializedName("country")
      String country;

      /** A human-readable name for the jurisdiction imposing the tax. */
      @SerializedName("display_name")
      String displayName;

      /**
       * Indicates the level of the jurisdiction imposing the tax.
       *
       * <p>One of {@code city}, {@code country}, {@code county}, {@code district}, or {@code
       * state}.
       */
      @SerializedName("level")
      String level;

      /**
       * <a href="https://en.wikipedia.org/wiki/ISO_3166-2">ISO 3166-2 subdivision code</a>, without
       * country prefix. For example, &quot;NY&quot; for New York, United States.
       */
      @SerializedName("state")
      String state;
    }

    /**
     * For more details about TaxRateDetails, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class TaxRateDetails extends StripeObject {
      /**
       * A localized display name for tax type, intended to be human-readable. For example,
       * &quot;Local Sales and Use Tax&quot;, &quot;Value-added tax (VAT)&quot;, or
       * &quot;Umsatzsteuer (USt.)&quot;.
       */
      @SerializedName("display_name")
      String displayName;

      /**
       * The tax rate percentage as a string. For example, 8.5% is represented as &quot;8.5&quot;.
       */
      @SerializedName("percentage_decimal")
      String percentageDecimal;

      /**
       * The tax type, such as {@code vat} or {@code sales_tax}.
       *
       * <p>One of {@code admissions_tax}, {@code amusement_tax}, {@code attendance_tax}, {@code
       * communications_tax}, {@code digital_excise_tax}, {@code entertainment_tax}, {@code
       * get_fund}, {@code gross_receipts_tax}, {@code gst}, {@code hospitality_tax}, {@code hst},
       * {@code igst}, {@code jct}, {@code lease_tax}, {@code luxury_tax}, {@code
       * mass_transit_parking_tax}, {@code nhil}, {@code parking_tax}, {@code pst}, {@code qst},
       * {@code recycling_fee}, {@code resort_tax}, {@code retail_delivery_fee}, {@code rst}, {@code
       * sales_tax}, {@code service_tax}, {@code tourism_tax}, {@code utility_users_tax}, or {@code
       * vat}.
       */
      @SerializedName("tax_type")
      String taxType;
    }
  }
}
