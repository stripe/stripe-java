// File generated from our OpenAPI spec
package com.stripe.model.v2.moneymanagement;

import com.google.gson.annotations.SerializedName;
import com.stripe.model.HasId;
import com.stripe.model.StripeObject;
import com.stripe.v2.Amount;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * A FinancialAccount represents a balance and can be the source or destination of money movement.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class FinancialAccount extends StripeObject implements HasId {
  /**
   * If this is a {@code accrued_fees} FinancialAccount, this hash include details specific to
   * {@code accrued_fees} FinancialAccount.
   */
  @SerializedName("accrued_fees")
  AccruedFees accruedFees;

  /**
   * The FinancialAccount's balance, split into {@code available}, {@code inbound_pending}, and
   * {@code outbound_pending} balances. Each balance is a hash keyed by lowercase currency codes,
   * with an amount for each currency.
   */
  @SerializedName("balance")
  Balance balance;

  /**
   * Open Enum. The country where the LegalEntity associated with the FinancialAccount is based,
   * represented as a two-letter country code.
   */
  @SerializedName("country")
  String country;

  /**
   * Time at which the object was created. Represented as an RFC 3339 timestamp in UTC with
   * millisecond precision, for example {@code 2022-09-18T13:22:18.123Z}.
   */
  @SerializedName("created")
  Instant created;

  /**
   * If this is a {@code credit} FinancialAccount, this hash includes details specific to {@code
   * credit} FinancialAccounts.
   */
  @SerializedName("credit")
  Credit credit;

  /**
   * A descriptive name for the FinancialAccount, up to 50 characters long. This name appears in the
   * Stripe Dashboard and embedded components.
   */
  @SerializedName("display_name")
  String displayName;

  /** Settings that control behavior for money movement flows. */
  @SerializedName("flow_settings")
  FlowSettings flowSettings;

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

  /**
   * Set of key-value pairs that you can attach to an object. This can be useful for storing
   * additional information about the object in a structured format.
   */
  @SerializedName("metadata")
  Map<String, String> metadata;

  /**
   * If this is a {@code multiprocessor_settlement} FinancialAccount, this hash includes details
   * specific to {@code multiprocessor_settlement} FinancialAccounts.
   */
  @SerializedName("multiprocessor_settlement")
  MultiprocessorSettlement multiprocessorSettlement;

  /**
   * String representing the object's type. Objects of the same type share the same value of the
   * object field.
   *
   * <p>Equal to {@code v2.money_management.financial_account}.
   */
  @SerializedName("object")
  String object;

  /**
   * If the FinancialAccount's {@code type} is {@code other}, this hash identifies its actual type.
   * Upgrade your API version to see that type in {@code type}.
   */
  @SerializedName("other")
  Other other;

  /**
   * If this is a {@code payments} FinancialAccount, this hash include details specific to {@code
   * payments} FinancialAccount.
   */
  @SerializedName("payments")
  Payments payments;

  /**
   * If this is a {@code savings} FinancialAccount, this hash includes details specific to {@code
   * savings} FinancialAccounts.
   */
  @SerializedName("savings")
  Savings savings;

  /**
   * Closed Enum. An enum representing the status of the FinancialAccount. This indicates whether or
   * not the FinancialAccount can be used for any money movement flows.
   *
   * <p>One of {@code closed}, {@code open}, or {@code pending}.
   */
  @SerializedName("status")
  String status;

  /** Additional details related to the status of the FinancialAccount. */
  @SerializedName("status_details")
  StatusDetails statusDetails;

  /**
   * If the FinancialAccount's {@code type} is {@code storage}, this hash contains details specific
   * to that type.
   */
  @SerializedName("storage")
  Storage storage;

  /**
   * Closed Enum. The type of the FinancialAccount. Details specific to the type appear in the
   * matching hash. For example, a {@code storage} FinancialAccount includes a {@code storage} hash.
   *
   * <p>One of {@code accrued_fees}, {@code credit}, {@code multiprocessor_settlement}, {@code
   * other}, {@code payments}, {@code savings}, or {@code storage}.
   */
  @SerializedName("type")
  String type;

  /**
   * If this is a {@code accrued_fees} FinancialAccount, this hash include details specific to
   * {@code accrued_fees} FinancialAccount.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class AccruedFees extends StripeObject {
    /** The currencies enabled for fee accrual on this FinancialAccount. */
    @SerializedName("currencies")
    List<String> currencies;

    /**
     * Direction of fee accrual for this FinancialAccount.
     *
     * <p>One of {@code payable}, or {@code receivable}.
     */
    @SerializedName("direction")
    String direction;
  }

  /**
   * The FinancialAccount's balance, split into {@code available}, {@code inbound_pending}, and
   * {@code outbound_pending} balances. Each balance is a hash keyed by lowercase currency codes,
   * with an amount for each currency.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Balance extends StripeObject {
    /** Balance available for money movement. */
    @SerializedName("available")
    Map<String, Amount> available;

    /**
     * Balance of inbound funds that aren't yet available for money movement and will later move to
     * the {@code available} balance.
     */
    @SerializedName("inbound_pending")
    Map<String, Amount> inboundPending;

    /** Balance of funds being used for pending outbound money movements. */
    @SerializedName("outbound_pending")
    Map<String, Amount> outboundPending;
  }

  /**
   * If this is a {@code credit} FinancialAccount, this hash includes details specific to {@code
   * credit} FinancialAccounts.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Credit extends StripeObject {
    /** Details about how this credit FinancialAccount is funded. */
    @SerializedName("funded_by")
    FundedBy fundedBy;

    /** The currencies supported by this credit FinancialAccount. */
    @SerializedName("supported_currencies")
    List<String> supportedCurrencies;

    /** Details about how this credit FinancialAccount is funded. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class FundedBy extends StripeObject {
      /** Details for platform-funded credit FinancialAccounts. */
      @SerializedName("platform")
      Platform platform;

      /**
       * The type of funding source for this credit FinancialAccount.
       *
       * <p>One of {@code platform}, or {@code stripe}.
       */
      @SerializedName("type")
      String type;

      /** Details for platform-funded credit FinancialAccounts. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Platform extends StripeObject {
        /** The platform FinancialAccount used to fund this credit FinancialAccount. */
        @SerializedName("financial_account")
        String financialAccount;
      }
    }
  }

  /** Settings that control behavior for money movement flows. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class FlowSettings extends StripeObject {
    /** Settings for received debit flows. */
    @SerializedName("received_debits")
    ReceivedDebits receivedDebits;

    /** Settings for received debit flows. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class ReceivedDebits extends StripeObject {
      /** Settings for ACH received debits. */
      @SerializedName("ach")
      Ach ach;

      /** Settings for ACH received debits. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Ach extends StripeObject {
        /** Whether ACH received debits are enabled. Defaults to true. */
        @SerializedName("enabled")
        Boolean enabled;

        /**
         * Whether ACH debits need a matching active SpendingMandate. If {@code required}, every
         * non-micro deposit ACH debit without an active SpendingMandate is rejected. If {@code
         * optional}, ACH debits are allowed with or without one. Defaults to {@code optional}.
         *
         * <p>One of {@code optional}, or {@code required}.
         */
        @SerializedName("mandate_behavior")
        String mandateBehavior;

        /** Account-level per-debit limit. Set to null to clear the limit. */
        @SerializedName("transaction_limit")
        Amount transactionLimit;
      }
    }
  }

  /**
   * If this is a {@code multiprocessor_settlement} FinancialAccount, this hash includes details
   * specific to {@code multiprocessor_settlement} FinancialAccounts.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class MultiprocessorSettlement extends StripeObject {
    /** Settlement currencies enabled for this FinancialAccount. */
    @SerializedName("settlement_currencies")
    List<String> settlementCurrencies;
  }

  /**
   * If the FinancialAccount's {@code type} is {@code other}, this hash identifies its actual type.
   * Upgrade your API version to see that type in {@code type}.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Other extends StripeObject {
    /**
     * The FinancialAccount's actual type, represented as a string. Upgrade your API version to see
     * this value in {@code financial_account.type}.
     */
    @SerializedName("type")
    String type;
  }

  /**
   * If this is a {@code payments} FinancialAccount, this hash include details specific to {@code
   * payments} FinancialAccount.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Payments extends StripeObject {
    /**
     * The balance of the {@code payments} FinancialAccount is a mix of payment processing and
     * stored value funds, and this field describes the breakdown between the two. The sum will
     * match the balance of the FinancialAccount.
     */
    @SerializedName("balance_by_funds_type")
    BalanceByFundsType balanceByFundsType;

    /** The currency that non-settlement currency payments will be converted to. */
    @SerializedName("default_currency")
    String defaultCurrency;

    /**
     * Settlement currencies enabled for this FinancialAccount. Payments in other currencies will be
     * automatically converted to {@code default_currency}.
     */
    @SerializedName("settlement_currencies")
    List<String> settlementCurrencies;

    /** Describes the available balance when it was projected. */
    @SerializedName("starting_balance")
    StartingBalance startingBalance;

    /**
     * The balance of the {@code payments} FinancialAccount is a mix of payment processing and
     * stored value funds, and this field describes the breakdown between the two. The sum will
     * match the balance of the FinancialAccount.
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class BalanceByFundsType extends StripeObject {
      /**
       * Payment processing funds are those that are received for goods or services and may only be
       * used for payouts to self. These funds may be converted to stored value funds.
       */
      @SerializedName("payment_processing")
      PaymentProcessing paymentProcessing;

      /** Stored value funds may be used for either payouts to self or payments to others. */
      @SerializedName("stored_value")
      StoredValue storedValue;

      /**
       * Payment processing funds are those that are received for goods or services and may only be
       * used for payouts to self. These funds may be converted to stored value funds.
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class PaymentProcessing extends StripeObject {
        /** Balance available for money movement. */
        @SerializedName("available")
        Map<String, Amount> available;

        /**
         * Balance of inbound funds that aren't yet available for money movement and will later move
         * to the {@code available} balance.
         */
        @SerializedName("inbound_pending")
        Map<String, Amount> inboundPending;

        /** Balance of funds being used for pending outbound money movements. */
        @SerializedName("outbound_pending")
        Map<String, Amount> outboundPending;
      }

      /** Stored value funds may be used for either payouts to self or payments to others. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class StoredValue extends StripeObject {
        /** Balance available for money movement. */
        @SerializedName("available")
        Map<String, Amount> available;

        /**
         * Balance of inbound funds that aren't yet available for money movement and will later move
         * to the {@code available} balance.
         */
        @SerializedName("inbound_pending")
        Map<String, Amount> inboundPending;

        /** Balance of funds being used for pending outbound money movements. */
        @SerializedName("outbound_pending")
        Map<String, Amount> outboundPending;
      }
    }

    /** Describes the available balance when it was projected. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class StartingBalance extends StripeObject {
      /** When the balance was projected. */
      @SerializedName("at")
      Instant at;

      /** The available balance at the time when the balance was projected. */
      @SerializedName("available")
      Map<String, Amount> available;
    }
  }

  /**
   * If this is a {@code savings} FinancialAccount, this hash includes details specific to {@code
   * savings} FinancialAccounts.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Savings extends StripeObject {
    /** The currencies that this savings FinancialAccount can hold. */
    @SerializedName("holds_currencies")
    List<String> holdsCurrencies;

    /** Interest details for this savings FinancialAccount. Populated by the server. */
    @SerializedName("interest")
    Interest interest;

    /** Interest details for this savings FinancialAccount. Populated by the server. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Interest extends StripeObject {
      /** The interest rate applied to this savings FinancialAccount. */
      @SerializedName("rate")
      Rate rate;

      /** The interest rate applied to this savings FinancialAccount. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Rate extends StripeObject {
        /** Current variable rate, e.g. &quot;3.00&quot;. */
        @SerializedName("percentage")
        BigDecimal percentage;

        /**
         * The period over which interest accrues.
         *
         * <p>Equal to {@code annual}.
         */
        @SerializedName("period")
        String period;
      }
    }
  }

  /** Additional details related to the status of the FinancialAccount. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class StatusDetails extends StripeObject {
    /**
     * Details about the FinancialAccount's closure. Only populated when {@code status} is {@code
     * closed}.
     */
    @SerializedName("closed")
    Closed closed;

    /**
     * Details about the FinancialAccount's closure. Only populated when {@code status} is {@code
     * closed}.
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Closed extends StripeObject {
      /** When configured, the forwarding settings for the closed FinancialAccount. */
      @SerializedName("forwarding_settings")
      ForwardingSettings forwardingSettings;

      /**
       * Closed Enum. The reason the FinancialAccount was closed.
       *
       * <p>One of {@code account_closed}, {@code closed_by_platform}, or {@code other}.
       */
      @SerializedName("reason")
      String reason;

      /** When configured, the forwarding settings for the closed FinancialAccount. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class ForwardingSettings extends StripeObject {
        /**
         * ID of the FinancialAccount that supplies funds to cover negative balances during or after
         * this FinancialAccount's closure.
         */
        @SerializedName("payment_method")
        String paymentMethod;

        /**
         * ID of the FinancialAccount that receives funds forwarded from this FinancialAccount when
         * it closes.
         */
        @SerializedName("payout_method")
        String payoutMethod;

        /**
         * Whether to skip forwarding exportable self-custodied wallet balances. Defaults to false.
         * This does not skip non-exportable or fiat balances, inbound-pending checks, or
         * negative-balance requirements.
         */
        @SerializedName("skip_exportable_balances")
        Boolean skipExportableBalances;
      }
    }
  }

  /**
   * If the FinancialAccount's {@code type} is {@code storage}, this hash contains details specific
   * to that type.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Storage extends StripeObject {
    /**
     * Crypto-specific storage configuration. Only populated when {@code storage.crypto} is passed
     * in the {@code include} parameter and the FinancialAccount stores crypto assets. Fiat
     * currencies remain configured only through {@code holds_currencies}.
     */
    @SerializedName("crypto")
    Crypto crypto;

    /** Array of eligibility objects, segmented by bank name and deposit insurance scheme. */
    @SerializedName("deposit_insurance_eligibility")
    List<FinancialAccount.Storage.DepositInsuranceEligibility> depositInsuranceEligibility;

    /**
     * How funds in this FinancialAccount are held. Defaults to {@code for_benefit_of} if not
     * specified.
     *
     * <p>One of {@code demand_deposit_account}, or {@code for_benefit_of}.
     */
    @SerializedName("funds_holding_structure")
    String fundsHoldingStructure;

    /**
     * The usage type for funds in this FinancialAccount. Can be used to specify that the funds are
     * for Consumer activity.
     */
    @SerializedName("funds_usage_type")
    String fundsUsageType;

    /** The currencies that this FinancialAccount can hold. */
    @SerializedName("holds_currencies")
    List<String> holdsCurrencies;

    /**
     * Crypto-specific storage configuration. Only populated when {@code storage.crypto} is passed
     * in the {@code include} parameter and the FinancialAccount stores crypto assets. Fiat
     * currencies remain configured only through {@code holds_currencies}.
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Crypto extends StripeObject {
      /**
       * The blockchain network configured for each crypto currency. Keys are lowercase currency
       * codes and must identify crypto currencies also present in {@code holds_currencies}.
       */
      @SerializedName("currency_networks")
      Map<String, String> currencyNetworks;

      /**
       * Describes who controls the private keys for the crypto storage.
       *
       * <p>One of {@code self}, or {@code stripe}.
       */
      @SerializedName("custody_model")
      String custodyModel;
    }

    /**
     * For more details about DepositInsuranceEligibility, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class DepositInsuranceEligibility extends StripeObject {
      /**
       * The bank where funds are stored.
       *
       * <p>Equal to {@code fifth_third}.
       */
      @SerializedName("bank_name")
      String bankName;

      /** Currencies eligible for deposit insurance at this bank under this scheme. */
      @SerializedName("currencies")
      List<String> currencies;

      /**
       * The deposit insurance scheme.
       *
       * <p>One of {@code fdic}, or {@code fdic_passthrough}.
       */
      @SerializedName("type")
      String type;
    }
  }
}
