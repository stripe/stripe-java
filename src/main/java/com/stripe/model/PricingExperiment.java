// File generated from our OpenAPI spec
package com.stripe.model;

import com.google.gson.annotations.SerializedName;
import com.stripe.exception.StripeException;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.net.StripeResponseGetter;
import com.stripe.param.PricingExperimentResolveParams;
import com.stripe.param.PricingExperimentRetrieveParams;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * A pricing experiment tests a control Price against a treatment Price for one Product. Stripe
 * assigns each visitor a variant and reports which Price performs better.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class PricingExperiment extends ApiResource implements HasId {
  /** Time at which the object was created. Measured in seconds since the Unix epoch. */
  @SerializedName("created")
  Long created;

  /** When the experiment ended. Null while in progress, or when the end time is unknown. */
  @SerializedName("ended_at")
  Long endedAt;

  /** Unique identifier for the object. */
  @Getter(onMethod_ = {@Override})
  @SerializedName("id")
  String id;

  /**
   * Has the value {@code true} if the object exists in live mode or the value {@code false} if the
   * object exists in test mode.
   */
  @SerializedName("livemode")
  Boolean livemode;

  /** The experiment's name, or null if it has none. */
  @SerializedName("name")
  String name;

  @SerializedName("object")
  String object;

  /** ID of the Product this experiment tests. */
  @SerializedName("product")
  String product;

  /**
   * {@code in_progress} while running, then {@code completed} once it reaches its scheduled end or
   * is ended early.
   *
   * <p>One of {@code completed}, or {@code in_progress}.
   */
  @SerializedName("status")
  String status;

  /** The control and treatment variants. Each visitor is assigned one. */
  @SerializedName("variants")
  List<PricingExperiment.Variant> variants;

  /**
   * Resolves a visitor’s assignment for a pricing experiment and returns the Price to show. The
   * first qualified resolution records the visitor’s exposure, and repeat calls with the same
   * visitor return the same assignment until the experiment ends.
   */
  public PricingExperimentAssignment resolve(Map<String, Object> params) throws StripeException {
    return resolve(params, (RequestOptions) null);
  }

  /**
   * Resolves a visitor’s assignment for a pricing experiment and returns the Price to show. The
   * first qualified resolution records the visitor’s exposure, and repeat calls with the same
   * visitor return the same assignment until the experiment ends.
   */
  public PricingExperimentAssignment resolve(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/pricing_experiments/%s/resolve", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, PricingExperimentAssignment.class);
  }

  /**
   * Resolves a visitor’s assignment for a pricing experiment and returns the Price to show. The
   * first qualified resolution records the visitor’s exposure, and repeat calls with the same
   * visitor return the same assignment until the experiment ends.
   */
  public PricingExperimentAssignment resolve(PricingExperimentResolveParams params)
      throws StripeException {
    return resolve(params, (RequestOptions) null);
  }

  /**
   * Resolves a visitor’s assignment for a pricing experiment and returns the Price to show. The
   * first qualified resolution records the visitor’s exposure, and repeat calls with the same
   * visitor return the same assignment until the experiment ends.
   */
  public PricingExperimentAssignment resolve(
      PricingExperimentResolveParams params, RequestOptions options) throws StripeException {
    String path =
        String.format("/v1/pricing_experiments/%s/resolve", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, PricingExperimentAssignment.class);
  }

  /** Retrieves a pricing experiment, including its status, end time, and variants. */
  public static PricingExperiment retrieve(String id) throws StripeException {
    return retrieve(id, (Map<String, Object>) null, (RequestOptions) null);
  }

  /** Retrieves a pricing experiment, including its status, end time, and variants. */
  public static PricingExperiment retrieve(String id, RequestOptions options)
      throws StripeException {
    return retrieve(id, (Map<String, Object>) null, options);
  }

  /** Retrieves a pricing experiment, including its status, end time, and variants. */
  public static PricingExperiment retrieve(
      String id, Map<String, Object> params, RequestOptions options) throws StripeException {
    String path = String.format("/v1/pricing_experiments/%s", ApiResource.urlEncodeId(id));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, PricingExperiment.class);
  }

  /** Retrieves a pricing experiment, including its status, end time, and variants. */
  public static PricingExperiment retrieve(
      String id, PricingExperimentRetrieveParams params, RequestOptions options)
      throws StripeException {
    String path = String.format("/v1/pricing_experiments/%s", ApiResource.urlEncodeId(id));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, PricingExperiment.class);
  }

  /**
   * For more details about Variant, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Variant extends StripeObject implements StripeActiveObject {
    /** Share of visitors assigned this variant, from 0.0 to 100.0. */
    @SerializedName("allocation_percent")
    BigDecimal allocationPercent;

    /**
     * The variant's name.
     *
     * <p>One of {@code control}, or {@code treatment}.
     */
    @SerializedName("name")
    String name;

    /**
     * Prices define the unit cost, currency, and (optional) billing cycle for both recurring and
     * one-time purchases of products. <a href="https://docs.stripe.com/api#products">Products</a>
     * help you track inventory or provisioning, and prices help you track payment terms. Different
     * physical goods or levels of service should be represented by products, and pricing options
     * should be represented by prices. This approach lets you change prices without having to
     * change your provisioning scheme.
     *
     * <p>For example, you might have a single &quot;gold&quot; product that has prices for
     * $10/month, $100/year, and €9 once.
     *
     * <p>Related guides: <a
     * href="https://docs.stripe.com/billing/subscriptions/set-up-subscription">Set up a
     * subscription</a>, <a href="https://docs.stripe.com/billing/invoices/create">create an
     * invoice</a>, and more about <a
     * href="https://docs.stripe.com/products-prices/overview">products and prices</a>.
     */
    @SerializedName("price")
    Price price;

    @Override
    public void setResponseGetter(StripeResponseGetter responseGetter) {
      trySetResponseGetter(price, responseGetter);
    }
  }

  @Override
  public void setResponseGetter(StripeResponseGetter responseGetter) {
    super.setResponseGetter(responseGetter);
    if (variants != null) {
      variants.forEach(x -> trySetResponseGetter(x, responseGetter));
    }
  }
}
