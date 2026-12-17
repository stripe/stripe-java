---
title: Update generated code
pr_url: https://github.com/stripe/stripe-java/pull/2350
semver_level: major
is_stripe_api_change: true
released_in_version: 35.1.0-alpha.1
---

* Add support for new resources `v2.extend.ExtensionRun`, `v2.extend.ExtensionVersion`, and `v2.extend.Extension`
* Add support for `list` and `retrieve` methods on resource `v2.extend.Extension`
* Add support for `invoke`, `list`, and `retrieve` methods on resource `v2.extend.ExtensionVersion`
* Add support for `create_from_token` method on resource `v2.moneymanagement.OutboundSetupIntent`
* Add support for `collectionOptions` on `AccountLink`
* Add support for `mandate` on `Charge.payment_method_details.swish`
* Add support for `paymentMethod` on `checkout.Session.collected_information`
* Add support for `lineItems` on `InvoiceRenderingTemplate.rendering_settings`, `InvoiceRenderingTemplateCreateParams.rendering_settings`, and `InvoiceRenderingTemplateUpdateParams.rendering_settings`
* Add support for `atmData` on `issuing.AuthorizationCaptureParams`, `issuing.TransactionCreateForceCaptureParams`, `issuing.TransactionCreateUnlinkedRefundParams`, and `issuing.TransactionRefundParams`
* Add support for `address` and `chain` on `issuing.CardUpdateParams.crypto_wallet`
* Change `issuing.CardUpdateParams.crypto_wallet.currency` to be optional
* Add support for `trackingEvents` on `issuing.Card.shipping`
* Add support for `swish` on `Mandate.payment_method_details` and `SetupAttempt.payment_method_details`
* Add support for `vipps` on `Mandate.payment_method_details`, `SetupAttempt.payment_method_details`, `SetupIntent.payment_method_options`, `SetupIntentConfirmParams.payment_method_options`, `SetupIntentCreateParams.payment_method_options`, and `SetupIntentUpdateParams.payment_method_options`
* Add support for `mcc` on `PaymentAttemptRecord.payment_method_details.card`, `PaymentRecord.payment_method_details.card`, `PaymentRecordReportPaymentAttemptParams.payment_method_details.card`, and `PaymentRecordReportPaymentParams.payment_method_details.card`
* Add support for `mandateOptions` on `PaymentIntent.payment_method_options.vipps`, `PaymentIntentConfirmParams.payment_method_options.vipps`, `PaymentIntentCreateParams.payment_method_options.vipps`, and `PaymentIntentUpdateParams.payment_method_options.vipps`
* Change type of `PaymentIntentConfirmParams.payment_method_options.vipps.setupFutureUsage`, `PaymentIntentCreateParams.payment_method_options.vipps.setupFutureUsage`, and `PaymentIntentUpdateParams.payment_method_options.vipps.setupFutureUsage` from `literal('none')` to `enum('none'|'off_session')`
* ⚠️ Remove support for `radarOptions` on `PaymentIntent` and `SetupIntent`
* Add support for `swishAwaitAuthorization` on `PaymentIntent.next_action` and `SetupIntent.next_action`
* ⚠️ Change type of `PaymentIntent.payment_method_options.vipps.setupFutureUsage` from `literal('none')` to `enum('none'|'off_session')`
* Add support for `customerPresence` on `PaymentRecordReportPaymentAttemptParams`
* Add support for `networkAdviceCode`, `networkDeclineCode`, and `network` on `PaymentRecordReportPaymentAttemptParams.payment_method_details.card` and `PaymentRecordReportPaymentParams.payment_method_details.card`
* Add support for `cashapp`, `paypal`, and `type` on `radar.PaymentEvaluation.payment_details.payment_method_details` and `radar.PaymentEvaluationCreateParams.payment_details.payment_method_details`
* Add support for `dependencies`, `pending`, and `status` on `radar.PaymentEvaluation.rules`
* ⚠️ Change type of `Refund.paymentRecord` from `string` to `nullable(expandable($PaymentRecord))`
* Add support for `isFreeTrial` on `SetupIntentConfirmParams.radar_options` and `SetupIntentCreateParams.radar_options`
* ⚠️ Remove support for `session` on `SetupIntentConfirmParams.radar_options` and `SetupIntentCreateParams.radar_options`
* Add support for `swishHandleRedirectOrDisplayQrCode` on `SetupIntent.next_action`
* Add support for `testClock` on `v2.billing.Contract`
* ⚠️ Remove support for `oneTimeFees`, `pricingLines`, and `pricingOverrides` on `v2.billing.Contract`
* Add support for `collectionMethod`, `defaultPaymentMethod`, `invoiceTimeUntilDue`, `paymentMethodConfiguration`, and `tax` on `v2.billing.Contract.billing_settings`, `v2.billing.ContractCreateParams.billing_settings`, and `v2.billing.ContractUpdateParams.billing_settings`
* ⚠️ Remove support for `billSettingsDetails`, `billingProfileDetails`, and `collectionSettingsDetails` on `v2.billing.Contract.billing_settings`, `v2.billing.ContractCreateParams.billing_settings`, and `v2.billing.ContractUpdateParams.billing_settings`
* Add support for `hasMore` on `v2.billing.Contract.terms`
* Add support for `subscriptionDetails` on `v2.billing.IntentAction.subscribe` and `v2.billing.IntentCreateParams.actions[].subscribe`
* ⚠️ Remove support for `v1SubscriptionDetails` on `v2.billing.IntentAction.subscribe` and `v2.billing.IntentCreateParams.actions[].subscribe`
* Add support for `momoPayments` on `v2.core.Account.configuration.merchant.capabilities`, `v2.core.AccountCreateParams.configuration.merchant.capabilities`, and `v2.core.AccountUpdateParams.configuration.merchant.capabilities`
* Add support for `eventFiltersApiVersion` and `eventFilters` on `v2.core.EventDestinationCreateParams`, `v2.core.EventDestinationUpdateParams`, and `v2.core.EventDestination`
* Add support for `underlyingCard` on `v2.core.vault.NetworkToken`
* Add support for `balanceType` on `v2.moneymanagement.CurrencyConversionCreateParams` and `v2.moneymanagement.CurrencyConversion`
* Add support for `baseRate` on `v2.moneymanagement.CurrencyConversion`
* ⚠️ Remove support for `exchangeRate` on `v2.moneymanagement.CurrencyConversion`
* Add support for `returnCode` on `v2.moneymanagement.InboundTransfer.transfer_history[].bank_debit_failed`, `v2.moneymanagement.InboundTransfer.transfer_history[].bank_debit_returned`, and `v2.moneymanagement.InboundTransferFailParams`
* Add support for `amountTotal`, `presentmentDetails`, `retries`, and `totalDetails` on `v2.payments.OffSessionPayment`
* Add support for `automaticTax`, `currency`, `customerAccount`, `futurePaymentContext`, and `items` on `v2.payments.OffSessionPaymentCreateParams` and `v2.payments.OffSessionPayment`
* ⚠️ Remove support for `amountRequested` and `lastAuthorizationAttemptError` on `v2.payments.OffSessionPayment`
* ⚠️ Remove support for `cadence` and `retryDetails` on `v2.payments.OffSessionPaymentCreateParams` and `v2.payments.OffSessionPayment`
* ⚠️ Remove support for values `account_restricted`, `account_reviewed`, `account_suspended`, `custom_marketing_action`, `login_decision`, and `registration_decision` from enum `v2.signals.AccountEvaluationCreateParams.account_activity_details.data.type`
* Add support for `rawAmount` on `v2.payments.OffSessionPaymentCreateParams`
* ⚠️ Add support for `retries` on `v2.payments.OffSessionPaymentCreateParams`
* ⚠️ Remove support for `amount` on `v2.payments.OffSessionPaymentCreateParams`
* Add support for `last4` and `networkToken` on `v2.payments.OffSessionPaymentCreateParams.payment_method_data.card`
* ⚠️ Add support for `storedCredentialUsage` on `v2.payments.OffSessionPaymentCreateParams.payment_method_options.card`
* Change `v2.payments.OffSessionPaymentCreateParams.customer` to be optional
* ⚠️ Add support for new value `subscription_details` on enums `v2.billing.IntentCreateParams.actions[].deactivate.type`, `v2.billing.IntentCreateParams.actions[].modify.type`, and `v2.billing.IntentCreateParams.actions[].subscribe.type`
* ⚠️ Remove support for value `v1_subscription_details` from enums `v2.billing.IntentCreateParams.actions[].deactivate.type`, `v2.billing.IntentCreateParams.actions[].modify.type`, and `v2.billing.IntentCreateParams.actions[].subscribe.type`
* ⚠️ Remove support for values `one_time_fees`, `pricing_lines`, and `pricing_overrides` from enums `v2.billing.ContractActivateParams.include`, `v2.billing.ContractCancelParams.include`, `v2.billing.ContractCreateParams.include`, `v2.billing.ContractListParams.include`, `v2.billing.ContractRetrieveParams.include`, and `v2.billing.ContractUpdateParams.include`
* ⚠️ Add support for `customer` on `v2.billing.ContractCreateParams`
* Add support for new value `off` on enums `v2.billing.BillSettingCreateParams.calculation.tax.type` and `v2.billing.BillSettingUpdateParams.calculation.tax.type`
* ⚠️ Remove support for `lastAttemptError` on `EventsV2PaymentsOffSessionPaymentAttemptFailedEvent` and `EventsV2PaymentsOffSessionPaymentFailedEvent`
* Add support for event notifications `V2CoreHealthPaymentMethodMaintenanceWindowRescheduledEvent` and `V2CoreHealthPaymentMethodMaintenanceWindowScheduledEvent`
* Add support for event notification `V2CoreVaultNetworkTokenUnderlyingCardUpdatedEvent` with related object `v2.core.vault.NetworkToken`
* ⚠️ Remove error type `FeatureNotEnabledException` on `v2.moneymanagement.CurrencyConversion#create`
* ⚠️ Add error type `ServiceUnavailableException` on `v2.core.vault.NetworkToken#create_from_credential`, `v2.core.vault.NetworkToken#create`, and `v2.core.vault.NetworkToken#generate_cryptogram`
* ⚠️ Add error type `CannotProceedException` on `v2.billing.Contract#activate`, `v2.billing.Contract#cancel`, and `v2.billing.Contract#delete`
