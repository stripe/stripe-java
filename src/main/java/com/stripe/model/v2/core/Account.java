// File generated from our OpenAPI spec
package com.stripe.model.v2.core;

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
 * An Account v2 object represents a company, individual, or other entity that your Stripe
 * integration interacts with. It contains both identifying information and properties that control
 * its behavior and functionality. An Account can have one or more configurations that enable sets
 * of related features, such as allowing it to act as a merchant or customer. The Accounts v2 API is
 * broadly available to Connect platforms, and to other users in preview. The Accounts v2 API also
 * supports the Global Payouts preview feature.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class Account extends StripeObject implements HasId {
  /** The configurations that have been applied to this account. */
  @SerializedName("applied_configurations")
  List<String> appliedConfigurations;

  /** Indicates whether the account has been closed. */
  @SerializedName("closed")
  Boolean closed;

  /**
   * An Account represents a company, individual, or other entity that a user interacts with.
   * Accounts store identity information and one or more configurations that enable product-specific
   * capabilities. You can assign configurations at creation or add them later.
   */
  @SerializedName("configuration")
  Configuration configuration;

  /** The primary contact email address for the Account. */
  @SerializedName("contact_email")
  String contactEmail;

  /** The default contact phone for the Account. */
  @SerializedName("contact_phone")
  String contactPhone;

  /**
   * Time at which the object was created. Represented as a RFC 3339 date &amp; time UTC value in
   * millisecond precision, for example: 2022-09-18T13:22:18.123Z.
   */
  @SerializedName("created")
  Instant created;

  /**
   * Specifies the account's Stripe-hosted Dashboard access. Available values depend on the
   * configurations enabled for the account. Learn more about <a
   * href="https://docs.stripe.com/connect/accounts-v2/connected-account-configuration#set-dashboard-access">configuring
   * Dashboard access</a>.
   *
   * <p>One of {@code express}, {@code full}, or {@code none}.
   */
  @SerializedName("dashboard")
  String dashboard;

  /** Default values for settings shared across Account configurations. */
  @SerializedName("defaults")
  Defaults defaults;

  /**
   * A descriptive name for the Account. This name will be surfaced in the Stripe Dashboard and on
   * any invoices sent to the Account.
   */
  @SerializedName("display_name")
  String displayName;

  /**
   * Information about the future requirements for the Account that will eventually come into
   * effect, including what information needs to be collected, and by when.
   */
  @SerializedName("future_requirements")
  FutureRequirements futureRequirements;

  /** Unique identifier for the Account. */
  @Getter(onMethod_ = {@Override})
  @SerializedName("id")
  String id;

  /** Information about the company, individual, and business represented by the Account. */
  @SerializedName("identity")
  Identity identity;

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
   * String representing the object's type. Objects of the same type share the same value of the
   * object field.
   *
   * <p>Equal to {@code v2.core.account}.
   */
  @SerializedName("object")
  String object;

  /**
   * Information about the rejection of the Account. Null if the platform has not rejected the
   * Account.
   */
  @SerializedName("rejection")
  Rejection rejection;

  /**
   * Information about the active requirements for the Account, including what information needs to
   * be collected, and by when.
   */
  @SerializedName("requirements")
  Requirements requirements;

  /**
   * An Account represents a company, individual, or other entity that a user interacts with.
   * Accounts store identity information and one or more configurations that enable product-specific
   * capabilities. You can assign configurations at creation or add them later.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Configuration extends StripeObject {
    /**
     * The Customer Configuration allows the Account to be used in inbound payment flows (i.e.
     * customer-facing payment and billing flows).
     */
    @SerializedName("customer")
    Customer customer;

    /**
     * Enables the Account to act as a connected account and collect payments facilitated by a
     * Connect platform. You must onboard your platform to Connect before you can add this
     * configuration to your connected accounts. Utilize this configuration when the Account will be
     * the Merchant of Record, like with Direct charges or Destination Charges with on_behalf_of
     * set.
     */
    @SerializedName("merchant")
    Merchant merchant;

    /**
     * The Money Manager Configuration allows the Account to store and move funds using
     * FinancialAccounts.
     */
    @SerializedName("money_manager")
    MoneyManager moneyManager;

    /** The Recipient Configuration allows the Account to receive funds from you. */
    @SerializedName("recipient")
    Recipient recipient;

    /**
     * The Customer Configuration allows the Account to be used in inbound payment flows (i.e.
     * customer-facing payment and billing flows).
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Customer extends StripeObject {
      /**
       * Indicates whether the customer configuration is active. You can deactivate or reactivate
       * the customer configuration by updating this property. Deactivating the configuration by
       * setting this value to false will unrequest all capabilities within the configuration. It
       * will not delete any of the configuration's other properties.
       */
      @SerializedName("applied")
      Boolean applied;

      /**
       * Settings for automatic indirect tax calculation on the customer's invoices, subscriptions,
       * Checkout Sessions, and Payment Links. Available when automatic tax calculation is available
       * for the customer account's location.
       */
      @SerializedName("automatic_indirect_tax")
      AutomaticIndirectTax automaticIndirectTax;

      /** Default Billing settings for the customer account, used in Invoices and Subscriptions. */
      @SerializedName("billing")
      Billing billing;

      /** Capabilities that have been requested on the Customer Configuration. */
      @SerializedName("capabilities")
      Capabilities capabilities;

      /** The customer's shipping information. Appears on invoices emailed to this customer. */
      @SerializedName("shipping")
      Shipping shipping;

      /**
       * ID of the test clock to attach to the customer. Can only be set on testmode Accounts, and
       * when the Customer Configuration is first set on an Account.
       */
      @SerializedName("test_clock")
      String testClock;

      /**
       * Settings for automatic indirect tax calculation on the customer's invoices, subscriptions,
       * Checkout Sessions, and Payment Links. Available when automatic tax calculation is available
       * for the customer account's location.
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class AutomaticIndirectTax extends StripeObject {
        /**
         * The customer account's tax exemption status: {@code none}, {@code exempt}, or {@code
         * reverse}. When {@code reverse}, invoice and receipt PDFs include &quot;Reverse
         * charge&quot;.
         *
         * <p>One of {@code exempt}, {@code none}, or {@code reverse}.
         */
        @SerializedName("exempt")
        String exempt;

        /**
         * A recent IP address of the customer used for tax reporting and tax location inference.
         */
        @SerializedName("ip_address")
        String ipAddress;

        /**
         * The customer account's identified tax location, derived from {@code location_source}.
         * Only rendered if the {@code automatic_indirect_tax} feature is requested and {@code
         * active}.
         */
        @SerializedName("location")
        Location location;

        /**
         * Data source used to identify the customer account's tax location. Defaults to {@code
         * identity_address}. Used for automatic indirect tax calculation.
         *
         * <p>One of {@code identity_address}, {@code ip_address}, {@code payment_method}, or {@code
         * shipping_address}.
         */
        @SerializedName("location_source")
        String locationSource;

        /**
         * The customer account's identified tax location, derived from {@code location_source}.
         * Only rendered if the {@code automatic_indirect_tax} feature is requested and {@code
         * active}.
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Location extends StripeObject {
          /** The identified tax country of the customer. */
          @SerializedName("country")
          String country;

          /** The identified tax state, county, province, or region of the customer. */
          @SerializedName("state")
          String state;
        }
      }

      /** Default Billing settings for the customer account, used in Invoices and Subscriptions. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Billing extends StripeObject {
        /**
         * The ID of a {@code PaymentMethod} attached to this Account's {@code customer}
         * configuration, used as the default payment method for invoices and subscriptions.
         */
        @SerializedName("default_payment_method")
        String defaultPaymentMethod;

        /** Default invoice settings for the customer account. */
        @SerializedName("invoice")
        Invoice invoice;

        /** Default invoice settings for the customer account. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Invoice extends StripeObject {
          /**
           * The list of up to 4 default custom fields to be displayed on invoices for this
           * customer. When updating, pass an empty array to remove previously-defined fields.
           */
          @SerializedName("custom_fields")
          List<Account.Configuration.Customer.Billing.Invoice.CustomField> customFields;

          /** Default invoice footer. */
          @SerializedName("footer")
          String footer;

          /** Sequence number to use on the customer account's next invoice. Defaults to 1. */
          @SerializedName("next_sequence")
          Long nextSequence;

          /**
           * Prefix used to generate unique invoice numbers. Must be 3-12 uppercase letters or
           * numbers.
           */
          @SerializedName("prefix")
          String prefix;

          /** Default invoice PDF rendering options. */
          @SerializedName("rendering")
          Rendering rendering;

          /**
           * For more details about CustomField, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class CustomField extends StripeObject {
            /** The name of the custom field. This may be up to 40 characters. */
            @SerializedName("name")
            String name;

            /**
             * The value of the custom field. This may be up to 140 characters. When updating, pass
             * an empty string to remove previously-defined values.
             */
            @SerializedName("value")
            String value;
          }

          /** Default invoice PDF rendering options. */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Rendering extends StripeObject {
            /**
             * Indicates whether displayed line item prices and amounts on invoice PDFs include
             * inclusive tax amounts. Must be either {@code include_inclusive_tax} or {@code
             * exclude_tax}.
             *
             * <p>One of {@code exclude_tax}, or {@code include_inclusive_tax}.
             */
            @SerializedName("amount_tax_display")
            String amountTaxDisplay;

            /** ID of the invoice rendering template to use for future invoices. */
            @SerializedName("template")
            String template;
          }
        }
      }

      /** Capabilities that have been requested on the Customer Configuration. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Capabilities extends StripeObject {
        /**
         * Generates requirements for enabling automatic indirect tax calculation on this customer's
         * invoices or subscriptions. Recommended to request this capability if planning to enable
         * automatic tax calculation on this customer's invoices or subscriptions.
         */
        @SerializedName("automatic_indirect_tax")
        AutomaticIndirectTax automaticIndirectTax;

        /**
         * Generates requirements for enabling automatic indirect tax calculation on this customer's
         * invoices or subscriptions. Recommended to request this capability if planning to enable
         * automatic tax calculation on this customer's invoices or subscriptions.
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class AutomaticIndirectTax extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Customer.Capabilities.AutomaticIndirectTax.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }
      }

      /** The customer's shipping information. Appears on invoices emailed to this customer. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Shipping extends StripeObject {
        /** Customer shipping address. */
        @SerializedName("address")
        Address address;

        /** Customer name. */
        @SerializedName("name")
        String name;

        /** Customer phone (including extension). */
        @SerializedName("phone")
        String phone;

        /** Customer shipping address. */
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

          /** Address line 1 (e.g., street, PO Box, or company name). */
          @SerializedName("line1")
          String line1;

          /** Address line 2 (e.g., apartment, suite, unit, or building). */
          @SerializedName("line2")
          String line2;

          /** ZIP or postal code. */
          @SerializedName("postal_code")
          String postalCode;

          /** State, county, province, or region. */
          @SerializedName("state")
          String state;
        }
      }
    }

    /**
     * Enables the Account to act as a connected account and collect payments facilitated by a
     * Connect platform. You must onboard your platform to Connect before you can add this
     * configuration to your connected accounts. Utilize this configuration when the Account will be
     * the Merchant of Record, like with Direct charges or Destination Charges with on_behalf_of
     * set.
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Merchant extends StripeObject {
      /**
       * Indicates whether the merchant configuration is active. You can deactivate or reactivate
       * the merchant configuration by updating this property. Deactivating the configuration by
       * setting this value to false doesn't delete the configuration's properties.
       */
      @SerializedName("applied")
      Boolean applied;

      /** Settings for Bacs Direct Debit payments. */
      @SerializedName("bacs_debit_payments")
      BacsDebitPayments bacsDebitPayments;

      /**
       * Settings used to apply the merchant's branding to email receipts, invoices, Checkout, and
       * other products.
       */
      @SerializedName("branding")
      Branding branding;

      /** Capabilities that have been requested on the Merchant Configuration. */
      @SerializedName("capabilities")
      Capabilities capabilities;

      /** Card payments settings. */
      @SerializedName("card_payments")
      CardPayments cardPayments;

      /** Settings specific to Konbini payments on the account. */
      @SerializedName("konbini_payments")
      KonbiniPayments konbiniPayments;

      /**
       * The Merchant Category Code (MCC) for the merchant. MCCs classify businesses based on the
       * goods or services they provide.
       */
      @SerializedName("mcc")
      String mcc;

      /** Settings for PayPay payments. */
      @SerializedName("paypay_payments")
      PaypayPayments paypayPayments;

      /** Settings for the default text that appears on statements for language variations. */
      @SerializedName("script_statement_descriptor")
      ScriptStatementDescriptor scriptStatementDescriptor;

      /** Settings for SEPA Direct Debit payments. */
      @SerializedName("sepa_debit_payments")
      SepaDebitPayments sepaDebitPayments;

      /** Settings for Smart Disputes automatic response feature. */
      @SerializedName("smart_disputes")
      SmartDisputes smartDisputes;

      /** Statement descriptor. */
      @SerializedName("statement_descriptor")
      StatementDescriptor statementDescriptor;

      /** Publicly available contact information for sending support issues to. */
      @SerializedName("support")
      Support support;

      /** Settings for Bacs Direct Debit payments. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class BacsDebitPayments extends StripeObject {
        /** Display name for Bacs Direct Debit payments. */
        @SerializedName("display_name")
        String displayName;

        /** Service User Number (SUN) for Bacs Direct Debit payments. */
        @SerializedName("service_user_number")
        String serviceUserNumber;
      }

      /**
       * Settings used to apply the merchant's branding to email receipts, invoices, Checkout, and
       * other products.
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Branding extends StripeObject {
        /**
         * ID of a <a href="https://docs.stripe.com/api/files/create">file upload</a>: An icon for
         * the merchant. Must be square and at least 128px x 128px.
         */
        @SerializedName("icon")
        String icon;

        /**
         * ID of a <a href="https://docs.stripe.com/api/files/create">file upload</a>: A logo for
         * the merchant that will be used in Checkout instead of the icon and without the merchant's
         * name next to it if provided. Must be at least 128px x 128px.
         */
        @SerializedName("logo")
        String logo;

        /** A CSS hex color value representing the primary branding color for the merchant. */
        @SerializedName("primary_color")
        String primaryColor;

        /** A CSS hex color value representing the secondary branding color for the merchant. */
        @SerializedName("secondary_color")
        String secondaryColor;
      }

      /** Capabilities that have been requested on the Merchant Configuration. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Capabilities extends StripeObject {
        /** Allow the merchant to process ACH debit payments. */
        @SerializedName("ach_debit_payments")
        AchDebitPayments achDebitPayments;

        /** Allow the merchant to process ACSS debit payments. */
        @SerializedName("acss_debit_payments")
        AcssDebitPayments acssDebitPayments;

        /** Allow the merchant to process Affirm payments. */
        @SerializedName("affirm_payments")
        AffirmPayments affirmPayments;

        /** Allow the merchant to process Afterpay/Clearpay payments. */
        @SerializedName("afterpay_clearpay_payments")
        AfterpayClearpayPayments afterpayClearpayPayments;

        /** Allow the merchant to process Alma payments. */
        @SerializedName("alma_payments")
        AlmaPayments almaPayments;

        /** Allow the merchant to process Amazon Pay payments. */
        @SerializedName("amazon_pay_payments")
        AmazonPayPayments amazonPayPayments;

        /** Allow the merchant to process Australian BECS Direct Debit payments. */
        @SerializedName("au_becs_debit_payments")
        AuBecsDebitPayments auBecsDebitPayments;

        /**
         * Allow the merchant to be a &quot;tax-only&quot; merchant, enabling a reduced set of KYC
         * requirements strictly focused on enabling Stripe Tax.
         */
        @SerializedName("automatic_indirect_tax")
        AutomaticIndirectTax automaticIndirectTax;

        /** Allow the merchant to process BACS Direct Debit payments. */
        @SerializedName("bacs_debit_payments")
        BacsDebitPayments bacsDebitPayments;

        /** Allow the merchant to process Bancontact payments. */
        @SerializedName("bancontact_payments")
        BancontactPayments bancontactPayments;

        /** Allow the merchant to process Billie payments. */
        @SerializedName("billie_payments")
        BilliePayments billiePayments;

        /** Allow the merchant to process BLIK payments. */
        @SerializedName("blik_payments")
        BlikPayments blikPayments;

        /** Allow the merchant to process recurring BLIK payments. */
        @SerializedName("blik_recurring_payments")
        BlikRecurringPayments blikRecurringPayments;

        /** Allow the merchant to process Boleto payments. */
        @SerializedName("boleto_payments")
        BoletoPayments boletoPayments;

        /** Allow the merchant to collect card payments. */
        @SerializedName("card_payments")
        CardPayments cardPayments;

        /** Allow the merchant to process Cartes Bancaires payments. */
        @SerializedName("cartes_bancaires_payments")
        CartesBancairesPayments cartesBancairesPayments;

        /** Allow the merchant to process Cash App payments. */
        @SerializedName("cashapp_payments")
        CashappPayments cashappPayments;

        /** Allow the merchant to process EPS payments. */
        @SerializedName("eps_payments")
        EpsPayments epsPayments;

        /** Allow the merchant to process FPX payments. */
        @SerializedName("fpx_payments")
        FpxPayments fpxPayments;

        /** Allow the merchant to process UK bank transfer payments. */
        @SerializedName("gb_bank_transfer_payments")
        GbBankTransferPayments gbBankTransferPayments;

        /** Allow the merchant to process GrabPay payments. */
        @SerializedName("grabpay_payments")
        GrabpayPayments grabpayPayments;

        /** Allow the merchant to process iDEAL payments. */
        @SerializedName("ideal_payments")
        IdealPayments idealPayments;

        /** Allow the merchant to process JCB card payments. */
        @SerializedName("jcb_payments")
        JcbPayments jcbPayments;

        /** Allow the merchant to process Japanese bank transfer payments. */
        @SerializedName("jp_bank_transfer_payments")
        JpBankTransferPayments jpBankTransferPayments;

        /** Allow the merchant to process Kakao Pay payments. */
        @SerializedName("kakao_pay_payments")
        KakaoPayPayments kakaoPayPayments;

        /** Allow the merchant to process Klarna payments. */
        @SerializedName("klarna_payments")
        KlarnaPayments klarnaPayments;

        /** Allow the merchant to process Konbini convenience store payments. */
        @SerializedName("konbini_payments")
        KonbiniPayments konbiniPayments;

        /** Allow the merchant to process Korean card payments. */
        @SerializedName("kr_card_payments")
        KrCardPayments krCardPayments;

        /** Allow the merchant to process Link payments. */
        @SerializedName("link_payments")
        LinkPayments linkPayments;

        /** Allow the merchant to process MB WAY payments. */
        @SerializedName("mb_way_payments")
        MbWayPayments mbWayPayments;

        /** Allow the merchant to process MobilePay payments. */
        @SerializedName("mobilepay_payments")
        MobilepayPayments mobilepayPayments;

        /** Allow the merchant to process Multibanco payments. */
        @SerializedName("multibanco_payments")
        MultibancoPayments multibancoPayments;

        /** Allow the merchant to process Mexican bank transfer payments. */
        @SerializedName("mx_bank_transfer_payments")
        MxBankTransferPayments mxBankTransferPayments;

        /** Allow the merchant to process Naver Pay payments. */
        @SerializedName("naver_pay_payments")
        NaverPayPayments naverPayPayments;

        /** Allow the merchant to process New Zealand BECS Direct Debit payments. */
        @SerializedName("nz_bank_account_becs_debit_payments")
        NzBankAccountBecsDebitPayments nzBankAccountBecsDebitPayments;

        /** Allow the merchant to process OXXO payments. */
        @SerializedName("oxxo_payments")
        OxxoPayments oxxoPayments;

        /** Allow the merchant to process Przelewy24 (P24) payments. */
        @SerializedName("p24_payments")
        P24Payments p24Payments;

        /** Allow the merchant to process Pay by Bank payments. */
        @SerializedName("pay_by_bank_payments")
        PayByBankPayments payByBankPayments;

        /** Allow the merchant to process PAYCO payments. */
        @SerializedName("payco_payments")
        PaycoPayments paycoPayments;

        /** Allow the merchant to process PayNow payments. */
        @SerializedName("paynow_payments")
        PaynowPayments paynowPayments;

        /** Allow the merchant to process PayPay payments. */
        @SerializedName("paypay_payments")
        PaypayPayments paypayPayments;

        /** Allow the merchant to process Pix payments. */
        @SerializedName("pix_payments")
        PixPayments pixPayments;

        /** Allow the merchant to process PromptPay payments. */
        @SerializedName("promptpay_payments")
        PromptpayPayments promptpayPayments;

        /** Allow the merchant to process Revolut Pay payments. */
        @SerializedName("revolut_pay_payments")
        RevolutPayPayments revolutPayPayments;

        /** Allow the merchant to process Samsung Pay payments. */
        @SerializedName("samsung_pay_payments")
        SamsungPayPayments samsungPayPayments;

        /** Allow the merchant to process Satispay payments. */
        @SerializedName("satispay_payments")
        SatispayPayments satispayPayments;

        /** Allow the merchant to process SEPA bank transfer payments. */
        @SerializedName("sepa_bank_transfer_payments")
        SepaBankTransferPayments sepaBankTransferPayments;

        /** Allow the merchant to process SEPA Direct Debit payments. */
        @SerializedName("sepa_debit_payments")
        SepaDebitPayments sepaDebitPayments;

        /** Allow the merchant to process SeQura payments. */
        @SerializedName("sequra_payments")
        SequraPayments sequraPayments;

        /** Capabilities that enable the merchant to manage their Stripe Balance (/v1/balance). */
        @SerializedName("stripe_balance")
        StripeBalance stripeBalance;

        /** Allow the merchant to process Sunbit payments. */
        @SerializedName("sunbit_payments")
        SunbitPayments sunbitPayments;

        /** Allow the merchant to process Swish payments. */
        @SerializedName("swish_payments")
        SwishPayments swishPayments;

        /** Allow the merchant to process TWINT payments. */
        @SerializedName("twint_payments")
        TwintPayments twintPayments;

        /** Allow the merchant to process US bank transfer payments. */
        @SerializedName("us_bank_transfer_payments")
        UsBankTransferPayments usBankTransferPayments;

        /** Allow the merchant to process Wero payments. */
        @SerializedName("wero_payments")
        WeroPayments weroPayments;

        /** Allow the merchant to process Zip payments. */
        @SerializedName("zip_payments")
        ZipPayments zipPayments;

        /** Allow the merchant to process ACH debit payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class AchDebitPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.AchDebitPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process ACSS debit payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class AcssDebitPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.AcssDebitPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Affirm payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class AffirmPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.AffirmPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Afterpay/Clearpay payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class AfterpayClearpayPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.AfterpayClearpayPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Alma payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class AlmaPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.AlmaPayments.StatusDetail> statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Amazon Pay payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class AmazonPayPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.AmazonPayPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Australian BECS Direct Debit payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class AuBecsDebitPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.AuBecsDebitPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /**
         * Allow the merchant to be a &quot;tax-only&quot; merchant, enabling a reduced set of KYC
         * requirements strictly focused on enabling Stripe Tax.
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class AutomaticIndirectTax extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.AutomaticIndirectTax.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process BACS Direct Debit payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class BacsDebitPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.BacsDebitPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Bancontact payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class BancontactPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.BancontactPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Billie payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class BilliePayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.BilliePayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process BLIK payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class BlikPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.BlikPayments.StatusDetail> statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process recurring BLIK payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class BlikRecurringPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.BlikRecurringPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Boleto payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class BoletoPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.BoletoPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to collect card payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class CardPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.CardPayments.StatusDetail> statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Cartes Bancaires payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class CartesBancairesPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.CartesBancairesPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Cash App payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class CashappPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.CashappPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process EPS payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class EpsPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.EpsPayments.StatusDetail> statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process FPX payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class FpxPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.FpxPayments.StatusDetail> statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process UK bank transfer payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class GbBankTransferPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.GbBankTransferPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process GrabPay payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class GrabpayPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.GrabpayPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process iDEAL payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class IdealPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.IdealPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process JCB card payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class JcbPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.JcbPayments.StatusDetail> statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Japanese bank transfer payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class JpBankTransferPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.JpBankTransferPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Kakao Pay payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class KakaoPayPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.KakaoPayPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Klarna payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class KlarnaPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.KlarnaPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Konbini convenience store payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class KonbiniPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.KonbiniPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Korean card payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class KrCardPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.KrCardPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Link payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class LinkPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.LinkPayments.StatusDetail> statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process MB WAY payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class MbWayPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.MbWayPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process MobilePay payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class MobilepayPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.MobilepayPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Multibanco payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class MultibancoPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.MultibancoPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Mexican bank transfer payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class MxBankTransferPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.MxBankTransferPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Naver Pay payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class NaverPayPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.NaverPayPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process New Zealand BECS Direct Debit payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class NzBankAccountBecsDebitPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<
                  Account.Configuration.Merchant.Capabilities.NzBankAccountBecsDebitPayments
                      .StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process OXXO payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class OxxoPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.OxxoPayments.StatusDetail> statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Przelewy24 (P24) payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class P24Payments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.P24Payments.StatusDetail> statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Pay by Bank payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class PayByBankPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.PayByBankPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process PAYCO payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class PaycoPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.PaycoPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process PayNow payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class PaynowPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.PaynowPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process PayPay payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class PaypayPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.PaypayPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Pix payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class PixPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.PixPayments.StatusDetail> statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process PromptPay payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class PromptpayPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.PromptpayPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Revolut Pay payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class RevolutPayPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.RevolutPayPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Samsung Pay payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class SamsungPayPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.SamsungPayPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Satispay payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class SatispayPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.SatispayPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process SEPA bank transfer payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class SepaBankTransferPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.SepaBankTransferPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process SEPA Direct Debit payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class SepaDebitPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.SepaDebitPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process SeQura payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class SequraPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.SequraPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Capabilities that enable the merchant to manage their Stripe Balance (/v1/balance). */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class StripeBalance extends StripeObject {
          /** Enables this Account to complete payouts from their Stripe Balance (/v1/balance). */
          @SerializedName("payouts")
          Payouts payouts;

          /** Enables this Account to complete payouts from their Stripe Balance (/v1/balance). */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Payouts extends StripeObject {
            /**
             * The status of the Capability.
             *
             * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
             * {@code unsupported}.
             */
            @SerializedName("status")
            String status;

            /**
             * Additional details about the capability's status. This value is empty when {@code
             * status} is {@code active}.
             */
            @SerializedName("status_details")
            List<Account.Configuration.Merchant.Capabilities.StripeBalance.Payouts.StatusDetail>
                statusDetails;

            /**
             * For more details about StatusDetail, please refer to the <a
             * href="https://docs.stripe.com/api">API Reference.</a>
             */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class StatusDetail extends StripeObject {
              /**
               * Machine-readable code explaining the reason for the Capability to be in its current
               * status.
               *
               * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
               * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
               * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
               * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
               * requirements_past_due}, {@code requirements_pending_verification}, {@code
               * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
               * {@code unsupported_entity_type}.
               */
              @SerializedName("code")
              String code;

              /**
               * Machine-readable code explaining how to make the Capability active.
               *
               * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
               */
              @SerializedName("resolution")
              String resolution;
            }
          }
        }

        /** Allow the merchant to process Sunbit payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class SunbitPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.SunbitPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Swish payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class SwishPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.SwishPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process TWINT payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class TwintPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.TwintPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process US bank transfer payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class UsBankTransferPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.UsBankTransferPayments.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Wero payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class WeroPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.WeroPayments.StatusDetail> statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Allow the merchant to process Zip payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class ZipPayments extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Merchant.Capabilities.ZipPayments.StatusDetail> statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }
      }

      /** Card payments settings. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class CardPayments extends StripeObject {
        /**
         * Automatically declines certain charge types regardless of whether the card issuer
         * accepted or declined the charge.
         */
        @SerializedName("decline_on")
        DeclineOn declineOn;

        /**
         * Automatically declines certain charge types regardless of whether the card issuer
         * accepted or declined the charge.
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class DeclineOn extends StripeObject {
          /**
           * Whether Stripe automatically declines charges with an incorrect ZIP or postal code.
           * This setting only applies when a ZIP or postal code is provided and they fail bank
           * verification.
           */
          @SerializedName("avs_failure")
          Boolean avsFailure;

          /**
           * Whether Stripe automatically declines charges with an incorrect CVC. This setting only
           * applies when a CVC is provided and it fails bank verification.
           */
          @SerializedName("cvc_failure")
          Boolean cvcFailure;
        }
      }

      /** Settings specific to Konbini payments on the account. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class KonbiniPayments extends StripeObject {
        /** Information provided to support the onboarding process for Konbini payments. */
        @SerializedName("additional_material")
        String additionalMaterial;

        /** Support for Konbini payments. */
        @SerializedName("support")
        Support support;

        /** Support for Konbini payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Support extends StripeObject {
          /** Support email address for Konbini payments. */
          @SerializedName("email")
          String email;

          /** Support hours for Konbini payments. */
          @SerializedName("hours")
          Hours hours;

          /** Support phone number for Konbini payments. */
          @SerializedName("phone")
          String phone;

          /** Support hours for Konbini payments. */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Hours extends StripeObject {
            /** Support hours end time (JST time of day) for in {@code HH:MM} format. */
            @SerializedName("end_time")
            String endTime;

            /** Support hours start time (JST time of day) for in {@code HH:MM} format. */
            @SerializedName("start_time")
            String startTime;
          }
        }
      }

      /** Settings for PayPay payments. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class PaypayPayments extends StripeObject {
        /** Additional files supporting PayPay payments configuration. */
        @SerializedName("additional_files")
        List<String> additionalFiles;

        /**
         * The type of goods sold by the merchant for PayPay payments.
         *
         * <p>One of {@code digital_content}, or {@code other}.
         */
        @SerializedName("goods_type")
        String goodsType;

        /** The business's website for PayPay payments. */
        @SerializedName("site")
        Site site;

        /** URL to the Specified Commercial Transactions Act page for PayPay payments. */
        @SerializedName("specified_commercial_transactions_act_url")
        String specifiedCommercialTransactionsActUrl;

        /** The business's website for PayPay payments. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Site extends StripeObject {
          /** Additional information about the business's website when it's accessible. */
          @SerializedName("accessible")
          Accessible accessible;

          /** Additional information about the business's website when it's in development. */
          @SerializedName("in_development")
          InDevelopment inDevelopment;

          /** Additional information about the business's website when it has restricted access. */
          @SerializedName("restricted")
          Restricted restricted;

          /**
           * The status of the business's website.
           *
           * <p>One of {@code accessible}, {@code in_development}, or {@code restricted}.
           */
          @SerializedName("type")
          String type;

          /** Additional information about the business's website when it's accessible. */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Accessible extends StripeObject {}

          /** Additional information about the business's website when it's in development. */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class InDevelopment extends StripeObject {
            /** Whether a password needed to access the business's website has been provided. */
            @SerializedName("password_provided")
            Boolean passwordProvided;

            /** The username needed to access the business's website. */
            @SerializedName("username")
            String username;
          }

          /** Additional information about the business's website when it has restricted access. */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Restricted extends StripeObject {
            /** The file explaining the payment flow for the business. */
            @SerializedName("payment_flow_file")
            String paymentFlowFile;
          }
        }
      }

      /** Settings for the default text that appears on statements for language variations. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class ScriptStatementDescriptor extends StripeObject {
        /**
         * The Kana variation of statement_descriptor used for charges in Japan. Japanese statement
         * descriptors have <a
         * href="https://docs.stripe.com/get-started/account/statement-descriptors#set-japanese-statement-descriptors">special
         * requirements</a>.
         */
        @SerializedName("kana")
        Kana kana;

        /**
         * The Kanji variation of statement_descriptor used for charges in Japan. Japanese statement
         * descriptors have <a
         * href="https://docs.stripe.com/get-started/account/statement-descriptors#set-japanese-statement-descriptors">special
         * requirements</a>.
         */
        @SerializedName("kanji")
        Kanji kanji;

        /**
         * The Kana variation of statement_descriptor used for charges in Japan. Japanese statement
         * descriptors have <a
         * href="https://docs.stripe.com/get-started/account/statement-descriptors#set-japanese-statement-descriptors">special
         * requirements</a>.
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Kana extends StripeObject {
          /**
           * The default text that appears on statements for non-card charges outside of Japan. For
           * card charges, if you don’t set a statement_descriptor_prefix, this text is also used as
           * the statement descriptor prefix. In that case, if concatenating the statement
           * descriptor suffix causes the combined statement descriptor to exceed 22 characters, we
           * truncate the statement_descriptor text to limit the full descriptor to 22 characters.
           * For more information about statement descriptors and their requirements, see the
           * Merchant Configuration settings documentation.
           */
          @SerializedName("descriptor")
          String descriptor;

          /**
           * Default text that appears on statements for card charges outside of Japan, prefixing
           * any dynamic statement_descriptor_suffix specified on the charge. To maximize space for
           * the dynamic part of the descriptor, keep this text short. If you don’t specify this
           * value, statement_descriptor is used as the prefix. For more information about statement
           * descriptors and their requirements, see the Merchant Configuration settings
           * documentation.
           */
          @SerializedName("prefix")
          String prefix;
        }

        /**
         * The Kanji variation of statement_descriptor used for charges in Japan. Japanese statement
         * descriptors have <a
         * href="https://docs.stripe.com/get-started/account/statement-descriptors#set-japanese-statement-descriptors">special
         * requirements</a>.
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Kanji extends StripeObject {
          /**
           * The default text that appears on statements for non-card charges outside of Japan. For
           * card charges, if you don’t set a statement_descriptor_prefix, this text is also used as
           * the statement descriptor prefix. In that case, if concatenating the statement
           * descriptor suffix causes the combined statement descriptor to exceed 22 characters, we
           * truncate the statement_descriptor text to limit the full descriptor to 22 characters.
           * For more information about statement descriptors and their requirements, see the
           * Merchant Configuration settings documentation.
           */
          @SerializedName("descriptor")
          String descriptor;

          /**
           * Default text that appears on statements for card charges outside of Japan, prefixing
           * any dynamic statement_descriptor_suffix specified on the charge. To maximize space for
           * the dynamic part of the descriptor, keep this text short. If you don’t specify this
           * value, statement_descriptor is used as the prefix. For more information about statement
           * descriptors and their requirements, see the Merchant Configuration settings
           * documentation.
           */
          @SerializedName("prefix")
          String prefix;
        }
      }

      /** Settings for SEPA Direct Debit payments. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class SepaDebitPayments extends StripeObject {
        /** Creditor ID for SEPA Direct Debit payments. */
        @SerializedName("creditor_id")
        String creditorId;
      }

      /** Settings for Smart Disputes automatic response feature. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class SmartDisputes extends StripeObject {
        /** Settings for Smart Disputes auto_respond. */
        @SerializedName("auto_respond")
        AutoRespond autoRespond;

        /** Settings for Smart Disputes auto_respond. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class AutoRespond extends StripeObject {
          /**
           * The preference for automatic dispute responses.
           *
           * <p>One of {@code inherit}, {@code off}, or {@code on}.
           */
          @SerializedName("preference")
          String preference;

          /**
           * The effective value for automatic dispute responses.
           *
           * <p>One of {@code off}, or {@code on}.
           */
          @SerializedName("value")
          String value;
        }
      }

      /** Statement descriptor. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class StatementDescriptor extends StripeObject {
        /**
         * The default text that appears on statements for non-card charges outside of Japan. For
         * card charges, if you don’t set a statement_descriptor_prefix, this text is also used as
         * the statement descriptor prefix. In that case, if concatenating the statement descriptor
         * suffix causes the combined statement descriptor to exceed 22 characters, we truncate the
         * statement_descriptor text to limit the full descriptor to 22 characters. For more
         * information about statement descriptors and their requirements, see the Merchant
         * Configuration settings documentation.
         */
        @SerializedName("descriptor")
        String descriptor;

        /**
         * Default text that appears on statements for card charges outside of Japan, prefixing any
         * dynamic statement_descriptor_suffix specified on the charge. To maximize space for the
         * dynamic part of the descriptor, keep this text short. If you don’t specify this value,
         * statement_descriptor is used as the prefix. For more information about statement
         * descriptors and their requirements, see the Merchant Configuration settings
         * documentation.
         */
        @SerializedName("prefix")
        String prefix;
      }

      /** Publicly available contact information for sending support issues to. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Support extends StripeObject {
        /** A publicly available mailing address for sending support issues to. */
        @SerializedName("address")
        Address address;

        /** A publicly available email address for sending support issues to. */
        @SerializedName("email")
        String email;

        /** A publicly available phone number to call with support issues. */
        @SerializedName("phone")
        String phone;

        /** A publicly available website for handling support issues. */
        @SerializedName("url")
        String url;

        /** A publicly available mailing address for sending support issues to. */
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

          /** Address line 1 (e.g., street, PO Box, or company name). */
          @SerializedName("line1")
          String line1;

          /** Address line 2 (e.g., apartment, suite, unit, or building). */
          @SerializedName("line2")
          String line2;

          /** ZIP or postal code. */
          @SerializedName("postal_code")
          String postalCode;

          /** State, county, province, or region. */
          @SerializedName("state")
          String state;

          /** Town or district. */
          @SerializedName("town")
          String town;
        }
      }
    }

    /**
     * The Money Manager Configuration allows the Account to store and move funds using
     * FinancialAccounts.
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class MoneyManager extends StripeObject {
      /**
       * Indicates whether the money manager configuration is active. You cannot deactivate (or
       * reactivate) the money manager configuration by updating this property.
       */
      @SerializedName("applied")
      Boolean applied;

      /** Capabilities that have been requested on the Money Manager Configuration. */
      @SerializedName("capabilities")
      Capabilities capabilities;

      /** Capabilities that have been requested on the Money Manager Configuration. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Capabilities extends StripeObject {
        /** Can send or receive business storage-type funds on Stripe. */
        @SerializedName("business_storage")
        BusinessStorage businessStorage;

        /** Hash containing capabilities related to InboundTransfers. */
        @SerializedName("inbound_transfers")
        InboundTransfers inboundTransfers;

        /**
         * Hash containing capabilities related to <a
         * href="https://stripe.com/api/treasury/outbound_payments?api-version=preview">OutboundPayments</a>.
         */
        @SerializedName("outbound_payments")
        OutboundPayments outboundPayments;

        /**
         * Hash containing capabilities related to <a
         * href="https://stripe.com/api/treasury/outbound_transfers?api-version=preview">OutboundTransfers</a>.
         */
        @SerializedName("outbound_transfers")
        OutboundTransfers outboundTransfers;

        /** Hash containing capabilities related to ReceivedCredits. */
        @SerializedName("received_credits")
        ReceivedCredits receivedCredits;

        /** Hash containing capabilities related to ReceivedDebits. */
        @SerializedName("received_debits")
        ReceivedDebits receivedDebits;

        /** Can send or receive business storage-type funds on Stripe. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class BusinessStorage extends StripeObject {
          /** Can receive business storage-type funds on Stripe. */
          @SerializedName("inbound")
          Inbound inbound;

          /** Can send business storage-type funds on Stripe. */
          @SerializedName("outbound")
          Outbound outbound;

          /** Can receive business storage-type funds on Stripe. */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Inbound extends StripeObject {
            /** Can receive business storage-type funds on Stripe in AUD. */
            @SerializedName("aud")
            Aud aud;

            /** Can receive business storage-type funds on Stripe in CAD. */
            @SerializedName("cad")
            Cad cad;

            /** Can receive business storage-type funds on Stripe in DKK. */
            @SerializedName("dkk")
            Dkk dkk;

            /** Can receive business storage-type funds on Stripe in EUR. */
            @SerializedName("eur")
            Eur eur;

            /** Can receive business storage-type funds on Stripe in GBP. */
            @SerializedName("gbp")
            Gbp gbp;

            /** Can receive business storage-type funds on Stripe in USD. */
            @SerializedName("usd")
            Usd usd;

            /** Can receive business storage-type funds on Stripe in AUD. */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class Aud extends StripeObject {
              /**
               * The status of the Capability.
               *
               * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
               * {@code unsupported}.
               */
              @SerializedName("status")
              String status;

              /**
               * Additional details about the capability's status. This value is empty when {@code
               * status} is {@code active}.
               */
              @SerializedName("status_details")
              List<
                      Account.Configuration.MoneyManager.Capabilities.BusinessStorage.Inbound.Aud
                          .StatusDetail>
                  statusDetails;

              /**
               * For more details about StatusDetail, please refer to the <a
               * href="https://docs.stripe.com/api">API Reference.</a>
               */
              @Getter
              @Setter
              @EqualsAndHashCode(callSuper = false)
              public static class StatusDetail extends StripeObject {
                /**
                 * Machine-readable code explaining the reason for the Capability to be in its
                 * current status.
                 *
                 * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
                 * rejected_incomplete_verification}, {@code rejected_listed}, {@code
                 * rejected_other}, {@code rejected_platform_fraud}, {@code
                 * rejected_platform_other}, {@code rejected_platform_terms_of_service}, {@code
                 * rejected_terms_of_service}, {@code requirements_past_due}, {@code
                 * requirements_pending_verification}, {@code restricted_other}, {@code
                 * unsupported_business}, {@code unsupported_country}, or {@code
                 * unsupported_entity_type}.
                 */
                @SerializedName("code")
                String code;

                /**
                 * Machine-readable code explaining how to make the Capability active.
                 *
                 * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
                 */
                @SerializedName("resolution")
                String resolution;
              }
            }

            /** Can receive business storage-type funds on Stripe in CAD. */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class Cad extends StripeObject {
              /**
               * The status of the Capability.
               *
               * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
               * {@code unsupported}.
               */
              @SerializedName("status")
              String status;

              /**
               * Additional details about the capability's status. This value is empty when {@code
               * status} is {@code active}.
               */
              @SerializedName("status_details")
              List<
                      Account.Configuration.MoneyManager.Capabilities.BusinessStorage.Inbound.Cad
                          .StatusDetail>
                  statusDetails;

              /**
               * For more details about StatusDetail, please refer to the <a
               * href="https://docs.stripe.com/api">API Reference.</a>
               */
              @Getter
              @Setter
              @EqualsAndHashCode(callSuper = false)
              public static class StatusDetail extends StripeObject {
                /**
                 * Machine-readable code explaining the reason for the Capability to be in its
                 * current status.
                 *
                 * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
                 * rejected_incomplete_verification}, {@code rejected_listed}, {@code
                 * rejected_other}, {@code rejected_platform_fraud}, {@code
                 * rejected_platform_other}, {@code rejected_platform_terms_of_service}, {@code
                 * rejected_terms_of_service}, {@code requirements_past_due}, {@code
                 * requirements_pending_verification}, {@code restricted_other}, {@code
                 * unsupported_business}, {@code unsupported_country}, or {@code
                 * unsupported_entity_type}.
                 */
                @SerializedName("code")
                String code;

                /**
                 * Machine-readable code explaining how to make the Capability active.
                 *
                 * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
                 */
                @SerializedName("resolution")
                String resolution;
              }
            }

            /** Can receive business storage-type funds on Stripe in DKK. */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class Dkk extends StripeObject {
              /**
               * The status of the Capability.
               *
               * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
               * {@code unsupported}.
               */
              @SerializedName("status")
              String status;

              /**
               * Additional details about the capability's status. This value is empty when {@code
               * status} is {@code active}.
               */
              @SerializedName("status_details")
              List<
                      Account.Configuration.MoneyManager.Capabilities.BusinessStorage.Inbound.Dkk
                          .StatusDetail>
                  statusDetails;

              /**
               * For more details about StatusDetail, please refer to the <a
               * href="https://docs.stripe.com/api">API Reference.</a>
               */
              @Getter
              @Setter
              @EqualsAndHashCode(callSuper = false)
              public static class StatusDetail extends StripeObject {
                /**
                 * Machine-readable code explaining the reason for the Capability to be in its
                 * current status.
                 *
                 * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
                 * rejected_incomplete_verification}, {@code rejected_listed}, {@code
                 * rejected_other}, {@code rejected_platform_fraud}, {@code
                 * rejected_platform_other}, {@code rejected_platform_terms_of_service}, {@code
                 * rejected_terms_of_service}, {@code requirements_past_due}, {@code
                 * requirements_pending_verification}, {@code restricted_other}, {@code
                 * unsupported_business}, {@code unsupported_country}, or {@code
                 * unsupported_entity_type}.
                 */
                @SerializedName("code")
                String code;

                /**
                 * Machine-readable code explaining how to make the Capability active.
                 *
                 * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
                 */
                @SerializedName("resolution")
                String resolution;
              }
            }

            /** Can receive business storage-type funds on Stripe in EUR. */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class Eur extends StripeObject {
              /**
               * The status of the Capability.
               *
               * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
               * {@code unsupported}.
               */
              @SerializedName("status")
              String status;

              /**
               * Additional details about the capability's status. This value is empty when {@code
               * status} is {@code active}.
               */
              @SerializedName("status_details")
              List<
                      Account.Configuration.MoneyManager.Capabilities.BusinessStorage.Inbound.Eur
                          .StatusDetail>
                  statusDetails;

              /**
               * For more details about StatusDetail, please refer to the <a
               * href="https://docs.stripe.com/api">API Reference.</a>
               */
              @Getter
              @Setter
              @EqualsAndHashCode(callSuper = false)
              public static class StatusDetail extends StripeObject {
                /**
                 * Machine-readable code explaining the reason for the Capability to be in its
                 * current status.
                 *
                 * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
                 * rejected_incomplete_verification}, {@code rejected_listed}, {@code
                 * rejected_other}, {@code rejected_platform_fraud}, {@code
                 * rejected_platform_other}, {@code rejected_platform_terms_of_service}, {@code
                 * rejected_terms_of_service}, {@code requirements_past_due}, {@code
                 * requirements_pending_verification}, {@code restricted_other}, {@code
                 * unsupported_business}, {@code unsupported_country}, or {@code
                 * unsupported_entity_type}.
                 */
                @SerializedName("code")
                String code;

                /**
                 * Machine-readable code explaining how to make the Capability active.
                 *
                 * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
                 */
                @SerializedName("resolution")
                String resolution;
              }
            }

            /** Can receive business storage-type funds on Stripe in GBP. */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class Gbp extends StripeObject {
              /**
               * The status of the Capability.
               *
               * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
               * {@code unsupported}.
               */
              @SerializedName("status")
              String status;

              /**
               * Additional details about the capability's status. This value is empty when {@code
               * status} is {@code active}.
               */
              @SerializedName("status_details")
              List<
                      Account.Configuration.MoneyManager.Capabilities.BusinessStorage.Inbound.Gbp
                          .StatusDetail>
                  statusDetails;

              /**
               * For more details about StatusDetail, please refer to the <a
               * href="https://docs.stripe.com/api">API Reference.</a>
               */
              @Getter
              @Setter
              @EqualsAndHashCode(callSuper = false)
              public static class StatusDetail extends StripeObject {
                /**
                 * Machine-readable code explaining the reason for the Capability to be in its
                 * current status.
                 *
                 * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
                 * rejected_incomplete_verification}, {@code rejected_listed}, {@code
                 * rejected_other}, {@code rejected_platform_fraud}, {@code
                 * rejected_platform_other}, {@code rejected_platform_terms_of_service}, {@code
                 * rejected_terms_of_service}, {@code requirements_past_due}, {@code
                 * requirements_pending_verification}, {@code restricted_other}, {@code
                 * unsupported_business}, {@code unsupported_country}, or {@code
                 * unsupported_entity_type}.
                 */
                @SerializedName("code")
                String code;

                /**
                 * Machine-readable code explaining how to make the Capability active.
                 *
                 * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
                 */
                @SerializedName("resolution")
                String resolution;
              }
            }

            /** Can receive business storage-type funds on Stripe in USD. */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class Usd extends StripeObject {
              /**
               * The status of the Capability.
               *
               * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
               * {@code unsupported}.
               */
              @SerializedName("status")
              String status;

              /**
               * Additional details about the capability's status. This value is empty when {@code
               * status} is {@code active}.
               */
              @SerializedName("status_details")
              List<
                      Account.Configuration.MoneyManager.Capabilities.BusinessStorage.Inbound.Usd
                          .StatusDetail>
                  statusDetails;

              /**
               * For more details about StatusDetail, please refer to the <a
               * href="https://docs.stripe.com/api">API Reference.</a>
               */
              @Getter
              @Setter
              @EqualsAndHashCode(callSuper = false)
              public static class StatusDetail extends StripeObject {
                /**
                 * Machine-readable code explaining the reason for the Capability to be in its
                 * current status.
                 *
                 * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
                 * rejected_incomplete_verification}, {@code rejected_listed}, {@code
                 * rejected_other}, {@code rejected_platform_fraud}, {@code
                 * rejected_platform_other}, {@code rejected_platform_terms_of_service}, {@code
                 * rejected_terms_of_service}, {@code requirements_past_due}, {@code
                 * requirements_pending_verification}, {@code restricted_other}, {@code
                 * unsupported_business}, {@code unsupported_country}, or {@code
                 * unsupported_entity_type}.
                 */
                @SerializedName("code")
                String code;

                /**
                 * Machine-readable code explaining how to make the Capability active.
                 *
                 * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
                 */
                @SerializedName("resolution")
                String resolution;
              }
            }
          }

          /** Can send business storage-type funds on Stripe. */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Outbound extends StripeObject {
            /** Can send business storage-type funds on Stripe in AUD. */
            @SerializedName("aud")
            Aud aud;

            /** Can send business storage-type funds on Stripe in CAD. */
            @SerializedName("cad")
            Cad cad;

            /** Can send business storage-type funds on Stripe in DKK. */
            @SerializedName("dkk")
            Dkk dkk;

            /** Can send business storage-type funds on Stripe in EUR. */
            @SerializedName("eur")
            Eur eur;

            /** Can send business storage-type funds on Stripe in GBP. */
            @SerializedName("gbp")
            Gbp gbp;

            /** Can send business storage-type funds on Stripe in USD. */
            @SerializedName("usd")
            Usd usd;

            /** Can send business storage-type funds on Stripe in AUD. */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class Aud extends StripeObject {
              /**
               * The status of the Capability.
               *
               * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
               * {@code unsupported}.
               */
              @SerializedName("status")
              String status;

              /**
               * Additional details about the capability's status. This value is empty when {@code
               * status} is {@code active}.
               */
              @SerializedName("status_details")
              List<
                      Account.Configuration.MoneyManager.Capabilities.BusinessStorage.Outbound.Aud
                          .StatusDetail>
                  statusDetails;

              /**
               * For more details about StatusDetail, please refer to the <a
               * href="https://docs.stripe.com/api">API Reference.</a>
               */
              @Getter
              @Setter
              @EqualsAndHashCode(callSuper = false)
              public static class StatusDetail extends StripeObject {
                /**
                 * Machine-readable code explaining the reason for the Capability to be in its
                 * current status.
                 *
                 * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
                 * rejected_incomplete_verification}, {@code rejected_listed}, {@code
                 * rejected_other}, {@code rejected_platform_fraud}, {@code
                 * rejected_platform_other}, {@code rejected_platform_terms_of_service}, {@code
                 * rejected_terms_of_service}, {@code requirements_past_due}, {@code
                 * requirements_pending_verification}, {@code restricted_other}, {@code
                 * unsupported_business}, {@code unsupported_country}, or {@code
                 * unsupported_entity_type}.
                 */
                @SerializedName("code")
                String code;

                /**
                 * Machine-readable code explaining how to make the Capability active.
                 *
                 * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
                 */
                @SerializedName("resolution")
                String resolution;
              }
            }

            /** Can send business storage-type funds on Stripe in CAD. */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class Cad extends StripeObject {
              /**
               * The status of the Capability.
               *
               * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
               * {@code unsupported}.
               */
              @SerializedName("status")
              String status;

              /**
               * Additional details about the capability's status. This value is empty when {@code
               * status} is {@code active}.
               */
              @SerializedName("status_details")
              List<
                      Account.Configuration.MoneyManager.Capabilities.BusinessStorage.Outbound.Cad
                          .StatusDetail>
                  statusDetails;

              /**
               * For more details about StatusDetail, please refer to the <a
               * href="https://docs.stripe.com/api">API Reference.</a>
               */
              @Getter
              @Setter
              @EqualsAndHashCode(callSuper = false)
              public static class StatusDetail extends StripeObject {
                /**
                 * Machine-readable code explaining the reason for the Capability to be in its
                 * current status.
                 *
                 * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
                 * rejected_incomplete_verification}, {@code rejected_listed}, {@code
                 * rejected_other}, {@code rejected_platform_fraud}, {@code
                 * rejected_platform_other}, {@code rejected_platform_terms_of_service}, {@code
                 * rejected_terms_of_service}, {@code requirements_past_due}, {@code
                 * requirements_pending_verification}, {@code restricted_other}, {@code
                 * unsupported_business}, {@code unsupported_country}, or {@code
                 * unsupported_entity_type}.
                 */
                @SerializedName("code")
                String code;

                /**
                 * Machine-readable code explaining how to make the Capability active.
                 *
                 * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
                 */
                @SerializedName("resolution")
                String resolution;
              }
            }

            /** Can send business storage-type funds on Stripe in DKK. */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class Dkk extends StripeObject {
              /**
               * The status of the Capability.
               *
               * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
               * {@code unsupported}.
               */
              @SerializedName("status")
              String status;

              /**
               * Additional details about the capability's status. This value is empty when {@code
               * status} is {@code active}.
               */
              @SerializedName("status_details")
              List<
                      Account.Configuration.MoneyManager.Capabilities.BusinessStorage.Outbound.Dkk
                          .StatusDetail>
                  statusDetails;

              /**
               * For more details about StatusDetail, please refer to the <a
               * href="https://docs.stripe.com/api">API Reference.</a>
               */
              @Getter
              @Setter
              @EqualsAndHashCode(callSuper = false)
              public static class StatusDetail extends StripeObject {
                /**
                 * Machine-readable code explaining the reason for the Capability to be in its
                 * current status.
                 *
                 * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
                 * rejected_incomplete_verification}, {@code rejected_listed}, {@code
                 * rejected_other}, {@code rejected_platform_fraud}, {@code
                 * rejected_platform_other}, {@code rejected_platform_terms_of_service}, {@code
                 * rejected_terms_of_service}, {@code requirements_past_due}, {@code
                 * requirements_pending_verification}, {@code restricted_other}, {@code
                 * unsupported_business}, {@code unsupported_country}, or {@code
                 * unsupported_entity_type}.
                 */
                @SerializedName("code")
                String code;

                /**
                 * Machine-readable code explaining how to make the Capability active.
                 *
                 * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
                 */
                @SerializedName("resolution")
                String resolution;
              }
            }

            /** Can send business storage-type funds on Stripe in EUR. */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class Eur extends StripeObject {
              /**
               * The status of the Capability.
               *
               * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
               * {@code unsupported}.
               */
              @SerializedName("status")
              String status;

              /**
               * Additional details about the capability's status. This value is empty when {@code
               * status} is {@code active}.
               */
              @SerializedName("status_details")
              List<
                      Account.Configuration.MoneyManager.Capabilities.BusinessStorage.Outbound.Eur
                          .StatusDetail>
                  statusDetails;

              /**
               * For more details about StatusDetail, please refer to the <a
               * href="https://docs.stripe.com/api">API Reference.</a>
               */
              @Getter
              @Setter
              @EqualsAndHashCode(callSuper = false)
              public static class StatusDetail extends StripeObject {
                /**
                 * Machine-readable code explaining the reason for the Capability to be in its
                 * current status.
                 *
                 * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
                 * rejected_incomplete_verification}, {@code rejected_listed}, {@code
                 * rejected_other}, {@code rejected_platform_fraud}, {@code
                 * rejected_platform_other}, {@code rejected_platform_terms_of_service}, {@code
                 * rejected_terms_of_service}, {@code requirements_past_due}, {@code
                 * requirements_pending_verification}, {@code restricted_other}, {@code
                 * unsupported_business}, {@code unsupported_country}, or {@code
                 * unsupported_entity_type}.
                 */
                @SerializedName("code")
                String code;

                /**
                 * Machine-readable code explaining how to make the Capability active.
                 *
                 * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
                 */
                @SerializedName("resolution")
                String resolution;
              }
            }

            /** Can send business storage-type funds on Stripe in GBP. */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class Gbp extends StripeObject {
              /**
               * The status of the Capability.
               *
               * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
               * {@code unsupported}.
               */
              @SerializedName("status")
              String status;

              /**
               * Additional details about the capability's status. This value is empty when {@code
               * status} is {@code active}.
               */
              @SerializedName("status_details")
              List<
                      Account.Configuration.MoneyManager.Capabilities.BusinessStorage.Outbound.Gbp
                          .StatusDetail>
                  statusDetails;

              /**
               * For more details about StatusDetail, please refer to the <a
               * href="https://docs.stripe.com/api">API Reference.</a>
               */
              @Getter
              @Setter
              @EqualsAndHashCode(callSuper = false)
              public static class StatusDetail extends StripeObject {
                /**
                 * Machine-readable code explaining the reason for the Capability to be in its
                 * current status.
                 *
                 * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
                 * rejected_incomplete_verification}, {@code rejected_listed}, {@code
                 * rejected_other}, {@code rejected_platform_fraud}, {@code
                 * rejected_platform_other}, {@code rejected_platform_terms_of_service}, {@code
                 * rejected_terms_of_service}, {@code requirements_past_due}, {@code
                 * requirements_pending_verification}, {@code restricted_other}, {@code
                 * unsupported_business}, {@code unsupported_country}, or {@code
                 * unsupported_entity_type}.
                 */
                @SerializedName("code")
                String code;

                /**
                 * Machine-readable code explaining how to make the Capability active.
                 *
                 * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
                 */
                @SerializedName("resolution")
                String resolution;
              }
            }

            /** Can send business storage-type funds on Stripe in USD. */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class Usd extends StripeObject {
              /**
               * The status of the Capability.
               *
               * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
               * {@code unsupported}.
               */
              @SerializedName("status")
              String status;

              /**
               * Additional details about the capability's status. This value is empty when {@code
               * status} is {@code active}.
               */
              @SerializedName("status_details")
              List<
                      Account.Configuration.MoneyManager.Capabilities.BusinessStorage.Outbound.Usd
                          .StatusDetail>
                  statusDetails;

              /**
               * For more details about StatusDetail, please refer to the <a
               * href="https://docs.stripe.com/api">API Reference.</a>
               */
              @Getter
              @Setter
              @EqualsAndHashCode(callSuper = false)
              public static class StatusDetail extends StripeObject {
                /**
                 * Machine-readable code explaining the reason for the Capability to be in its
                 * current status.
                 *
                 * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
                 * rejected_incomplete_verification}, {@code rejected_listed}, {@code
                 * rejected_other}, {@code rejected_platform_fraud}, {@code
                 * rejected_platform_other}, {@code rejected_platform_terms_of_service}, {@code
                 * rejected_terms_of_service}, {@code requirements_past_due}, {@code
                 * requirements_pending_verification}, {@code restricted_other}, {@code
                 * unsupported_business}, {@code unsupported_country}, or {@code
                 * unsupported_entity_type}.
                 */
                @SerializedName("code")
                String code;

                /**
                 * Machine-readable code explaining how to make the Capability active.
                 *
                 * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
                 */
                @SerializedName("resolution")
                String resolution;
              }
            }
          }
        }

        /** Hash containing capabilities related to InboundTransfers. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class InboundTransfers extends StripeObject {
          /**
           * Can pull funds into a FinancialAccount from an external bank account owned by the user.
           */
          @SerializedName("bank_accounts")
          BankAccounts bankAccounts;

          /**
           * Can pull funds into a FinancialAccount from an external bank account owned by the user.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class BankAccounts extends StripeObject {
            /**
             * The status of the Capability.
             *
             * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
             * {@code unsupported}.
             */
            @SerializedName("status")
            String status;

            /**
             * Additional details about the capability's status. This value is empty when {@code
             * status} is {@code active}.
             */
            @SerializedName("status_details")
            List<
                    Account.Configuration.MoneyManager.Capabilities.InboundTransfers.BankAccounts
                        .StatusDetail>
                statusDetails;

            /**
             * For more details about StatusDetail, please refer to the <a
             * href="https://docs.stripe.com/api">API Reference.</a>
             */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class StatusDetail extends StripeObject {
              /**
               * Machine-readable code explaining the reason for the Capability to be in its current
               * status.
               *
               * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
               * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
               * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
               * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
               * requirements_past_due}, {@code requirements_pending_verification}, {@code
               * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
               * {@code unsupported_entity_type}.
               */
              @SerializedName("code")
              String code;

              /**
               * Machine-readable code explaining how to make the Capability active.
               *
               * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
               */
              @SerializedName("resolution")
              String resolution;
            }
          }
        }

        /**
         * Hash containing capabilities related to <a
         * href="https://stripe.com/api/treasury/outbound_payments?api-version=preview">OutboundPayments</a>.
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class OutboundPayments extends StripeObject {
          /**
           * Can send funds from a FinancialAccount to a bank account owned by a different entity.
           */
          @SerializedName("bank_accounts")
          BankAccounts bankAccounts;

          /** Can send funds from a FinancialAccount to a debit card owned by a different entity. */
          @SerializedName("cards")
          Cards cards;

          /**
           * Can send funds from a FinancialAccount to a FinancialAccount owned by a different
           * entity.
           */
          @SerializedName("financial_accounts")
          FinancialAccounts financialAccounts;

          /**
           * Can send funds from a FinancialAccount to a bank account owned by a different entity.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class BankAccounts extends StripeObject {
            /**
             * The status of the Capability.
             *
             * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
             * {@code unsupported}.
             */
            @SerializedName("status")
            String status;

            /**
             * Additional details about the capability's status. This value is empty when {@code
             * status} is {@code active}.
             */
            @SerializedName("status_details")
            List<
                    Account.Configuration.MoneyManager.Capabilities.OutboundPayments.BankAccounts
                        .StatusDetail>
                statusDetails;

            /**
             * For more details about StatusDetail, please refer to the <a
             * href="https://docs.stripe.com/api">API Reference.</a>
             */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class StatusDetail extends StripeObject {
              /**
               * Machine-readable code explaining the reason for the Capability to be in its current
               * status.
               *
               * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
               * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
               * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
               * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
               * requirements_past_due}, {@code requirements_pending_verification}, {@code
               * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
               * {@code unsupported_entity_type}.
               */
              @SerializedName("code")
              String code;

              /**
               * Machine-readable code explaining how to make the Capability active.
               *
               * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
               */
              @SerializedName("resolution")
              String resolution;
            }
          }

          /** Can send funds from a FinancialAccount to a debit card owned by a different entity. */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Cards extends StripeObject {
            /**
             * The status of the Capability.
             *
             * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
             * {@code unsupported}.
             */
            @SerializedName("status")
            String status;

            /**
             * Additional details about the capability's status. This value is empty when {@code
             * status} is {@code active}.
             */
            @SerializedName("status_details")
            List<
                    Account.Configuration.MoneyManager.Capabilities.OutboundPayments.Cards
                        .StatusDetail>
                statusDetails;

            /**
             * For more details about StatusDetail, please refer to the <a
             * href="https://docs.stripe.com/api">API Reference.</a>
             */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class StatusDetail extends StripeObject {
              /**
               * Machine-readable code explaining the reason for the Capability to be in its current
               * status.
               *
               * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
               * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
               * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
               * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
               * requirements_past_due}, {@code requirements_pending_verification}, {@code
               * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
               * {@code unsupported_entity_type}.
               */
              @SerializedName("code")
              String code;

              /**
               * Machine-readable code explaining how to make the Capability active.
               *
               * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
               */
              @SerializedName("resolution")
              String resolution;
            }
          }

          /**
           * Can send funds from a FinancialAccount to a FinancialAccount owned by a different
           * entity.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class FinancialAccounts extends StripeObject {
            /**
             * The status of the Capability.
             *
             * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
             * {@code unsupported}.
             */
            @SerializedName("status")
            String status;

            /**
             * Additional details about the capability's status. This value is empty when {@code
             * status} is {@code active}.
             */
            @SerializedName("status_details")
            List<
                    Account.Configuration.MoneyManager.Capabilities.OutboundPayments
                        .FinancialAccounts.StatusDetail>
                statusDetails;

            /**
             * For more details about StatusDetail, please refer to the <a
             * href="https://docs.stripe.com/api">API Reference.</a>
             */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class StatusDetail extends StripeObject {
              /**
               * Machine-readable code explaining the reason for the Capability to be in its current
               * status.
               *
               * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
               * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
               * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
               * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
               * requirements_past_due}, {@code requirements_pending_verification}, {@code
               * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
               * {@code unsupported_entity_type}.
               */
              @SerializedName("code")
              String code;

              /**
               * Machine-readable code explaining how to make the Capability active.
               *
               * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
               */
              @SerializedName("resolution")
              String resolution;
            }
          }
        }

        /**
         * Hash containing capabilities related to <a
         * href="https://stripe.com/api/treasury/outbound_transfers?api-version=preview">OutboundTransfers</a>.
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class OutboundTransfers extends StripeObject {
          /**
           * Can send funds from a FinancialAccount to a bank account belonging to the same user.
           */
          @SerializedName("bank_accounts")
          BankAccounts bankAccounts;

          /**
           * Can send funds from a FinancialAccount to another FinancialAccount belonging to the
           * same user.
           */
          @SerializedName("financial_accounts")
          FinancialAccounts financialAccounts;

          /**
           * Can send funds from a FinancialAccount to a bank account belonging to the same user.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class BankAccounts extends StripeObject {
            /**
             * The status of the Capability.
             *
             * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
             * {@code unsupported}.
             */
            @SerializedName("status")
            String status;

            /**
             * Additional details about the capability's status. This value is empty when {@code
             * status} is {@code active}.
             */
            @SerializedName("status_details")
            List<
                    Account.Configuration.MoneyManager.Capabilities.OutboundTransfers.BankAccounts
                        .StatusDetail>
                statusDetails;

            /**
             * For more details about StatusDetail, please refer to the <a
             * href="https://docs.stripe.com/api">API Reference.</a>
             */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class StatusDetail extends StripeObject {
              /**
               * Machine-readable code explaining the reason for the Capability to be in its current
               * status.
               *
               * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
               * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
               * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
               * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
               * requirements_past_due}, {@code requirements_pending_verification}, {@code
               * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
               * {@code unsupported_entity_type}.
               */
              @SerializedName("code")
              String code;

              /**
               * Machine-readable code explaining how to make the Capability active.
               *
               * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
               */
              @SerializedName("resolution")
              String resolution;
            }
          }

          /**
           * Can send funds from a FinancialAccount to another FinancialAccount belonging to the
           * same user.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class FinancialAccounts extends StripeObject {
            /**
             * The status of the Capability.
             *
             * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
             * {@code unsupported}.
             */
            @SerializedName("status")
            String status;

            /**
             * Additional details about the capability's status. This value is empty when {@code
             * status} is {@code active}.
             */
            @SerializedName("status_details")
            List<
                    Account.Configuration.MoneyManager.Capabilities.OutboundTransfers
                        .FinancialAccounts.StatusDetail>
                statusDetails;

            /**
             * For more details about StatusDetail, please refer to the <a
             * href="https://docs.stripe.com/api">API Reference.</a>
             */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class StatusDetail extends StripeObject {
              /**
               * Machine-readable code explaining the reason for the Capability to be in its current
               * status.
               *
               * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
               * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
               * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
               * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
               * requirements_past_due}, {@code requirements_pending_verification}, {@code
               * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
               * {@code unsupported_entity_type}.
               */
              @SerializedName("code")
              String code;

              /**
               * Machine-readable code explaining how to make the Capability active.
               *
               * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
               */
              @SerializedName("resolution")
              String resolution;
            }
          }
        }

        /** Hash containing capabilities related to ReceivedCredits. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class ReceivedCredits extends StripeObject {
          /**
           * Can receive credits to a bank-account like financial address to credit a
           * FinancialAccount.
           */
          @SerializedName("bank_accounts")
          BankAccounts bankAccounts;

          /**
           * Can receive credits to a bank-account like financial address to credit a
           * FinancialAccount.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class BankAccounts extends StripeObject {
            /**
             * The status of the Capability.
             *
             * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
             * {@code unsupported}.
             */
            @SerializedName("status")
            String status;

            /**
             * Additional details about the capability's status. This value is empty when {@code
             * status} is {@code active}.
             */
            @SerializedName("status_details")
            List<
                    Account.Configuration.MoneyManager.Capabilities.ReceivedCredits.BankAccounts
                        .StatusDetail>
                statusDetails;

            /**
             * For more details about StatusDetail, please refer to the <a
             * href="https://docs.stripe.com/api">API Reference.</a>
             */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class StatusDetail extends StripeObject {
              /**
               * Machine-readable code explaining the reason for the Capability to be in its current
               * status.
               *
               * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
               * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
               * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
               * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
               * requirements_past_due}, {@code requirements_pending_verification}, {@code
               * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
               * {@code unsupported_entity_type}.
               */
              @SerializedName("code")
              String code;

              /**
               * Machine-readable code explaining how to make the Capability active.
               *
               * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
               */
              @SerializedName("resolution")
              String resolution;
            }
          }
        }

        /** Hash containing capabilities related to ReceivedDebits. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class ReceivedDebits extends StripeObject {
          /** Can receive debits to a FinancialAccount from a bank account. */
          @SerializedName("bank_accounts")
          BankAccounts bankAccounts;

          /** Can receive debits to a FinancialAccount from a bank account. */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class BankAccounts extends StripeObject {
            /**
             * The status of the Capability.
             *
             * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
             * {@code unsupported}.
             */
            @SerializedName("status")
            String status;

            /**
             * Additional details about the capability's status. This value is empty when {@code
             * status} is {@code active}.
             */
            @SerializedName("status_details")
            List<
                    Account.Configuration.MoneyManager.Capabilities.ReceivedDebits.BankAccounts
                        .StatusDetail>
                statusDetails;

            /**
             * For more details about StatusDetail, please refer to the <a
             * href="https://docs.stripe.com/api">API Reference.</a>
             */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class StatusDetail extends StripeObject {
              /**
               * Machine-readable code explaining the reason for the Capability to be in its current
               * status.
               *
               * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
               * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
               * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
               * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
               * requirements_past_due}, {@code requirements_pending_verification}, {@code
               * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
               * {@code unsupported_entity_type}.
               */
              @SerializedName("code")
              String code;

              /**
               * Machine-readable code explaining how to make the Capability active.
               *
               * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
               */
              @SerializedName("resolution")
              String resolution;
            }
          }
        }
      }
    }

    /** The Recipient Configuration allows the Account to receive funds from you. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Recipient extends StripeObject {
      /**
       * Indicates whether the recipient configuration is active. You can deactivate or reactivate
       * the recipient configuration by updating this property. Deactivating the configuration by
       * setting this value to false unrequest all capabilities within the configuration. It will
       * not delete any of the configuration's other properties.
       */
      @SerializedName("applied")
      Boolean applied;

      /** Capabilities that have been requested on the Recipient Configuration. */
      @SerializedName("capabilities")
      Capabilities capabilities;

      /** Capabilities that have been requested on the Recipient Configuration. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Capabilities extends StripeObject {
        /** Capabilities that enable OutboundPayments to a bank account linked to this Account. */
        @SerializedName("bank_accounts")
        BankAccounts bankAccounts;

        /** Enables this Account to receive OutboundPayments to a linked debit card. */
        @SerializedName("cards")
        Cards cards;

        /** Enables this Account to receive OutboundPayments to a linked crypto wallet. */
        @SerializedName("crypto_wallets")
        CryptoWallets cryptoWallets;

        /** Capabilities that enable the recipient to manage their Stripe Balance (/v1/balance). */
        @SerializedName("stripe_balance")
        StripeBalance stripeBalance;

        /** Capabilities that enable OutboundPayments to a bank account linked to this Account. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class BankAccounts extends StripeObject {
          /**
           * Enables this Account to receive OutboundPayments to linked bank accounts over ACH
           * rails.
           */
          @SerializedName("ach")
          Ach ach;

          /**
           * Enables this Account to receive OutboundPayments to linked bank accounts over Fedwire
           * or CHIPS.
           */
          @SerializedName("fedwire")
          Fedwire fedwire;

          /**
           * Enables this Account to receive OutboundPayments to linked bank accounts over FPS
           * rails.
           */
          @SerializedName("fps")
          Fps fps;

          /**
           * Enables this Account to receive OutboundPayments to linked bank accounts over local
           * networks.
           */
          @SerializedName("local")
          Local local;

          /**
           * Enables this Account to receive OutboundPayments to linked bank accounts over RTP
           * rails.
           */
          @SerializedName("rtp")
          Rtp rtp;

          /**
           * Enables this Account to receive OutboundPayments to linked bank accounts over SEPA
           * rails.
           */
          @SerializedName("sepa")
          Sepa sepa;

          /**
           * Enables this Account to receive OutboundPayments to linked bank accounts over SEPA
           * instant (real time) rails.
           */
          @SerializedName("sepa_instant")
          SepaInstant sepaInstant;

          /**
           * Enables this Account to receive OutboundPayments to linked bank accounts over SWIFT.
           */
          @SerializedName("swift")
          Swift swift;

          /**
           * Enables this Account to receive OutboundPayments to linked bank accounts over ACH
           * rails.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Ach extends StripeObject {
            /**
             * The status of the Capability.
             *
             * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
             * {@code unsupported}.
             */
            @SerializedName("status")
            String status;

            /**
             * Additional details about the capability's status. This value is empty when {@code
             * status} is {@code active}.
             */
            @SerializedName("status_details")
            List<Account.Configuration.Recipient.Capabilities.BankAccounts.Ach.StatusDetail>
                statusDetails;

            /**
             * For more details about StatusDetail, please refer to the <a
             * href="https://docs.stripe.com/api">API Reference.</a>
             */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class StatusDetail extends StripeObject {
              /**
               * Machine-readable code explaining the reason for the Capability to be in its current
               * status.
               *
               * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
               * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
               * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
               * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
               * requirements_past_due}, {@code requirements_pending_verification}, {@code
               * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
               * {@code unsupported_entity_type}.
               */
              @SerializedName("code")
              String code;

              /**
               * Machine-readable code explaining how to make the Capability active.
               *
               * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
               */
              @SerializedName("resolution")
              String resolution;
            }
          }

          /**
           * Enables this Account to receive OutboundPayments to linked bank accounts over Fedwire
           * or CHIPS.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Fedwire extends StripeObject {
            /**
             * The status of the Capability.
             *
             * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
             * {@code unsupported}.
             */
            @SerializedName("status")
            String status;

            /**
             * Additional details about the capability's status. This value is empty when {@code
             * status} is {@code active}.
             */
            @SerializedName("status_details")
            List<Account.Configuration.Recipient.Capabilities.BankAccounts.Fedwire.StatusDetail>
                statusDetails;

            /**
             * For more details about StatusDetail, please refer to the <a
             * href="https://docs.stripe.com/api">API Reference.</a>
             */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class StatusDetail extends StripeObject {
              /**
               * Machine-readable code explaining the reason for the Capability to be in its current
               * status.
               *
               * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
               * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
               * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
               * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
               * requirements_past_due}, {@code requirements_pending_verification}, {@code
               * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
               * {@code unsupported_entity_type}.
               */
              @SerializedName("code")
              String code;

              /**
               * Machine-readable code explaining how to make the Capability active.
               *
               * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
               */
              @SerializedName("resolution")
              String resolution;
            }
          }

          /**
           * Enables this Account to receive OutboundPayments to linked bank accounts over FPS
           * rails.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Fps extends StripeObject {
            /**
             * The status of the Capability.
             *
             * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
             * {@code unsupported}.
             */
            @SerializedName("status")
            String status;

            /**
             * Additional details about the capability's status. This value is empty when {@code
             * status} is {@code active}.
             */
            @SerializedName("status_details")
            List<Account.Configuration.Recipient.Capabilities.BankAccounts.Fps.StatusDetail>
                statusDetails;

            /**
             * For more details about StatusDetail, please refer to the <a
             * href="https://docs.stripe.com/api">API Reference.</a>
             */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class StatusDetail extends StripeObject {
              /**
               * Machine-readable code explaining the reason for the Capability to be in its current
               * status.
               *
               * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
               * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
               * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
               * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
               * requirements_past_due}, {@code requirements_pending_verification}, {@code
               * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
               * {@code unsupported_entity_type}.
               */
              @SerializedName("code")
              String code;

              /**
               * Machine-readable code explaining how to make the Capability active.
               *
               * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
               */
              @SerializedName("resolution")
              String resolution;
            }
          }

          /**
           * Enables this Account to receive OutboundPayments to linked bank accounts over local
           * networks.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Local extends StripeObject {
            /**
             * The status of the Capability.
             *
             * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
             * {@code unsupported}.
             */
            @SerializedName("status")
            String status;

            /**
             * Additional details about the capability's status. This value is empty when {@code
             * status} is {@code active}.
             */
            @SerializedName("status_details")
            List<Account.Configuration.Recipient.Capabilities.BankAccounts.Local.StatusDetail>
                statusDetails;

            /**
             * For more details about StatusDetail, please refer to the <a
             * href="https://docs.stripe.com/api">API Reference.</a>
             */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class StatusDetail extends StripeObject {
              /**
               * Machine-readable code explaining the reason for the Capability to be in its current
               * status.
               *
               * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
               * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
               * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
               * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
               * requirements_past_due}, {@code requirements_pending_verification}, {@code
               * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
               * {@code unsupported_entity_type}.
               */
              @SerializedName("code")
              String code;

              /**
               * Machine-readable code explaining how to make the Capability active.
               *
               * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
               */
              @SerializedName("resolution")
              String resolution;
            }
          }

          /**
           * Enables this Account to receive OutboundPayments to linked bank accounts over RTP
           * rails.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Rtp extends StripeObject {
            /**
             * The status of the Capability.
             *
             * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
             * {@code unsupported}.
             */
            @SerializedName("status")
            String status;

            /**
             * Additional details about the capability's status. This value is empty when {@code
             * status} is {@code active}.
             */
            @SerializedName("status_details")
            List<Account.Configuration.Recipient.Capabilities.BankAccounts.Rtp.StatusDetail>
                statusDetails;

            /**
             * For more details about StatusDetail, please refer to the <a
             * href="https://docs.stripe.com/api">API Reference.</a>
             */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class StatusDetail extends StripeObject {
              /**
               * Machine-readable code explaining the reason for the Capability to be in its current
               * status.
               *
               * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
               * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
               * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
               * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
               * requirements_past_due}, {@code requirements_pending_verification}, {@code
               * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
               * {@code unsupported_entity_type}.
               */
              @SerializedName("code")
              String code;

              /**
               * Machine-readable code explaining how to make the Capability active.
               *
               * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
               */
              @SerializedName("resolution")
              String resolution;
            }
          }

          /**
           * Enables this Account to receive OutboundPayments to linked bank accounts over SEPA
           * rails.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Sepa extends StripeObject {
            /**
             * The status of the Capability.
             *
             * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
             * {@code unsupported}.
             */
            @SerializedName("status")
            String status;

            /**
             * Additional details about the capability's status. This value is empty when {@code
             * status} is {@code active}.
             */
            @SerializedName("status_details")
            List<Account.Configuration.Recipient.Capabilities.BankAccounts.Sepa.StatusDetail>
                statusDetails;

            /**
             * For more details about StatusDetail, please refer to the <a
             * href="https://docs.stripe.com/api">API Reference.</a>
             */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class StatusDetail extends StripeObject {
              /**
               * Machine-readable code explaining the reason for the Capability to be in its current
               * status.
               *
               * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
               * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
               * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
               * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
               * requirements_past_due}, {@code requirements_pending_verification}, {@code
               * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
               * {@code unsupported_entity_type}.
               */
              @SerializedName("code")
              String code;

              /**
               * Machine-readable code explaining how to make the Capability active.
               *
               * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
               */
              @SerializedName("resolution")
              String resolution;
            }
          }

          /**
           * Enables this Account to receive OutboundPayments to linked bank accounts over SEPA
           * instant (real time) rails.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class SepaInstant extends StripeObject {
            /**
             * The status of the Capability.
             *
             * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
             * {@code unsupported}.
             */
            @SerializedName("status")
            String status;

            /**
             * Additional details about the capability's status. This value is empty when {@code
             * status} is {@code active}.
             */
            @SerializedName("status_details")
            List<Account.Configuration.Recipient.Capabilities.BankAccounts.SepaInstant.StatusDetail>
                statusDetails;

            /**
             * For more details about StatusDetail, please refer to the <a
             * href="https://docs.stripe.com/api">API Reference.</a>
             */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class StatusDetail extends StripeObject {
              /**
               * Machine-readable code explaining the reason for the Capability to be in its current
               * status.
               *
               * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
               * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
               * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
               * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
               * requirements_past_due}, {@code requirements_pending_verification}, {@code
               * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
               * {@code unsupported_entity_type}.
               */
              @SerializedName("code")
              String code;

              /**
               * Machine-readable code explaining how to make the Capability active.
               *
               * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
               */
              @SerializedName("resolution")
              String resolution;
            }
          }

          /**
           * Enables this Account to receive OutboundPayments to linked bank accounts over SWIFT.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Swift extends StripeObject {
            /**
             * The status of the Capability.
             *
             * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
             * {@code unsupported}.
             */
            @SerializedName("status")
            String status;

            /**
             * Additional details about the capability's status. This value is empty when {@code
             * status} is {@code active}.
             */
            @SerializedName("status_details")
            List<Account.Configuration.Recipient.Capabilities.BankAccounts.Swift.StatusDetail>
                statusDetails;

            /**
             * For more details about StatusDetail, please refer to the <a
             * href="https://docs.stripe.com/api">API Reference.</a>
             */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class StatusDetail extends StripeObject {
              /**
               * Machine-readable code explaining the reason for the Capability to be in its current
               * status.
               *
               * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
               * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
               * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
               * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
               * requirements_past_due}, {@code requirements_pending_verification}, {@code
               * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
               * {@code unsupported_entity_type}.
               */
              @SerializedName("code")
              String code;

              /**
               * Machine-readable code explaining how to make the Capability active.
               *
               * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
               */
              @SerializedName("resolution")
              String resolution;
            }
          }
        }

        /** Enables this Account to receive OutboundPayments to a linked debit card. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Cards extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Recipient.Capabilities.Cards.StatusDetail> statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Enables this Account to receive OutboundPayments to a linked crypto wallet. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class CryptoWallets extends StripeObject {
          /**
           * The status of the Capability.
           *
           * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
           * {@code unsupported}.
           */
          @SerializedName("status")
          String status;

          /**
           * Additional details about the capability's status. This value is empty when {@code
           * status} is {@code active}.
           */
          @SerializedName("status_details")
          List<Account.Configuration.Recipient.Capabilities.CryptoWallets.StatusDetail>
              statusDetails;

          /**
           * For more details about StatusDetail, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StatusDetail extends StripeObject {
            /**
             * Machine-readable code explaining the reason for the Capability to be in its current
             * status.
             *
             * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
             * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
             * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
             * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
             * requirements_past_due}, {@code requirements_pending_verification}, {@code
             * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
             * {@code unsupported_entity_type}.
             */
            @SerializedName("code")
            String code;

            /**
             * Machine-readable code explaining how to make the Capability active.
             *
             * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
             */
            @SerializedName("resolution")
            String resolution;
          }
        }

        /** Capabilities that enable the recipient to manage their Stripe Balance (/v1/balance). */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class StripeBalance extends StripeObject {
          /** Enables this Account to complete payouts from their Stripe Balance (/v1/balance). */
          @SerializedName("payouts")
          Payouts payouts;

          /**
           * Enables this Account to receive /v1/transfers into their Stripe Balance (/v1/balance).
           * Use this capability if the Account will not be the Merchant of Record, like with
           * Separate Charges &amp; Transfers, or Destination Charges without on_behalf_of set.
           */
          @SerializedName("stripe_transfers")
          StripeTransfers stripeTransfers;

          /** Enables this Account to complete payouts from their Stripe Balance (/v1/balance). */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Payouts extends StripeObject {
            /**
             * The status of the Capability.
             *
             * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
             * {@code unsupported}.
             */
            @SerializedName("status")
            String status;

            /**
             * Additional details about the capability's status. This value is empty when {@code
             * status} is {@code active}.
             */
            @SerializedName("status_details")
            List<Account.Configuration.Recipient.Capabilities.StripeBalance.Payouts.StatusDetail>
                statusDetails;

            /**
             * For more details about StatusDetail, please refer to the <a
             * href="https://docs.stripe.com/api">API Reference.</a>
             */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class StatusDetail extends StripeObject {
              /**
               * Machine-readable code explaining the reason for the Capability to be in its current
               * status.
               *
               * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
               * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
               * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
               * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
               * requirements_past_due}, {@code requirements_pending_verification}, {@code
               * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
               * {@code unsupported_entity_type}.
               */
              @SerializedName("code")
              String code;

              /**
               * Machine-readable code explaining how to make the Capability active.
               *
               * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
               */
              @SerializedName("resolution")
              String resolution;
            }
          }

          /**
           * Enables this Account to receive /v1/transfers into their Stripe Balance (/v1/balance).
           * Use this capability if the Account will not be the Merchant of Record, like with
           * Separate Charges &amp; Transfers, or Destination Charges without on_behalf_of set.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class StripeTransfers extends StripeObject {
            /**
             * The status of the Capability.
             *
             * <p>One of {@code active}, {@code pending}, {@code rejected}, {@code restricted}, or
             * {@code unsupported}.
             */
            @SerializedName("status")
            String status;

            /**
             * Additional details about the capability's status. This value is empty when {@code
             * status} is {@code active}.
             */
            @SerializedName("status_details")
            List<
                    Account.Configuration.Recipient.Capabilities.StripeBalance.StripeTransfers
                        .StatusDetail>
                statusDetails;

            /**
             * For more details about StatusDetail, please refer to the <a
             * href="https://docs.stripe.com/api">API Reference.</a>
             */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class StatusDetail extends StripeObject {
              /**
               * Machine-readable code explaining the reason for the Capability to be in its current
               * status.
               *
               * <p>One of {@code determining_status}, {@code rejected_fraud}, {@code
               * rejected_incomplete_verification}, {@code rejected_listed}, {@code rejected_other},
               * {@code rejected_platform_fraud}, {@code rejected_platform_other}, {@code
               * rejected_platform_terms_of_service}, {@code rejected_terms_of_service}, {@code
               * requirements_past_due}, {@code requirements_pending_verification}, {@code
               * restricted_other}, {@code unsupported_business}, {@code unsupported_country}, or
               * {@code unsupported_entity_type}.
               */
              @SerializedName("code")
              String code;

              /**
               * Machine-readable code explaining how to make the Capability active.
               *
               * <p>One of {@code contact_stripe}, {@code no_resolution}, or {@code provide_info}.
               */
              @SerializedName("resolution")
              String resolution;
            }
          }
        }
      }
    }
  }

  /** Default values for settings shared across Account configurations. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Defaults extends StripeObject {
    /**
     * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency
     * code</a>, in lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported
     * currency</a>.
     */
    @SerializedName("currency")
    String currency;

    /** The Account's preferred locales (languages), ordered by preference. */
    @SerializedName("locales")
    List<String> locales;

    /**
     * Default payout methods per currency. Keys are three-letter <a
     * href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency codes</a>, in lowercase.
     * Values are v2 Payout Method IDs.
     */
    @SerializedName("payout_methods")
    Map<String, String> payoutMethods;

    /** Account profile information. */
    @SerializedName("profile")
    Profile profile;

    /** Default responsibilities held by either Stripe or the platform. */
    @SerializedName("responsibilities")
    Responsibilities responsibilities;

    /**
     * The Account's local timezone. A list of possible time zone values is maintained at the <a
     * href="https://www.iana.org/time-zones">IANA Time Zone Database</a>.
     */
    @SerializedName("timezone")
    String timezone;

    /** Account profile information. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Profile extends StripeObject {
      /** The business's publicly-available website. */
      @SerializedName("business_url")
      String businessUrl;

      /** The customer-facing business name. */
      @SerializedName("doing_business_as")
      String doingBusinessAs;

      /**
       * Internal-only description of the product sold or service provided by the business. It's
       * used by Stripe for risk and underwriting purposes.
       */
      @SerializedName("product_description")
      String productDescription;
    }

    /** Default responsibilities held by either Stripe or the platform. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Responsibilities extends StripeObject {
      /**
       * The application that controls this account, relative to the caller. Null when no
       * application controls the account.
       *
       * <p>One of {@code other}, or {@code self}.
       */
      @SerializedName("application_controller")
      String applicationController;

      /**
       * Controls who pays Stripe fees for direct charges and other pricing-control-eligible Stripe
       * products. For new integrations, setting {@code losses_collector=application} requires
       * {@code fees_collector=application}; legacy Custom and Express accounts can also use {@code
       * application_custom} or {@code application_express}. For destination charges and separate
       * charges and transfers, Stripe bills the platform regardless of this setting. Learn more
       * about <a href="https://docs.stripe.com/connect/direct-charges-fee-payer-behavior">fee
       * behavior on connected accounts</a>, including application fees and pricing considerations.
       *
       * <p>One of {@code application}, {@code application_custom}, {@code application_express}, or
       * {@code stripe}.
       */
      @SerializedName("fees_collector")
      String feesCollector;

      /**
       * Controls who is responsible for payment-related negative balances on this account. The
       * platform remains liable for negative balances on its own account. To use Stripe negative
       * balance liability, your integration must meet <a
       * href="https://docs.stripe.com/connect/risk-management/managed-risk">Managed Risk
       * requirements</a>.
       *
       * <p>One of {@code application}, or {@code stripe}.
       */
      @SerializedName("losses_collector")
      String lossesCollector;

      /**
       * A value indicating responsibility for collecting requirements on this account.
       *
       * <p>One of {@code application}, or {@code stripe}.
       */
      @SerializedName("requirements_collector")
      String requirementsCollector;
    }
  }

  /**
   * Information about the future requirements for the Account that will eventually come into
   * effect, including what information needs to be collected, and by when.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class FutureRequirements extends StripeObject {
    /**
     * A list of alternative sets of requirements that can be provided in lieu of requirements in
     * {@code entries}.
     */
    @SerializedName("alternatives")
    List<Account.FutureRequirements.Alternative> alternatives;

    /** A list of requirements for the Account. */
    @SerializedName("entries")
    List<Account.FutureRequirements.Entry> entries;

    /** The time at which the future requirements become effective. */
    @SerializedName("minimum_transition_date")
    Instant minimumTransitionDate;

    /** An object containing an overview of requirements for the Account. */
    @SerializedName("summary")
    Summary summary;

    /**
     * For more details about Alternative, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Alternative extends StripeObject {
      /**
       * The alternative sets of requirements that can be provided. Providing every entry in any one
       * of these options resolves all of the requirements in {@code original_entries}.
       */
      @SerializedName("options")
      List<Account.FutureRequirements.Alternative.Option> options;

      /**
       * The requirements that can be satisfied either directly, or by providing every entry in any
       * one of {@code options}.
       */
      @SerializedName("original_entries")
      List<Account.FutureRequirements.Alternative.OriginalEntry> originalEntries;

      /**
       * For more details about Option, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Option extends StripeObject {
        /** The requirements that must all be provided to satisfy this option. */
        @SerializedName("entries")
        List<Account.FutureRequirements.Alternative.Option.Entry> entries;

        /**
         * For more details about Entry, please refer to the <a
         * href="https://docs.stripe.com/api">API Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Entry extends StripeObject {
          /**
           * Indicates whether the user or Stripe is currently responsible for taking action on the
           * requirement. Value can be {@code user} or {@code stripe}.
           *
           * <p>One of {@code stripe}, or {@code user}.
           */
          @SerializedName("awaiting_action_from")
          String awaitingActionFrom;

          /** Machine-readable string describing the requirement. */
          @SerializedName("description")
          String description;

          /**
           * Descriptions of why the requirement must be collected, or why the collected information
           * isn't satisfactory to Stripe.
           */
          @SerializedName("errors")
          List<Account.FutureRequirements.Alternative.Option.Entry.Errors> errors;

          /** A reference to the location of the requirement. */
          @SerializedName("reference")
          Reference reference;

          /**
           * For more details about Errors, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Errors extends StripeObject {
            /**
             * Machine-readable code describing the error.
             *
             * <p>One of {@code invalid_address_city_state_postal_code}, {@code
             * invalid_address_cmra_address}, {@code invalid_address_crypto_regulated_state}, {@code
             * invalid_address_highway_contract_box}, {@code invalid_address_private_mailbox},
             * {@code invalid_address_registered_agent_address}, {@code
             * invalid_business_profile_name}, {@code invalid_business_profile_name_denylisted},
             * {@code invalid_company_name_denylisted}, {@code invalid_dob_age_over_maximum}, {@code
             * invalid_dob_age_under_18}, {@code invalid_dob_age_under_minimum}, {@code
             * invalid_product_description_length}, {@code invalid_product_description_url_match},
             * {@code invalid_representative_country}, {@code
             * invalid_statement_descriptor_business_mismatch}, {@code
             * invalid_statement_descriptor_denylisted}, {@code
             * invalid_statement_descriptor_length}, {@code
             * invalid_statement_descriptor_prefix_denylisted}, {@code
             * invalid_statement_descriptor_prefix_mismatch}, {@code invalid_street_address}, {@code
             * invalid_tax_id}, {@code invalid_tax_id_format}, {@code invalid_tos_acceptance},
             * {@code invalid_url_denylisted}, {@code invalid_url_format}, {@code
             * invalid_url_website_business_information_mismatch}, {@code
             * invalid_url_website_empty}, {@code invalid_url_website_inaccessible}, {@code
             * invalid_url_website_inaccessible_geoblocked}, {@code
             * invalid_url_website_inaccessible_password_protected}, {@code
             * invalid_url_website_incomplete}, {@code
             * invalid_url_website_incomplete_cancellation_policy}, {@code
             * invalid_url_website_incomplete_customer_service_details}, {@code
             * invalid_url_website_incomplete_legal_restrictions}, {@code
             * invalid_url_website_incomplete_refund_policy}, {@code
             * invalid_url_website_incomplete_return_policy}, {@code
             * invalid_url_website_incomplete_terms_and_conditions}, {@code
             * invalid_url_website_incomplete_under_construction}, {@code
             * invalid_url_website_other}, {@code invalid_url_web_presence_detected}, {@code
             * invalid_value_other}, {@code unresolvable_ip_address}, {@code
             * unresolvable_postal_code}, {@code verification_data_not_found}, {@code
             * verification_directors_mismatch}, {@code verification_document_address_mismatch},
             * {@code verification_document_address_missing}, {@code verification_document_corrupt},
             * {@code verification_document_country_not_supported}, {@code
             * verification_document_directors_mismatch}, {@code
             * verification_document_dob_mismatch}, {@code verification_document_duplicate_type},
             * {@code verification_document_expired}, {@code verification_document_failed_copy},
             * {@code verification_document_failed_greyscale}, {@code
             * verification_document_failed_other}, {@code verification_document_failed_test_mode},
             * {@code verification_document_fraudulent}, {@code
             * verification_document_id_number_mismatch}, {@code
             * verification_document_id_number_missing}, {@code verification_document_incomplete},
             * {@code verification_document_invalid}, {@code
             * verification_document_issue_or_expiry_date_missing}, {@code
             * verification_document_manipulated}, {@code verification_document_missing_back},
             * {@code verification_document_missing_front}, {@code
             * verification_document_name_mismatch}, {@code verification_document_name_missing},
             * {@code verification_document_nationality_mismatch}, {@code
             * verification_document_not_readable}, {@code verification_document_not_signed}, {@code
             * verification_document_not_uploaded}, {@code verification_document_photo_mismatch},
             * {@code verification_document_too_large}, {@code
             * verification_document_type_not_supported}, {@code verification_extraneous_directors},
             * {@code verification_failed_address_match}, {@code
             * verification_failed_business_iec_number}, {@code verification_failed_document_match},
             * {@code verification_failed_id_number_match}, {@code
             * verification_failed_keyed_identity}, {@code verification_failed_keyed_match}, {@code
             * verification_failed_name_match}, {@code verification_failed_other}, {@code
             * verification_failed_representative_authority}, {@code
             * verification_failed_residential_address}, {@code verification_failed_tax_id_match},
             * {@code verification_failed_tax_id_not_issued}, {@code
             * verification_missing_directors}, {@code verification_missing_executives}, {@code
             * verification_missing_owners}, {@code verification_relationships_not_found}, {@code
             * verification_requires_additional_memorandum_of_associations}, {@code
             * verification_requires_additional_proof_of_registration}, {@code
             * verification_selfie_document_missing_photo}, {@code
             * verification_selfie_face_mismatch}, {@code verification_selfie_manipulated}, {@code
             * verification_selfie_unverified_other}, {@code verification_supportability}, or {@code
             * verification_token_stale}.
             */
            @SerializedName("code")
            String code;

            /** Human-readable description of the error. */
            @SerializedName("description")
            String description;
          }

          /** A reference to the location of the requirement. */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Reference extends StripeObject {
            /** If {@code inquiry} is the type, the inquiry token. */
            @SerializedName("inquiry")
            String inquiry;

            /**
             * If the type is an API resource, such as {@code person} or {@code payment_method}, the
             * ID of that resource.
             */
            @SerializedName("resource")
            String resource;

            /**
             * The type of the reference. If the type is &quot;inquiry&quot;, the inquiry token can
             * be found in the &quot;inquiry&quot; field. Otherwise the type is an API resource, the
             * token for which can be found in the &quot;resource&quot; field.
             *
             * <p>One of {@code inquiry}, {@code payment_method}, or {@code person}.
             */
            @SerializedName("type")
            String type;
          }
        }
      }

      /**
       * For more details about OriginalEntry, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class OriginalEntry extends StripeObject {
        /** Machine-readable string describing the requirement. */
        @SerializedName("description")
        String description;

        /** A reference to the location of the requirement. */
        @SerializedName("reference")
        Reference reference;

        /** A reference to the location of the requirement. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Reference extends StripeObject {
          /** If {@code inquiry} is the type, the inquiry token. */
          @SerializedName("inquiry")
          String inquiry;

          /**
           * If the type is an API resource, such as {@code person} or {@code payment_method}, the
           * ID of that resource.
           */
          @SerializedName("resource")
          String resource;

          /**
           * The type of the reference. If the type is &quot;inquiry&quot;, the inquiry token can be
           * found in the &quot;inquiry&quot; field. Otherwise the type is an API resource, the
           * token for which can be found in the &quot;resource&quot; field.
           *
           * <p>One of {@code inquiry}, {@code payment_method}, or {@code person}.
           */
          @SerializedName("type")
          String type;
        }
      }
    }

    /**
     * For more details about Entry, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Entry extends StripeObject {
      /**
       * Indicates whether the user or Stripe is currently responsible for taking action on the
       * requirement. Value can be {@code user} or {@code stripe}.
       *
       * <p>One of {@code stripe}, or {@code user}.
       */
      @SerializedName("awaiting_action_from")
      String awaitingActionFrom;

      /** Machine-readable string describing the requirement. */
      @SerializedName("description")
      String description;

      /**
       * Descriptions of why the requirement must be collected, or why the collected information
       * isn't satisfactory to Stripe.
       */
      @SerializedName("errors")
      List<Account.FutureRequirements.Entry.Errors> errors;

      /**
       * A hash describing the impact of not collecting the requirement, or Stripe not being able to
       * verify the collected information.
       */
      @SerializedName("impact")
      Impact impact;

      /** The soonest point when the account will be impacted by not providing the requirement. */
      @SerializedName("minimum_deadline")
      MinimumDeadline minimumDeadline;

      /** A reference to the location of the requirement. */
      @SerializedName("reference")
      Reference reference;

      /** A list of reasons why Stripe is collecting the requirement. */
      @SerializedName("requested_reasons")
      List<Account.FutureRequirements.Entry.RequestedReason> requestedReasons;

      /**
       * For more details about Errors, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Errors extends StripeObject {
        /**
         * Machine-readable code describing the error.
         *
         * <p>One of {@code invalid_address_city_state_postal_code}, {@code
         * invalid_address_cmra_address}, {@code invalid_address_crypto_regulated_state}, {@code
         * invalid_address_highway_contract_box}, {@code invalid_address_private_mailbox}, {@code
         * invalid_address_registered_agent_address}, {@code invalid_business_profile_name}, {@code
         * invalid_business_profile_name_denylisted}, {@code invalid_company_name_denylisted},
         * {@code invalid_dob_age_over_maximum}, {@code invalid_dob_age_under_18}, {@code
         * invalid_dob_age_under_minimum}, {@code invalid_product_description_length}, {@code
         * invalid_product_description_url_match}, {@code invalid_representative_country}, {@code
         * invalid_statement_descriptor_business_mismatch}, {@code
         * invalid_statement_descriptor_denylisted}, {@code invalid_statement_descriptor_length},
         * {@code invalid_statement_descriptor_prefix_denylisted}, {@code
         * invalid_statement_descriptor_prefix_mismatch}, {@code invalid_street_address}, {@code
         * invalid_tax_id}, {@code invalid_tax_id_format}, {@code invalid_tos_acceptance}, {@code
         * invalid_url_denylisted}, {@code invalid_url_format}, {@code
         * invalid_url_website_business_information_mismatch}, {@code invalid_url_website_empty},
         * {@code invalid_url_website_inaccessible}, {@code
         * invalid_url_website_inaccessible_geoblocked}, {@code
         * invalid_url_website_inaccessible_password_protected}, {@code
         * invalid_url_website_incomplete}, {@code
         * invalid_url_website_incomplete_cancellation_policy}, {@code
         * invalid_url_website_incomplete_customer_service_details}, {@code
         * invalid_url_website_incomplete_legal_restrictions}, {@code
         * invalid_url_website_incomplete_refund_policy}, {@code
         * invalid_url_website_incomplete_return_policy}, {@code
         * invalid_url_website_incomplete_terms_and_conditions}, {@code
         * invalid_url_website_incomplete_under_construction}, {@code invalid_url_website_other},
         * {@code invalid_url_web_presence_detected}, {@code invalid_value_other}, {@code
         * unresolvable_ip_address}, {@code unresolvable_postal_code}, {@code
         * verification_data_not_found}, {@code verification_directors_mismatch}, {@code
         * verification_document_address_mismatch}, {@code verification_document_address_missing},
         * {@code verification_document_corrupt}, {@code
         * verification_document_country_not_supported}, {@code
         * verification_document_directors_mismatch}, {@code verification_document_dob_mismatch},
         * {@code verification_document_duplicate_type}, {@code verification_document_expired},
         * {@code verification_document_failed_copy}, {@code
         * verification_document_failed_greyscale}, {@code verification_document_failed_other},
         * {@code verification_document_failed_test_mode}, {@code verification_document_fraudulent},
         * {@code verification_document_id_number_mismatch}, {@code
         * verification_document_id_number_missing}, {@code verification_document_incomplete},
         * {@code verification_document_invalid}, {@code
         * verification_document_issue_or_expiry_date_missing}, {@code
         * verification_document_manipulated}, {@code verification_document_missing_back}, {@code
         * verification_document_missing_front}, {@code verification_document_name_mismatch}, {@code
         * verification_document_name_missing}, {@code verification_document_nationality_mismatch},
         * {@code verification_document_not_readable}, {@code verification_document_not_signed},
         * {@code verification_document_not_uploaded}, {@code verification_document_photo_mismatch},
         * {@code verification_document_too_large}, {@code
         * verification_document_type_not_supported}, {@code verification_extraneous_directors},
         * {@code verification_failed_address_match}, {@code
         * verification_failed_business_iec_number}, {@code verification_failed_document_match},
         * {@code verification_failed_id_number_match}, {@code verification_failed_keyed_identity},
         * {@code verification_failed_keyed_match}, {@code verification_failed_name_match}, {@code
         * verification_failed_other}, {@code verification_failed_representative_authority}, {@code
         * verification_failed_residential_address}, {@code verification_failed_tax_id_match},
         * {@code verification_failed_tax_id_not_issued}, {@code verification_missing_directors},
         * {@code verification_missing_executives}, {@code verification_missing_owners}, {@code
         * verification_relationships_not_found}, {@code
         * verification_requires_additional_memorandum_of_associations}, {@code
         * verification_requires_additional_proof_of_registration}, {@code
         * verification_selfie_document_missing_photo}, {@code verification_selfie_face_mismatch},
         * {@code verification_selfie_manipulated}, {@code verification_selfie_unverified_other},
         * {@code verification_supportability}, or {@code verification_token_stale}.
         */
        @SerializedName("code")
        String code;

        /** Human-readable description of the error. */
        @SerializedName("description")
        String description;
      }

      /**
       * A hash describing the impact of not collecting the requirement, or Stripe not being able to
       * verify the collected information.
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Impact extends StripeObject {
        /**
         * The Capabilities that will be restricted if the requirement is not collected and
         * satisfactory to Stripe.
         */
        @SerializedName("restricts_capabilities")
        List<Account.FutureRequirements.Entry.Impact.RestrictsCapability> restrictsCapabilities;

        /**
         * For more details about RestrictsCapability, please refer to the <a
         * href="https://docs.stripe.com/api">API Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class RestrictsCapability extends StripeObject {
          /**
           * The name of the Capability which will be restricted.
           *
           * <p>One of {@code ach_debit_payments}, {@code acss_debit_payments}, {@code
           * affirm_payments}, {@code afterpay_clearpay_payments}, {@code alma_payments}, {@code
           * amazon_pay_payments}, {@code automatic_indirect_tax}, {@code au_becs_debit_payments},
           * {@code bacs_debit_payments}, {@code bancontact_payments}, {@code bank_accounts.ach},
           * {@code bank_accounts.fedwire}, {@code bank_accounts.fps}, {@code bank_accounts.local},
           * {@code bank_accounts.rtp}, {@code bank_accounts.sepa}, {@code
           * bank_accounts.sepa_instant}, {@code bank_accounts.swift}, {@code bank_accounts.wire},
           * {@code billie_payments}, {@code blik_payments}, {@code blik_recurring_payments}, {@code
           * boleto_payments}, {@code business_storage.inbound.eur}, {@code
           * business_storage.inbound.gbp}, {@code business_storage.inbound.usd}, {@code
           * business_storage.outbound.eur}, {@code business_storage.outbound.gbp}, {@code
           * business_storage.outbound.usd}, {@code cards}, {@code card_payments}, {@code
           * cartes_bancaires_payments}, {@code cashapp_payments}, {@code crypto_wallets}, {@code
           * eps_payments}, {@code financial_addresses.bank_accounts}, {@code fpx_payments}, {@code
           * gb_bank_transfer_payments}, {@code grabpay_payments}, {@code holds_currencies.eur},
           * {@code holds_currencies.gbp}, {@code holds_currencies.usd}, {@code ideal_payments},
           * {@code inbound_transfers.bank_accounts}, {@code jcb_payments}, {@code
           * jp_bank_transfer_payments}, {@code kakao_pay_payments}, {@code klarna_payments}, {@code
           * konbini_payments}, {@code kr_card_payments}, {@code link_payments}, {@code
           * mb_way_payments}, {@code mobilepay_payments}, {@code multibanco_payments}, {@code
           * mx_bank_transfer_payments}, {@code naver_pay_payments}, {@code
           * nz_bank_account_becs_debit_payments}, {@code outbound_payments.bank_accounts}, {@code
           * outbound_payments.cards}, {@code outbound_payments.financial_accounts}, {@code
           * outbound_transfers.bank_accounts}, {@code outbound_transfers.financial_accounts},
           * {@code oxxo_payments}, {@code p24_payments}, {@code payco_payments}, {@code
           * paynow_payments}, {@code paypay_payments}, {@code pay_by_bank_payments}, {@code
           * pix_payments}, {@code promptpay_payments}, {@code received_credits.bank_accounts},
           * {@code received_debits.bank_accounts}, {@code revolut_pay_payments}, {@code
           * samsung_pay_payments}, {@code satispay_payments}, {@code sepa_bank_transfer_payments},
           * {@code sepa_debit_payments}, {@code stripe_balance.payouts}, {@code
           * stripe_balance.stripe_transfers}, {@code swish_payments}, {@code twint_payments},
           * {@code us_bank_transfer_payments}, {@code wero_payments}, or {@code zip_payments}.
           */
          @SerializedName("capability")
          String capability;

          /**
           * The configuration which specifies the Capability which will be restricted.
           *
           * <p>One of {@code customer}, {@code merchant}, {@code money_manager}, {@code recipient},
           * or {@code storer}.
           */
          @SerializedName("configuration")
          String configuration;

          /**
           * Details about when in the account lifecycle the requirement must be collected by the
           * avoid the Capability restriction.
           */
          @SerializedName("deadline")
          Deadline deadline;

          /**
           * Details about when in the account lifecycle the requirement must be collected by the
           * avoid the Capability restriction.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Deadline extends StripeObject {
            /**
             * The current status of the requirement's impact.
             *
             * <p>One of {@code currently_due}, {@code eventually_due}, or {@code past_due}.
             */
            @SerializedName("status")
            String status;
          }
        }
      }

      /** The soonest point when the account will be impacted by not providing the requirement. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class MinimumDeadline extends StripeObject {
        /**
         * The current status of the requirement's impact.
         *
         * <p>One of {@code currently_due}, {@code eventually_due}, or {@code past_due}.
         */
        @SerializedName("status")
        String status;
      }

      /** A reference to the location of the requirement. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Reference extends StripeObject {
        /** If {@code inquiry} is the type, the inquiry token. */
        @SerializedName("inquiry")
        String inquiry;

        /**
         * If the type is an API resource, such as {@code person} or {@code payment_method}, the ID
         * of that resource.
         */
        @SerializedName("resource")
        String resource;

        /**
         * The type of the reference. If the type is &quot;inquiry&quot;, the inquiry token can be
         * found in the &quot;inquiry&quot; field. Otherwise the type is an API resource, the token
         * for which can be found in the &quot;resource&quot; field.
         *
         * <p>One of {@code inquiry}, {@code payment_method}, or {@code person}.
         */
        @SerializedName("type")
        String type;
      }

      /**
       * For more details about RequestedReason, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class RequestedReason extends StripeObject {
        /**
         * Machine-readable description of Stripe's reason for collecting the requirement.
         *
         * <p>One of {@code routine_onboarding}, or {@code routine_verification}.
         */
        @SerializedName("code")
        String code;
      }
    }

    /** An object containing an overview of requirements for the Account. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Summary extends StripeObject {
      /**
       * The soonest deadline across the Account's requirements: {@code status} is the strictest
       * current status of all requirements, and {@code time} is the soonest time a requirement can
       * impact the Account.
       */
      @SerializedName("minimum_deadline")
      MinimumDeadline minimumDeadline;

      /**
       * The soonest deadline across the Account's requirements: {@code status} is the strictest
       * current status of all requirements, and {@code time} is the soonest time a requirement can
       * impact the Account.
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class MinimumDeadline extends StripeObject {
        /**
         * The current strictest status of all requirements on the Account.
         *
         * <p>One of {@code currently_due}, {@code eventually_due}, or {@code past_due}.
         */
        @SerializedName("status")
        String status;

        /** The soonest RFC3339 date &amp; time UTC value a requirement can impact the Account. */
        @SerializedName("time")
        Instant time;
      }
    }
  }

  /** Information about the company, individual, and business represented by the Account. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Identity extends StripeObject {
    /**
     * Attestations from the identity's key people, e.g. owners, executives, directors,
     * representatives.
     */
    @SerializedName("attestations")
    Attestations attestations;

    /** Information about the company or business. */
    @SerializedName("business_details")
    BusinessDetails businessDetails;

    /**
     * The country in which the account holder resides, or in which the business is legally
     * established. This should be an <a href="https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2">ISO
     * 3166-1 alpha-2</a> country code.
     */
    @SerializedName("country")
    String country;

    /**
     * The entity type represented by the Account. Ensure this field is accurate before adding
     * configurations that rely on identity information, as it determines which identity fields
     * apply and how the Account is validated.
     *
     * <p>One of {@code company}, {@code government_entity}, {@code individual}, or {@code
     * non_profit}.
     */
    @SerializedName("entity_type")
    String entityType;

    /**
     * Information about the individual represented by the Account. This property is {@code null}
     * unless {@code entity_type} is set to {@code individual}.
     */
    @SerializedName("individual")
    Individual individual;

    /**
     * Attestations from the identity's key people, e.g. owners, executives, directors,
     * representatives.
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Attestations extends StripeObject {
      /**
       * This hash is used to attest that the directors information provided to Stripe is both
       * current and correct.
       */
      @SerializedName("directorship_declaration")
      DirectorshipDeclaration directorshipDeclaration;

      /**
       * This hash is used to attest that the beneficial owner information provided to Stripe is
       * both current and correct.
       */
      @SerializedName("ownership_declaration")
      OwnershipDeclaration ownershipDeclaration;

      /** Attestation that all Persons with a specific Relationship value have been provided. */
      @SerializedName("persons_provided")
      PersonsProvided personsProvided;

      /**
       * This hash is used to attest that the representative is authorized to act as the
       * representative of their legal entity.
       */
      @SerializedName("representative_declaration")
      RepresentativeDeclaration representativeDeclaration;

      /** Attestations of accepted terms of service agreements. */
      @SerializedName("terms_of_service")
      TermsOfService termsOfService;

      /**
       * This hash is used to attest that the directors information provided to Stripe is both
       * current and correct.
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class DirectorshipDeclaration extends StripeObject {
        /**
         * The time marking when the director attestation was made. Represented as a RFC 3339 date
         * &amp; time UTC value in millisecond precision, for example: 2022-09-18T13:22:18.123Z.
         */
        @SerializedName("date")
        Instant date;

        /** The IP address from which the director attestation was made. */
        @SerializedName("ip")
        String ip;

        /** The user agent of the browser from which the director attestation was made. */
        @SerializedName("user_agent")
        String userAgent;
      }

      /**
       * This hash is used to attest that the beneficial owner information provided to Stripe is
       * both current and correct.
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class OwnershipDeclaration extends StripeObject {
        /**
         * The time marking when the beneficial owner attestation was made. Represented as a RFC
         * 3339 date &amp; time UTC value in millisecond precision, for example:
         * 2022-09-18T13:22:18.123Z.
         */
        @SerializedName("date")
        Instant date;

        /** The IP address from which the beneficial owner attestation was made. */
        @SerializedName("ip")
        String ip;

        /** The user agent of the browser from which the beneficial owner attestation was made. */
        @SerializedName("user_agent")
        String userAgent;
      }

      /** Attestation that all Persons with a specific Relationship value have been provided. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class PersonsProvided extends StripeObject {
        /**
         * Whether the company’s directors have been provided. Set this Boolean to true after
         * creating all the company’s directors with the <a
         * href="https://docs.stripe.com/api/v2/core/persons/create">Persons API</a>.
         */
        @SerializedName("directors")
        Boolean directors;

        /**
         * Whether the company’s executives have been provided. Set this Boolean to true after
         * creating all the company’s executives with the <a
         * href="https://docs.stripe.com/api/v2/core/persons/create">Persons API</a>.
         */
        @SerializedName("executives")
        Boolean executives;

        /**
         * Whether the company’s owners have been provided. Set this Boolean to true after creating
         * all the company’s owners with the <a
         * href="https://docs.stripe.com/api/v2/core/persons/create">Persons API</a>.
         */
        @SerializedName("owners")
        Boolean owners;

        /**
         * Reason for why the company is exempt from providing ownership information.
         *
         * <p>One of {@code qualified_entity_exceeds_ownership_threshold}, or {@code
         * qualifies_as_financial_institution}.
         */
        @SerializedName("ownership_exemption_reason")
        String ownershipExemptionReason;
      }

      /**
       * This hash is used to attest that the representative is authorized to act as the
       * representative of their legal entity.
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class RepresentativeDeclaration extends StripeObject {
        /**
         * The time marking when the representative attestation was made. Represented as a RFC 3339
         * date &amp; time UTC value in millisecond precision, for example:
         * 2022-09-18T13:22:18.123Z.
         */
        @SerializedName("date")
        Instant date;

        /** The IP address from which the representative attestation was made. */
        @SerializedName("ip")
        String ip;

        /** The user agent of the browser from which the representative attestation was made. */
        @SerializedName("user_agent")
        String userAgent;
      }

      /** Attestations of accepted terms of service agreements. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class TermsOfService extends StripeObject {
        /** Details on the Account's acceptance of the Stripe Services Agreement. */
        @SerializedName("account")
        InnerAccount account;

        /** Details on the Account's acceptance of Treasury-specific terms of service. */
        @SerializedName("money_manager")
        MoneyManager moneyManager;

        /** Details on the Account's acceptance of the Stripe Services Agreement. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class InnerAccount extends StripeObject {
          /**
           * The time when the Account's representative accepted the terms of service. Represented
           * as a RFC 3339 date &amp; time UTC value in millisecond precision, for example:
           * 2022-09-18T13:22:18.123Z.
           */
          @SerializedName("date")
          Instant date;

          /**
           * The IP address from which the Account's representative accepted the terms of service.
           */
          @SerializedName("ip")
          String ip;

          /**
           * The user agent of the browser from which the Account's representative accepted the
           * terms of service.
           */
          @SerializedName("user_agent")
          String userAgent;
        }

        /** Details on the Account's acceptance of Treasury-specific terms of service. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class MoneyManager extends StripeObject {
          /**
           * The time when the Account's representative accepted the terms of service. Represented
           * as a RFC 3339 date &amp; time UTC value in millisecond precision, for example:
           * 2022-09-18T13:22:18.123Z.
           */
          @SerializedName("date")
          Instant date;

          /**
           * The IP address from which the Account's representative accepted the terms of service.
           */
          @SerializedName("ip")
          String ip;

          /**
           * The user agent of the browser from which the Account's representative accepted the
           * terms of service.
           */
          @SerializedName("user_agent")
          String userAgent;
        }
      }
    }

    /** Information about the company or business. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class BusinessDetails extends StripeObject {
      /** Additional addresses associated with the business. */
      @SerializedName("additional_addresses")
      List<Account.Identity.BusinessDetails.AdditionalAddress> additionalAddresses;

      /** The company's primary address. */
      @SerializedName("address")
      Address address;

      /** The business gross annual revenue for its preceding fiscal year. */
      @SerializedName("annual_revenue")
      AnnualRevenue annualRevenue;

      /** Documents that may be submitted to satisfy various informational requests. */
      @SerializedName("documents")
      Documents documents;

      /**
       * Estimated maximum number of workers currently engaged by the business (including employees,
       * contractors, and vendors).
       */
      @SerializedName("estimated_worker_count")
      Long estimatedWorkerCount;

      /** The provided ID numbers of a business entity. */
      @SerializedName("id_numbers")
      List<Account.Identity.BusinessDetails.IdNumber> idNumbers;

      /**
       * An estimate of the monthly revenue of the business. Only accepted for accounts in Brazil
       * and India.
       */
      @SerializedName("monthly_estimated_revenue")
      MonthlyEstimatedRevenue monthlyEstimatedRevenue;

      /** The company's phone number (used for verification). */
      @SerializedName("phone")
      String phone;

      /** The business legal name. */
      @SerializedName("registered_name")
      String registeredName;

      /** When the business was incorporated or registered. */
      @SerializedName("registration_date")
      RegistrationDate registrationDate;

      /** The business registration address of the business entity in non latin script. */
      @SerializedName("script_addresses")
      ScriptAddresses scriptAddresses;

      /** The business legal name in non latin script. */
      @SerializedName("script_names")
      ScriptNames scriptNames;

      /**
       * The category identifying the legal structure of the business.
       *
       * <p>One of {@code cooperative}, {@code free_zone_establishment}, {@code free_zone_llc},
       * {@code governmental_unit}, {@code government_instrumentality}, {@code
       * incorporated_association}, {@code incorporated_non_profit}, {@code
       * incorporated_partnership}, {@code limited_liability_partnership}, {@code llc}, {@code
       * multi_member_llc}, {@code private_company}, {@code private_corporation}, {@code
       * private_partnership}, {@code public_company}, {@code public_corporation}, {@code
       * public_listed_corporation}, {@code public_partnership}, {@code registered_charity}, {@code
       * single_member_llc}, {@code sole_establishment}, {@code sole_proprietorship}, {@code
       * tax_exempt_government_instrumentality}, {@code trust}, {@code unincorporated_association},
       * {@code unincorporated_non_profit}, or {@code unincorporated_partnership}.
       */
      @SerializedName("structure")
      String structure;

      /**
       * For more details about AdditionalAddress, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class AdditionalAddress extends StripeObject {
        /** City, district, suburb, town, or village. */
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

        /**
         * Purpose of additional address.
         *
         * <p>One of {@code administrative}, {@code physical}, or {@code
         * principal_place_of_business}.
         */
        @SerializedName("purpose")
        String purpose;

        /** State, county, province, or region. */
        @SerializedName("state")
        String state;

        /** Town or district. */
        @SerializedName("town")
        String town;
      }

      /** The company's primary address. */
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

        /** Address line 1 (e.g., street, PO Box, or company name). */
        @SerializedName("line1")
        String line1;

        /** Address line 2 (e.g., apartment, suite, unit, or building). */
        @SerializedName("line2")
        String line2;

        /** ZIP or postal code. */
        @SerializedName("postal_code")
        String postalCode;

        /** State, county, province, or region. */
        @SerializedName("state")
        String state;

        /** Town or district. */
        @SerializedName("town")
        String town;
      }

      /** The business gross annual revenue for its preceding fiscal year. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class AnnualRevenue extends StripeObject {
        /** Annual revenue amount in minor currency units (for example, '123' for 1.23 USD). */
        @SerializedName("amount")
        Amount amount;

        /**
         * The close-out date of the preceding fiscal year in ISO 8601 format. E.g. 2023-12-31 for
         * the 31st of December, 2023.
         */
        @SerializedName("fiscal_year_end")
        String fiscalYearEnd;
      }

      /** Documents that may be submitted to satisfy various informational requests. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Documents extends StripeObject {
        /**
         * One or more documents that support the Bank account ownership verification requirement.
         * Must be a document associated with the account's primary active bank account that
         * displays the last 4 digits of the account number, either a statement or a check.
         */
        @SerializedName("bank_account_ownership_verification")
        BankAccountOwnershipVerification bankAccountOwnershipVerification;

        /** One or more documents that demonstrate proof of a company's license to operate. */
        @SerializedName("company_license")
        CompanyLicense companyLicense;

        /** One or more documents showing the company's Memorandum of Association. */
        @SerializedName("company_memorandum_of_association")
        CompanyMemorandumOfAssociation companyMemorandumOfAssociation;

        /**
         * Certain countries only: One or more documents showing the ministerial decree legalizing
         * the company's establishment.
         */
        @SerializedName("company_ministerial_decree")
        CompanyMinisterialDecree companyMinisterialDecree;

        /**
         * One or more documents that demonstrate proof of a company's registration with the
         * appropriate local authorities.
         */
        @SerializedName("company_registration_verification")
        CompanyRegistrationVerification companyRegistrationVerification;

        /** One or more documents that demonstrate proof of a company's tax ID. */
        @SerializedName("company_tax_id_verification")
        CompanyTaxIdVerification companyTaxIdVerification;

        /** A document verifying the business. */
        @SerializedName("primary_verification")
        PrimaryVerification primaryVerification;

        /** One or more documents that demonstrate proof of address. */
        @SerializedName("proof_of_address")
        ProofOfAddress proofOfAddress;

        /** One or more documents that demonstrate proof of business presence. */
        @SerializedName("proof_of_business_presence")
        ProofOfBusinessPresence proofOfBusinessPresence;

        /**
         * One or more documents showing the company's proof of registration with the national
         * business registry.
         */
        @SerializedName("proof_of_registration")
        ProofOfRegistration proofOfRegistration;

        /** One or more documents that demonstrate proof of ultimate beneficial ownership. */
        @SerializedName("proof_of_ultimate_beneficial_ownership")
        ProofOfUltimateBeneficialOwnership proofOfUltimateBeneficialOwnership;

        /**
         * One or more documents that support the Bank account ownership verification requirement.
         * Must be a document associated with the account's primary active bank account that
         * displays the last 4 digits of the account number, either a statement or a check.
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class BankAccountOwnershipVerification extends StripeObject {
          /**
           * One or more document IDs returned by a <a
           * href="https://docs.stripe.com/api/files/create">file upload</a> with a purpose value of
           * {@code account_requirement}.
           */
          @SerializedName("files")
          List<String> files;

          /**
           * The format of the document. Currently supports {@code files} only.
           *
           * <p>Equal to {@code files}.
           */
          @SerializedName("type")
          String type;
        }

        /** One or more documents that demonstrate proof of a company's license to operate. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class CompanyLicense extends StripeObject {
          /**
           * One or more document IDs returned by a <a
           * href="https://docs.stripe.com/api/files/create">file upload</a> with a purpose value of
           * {@code account_requirement}.
           */
          @SerializedName("files")
          List<String> files;

          /**
           * The format of the document. Currently supports {@code files} only.
           *
           * <p>Equal to {@code files}.
           */
          @SerializedName("type")
          String type;
        }

        /** One or more documents showing the company's Memorandum of Association. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class CompanyMemorandumOfAssociation extends StripeObject {
          /**
           * One or more document IDs returned by a <a
           * href="https://docs.stripe.com/api/files/create">file upload</a> with a purpose value of
           * {@code account_requirement}.
           */
          @SerializedName("files")
          List<String> files;

          /**
           * The format of the document. Currently supports {@code files} only.
           *
           * <p>Equal to {@code files}.
           */
          @SerializedName("type")
          String type;
        }

        /**
         * Certain countries only: One or more documents showing the ministerial decree legalizing
         * the company's establishment.
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class CompanyMinisterialDecree extends StripeObject {
          /**
           * One or more document IDs returned by a <a
           * href="https://docs.stripe.com/api/files/create">file upload</a> with a purpose value of
           * {@code account_requirement}.
           */
          @SerializedName("files")
          List<String> files;

          /**
           * The format of the document. Currently supports {@code files} only.
           *
           * <p>Equal to {@code files}.
           */
          @SerializedName("type")
          String type;
        }

        /**
         * One or more documents that demonstrate proof of a company's registration with the
         * appropriate local authorities.
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class CompanyRegistrationVerification extends StripeObject {
          /**
           * One or more document IDs returned by a <a
           * href="https://docs.stripe.com/api/files/create">file upload</a> with a purpose value of
           * {@code account_requirement}.
           */
          @SerializedName("files")
          List<String> files;

          /**
           * The format of the document. Currently supports {@code files} only.
           *
           * <p>Equal to {@code files}.
           */
          @SerializedName("type")
          String type;
        }

        /** One or more documents that demonstrate proof of a company's tax ID. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class CompanyTaxIdVerification extends StripeObject {
          /**
           * One or more document IDs returned by a <a
           * href="https://docs.stripe.com/api/files/create">file upload</a> with a purpose value of
           * {@code account_requirement}.
           */
          @SerializedName("files")
          List<String> files;

          /**
           * The format of the document. Currently supports {@code files} only.
           *
           * <p>Equal to {@code files}.
           */
          @SerializedName("type")
          String type;
        }

        /** A document verifying the business. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class PrimaryVerification extends StripeObject {
          /**
           * The <a href="https://docs.stripe.com/api/files/create">file upload</a> tokens for the
           * front and back of the verification document.
           */
          @SerializedName("front_back")
          FrontBack frontBack;

          /**
           * The format of the verification document. Currently supports {@code front_back} only.
           *
           * <p>Equal to {@code front_back}.
           */
          @SerializedName("type")
          String type;

          /**
           * The <a href="https://docs.stripe.com/api/files/create">file upload</a> tokens for the
           * front and back of the verification document.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class FrontBack extends StripeObject {
            /**
             * A <a href="https://docs.stripe.com/api/files/create">file upload</a> token
             * representing the back of the verification document. The purpose of the uploaded file
             * should be 'identity_document'. The uploaded file needs to be a color image (smaller
             * than 8,000px by 8,000px), in JPG, PNG, or PDF format, and less than 10 MB in size.
             */
            @SerializedName("back")
            String back;

            /**
             * A <a href="https://docs.stripe.com/api/files/create">file upload</a> token
             * representing the front of the verification document. The purpose of the uploaded file
             * should be 'identity_document'. The uploaded file needs to be a color image (smaller
             * than 8,000px by 8,000px), in JPG, PNG, or PDF format, and less than 10 MB in size.
             */
            @SerializedName("front")
            String front;
          }
        }

        /** One or more documents that demonstrate proof of address. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class ProofOfAddress extends StripeObject {
          /**
           * One or more document IDs returned by a <a
           * href="https://docs.stripe.com/api/files/create">file upload</a> with a purpose value of
           * {@code account_requirement}.
           */
          @SerializedName("files")
          List<String> files;

          /**
           * The format of the document. Currently supports {@code files} only.
           *
           * <p>Equal to {@code files}.
           */
          @SerializedName("type")
          String type;
        }

        /** One or more documents that demonstrate proof of business presence. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class ProofOfBusinessPresence extends StripeObject {
          /**
           * One or more document IDs returned by a <a
           * href="https://docs.stripe.com/api/files/create">file upload</a> with a purpose value of
           * {@code account_requirement}.
           */
          @SerializedName("files")
          List<String> files;

          /**
           * The format of the document. Currently supports {@code files} only.
           *
           * <p>Equal to {@code files}.
           */
          @SerializedName("type")
          String type;
        }

        /**
         * One or more documents showing the company's proof of registration with the national
         * business registry.
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class ProofOfRegistration extends StripeObject {
          /**
           * One or more document IDs returned by a <a
           * href="https://docs.stripe.com/api/files/create">file upload</a> with a purpose value of
           * {@code account_requirement}.
           */
          @SerializedName("files")
          List<String> files;

          /** Person that is signing the document. */
          @SerializedName("signer")
          Signer signer;

          /**
           * The format of the document. Currently supports {@code files} only.
           *
           * <p>Equal to {@code files}.
           */
          @SerializedName("type")
          String type;

          /** Person that is signing the document. */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Signer extends StripeObject {
            /** Person signing the document. */
            @SerializedName("person")
            String person;
          }
        }

        /** One or more documents that demonstrate proof of ultimate beneficial ownership. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class ProofOfUltimateBeneficialOwnership extends StripeObject {
          /**
           * One or more document IDs returned by a <a
           * href="https://docs.stripe.com/api/files/create">file upload</a> with a purpose value of
           * {@code account_requirement}.
           */
          @SerializedName("files")
          List<String> files;

          /** Person that is signing the document. */
          @SerializedName("signer")
          Signer signer;

          /**
           * The format of the document. Currently supports {@code files} only.
           *
           * <p>Equal to {@code files}.
           */
          @SerializedName("type")
          String type;

          /** Person that is signing the document. */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Signer extends StripeObject {
            /** Person signing the document. */
            @SerializedName("person")
            String person;
          }
        }
      }

      /**
       * For more details about IdNumber, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class IdNumber extends StripeObject {
        /** The registrar of the ID number (Only valid for DE ID number types). */
        @SerializedName("registrar")
        String registrar;

        /**
         * Open Enum. The ID number type of a business entity.
         *
         * <p>One of {@code ae_crn}, {@code ae_vat}, {@code ag_tin}, {@code ao_nif}, {@code
         * ar_cuit}, {@code at_fn}, {@code at_stn}, {@code at_vat}, {@code au_abn}, {@code au_acn},
         * {@code au_in}, {@code au_wpn}, {@code az_tin}, {@code ba_pib}, {@code bd_etin}, {@code
         * be_cbe}, {@code be_vat}, {@code bg_uic}, {@code bg_vat}, {@code bj_ifu}, {@code br_cnpj},
         * {@code ca_cn}, {@code ca_crarr}, {@code ca_gst_hst}, {@code ca_neq}, {@code ca_qst},
         * {@code ca_rid}, {@code ch_chid}, {@code ch_uid}, {@code cl_rut}, {@code cn_uscc}, {@code
         * cr_cpj}, {@code cr_nite}, {@code cy_he}, {@code cy_tic}, {@code cy_vat}, {@code cz_dic},
         * {@code cz_ico}, {@code cz_vat}, {@code de_hrn}, {@code de_stn}, {@code de_vat}, {@code
         * dk_cvr}, {@code dk_vat}, {@code do_rcn}, {@code dz_nif}, {@code ee_rk}, {@code ee_vat},
         * {@code es_cif}, {@code es_vat}, {@code et_tin}, {@code fi_vat}, {@code fi_yt}, {@code
         * fr_rna}, {@code fr_siren}, {@code fr_vat}, {@code gb_crn}, {@code gb_vat}, {@code
         * ge_tin}, {@code gi_crn}, {@code gi_vat}, {@code gr_afm}, {@code gr_gemi}, {@code gr_vat},
         * {@code gt_nit}, {@code hk_br}, {@code hk_cr}, {@code hr_mbs}, {@code hr_oib}, {@code
         * hr_vat}, {@code hu_cjs}, {@code hu_tin}, {@code hu_vat}, {@code id_npwp}, {@code ie_crn},
         * {@code ie_trn}, {@code ie_vat}, {@code il_tin}, {@code il_vat}, {@code in_gst}, {@code
         * in_pan}, {@code is_kt}, {@code it_rea}, {@code it_vat}, {@code jp_cn}, {@code kh_tin},
         * {@code kr_brn}, {@code kz_bin}, {@code la_tin}, {@code lc_tin}, {@code li_uid}, {@code
         * li_vat}, {@code lt_ccrn}, {@code lt_vat}, {@code lu_nif}, {@code lu_rcs}, {@code lu_vat},
         * {@code lv_urn}, {@code lv_vat}, {@code md_cf}, {@code mg_nif}, {@code mk_edb}, {@code
         * mt_crn}, {@code mt_tin}, {@code mt_vat}, {@code mu_vat}, {@code mx_rfc}, {@code my_brn},
         * {@code my_coid}, {@code my_itn}, {@code my_sst}, {@code mz_nuit}, {@code ne_tin}, {@code
         * nl_kvk}, {@code nl_rsin}, {@code nl_vat}, {@code no_orgnr}, {@code nz_bn}, {@code
         * nz_ird}, {@code om_tin}, {@code pe_ruc}, {@code pk_ntn}, {@code pl_nip}, {@code
         * pl_regon}, {@code pl_vat}, {@code pt_vat}, {@code qa_tin}, {@code ro_cui}, {@code
         * ro_orc}, {@code ro_vat}, {@code rw_tin}, {@code sa_crn}, {@code sa_tin}, {@code
         * se_orgnr}, {@code se_vat}, {@code sg_uen}, {@code si_msp}, {@code si_tin}, {@code
         * si_vat}, {@code sk_dic}, {@code sk_ico}, {@code sk_vat}, {@code sm_coe}, {@code th_crn},
         * {@code th_prn}, {@code th_tin}, {@code tr_tin}, {@code tt_bir}, {@code tt_vat}, {@code
         * us_ein}, or {@code vn_tin}.
         */
        @SerializedName("type")
        String type;

        /**
         * The value of the ID number. Returned only when the API key is authorized to read it;
         * otherwise null.
         */
        @SerializedName("value")
        String value;
      }

      /**
       * An estimate of the monthly revenue of the business. Only accepted for accounts in Brazil
       * and India.
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class MonthlyEstimatedRevenue extends StripeObject {
        /**
         * Estimated monthly revenue amount in minor currency units (for example, '123' for 1.23
         * USD).
         */
        @SerializedName("amount")
        Amount amount;
      }

      /** When the business was incorporated or registered. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class RegistrationDate extends StripeObject {
        /** The day of registration, between 1 and 31. */
        @SerializedName("day")
        Long day;

        /** The month of registration, between 1 and 12. */
        @SerializedName("month")
        Long month;

        /** The four-digit year of registration. */
        @SerializedName("year")
        Long year;
      }

      /** The business registration address of the business entity in non latin script. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class ScriptAddresses extends StripeObject {
        /** Kana Address. */
        @SerializedName("kana")
        Kana kana;

        /** Kanji Address. */
        @SerializedName("kanji")
        Kanji kanji;

        /** Kana Address. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Kana extends StripeObject {
          /** City, district, suburb, town, or village. */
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

          /** State, county, province, or region. */
          @SerializedName("state")
          String state;

          /** Town or district. */
          @SerializedName("town")
          String town;
        }

        /** Kanji Address. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Kanji extends StripeObject {
          /** City, district, suburb, town, or village. */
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

          /** State, county, province, or region. */
          @SerializedName("state")
          String state;

          /** Town or district. */
          @SerializedName("town")
          String town;
        }
      }

      /** The business legal name in non latin script. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class ScriptNames extends StripeObject {
        /** Chinese name. The registered name can't exceed 32 characters. */
        @SerializedName("chinese")
        Chinese chinese;

        /** Kana name. */
        @SerializedName("kana")
        Kana kana;

        /** Kanji name. */
        @SerializedName("kanji")
        Kanji kanji;

        /** Chinese name. The registered name can't exceed 32 characters. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Chinese extends StripeObject {
          /** Registered name of the business. */
          @SerializedName("registered_name")
          String registeredName;
        }

        /** Kana name. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Kana extends StripeObject {
          /** Registered name of the business. */
          @SerializedName("registered_name")
          String registeredName;
        }

        /** Kanji name. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Kanji extends StripeObject {
          /** Registered name of the business. */
          @SerializedName("registered_name")
          String registeredName;
        }
      }
    }

    /**
     * Information about the individual represented by the Account. This property is {@code null}
     * unless {@code entity_type} is set to {@code individual}.
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Individual extends StripeObject implements HasId {
      /** The account ID which the individual belongs to. */
      @SerializedName("account")
      String account;

      /** Additional addresses associated with the individual. */
      @SerializedName("additional_addresses")
      List<Account.Identity.Individual.AdditionalAddress> additionalAddresses;

      /** Additional names (e.g. aliases) associated with the individual. */
      @SerializedName("additional_names")
      List<Account.Identity.Individual.AdditionalName> additionalNames;

      /** Terms of service acceptances. */
      @SerializedName("additional_terms_of_service")
      AdditionalTermsOfService additionalTermsOfService;

      /** The individual's residential address. */
      @SerializedName("address")
      Address address;

      /**
       * Time at which the object was created. Represented as a RFC 3339 date &amp; time UTC value
       * in millisecond precision, for example: 2022-09-18T13:22:18.123Z.
       */
      @SerializedName("created")
      Instant created;

      /** The individual's date of birth. */
      @SerializedName("date_of_birth")
      DateOfBirth dateOfBirth;

      /** Documents that may be submitted to satisfy various informational requests. */
      @SerializedName("documents")
      Documents documents;

      /**
       * The individual's email address. You can only set this field when the Account is configured
       * as a {@code merchant} or {@code recipient}. Use {@code contact_email} as the primary
       * contact email for this Account.
       */
      @SerializedName("email")
      String email;

      /** The individual's first name. */
      @SerializedName("given_name")
      String givenName;

      /** Unique identifier for the object. */
      @Getter(onMethod_ = {@Override})
      @SerializedName("id")
      String id;

      /** The identification numbers (e.g., SSN) associated with the individual. */
      @SerializedName("id_numbers")
      List<Account.Identity.Individual.IdNumber> idNumbers;

      /**
       * The individual's gender (International regulations require either &quot;male&quot; or
       * &quot;female&quot;).
       *
       * <p>One of {@code female}, or {@code male}.
       */
      @SerializedName("legal_gender")
      String legalGender;

      /**
       * Set of key-value pairs that you can attach to an object. This can be useful for storing
       * additional information about the object in a structured format.
       */
      @SerializedName("metadata")
      Map<String, String> metadata;

      /**
       * The countries where the individual is a national. Two-letter country code (<a
       * href="https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2">ISO 3166-1 alpha-2</a>).
       */
      @SerializedName("nationalities")
      List<String> nationalities;

      /** String representing the object's type. Objects of the same type share the same value. */
      @SerializedName("object")
      String object;

      /** The individual's phone number. */
      @SerializedName("phone")
      String phone;

      /**
       * Indicates if the individual or any of their representatives, family members, or other
       * closely related persons, declares that they hold or have held an important public job or
       * function, in any jurisdiction.
       *
       * <p>One of {@code existing}, or {@code none}.
       */
      @SerializedName("political_exposure")
      String politicalExposure;

      /** The relationship that this individual has with the Account's identity. */
      @SerializedName("relationship")
      Relationship relationship;

      /** The script addresses (e.g., non-Latin characters) associated with the individual. */
      @SerializedName("script_addresses")
      ScriptAddresses scriptAddresses;

      /** The script names (e.g. non-Latin characters) associated with the individual. */
      @SerializedName("script_names")
      ScriptNames scriptNames;

      /** The individual's last name. */
      @SerializedName("surname")
      String surname;

      /** Time at which the object was last updated. */
      @SerializedName("updated")
      Instant updated;

      /**
       * For more details about AdditionalAddress, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class AdditionalAddress extends StripeObject {
        /** City, district, suburb, town, or village. */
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

        /**
         * Purpose of additional address.
         *
         * <p>Equal to {@code registered}.
         */
        @SerializedName("purpose")
        String purpose;

        /** State, county, province, or region. */
        @SerializedName("state")
        String state;

        /** Town or district. */
        @SerializedName("town")
        String town;
      }

      /**
       * For more details about AdditionalName, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class AdditionalName extends StripeObject {
        /** The individual's full name. */
        @SerializedName("full_name")
        String fullName;

        /** The individual's first or given name. */
        @SerializedName("given_name")
        String givenName;

        /**
         * The purpose or type of the additional name.
         *
         * <p>One of {@code alias}, or {@code maiden}.
         */
        @SerializedName("purpose")
        String purpose;

        /** The individual's last or family name. */
        @SerializedName("surname")
        String surname;
      }

      /** Terms of service acceptances. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class AdditionalTermsOfService extends StripeObject {
        /** Stripe terms of service agreement. */
        @SerializedName("account")
        InnerAccount account;

        /** Stripe terms of service agreement. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class InnerAccount extends StripeObject {
          /**
           * The time when the Account's representative accepted the terms of service. Represented
           * as a RFC 3339 date &amp; time UTC value in millisecond precision, for example:
           * 2022-09-18T13:22:18.123Z.
           */
          @SerializedName("date")
          Instant date;

          /**
           * The IP address from which the Account's representative accepted the terms of service.
           */
          @SerializedName("ip")
          String ip;

          /**
           * The user agent of the browser from which the Account's representative accepted the
           * terms of service.
           */
          @SerializedName("user_agent")
          String userAgent;
        }
      }

      /** The individual's residential address. */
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

        /** Address line 1 (e.g., street, PO Box, or company name). */
        @SerializedName("line1")
        String line1;

        /** Address line 2 (e.g., apartment, suite, unit, or building). */
        @SerializedName("line2")
        String line2;

        /** ZIP or postal code. */
        @SerializedName("postal_code")
        String postalCode;

        /** State, county, province, or region. */
        @SerializedName("state")
        String state;

        /** Town or district. */
        @SerializedName("town")
        String town;
      }

      /** The individual's date of birth. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class DateOfBirth extends StripeObject {
        /** The day of birth, between 1 and 31. */
        @SerializedName("day")
        Long day;

        /** The month of birth, between 1 and 12. */
        @SerializedName("month")
        Long month;

        /** The four-digit year of birth. */
        @SerializedName("year")
        Long year;
      }

      /** Documents that may be submitted to satisfy various informational requests. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Documents extends StripeObject {
        /**
         * One or more documents that demonstrate proof that this person is authorized to represent
         * the company.
         */
        @SerializedName("company_authorization")
        CompanyAuthorization companyAuthorization;

        /**
         * One or more documents showing the person's passport page with photo and personal data.
         */
        @SerializedName("passport")
        Passport passport;

        /**
         * An identifying document showing the person's name, either a passport or local ID card.
         */
        @SerializedName("primary_verification")
        PrimaryVerification primaryVerification;

        /**
         * A document showing address, either a passport, local ID card, or utility bill from a
         * well-known utility company.
         */
        @SerializedName("secondary_verification")
        SecondaryVerification secondaryVerification;

        /**
         * One or more documents showing the person's visa required for living in the country where
         * they are residing.
         */
        @SerializedName("visa")
        Visa visa;

        /**
         * One or more documents that demonstrate proof that this person is authorized to represent
         * the company.
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class CompanyAuthorization extends StripeObject {
          /**
           * One or more document IDs returned by a <a
           * href="https://docs.stripe.com/api/files/create">file upload</a> with a purpose value of
           * {@code account_requirement}.
           */
          @SerializedName("files")
          List<String> files;

          /**
           * The format of the document. Currently supports {@code files} only.
           *
           * <p>Equal to {@code files}.
           */
          @SerializedName("type")
          String type;
        }

        /**
         * One or more documents showing the person's passport page with photo and personal data.
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Passport extends StripeObject {
          /**
           * One or more document IDs returned by a <a
           * href="https://docs.stripe.com/api/files/create">file upload</a> with a purpose value of
           * {@code account_requirement}.
           */
          @SerializedName("files")
          List<String> files;

          /**
           * The format of the document. Currently supports {@code files} only.
           *
           * <p>Equal to {@code files}.
           */
          @SerializedName("type")
          String type;
        }

        /**
         * An identifying document showing the person's name, either a passport or local ID card.
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class PrimaryVerification extends StripeObject {
          /**
           * The <a href="https://docs.stripe.com/api/files/create">file upload</a> tokens for the
           * front and back of the verification document.
           */
          @SerializedName("front_back")
          FrontBack frontBack;

          /**
           * The format of the verification document. Currently supports {@code front_back} only.
           *
           * <p>Equal to {@code front_back}.
           */
          @SerializedName("type")
          String type;

          /**
           * The <a href="https://docs.stripe.com/api/files/create">file upload</a> tokens for the
           * front and back of the verification document.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class FrontBack extends StripeObject {
            /**
             * A <a href="https://docs.stripe.com/api/files/create">file upload</a> token
             * representing the back of the verification document. The purpose of the uploaded file
             * should be 'identity_document'. The uploaded file needs to be a color image (smaller
             * than 8,000px by 8,000px), in JPG, PNG, or PDF format, and less than 10 MB in size.
             */
            @SerializedName("back")
            String back;

            /**
             * A <a href="https://docs.stripe.com/api/files/create">file upload</a> token
             * representing the front of the verification document. The purpose of the uploaded file
             * should be 'identity_document'. The uploaded file needs to be a color image (smaller
             * than 8,000px by 8,000px), in JPG, PNG, or PDF format, and less than 10 MB in size.
             */
            @SerializedName("front")
            String front;
          }
        }

        /**
         * A document showing address, either a passport, local ID card, or utility bill from a
         * well-known utility company.
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class SecondaryVerification extends StripeObject {
          /**
           * The <a href="https://docs.stripe.com/api/files/create">file upload</a> tokens for the
           * front and back of the verification document.
           */
          @SerializedName("front_back")
          FrontBack frontBack;

          /**
           * The format of the verification document. Currently supports {@code front_back} only.
           *
           * <p>Equal to {@code front_back}.
           */
          @SerializedName("type")
          String type;

          /**
           * The <a href="https://docs.stripe.com/api/files/create">file upload</a> tokens for the
           * front and back of the verification document.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class FrontBack extends StripeObject {
            /**
             * A <a href="https://docs.stripe.com/api/files/create">file upload</a> token
             * representing the back of the verification document. The purpose of the uploaded file
             * should be 'identity_document'. The uploaded file needs to be a color image (smaller
             * than 8,000px by 8,000px), in JPG, PNG, or PDF format, and less than 10 MB in size.
             */
            @SerializedName("back")
            String back;

            /**
             * A <a href="https://docs.stripe.com/api/files/create">file upload</a> token
             * representing the front of the verification document. The purpose of the uploaded file
             * should be 'identity_document'. The uploaded file needs to be a color image (smaller
             * than 8,000px by 8,000px), in JPG, PNG, or PDF format, and less than 10 MB in size.
             */
            @SerializedName("front")
            String front;
          }
        }

        /**
         * One or more documents showing the person's visa required for living in the country where
         * they are residing.
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Visa extends StripeObject {
          /**
           * One or more document IDs returned by a <a
           * href="https://docs.stripe.com/api/files/create">file upload</a> with a purpose value of
           * {@code account_requirement}.
           */
          @SerializedName("files")
          List<String> files;

          /**
           * The format of the document. Currently supports {@code files} only.
           *
           * <p>Equal to {@code files}.
           */
          @SerializedName("type")
          String type;
        }
      }

      /**
       * For more details about IdNumber, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class IdNumber extends StripeObject {
        /**
         * The ID number type of an individual.
         *
         * <p>One of {@code ae_eid}, {@code ae_pp}, {@code al_pp}, {@code am_pp}, {@code ao_nif},
         * {@code ar_cuil}, {@code ar_dni}, {@code ar_pp}, {@code at_pp}, {@code at_stn}, {@code
         * au_pp}, {@code az_pin}, {@code az_pp}, {@code az_tin}, {@code bd_brc}, {@code bd_etin},
         * {@code bd_nid}, {@code bd_pp}, {@code be_nrn}, {@code be_pp}, {@code bg_pp}, {@code
         * bg_ucn}, {@code bh_pp}, {@code bj_pp}, {@code bn_nric}, {@code bo_pp}, {@code br_cpf},
         * {@code br_pp}, {@code br_rg}, {@code bs_pp}, {@code bs_tin}, {@code by_pp}, {@code
         * ca_pp}, {@code ca_sin}, {@code ch_oasi}, {@code ch_pp}, {@code ci_pp}, {@code cl_pp},
         * {@code cl_rut}, {@code cm_pp}, {@code cn_pp}, {@code cn_ric}, {@code cn_tp}, {@code
         * co_nuip}, {@code co_pp}, {@code cr_ci}, {@code cr_cpf}, {@code cr_dimex}, {@code
         * cr_nite}, {@code cr_pp}, {@code cy_pp}, {@code cy_tic}, {@code cz_dic}, {@code cz_pp},
         * {@code cz_rc}, {@code de_pp}, {@code de_stn}, {@code dk_cpr}, {@code dk_pp}, {@code
         * do_cie}, {@code do_pp}, {@code do_rcn}, {@code dz_pp}, {@code ec_ci}, {@code ec_pp},
         * {@code ee_ik}, {@code ee_pp}, {@code eg_pp}, {@code es_nif}, {@code es_pp}, {@code
         * et_tin}, {@code fi_hetu}, {@code fi_pp}, {@code fr_nir}, {@code fr_pp}, {@code fr_spi},
         * {@code ga_nif}, {@code gb_nino}, {@code gb_pp}, {@code ge_pp}, {@code gh_pp}, {@code
         * gr_afm}, {@code gr_pp}, {@code gt_cui}, {@code gt_nit}, {@code gt_pp}, {@code hk_id},
         * {@code hk_pp}, {@code hn_dni}, {@code hn_pp}, {@code hr_oib}, {@code hr_pp}, {@code
         * ht_pp}, {@code hu_ad}, {@code hu_pp}, {@code id_nik}, {@code id_pp}, {@code ie_pp},
         * {@code ie_ppsn}, {@code il_pp}, {@code in_pan}, {@code in_pp}, {@code iq_pp}, {@code
         * is_kt}, {@code is_pp}, {@code it_cf}, {@code it_pp}, {@code je_pp}, {@code jm_pp}, {@code
         * jo_pp}, {@code jp_inc}, {@code jp_pp}, {@code ke_pin}, {@code ke_pp}, {@code kr_pp},
         * {@code kw_pp}, {@code kz_iin}, {@code kz_pp}, {@code lb_pp}, {@code li_peid}, {@code
         * li_pp}, {@code lk_pp}, {@code lt_ak}, {@code lt_pp}, {@code lu_nif}, {@code lu_pp},
         * {@code lv_pk}, {@code lv_pp}, {@code ma_pp}, {@code md_cf}, {@code md_pp}, {@code
         * mg_nif}, {@code mk_pin}, {@code mk_pp}, {@code mm_pp}, {@code mn_pp}, {@code mt_pp},
         * {@code mu_pp}, {@code mx_curp}, {@code mx_pp}, {@code mx_rfc}, {@code my_nric}, {@code
         * my_pp}, {@code mz_nuit}, {@code ng_nin}, {@code ng_pp}, {@code nl_bsn}, {@code nl_pp},
         * {@code no_nin}, {@code no_pp}, {@code np_pp}, {@code nz_ird}, {@code nz_pp}, {@code
         * pa_pp}, {@code pe_dni}, {@code pe_pp}, {@code ph_pp}, {@code pk_cnic}, {@code pk_pp},
         * {@code pk_snic}, {@code pl_pesel}, {@code pl_pp}, {@code pr_pp}, {@code ps_pp}, {@code
         * pt_nif}, {@code pt_pp}, {@code py_ci}, {@code py_pp}, {@code ro_cnp}, {@code ro_pp},
         * {@code rs_jmbg}, {@code rs_pp}, {@code ru_pp}, {@code rw_tin}, {@code sa_pp}, {@code
         * sa_ptin}, {@code sa_tin}, {@code se_pin}, {@code se_pp}, {@code sg_fin}, {@code sg_nric},
         * {@code sg_pp}, {@code si_pp}, {@code si_ptin}, {@code sk_dic}, {@code sk_pp}, {@code
         * sv_pp}, {@code th_lc}, {@code th_pin}, {@code th_pp}, {@code tn_pp}, {@code tr_pp},
         * {@code tr_tin}, {@code tt_bir}, {@code tw_pp}, {@code ua_pp}, {@code ug_pp}, {@code
         * us_itin}, {@code us_itin_last_4}, {@code us_pp}, {@code us_ssn}, {@code us_ssn_last_4},
         * {@code uy_dni}, {@code uy_pp}, {@code uz_pp}, {@code uz_tin}, {@code ve_pp}, {@code
         * vn_pp}, {@code za_id}, or {@code za_pp}.
         */
        @SerializedName("type")
        String type;

        /**
         * The value of the ID number. Returned only when the API key is authorized to read it;
         * otherwise null.
         */
        @SerializedName("value")
        String value;
      }

      /** The relationship that this individual has with the Account's identity. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Relationship extends StripeObject {
        /** Whether the individual is an authorizer of the Account's identity. */
        @SerializedName("authorizer")
        Boolean authorizer;

        /**
         * Whether the individual is a director of the Account's identity. Directors are typically
         * members of the governing board of the company or are responsible for making sure that the
         * company meets its regulatory obligations.
         */
        @SerializedName("director")
        Boolean director;

        /**
         * Whether the individual has significant responsibility to control, manage, or direct the
         * organization.
         */
        @SerializedName("executive")
        Boolean executive;

        /** Whether the individual is the legal guardian of the Account's representative. */
        @SerializedName("legal_guardian")
        Boolean legalGuardian;

        /** Whether the individual is an owner of the Account's identity. */
        @SerializedName("owner")
        Boolean owner;

        /** The percentage of the Account's identity that the individual owns. */
        @SerializedName("percent_ownership")
        BigDecimal percentOwnership;

        /**
         * Whether the individual is authorized as the primary representative of the Account. This
         * is the person nominated by the business to provide information about themselves, and
         * general information about the account. There can only be one representative at any given
         * time. At the time the account is created, this person should be set to the person
         * responsible for opening the account.
         */
        @SerializedName("representative")
        Boolean representative;

        /** The individual's title (e.g., CEO, Support Engineer). */
        @SerializedName("title")
        String title;
      }

      /** The script addresses (e.g., non-Latin characters) associated with the individual. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class ScriptAddresses extends StripeObject {
        /** Kana Address. */
        @SerializedName("kana")
        Kana kana;

        /** Kanji Address. */
        @SerializedName("kanji")
        Kanji kanji;

        /** Kana Address. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Kana extends StripeObject {
          /** City, district, suburb, town, or village. */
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

          /** State, county, province, or region. */
          @SerializedName("state")
          String state;

          /** Town or district. */
          @SerializedName("town")
          String town;
        }

        /** Kanji Address. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Kanji extends StripeObject {
          /** City, district, suburb, town, or village. */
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

          /** State, county, province, or region. */
          @SerializedName("state")
          String state;

          /** Town or district. */
          @SerializedName("town")
          String town;
        }
      }

      /** The script names (e.g. non-Latin characters) associated with the individual. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class ScriptNames extends StripeObject {
        /**
         * Persons name in Chinese script. The surname and given name combined can't exceed 32
         * characters.
         */
        @SerializedName("chinese")
        Chinese chinese;

        /** Persons name in kana script. */
        @SerializedName("kana")
        Kana kana;

        /** Persons name in kanji script. */
        @SerializedName("kanji")
        Kanji kanji;

        /**
         * Persons name in Chinese script. The surname and given name combined can't exceed 32
         * characters.
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Chinese extends StripeObject {
          /** The person's first or given name. */
          @SerializedName("given_name")
          String givenName;

          /** The person's last or family name. */
          @SerializedName("surname")
          String surname;
        }

        /** Persons name in kana script. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Kana extends StripeObject {
          /** The person's first or given name. */
          @SerializedName("given_name")
          String givenName;

          /** The person's last or family name. */
          @SerializedName("surname")
          String surname;
        }

        /** Persons name in kanji script. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Kanji extends StripeObject {
          /** The person's first or given name. */
          @SerializedName("given_name")
          String givenName;

          /** The person's last or family name. */
          @SerializedName("surname")
          String surname;
        }
      }
    }
  }

  /**
   * Information about the rejection of the Account. Null if the platform has not rejected the
   * Account.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Rejection extends StripeObject {
    /**
     * Details about the platform's rejection of the Account. Null if the platform hasn't rejected
     * the Account.
     */
    @SerializedName("platform_rejection")
    PlatformRejection platformRejection;

    /**
     * Details about the platform's rejection of the Account. Null if the platform hasn't rejected
     * the Account.
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class PlatformRejection extends StripeObject {
      /**
       * The reason the platform rejected the Account.
       *
       * <p>One of {@code credit}, {@code fraud}, {@code fraud_no_intent_to_fulfill}, {@code
       * fraud_other}, {@code fraud_payment_method_casher}, {@code fraud_payment_method_tester},
       * {@code other}, or {@code terms_of_service}.
       */
      @SerializedName("reason")
      String reason;
    }
  }

  /**
   * Information about the active requirements for the Account, including what information needs to
   * be collected, and by when.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Requirements extends StripeObject {
    /**
     * A list of alternative sets of requirements that can be provided in lieu of requirements in
     * {@code entries}.
     */
    @SerializedName("alternatives")
    List<Account.Requirements.Alternative> alternatives;

    /** A list of requirements for the Account. */
    @SerializedName("entries")
    List<Account.Requirements.Entry> entries;

    /** An object containing an overview of requirements for the Account. */
    @SerializedName("summary")
    Summary summary;

    /**
     * For more details about Alternative, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Alternative extends StripeObject {
      /**
       * The alternative sets of requirements that can be provided. Providing every entry in any one
       * of these options resolves all of the requirements in {@code original_entries}.
       */
      @SerializedName("options")
      List<Account.Requirements.Alternative.Option> options;

      /**
       * The requirements that can be satisfied either directly, or by providing every entry in any
       * one of {@code options}.
       */
      @SerializedName("original_entries")
      List<Account.Requirements.Alternative.OriginalEntry> originalEntries;

      /**
       * For more details about Option, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Option extends StripeObject {
        /** The requirements that must all be provided to satisfy this option. */
        @SerializedName("entries")
        List<Account.Requirements.Alternative.Option.Entry> entries;

        /**
         * For more details about Entry, please refer to the <a
         * href="https://docs.stripe.com/api">API Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Entry extends StripeObject {
          /**
           * Indicates whether the user or Stripe is currently responsible for taking action on the
           * requirement. Value can be {@code user} or {@code stripe}.
           *
           * <p>One of {@code stripe}, or {@code user}.
           */
          @SerializedName("awaiting_action_from")
          String awaitingActionFrom;

          /** Machine-readable string describing the requirement. */
          @SerializedName("description")
          String description;

          /**
           * Descriptions of why the requirement must be collected, or why the collected information
           * isn't satisfactory to Stripe.
           */
          @SerializedName("errors")
          List<Account.Requirements.Alternative.Option.Entry.Errors> errors;

          /** A reference to the location of the requirement. */
          @SerializedName("reference")
          Reference reference;

          /**
           * For more details about Errors, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Errors extends StripeObject {
            /**
             * Machine-readable code describing the error.
             *
             * <p>One of {@code invalid_address_city_state_postal_code}, {@code
             * invalid_address_cmra_address}, {@code invalid_address_crypto_regulated_state}, {@code
             * invalid_address_highway_contract_box}, {@code invalid_address_private_mailbox},
             * {@code invalid_address_registered_agent_address}, {@code
             * invalid_business_profile_name}, {@code invalid_business_profile_name_denylisted},
             * {@code invalid_company_name_denylisted}, {@code invalid_dob_age_over_maximum}, {@code
             * invalid_dob_age_under_18}, {@code invalid_dob_age_under_minimum}, {@code
             * invalid_product_description_length}, {@code invalid_product_description_url_match},
             * {@code invalid_representative_country}, {@code
             * invalid_statement_descriptor_business_mismatch}, {@code
             * invalid_statement_descriptor_denylisted}, {@code
             * invalid_statement_descriptor_length}, {@code
             * invalid_statement_descriptor_prefix_denylisted}, {@code
             * invalid_statement_descriptor_prefix_mismatch}, {@code invalid_street_address}, {@code
             * invalid_tax_id}, {@code invalid_tax_id_format}, {@code invalid_tos_acceptance},
             * {@code invalid_url_denylisted}, {@code invalid_url_format}, {@code
             * invalid_url_website_business_information_mismatch}, {@code
             * invalid_url_website_empty}, {@code invalid_url_website_inaccessible}, {@code
             * invalid_url_website_inaccessible_geoblocked}, {@code
             * invalid_url_website_inaccessible_password_protected}, {@code
             * invalid_url_website_incomplete}, {@code
             * invalid_url_website_incomplete_cancellation_policy}, {@code
             * invalid_url_website_incomplete_customer_service_details}, {@code
             * invalid_url_website_incomplete_legal_restrictions}, {@code
             * invalid_url_website_incomplete_refund_policy}, {@code
             * invalid_url_website_incomplete_return_policy}, {@code
             * invalid_url_website_incomplete_terms_and_conditions}, {@code
             * invalid_url_website_incomplete_under_construction}, {@code
             * invalid_url_website_other}, {@code invalid_url_web_presence_detected}, {@code
             * invalid_value_other}, {@code unresolvable_ip_address}, {@code
             * unresolvable_postal_code}, {@code verification_data_not_found}, {@code
             * verification_directors_mismatch}, {@code verification_document_address_mismatch},
             * {@code verification_document_address_missing}, {@code verification_document_corrupt},
             * {@code verification_document_country_not_supported}, {@code
             * verification_document_directors_mismatch}, {@code
             * verification_document_dob_mismatch}, {@code verification_document_duplicate_type},
             * {@code verification_document_expired}, {@code verification_document_failed_copy},
             * {@code verification_document_failed_greyscale}, {@code
             * verification_document_failed_other}, {@code verification_document_failed_test_mode},
             * {@code verification_document_fraudulent}, {@code
             * verification_document_id_number_mismatch}, {@code
             * verification_document_id_number_missing}, {@code verification_document_incomplete},
             * {@code verification_document_invalid}, {@code
             * verification_document_issue_or_expiry_date_missing}, {@code
             * verification_document_manipulated}, {@code verification_document_missing_back},
             * {@code verification_document_missing_front}, {@code
             * verification_document_name_mismatch}, {@code verification_document_name_missing},
             * {@code verification_document_nationality_mismatch}, {@code
             * verification_document_not_readable}, {@code verification_document_not_signed}, {@code
             * verification_document_not_uploaded}, {@code verification_document_photo_mismatch},
             * {@code verification_document_too_large}, {@code
             * verification_document_type_not_supported}, {@code verification_extraneous_directors},
             * {@code verification_failed_address_match}, {@code
             * verification_failed_business_iec_number}, {@code verification_failed_document_match},
             * {@code verification_failed_id_number_match}, {@code
             * verification_failed_keyed_identity}, {@code verification_failed_keyed_match}, {@code
             * verification_failed_name_match}, {@code verification_failed_other}, {@code
             * verification_failed_representative_authority}, {@code
             * verification_failed_residential_address}, {@code verification_failed_tax_id_match},
             * {@code verification_failed_tax_id_not_issued}, {@code
             * verification_missing_directors}, {@code verification_missing_executives}, {@code
             * verification_missing_owners}, {@code verification_relationships_not_found}, {@code
             * verification_requires_additional_memorandum_of_associations}, {@code
             * verification_requires_additional_proof_of_registration}, {@code
             * verification_selfie_document_missing_photo}, {@code
             * verification_selfie_face_mismatch}, {@code verification_selfie_manipulated}, {@code
             * verification_selfie_unverified_other}, {@code verification_supportability}, or {@code
             * verification_token_stale}.
             */
            @SerializedName("code")
            String code;

            /** Human-readable description of the error. */
            @SerializedName("description")
            String description;
          }

          /** A reference to the location of the requirement. */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Reference extends StripeObject {
            /** If {@code inquiry} is the type, the inquiry token. */
            @SerializedName("inquiry")
            String inquiry;

            /**
             * If the type is an API resource, such as {@code person} or {@code payment_method}, the
             * ID of that resource.
             */
            @SerializedName("resource")
            String resource;

            /**
             * The type of the reference. If the type is &quot;inquiry&quot;, the inquiry token can
             * be found in the &quot;inquiry&quot; field. Otherwise the type is an API resource, the
             * token for which can be found in the &quot;resource&quot; field.
             *
             * <p>One of {@code inquiry}, {@code payment_method}, or {@code person}.
             */
            @SerializedName("type")
            String type;
          }
        }
      }

      /**
       * For more details about OriginalEntry, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class OriginalEntry extends StripeObject {
        /** Machine-readable string describing the requirement. */
        @SerializedName("description")
        String description;

        /** A reference to the location of the requirement. */
        @SerializedName("reference")
        Reference reference;

        /** A reference to the location of the requirement. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Reference extends StripeObject {
          /** If {@code inquiry} is the type, the inquiry token. */
          @SerializedName("inquiry")
          String inquiry;

          /**
           * If the type is an API resource, such as {@code person} or {@code payment_method}, the
           * ID of that resource.
           */
          @SerializedName("resource")
          String resource;

          /**
           * The type of the reference. If the type is &quot;inquiry&quot;, the inquiry token can be
           * found in the &quot;inquiry&quot; field. Otherwise the type is an API resource, the
           * token for which can be found in the &quot;resource&quot; field.
           *
           * <p>One of {@code inquiry}, {@code payment_method}, or {@code person}.
           */
          @SerializedName("type")
          String type;
        }
      }
    }

    /**
     * For more details about Entry, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Entry extends StripeObject {
      /**
       * Indicates whether the user or Stripe is currently responsible for taking action on the
       * requirement. Value can be {@code user} or {@code stripe}.
       *
       * <p>One of {@code stripe}, or {@code user}.
       */
      @SerializedName("awaiting_action_from")
      String awaitingActionFrom;

      /** Machine-readable string describing the requirement. */
      @SerializedName("description")
      String description;

      /**
       * Descriptions of why the requirement must be collected, or why the collected information
       * isn't satisfactory to Stripe.
       */
      @SerializedName("errors")
      List<Account.Requirements.Entry.Errors> errors;

      /**
       * A hash describing the impact of not collecting the requirement, or Stripe not being able to
       * verify the collected information.
       */
      @SerializedName("impact")
      Impact impact;

      /** The soonest point when the account will be impacted by not providing the requirement. */
      @SerializedName("minimum_deadline")
      MinimumDeadline minimumDeadline;

      /** A reference to the location of the requirement. */
      @SerializedName("reference")
      Reference reference;

      /** A list of reasons why Stripe is collecting the requirement. */
      @SerializedName("requested_reasons")
      List<Account.Requirements.Entry.RequestedReason> requestedReasons;

      /**
       * For more details about Errors, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Errors extends StripeObject {
        /**
         * Machine-readable code describing the error.
         *
         * <p>One of {@code invalid_address_city_state_postal_code}, {@code
         * invalid_address_cmra_address}, {@code invalid_address_crypto_regulated_state}, {@code
         * invalid_address_highway_contract_box}, {@code invalid_address_private_mailbox}, {@code
         * invalid_address_registered_agent_address}, {@code invalid_business_profile_name}, {@code
         * invalid_business_profile_name_denylisted}, {@code invalid_company_name_denylisted},
         * {@code invalid_dob_age_over_maximum}, {@code invalid_dob_age_under_18}, {@code
         * invalid_dob_age_under_minimum}, {@code invalid_product_description_length}, {@code
         * invalid_product_description_url_match}, {@code invalid_representative_country}, {@code
         * invalid_statement_descriptor_business_mismatch}, {@code
         * invalid_statement_descriptor_denylisted}, {@code invalid_statement_descriptor_length},
         * {@code invalid_statement_descriptor_prefix_denylisted}, {@code
         * invalid_statement_descriptor_prefix_mismatch}, {@code invalid_street_address}, {@code
         * invalid_tax_id}, {@code invalid_tax_id_format}, {@code invalid_tos_acceptance}, {@code
         * invalid_url_denylisted}, {@code invalid_url_format}, {@code
         * invalid_url_website_business_information_mismatch}, {@code invalid_url_website_empty},
         * {@code invalid_url_website_inaccessible}, {@code
         * invalid_url_website_inaccessible_geoblocked}, {@code
         * invalid_url_website_inaccessible_password_protected}, {@code
         * invalid_url_website_incomplete}, {@code
         * invalid_url_website_incomplete_cancellation_policy}, {@code
         * invalid_url_website_incomplete_customer_service_details}, {@code
         * invalid_url_website_incomplete_legal_restrictions}, {@code
         * invalid_url_website_incomplete_refund_policy}, {@code
         * invalid_url_website_incomplete_return_policy}, {@code
         * invalid_url_website_incomplete_terms_and_conditions}, {@code
         * invalid_url_website_incomplete_under_construction}, {@code invalid_url_website_other},
         * {@code invalid_url_web_presence_detected}, {@code invalid_value_other}, {@code
         * unresolvable_ip_address}, {@code unresolvable_postal_code}, {@code
         * verification_data_not_found}, {@code verification_directors_mismatch}, {@code
         * verification_document_address_mismatch}, {@code verification_document_address_missing},
         * {@code verification_document_corrupt}, {@code
         * verification_document_country_not_supported}, {@code
         * verification_document_directors_mismatch}, {@code verification_document_dob_mismatch},
         * {@code verification_document_duplicate_type}, {@code verification_document_expired},
         * {@code verification_document_failed_copy}, {@code
         * verification_document_failed_greyscale}, {@code verification_document_failed_other},
         * {@code verification_document_failed_test_mode}, {@code verification_document_fraudulent},
         * {@code verification_document_id_number_mismatch}, {@code
         * verification_document_id_number_missing}, {@code verification_document_incomplete},
         * {@code verification_document_invalid}, {@code
         * verification_document_issue_or_expiry_date_missing}, {@code
         * verification_document_manipulated}, {@code verification_document_missing_back}, {@code
         * verification_document_missing_front}, {@code verification_document_name_mismatch}, {@code
         * verification_document_name_missing}, {@code verification_document_nationality_mismatch},
         * {@code verification_document_not_readable}, {@code verification_document_not_signed},
         * {@code verification_document_not_uploaded}, {@code verification_document_photo_mismatch},
         * {@code verification_document_too_large}, {@code
         * verification_document_type_not_supported}, {@code verification_extraneous_directors},
         * {@code verification_failed_address_match}, {@code
         * verification_failed_business_iec_number}, {@code verification_failed_document_match},
         * {@code verification_failed_id_number_match}, {@code verification_failed_keyed_identity},
         * {@code verification_failed_keyed_match}, {@code verification_failed_name_match}, {@code
         * verification_failed_other}, {@code verification_failed_representative_authority}, {@code
         * verification_failed_residential_address}, {@code verification_failed_tax_id_match},
         * {@code verification_failed_tax_id_not_issued}, {@code verification_missing_directors},
         * {@code verification_missing_executives}, {@code verification_missing_owners}, {@code
         * verification_relationships_not_found}, {@code
         * verification_requires_additional_memorandum_of_associations}, {@code
         * verification_requires_additional_proof_of_registration}, {@code
         * verification_selfie_document_missing_photo}, {@code verification_selfie_face_mismatch},
         * {@code verification_selfie_manipulated}, {@code verification_selfie_unverified_other},
         * {@code verification_supportability}, or {@code verification_token_stale}.
         */
        @SerializedName("code")
        String code;

        /** Human-readable description of the error. */
        @SerializedName("description")
        String description;
      }

      /**
       * A hash describing the impact of not collecting the requirement, or Stripe not being able to
       * verify the collected information.
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Impact extends StripeObject {
        /**
         * The Capabilities that will be restricted if the requirement is not collected and
         * satisfactory to Stripe.
         */
        @SerializedName("restricts_capabilities")
        List<Account.Requirements.Entry.Impact.RestrictsCapability> restrictsCapabilities;

        /**
         * For more details about RestrictsCapability, please refer to the <a
         * href="https://docs.stripe.com/api">API Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class RestrictsCapability extends StripeObject {
          /**
           * The name of the Capability which will be restricted.
           *
           * <p>One of {@code ach_debit_payments}, {@code acss_debit_payments}, {@code
           * affirm_payments}, {@code afterpay_clearpay_payments}, {@code alma_payments}, {@code
           * amazon_pay_payments}, {@code automatic_indirect_tax}, {@code au_becs_debit_payments},
           * {@code bacs_debit_payments}, {@code bancontact_payments}, {@code bank_accounts.ach},
           * {@code bank_accounts.fedwire}, {@code bank_accounts.fps}, {@code bank_accounts.local},
           * {@code bank_accounts.rtp}, {@code bank_accounts.sepa}, {@code
           * bank_accounts.sepa_instant}, {@code bank_accounts.swift}, {@code bank_accounts.wire},
           * {@code billie_payments}, {@code blik_payments}, {@code blik_recurring_payments}, {@code
           * boleto_payments}, {@code business_storage.inbound.eur}, {@code
           * business_storage.inbound.gbp}, {@code business_storage.inbound.usd}, {@code
           * business_storage.outbound.eur}, {@code business_storage.outbound.gbp}, {@code
           * business_storage.outbound.usd}, {@code cards}, {@code card_payments}, {@code
           * cartes_bancaires_payments}, {@code cashapp_payments}, {@code crypto_wallets}, {@code
           * eps_payments}, {@code financial_addresses.bank_accounts}, {@code fpx_payments}, {@code
           * gb_bank_transfer_payments}, {@code grabpay_payments}, {@code holds_currencies.eur},
           * {@code holds_currencies.gbp}, {@code holds_currencies.usd}, {@code ideal_payments},
           * {@code inbound_transfers.bank_accounts}, {@code jcb_payments}, {@code
           * jp_bank_transfer_payments}, {@code kakao_pay_payments}, {@code klarna_payments}, {@code
           * konbini_payments}, {@code kr_card_payments}, {@code link_payments}, {@code
           * mb_way_payments}, {@code mobilepay_payments}, {@code multibanco_payments}, {@code
           * mx_bank_transfer_payments}, {@code naver_pay_payments}, {@code
           * nz_bank_account_becs_debit_payments}, {@code outbound_payments.bank_accounts}, {@code
           * outbound_payments.cards}, {@code outbound_payments.financial_accounts}, {@code
           * outbound_transfers.bank_accounts}, {@code outbound_transfers.financial_accounts},
           * {@code oxxo_payments}, {@code p24_payments}, {@code payco_payments}, {@code
           * paynow_payments}, {@code paypay_payments}, {@code pay_by_bank_payments}, {@code
           * pix_payments}, {@code promptpay_payments}, {@code received_credits.bank_accounts},
           * {@code received_debits.bank_accounts}, {@code revolut_pay_payments}, {@code
           * samsung_pay_payments}, {@code satispay_payments}, {@code sepa_bank_transfer_payments},
           * {@code sepa_debit_payments}, {@code stripe_balance.payouts}, {@code
           * stripe_balance.stripe_transfers}, {@code swish_payments}, {@code twint_payments},
           * {@code us_bank_transfer_payments}, {@code wero_payments}, or {@code zip_payments}.
           */
          @SerializedName("capability")
          String capability;

          /**
           * The configuration which specifies the Capability which will be restricted.
           *
           * <p>One of {@code customer}, {@code merchant}, {@code money_manager}, {@code recipient},
           * or {@code storer}.
           */
          @SerializedName("configuration")
          String configuration;

          /**
           * Details about when in the account lifecycle the requirement must be collected by the
           * avoid the Capability restriction.
           */
          @SerializedName("deadline")
          Deadline deadline;

          /**
           * Details about when in the account lifecycle the requirement must be collected by the
           * avoid the Capability restriction.
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Deadline extends StripeObject {
            /**
             * The current status of the requirement's impact.
             *
             * <p>One of {@code currently_due}, {@code eventually_due}, or {@code past_due}.
             */
            @SerializedName("status")
            String status;
          }
        }
      }

      /** The soonest point when the account will be impacted by not providing the requirement. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class MinimumDeadline extends StripeObject {
        /**
         * The current status of the requirement's impact.
         *
         * <p>One of {@code currently_due}, {@code eventually_due}, or {@code past_due}.
         */
        @SerializedName("status")
        String status;
      }

      /** A reference to the location of the requirement. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Reference extends StripeObject {
        /** If {@code inquiry} is the type, the inquiry token. */
        @SerializedName("inquiry")
        String inquiry;

        /**
         * If the type is an API resource, such as {@code person} or {@code payment_method}, the ID
         * of that resource.
         */
        @SerializedName("resource")
        String resource;

        /**
         * The type of the reference. If the type is &quot;inquiry&quot;, the inquiry token can be
         * found in the &quot;inquiry&quot; field. Otherwise the type is an API resource, the token
         * for which can be found in the &quot;resource&quot; field.
         *
         * <p>One of {@code inquiry}, {@code payment_method}, or {@code person}.
         */
        @SerializedName("type")
        String type;
      }

      /**
       * For more details about RequestedReason, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class RequestedReason extends StripeObject {
        /**
         * Machine-readable description of Stripe's reason for collecting the requirement.
         *
         * <p>One of {@code routine_onboarding}, or {@code routine_verification}.
         */
        @SerializedName("code")
        String code;
      }
    }

    /** An object containing an overview of requirements for the Account. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Summary extends StripeObject {
      /**
       * The soonest deadline across the Account's requirements: {@code status} is the strictest
       * current status of all requirements, and {@code time} is the soonest time a requirement can
       * impact the Account.
       */
      @SerializedName("minimum_deadline")
      MinimumDeadline minimumDeadline;

      /**
       * The soonest deadline across the Account's requirements: {@code status} is the strictest
       * current status of all requirements, and {@code time} is the soonest time a requirement can
       * impact the Account.
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class MinimumDeadline extends StripeObject {
        /**
         * The current strictest status of all requirements on the Account.
         *
         * <p>One of {@code currently_due}, {@code eventually_due}, or {@code past_due}.
         */
        @SerializedName("status")
        String status;

        /** The soonest RFC3339 date &amp; time UTC value a requirement can impact the Account. */
        @SerializedName("time")
        Instant time;
      }
    }
  }
}
