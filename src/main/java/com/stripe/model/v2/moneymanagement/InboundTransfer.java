// File generated from our OpenAPI spec
package com.stripe.model.v2.moneymanagement;

import com.google.gson.annotations.SerializedName;
import com.stripe.model.HasId;
import com.stripe.model.StripeObject;
import com.stripe.v2.Amount;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * An InboundTransfer object, representing a money movement from a user owned PaymentMethod to a
 * FinancialAccount belonging to the same user.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class InboundTransfer extends StripeObject implements HasId {
  /** The amount in specified currency that will land in the FinancialAccount balance. */
  @SerializedName("amount")
  Amount amount;

  /**
   * Creation time of the InboundTransfer. Represented as a RFC 3339 date &amp; time UTC value in
   * millisecond precision, for example: 2022-09-18T13:22:18.123Z.
   */
  @SerializedName("created")
  Instant created;

  /** A freeform text field provided by user, containing metadata. */
  @SerializedName("description")
  String description;

  /** A nested object containing information about the origin of the InboundTransfer. */
  @SerializedName("from")
  From from;

  /** Unique identifier for the InboundTransfer. */
  @Getter(onMethod_ = {@Override})
  @SerializedName("id")
  String id;

  /**
   * Has the value {@code true} if the object exists in live mode or the value {@code false} if the
   * object exists in test mode.
   */
  @SerializedName("livemode")
  Boolean livemode;

  /**
   * Set of key-value pairs that you can attach to an object. This can be useful for storing
   * additional information about the object in a structured format.
   */
  @SerializedName("metadata")
  Map<String, String> metadata;

  /** Network-specific details for the InboundTransfer. Present only when supplied at creation. */
  @SerializedName("network_details")
  NetworkDetails networkDetails;

  /**
   * String representing the object's type. Objects of the same type share the same value of the
   * object field.
   *
   * <p>Equal to {@code v2.money_management.inbound_transfer}.
   */
  @SerializedName("object")
  String object;

  /**
   * The statement descriptor surfaced on the payer's bank statement. Echoes the submitted value.
   */
  @SerializedName("statement_descriptor")
  String statementDescriptor;

  /** A nested object containing information about the destination of the InboundTransfer. */
  @SerializedName("to")
  To to;

  /**
   * A list of history objects, representing changes in the state of the InboundTransfer. The most
   * recent entry's type indicates the current status of the InboundTransfer.
   */
  @SerializedName("transfer_history")
  List<InboundTransfer.TransferHistory> transferHistory;

  /** A nested object containing information about the origin of the InboundTransfer. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class From extends StripeObject {
    /** The amount in specified currency that was debited from the Payment Method. */
    @SerializedName("debited")
    Amount debited;

    /**
     * The bank account credential used to fund the InboundTransfer (for example, a US bank
     * account), not a Payments API {@code pm_} PaymentMethod.
     */
    @SerializedName("payment_method")
    PaymentMethod paymentMethod;

    /**
     * The bank account credential used to fund the InboundTransfer (for example, a US bank
     * account), not a Payments API {@code pm_} PaymentMethod.
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class PaymentMethod extends StripeObject {
      /** The Australian bank account credential used for AU BECS Direct Debit. */
      @SerializedName("au_becs_debit")
      String auBecsDebit;

      /** The Bacs Direct Debit PaymentMethod identifier. */
      @SerializedName("bacs_debit")
      String bacsDebit;

      /**
       * The type of PaymentMethod used to create the InboundTransfer. Clients should tolerate
       * future values.
       */
      @SerializedName("type")
      String type;

      /** The destination US bank account identifier. eg &quot;usba_***&quot;. */
      @SerializedName("us_bank_account")
      String usBankAccount;
    }
  }

  /** Network-specific details for the InboundTransfer. Present only when supplied at creation. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class NetworkDetails extends StripeObject {
    /** ACH-specific network details. */
    @SerializedName("ach")
    Ach ach;

    /** ACH-specific network details. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Ach extends StripeObject {
      /**
       * Freeform payment-related information from the type-7 ACH addenda record. Echoes the
       * submitted value.
       */
      @SerializedName("addenda")
      String addenda;
    }
  }

  /** A nested object containing information about the destination of the InboundTransfer. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class To extends StripeObject {
    /** The amount by which the FinancialAccount balance is credited. */
    @SerializedName("credited")
    Amount credited;

    /** The FinancialAccount that funds will land in. */
    @SerializedName("financial_account")
    String financialAccount;
  }

  /**
   * For more details about TransferHistory, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class TransferHistory extends StripeObject implements HasId {
    /** The InboundTransfer failed. See {@code failure_reason} for more details. */
    @SerializedName("bank_debit_failed")
    BankDebitFailed bankDebitFailed;

    /**
     * The InboundTransfer was submitted to the scheme for processing. The debit is still in
     * progress and can later succeed or fail.
     */
    @SerializedName("bank_debit_processing")
    BankDebitProcessing bankDebitProcessing;

    /**
     * The InboundTransfer was created and is waiting to be submitted to the scheme for processing.
     */
    @SerializedName("bank_debit_queued")
    BankDebitQueued bankDebitQueued;

    /** The InboundTransfer was returned. The original transaction has been reversed. */
    @SerializedName("bank_debit_returned")
    BankDebitReturned bankDebitReturned;

    /**
     * The InboundTransfer succeeded. Funds might not yet be available; check the associated
     * Transaction for availability.
     */
    @SerializedName("bank_debit_succeeded")
    BankDebitSucceeded bankDebitSucceeded;

    /** Creation time of the HistoryEntry in RFC 3339 format and UTC. */
    @SerializedName("created")
    Instant created;

    /** Effective at time of the HistoryEntry in RFC 3339 format and UTC. */
    @SerializedName("effective_at")
    Instant effectiveAt;

    /** A unique ID for the HistoryEntry. */
    @Getter(onMethod_ = {@Override})
    @SerializedName("id")
    String id;

    /**
     * Open Enum. The type of the HistoryEntry.
     *
     * <p>One of {@code bank_debit_failed}, {@code bank_debit_processing}, {@code
     * bank_debit_queued}, {@code bank_debit_returned}, or {@code bank_debit_succeeded}.
     */
    @SerializedName("type")
    String type;

    /** The InboundTransfer failed. See {@code failure_reason} for more details. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class BankDebitFailed extends StripeObject {
      /**
       * Open Enum. The return reason for the failed InboundTransfer.
       *
       * <p>One of {@code bank_account_closed}, {@code bank_account_not_found}, {@code
       * bank_debit_could_not_be_processed}, {@code bank_debit_not_authorized}, or {@code
       * insufficient_funds}.
       */
      @SerializedName("failure_reason")
      String failureReason;

      /** The return code reported by the bank, such as {@code R01}. */
      @SerializedName("return_code")
      String returnCode;
    }

    /**
     * The InboundTransfer was submitted to the scheme for processing. The debit is still in
     * progress and can later succeed or fail.
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class BankDebitProcessing extends StripeObject {}

    /**
     * The InboundTransfer was created and is waiting to be submitted to the scheme for processing.
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class BankDebitQueued extends StripeObject {}

    /** The InboundTransfer was returned. The original transaction has been reversed. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class BankDebitReturned extends StripeObject {
      /** The return code reported by the bank, such as {@code R02}. */
      @SerializedName("return_code")
      String returnCode;

      /**
       * Open Enum. The return reason for the returned InboundTransfer.
       *
       * <p>One of {@code bank_account_closed}, {@code bank_account_not_found}, {@code
       * bank_debit_could_not_be_processed}, {@code bank_debit_not_authorized}, or {@code
       * insufficient_funds}.
       */
      @SerializedName("return_reason")
      String returnReason;
    }

    /**
     * The InboundTransfer succeeded. Funds might not yet be available; check the associated
     * Transaction for availability.
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class BankDebitSucceeded extends StripeObject {}
  }
}
