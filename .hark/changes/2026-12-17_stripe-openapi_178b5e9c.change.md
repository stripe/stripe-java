---
title: Update generated code
pr_url: https://github.com/stripe/stripe-java/pull/2340
semver_level: major
is_stripe_api_change: true
released_in_version: 35.1.0-beta.2
---

* Add support for new resources `v2.billing.ContractTermQuantityChange`, `v2.billing.ContractTerm`, `v2.billing.Contract`, `v2.moneymanagement.CurrencyConversion`, `v2.moneymanagement.FinancialAddressDebitSimulation`, `v2.moneymanagement.SpendingMandate`, and `v2.payments.OffSessionPayment`
* ⚠️ Remove support for resources `v2.billing.BillSettingVersion`, `v2.billing.BillSetting`, `v2.billing.CollectionSettingVersion`, `v2.billing.CollectionSetting`, and `v2.billing.Profile`
* Add support for `cancel`, `create`, `list`, `pause`, `resume`, `retrieve`, and `update` methods on resource `v2.payments.OffSessionPayment`
* Add support for `cancel`, `create`, `list`, `retrieve`, and `update` methods on resource `v2.moneymanagement.SpendingMandate`
* Add support for `create`, `list`, and `retrieve` methods on resource `v2.moneymanagement.CurrencyConversion`
* Add support for `activate`, `cancel`, `create`, `delete`, `list`, `retrieve`, and `update` methods on resource `v2.billing.Contract`
* Add support for `list_contract_terms` and `retrieve_contract_term` methods on resource `v2.billing.ContractTerm`
* ⚠️ Remove support for `create`, `list`, `retrieve`, and `update` methods on resources `v2.billing.BillSetting`, `v2.billing.CollectionSetting`, and `v2.billing.Profile`
* ⚠️ Remove support for `list` and `retrieve` methods on resources `v2.billing.BillSettingVersion` and `v2.billing.CollectionSettingVersion`
* Add support for `debit` method on resource `v2.moneymanagement.FinancialAddressDebitSimulation`
* Add support for `create_from_financial_connections` method on resource `v2.moneymanagement.OutboundSetupIntent`
* Add support for `forCurrencyConversion` on `Balance.available[]`
* Add support for `vipps` on `Charge.payment_method_details`, `ConfirmationToken.payment_method_preview`, `ConfirmationTokenCreateParams.payment_method_data`, `PaymentAttemptRecord.payment_method_details`, `PaymentIntent.payment_method_options`, `PaymentIntentConfirmParams.payment_method_data`, `PaymentIntentConfirmParams.payment_method_options`, `PaymentIntentCreateParams.payment_method_data`, `PaymentIntentCreateParams.payment_method_options`, `PaymentIntentUpdateParams.payment_method_data`, `PaymentIntentUpdateParams.payment_method_options`, `PaymentMethodConfigurationCreateParams`, `PaymentMethodConfigurationUpdateParams`, `PaymentMethodConfiguration`, `PaymentMethodCreateParams`, `PaymentMethod`, `PaymentRecord.payment_method_details`, `SetupIntentConfirmParams.payment_method_data`, `SetupIntentCreateParams.payment_method_data`, and `SetupIntentUpdateParams.payment_method_data`
* Add support for `accountFunding` on `Charge.payment_method_details.card`
* Add support for `expMonth`, `expYear`, and `fingerprint` on `Charge.payment_method_details.card.network_token`, `Charge.payment_method_details.card.wallet.link.funding_sources[].card.network_token`, and `Charge.payment_method_details.link.funding_sources[].card.network_token`
* Add support for `last4` on `Charge.payment_method_details.card.network_token`, `Charge.payment_method_details.card.wallet.link.funding_sources[].card.network_token`, `Charge.payment_method_details.link.funding_sources[].card.network_token`, and `PaymentMethodCreateParams.card[0]`
* Add support for `networkToken` on `ConfirmationToken.payment_method_preview.card`, `PaymentIntentConfirmParams.payment_method_options.card`, `PaymentIntentCreateParams.payment_method_options.card`, `PaymentIntentUpdateParams.payment_method_options.card`, `PaymentMethod.card`, `PaymentMethodCreateParams.card[0]`, `PaymentMethodUpdateParams.card`, `SetupAttempt.payment_method_details.card`, `SetupIntentConfirmParams.payment_method_options.card`, `SetupIntentCreateParams.payment_method_options.card`, and `SetupIntentUpdateParams.payment_method_options.card`
* Add support for new value `currency_conversion` on enum `FxQuoteCreateParams.usage.type`
* Add support for `contractDetails` on `Invoice.parent`, `InvoiceItem.parent`, `InvoiceLineItem.parent`, and `QuotePreviewInvoice.parent`
* ⚠️ Change type of `InvoiceItem.parent.type` from `literal('subscription_details')` to `enum('contract_details'|'subscription_details')`
* Add support for new value `vipps` on enums `InvoiceCreateParams.payment_settings.paymentMethodTypes` and `InvoiceUpdateParams.payment_settings.paymentMethodTypes`
* Add support for `contract` on `InvoiceCreatePreviewParams` and `InvoiceListParams`
* Add support for `failureDetails` on `PaymentAttemptRecord` and `PaymentRecord`
* Add support for `stripe` on `PaymentAttemptRecord.processor_details` and `PaymentRecord.processor_details`
* ⚠️ Change type of `PaymentAttemptRecord.processor_details.type` and `PaymentRecord.processor_details.type` from `literal('custom')` to `enum('custom'|'stripe')`
* Add support for `moneyServices` on `PaymentIntent.payment_details`, `PaymentIntentConfirmParams.payment_details`, `PaymentIntentCreateParams.payment_details`, and `PaymentIntentUpdateParams.payment_details`
* Add support for `paymentDetails` on `PaymentIntent.payment_method_options.card_present`, `PaymentIntent.payment_method_options.card`, `PaymentIntentConfirmParams.payment_method_options.card_present`, `PaymentIntentConfirmParams.payment_method_options.card`, `PaymentIntentCreateParams.payment_method_options.card_present`, `PaymentIntentCreateParams.payment_method_options.card`, `PaymentIntentUpdateParams.payment_method_options.card_present`, and `PaymentIntentUpdateParams.payment_method_options.card`
* Add support for `paymentRecord` on `RefundCreateParams`, `RefundListParams`, and `Refund`
* Add support for `collectionThreshold` on `reserve.Plan`
* Add support for `timestamp` on `SubscriptionResumeParams.billing_cycle_anchor` and `SubscriptionUpdateParams.billing_cycle_anchor`
* Add support for new value `timestamp` on enums `SubscriptionResumeParams.billing_cycle_anchor.type` and `SubscriptionUpdateParams.billing_cycle_anchor.type`
* Add support for `deviceHealthDetails` and `deviceHealth` on `terminal.ReaderListParams` and `terminal.Reader`
* Add support for `surchargeNotice` on `terminal.Reader.action.collect_payment_method.collect_config` and `terminal.ReaderCollectPaymentMethodParams.collect_config`
* Add support for `amountSurcharge` on `terminal.Reader.action.confirm_payment_intent.confirm_config` and `terminal.ReaderConfirmPaymentIntentParams.confirm_config`
* Add support for `surcharge` on `terminal.Reader.action.collect_payment_method`, `terminal.Reader.action.confirm_payment_intent.confirm_config`, and `terminal.ReaderConfirmPaymentIntentParams.confirm_config`
* Add support for `currency` on `terminal.Reader.action.collect_payment_method` and `terminal.Reader.action.confirm_payment_intent`
* ⚠️ Remove support for `receiptUrl` on `v2.moneymanagement.Adjustment`, `v2.moneymanagement.InboundTransfer`, `v2.moneymanagement.OutboundPayment`, `v2.moneymanagement.OutboundTransfer`, `v2.moneymanagement.ReceivedCredit`, and `v2.moneymanagement.ReceivedDebit`
* Add support for `flowSettings` on `v2.moneymanagement.FinancialAccountUpdateParams` and `v2.moneymanagement.FinancialAccount`
* Add support for `spendingMandate` on `v2.moneymanagement.ReceivedDebit.bank_transfer` and `v2.moneymanagement.ReceivedDebitListParams`
* ⚠️ Remove support for `identity` on `v2.signals.AccountActivity.account_details.data` and `v2.signals.AccountActivityCreateParams.account_details.data`
* Add support for `additionalDetails` on `v2.signals.AccountEvaluation.evaluated_signals.fraudulent_website` and `v2.signals.AccountSignal.fraudulent_website`
* ⚠️ Remove support for `details` on `v2.signals.AccountEvaluation.evaluated_signals.fraudulent_website` and `v2.signals.AccountSignal.fraudulent_website`
* Add support for `created` and `latestPerType` on `v2.signals.AccountSignalListParams`
* ⚠️ Change `v2.signals.AccountSignalListParams.accountDetails` to be required
* ⚠️ Remove support for values `login_decision` and `registration_decision` from enum `v2.signals.AccountEvaluationCreateParams.account_activity_details.data.type`
* Add support for new value `sepa_instant` on enum `v2.moneymanagement.OutboundTransferCreateParams.to.payout_method_options.bank_account.preferredNetworks`
* Add support for new value `sepa_instant` on enum `v2.moneymanagement.OutboundPaymentQuoteCreateParams.to.payout_method_options.bank_account.preferredNetworks`
* Add support for `testClock` on `CannotProceedException`
* Add support for event notifications `V2BillingContractActivatedEvent`, `V2BillingContractCanceledEvent`, `V2BillingContractCollectionBlockedEvent`, `V2BillingContractCollectionCurrentEvent`, `V2BillingContractCollectionPastDueEvent`, `V2BillingContractCollectionUnpaidEvent`, `V2BillingContractCreatedEvent`, `V2BillingContractEndedEvent`, and `V2BillingContractUpdatedEvent` with related object `v2.billing.Contract`
* Add support for event notifications `V2BillingContractTermCreatedEvent`, `V2BillingContractTermDeletedEvent`, `V2BillingContractTermPricingOverrideEndedEvent`, `V2BillingContractTermPricingOverrideStartedEvent`, `V2BillingContractTermRecurringPriceEndedEvent`, `V2BillingContractTermRecurringPriceStartedEvent`, `V2BillingContractTermScheduledFeeServicePeriodEndedEvent`, `V2BillingContractTermScheduledFeeServicePeriodStartedEvent`, and `V2BillingContractTermUpdatedEvent` with related object `v2.billing.ContractTerm`
* Add support for event notifications `V2MoneyManagementSpendingMandateCanceledEvent`, `V2MoneyManagementSpendingMandateCreatedEvent`, and `V2MoneyManagementSpendingMandateUpdatedEvent` with related object `v2.moneymanagement.SpendingMandate`
* Add support for event notifications `V2PaymentsOffSessionPaymentAttemptFailedEvent`, `V2PaymentsOffSessionPaymentAttemptStartedEvent`, `V2PaymentsOffSessionPaymentCanceledEvent`, `V2PaymentsOffSessionPaymentCreatedEvent`, `V2PaymentsOffSessionPaymentFailedEvent`, `V2PaymentsOffSessionPaymentPausedEvent`, `V2PaymentsOffSessionPaymentResumedEvent`, and `V2PaymentsOffSessionPaymentSucceededEvent` with related object `v2.payments.OffSessionPayment`
* Add support for error type `FxQuoteExpiredException`
