// File generated from our OpenAPI spec
package com.stripe.model.treasury;

import com.google.gson.annotations.SerializedName;
import com.stripe.exception.StripeException;
import com.stripe.model.Address;
import com.stripe.model.ExpandableField;
import com.stripe.model.HasId;
import com.stripe.model.Payout;
import com.stripe.model.StripeActiveObject;
import com.stripe.model.StripeObject;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.param.treasury.ReceivedCreditCreateParams;
import com.stripe.param.treasury.ReceivedCreditListParams;
import com.stripe.param.treasury.ReceivedCreditRetrieveParams;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * Legacy ReceivedCredits are part of the v1 version of Treasury for platforms and do not support
 * many of the features introduced in <a href="https://docs.stripe.com/treasury/connect">Treasury
 * for platforms v2</a>. Use <a
 * href="https://docs.stripe.com/api/v2/money-management/received-credits?api-version=preview">Received
 * Credits</a> instead of building a new v1 integration.
 *
 * <p>ReceivedCredits represent funds sent to a <a
 * href="https://docs.stripe.com/api#financial_accounts">FinancialAccount</a> (for example, via ACH
 * or wire). These money movements are not initiated from the FinancialAccount.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class ReceivedCredit extends ApiResource implements HasId {
  /** Amount (in cents) transferred. */
  @SerializedName("amount")
  Long amount;

  /** Time at which the object was created. Measured in seconds since the Unix epoch. */
  @SerializedName("created")
  Long created;

  /**
   * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency code</a>,
   * in lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported currency</a>.
   */
  @SerializedName("currency")
  String currency;

  /** An arbitrary string attached to the object. Often useful for displaying to users. */
  @SerializedName("description")
  String description;

  /**
   * Reason for the failure. A ReceivedCredit might fail because the receiving FinancialAccount is
   * closed or frozen.
   *
   * <p>One of {@code account_closed}, {@code account_frozen}, {@code international_transaction}, or
   * {@code other}.
   */
  @SerializedName("failure_code")
  String failureCode;

  /** The FinancialAccount that received the funds. */
  @SerializedName("financial_account")
  String financialAccount;

  /**
   * A <a href="https://docs.stripe.com/treasury/moving-money/regulatory-receipts">hosted
   * transaction receipt</a> URL that is provided when money movement is considered regulated under
   * Stripe's money transmission licenses.
   */
  @SerializedName("hosted_regulatory_receipt_url")
  String hostedRegulatoryReceiptUrl;

  /** Unique identifier for the object. */
  @Getter(onMethod_ = {@Override})
  @SerializedName("id")
  String id;

  @SerializedName("initiating_payment_method_details")
  InitiatingPaymentMethodDetails initiatingPaymentMethodDetails;

  @SerializedName("linked_flows")
  LinkedFlows linkedFlows;

  /**
   * If the object exists in live mode, the value is {@code true}. Otherwise, the value is {@code
   * false}, including for objects in a sandbox.
   */
  @SerializedName("livemode")
  Boolean livemode;

  /**
   * The rails used to send the funds.
   *
   * <p>One of {@code ach}, {@code card}, {@code rtp}, {@code stripe}, or {@code us_domestic_wire}.
   */
  @SerializedName("network")
  String network;

  /** Details specific to the money movement rails. */
  @SerializedName("network_details")
  NetworkDetails networkDetails;

  /**
   * String representing the object's type. Objects of the same type share the same value.
   *
   * <p>Equal to {@code treasury.received_credit}.
   */
  @SerializedName("object")
  String object;

  /** Details describing when a ReceivedCredit may be reversed. */
  @SerializedName("reversal_details")
  ReversalDetails reversalDetails;

  /**
   * Status of the ReceivedCredit. ReceivedCredits are created either {@code succeeded} (approved)
   * or {@code failed} (declined). If a ReceivedCredit is declined, the failure reason can be found
   * in the {@code failure_code} field.
   *
   * <p>One of {@code failed}, or {@code succeeded}.
   */
  @SerializedName("status")
  String status;

  /** The Transaction associated with this object. */
  @SerializedName("transaction")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<Transaction> transaction;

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

  /** Returns a list of ReceivedCredits. */
  public static ReceivedCreditCollection list(Map<String, Object> params) throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /** Returns a list of ReceivedCredits. */
  public static ReceivedCreditCollection list(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = "/v1/treasury/received_credits";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, ReceivedCreditCollection.class);
  }

  /** Returns a list of ReceivedCredits. */
  public static ReceivedCreditCollection list(ReceivedCreditListParams params)
      throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /** Returns a list of ReceivedCredits. */
  public static ReceivedCreditCollection list(
      ReceivedCreditListParams params, RequestOptions options) throws StripeException {
    String path = "/v1/treasury/received_credits";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, ReceivedCreditCollection.class);
  }

  /**
   * Retrieves the details of an existing ReceivedCredit by passing the unique ReceivedCredit ID
   * from the ReceivedCredit list.
   */
  public static ReceivedCredit retrieve(String id) throws StripeException {
    return retrieve(id, (Map<String, Object>) null, (RequestOptions) null);
  }

  /**
   * Retrieves the details of an existing ReceivedCredit by passing the unique ReceivedCredit ID
   * from the ReceivedCredit list.
   */
  public static ReceivedCredit retrieve(String id, RequestOptions options) throws StripeException {
    return retrieve(id, (Map<String, Object>) null, options);
  }

  /**
   * Retrieves the details of an existing ReceivedCredit by passing the unique ReceivedCredit ID
   * from the ReceivedCredit list.
   */
  public static ReceivedCredit retrieve(
      String id, Map<String, Object> params, RequestOptions options) throws StripeException {
    String path = String.format("/v1/treasury/received_credits/%s", ApiResource.urlEncodeId(id));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, ReceivedCredit.class);
  }

  /**
   * Retrieves the details of an existing ReceivedCredit by passing the unique ReceivedCredit ID
   * from the ReceivedCredit list.
   */
  public static ReceivedCredit retrieve(
      String id, ReceivedCreditRetrieveParams params, RequestOptions options)
      throws StripeException {
    String path = String.format("/v1/treasury/received_credits/%s", ApiResource.urlEncodeId(id));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, ReceivedCredit.class);
  }

  /**
   * For more details about InitiatingPaymentMethodDetails, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class InitiatingPaymentMethodDetails extends StripeObject
      implements StripeActiveObject {
    /**
     * Set when {@code type} is {@code balance}.
     *
     * <p>Equal to {@code payments}.
     */
    @SerializedName("balance")
    String balance;

    @SerializedName("billing_details")
    BillingDetails billingDetails;

    @SerializedName("financial_account")
    FinancialAccount financialAccount;

    /**
     * Set when {@code type} is {@code issuing_card}. This is an <a
     * href="https://docs.stripe.com/api#issuing_cards">Issuing Card</a> ID.
     */
    @SerializedName("issuing_card")
    String issuingCard;

    /**
     * Polymorphic type matching the originating money movement's source. This can be an external
     * account, a Stripe balance, or a FinancialAccount.
     *
     * <p>One of {@code balance}, {@code financial_account}, {@code issuing_card}, {@code stripe},
     * or {@code us_bank_account}.
     */
    @SerializedName("type")
    String type;

    @SerializedName("us_bank_account")
    UsBankAccount usBankAccount;

    /**
     * For more details about BillingDetails, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class BillingDetails extends StripeObject implements StripeActiveObject {
      @SerializedName("address")
      Address address;

      /** Email address. */
      @SerializedName("email")
      String email;

      /** Full name. */
      @SerializedName("name")
      String name;

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(address, visitor);
      }
    }

    /**
     * For more details about FinancialAccount, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class FinancialAccount extends StripeObject implements HasId {
      /** The FinancialAccount ID. */
      @Getter(onMethod_ = {@Override})
      @SerializedName("id")
      String id;

      /**
       * The rails used to move the funds. A FinancialAccount can only move funds over {@code
       * stripe}.
       *
       * <p>Equal to {@code stripe}.
       */
      @SerializedName("network")
      String network;
    }

    /**
     * For more details about UsBankAccount, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class UsBankAccount extends StripeObject {
      /** Bank name. */
      @SerializedName("bank_name")
      String bankName;

      /** The last four digits of the bank account number. */
      @SerializedName("last4")
      String last4;

      /** The routing number for the bank account. */
      @SerializedName("routing_number")
      String routingNumber;
    }

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      visitActiveChild(billingDetails, visitor);
    }
  }

  /**
   * For more details about LinkedFlows, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class LinkedFlows extends StripeObject implements StripeActiveObject {
    /** The CreditReversal created as a result of this ReceivedCredit being reversed. */
    @SerializedName("credit_reversal")
    String creditReversal;

    /**
     * Set if the ReceivedCredit was created due to an <a
     * href="https://docs.stripe.com/api#issuing_authorizations">Issuing Authorization</a> object.
     */
    @SerializedName("issuing_authorization")
    String issuingAuthorization;

    /**
     * Set if the ReceivedCredit is also viewable as an <a
     * href="https://docs.stripe.com/api#issuing_transactions">Issuing transaction</a> object.
     */
    @SerializedName("issuing_transaction")
    String issuingTransaction;

    /**
     * ID of the source flow. Set if {@code network} is {@code stripe} and the source flow is
     * visible to the user. Examples of source flows include OutboundPayments, payouts, or
     * CreditReversals.
     */
    @SerializedName("source_flow")
    String sourceFlow;

    /** The expandable object of the source flow. */
    @SerializedName("source_flow_details")
    SourceFlowDetails sourceFlowDetails;

    /**
     * The type of flow that originated the ReceivedCredit (for example, {@code outbound_payment}).
     */
    @SerializedName("source_flow_type")
    String sourceFlowType;

    /**
     * For more details about SourceFlowDetails, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class SourceFlowDetails extends StripeObject implements StripeActiveObject {
      /**
       * Legacy CreditReversals are part of the v1 version of Treasury for platforms and do not
       * support many of the features introduced in <a
       * href="https://docs.stripe.com/treasury/connect">Treasury for platforms v2</a>. Use <a
       * href="https://docs.stripe.com/api/v2/money-management/received-credits?api-version=preview">Received
       * Credits</a> instead of building a new v1 integration.
       *
       * <p>You can reverse some <a
       * href="https://docs.stripe.com/api#received_credits">ReceivedCredits</a> depending on their
       * network and source flow. Reversing a ReceivedCredit leads to the creation of a new object
       * known as a CreditReversal.
       */
      @SerializedName("credit_reversal")
      CreditReversal creditReversal;

      /**
       * Legacy OutboundPayments are part of the v1 version of Treasury for platforms and do not
       * support many of the features introduced in <a
       * href="https://docs.stripe.com/treasury/connect">Treasury for platforms v2</a>. Use <a
       * href="https://docs.stripe.com/api/v2/money-management/outbound-payments">Outbound
       * Payments</a> instead of building a new v1 integration.
       *
       * <p>Use <a
       * href="https://docs.stripe.com/docs/treasury/moving-money/financial-accounts/out-of/outbound-payments">OutboundPayments</a>
       * to send funds to another party's external bank account or <a
       * href="https://docs.stripe.com/api#financial_accounts">FinancialAccount</a>. To send money
       * to an account belonging to the same user, use an <a
       * href="https://docs.stripe.com/api#outbound_transfers">OutboundTransfer</a>.
       *
       * <p>Simulate OutboundPayment state changes with the {@code
       * /v1/test_helpers/treasury/outbound_payments} endpoints. These methods can only be called on
       * objects in a sandbox.
       *
       * <p>Related guide: <a
       * href="https://docs.stripe.com/docs/treasury/moving-money/financial-accounts/out-of/outbound-payments">Moving
       * money with Treasury using OutboundPayment objects</a>
       */
      @SerializedName("outbound_payment")
      OutboundPayment outboundPayment;

      /**
       * Legacy OutboundTransfers are part of the v1 version of Treasury for platforms and do not
       * support many of the features introduced in <a
       * href="https://docs.stripe.com/treasury/connect">Treasury for platforms v2</a>. Use <a
       * href="https://docs.stripe.com/api/v2/money-management/outbound-transfers?api-version=preview">Outbound
       * Transfers</a> instead of building a new v1 integration.
       *
       * <p>Use <a
       * href="https://docs.stripe.com/docs/treasury/moving-money/financial-accounts/out-of/outbound-transfers">OutboundTransfers</a>
       * to transfer funds from a <a
       * href="https://docs.stripe.com/api#financial_accounts">FinancialAccount</a> to a
       * PaymentMethod belonging to the same entity. To send funds to a different party, use <a
       * href="https://docs.stripe.com/api#outbound_payments">OutboundPayments</a> instead. You can
       * send funds over ACH rails or through a domestic wire transfer to a user's own external bank
       * account.
       *
       * <p>Simulate OutboundTransfer state changes with the {@code
       * /v1/test_helpers/treasury/outbound_transfers} endpoints. These methods can only be called
       * on objects in a sandbox.
       *
       * <p>Related guide: <a
       * href="https://docs.stripe.com/docs/treasury/moving-money/financial-accounts/out-of/outbound-transfers">Moving
       * money with Treasury using OutboundTransfer objects</a>
       */
      @SerializedName("outbound_transfer")
      OutboundTransfer outboundTransfer;

      /**
       * A {@code Payout} object is created when you receive funds from Stripe, or when you initiate
       * a payout to either a bank account or debit card of a <a
       * href="https://stripe.com/docs/connect/bank-debit-card-payouts">connected Stripe
       * account</a>. You can retrieve individual payouts, and list all payouts. Payouts are made on
       * <a href="https://stripe.com/docs/connect/manage-payout-schedule">varying schedules</a>,
       * depending on your country and industry.
       *
       * <p>Related guide: <a href="https://docs.stripe.com/payouts">Receiving payouts</a>
       */
      @SerializedName("payout")
      Payout payout;

      /**
       * The type of the source flow that originated the ReceivedCredit.
       *
       * <p>One of {@code credit_reversal}, {@code other}, {@code outbound_payment}, {@code
       * outbound_transfer}, or {@code payout}.
       */
      @SerializedName("type")
      String type;

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(creditReversal, visitor);
        visitActiveChild(outboundPayment, visitor);
        visitActiveChild(outboundTransfer, visitor);
        visitActiveChild(payout, visitor);
      }
    }

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      visitActiveChild(sourceFlowDetails, visitor);
    }
  }

  /**
   * For more details about NetworkDetails, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class NetworkDetails extends StripeObject {
    /** Details about an ACH transaction. */
    @SerializedName("ach")
    Ach ach;

    /**
     * The type of flow that originated the ReceivedCredit.
     *
     * <p>Equal to {@code ach}.
     */
    @SerializedName("type")
    String type;

    /**
     * For more details about Ach, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Ach extends StripeObject {
      /** ACH Addenda record. */
      @SerializedName("addenda")
      String addenda;
    }
  }

  /**
   * For more details about ReversalDetails, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class ReversalDetails extends StripeObject {
    /** Time before which a ReceivedCredit can be reversed. */
    @SerializedName("deadline")
    Long deadline;

    /**
     * Set if a ReceivedCredit cannot be reversed.
     *
     * <p>One of {@code already_reversed}, {@code deadline_passed}, {@code network_restricted},
     * {@code other}, or {@code source_flow_restricted}.
     */
    @SerializedName("restricted_reason")
    String restrictedReason;
  }

  public static class TestHelpers {
    private TestHelpers() {}

    /**
     * Simulates a test {@code ReceivedCredit} initiated by a third party. In live mode, you can’t
     * directly create {@code ReceivedCredit} objects initiated by third parties.
     */
    public static ReceivedCredit create(Map<String, Object> params) throws StripeException {
      return create(params, (RequestOptions) null);
    }

    /**
     * Simulates a test {@code ReceivedCredit} initiated by a third party. In live mode, you can’t
     * directly create {@code ReceivedCredit} objects initiated by third parties.
     */
    public static ReceivedCredit create(Map<String, Object> params, RequestOptions options)
        throws StripeException {
      String path = "/v1/test_helpers/treasury/received_credits";
      ApiRequest request =
          new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
      return getGlobalResponseGetter().request(request, ReceivedCredit.class);
    }

    /**
     * Simulates a test {@code ReceivedCredit} initiated by a third party. In live mode, you can’t
     * directly create {@code ReceivedCredit} objects initiated by third parties.
     */
    public static ReceivedCredit create(ReceivedCreditCreateParams params) throws StripeException {
      return create(params, (RequestOptions) null);
    }

    /**
     * Simulates a test {@code ReceivedCredit} initiated by a third party. In live mode, you can’t
     * directly create {@code ReceivedCredit} objects initiated by third parties.
     */
    public static ReceivedCredit create(ReceivedCreditCreateParams params, RequestOptions options)
        throws StripeException {
      String path = "/v1/test_helpers/treasury/received_credits";
      ApiResource.checkNullTypedParams(path, params);
      ApiRequest request =
          new ApiRequest(
              BaseAddress.API,
              ApiResource.RequestMethod.POST,
              path,
              ApiRequestParams.paramsToMap(params),
              options);
      return getGlobalResponseGetter().request(request, ReceivedCredit.class);
    }
  }

  @Override
  public void forEachActiveChild(
      java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
    visitActiveChild(initiatingPaymentMethodDetails, visitor);
    visitActiveChild(linkedFlows, visitor);
    visitActiveChild(transaction, visitor);
  }
}
