// File generated from our OpenAPI spec
package com.stripe.model;

import com.google.gson.annotations.SerializedName;
import com.stripe.net.StripeResponseGetter;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * A pricing experiment assignment records the Price that a visitor receives from a pricing
 * experiment. Pass its ID to Checkout Session creation so the purchase counts toward the
 * experiment's results.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class PricingExperimentAssignment extends StripeObject implements HasId, StripeActiveObject {
  /**
   * Unique identifier for the object. Pass to Checkout Session creation as {@code
   * pricing_experiment_assignment}.
   */
  @Getter(onMethod_ = {@Override})
  @SerializedName("id")
  String id;

  /**
   * Whether the visitor is enrolled in the experiment. When {@code false}, {@code resolved_price}
   * is the experiment's control Price and purchases don't count toward results.
   */
  @SerializedName("is_qualified")
  Boolean isQualified;

  /**
   * Has the value {@code true} if the object exists in live mode or the value {@code false} if the
   * object exists in test mode.
   */
  @SerializedName("livemode")
  Boolean livemode;

  @SerializedName("object")
  String object;

  /** ID of the pricing experiment this assignment belongs to. */
  @SerializedName("pricing_experiment")
  String pricingExperiment;

  /**
   * Prices define the unit cost, currency, and (optional) billing cycle for both recurring and
   * one-time purchases of products. <a href="https://docs.stripe.com/api#products">Products</a>
   * help you track inventory or provisioning, and prices help you track payment terms. Different
   * physical goods or levels of service should be represented by products, and pricing options
   * should be represented by prices. This approach lets you change prices without having to change
   * your provisioning scheme.
   *
   * <p>For example, you might have a single &quot;gold&quot; product that has prices for $10/month,
   * $100/year, and €9 once.
   *
   * <p>Related guides: <a
   * href="https://docs.stripe.com/billing/subscriptions/set-up-subscription">Set up a
   * subscription</a>, <a href="https://docs.stripe.com/billing/invoices/create">create an
   * invoice</a>, and more about <a href="https://docs.stripe.com/products-prices/overview">products
   * and prices</a>.
   */
  @SerializedName("resolved_price")
  Price resolvedPrice;

  @Override
  public void setResponseGetter(StripeResponseGetter responseGetter) {
    trySetResponseGetter(resolvedPrice, responseGetter);
  }
}
