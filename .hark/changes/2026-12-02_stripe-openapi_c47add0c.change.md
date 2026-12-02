---
title: Update generated code
pr_url: https://github.com/stripe/stripe-java/pull/2339
semver_level: major
is_stripe_api_change: true
released_in_version: 34.3.0-alpha.2
---

* Add support for new resources `v2.moneymanagement.DisputeAdjustment`, `v2.moneymanagement.Dispute`, and `v2.risk.EvaluationOutcome`
* ⚠️ Remove support for `update_crypto_refund_address` method on resource `PaymentIntent`
* ⚠️ Remove support for `attach_cadence` method on resource `Subscription`
* Add support for `fail` and `succeed` methods on resource `v2.moneymanagement.InboundTransfer`
* Add support for `list` and `retrieve` methods on resources `v2.moneymanagement.DisputeAdjustment` and `v2.risk.EvaluationOutcome`
* Add support for `create`, `list`, and `retrieve` methods on resource `v2.moneymanagement.Dispute`
* Add support for `create` and `update` methods on resource `v2.moneymanagement.SpendingMandate`
* Add support for `billingScheme`, `tiersMode`, and `tiers` on `v2.billing.Contract.pricing_lines.data[].pricing.price_details.pricing_overrides.data[].overwrite_price`, `v2.billing.ContractCreateParams.terms[].pricing_override.overwrite`, `v2.billing.ContractTerm.pricing_override.overwrite`, and `v2.billing.ContractUpdateParams.actions[].add_term.pricing_override.overwrite`
* Add support for `quantity` on `v2.billing.ContractCreateParams.terms[].scheduled_fee.bill_schedule.custom[]`, `v2.billing.ContractTerm.scheduled_fee.bill_schedule.custom[]`, `v2.billing.ContractUpdateParams.actions[].add_term.scheduled_fee.bill_schedule.custom[]`, and `v2.billing.ContractUpdateParams.actions[].update_term.scheduled_fee.bill_schedule.custom[]`
* Add support for `unitAmountDecimal` on `v2.billing.ContractTerm.scheduled_fee.bill_schedule.custom[]`
* ⚠️ Remove support for `amount` on `v2.billing.ContractCreateParams.terms[].scheduled_fee.bill_schedule.custom[]`, `v2.billing.ContractTerm.scheduled_fee.bill_schedule.custom[]`, `v2.billing.ContractUpdateParams.actions[].add_term.scheduled_fee.bill_schedule.custom[]`, and `v2.billing.ContractUpdateParams.actions[].update_term.scheduled_fee.bill_schedule.custom[]`
* Add support for `paymentMethodUpdate` on `billingportal.Session.flow` and `billingportal.SessionCreateParams.flow_data`
* Add support for `benefits` on `Charge.payment_method_details.card_present`, `ConfirmationToken.payment_method_preview.card.generated_from.payment_method_details.card_present`, `ConfirmationToken.payment_method_preview.card_present`, `PaymentAttemptRecord.payment_method_details.card_present`, `PaymentMethod.card.generated_from.payment_method_details.card_present`, `PaymentMethod.card_present`, and `PaymentRecord.payment_method_details.card_present`
* Add support for `mandate` on `Charge.payment_method_details.toss_pay`
* Add support for new values `aeon_pay`, `au_pay`, `dbarai`, `merpay`, and `rakuten_pay` on enum `checkout.SessionCreateParams.allowedPaymentMethodTypes`
* Add support for new values `aeon_pay`, `au_pay`, `dbarai`, `merpay`, and `rakuten_pay` on enum `checkout.SessionCreateParams.excludedPaymentMethodTypes`
* Add support for `templateVersion` on `PaymentLink.invoice_creation.invoice_data.rendering_options`, `checkout.Session.invoice_creation.invoice_data.rendering_options`, and `checkout.SessionCreateParams.invoice_creation.invoice_data.rendering_options`
* Add support for `oneTimePrice` on `checkout.Session.items[]` and `checkout.SessionCreateParams.items[]`
* Add support for new value `one_time_price` on enum `checkout.SessionCreateParams.items[].type`
* Add support for `sourceUrl` and `userAgent` on `Customer.marketing_attributions[].ad_conversion`, `CustomerCreateParams.marketing_attributions[].ad_conversion`, `CustomerUpdateParams.marketing_attributions[].ad_conversion`, `checkout.Session.marketing_attributions[].ad_conversion`, and `checkout.SessionCreateParams.marketing_attributions[].ad_conversion`
* ⚠️ Change type of `crypto.DepositAddress.supported_tokens[].tokenCurrency` from `literal('usdc')` to `enum('ousd'|'phantom_cash'|'usdc')`
* Add support for `paymentMethod` on `crypto.OnrampSessionCreateParams`
* Add support for `paymentMethodOptions` on `crypto.OnrampSessionCheckoutParams`
* Add support for `creationSource` on `CustomerTaxExemption`
* Add support for `appealMethod` on `Dispute.evidence_details`
* Add support for `disputeId` on `Dispute.payment_method_details.klarna`
* Add support for `suspiciousBehavior` on `identity.VerificationReport.signals`
* Add support for `customPlainText` on `InvoiceRenderingTemplate.rendering_settings.invoice_pdf.blocks[]`, `InvoiceRenderingTemplateCreateParams.rendering_settings.invoice_pdf.blocks[]`, and `InvoiceRenderingTemplateUpdateParams.rendering_settings.invoice_pdf.blocks[]`
* Add support for new value `custom_plain_text` on enums `InvoiceRenderingTemplateCreateParams.rendering_settings.invoice_pdf.blocks[].type` and `InvoiceRenderingTemplateUpdateParams.rendering_settings.invoice_pdf.blocks[].type`
* ⚠️ Remove support for `appliedCreditMemos` on `Invoice` and `QuotePreviewInvoice`
* Add support for `atmData` on `issuing.Authorization` and `issuing.Transaction`
* Add support for `flexibleCredential` on `issuing.Card`
* Add support for `aeonPay`, `auPay`, `dbarai`, `merpay`, and `rakutenPay` on `Mandate.payment_method_details`, `PaymentIntent.payment_method_options`, `PaymentIntentConfirmParams.payment_method_options`, `PaymentIntentCreateParams.payment_method_options`, `PaymentIntentUpdateParams.payment_method_options`, and `SetupAttempt.payment_method_details`
* Add support for `stripe` on `PaymentAttemptRecord.processor_details` and `PaymentRecord.processor_details`
* ⚠️ Remove support for `staticAddress` on `PaymentIntent.payment_method_options.crypto.deposit_options`, `PaymentIntentConfirmParams.payment_method_options.crypto.deposit_options`, `PaymentIntentCreateParams.payment_method_options.crypto.deposit_options`, and `PaymentIntentUpdateParams.payment_method_options.crypto.deposit_options`
* ⚠️ Remove support for values `ethereum` and `polygon` from enums `PaymentIntentConfirmParams.payment_method_options.crypto.deposit_options.networks`, `PaymentIntentCreateParams.payment_method_options.crypto.deposit_options.networks`, and `PaymentIntentUpdateParams.payment_method_options.crypto.deposit_options.networks`
* ⚠️ Remove support for values `ethereum` and `polygon` from enums `PaymentIntentConfirmParams.payment_method_options.crypto.transaction_verification_options.network`, `PaymentIntentCreateParams.payment_method_options.crypto.transaction_verification_options.network`, `PaymentIntentSimulateCryptoDepositParams.network`, and `PaymentIntentUpdateParams.payment_method_options.crypto.transaction_verification_options.network`
* ⚠️ Add support for new values `ousd` and `phantom_cash` on enum `PaymentIntentSimulateCryptoDepositParams.tokenCurrency`
* ⚠️ Remove support for values `usdg` and `usdp` from enum `PaymentIntentSimulateCryptoDepositParams.tokenCurrency`
* ⚠️ Remove support for `ethereum` and `polygon` on `PaymentIntent.next_action.crypto_display_details.deposit_addresses`
* ⚠️ Remove support for `refundAddress` on `PaymentIntent.next_action.crypto_display_details.deposit_addresses.base`, `PaymentIntent.next_action.crypto_display_details.deposit_addresses.solana`, and `PaymentIntent.next_action.crypto_display_details.deposit_addresses.tempo`
* Add support for new values `aeon_pay`, `au_pay`, `dbarai`, `merpay`, and `rakuten_pay` on enums `PaymentLinkCreateParams.paymentMethodTypes` and `PaymentLinkUpdateParams.paymentMethodTypes`
* Add support for `carecredit` and `getflex` on `PaymentMethodConfigurationCreateParams`, `PaymentMethodConfigurationUpdateParams`, `PaymentMethodConfiguration`, and `SetupAttempt.payment_method_details`
* Add support for `sezzle` on `PaymentMethodConfigurationCreateParams`, `PaymentMethodConfigurationUpdateParams`, and `PaymentMethodConfiguration`
* Add support for `additionalDetails` on `radar.AccountEvaluation.signals.account_sharing` and `radar.AccountEvaluation.signals.multi_accounting`
* ⚠️ Change type of `RefundCreateParams.payment_method_data.type` from `enum` to `literal('gift_card')`
* Change `sharedpayment.IssuedTokenCreateParams.sellerDetails` to be optional
* Add support for `treasuryTippedOccupationCode` on `tax.Form.us_1099_k`, `tax.Form.us_1099_misc`, and `tax.Form.us_1099_nec`
* Add support for `giftCard` on `terminal.Reader.action.refund_payment.refund_payment_config` and `terminal.ReaderRefundPaymentParams.refund_payment_config`
* Add support for `tieringMode` on `v2.billing.Contract.pricing_lines.data[].pricing.price_details.pricing_overrides.data[].overwrite_price`
* Add support for `chf`, `hkd`, `huf`, `jpy`, `ron`, and `zar` on `v2.core.Account.configuration.money_manager.capabilities.business_storage.inbound`, `v2.core.Account.configuration.money_manager.capabilities.business_storage.outbound`, `v2.core.AccountCreateParams.configuration.money_manager.capabilities.business_storage.inbound`, `v2.core.AccountCreateParams.configuration.money_manager.capabilities.business_storage.outbound`, `v2.core.AccountUpdateParams.configuration.money_manager.capabilities.business_storage.inbound`, and `v2.core.AccountUpdateParams.configuration.money_manager.capabilities.business_storage.outbound`
* Add support for `reservesFunds` on `v2.core.Account.future_requirements.entries[].impact` and `v2.core.Account.requirements.entries[].impact`
* Add support for `selfCustodialWallet` on `v2.core.Account.identity.attestations.terms_of_service`, `v2.core.AccountCreateParams.identity.attestations.terms_of_service`, and `v2.core.AccountUpdateParams.identity.attestations.terms_of_service`
* Add support for `canceledAt` on `v2.core.FeeBatch.status_transitions`
* Add support for `status` on `v2.core.FeeEntry`
* Add support for `sharedPaymentTokenIssuer` on `v2.core.FeeEntry.charged_by`
* Add support for `flowSettings` on `v2.moneymanagement.FinancialAccountUpdateParams` and `v2.moneymanagement.FinancialAccount`
* Add support for `disputed` on `v2.moneymanagement.ReceivedDebit`
* Add support for `iban` on `v2.moneymanagement.ReceivedDebit.bank_transfer.originating_bank_account`
* Add support for `ach` on `v2.moneymanagement.SpendingMandate.bank_transfer`
* Add support for `disputeAdjustment` on `v2.moneymanagement.Transaction.flow` and `v2.moneymanagement.TransactionEntry.transaction_details.flow`
* Add support for `userBuyerClassification` on `v2.signals.AccountEvaluation.evaluated_signals` and `v2.signals.AccountSignal`
* Add support for new value `user_buyer_classification` on enum `v2.signals.AccountSignalListParams.type`
* Add support for new value `user_buyer_classification` on enum `v2.signals.AccountEvaluationCreateParams.requestedSignals`
* Add support for `networkDetails` on `v2.moneymanagement.FinancialAddressDebitSimulationDebitParams`
* Add support for new value `sepa` on enum `v2.moneymanagement.FinancialAddressDebitSimulationDebitParams.network`
* Add support for `network` on `v2.moneymanagement.SpendingMandateListParams`
* Add support for `statuses` on `v2.core.FeeBatchListParams`
* Add support for new value `user_buyer_classification` on enum `v2.core.AccountEvaluationCreateParams.signals`
* ⚠️ Add support for `unitAmountDecimal` on `v2.billing.ContractCreateParams.terms[].scheduled_fee.bill_schedule.custom[]`, `v2.billing.ContractUpdateParams.actions[].add_term.scheduled_fee.bill_schedule.custom[]`, and `v2.billing.ContractUpdateParams.actions[].update_term.scheduled_fee.bill_schedule.custom[]`
* Add support for new values `business_storage.inbound.chf`, `business_storage.inbound.hkd`, `business_storage.inbound.huf`, `business_storage.inbound.jpy`, `business_storage.inbound.ron`, `business_storage.inbound.zar`, `business_storage.outbound.chf`, `business_storage.outbound.hkd`, `business_storage.outbound.huf`, `business_storage.outbound.jpy`, `business_storage.outbound.ron`, and `business_storage.outbound.zar` on enum `EventsV2CoreAccountIncludingConfigurationMoneyManagerCapabilityStatusUpdatedEvent.updatedCapability`
* Add support for event notifications `V2MoneyManagementDisputeCreatedEvent`, `V2MoneyManagementDisputeLostEvent`, `V2MoneyManagementDisputeUpdatedEvent`, and `V2MoneyManagementDisputeWonEvent` with related object `v2.moneymanagement.Dispute`
* Add support for event notification `V2MoneyManagementDisputeAdjustmentCreatedEvent` with related object `v2.moneymanagement.DisputeAdjustment`
* Add support for event notification `V2RiskEvaluationOutcomeDelinquencyReadyEvent` with related object `v2.risk.EvaluationOutcome`
