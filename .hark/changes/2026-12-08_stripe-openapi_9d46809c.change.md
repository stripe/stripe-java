---
title: Update generated code
pr_url: https://github.com/stripe/stripe-java/pull/2346
semver_level: minor
is_stripe_api_change: true
released_in_version: 34.3.0-alpha.3
---

* Add support for new resources `PricingExperimentAssignment`, `PricingExperiment`, `v2.core.AccountMerge`, `v2.core.AccountTaxInformationRequirementsUpdateResult`, and `v2.core.vault.OutboundRoute`
* Add support for `resolve` and `retrieve` methods on resource `PricingExperiment`
* Add support for `create`, `delete`, `list`, `retrieve`, and `update` methods on resource `v2.core.vault.OutboundRoute`
* Add support for `create` and `retrieve` methods on resource `v2.core.AccountMerge`
* Add support for `update_tax_information_requirements` method on resource `v2.core.Account`
* Add support for `country` on `capital.FinancingOffer`
* Add support for `pricingExperimentAssignment` on `checkout.SessionCreateParams` and `checkout.Session`
* Add support for new values `carecredit`, `getflex`, and `sezzle` on enum `checkout.SessionCreateParams.allowedPaymentMethodTypes`
* Add support for new values `carecredit`, `getflex`, and `sezzle` on enum `checkout.SessionCreateParams.excludedPaymentMethodTypes`
* Add support for `taxRates` on `checkout.Session.items[].subscription.items[]` and `checkout.SessionCreateParams.items[].subscription.items[]`
* Add support for `paymentRecord` on `Dispute` and `Review`
* Add support for `ownershipVerified` on `identity.VerificationReport.email` and `identity.VerificationReport.phone`
* Add support for `contractDetails` on `Invoice.parent`, `InvoiceItem.parent`, `InvoiceLineItem.parent`, and `QuotePreviewInvoice.parent`
* Add support for new value `toss_pay` on enums `InvoiceCreateParams.payment_settings.paymentMethodTypes`, `InvoiceUpdateParams.payment_settings.paymentMethodTypes`, `SubscriptionCreateParams.payment_settings.paymentMethodTypes`, and `SubscriptionUpdateParams.payment_settings.paymentMethodTypes`
* Add support for `contract` on `InvoiceListParams`
* Add support for `atmData` on `issuing.AuthorizationCreateParams`
* Add support for `latestTrackingEvent` on `issuing.Card.shipping`
* Add support for `fundingSourceGroup` on `PaymentAttemptRecord.payment_method_details.card.wallet.link` and `PaymentRecord.payment_method_details.card.wallet.link`
* Add support for `fundingSources` on `PaymentAttemptRecord.payment_method_details.link` and `PaymentRecord.payment_method_details.link`
* Add support for `derivedTransfers` on `PaymentAttemptRecord.processor_details.stripe` and `PaymentRecord.processor_details.stripe`
* Add support for new values `carecredit`, `getflex`, and `sezzle` on enums `PaymentLinkCreateParams.paymentMethodTypes` and `PaymentLinkUpdateParams.paymentMethodTypes`
* Add support for `additionalDetails` on `radar.CustomerEvaluation.signals.account_sharing`, `radar.CustomerEvaluation.signals.multi_accounting`, and `radar.PaymentEvaluation`
* Add support for new value `bot` on enum `radar.PaymentEvaluationCreateParams.requestedSignals`
* Add support for `bot` on `radar.PaymentEvaluation.signals`
* Add support for `issuingCard` on `sharedpayment.IssuedTokenCreateParams`
* Change `sharedpayment.IssuedTokenCreateParams.paymentMethod` to be optional
* Add support for `paymentInstruction` on `v2.core.Account.configuration.merchant.capabilities`, `v2.core.AccountCreateParams.configuration.merchant.capabilities`, and `v2.core.AccountUpdateParams.configuration.merchant.capabilities`
* Add support for `eur` and `gbp` on `v2.core.Account.configuration.money_manager.capabilities.consumer_storage.inbound`, `v2.core.Account.configuration.money_manager.capabilities.consumer_storage.outbound`, `v2.core.AccountCreateParams.configuration.money_manager.capabilities.consumer_storage.inbound`, `v2.core.AccountCreateParams.configuration.money_manager.capabilities.consumer_storage.outbound`, `v2.core.AccountUpdateParams.configuration.money_manager.capabilities.consumer_storage.inbound`, and `v2.core.AccountUpdateParams.configuration.money_manager.capabilities.consumer_storage.outbound`
* Add support for `metadata` on `v2.moneymanagement.InboundTransferCreateParams` and `v2.moneymanagement.InboundTransfer`
* Add support for new value `chf` on enum `v2.moneymanagement.FinancialAddressCreateParams.bank_account.currency`
* Add support for new value `payment_instruction` on enum `EventsV2CoreAccountIncludingConfigurationMerchantCapabilityStatusUpdatedEvent.updatedCapability`
* Add support for new values `consumer_storage.inbound.eur`, `consumer_storage.inbound.gbp`, `consumer_storage.outbound.eur`, and `consumer_storage.outbound.gbp` on enum `EventsV2CoreAccountIncludingConfigurationMoneyManagerCapabilityStatusUpdatedEvent.updatedCapability`
* Add support for event notifications `V2CoreAccountMergeCreatedEvent`, `V2CoreAccountMergeFailedEvent`, `V2CoreAccountMergePendingEvent`, `V2CoreAccountMergeRevertedEvent`, `V2CoreAccountMergeSucceededEvent`, and `V2CoreAccountMergeUpdatedEvent` with related object `v2.core.AccountMerge`
* Add support for event notifications `V2CoreVaultOutboundRouteCreatedEvent`, `V2CoreVaultOutboundRouteDeletedEvent`, and `V2CoreVaultOutboundRouteUpdatedEvent` with related object `v2.core.vault.OutboundRoute`
