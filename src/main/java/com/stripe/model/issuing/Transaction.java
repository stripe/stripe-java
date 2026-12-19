// File generated from our OpenAPI spec
package com.stripe.model.issuing;

import com.google.gson.annotations.SerializedName;
import com.stripe.exception.StripeException;
import com.stripe.model.BalanceTransaction;
import com.stripe.model.BalanceTransactionSource;
import com.stripe.model.ExpandableField;
import com.stripe.model.MetadataStore;
import com.stripe.model.StripeObject;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.param.issuing.TransactionCreateForceCaptureParams;
import com.stripe.param.issuing.TransactionCreateUnlinkedRefundParams;
import com.stripe.param.issuing.TransactionListParams;
import com.stripe.param.issuing.TransactionRefundParams;
import com.stripe.param.issuing.TransactionRetrieveParams;
import com.stripe.param.issuing.TransactionUpdateParams;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * Any use of an <a href="https://docs.stripe.com/issuing">issued card</a> that results in funds
 * entering or leaving your Stripe account, such as a completed purchase or refund, is represented
 * by an Issuing {@code Transaction} object.
 *
 * <p>Related guide: <a href="https://docs.stripe.com/issuing/purchases/transactions">Issued card
 * transactions</a>
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class Transaction extends ApiResource
    implements MetadataStore<Transaction>, BalanceTransactionSource {
  /**
   * The transaction amount, which will be reflected in your balance. This amount is in your
   * currency and in the <a href="https://docs.stripe.com/currencies#zero-decimal">smallest currency
   * unit</a>.
   */
  @SerializedName("amount")
  Long amount;

  /**
   * Detailed breakdown of amount components. These amounts are denominated in {@code currency} and
   * in the <a href="https://docs.stripe.com/currencies#zero-decimal">smallest currency unit</a>.
   */
  @SerializedName("amount_details")
  AmountDetails amountDetails;

  /**
   * Details about ATM activity, such as the ATM name and location. Present only for ATM
   * transactions (MCC 6011) on supported networks; null otherwise.
   */
  @SerializedName("atm_data")
  AtmData atmData;

  /** The {@code Authorization} object that led to this transaction. */
  @SerializedName("authorization")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<Authorization> authorization;

  /**
   * ID of the <a href="https://docs.stripe.com/api/balance_transactions">balance transaction</a>
   * associated with this transaction.
   */
  @SerializedName("balance_transaction")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<BalanceTransaction> balanceTransaction;

  /** The card used to make this transaction. */
  @SerializedName("card")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<Card> card;

  /** The cardholder to whom this transaction belongs. */
  @SerializedName("cardholder")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<Cardholder> cardholder;

  /** Time at which the object was created. Measured in seconds since the Unix epoch. */
  @SerializedName("created")
  Long created;

  /** Array of onchain crypto transactions linked to this resource. */
  @SerializedName("crypto_transactions")
  List<Transaction.CryptoTransaction> cryptoTransactions;

  /**
   * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency code</a>,
   * in lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported currency</a>.
   */
  @SerializedName("currency")
  String currency;

  /** If you've disputed the transaction, the ID of the dispute. */
  @SerializedName("dispute")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<Dispute> dispute;

  /** Details about the credential used on this transaction, if flexed. */
  @SerializedName("flexible_credential")
  FlexibleCredential flexibleCredential;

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
   * The amount that the merchant will receive, denominated in {@code merchant_currency} and in the
   * <a href="https://docs.stripe.com/currencies#zero-decimal">smallest currency unit</a>. It will
   * be different from {@code amount} if the merchant is taking payment in a different currency.
   */
  @SerializedName("merchant_amount")
  Long merchantAmount;

  /**
   * The exchange rate used by the network to convert the {@code merchant_amount} to {@code amount}.
   * The {@code merchant_amount} multiplied with this rate will equal to the {@code amount}.
   */
  @SerializedName("merchant_amount_exchange_rate")
  BigDecimal merchantAmountExchangeRate;

  /** The currency with which the merchant is taking payment. */
  @SerializedName("merchant_currency")
  String merchantCurrency;

  @SerializedName("merchant_data")
  MerchantData merchantData;

  /**
   * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can attach
   * to an object. This can be useful for storing additional information about the object in a
   * structured format.
   */
  @Getter(onMethod_ = {@Override})
  @SerializedName("metadata")
  Map<String, String> metadata;

  /** Details about the transaction, such as processing dates, set by the card network. */
  @SerializedName("network_data")
  NetworkData networkData;

  /**
   * String representing the object's type. Objects of the same type share the same value.
   *
   * <p>Equal to {@code issuing.transaction}.
   */
  @SerializedName("object")
  String object;

  /** Additional purchase information that is optionally provided by the merchant. */
  @SerializedName("purchase_details")
  PurchaseDetails purchaseDetails;

  /**
   * Redaction status of this transaction. If the transaction is not redacted, this field will be
   * null.
   */
  @SerializedName("redaction")
  Redaction redaction;

  /**
   * The ID of the <a href="https://docs.stripe.com/api/issuing/settlements">settlement</a> to which
   * this transaction belongs.
   */
  @SerializedName("settlement")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<Settlement> settlement;

  /** Details about the transaction for settlement reconciliation. */
  @SerializedName("settlement_details")
  SettlementDetails settlementDetails;

  /**
   * <a href="https://docs.stripe.com/api/issuing/tokens/object">Token</a> object used for this
   * transaction. If a network token was not used for this transaction, this field will be null.
   */
  @SerializedName("token")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<Token> token;

  /**
   * <a href="https://docs.stripe.com/api/treasury">Treasury</a> details related to this transaction
   * if it was created on a [FinancialAccount](/docs/api/treasury/financial_accounts
   */
  @SerializedName("treasury")
  Treasury treasury;

  /**
   * The nature of the transaction.
   *
   * <p>One of {@code capture}, or {@code refund}.
   */
  @SerializedName("type")
  String type;

  /**
   * The digital wallet used for this transaction. One of {@code apple_pay}, {@code google_pay}, or
   * {@code samsung_pay}.
   */
  @SerializedName("wallet")
  String wallet;

  /** Get ID of expandable {@code authorization} object. */
  public String getAuthorization() {
    return (this.authorization != null) ? this.authorization.getId() : null;
  }

  public void setAuthorization(String id) {
    this.authorization = ApiResource.setExpandableFieldId(id, this.authorization);
  }

  /** Get expanded {@code authorization}. */
  public Authorization getAuthorizationObject() {
    return (this.authorization != null) ? this.authorization.getExpanded() : null;
  }

  public void setAuthorizationObject(Authorization expandableObject) {
    this.authorization =
        new ExpandableField<Authorization>(expandableObject.getId(), expandableObject);
  }

  /** Get ID of expandable {@code balanceTransaction} object. */
  public String getBalanceTransaction() {
    return (this.balanceTransaction != null) ? this.balanceTransaction.getId() : null;
  }

  public void setBalanceTransaction(String id) {
    this.balanceTransaction = ApiResource.setExpandableFieldId(id, this.balanceTransaction);
  }

  /** Get expanded {@code balanceTransaction}. */
  public BalanceTransaction getBalanceTransactionObject() {
    return (this.balanceTransaction != null) ? this.balanceTransaction.getExpanded() : null;
  }

  public void setBalanceTransactionObject(BalanceTransaction expandableObject) {
    this.balanceTransaction =
        new ExpandableField<BalanceTransaction>(expandableObject.getId(), expandableObject);
  }

  /** Get ID of expandable {@code card} object. */
  public String getCard() {
    return (this.card != null) ? this.card.getId() : null;
  }

  public void setCard(String id) {
    this.card = ApiResource.setExpandableFieldId(id, this.card);
  }

  /** Get expanded {@code card}. */
  public Card getCardObject() {
    return (this.card != null) ? this.card.getExpanded() : null;
  }

  public void setCardObject(Card expandableObject) {
    this.card = new ExpandableField<Card>(expandableObject.getId(), expandableObject);
  }

  /** Get ID of expandable {@code cardholder} object. */
  public String getCardholder() {
    return (this.cardholder != null) ? this.cardholder.getId() : null;
  }

  public void setCardholder(String id) {
    this.cardholder = ApiResource.setExpandableFieldId(id, this.cardholder);
  }

  /** Get expanded {@code cardholder}. */
  public Cardholder getCardholderObject() {
    return (this.cardholder != null) ? this.cardholder.getExpanded() : null;
  }

  public void setCardholderObject(Cardholder expandableObject) {
    this.cardholder = new ExpandableField<Cardholder>(expandableObject.getId(), expandableObject);
  }

  /** Get ID of expandable {@code dispute} object. */
  public String getDispute() {
    return (this.dispute != null) ? this.dispute.getId() : null;
  }

  public void setDispute(String id) {
    this.dispute = ApiResource.setExpandableFieldId(id, this.dispute);
  }

  /** Get expanded {@code dispute}. */
  public Dispute getDisputeObject() {
    return (this.dispute != null) ? this.dispute.getExpanded() : null;
  }

  public void setDisputeObject(Dispute expandableObject) {
    this.dispute = new ExpandableField<Dispute>(expandableObject.getId(), expandableObject);
  }

  /** Get ID of expandable {@code settlement} object. */
  public String getSettlement() {
    return (this.settlement != null) ? this.settlement.getId() : null;
  }

  public void setSettlement(String id) {
    this.settlement = ApiResource.setExpandableFieldId(id, this.settlement);
  }

  /** Get expanded {@code settlement}. */
  public Settlement getSettlementObject() {
    return (this.settlement != null) ? this.settlement.getExpanded() : null;
  }

  public void setSettlementObject(Settlement expandableObject) {
    this.settlement = new ExpandableField<Settlement>(expandableObject.getId(), expandableObject);
  }

  /** Get ID of expandable {@code token} object. */
  public String getToken() {
    return (this.token != null) ? this.token.getId() : null;
  }

  public void setToken(String id) {
    this.token = ApiResource.setExpandableFieldId(id, this.token);
  }

  /** Get expanded {@code token}. */
  public Token getTokenObject() {
    return (this.token != null) ? this.token.getExpanded() : null;
  }

  public void setTokenObject(Token expandableObject) {
    this.token = new ExpandableField<Token>(expandableObject.getId(), expandableObject);
  }

  /**
   * Returns a list of Issuing {@code Transaction} objects. The objects are sorted in descending
   * order by creation date, with the most recently created object appearing first.
   */
  public static TransactionCollection list(Map<String, Object> params) throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /**
   * Returns a list of Issuing {@code Transaction} objects. The objects are sorted in descending
   * order by creation date, with the most recently created object appearing first.
   */
  public static TransactionCollection list(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = "/v1/issuing/transactions";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, TransactionCollection.class);
  }

  /**
   * Returns a list of Issuing {@code Transaction} objects. The objects are sorted in descending
   * order by creation date, with the most recently created object appearing first.
   */
  public static TransactionCollection list(TransactionListParams params) throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /**
   * Returns a list of Issuing {@code Transaction} objects. The objects are sorted in descending
   * order by creation date, with the most recently created object appearing first.
   */
  public static TransactionCollection list(TransactionListParams params, RequestOptions options)
      throws StripeException {
    String path = "/v1/issuing/transactions";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, TransactionCollection.class);
  }

  /** Retrieves an Issuing {@code Transaction} object. */
  public static Transaction retrieve(String transaction) throws StripeException {
    return retrieve(transaction, (Map<String, Object>) null, (RequestOptions) null);
  }

  /** Retrieves an Issuing {@code Transaction} object. */
  public static Transaction retrieve(String transaction, RequestOptions options)
      throws StripeException {
    return retrieve(transaction, (Map<String, Object>) null, options);
  }

  /** Retrieves an Issuing {@code Transaction} object. */
  public static Transaction retrieve(
      String transaction, Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/issuing/transactions/%s", ApiResource.urlEncodeId(transaction));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, Transaction.class);
  }

  /** Retrieves an Issuing {@code Transaction} object. */
  public static Transaction retrieve(
      String transaction, TransactionRetrieveParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/issuing/transactions/%s", ApiResource.urlEncodeId(transaction));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, Transaction.class);
  }

  /**
   * Updates the specified Issuing {@code Transaction} object by setting the values of the
   * parameters passed. Any parameters not provided will be left unchanged.
   */
  @Override
  public Transaction update(Map<String, Object> params) throws StripeException {
    return update(params, (RequestOptions) null);
  }

  /**
   * Updates the specified Issuing {@code Transaction} object by setting the values of the
   * parameters passed. Any parameters not provided will be left unchanged.
   */
  @Override
  public Transaction update(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/issuing/transactions/%s", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, Transaction.class);
  }

  /**
   * Updates the specified Issuing {@code Transaction} object by setting the values of the
   * parameters passed. Any parameters not provided will be left unchanged.
   */
  public Transaction update(TransactionUpdateParams params) throws StripeException {
    return update(params, (RequestOptions) null);
  }

  /**
   * Updates the specified Issuing {@code Transaction} object by setting the values of the
   * parameters passed. Any parameters not provided will be left unchanged.
   */
  public Transaction update(TransactionUpdateParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/issuing/transactions/%s", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, Transaction.class);
  }

  /**
   * For more details about AmountDetails, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class AmountDetails extends StripeObject {
    /** The fee charged by the ATM for the cash withdrawal. */
    @SerializedName("atm_fee")
    Long atmFee;

    /** The amount of cash requested by the cardholder. */
    @SerializedName("cashback_amount")
    Long cashbackAmount;
  }

  /**
   * For more details about AtmData, please refer to the <a href="https://docs.stripe.com/api">API
   * Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class AtmData extends StripeObject {
    /**
     * The ATM location as provided by the card network, such as a street address or branch
     * descriptor. Not a validated postal address.
     */
    @SerializedName("location_descriptor")
    String locationDescriptor;

    /**
     * The ATM institution or operator name, label, or identifier as provided by the card network.
     * Not guaranteed to be human-readable.
     */
    @SerializedName("name_descriptor")
    String nameDescriptor;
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
      List<Transaction.CryptoTransaction.CryptoTransactionConfirmed.Fee> fees;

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
      List<Transaction.CryptoTransaction.CryptoTransactionFailed.Fee> fees;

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
   * For more details about FlexibleCredential, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class FlexibleCredential extends StripeObject {
    /**
     * The funding source of the secondary credential.
     *
     * <p>One of {@code credit}, {@code debit}, or {@code prepaid}.
     */
    @SerializedName("funding")
    String funding;
  }

  /**
   * For more details about MerchantData, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class MerchantData extends StripeObject {
    /**
     * A categorization of the seller's type of business. See our <a
     * href="https://docs.stripe.com/issuing/merchant-categories">merchant categories guide</a> for
     * a list of possible values.
     */
    @SerializedName("category")
    String category;

    /** The merchant category code for the seller’s business. */
    @SerializedName("category_code")
    String categoryCode;

    /** City where the seller is located. */
    @SerializedName("city")
    String city;

    /** Country where the seller is located. */
    @SerializedName("country")
    String country;

    /** Name of the seller. */
    @SerializedName("name")
    String name;

    /**
     * Identifier assigned to the seller by the card network. Different card networks may assign
     * different network_id fields to the same merchant.
     */
    @SerializedName("network_id")
    String networkId;

    /**
     * The identifier of the payment facilitator (PayFac) that processed this authorization, as
     * assigned by the card network. Null when the transaction was not processed through a PayFac.
     */
    @SerializedName("payment_facilitator_id")
    String paymentFacilitatorId;

    /** Postal code where the seller is located. */
    @SerializedName("postal_code")
    String postalCode;

    /** State where the seller is located. */
    @SerializedName("state")
    String state;

    /**
     * The identifier of the sub-merchant involved in this authorization, as assigned by the payment
     * facilitator. Null when the transaction was not processed through a PayFac or when no
     * sub-merchant ID was provided.
     */
    @SerializedName("sub_merchant_id")
    String subMerchantId;

    /** The seller's tax identification number. Currently populated for French merchants only. */
    @SerializedName("tax_id")
    String taxId;

    /** An ID assigned by the seller to the location of the sale. */
    @SerializedName("terminal_id")
    String terminalId;

    /** URL provided by the merchant on a 3DS request. */
    @SerializedName("url")
    String url;
  }

  /**
   * For more details about NetworkData, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class NetworkData extends StripeObject {
    /**
     * The network-provided acquirer reference number for this transaction, if available. Use this
     * value for downstream operational workflows such as filing disputes with the card network.
     */
    @SerializedName("acquirer_reference_number")
    String acquirerReferenceNumber;

    /**
     * The two-letter country code of the acquirer (<a
     * href="https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2">ISO 3166-1 alpha-2</a>).
     */
    @SerializedName("acquiring_institution_country")
    String acquiringInstitutionCountry;

    /**
     * Identifier assigned to the acquirer by the card network. Sometimes this value is not provided
     * by the network; in this case, the value will be null.
     */
    @SerializedName("acquiring_institution_id")
    String acquiringInstitutionId;

    /**
     * A code created by Stripe which is shared with the merchant to validate the authorization.
     * This field will be populated if the authorization message was approved. The code typically
     * starts with the letter &quot;S&quot;, followed by a six-digit number. For example,
     * &quot;S498162&quot;. Please note that the code is not guaranteed to be unique across
     * authorizations.
     */
    @SerializedName("authorization_code")
    String authorizationCode;

    /**
     * The date the transaction was processed by the card network. This can be different from the
     * date the seller recorded the transaction depending on when the acquirer submits the
     * transaction to the network.
     */
    @SerializedName("processing_date")
    String processingDate;

    /** Identifier assigned by the acquirer to track all messages related to this transaction. */
    @SerializedName("retrieval_reference_number")
    String retrievalReferenceNumber;

    /**
     * The card network over which Stripe received the transaction. This field may differ from the
     * associated card’s primary network.
     *
     * <p>One of {@code cirrus}, {@code interlink}, {@code maestro}, {@code mastercard}, {@code
     * other}, {@code plus}, or {@code visa}.
     */
    @SerializedName("routed_network")
    String routedNetwork;

    /** Mastercard identifier assigned by the card network for the transaction. */
    @SerializedName("trace_id")
    TraceId traceId;

    /**
     * Unique identifier for the authorization assigned by the card network used to match subsequent
     * messages, disputes, and transactions.
     */
    @SerializedName("transaction_id")
    String transactionId;

    /**
     * For more details about TraceId, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class TraceId extends StripeObject {
      /**
       * The unique reference number within the specified financial network on the specified network
       * date.
       */
      @SerializedName("banknet_reference_number")
      String banknetReferenceNumber;

      /** The identifier of the program or service. */
      @SerializedName("financial_network_code")
      String financialNetworkCode;

      /** The card network's record date for this transaction. */
      @SerializedName("network_date")
      String networkDate;
    }
  }

  /**
   * For more details about PurchaseDetails, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class PurchaseDetails extends StripeObject {
    /** Fleet-specific information for transactions using Fleet cards. */
    @SerializedName("fleet")
    Fleet fleet;

    /** Information about the flight that was purchased with this transaction. */
    @SerializedName("flight")
    Flight flight;

    /** Information about fuel that was purchased with this transaction. */
    @SerializedName("fuel")
    Fuel fuel;

    /**
     * Information about the list of fuel items that were purchased with this transaction. Typically
     * this information is received from the merchant after the authorization has been approved and
     * the fuel dispensed.
     */
    @SerializedName("fuels")
    List<Transaction.PurchaseDetails.Fuels> fuels;

    /** Information about lodging that was purchased with this transaction. */
    @SerializedName("lodging")
    Lodging lodging;

    /** The line items in the purchase. */
    @SerializedName("receipt")
    List<Transaction.PurchaseDetails.Receipt> receipt;

    /** A merchant-specific order number. */
    @SerializedName("reference")
    String reference;

    /**
     * For more details about Fleet, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Fleet extends StripeObject {
      /** Answers to prompts presented to cardholder at point of sale. */
      @SerializedName("cardholder_prompt_data")
      CardholderPromptData cardholderPromptData;

      /**
       * The type of purchase. One of {@code fuel_purchase}, {@code non_fuel_purchase}, or {@code
       * fuel_and_non_fuel_purchase}.
       */
      @SerializedName("purchase_type")
      String purchaseType;

      /**
       * More information about the total amount. This information is not guaranteed to be accurate
       * as some merchants may provide unreliable data.
       */
      @SerializedName("reported_breakdown")
      ReportedBreakdown reportedBreakdown;

      /**
       * The type of fuel service. One of {@code non_fuel_transaction}, {@code full_service}, or
       * {@code self_service}.
       */
      @SerializedName("service_type")
      String serviceType;

      /**
       * For more details about CardholderPromptData, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class CardholderPromptData extends StripeObject {
        /** Driver ID. */
        @SerializedName("driver_id")
        String driverId;

        /** Odometer reading. */
        @SerializedName("odometer")
        Long odometer;

        /**
         * An alphanumeric ID. This field is used when a vehicle ID, driver ID, or generic ID is
         * entered by the cardholder, but the merchant or card network did not specify the prompt
         * type.
         */
        @SerializedName("unspecified_id")
        String unspecifiedId;

        /** User ID. */
        @SerializedName("user_id")
        String userId;

        /** Vehicle number. */
        @SerializedName("vehicle_number")
        String vehicleNumber;
      }

      /**
       * For more details about ReportedBreakdown, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class ReportedBreakdown extends StripeObject {
        /** Breakdown of fuel portion of the purchase. */
        @SerializedName("fuel")
        Fuel fuel;

        /** Breakdown of non-fuel portion of the purchase. */
        @SerializedName("non_fuel")
        NonFuel nonFuel;

        /** Information about tax included in this transaction. */
        @SerializedName("tax")
        Tax tax;

        /**
         * For more details about Fuel, please refer to the <a
         * href="https://docs.stripe.com/api">API Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Fuel extends StripeObject {
          /**
           * Gross fuel amount that should equal Fuel Volume multiplied by Fuel Unit Cost, inclusive
           * of taxes.
           */
          @SerializedName("gross_amount_decimal")
          BigDecimal grossAmountDecimal;
        }

        /**
         * For more details about NonFuel, please refer to the <a
         * href="https://docs.stripe.com/api">API Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class NonFuel extends StripeObject {
          /**
           * Gross non-fuel amount that should equal the sum of the line items, inclusive of taxes.
           */
          @SerializedName("gross_amount_decimal")
          BigDecimal grossAmountDecimal;
        }

        /**
         * For more details about Tax, please refer to the <a href="https://docs.stripe.com/api">API
         * Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Tax extends StripeObject {
          /**
           * Amount of state or provincial Sales Tax included in the transaction amount. Null if not
           * reported by merchant or not subject to tax.
           */
          @SerializedName("local_amount_decimal")
          BigDecimal localAmountDecimal;

          /**
           * Amount of national Sales Tax or VAT included in the transaction amount. Null if not
           * reported by merchant or not subject to tax.
           */
          @SerializedName("national_amount_decimal")
          BigDecimal nationalAmountDecimal;
        }
      }
    }

    /**
     * For more details about Flight, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Flight extends StripeObject {
      /** The time that the flight departed. */
      @SerializedName("departure_at")
      Long departureAt;

      /** The name of the passenger. */
      @SerializedName("passenger_name")
      String passengerName;

      /** Whether the ticket is refundable. */
      @SerializedName("refundable")
      Boolean refundable;

      /** The legs of the trip. */
      @SerializedName("segments")
      List<Transaction.PurchaseDetails.Flight.Segment> segments;

      /** The travel agency that issued the ticket. */
      @SerializedName("travel_agency")
      String travelAgency;

      /**
       * For more details about Segment, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Segment extends StripeObject {
        /** The three-letter IATA airport code of the flight's destination. */
        @SerializedName("arrival_airport_code")
        String arrivalAirportCode;

        /** The airline carrier code. */
        @SerializedName("carrier")
        String carrier;

        /** The three-letter IATA airport code that the flight departed from. */
        @SerializedName("departure_airport_code")
        String departureAirportCode;

        /** The flight number. */
        @SerializedName("flight_number")
        String flightNumber;

        /** The flight's service class. */
        @SerializedName("service_class")
        String serviceClass;

        /** Whether a stopover is allowed on this flight. */
        @SerializedName("stopover_allowed")
        Boolean stopoverAllowed;
      }
    }

    /**
     * For more details about Fuel, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Fuel extends StripeObject {
      /**
       * <a href="https://www.conexxus.org/conexxus-payment-system-product-codes">Conexxus Payment
       * System Product Code</a> identifying the primary fuel product purchased.
       */
      @SerializedName("industry_product_code")
      String industryProductCode;

      /**
       * The quantity of {@code unit}s of fuel that was dispensed, represented as a decimal string
       * with at most 12 decimal places.
       */
      @SerializedName("quantity_decimal")
      BigDecimal quantityDecimal;

      /**
       * The type of fuel that was purchased. One of {@code diesel}, {@code unleaded_plus}, {@code
       * unleaded_regular}, {@code unleaded_super}, or {@code other}.
       */
      @SerializedName("type")
      String type;

      /**
       * The units for {@code quantity_decimal}. One of {@code charging_minute}, {@code
       * imperial_gallon}, {@code kilogram}, {@code kilowatt_hour}, {@code liter}, {@code pound},
       * {@code us_gallon}, or {@code other}.
       */
      @SerializedName("unit")
      String unit;

      /**
       * The cost in cents per each unit of fuel, represented as a decimal string with at most 12
       * decimal places.
       */
      @SerializedName("unit_cost_decimal")
      BigDecimal unitCostDecimal;
    }

    /**
     * For more details about Fuels, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Fuels extends StripeObject {
      /**
       * <a href="https://www.conexxus.org/conexxus-payment-system-product-codes">Conexxus Payment
       * System Product Code</a> identifying the primary fuel product purchased.
       */
      @SerializedName("industry_product_code")
      String industryProductCode;

      /**
       * The quantity of {@code unit}s of fuel that was dispensed, represented as a decimal string
       * with at most 12 decimal places.
       */
      @SerializedName("quantity_decimal")
      BigDecimal quantityDecimal;

      /**
       * The type of fuel that was purchased. One of {@code diesel}, {@code unleaded_plus}, {@code
       * unleaded_regular}, {@code unleaded_super}, or {@code other}.
       */
      @SerializedName("type")
      String type;

      /**
       * The units for {@code quantity_decimal}. One of {@code charging_minute}, {@code
       * imperial_gallon}, {@code kilogram}, {@code kilowatt_hour}, {@code liter}, {@code pound},
       * {@code us_gallon}, or {@code other}.
       */
      @SerializedName("unit")
      String unit;

      /**
       * The cost in cents per each unit of fuel, represented as a decimal string with at most 12
       * decimal places.
       */
      @SerializedName("unit_cost_decimal")
      BigDecimal unitCostDecimal;
    }

    /**
     * For more details about Lodging, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Lodging extends StripeObject {
      /** The time of checking into the lodging. */
      @SerializedName("check_in_at")
      Long checkInAt;

      /** The number of nights stayed at the lodging. */
      @SerializedName("nights")
      Long nights;
    }

    /**
     * For more details about Receipt, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Receipt extends StripeObject {
      /** The description of the item. The maximum length of this field is 26 characters. */
      @SerializedName("description")
      String description;

      /** The quantity of the item. */
      @SerializedName("quantity")
      BigDecimal quantity;

      /** The total for this line item in cents. */
      @SerializedName("total")
      Long total;

      /** The unit cost of the item in cents. */
      @SerializedName("unit_cost")
      Long unitCost;
    }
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
   * For more details about SettlementDetails, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class SettlementDetails extends StripeObject {
    /** {@code merchant_amount} in the settlement currency. */
    @SerializedName("amount")
    Long amount;

    /** Settlement currency. */
    @SerializedName("currency")
    String currency;

    /**
     * Exchange rate used by the network to convert the {@code merchant_amount} to {@code
     * settlement_details.amount}. The {@code merchant_amount} multiplied with this rate will equal
     * to the {@code settlement_details.amount}.
     */
    @SerializedName("exchange_rate")
    BigDecimal exchangeRate;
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
     * The Treasury <a
     * href="https://docs.stripe.com/api/treasury/received_credits">ReceivedCredit</a> representing
     * this Issuing transaction if it is a refund
     */
    @SerializedName("received_credit")
    String receivedCredit;

    /**
     * The Treasury <a href="https://docs.stripe.com/api/treasury/received_debits">ReceivedDebit</a>
     * representing this Issuing transaction if it is a capture
     */
    @SerializedName("received_debit")
    String receivedDebit;
  }

  public TestHelpers getTestHelpers() {
    return new TestHelpers(this);
  }

  public static class TestHelpers {
    private final Transaction resource;

    private TestHelpers(Transaction resource) {
      this.resource = resource;
    }

    /** Refund a Transaction in a sandbox. */
    public Transaction refund() throws StripeException {
      return refund((Map<String, Object>) null, (RequestOptions) null);
    }

    /** Refund a Transaction in a sandbox. */
    public Transaction refund(RequestOptions options) throws StripeException {
      return refund((Map<String, Object>) null, options);
    }

    /** Refund a Transaction in a sandbox. */
    public Transaction refund(Map<String, Object> params) throws StripeException {
      return refund(params, (RequestOptions) null);
    }

    /** Refund a Transaction in a sandbox. */
    public Transaction refund(Map<String, Object> params, RequestOptions options)
        throws StripeException {
      String path =
          String.format(
              "/v1/test_helpers/issuing/transactions/%s/refund",
              ApiResource.urlEncodeId(this.resource.getId()));
      ApiRequest request =
          resource.buildApiRequest(
              BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
      return resource.getResponseGetter().request(request, Transaction.class);
    }

    /** Refund a Transaction in a sandbox. */
    public Transaction refund(TransactionRefundParams params) throws StripeException {
      return refund(params, (RequestOptions) null);
    }

    /** Refund a Transaction in a sandbox. */
    public Transaction refund(TransactionRefundParams params, RequestOptions options)
        throws StripeException {
      String path =
          String.format(
              "/v1/test_helpers/issuing/transactions/%s/refund",
              ApiResource.urlEncodeId(this.resource.getId()));
      ApiResource.checkNullTypedParams(path, params);
      ApiRequest request =
          resource.buildApiRequest(
              BaseAddress.API,
              ApiResource.RequestMethod.POST,
              path,
              ApiRequestParams.paramsToMap(params),
              options);
      return resource.getResponseGetter().request(request, Transaction.class);
    }

    /** Allows the user to capture an arbitrary amount, also known as a forced capture. */
    public static Transaction createForceCapture(Map<String, Object> params)
        throws StripeException {
      return createForceCapture(params, (RequestOptions) null);
    }

    /** Allows the user to capture an arbitrary amount, also known as a forced capture. */
    public static Transaction createForceCapture(Map<String, Object> params, RequestOptions options)
        throws StripeException {
      String path = "/v1/test_helpers/issuing/transactions/create_force_capture";
      ApiRequest request =
          new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
      return getGlobalResponseGetter().request(request, Transaction.class);
    }

    /** Allows the user to capture an arbitrary amount, also known as a forced capture. */
    public static Transaction createForceCapture(TransactionCreateForceCaptureParams params)
        throws StripeException {
      return createForceCapture(params, (RequestOptions) null);
    }

    /** Allows the user to capture an arbitrary amount, also known as a forced capture. */
    public static Transaction createForceCapture(
        TransactionCreateForceCaptureParams params, RequestOptions options) throws StripeException {
      String path = "/v1/test_helpers/issuing/transactions/create_force_capture";
      ApiResource.checkNullTypedParams(path, params);
      ApiRequest request =
          new ApiRequest(
              BaseAddress.API,
              ApiResource.RequestMethod.POST,
              path,
              ApiRequestParams.paramsToMap(params),
              options);
      return getGlobalResponseGetter().request(request, Transaction.class);
    }

    /** Allows the user to refund an arbitrary amount, also known as a unlinked refund. */
    public static Transaction createUnlinkedRefund(Map<String, Object> params)
        throws StripeException {
      return createUnlinkedRefund(params, (RequestOptions) null);
    }

    /** Allows the user to refund an arbitrary amount, also known as a unlinked refund. */
    public static Transaction createUnlinkedRefund(
        Map<String, Object> params, RequestOptions options) throws StripeException {
      String path = "/v1/test_helpers/issuing/transactions/create_unlinked_refund";
      ApiRequest request =
          new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
      return getGlobalResponseGetter().request(request, Transaction.class);
    }

    /** Allows the user to refund an arbitrary amount, also known as a unlinked refund. */
    public static Transaction createUnlinkedRefund(TransactionCreateUnlinkedRefundParams params)
        throws StripeException {
      return createUnlinkedRefund(params, (RequestOptions) null);
    }

    /** Allows the user to refund an arbitrary amount, also known as a unlinked refund. */
    public static Transaction createUnlinkedRefund(
        TransactionCreateUnlinkedRefundParams params, RequestOptions options)
        throws StripeException {
      String path = "/v1/test_helpers/issuing/transactions/create_unlinked_refund";
      ApiResource.checkNullTypedParams(path, params);
      ApiRequest request =
          new ApiRequest(
              BaseAddress.API,
              ApiResource.RequestMethod.POST,
              path,
              ApiRequestParams.paramsToMap(params),
              options);
      return getGlobalResponseGetter().request(request, Transaction.class);
    }
  }

  @Override
  public void forEachActiveChild(
      java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
    visitActiveChild(authorization, visitor);
    visitActiveChild(balanceTransaction, visitor);
    visitActiveChild(card, visitor);
    visitActiveChild(cardholder, visitor);
    visitActiveChild(dispute, visitor);
    visitActiveChild(settlement, visitor);
    visitActiveChild(token, visitor);
  }
}
