// File generated from our OpenAPI spec
package com.stripe.model.v2.moneymanagement;

import com.google.gson.annotations.SerializedName;
import com.stripe.model.HasId;
import com.stripe.model.StripeObject;
import java.time.Instant;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/** Use the PayoutMethods API to list and interact with PayoutMethod objects. */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class PayoutMethod extends StripeObject implements HasId {
  /** The alternative reference for this payout method, if it's a projected payout method. */
  @SerializedName("alternative_reference")
  AlternativeReference alternativeReference;

  /** The PayoutMethodApplePay object details. */
  @SerializedName("apple_pay")
  ApplePay applePay;

  /**
   * Whether the payout method was archived. Payout methods can be archived through the /archive
   * API, and they will not be automatically archived by Stripe. Archived payout methods cannot be
   * used for outbound money movement.
   */
  @SerializedName("archived")
  Boolean archived;

  /** A set of available payout speeds for this payout method. */
  @SerializedName("available_payout_speeds")
  List<String> availablePayoutSpeeds;

  /** The PayoutMethodBankAccount object details. */
  @SerializedName("bank_account")
  BankAccount bankAccount;

  /** The PayoutMethodCard object details. */
  @SerializedName("card")
  Card card;

  /** The PayoutMethodCheckSend object details. */
  @SerializedName("check_send")
  CheckSend checkSend;

  /** Created timestamp. */
  @SerializedName("created")
  Instant created;

  /** The PayoutMethodCryptoWallet object details. */
  @SerializedName("crypto_wallet")
  CryptoWallet cryptoWallet;

  /** ID of the PayoutMethod object. */
  @Getter(onMethod_ = {@Override})
  @SerializedName("id")
  String id;

  /** ID of the underlying active OutboundSetupIntent object, if any. */
  @SerializedName("latest_outbound_setup_intent")
  String latestOutboundSetupIntent;

  /**
   * Has the value {@code true} if the object exists in live mode or the value {@code false} if the
   * object exists in test mode.
   */
  @SerializedName("livemode")
  Boolean livemode;

  /** The PayoutMethodNetworkBusinessProfileWallet object details. */
  @SerializedName("network_business_profile_wallet")
  NetworkBusinessProfileWallet networkBusinessProfileWallet;

  /**
   * String representing the object's type. Objects of the same type share the same value of the
   * object field.
   *
   * <p>Equal to {@code v2.money_management.payout_method}.
   */
  @SerializedName("object")
  String object;

  /** The PayoutMethodPix object details. */
  @SerializedName("pix")
  Pix pix;

  /**
   * Whether the Payout Method is currently unusable for money movement, despite potentially being
   * correctly set up. Please reach out to Stripe Support for more information.
   */
  @SerializedName("restricted")
  Boolean restricted;

  /**
   * Open Enum. The type of payout method.
   *
   * <p>One of {@code apple_pay}, {@code bank_account}, {@code card}, {@code check_send}, {@code
   * crypto_wallet}, {@code network_business_profile_wallet}, or {@code pix}.
   */
  @SerializedName("type")
  String type;

  /**
   * Indicates whether the payout method has met the necessary requirements for outbound money
   * movement.
   */
  @SerializedName("usage_status")
  UsageStatus usageStatus;

  /** The alternative reference for this payout method, if it's a projected payout method. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class AlternativeReference extends StripeObject implements HasId {
    /** The ID of the alternative resource being referenced. */
    @Getter(onMethod_ = {@Override})
    @SerializedName("id")
    String id;

    /**
     * The type of the alternative reference (e.g., external_account for V1 external accounts).
     *
     * <p>One of {@code external_account}, or {@code payment_method}.
     */
    @SerializedName("type")
    String type;
  }

  /** The PayoutMethodApplePay object details. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class ApplePay extends StripeObject {
    /** The last four digits of the device account number (DPAN). */
    @SerializedName("dynamic_last4")
    String dynamicLast4;

    /** The month the card expires. */
    @SerializedName("exp_month")
    String expMonth;

    /** The year the card expires. */
    @SerializedName("exp_year")
    String expYear;

    /**
     * Uniquely identifies this particular Apple-Pay-registered DPAN (Device PAN). Refer to
     * https://support.stripe.com/questions/how-do-card-numbers-work-with-apple-pay-and-google-pay-and-what-is-dynamic-last4
     * for more info on DPANs.
     */
    @SerializedName("fingerprint")
    String fingerprint;

    /** The last 4 digits of the card number. */
    @SerializedName("last4")
    String last4;

    /** The list of currencies supported by this card. */
    @SerializedName("supported_currencies")
    List<String> supportedCurrencies;
  }

  /** The PayoutMethodBankAccount object details. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class BankAccount extends StripeObject {
    /**
     * The type of bank account. {@code futsu} and {@code toza} are Japan-specific types.
     *
     * <p>One of {@code checking}, {@code futsu}, {@code savings}, or {@code toza}.
     */
    @SerializedName("bank_account_type")
    String bankAccountType;

    /**
     * The name of the bank this bank account is in. This field is populated automatically by
     * Stripe.
     */
    @SerializedName("bank_name")
    String bankName;

    /** The branch number of the bank account, if present. */
    @SerializedName("branch_number")
    String branchNumber;

    /** The country code of the bank account. */
    @SerializedName("country")
    String country;

    /** List of enabled flows for this bank account (wire or local). */
    @SerializedName("enabled_delivery_schemes")
    List<String> enabledDeliverySchemes;

    /** The ID of the Financial Connections Account used to create the bank account. */
    @SerializedName("financial_connections_account")
    String financialConnectionsAccount;

    /**
     * Uniquely identifies this particular bank account. You can use this attribute to check whether
     * two recipients who've signed up with you are using the same bank account, for example.
     */
    @SerializedName("fingerprint")
    String fingerprint;

    /** The last 4 digits of the account number. */
    @SerializedName("last4")
    String last4;

    /** The routing number of the bank account, if present. */
    @SerializedName("routing_number")
    String routingNumber;

    /** The list of currencies supported by this bank account. */
    @SerializedName("supported_currencies")
    List<String> supportedCurrencies;

    /** The swift code of the bank or financial institution. */
    @SerializedName("swift_code")
    String swiftCode;
  }

  /** The PayoutMethodCard object details. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Card extends StripeObject {
    /** The month the card expires. */
    @SerializedName("exp_month")
    String expMonth;

    /** The year the card expires. */
    @SerializedName("exp_year")
    String expYear;

    /**
     * Uniquely identifies this particular card number. You can use this attribute to check whether
     * two recipients who've signed up with you are using the same card number, for example.
     */
    @SerializedName("fingerprint")
    String fingerprint;

    /** The last 4 digits of the card number. */
    @SerializedName("last4")
    String last4;

    /** The list of currencies supported by this bank account. */
    @SerializedName("supported_currencies")
    List<String> supportedCurrencies;
  }

  /** The PayoutMethodCheckSend object details. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class CheckSend extends StripeObject {
    /** The US mailing address the check is sent to. */
    @SerializedName("mailing_address")
    MailingAddress mailingAddress;

    /** The name printed on the check's payee line. */
    @SerializedName("payee_name")
    String payeeName;

    /** The US mailing address the check is sent to. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class MailingAddress extends StripeObject {
      /** City. */
      @SerializedName("city")
      String city;

      /**
       * Two-letter country code (<a href="https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2">ISO
       * 3166-1 alpha-2</a>).
       */
      @SerializedName("country")
      String country;

      /** Address line 1 (e.g., street, PO Box, or company name). */
      @SerializedName("line1")
      String line1;

      /** Address line 2 (e.g., apartment, suite, unit, or building). */
      @SerializedName("line2")
      String line2;

      /** ZIP or postal code. */
      @SerializedName("postal_code")
      String postalCode;

      /** State. */
      @SerializedName("state")
      String state;
    }
  }

  /** The PayoutMethodCryptoWallet object details. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class CryptoWallet extends StripeObject {
    /** Destination wallet address. */
    @SerializedName("address")
    String address;

    /** Optional field, required if network supports memos (only &quot;stellar&quot; currently). */
    @SerializedName("memo")
    String memo;

    /**
     * Which rail is being used to make an outbound money movement to this wallet.
     *
     * <p>One of {@code arbitrum}, {@code avalanche_c_chain}, {@code base}, {@code ethereum}, {@code
     * optimism}, {@code polygon}, {@code solana}, {@code stellar}, or {@code tempo}.
     */
    @SerializedName("network")
    String network;
  }

  /** The PayoutMethodNetworkBusinessProfileWallet object details. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class NetworkBusinessProfileWallet extends StripeObject {
    /** The Network ID of the Stripe profile. */
    @SerializedName("network_business_profile")
    String networkBusinessProfile;
  }

  /** The PayoutMethodPix object details. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Pix extends StripeObject {
    /**
     * A static PIX QR code payload generated by the destination bank. Exactly one of pix_key or
     * br_code must be set.
     */
    @SerializedName("br_code")
    String brCode;

    /**
     * The PIX key for the destination. May be a phone number, email address, CPF, CNPJ, or random
     * key. Exactly one of pix_key or br_code must be set. Annotated as TAX_ID_SECRET because a PIX
     * key can be a CPF or CNPJ (Brazilian tax IDs), which are classified as sensitive under LGPD
     * and consistent with how CPF/CNPJ are annotated elsewhere in the codebase.
     */
    @SerializedName("pix_key")
    String pixKey;
  }

  /**
   * Indicates whether the payout method has met the necessary requirements for outbound money
   * movement.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class UsageStatus extends StripeObject {
    /**
     * Payments status - used when sending OutboundPayments (sending funds to recipients). If
     * disabled, enable the payout method by creating an OutboundSetupIntent using <a
     * href="https://docs.stripe.com/api/v2/money-management/outbound-setup-intents/create">{@code
     * POST /v2/money_management/outbound_setup_intents}</a>.
     *
     * <p>One of {@code disabled}, {@code eligible}, {@code ineligible}, {@code invalid}, or {@code
     * requires_action}.
     */
    @SerializedName("payments")
    String payments;

    /**
     * Transfers status - used when making an OutboundTransfer (sending funds to yourself). If
     * disabled, enable the payout method by creating an OutboundSetupIntent using <a
     * href="https://docs.stripe.com/api/v2/money-management/outbound-setup-intents/create">{@code
     * POST /v2/money_management/outbound_setup_intents}</a>.
     *
     * <p>One of {@code disabled}, {@code eligible}, {@code ineligible}, {@code invalid}, or {@code
     * requires_action}.
     */
    @SerializedName("transfers")
    String transfers;
  }
}
