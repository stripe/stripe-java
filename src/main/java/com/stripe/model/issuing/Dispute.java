// File generated from our OpenAPI spec
package com.stripe.model.issuing;

import com.google.gson.annotations.SerializedName;
import com.stripe.exception.StripeException;
import com.stripe.model.BalanceTransaction;
import com.stripe.model.BalanceTransactionSource;
import com.stripe.model.ExpandableField;
import com.stripe.model.File;
import com.stripe.model.MetadataStore;
import com.stripe.model.StripeActiveObject;
import com.stripe.model.StripeObject;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.param.issuing.DisputeCloseParams;
import com.stripe.param.issuing.DisputeCreateParams;
import com.stripe.param.issuing.DisputeListParams;
import com.stripe.param.issuing.DisputeProvisionalCreditParams;
import com.stripe.param.issuing.DisputeRetrieveParams;
import com.stripe.param.issuing.DisputeSimulateNetworkLifecycleDisputeResponseParams;
import com.stripe.param.issuing.DisputeSimulateNetworkLifecyclePreArbitrationResponseParams;
import com.stripe.param.issuing.DisputeSimulateNetworkLifecyclePreArbitrationSubmissionParams;
import com.stripe.param.issuing.DisputeSubmitParams;
import com.stripe.param.issuing.DisputeUpdateParams;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * As a <a href="https://docs.stripe.com/issuing">card issuer</a>, you can dispute transactions that
 * the cardholder does not recognize, suspects to be fraudulent, or has other issues with.
 *
 * <p>Related guide: <a href="https://docs.stripe.com/issuing/purchases/disputes">Issuing
 * disputes</a>
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class Dispute extends ApiResource
    implements MetadataStore<Dispute>, BalanceTransactionSource {
  /**
   * Disputed amount in the card's currency and in the <a
   * href="https://docs.stripe.com/currencies#zero-decimal">smallest currency unit</a>. Usually the
   * amount of the {@code transaction}, but can differ (usually because of currency fluctuation).
   */
  @SerializedName("amount")
  Long amount;

  /** List of balance transactions associated with the dispute. */
  @SerializedName("balance_transactions")
  List<BalanceTransaction> balanceTransactions;

  /** Time at which the object was created. Measured in seconds since the Unix epoch. */
  @SerializedName("created")
  Long created;

  /** Array of onchain crypto transactions linked to this resource. */
  @SerializedName("crypto_transactions")
  List<Dispute.CryptoTransaction> cryptoTransactions;

  /** The currency the {@code transaction} was made in. */
  @SerializedName("currency")
  String currency;

  @SerializedName("evidence")
  Evidence evidence;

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
   * The enum that describes the dispute loss outcome. If the dispute is not lost, this field will
   * be absent. New enum values may be added in the future, so be sure to handle unknown values.
   *
   * <p>One of {@code cardholder_authentication_issuer_liability}, {@code
   * eci5_token_transaction_with_tavv}, {@code excess_disputes_in_timeframe}, {@code
   * has_not_met_the_minimum_dispute_amount_requirements}, {@code invalid_duplicate_dispute}, {@code
   * invalid_incorrect_amount_dispute}, {@code invalid_no_authorization}, {@code
   * invalid_use_of_disputes}, {@code merchandise_delivered_or_shipped}, {@code
   * merchandise_or_service_as_described}, {@code not_cancelled}, {@code other}, {@code
   * refund_issued}, {@code submitted_beyond_allowable_time_limit}, {@code
   * transaction_3ds_required}, {@code transaction_approved_after_prior_fraud_dispute}, {@code
   * transaction_authorized}, {@code transaction_electronically_read}, {@code
   * transaction_qualifies_for_visa_easy_payment_service}, or {@code transaction_unattended}.
   */
  @SerializedName("loss_reason")
  String lossReason;

  /**
   * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can attach
   * to an object. This can be useful for storing additional information about the object in a
   * structured format.
   */
  @Getter(onMethod_ = {@Override})
  @SerializedName("metadata")
  Map<String, String> metadata;

  /**
   * Incoming information from the card network for this dispute. Includes the acquiring merchant's
   * initial response, pre-arbitration submission, and pre-arbitration response to the dispute.
   */
  @SerializedName("network_lifecycle")
  NetworkLifecycle networkLifecycle;

  /**
   * String representing the object's type. Objects of the same type share the same value.
   *
   * <p>Equal to {@code issuing.dispute}.
   */
  @SerializedName("object")
  String object;

  /** Provisional credit details for this dispute. */
  @SerializedName("provisional_credit")
  ProvisionalCredit provisionalCredit;

  /** Redaction status of this dispute. If the dispute is not redacted, this field will be null. */
  @SerializedName("redaction")
  Redaction redaction;

  /**
   * Current status of the dispute.
   *
   * <p>One of {@code expired}, {@code lost}, {@code submitted}, {@code unsubmitted}, or {@code
   * won}.
   */
  @SerializedName("status")
  String status;

  /** The transaction being disputed. */
  @SerializedName("transaction")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<Transaction> transaction;

  /**
   * <a href="https://docs.stripe.com/api/treasury">Treasury</a> details related to this dispute if
   * it was created on a <a
   * href="https://docs.stripe.com/api/treasury/financial_accounts">FinancialAccount.</a>
   */
  @SerializedName("treasury")
  Treasury treasury;

  /** Get ID of expandable {@code transaction} object. */
  public String getTransaction() {
    return (this.transaction != null) ? this.transaction.getId() : null;
  }

  public void setTransaction(String id) {
    this.transaction = ApiResource.setExpandableFieldId(id, this.transaction);
  }

  /** Get expanded {@code transaction}. */
  public Transaction getTransactionObject() {
    return (this.transaction != null) ? this.transaction.getExpanded() : null;
  }

  public void setTransactionObject(Transaction expandableObject) {
    this.transaction = new ExpandableField<Transaction>(expandableObject.getId(), expandableObject);
  }

  /**
   * Creates an Issuing {@code Dispute} object. Individual pieces of evidence within the {@code
   * evidence} object are optional at this point. Stripe only validates that required evidence is
   * present during submission. Refer to <a
   * href="https://stripe.com/docs/issuing/purchases/disputes#dispute-reasons-and-evidence">Dispute
   * reasons and evidence</a> for more details about evidence requirements.
   */
  public static Dispute create(Map<String, Object> params) throws StripeException {
    return create(params, (RequestOptions) null);
  }

  /**
   * Creates an Issuing {@code Dispute} object. Individual pieces of evidence within the {@code
   * evidence} object are optional at this point. Stripe only validates that required evidence is
   * present during submission. Refer to <a
   * href="https://stripe.com/docs/issuing/purchases/disputes#dispute-reasons-and-evidence">Dispute
   * reasons and evidence</a> for more details about evidence requirements.
   */
  public static Dispute create(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = "/v1/issuing/disputes";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getGlobalResponseGetter().request(request, Dispute.class);
  }

  /**
   * Creates an Issuing {@code Dispute} object. Individual pieces of evidence within the {@code
   * evidence} object are optional at this point. Stripe only validates that required evidence is
   * present during submission. Refer to <a
   * href="https://stripe.com/docs/issuing/purchases/disputes#dispute-reasons-and-evidence">Dispute
   * reasons and evidence</a> for more details about evidence requirements.
   */
  public static Dispute create(DisputeCreateParams params) throws StripeException {
    return create(params, (RequestOptions) null);
  }

  /**
   * Creates an Issuing {@code Dispute} object. Individual pieces of evidence within the {@code
   * evidence} object are optional at this point. Stripe only validates that required evidence is
   * present during submission. Refer to <a
   * href="https://stripe.com/docs/issuing/purchases/disputes#dispute-reasons-and-evidence">Dispute
   * reasons and evidence</a> for more details about evidence requirements.
   */
  public static Dispute create(DisputeCreateParams params, RequestOptions options)
      throws StripeException {
    String path = "/v1/issuing/disputes";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, Dispute.class);
  }

  /**
   * Returns a list of Issuing {@code Dispute} objects. The objects are sorted in descending order
   * by creation date, with the most recently created object appearing first.
   */
  public static DisputeCollection list(Map<String, Object> params) throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /**
   * Returns a list of Issuing {@code Dispute} objects. The objects are sorted in descending order
   * by creation date, with the most recently created object appearing first.
   */
  public static DisputeCollection list(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = "/v1/issuing/disputes";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, DisputeCollection.class);
  }

  /**
   * Returns a list of Issuing {@code Dispute} objects. The objects are sorted in descending order
   * by creation date, with the most recently created object appearing first.
   */
  public static DisputeCollection list(DisputeListParams params) throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /**
   * Returns a list of Issuing {@code Dispute} objects. The objects are sorted in descending order
   * by creation date, with the most recently created object appearing first.
   */
  public static DisputeCollection list(DisputeListParams params, RequestOptions options)
      throws StripeException {
    String path = "/v1/issuing/disputes";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, DisputeCollection.class);
  }

  /** Retrieves an Issuing {@code Dispute} object. */
  public static Dispute retrieve(String dispute) throws StripeException {
    return retrieve(dispute, (Map<String, Object>) null, (RequestOptions) null);
  }

  /** Retrieves an Issuing {@code Dispute} object. */
  public static Dispute retrieve(String dispute, RequestOptions options) throws StripeException {
    return retrieve(dispute, (Map<String, Object>) null, options);
  }

  /** Retrieves an Issuing {@code Dispute} object. */
  public static Dispute retrieve(String dispute, Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = String.format("/v1/issuing/disputes/%s", ApiResource.urlEncodeId(dispute));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, Dispute.class);
  }

  /** Retrieves an Issuing {@code Dispute} object. */
  public static Dispute retrieve(
      String dispute, DisputeRetrieveParams params, RequestOptions options) throws StripeException {
    String path = String.format("/v1/issuing/disputes/%s", ApiResource.urlEncodeId(dispute));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, Dispute.class);
  }

  /**
   * Submits an Issuing {@code Dispute} to the card network. Stripe validates that all evidence
   * fields required for the dispute’s reason are present. For more details, see <a
   * href="https://stripe.com/docs/issuing/purchases/disputes#dispute-reasons-and-evidence">Dispute
   * reasons and evidence</a>.
   */
  public Dispute submit() throws StripeException {
    return submit((Map<String, Object>) null, (RequestOptions) null);
  }

  /**
   * Submits an Issuing {@code Dispute} to the card network. Stripe validates that all evidence
   * fields required for the dispute’s reason are present. For more details, see <a
   * href="https://stripe.com/docs/issuing/purchases/disputes#dispute-reasons-and-evidence">Dispute
   * reasons and evidence</a>.
   */
  public Dispute submit(RequestOptions options) throws StripeException {
    return submit((Map<String, Object>) null, options);
  }

  /**
   * Submits an Issuing {@code Dispute} to the card network. Stripe validates that all evidence
   * fields required for the dispute’s reason are present. For more details, see <a
   * href="https://stripe.com/docs/issuing/purchases/disputes#dispute-reasons-and-evidence">Dispute
   * reasons and evidence</a>.
   */
  public Dispute submit(Map<String, Object> params) throws StripeException {
    return submit(params, (RequestOptions) null);
  }

  /**
   * Submits an Issuing {@code Dispute} to the card network. Stripe validates that all evidence
   * fields required for the dispute’s reason are present. For more details, see <a
   * href="https://stripe.com/docs/issuing/purchases/disputes#dispute-reasons-and-evidence">Dispute
   * reasons and evidence</a>.
   */
  public Dispute submit(Map<String, Object> params, RequestOptions options) throws StripeException {
    String path =
        String.format("/v1/issuing/disputes/%s/submit", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, Dispute.class);
  }

  /**
   * Submits an Issuing {@code Dispute} to the card network. Stripe validates that all evidence
   * fields required for the dispute’s reason are present. For more details, see <a
   * href="https://stripe.com/docs/issuing/purchases/disputes#dispute-reasons-and-evidence">Dispute
   * reasons and evidence</a>.
   */
  public Dispute submit(DisputeSubmitParams params) throws StripeException {
    return submit(params, (RequestOptions) null);
  }

  /**
   * Submits an Issuing {@code Dispute} to the card network. Stripe validates that all evidence
   * fields required for the dispute’s reason are present. For more details, see <a
   * href="https://stripe.com/docs/issuing/purchases/disputes#dispute-reasons-and-evidence">Dispute
   * reasons and evidence</a>.
   */
  public Dispute submit(DisputeSubmitParams params, RequestOptions options) throws StripeException {
    String path =
        String.format("/v1/issuing/disputes/%s/submit", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, Dispute.class);
  }

  /**
   * Updates the specified Issuing {@code Dispute} object by setting the values of the parameters
   * passed. Any parameters not provided will be left unchanged. Properties on the {@code evidence}
   * object can be unset by passing in an empty string.
   */
  @Override
  public Dispute update(Map<String, Object> params) throws StripeException {
    return update(params, (RequestOptions) null);
  }

  /**
   * Updates the specified Issuing {@code Dispute} object by setting the values of the parameters
   * passed. Any parameters not provided will be left unchanged. Properties on the {@code evidence}
   * object can be unset by passing in an empty string.
   */
  @Override
  public Dispute update(Map<String, Object> params, RequestOptions options) throws StripeException {
    String path = String.format("/v1/issuing/disputes/%s", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, Dispute.class);
  }

  /**
   * Updates the specified Issuing {@code Dispute} object by setting the values of the parameters
   * passed. Any parameters not provided will be left unchanged. Properties on the {@code evidence}
   * object can be unset by passing in an empty string.
   */
  public Dispute update(DisputeUpdateParams params) throws StripeException {
    return update(params, (RequestOptions) null);
  }

  /**
   * Updates the specified Issuing {@code Dispute} object by setting the values of the parameters
   * passed. Any parameters not provided will be left unchanged. Properties on the {@code evidence}
   * object can be unset by passing in an empty string.
   */
  public Dispute update(DisputeUpdateParams params, RequestOptions options) throws StripeException {
    String path = String.format("/v1/issuing/disputes/%s", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, Dispute.class);
  }

  /**
   * For more details about CryptoTransaction, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class CryptoTransaction extends StripeObject {
    /**
     * The confirmed crypto transaction details when {@code type} is {@code
     * crypto_transaction_confirmed}; otherwise null.
     */
    @SerializedName("crypto_transaction_confirmed")
    CryptoTransactionConfirmed cryptoTransactionConfirmed;

    /**
     * The failed crypto transaction details when {@code type} is {@code crypto_transaction_failed};
     * otherwise null.
     */
    @SerializedName("crypto_transaction_failed")
    CryptoTransactionFailed cryptoTransactionFailed;

    /** The crypto transaction variant for this array entry. */
    @SerializedName("type")
    String type;

    /**
     * For more details about CryptoTransactionConfirmed, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class CryptoTransactionConfirmed extends StripeObject {
      /** The crypto amount for the confirmed transaction. */
      @SerializedName("amount")
      String amount;

      /** The upcharged MCC amount, if one was applied. */
      @SerializedName("amount_mcc_upcharged")
      String amountMccUpcharged;

      /** The blockchain network for the confirmed transaction. */
      @SerializedName("chain")
      String chain;

      /** When the transaction was confirmed onchain. */
      @SerializedName("confirmed_at")
      Long confirmedAt;

      /** The currency of the crypto transaction amount. */
      @SerializedName("currency")
      String currency;

      /** Fees associated with the transaction. */
      @SerializedName("fees")
      List<Dispute.CryptoTransaction.CryptoTransactionConfirmed.Fee> fees;

      /** The source wallet address for the transaction. */
      @SerializedName("from_address")
      String fromAddress;

      /** Memo metadata attached to the transaction, if present. */
      @SerializedName("memo")
      String memo;

      /** The destination wallet address for the transaction. */
      @SerializedName("to_address")
      String toAddress;

      /** The blockchain transaction hash. */
      @SerializedName("transaction_hash")
      String transactionHash;

      /**
       * For more details about Fee, please refer to the <a href="https://docs.stripe.com/api">API
       * Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Fee extends StripeObject {
        /** The fee amount. */
        @SerializedName("amount")
        String amount;

        /** The fee currency. */
        @SerializedName("currency")
        String currency;

        /** The fee type. */
        @SerializedName("type")
        String type;
      }
    }

    /**
     * For more details about CryptoTransactionFailed, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class CryptoTransactionFailed extends StripeObject {
      /** The crypto amount for the failed transaction. */
      @SerializedName("amount")
      String amount;

      /** The upcharged MCC amount, if one was applied. */
      @SerializedName("amount_mcc_upcharged")
      String amountMccUpcharged;

      /** The blockchain network for the failed transaction. */
      @SerializedName("chain")
      String chain;

      /** The currency of the crypto transaction amount. */
      @SerializedName("currency")
      String currency;

      /** When the transaction failed. */
      @SerializedName("failed_at")
      Long failedAt;

      /** The reason the transaction failed. */
      @SerializedName("failure_reason")
      String failureReason;

      /** Fees associated with the transaction. */
      @SerializedName("fees")
      List<Dispute.CryptoTransaction.CryptoTransactionFailed.Fee> fees;

      /** The source wallet address for the attempted transaction. */
      @SerializedName("from_address")
      String fromAddress;

      /** Memo metadata attached to the transaction, if present. */
      @SerializedName("memo")
      String memo;

      /** The destination wallet address for the attempted transaction when one exists. */
      @SerializedName("to_address")
      String toAddress;

      /** The blockchain transaction hash when one exists. */
      @SerializedName("transaction_hash")
      String transactionHash;

      /**
       * For more details about Fee, please refer to the <a href="https://docs.stripe.com/api">API
       * Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Fee extends StripeObject {
        /** The fee amount. */
        @SerializedName("amount")
        String amount;

        /** The fee currency. */
        @SerializedName("currency")
        String currency;

        /** The fee type. */
        @SerializedName("type")
        String type;
      }
    }
  }

  /**
   * For more details about Evidence, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Evidence extends StripeObject implements StripeActiveObject {
    @SerializedName("canceled")
    Canceled canceled;

    @SerializedName("duplicate")
    Duplicate duplicate;

    @SerializedName("fraudulent")
    Fraudulent fraudulent;

    @SerializedName("merchandise_not_as_described")
    MerchandiseNotAsDescribed merchandiseNotAsDescribed;

    @SerializedName("no_valid_authorization")
    NoValidAuthorization noValidAuthorization;

    @SerializedName("not_received")
    NotReceived notReceived;

    @SerializedName("other")
    Other other;

    /**
     * The reason for filing the dispute. Its value will match the field containing the evidence.
     *
     * <p>One of {@code canceled}, {@code duplicate}, {@code fraudulent}, {@code
     * merchandise_not_as_described}, {@code no_valid_authorization}, {@code not_received}, {@code
     * other}, or {@code service_not_as_described}.
     */
    @SerializedName("reason")
    String reason;

    @SerializedName("service_not_as_described")
    ServiceNotAsDescribed serviceNotAsDescribed;

    /**
     * For more details about Canceled, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Canceled extends StripeObject implements StripeActiveObject {
      /**
       * (ID of a <a href="https://stripe.com/docs/guides/file-upload">file upload</a>) Additional
       * documentation supporting the dispute.
       */
      @SerializedName("additional_documentation")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<File> additionalDocumentation;

      /** Date when order was canceled. */
      @SerializedName("canceled_at")
      Long canceledAt;

      /** Whether the cardholder was provided with a cancellation policy. */
      @SerializedName("cancellation_policy_provided")
      Boolean cancellationPolicyProvided;

      /** Reason for canceling the order. */
      @SerializedName("cancellation_reason")
      String cancellationReason;

      /** Date when the cardholder expected to receive the product. */
      @SerializedName("expected_at")
      Long expectedAt;

      /** Explanation of why the cardholder is disputing this transaction. */
      @SerializedName("explanation")
      String explanation;

      /** Description of the merchandise or service that was purchased. */
      @SerializedName("product_description")
      String productDescription;

      /**
       * Whether the product was a merchandise or service.
       *
       * <p>One of {@code merchandise}, or {@code service}.
       */
      @SerializedName("product_type")
      String productType;

      /**
       * Result of cardholder's attempt to return the product.
       *
       * <p>One of {@code merchant_rejected}, or {@code successful}.
       */
      @SerializedName("return_status")
      String returnStatus;

      /** Date when the product was returned or attempted to be returned. */
      @SerializedName("returned_at")
      Long returnedAt;

      /** Get ID of expandable {@code additionalDocumentation} object. */
      public String getAdditionalDocumentation() {
        return (this.additionalDocumentation != null) ? this.additionalDocumentation.getId() : null;
      }

      public void setAdditionalDocumentation(String id) {
        this.additionalDocumentation =
            ApiResource.setExpandableFieldId(id, this.additionalDocumentation);
      }

      /** Get expanded {@code additionalDocumentation}. */
      public File getAdditionalDocumentationObject() {
        return (this.additionalDocumentation != null)
            ? this.additionalDocumentation.getExpanded()
            : null;
      }

      public void setAdditionalDocumentationObject(File expandableObject) {
        this.additionalDocumentation =
            new ExpandableField<File>(expandableObject.getId(), expandableObject);
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(additionalDocumentation, visitor);
      }
    }

    /**
     * For more details about Duplicate, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Duplicate extends StripeObject implements StripeActiveObject {
      /**
       * (ID of a <a href="https://stripe.com/docs/guides/file-upload">file upload</a>) Additional
       * documentation supporting the dispute.
       */
      @SerializedName("additional_documentation")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<File> additionalDocumentation;

      /**
       * (ID of a <a href="https://stripe.com/docs/guides/file-upload">file upload</a>) Copy of the
       * card statement showing that the product had already been paid for.
       */
      @SerializedName("card_statement")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<File> cardStatement;

      /**
       * (ID of a <a href="https://stripe.com/docs/guides/file-upload">file upload</a>) Copy of the
       * receipt showing that the product had been paid for in cash.
       */
      @SerializedName("cash_receipt")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<File> cashReceipt;

      /**
       * (ID of a <a href="https://stripe.com/docs/guides/file-upload">file upload</a>) Image of the
       * front and back of the check that was used to pay for the product.
       */
      @SerializedName("check_image")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<File> checkImage;

      /** Explanation of why the cardholder is disputing this transaction. */
      @SerializedName("explanation")
      String explanation;

      /**
       * Transaction (e.g., ipi_...) that the disputed transaction is a duplicate of. Of the two or
       * more transactions that are copies of each other, this is original undisputed one.
       */
      @SerializedName("original_transaction")
      String originalTransaction;

      /** Get ID of expandable {@code additionalDocumentation} object. */
      public String getAdditionalDocumentation() {
        return (this.additionalDocumentation != null) ? this.additionalDocumentation.getId() : null;
      }

      public void setAdditionalDocumentation(String id) {
        this.additionalDocumentation =
            ApiResource.setExpandableFieldId(id, this.additionalDocumentation);
      }

      /** Get expanded {@code additionalDocumentation}. */
      public File getAdditionalDocumentationObject() {
        return (this.additionalDocumentation != null)
            ? this.additionalDocumentation.getExpanded()
            : null;
      }

      public void setAdditionalDocumentationObject(File expandableObject) {
        this.additionalDocumentation =
            new ExpandableField<File>(expandableObject.getId(), expandableObject);
      }

      /** Get ID of expandable {@code cardStatement} object. */
      public String getCardStatement() {
        return (this.cardStatement != null) ? this.cardStatement.getId() : null;
      }

      public void setCardStatement(String id) {
        this.cardStatement = ApiResource.setExpandableFieldId(id, this.cardStatement);
      }

      /** Get expanded {@code cardStatement}. */
      public File getCardStatementObject() {
        return (this.cardStatement != null) ? this.cardStatement.getExpanded() : null;
      }

      public void setCardStatementObject(File expandableObject) {
        this.cardStatement = new ExpandableField<File>(expandableObject.getId(), expandableObject);
      }

      /** Get ID of expandable {@code cashReceipt} object. */
      public String getCashReceipt() {
        return (this.cashReceipt != null) ? this.cashReceipt.getId() : null;
      }

      public void setCashReceipt(String id) {
        this.cashReceipt = ApiResource.setExpandableFieldId(id, this.cashReceipt);
      }

      /** Get expanded {@code cashReceipt}. */
      public File getCashReceiptObject() {
        return (this.cashReceipt != null) ? this.cashReceipt.getExpanded() : null;
      }

      public void setCashReceiptObject(File expandableObject) {
        this.cashReceipt = new ExpandableField<File>(expandableObject.getId(), expandableObject);
      }

      /** Get ID of expandable {@code checkImage} object. */
      public String getCheckImage() {
        return (this.checkImage != null) ? this.checkImage.getId() : null;
      }

      public void setCheckImage(String id) {
        this.checkImage = ApiResource.setExpandableFieldId(id, this.checkImage);
      }

      /** Get expanded {@code checkImage}. */
      public File getCheckImageObject() {
        return (this.checkImage != null) ? this.checkImage.getExpanded() : null;
      }

      public void setCheckImageObject(File expandableObject) {
        this.checkImage = new ExpandableField<File>(expandableObject.getId(), expandableObject);
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(additionalDocumentation, visitor);
        visitActiveChild(cardStatement, visitor);
        visitActiveChild(cashReceipt, visitor);
        visitActiveChild(checkImage, visitor);
      }
    }

    /**
     * For more details about Fraudulent, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Fraudulent extends StripeObject implements StripeActiveObject {
      /**
       * (ID of a <a href="https://stripe.com/docs/guides/file-upload">file upload</a>) Additional
       * documentation supporting the dispute.
       */
      @SerializedName("additional_documentation")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<File> additionalDocumentation;

      /** Explanation of why the cardholder is disputing this transaction. */
      @SerializedName("explanation")
      String explanation;

      /** Get ID of expandable {@code additionalDocumentation} object. */
      public String getAdditionalDocumentation() {
        return (this.additionalDocumentation != null) ? this.additionalDocumentation.getId() : null;
      }

      public void setAdditionalDocumentation(String id) {
        this.additionalDocumentation =
            ApiResource.setExpandableFieldId(id, this.additionalDocumentation);
      }

      /** Get expanded {@code additionalDocumentation}. */
      public File getAdditionalDocumentationObject() {
        return (this.additionalDocumentation != null)
            ? this.additionalDocumentation.getExpanded()
            : null;
      }

      public void setAdditionalDocumentationObject(File expandableObject) {
        this.additionalDocumentation =
            new ExpandableField<File>(expandableObject.getId(), expandableObject);
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(additionalDocumentation, visitor);
      }
    }

    /**
     * For more details about MerchandiseNotAsDescribed, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class MerchandiseNotAsDescribed extends StripeObject
        implements StripeActiveObject {
      /**
       * (ID of a <a href="https://stripe.com/docs/guides/file-upload">file upload</a>) Additional
       * documentation supporting the dispute.
       */
      @SerializedName("additional_documentation")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<File> additionalDocumentation;

      /** Explanation of why the cardholder is disputing this transaction. */
      @SerializedName("explanation")
      String explanation;

      /** Date when the product was received. */
      @SerializedName("received_at")
      Long receivedAt;

      /** Description of the cardholder's attempt to return the product. */
      @SerializedName("return_description")
      String returnDescription;

      /**
       * Result of cardholder's attempt to return the product.
       *
       * <p>One of {@code merchant_rejected}, or {@code successful}.
       */
      @SerializedName("return_status")
      String returnStatus;

      /** Date when the product was returned or attempted to be returned. */
      @SerializedName("returned_at")
      Long returnedAt;

      /** Get ID of expandable {@code additionalDocumentation} object. */
      public String getAdditionalDocumentation() {
        return (this.additionalDocumentation != null) ? this.additionalDocumentation.getId() : null;
      }

      public void setAdditionalDocumentation(String id) {
        this.additionalDocumentation =
            ApiResource.setExpandableFieldId(id, this.additionalDocumentation);
      }

      /** Get expanded {@code additionalDocumentation}. */
      public File getAdditionalDocumentationObject() {
        return (this.additionalDocumentation != null)
            ? this.additionalDocumentation.getExpanded()
            : null;
      }

      public void setAdditionalDocumentationObject(File expandableObject) {
        this.additionalDocumentation =
            new ExpandableField<File>(expandableObject.getId(), expandableObject);
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(additionalDocumentation, visitor);
      }
    }

    /**
     * For more details about NoValidAuthorization, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class NoValidAuthorization extends StripeObject implements StripeActiveObject {
      /**
       * (ID of a <a href="https://stripe.com/docs/guides/file-upload">file upload</a>) Additional
       * documentation supporting the dispute.
       */
      @SerializedName("additional_documentation")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<File> additionalDocumentation;

      /** Explanation of why the cardholder is disputing this transaction. */
      @SerializedName("explanation")
      String explanation;

      /** Get ID of expandable {@code additionalDocumentation} object. */
      public String getAdditionalDocumentation() {
        return (this.additionalDocumentation != null) ? this.additionalDocumentation.getId() : null;
      }

      public void setAdditionalDocumentation(String id) {
        this.additionalDocumentation =
            ApiResource.setExpandableFieldId(id, this.additionalDocumentation);
      }

      /** Get expanded {@code additionalDocumentation}. */
      public File getAdditionalDocumentationObject() {
        return (this.additionalDocumentation != null)
            ? this.additionalDocumentation.getExpanded()
            : null;
      }

      public void setAdditionalDocumentationObject(File expandableObject) {
        this.additionalDocumentation =
            new ExpandableField<File>(expandableObject.getId(), expandableObject);
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(additionalDocumentation, visitor);
      }
    }

    /**
     * For more details about NotReceived, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class NotReceived extends StripeObject implements StripeActiveObject {
      /**
       * (ID of a <a href="https://stripe.com/docs/guides/file-upload">file upload</a>) Additional
       * documentation supporting the dispute.
       */
      @SerializedName("additional_documentation")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<File> additionalDocumentation;

      /** Date when the cardholder expected to receive the product. */
      @SerializedName("expected_at")
      Long expectedAt;

      /** Explanation of why the cardholder is disputing this transaction. */
      @SerializedName("explanation")
      String explanation;

      /** Description of the merchandise or service that was purchased. */
      @SerializedName("product_description")
      String productDescription;

      /**
       * Whether the product was a merchandise or service.
       *
       * <p>One of {@code merchandise}, or {@code service}.
       */
      @SerializedName("product_type")
      String productType;

      /** Get ID of expandable {@code additionalDocumentation} object. */
      public String getAdditionalDocumentation() {
        return (this.additionalDocumentation != null) ? this.additionalDocumentation.getId() : null;
      }

      public void setAdditionalDocumentation(String id) {
        this.additionalDocumentation =
            ApiResource.setExpandableFieldId(id, this.additionalDocumentation);
      }

      /** Get expanded {@code additionalDocumentation}. */
      public File getAdditionalDocumentationObject() {
        return (this.additionalDocumentation != null)
            ? this.additionalDocumentation.getExpanded()
            : null;
      }

      public void setAdditionalDocumentationObject(File expandableObject) {
        this.additionalDocumentation =
            new ExpandableField<File>(expandableObject.getId(), expandableObject);
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(additionalDocumentation, visitor);
      }
    }

    /**
     * For more details about Other, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Other extends StripeObject implements StripeActiveObject {
      /**
       * (ID of a <a href="https://stripe.com/docs/guides/file-upload">file upload</a>) Additional
       * documentation supporting the dispute.
       */
      @SerializedName("additional_documentation")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<File> additionalDocumentation;

      /** Explanation of why the cardholder is disputing this transaction. */
      @SerializedName("explanation")
      String explanation;

      /** Description of the merchandise or service that was purchased. */
      @SerializedName("product_description")
      String productDescription;

      /**
       * Whether the product was a merchandise or service.
       *
       * <p>One of {@code merchandise}, or {@code service}.
       */
      @SerializedName("product_type")
      String productType;

      /** Get ID of expandable {@code additionalDocumentation} object. */
      public String getAdditionalDocumentation() {
        return (this.additionalDocumentation != null) ? this.additionalDocumentation.getId() : null;
      }

      public void setAdditionalDocumentation(String id) {
        this.additionalDocumentation =
            ApiResource.setExpandableFieldId(id, this.additionalDocumentation);
      }

      /** Get expanded {@code additionalDocumentation}. */
      public File getAdditionalDocumentationObject() {
        return (this.additionalDocumentation != null)
            ? this.additionalDocumentation.getExpanded()
            : null;
      }

      public void setAdditionalDocumentationObject(File expandableObject) {
        this.additionalDocumentation =
            new ExpandableField<File>(expandableObject.getId(), expandableObject);
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(additionalDocumentation, visitor);
      }
    }

    /**
     * For more details about ServiceNotAsDescribed, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class ServiceNotAsDescribed extends StripeObject implements StripeActiveObject {
      /**
       * (ID of a <a href="https://stripe.com/docs/guides/file-upload">file upload</a>) Additional
       * documentation supporting the dispute.
       */
      @SerializedName("additional_documentation")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<File> additionalDocumentation;

      /** Date when order was canceled. */
      @SerializedName("canceled_at")
      Long canceledAt;

      /** Reason for canceling the order. */
      @SerializedName("cancellation_reason")
      String cancellationReason;

      /** Explanation of why the cardholder is disputing this transaction. */
      @SerializedName("explanation")
      String explanation;

      /** Date when the product was received. */
      @SerializedName("received_at")
      Long receivedAt;

      /** Get ID of expandable {@code additionalDocumentation} object. */
      public String getAdditionalDocumentation() {
        return (this.additionalDocumentation != null) ? this.additionalDocumentation.getId() : null;
      }

      public void setAdditionalDocumentation(String id) {
        this.additionalDocumentation =
            ApiResource.setExpandableFieldId(id, this.additionalDocumentation);
      }

      /** Get expanded {@code additionalDocumentation}. */
      public File getAdditionalDocumentationObject() {
        return (this.additionalDocumentation != null)
            ? this.additionalDocumentation.getExpanded()
            : null;
      }

      public void setAdditionalDocumentationObject(File expandableObject) {
        this.additionalDocumentation =
            new ExpandableField<File>(expandableObject.getId(), expandableObject);
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(additionalDocumentation, visitor);
      }
    }

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      visitActiveChild(canceled, visitor);
      visitActiveChild(duplicate, visitor);
      visitActiveChild(fraudulent, visitor);
      visitActiveChild(merchandiseNotAsDescribed, visitor);
      visitActiveChild(noValidAuthorization, visitor);
      visitActiveChild(notReceived, visitor);
      visitActiveChild(other, visitor);
      visitActiveChild(serviceNotAsDescribed, visitor);
    }
  }

  /**
   * For more details about NetworkLifecycle, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class NetworkLifecycle extends StripeObject {
    /** Information related to the acquiring merchant's initial response to this dispute. */
    @SerializedName("dispute_response")
    DisputeResponse disputeResponse;

    /**
     * Information related to the acquiring merchant's pre-arbitration response for this dispute.
     */
    @SerializedName("pre_arbitration_response")
    PreArbitrationResponse preArbitrationResponse;

    /**
     * Information related to the acquiring merchant's pre-arbitration submission for this dispute.
     */
    @SerializedName("pre_arbitration_submission")
    PreArbitrationSubmission preArbitrationSubmission;

    /**
     * For more details about DisputeResponse, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class DisputeResponse extends StripeObject {
      /** Error message if processing the acquiring merchant's initial dispute response failed. */
      @SerializedName("error")
      String error;

      /**
       * Array of <a href="https://docs.stripe.com/api/files">File</a> ids containing evidence the
       * acquiring merchant provided in support of their initial dispute response.
       */
      @SerializedName("merchant_evidence_files")
      List<String> merchantEvidenceFiles;
    }

    /**
     * For more details about PreArbitrationResponse, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class PreArbitrationResponse extends StripeObject {
      /** Error message if processing the acquiring merchant's pre-arbitration response failed. */
      @SerializedName("error")
      String error;

      /**
       * Array of <a href="https://docs.stripe.com/api/files">File</a> ids containing evidence the
       * acquiring merchant provided with their pre-arbitration response.
       */
      @SerializedName("merchant_evidence_files")
      List<String> merchantEvidenceFiles;
    }

    /**
     * For more details about PreArbitrationSubmission, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class PreArbitrationSubmission extends StripeObject {
      /** Error message if processing the acquiring merchant's pre-arbitration submission failed. */
      @SerializedName("error")
      String error;

      /**
       * Array of <a href="https://docs.stripe.com/api/files">File</a> ids containing evidence the
       * acquiring merchant provided with their pre-arbitration submission.
       */
      @SerializedName("merchant_evidence_files")
      List<String> merchantEvidenceFiles;
    }
  }

  /**
   * For more details about ProvisionalCredit, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class ProvisionalCredit extends StripeObject {
    /** The time by which the platform must grant a provisional credit to the consumer. */
    @SerializedName("grant_deadline")
    Long grantDeadline;

    /** The time at which the platform reported granting the provisional credit. */
    @SerializedName("granted_at")
    Long grantedAt;

    /** The earliest time after which the platform can revoke the provisional credit. */
    @SerializedName("revocable_after")
    Long revocableAfter;

    /** The time at which the platform reported revoking the provisional credit. */
    @SerializedName("revoked_at")
    Long revokedAt;

    /**
     * The status of the provisional credit obligation.
     *
     * <p>One of {@code delinquent}, {@code granted}, {@code not_required}, {@code permanent},
     * {@code required}, {@code revocable}, {@code revocation_notice_period}, or {@code revoked}.
     */
    @SerializedName("status")
    String status;
  }

  /**
   * For more details about Redaction, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Redaction extends StripeObject {
    /**
     * Indicates whether this object and its related objects have been redacted or not.
     *
     * <p>One of {@code processing}, {@code redacted}, or {@code validated}.
     */
    @SerializedName("status")
    String status;
  }

  /**
   * For more details about Treasury, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Treasury extends StripeObject {
    /**
     * The Treasury <a href="https://docs.stripe.com/api/treasury/debit_reversals">DebitReversal</a>
     * representing this Issuing dispute
     */
    @SerializedName("debit_reversal")
    String debitReversal;

    /**
     * The Treasury <a href="https://docs.stripe.com/api/treasury/received_debits">ReceivedDebit</a>
     * that is being disputed.
     */
    @SerializedName("received_debit")
    String receivedDebit;
  }

  public TestHelpers getTestHelpers() {
    return new TestHelpers(this);
  }

  public static class TestHelpers {
    private final Dispute resource;

    private TestHelpers(Dispute resource) {
      this.resource = resource;
    }

    /** Test helper: closes an Issuing dispute in a sandbox as won or lost. */
    public Dispute close(Map<String, Object> params) throws StripeException {
      return close(params, (RequestOptions) null);
    }

    /** Test helper: closes an Issuing dispute in a sandbox as won or lost. */
    public Dispute close(Map<String, Object> params, RequestOptions options)
        throws StripeException {
      String path =
          String.format(
              "/v1/test_helpers/issuing/disputes/%s/close",
              ApiResource.urlEncodeId(this.resource.getId()));
      ApiRequest request =
          resource.buildApiRequest(
              BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
      return resource.getResponseGetter().request(request, Dispute.class);
    }

    /** Test helper: closes an Issuing dispute in a sandbox as won or lost. */
    public Dispute close(DisputeCloseParams params) throws StripeException {
      return close(params, (RequestOptions) null);
    }

    /** Test helper: closes an Issuing dispute in a sandbox as won or lost. */
    public Dispute close(DisputeCloseParams params, RequestOptions options) throws StripeException {
      String path =
          String.format(
              "/v1/test_helpers/issuing/disputes/%s/close",
              ApiResource.urlEncodeId(this.resource.getId()));
      ApiResource.checkNullTypedParams(path, params);
      ApiRequest request =
          resource.buildApiRequest(
              BaseAddress.API,
              ApiResource.RequestMethod.POST,
              path,
              ApiRequestParams.paramsToMap(params),
              options);
      return resource.getResponseGetter().request(request, Dispute.class);
    }

    /**
     * Test helper: overrides the {@code grant_deadline} and {@code revocable_after} timestamps on
     * an Issuing dispute’s provisional credit in a sandbox, allowing tests to simulate timer-driven
     * status transitions without waiting for real regulatory deadlines to pass.
     */
    public Dispute provisionalCredit() throws StripeException {
      return provisionalCredit((Map<String, Object>) null, (RequestOptions) null);
    }

    /**
     * Test helper: overrides the {@code grant_deadline} and {@code revocable_after} timestamps on
     * an Issuing dispute’s provisional credit in a sandbox, allowing tests to simulate timer-driven
     * status transitions without waiting for real regulatory deadlines to pass.
     */
    public Dispute provisionalCredit(RequestOptions options) throws StripeException {
      return provisionalCredit((Map<String, Object>) null, options);
    }

    /**
     * Test helper: overrides the {@code grant_deadline} and {@code revocable_after} timestamps on
     * an Issuing dispute’s provisional credit in a sandbox, allowing tests to simulate timer-driven
     * status transitions without waiting for real regulatory deadlines to pass.
     */
    public Dispute provisionalCredit(Map<String, Object> params) throws StripeException {
      return provisionalCredit(params, (RequestOptions) null);
    }

    /**
     * Test helper: overrides the {@code grant_deadline} and {@code revocable_after} timestamps on
     * an Issuing dispute’s provisional credit in a sandbox, allowing tests to simulate timer-driven
     * status transitions without waiting for real regulatory deadlines to pass.
     */
    public Dispute provisionalCredit(Map<String, Object> params, RequestOptions options)
        throws StripeException {
      String path =
          String.format(
              "/v1/test_helpers/issuing/disputes/%s/provisional_credit",
              ApiResource.urlEncodeId(this.resource.getId()));
      ApiRequest request =
          resource.buildApiRequest(
              BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
      return resource.getResponseGetter().request(request, Dispute.class);
    }

    /**
     * Test helper: overrides the {@code grant_deadline} and {@code revocable_after} timestamps on
     * an Issuing dispute’s provisional credit in a sandbox, allowing tests to simulate timer-driven
     * status transitions without waiting for real regulatory deadlines to pass.
     */
    public Dispute provisionalCredit(DisputeProvisionalCreditParams params) throws StripeException {
      return provisionalCredit(params, (RequestOptions) null);
    }

    /**
     * Test helper: overrides the {@code grant_deadline} and {@code revocable_after} timestamps on
     * an Issuing dispute’s provisional credit in a sandbox, allowing tests to simulate timer-driven
     * status transitions without waiting for real regulatory deadlines to pass.
     */
    public Dispute provisionalCredit(DisputeProvisionalCreditParams params, RequestOptions options)
        throws StripeException {
      String path =
          String.format(
              "/v1/test_helpers/issuing/disputes/%s/provisional_credit",
              ApiResource.urlEncodeId(this.resource.getId()));
      ApiResource.checkNullTypedParams(path, params);
      ApiRequest request =
          resource.buildApiRequest(
              BaseAddress.API,
              ApiResource.RequestMethod.POST,
              path,
              ApiRequestParams.paramsToMap(params),
              options);
      return resource.getResponseGetter().request(request, Dispute.class);
    }

    /**
     * Test helper: populates {@code network_lifecycle.dispute_response} on a Visa Issuing Dispute
     * in a sandbox using placeholder file tokens. Only supported for Visa disputes.
     */
    public Dispute simulateNetworkLifecycleDisputeResponse(Map<String, Object> params)
        throws StripeException {
      return simulateNetworkLifecycleDisputeResponse(params, (RequestOptions) null);
    }

    /**
     * Test helper: populates {@code network_lifecycle.dispute_response} on a Visa Issuing Dispute
     * in a sandbox using placeholder file tokens. Only supported for Visa disputes.
     */
    public Dispute simulateNetworkLifecycleDisputeResponse(
        Map<String, Object> params, RequestOptions options) throws StripeException {
      String path =
          String.format(
              "/v1/test_helpers/issuing/disputes/%s/simulate_network_lifecycle_dispute_response",
              ApiResource.urlEncodeId(this.resource.getId()));
      ApiRequest request =
          resource.buildApiRequest(
              BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
      return resource.getResponseGetter().request(request, Dispute.class);
    }

    /**
     * Test helper: populates {@code network_lifecycle.dispute_response} on a Visa Issuing Dispute
     * in a sandbox using placeholder file tokens. Only supported for Visa disputes.
     */
    public Dispute simulateNetworkLifecycleDisputeResponse(
        DisputeSimulateNetworkLifecycleDisputeResponseParams params) throws StripeException {
      return simulateNetworkLifecycleDisputeResponse(params, (RequestOptions) null);
    }

    /**
     * Test helper: populates {@code network_lifecycle.dispute_response} on a Visa Issuing Dispute
     * in a sandbox using placeholder file tokens. Only supported for Visa disputes.
     */
    public Dispute simulateNetworkLifecycleDisputeResponse(
        DisputeSimulateNetworkLifecycleDisputeResponseParams params, RequestOptions options)
        throws StripeException {
      String path =
          String.format(
              "/v1/test_helpers/issuing/disputes/%s/simulate_network_lifecycle_dispute_response",
              ApiResource.urlEncodeId(this.resource.getId()));
      ApiResource.checkNullTypedParams(path, params);
      ApiRequest request =
          resource.buildApiRequest(
              BaseAddress.API,
              ApiResource.RequestMethod.POST,
              path,
              ApiRequestParams.paramsToMap(params),
              options);
      return resource.getResponseGetter().request(request, Dispute.class);
    }

    /**
     * Test helper: populates {@code network_lifecycle.pre_arbitration_response} on a Visa Issuing
     * Dispute in a sandbox using placeholder file tokens. Only supported for Visa disputes in the
     * collaboration flow.
     */
    public Dispute simulateNetworkLifecyclePreArbitrationResponse(Map<String, Object> params)
        throws StripeException {
      return simulateNetworkLifecyclePreArbitrationResponse(params, (RequestOptions) null);
    }

    /**
     * Test helper: populates {@code network_lifecycle.pre_arbitration_response} on a Visa Issuing
     * Dispute in a sandbox using placeholder file tokens. Only supported for Visa disputes in the
     * collaboration flow.
     */
    public Dispute simulateNetworkLifecyclePreArbitrationResponse(
        Map<String, Object> params, RequestOptions options) throws StripeException {
      String path =
          String.format(
              "/v1/test_helpers/issuing/disputes/%s/simulate_network_lifecycle_pre_arbitration_response",
              ApiResource.urlEncodeId(this.resource.getId()));
      ApiRequest request =
          resource.buildApiRequest(
              BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
      return resource.getResponseGetter().request(request, Dispute.class);
    }

    /**
     * Test helper: populates {@code network_lifecycle.pre_arbitration_response} on a Visa Issuing
     * Dispute in a sandbox using placeholder file tokens. Only supported for Visa disputes in the
     * collaboration flow.
     */
    public Dispute simulateNetworkLifecyclePreArbitrationResponse(
        DisputeSimulateNetworkLifecyclePreArbitrationResponseParams params) throws StripeException {
      return simulateNetworkLifecyclePreArbitrationResponse(params, (RequestOptions) null);
    }

    /**
     * Test helper: populates {@code network_lifecycle.pre_arbitration_response} on a Visa Issuing
     * Dispute in a sandbox using placeholder file tokens. Only supported for Visa disputes in the
     * collaboration flow.
     */
    public Dispute simulateNetworkLifecyclePreArbitrationResponse(
        DisputeSimulateNetworkLifecyclePreArbitrationResponseParams params, RequestOptions options)
        throws StripeException {
      String path =
          String.format(
              "/v1/test_helpers/issuing/disputes/%s/simulate_network_lifecycle_pre_arbitration_response",
              ApiResource.urlEncodeId(this.resource.getId()));
      ApiResource.checkNullTypedParams(path, params);
      ApiRequest request =
          resource.buildApiRequest(
              BaseAddress.API,
              ApiResource.RequestMethod.POST,
              path,
              ApiRequestParams.paramsToMap(params),
              options);
      return resource.getResponseGetter().request(request, Dispute.class);
    }

    /**
     * Test helper: populates {@code network_lifecycle.pre_arbitration_submission} on a Visa Issuing
     * Dispute in a sandbox using placeholder file tokens. Only supported for Visa disputes.
     */
    public Dispute simulateNetworkLifecyclePreArbitrationSubmission(Map<String, Object> params)
        throws StripeException {
      return simulateNetworkLifecyclePreArbitrationSubmission(params, (RequestOptions) null);
    }

    /**
     * Test helper: populates {@code network_lifecycle.pre_arbitration_submission} on a Visa Issuing
     * Dispute in a sandbox using placeholder file tokens. Only supported for Visa disputes.
     */
    public Dispute simulateNetworkLifecyclePreArbitrationSubmission(
        Map<String, Object> params, RequestOptions options) throws StripeException {
      String path =
          String.format(
              "/v1/test_helpers/issuing/disputes/%s/simulate_network_lifecycle_pre_arbitration_submission",
              ApiResource.urlEncodeId(this.resource.getId()));
      ApiRequest request =
          resource.buildApiRequest(
              BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
      return resource.getResponseGetter().request(request, Dispute.class);
    }

    /**
     * Test helper: populates {@code network_lifecycle.pre_arbitration_submission} on a Visa Issuing
     * Dispute in a sandbox using placeholder file tokens. Only supported for Visa disputes.
     */
    public Dispute simulateNetworkLifecyclePreArbitrationSubmission(
        DisputeSimulateNetworkLifecyclePreArbitrationSubmissionParams params)
        throws StripeException {
      return simulateNetworkLifecyclePreArbitrationSubmission(params, (RequestOptions) null);
    }

    /**
     * Test helper: populates {@code network_lifecycle.pre_arbitration_submission} on a Visa Issuing
     * Dispute in a sandbox using placeholder file tokens. Only supported for Visa disputes.
     */
    public Dispute simulateNetworkLifecyclePreArbitrationSubmission(
        DisputeSimulateNetworkLifecyclePreArbitrationSubmissionParams params,
        RequestOptions options)
        throws StripeException {
      String path =
          String.format(
              "/v1/test_helpers/issuing/disputes/%s/simulate_network_lifecycle_pre_arbitration_submission",
              ApiResource.urlEncodeId(this.resource.getId()));
      ApiResource.checkNullTypedParams(path, params);
      ApiRequest request =
          resource.buildApiRequest(
              BaseAddress.API,
              ApiResource.RequestMethod.POST,
              path,
              ApiRequestParams.paramsToMap(params),
              options);
      return resource.getResponseGetter().request(request, Dispute.class);
    }
  }

  @Override
  public void forEachActiveChild(
      java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
    if (balanceTransactions != null) {
      balanceTransactions.forEach(x -> visitActiveChild(x, visitor));
    }
    visitActiveChild(evidence, visitor);
    visitActiveChild(transaction, visitor);
  }
}
