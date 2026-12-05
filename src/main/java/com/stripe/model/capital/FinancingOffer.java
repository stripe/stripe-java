// File generated from our OpenAPI spec
package com.stripe.model.capital;

import com.google.gson.annotations.SerializedName;
import com.stripe.exception.StripeException;
import com.stripe.model.ExpandableField;
import com.stripe.model.File;
import com.stripe.model.HasId;
import com.stripe.model.StripeActiveObject;
import com.stripe.model.StripeObject;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.net.StripeResponseGetter;
import com.stripe.param.capital.FinancingOfferCreateParams;
import com.stripe.param.capital.FinancingOfferListParams;
import com.stripe.param.capital.FinancingOfferMarkDeliveredParams;
import com.stripe.param.capital.FinancingOfferRefillParams;
import com.stripe.param.capital.FinancingOfferRetrieveParams;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * This is an object representing an offer of financing from Stripe Capital to a Connect subaccount.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class FinancingOffer extends ApiResource implements HasId {
  /**
   * This is an object representing the terms of an offer of financing from Stripe Capital to a
   * Connected account. This resource represents the terms accepted by the Connected account, which
   * may differ from those offered.
   */
  @SerializedName("accepted_terms")
  AcceptedTerms acceptedTerms;

  /** The ID of the merchant associated with this financing object. */
  @SerializedName("account")
  String account;

  /**
   * The time at which this financing offer was charged off, if applicable. Given in seconds since
   * unix epoch.
   */
  @SerializedName("charged_off_at")
  Long chargedOffAt;

  /**
   * Two-letter ISO 3166-1 alpha-2 country code of the connected account when the financing offer
   * was created.
   */
  @SerializedName("country")
  String country;

  /** Time at which the offer was created. Given in seconds since unix epoch. */
  @SerializedName("created")
  Long created;

  /**
   * The type of disclaimer to use for a financing offer in user-facing surfaces. The corresponding
   * disclaimer text to use for each disclaimer_variant value can be found in the <a
   * href="https://docs.stripe.com/capital/marketing">marketing docs</a>.
   *
   * <p>One of {@code celtic_us_loan}, {@code fundbox_au_financing}, {@code fundbox_ca_financing},
   * {@code youlend_de_financing}, {@code youlend_fr_financing}, {@code youlend_uk_mca}, or {@code
   * youlend_us_mca}.
   */
  @SerializedName("disclaimer_variant")
  String disclaimerVariant;

  /** Time at which the offer expires. Given in seconds since unix epoch. */
  @SerializedName("expires_after")
  BigDecimal expiresAfter;

  /** Documents associated with a financing offer. */
  @SerializedName("financing_documents")
  FinancingDocuments financingDocuments;

  /**
   * The type of financing being offered.
   *
   * <p>One of {@code cash_advance}, or {@code flex_loan}.
   */
  @SerializedName("financing_type")
  String financingType;

  /** A unique identifier for the financing object. */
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
   * The object type: financing_offer.
   *
   * <p>Equal to {@code capital.financing_offer}.
   */
  @SerializedName("object")
  String object;

  /**
   * This is an object representing the terms of an offer of financing from Stripe Capital to a
   * Connected account. This resource represents both the terms offered to the Connected account.
   */
  @SerializedName("offered_terms")
  OfferedTerms offeredTerms;

  /**
   * Financing product identifier.
   *
   * <p>One of {@code refill}, or {@code standard}.
   */
  @SerializedName("product_type")
  String productType;

  /** The ID of the financing offer that replaced this offer. */
  @SerializedName("replacement")
  String replacement;

  /** The ID of the financing offer that this offer is a replacement for. */
  @SerializedName("replacement_for")
  String replacementFor;

  /**
   * The current status of the offer.
   *
   * <p>One of {@code accepted}, {@code canceled}, {@code completed}, {@code delivered}, {@code
   * expired}, {@code fully_repaid}, {@code paid_out}, {@code rejected}, {@code replaced}, or {@code
   * undelivered}.
   */
  @SerializedName("status")
  String status;

  /**
   * See <a
   * href="https://docs.stripe.com/api/capital/connect_financing_object#financing_offer_object-financing_type">financing_type</a>.
   *
   * <p>One of {@code cash_advance}, {@code fixed_term_loan}, or {@code flex_loan}.
   */
  @SerializedName("type")
  String type;

  /**
   * Retrieves the financing offers available for Connected accounts that belong to your platform.
   */
  public static FinancingOfferCollection list(Map<String, Object> params) throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /**
   * Retrieves the financing offers available for Connected accounts that belong to your platform.
   */
  public static FinancingOfferCollection list(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = "/v1/capital/financing_offers";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, FinancingOfferCollection.class);
  }

  /**
   * Retrieves the financing offers available for Connected accounts that belong to your platform.
   */
  public static FinancingOfferCollection list(FinancingOfferListParams params)
      throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /**
   * Retrieves the financing offers available for Connected accounts that belong to your platform.
   */
  public static FinancingOfferCollection list(
      FinancingOfferListParams params, RequestOptions options) throws StripeException {
    String path = "/v1/capital/financing_offers";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, FinancingOfferCollection.class);
  }

  /**
   * Acknowledges that platform has received and delivered the financing_offer to the intended
   * merchant recipient.
   */
  public FinancingOffer markDelivered() throws StripeException {
    return markDelivered((Map<String, Object>) null, (RequestOptions) null);
  }

  /**
   * Acknowledges that platform has received and delivered the financing_offer to the intended
   * merchant recipient.
   */
  public FinancingOffer markDelivered(RequestOptions options) throws StripeException {
    return markDelivered((Map<String, Object>) null, options);
  }

  /**
   * Acknowledges that platform has received and delivered the financing_offer to the intended
   * merchant recipient.
   */
  public FinancingOffer markDelivered(Map<String, Object> params) throws StripeException {
    return markDelivered(params, (RequestOptions) null);
  }

  /**
   * Acknowledges that platform has received and delivered the financing_offer to the intended
   * merchant recipient.
   */
  public FinancingOffer markDelivered(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/capital/financing_offers/%s/mark_delivered",
            ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, FinancingOffer.class);
  }

  /**
   * Acknowledges that platform has received and delivered the financing_offer to the intended
   * merchant recipient.
   */
  public FinancingOffer markDelivered(FinancingOfferMarkDeliveredParams params)
      throws StripeException {
    return markDelivered(params, (RequestOptions) null);
  }

  /**
   * Acknowledges that platform has received and delivered the financing_offer to the intended
   * merchant recipient.
   */
  public FinancingOffer markDelivered(
      FinancingOfferMarkDeliveredParams params, RequestOptions options) throws StripeException {
    String path =
        String.format(
            "/v1/capital/financing_offers/%s/mark_delivered",
            ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, FinancingOffer.class);
  }

  /** Get the details of the financing offer. */
  public static FinancingOffer retrieve(String financingOffer) throws StripeException {
    return retrieve(financingOffer, (Map<String, Object>) null, (RequestOptions) null);
  }

  /** Get the details of the financing offer. */
  public static FinancingOffer retrieve(String financingOffer, RequestOptions options)
      throws StripeException {
    return retrieve(financingOffer, (Map<String, Object>) null, options);
  }

  /** Get the details of the financing offer. */
  public static FinancingOffer retrieve(
      String financingOffer, Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/capital/financing_offers/%s", ApiResource.urlEncodeId(financingOffer));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, FinancingOffer.class);
  }

  /** Get the details of the financing offer. */
  public static FinancingOffer retrieve(
      String financingOffer, FinancingOfferRetrieveParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/capital/financing_offers/%s", ApiResource.urlEncodeId(financingOffer));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, FinancingOffer.class);
  }

  /**
   * This is an object representing the terms of an offer of financing from Stripe Capital to a
   * Connected account. This resource represents the terms accepted by the Connected account, which
   * may differ from those offered.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class AcceptedTerms extends StripeObject {
    /**
     * Amount of financing offered, in minor units. For example, 1,000 USD is represented as 100000.
     */
    @SerializedName("advance_amount")
    Long advanceAmount;

    /** Currency that the financing offer is transacted in. For example, {@code usd}. */
    @SerializedName("currency")
    String currency;

    /** Fixed fee amount, in minor units. For example, 100 USD is represented as 10000. */
    @SerializedName("fee_amount")
    Long feeAmount;

    /**
     * Populated when the {@code product_type} of the {@code financingoffer} is {@code refill}.
     * Represents the discount amount on remaining premium for the existing loan at payout time.
     */
    @SerializedName("previous_financing_fee_discount_amount")
    Long previousFinancingFeeDiscountAmount;

    /**
     * Total amount due for the financing independent of what's already been paid, in minor units.
     * For example, 100 USD is represented as 10000.
     */
    @SerializedName("total_due_amount")
    Long totalDueAmount;

    /** Per-transaction rate at which Stripe withholds funds to repay the financing. */
    @SerializedName("withhold_rate")
    BigDecimal withholdRate;
  }

  /** Documents associated with a financing offer. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class FinancingDocuments extends StripeObject implements StripeActiveObject {
    /**
     * The primary contract that defines the financing provided to the connected account, including
     * the funded amount, repayment terms, fees, and each party’s obligations. Only available once
     * the financing offer has been paid out.
     */
    @SerializedName("financing_agreement")
    @Getter(lombok.AccessLevel.NONE)
    @Setter(lombok.AccessLevel.NONE)
    ExpandableField<File> financingAgreement;

    /**
     * A state-specific disclosure required by certain US states for sales-based financing. It
     * supplements the main financing agreement and may be generated by Stripe or supplied by a
     * financing partner, depending on the product.
     */
    @SerializedName("state_sales_based_financing_agreement")
    @Getter(lombok.AccessLevel.NONE)
    @Setter(lombok.AccessLevel.NONE)
    ExpandableField<File> stateSalesBasedFinancingAgreement;

    /**
     * A partner-provided contract documenting the transfer or assignment of rights associated with
     * the financing. It is separate from the main financing agreement, and a single financing may
     * have multiple transfer agreements.
     */
    @SerializedName("transfer_agreements")
    List<ExpandableField<File>> transferAgreements;

    /** Get ID of expandable {@code financingAgreement} object. */
    public String getFinancingAgreement() {
      return (this.financingAgreement != null) ? this.financingAgreement.getId() : null;
    }

    public void setFinancingAgreement(String id) {
      this.financingAgreement = ApiResource.setExpandableFieldId(id, this.financingAgreement);
    }

    /** Get expanded {@code financingAgreement}. */
    public File getFinancingAgreementObject() {
      return (this.financingAgreement != null) ? this.financingAgreement.getExpanded() : null;
    }

    public void setFinancingAgreementObject(File expandableObject) {
      this.financingAgreement =
          new ExpandableField<File>(expandableObject.getId(), expandableObject);
    }

    /** Get ID of expandable {@code stateSalesBasedFinancingAgreement} object. */
    public String getStateSalesBasedFinancingAgreement() {
      return (this.stateSalesBasedFinancingAgreement != null)
          ? this.stateSalesBasedFinancingAgreement.getId()
          : null;
    }

    public void setStateSalesBasedFinancingAgreement(String id) {
      this.stateSalesBasedFinancingAgreement =
          ApiResource.setExpandableFieldId(id, this.stateSalesBasedFinancingAgreement);
    }

    /** Get expanded {@code stateSalesBasedFinancingAgreement}. */
    public File getStateSalesBasedFinancingAgreementObject() {
      return (this.stateSalesBasedFinancingAgreement != null)
          ? this.stateSalesBasedFinancingAgreement.getExpanded()
          : null;
    }

    public void setStateSalesBasedFinancingAgreementObject(File expandableObject) {
      this.stateSalesBasedFinancingAgreement =
          new ExpandableField<File>(expandableObject.getId(), expandableObject);
    }

    /** Get IDs of expandable {@code transferAgreements} object list. */
    public List<String> getTransferAgreements() {
      return (this.transferAgreements != null)
          ? this.transferAgreements.stream().map(x -> x.getId()).collect(Collectors.toList())
          : null;
    }

    public void setTransferAgreements(List<String> ids) {
      if (ids == null) {
        this.transferAgreements = null;
        return;
      }
      if (this.transferAgreements != null
          && this.transferAgreements.stream()
              .map(x -> x.getId())
              .collect(Collectors.toList())
              .equals(ids)) {
        // noop if the ids are equal to what are already present
        return;
      }
      this.transferAgreements =
          (ids != null)
              ? ids.stream()
                  .map(id -> new ExpandableField<File>(id, null))
                  .collect(Collectors.toList())
              : null;
    }

    /** Get expanded {@code transferAgreements}. */
    public List<File> getTransferAgreementObjects() {
      return (this.transferAgreements != null)
          ? this.transferAgreements.stream().map(x -> x.getExpanded()).collect(Collectors.toList())
          : null;
    }

    public void setTransferAgreementObjects(List<File> objs) {
      this.transferAgreements =
          objs != null
              ? objs.stream()
                  .map(x -> new ExpandableField<File>(x.getId(), x))
                  .collect(Collectors.toList())
              : null;
    }

    @Override
    public void setResponseGetter(StripeResponseGetter responseGetter) {
      trySetResponseGetter(financingAgreement, responseGetter);
      trySetResponseGetter(stateSalesBasedFinancingAgreement, responseGetter);
      if (transferAgreements != null) {
        transferAgreements.forEach(x -> trySetResponseGetter(x, responseGetter));
      }
    }
  }

  /**
   * This is an object representing the terms of an offer of financing from Stripe Capital to a
   * Connected account. This resource represents both the terms offered to the Connected account.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class OfferedTerms extends StripeObject {
    /**
     * Amount of financing offered, in minor units. For example, 1,000 USD is represented as 100000.
     */
    @SerializedName("advance_amount")
    Long advanceAmount;

    /**
     * Describes the type of user the offer is being extended to.
     *
     * <p>One of {@code newly_eligible_user}, {@code previously_eligible_user}, or {@code
     * repeat_user}.
     */
    @SerializedName("campaign_type")
    String campaignType;

    /** Currency that the financing offer is transacted in. For example, {@code usd}. */
    @SerializedName("currency")
    String currency;

    /** Fixed fee amount, in minor units. For example, 100 USD is represented as 10000. */
    @SerializedName("fee_amount")
    Long feeAmount;

    /**
     * Populated when the {@code product_type} of the {@code financingoffer} is {@code refill}.
     * Represents the discount rate percentage on remaining fee on the existing loan. When the
     * {@code financing_offer} is paid out, the {@code previous_financing_fee_discount_amount} will
     * be computed as the multiple of this rate and the remaining fee.
     */
    @SerializedName("previous_financing_fee_discount_rate")
    BigDecimal previousFinancingFeeDiscountRate;

    /** Per-transaction rate at which Stripe withholds funds to repay the financing. */
    @SerializedName("withhold_rate")
    BigDecimal withholdRate;
  }

  public TestHelpers getTestHelpers() {
    return new TestHelpers(this);
  }

  public static class TestHelpers {
    private final FinancingOffer resource;

    private TestHelpers(FinancingOffer resource) {
      this.resource = resource;
    }

    /** Creates a test financing offer for a connected account. */
    public static FinancingOffer create(Map<String, Object> params) throws StripeException {
      return create(params, (RequestOptions) null);
    }

    /** Creates a test financing offer for a connected account. */
    public static FinancingOffer create(Map<String, Object> params, RequestOptions options)
        throws StripeException {
      String path = "/v1/test_helpers/capital/financing_offers";
      ApiRequest request =
          new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
      return getGlobalResponseGetter().request(request, FinancingOffer.class);
    }

    /** Creates a test financing offer for a connected account. */
    public static FinancingOffer create(FinancingOfferCreateParams params) throws StripeException {
      return create(params, (RequestOptions) null);
    }

    /** Creates a test financing offer for a connected account. */
    public static FinancingOffer create(FinancingOfferCreateParams params, RequestOptions options)
        throws StripeException {
      String path = "/v1/test_helpers/capital/financing_offers";
      ApiResource.checkNullTypedParams(path, params);
      ApiRequest request =
          new ApiRequest(
              BaseAddress.API,
              ApiResource.RequestMethod.POST,
              path,
              ApiRequestParams.paramsToMap(params),
              options);
      return getGlobalResponseGetter().request(request, FinancingOffer.class);
    }

    /** Refills a test financing offer for a connected account. */
    public FinancingOffer refill(Map<String, Object> params) throws StripeException {
      return refill(params, (RequestOptions) null);
    }

    /** Refills a test financing offer for a connected account. */
    public FinancingOffer refill(Map<String, Object> params, RequestOptions options)
        throws StripeException {
      String path =
          String.format(
              "/v1/test_helpers/capital/financing_offers/%s/refill",
              ApiResource.urlEncodeId(this.resource.getId()));
      ApiRequest request =
          new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
      return resource.getResponseGetter().request(request, FinancingOffer.class);
    }

    /** Refills a test financing offer for a connected account. */
    public FinancingOffer refill(FinancingOfferRefillParams params) throws StripeException {
      return refill(params, (RequestOptions) null);
    }

    /** Refills a test financing offer for a connected account. */
    public FinancingOffer refill(FinancingOfferRefillParams params, RequestOptions options)
        throws StripeException {
      String path =
          String.format(
              "/v1/test_helpers/capital/financing_offers/%s/refill",
              ApiResource.urlEncodeId(this.resource.getId()));
      ApiResource.checkNullTypedParams(path, params);
      ApiRequest request =
          new ApiRequest(
              BaseAddress.API,
              ApiResource.RequestMethod.POST,
              path,
              ApiRequestParams.paramsToMap(params),
              options);
      return resource.getResponseGetter().request(request, FinancingOffer.class);
    }
  }

  @Override
  public void setResponseGetter(StripeResponseGetter responseGetter) {
    super.setResponseGetter(responseGetter);
    trySetResponseGetter(financingDocuments, responseGetter);
  }
}
