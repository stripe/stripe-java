// File generated from our OpenAPI spec
package com.stripe.model.v2;

import com.stripe.model.StripeObject;
import com.stripe.model.v2.core.Event;
import java.util.HashMap;
import java.util.Map;

/**
 * Event data class look up used in event deserialization. The key to look up is `object` string of
 * the model.
 *
 * <p>For internal use by Stripe SDK only.
 */
public final class EventDataClassLookup {
  public static final Map<String, Class<? extends StripeObject>> classLookup = new HashMap<>();
  public static final Map<String, Class<? extends Event>> eventClassLookup = new HashMap<>();

  static {
    classLookup.put("account", com.stripe.model.Account.class);
    classLookup.put("application_fee", com.stripe.model.ApplicationFee.class);
    classLookup.put("balance", com.stripe.model.Balance.class);
    classLookup.put("balance_settings", com.stripe.model.BalanceSettings.class);
    classLookup.put("capability", com.stripe.model.Capability.class);
    classLookup.put("cash_balance", com.stripe.model.CashBalance.class);
    classLookup.put("charge", com.stripe.model.Charge.class);
    classLookup.put("coupon", com.stripe.model.Coupon.class);
    classLookup.put("credit_note", com.stripe.model.CreditNote.class);
    classLookup.put("customer", com.stripe.model.Customer.class);
    classLookup.put(
        "customer_cash_balance_transaction", com.stripe.model.CustomerCashBalanceTransaction.class);
    classLookup.put("discount", com.stripe.model.Discount.class);
    classLookup.put("dispute", com.stripe.model.Dispute.class);
    classLookup.put("fee_refund", com.stripe.model.FeeRefund.class);
    classLookup.put("file", com.stripe.model.File.class);
    classLookup.put("invoice", com.stripe.model.Invoice.class);
    classLookup.put("invoice_payment", com.stripe.model.InvoicePayment.class);
    classLookup.put("invoiceitem", com.stripe.model.InvoiceItem.class);
    classLookup.put("mandate", com.stripe.model.Mandate.class);
    classLookup.put("payment_intent", com.stripe.model.PaymentIntent.class);
    classLookup.put("payment_link", com.stripe.model.PaymentLink.class);
    classLookup.put("payment_method", com.stripe.model.PaymentMethod.class);
    classLookup.put("payout", com.stripe.model.Payout.class);
    classLookup.put("person", com.stripe.model.Person.class);
    classLookup.put("plan", com.stripe.model.Plan.class);
    classLookup.put("price", com.stripe.model.Price.class);
    classLookup.put("product", com.stripe.model.Product.class);
    classLookup.put("promotion_code", com.stripe.model.PromotionCode.class);
    classLookup.put("quote", com.stripe.model.Quote.class);
    classLookup.put("refund", com.stripe.model.Refund.class);
    classLookup.put("review", com.stripe.model.Review.class);
    classLookup.put("setup_intent", com.stripe.model.SetupIntent.class);
    classLookup.put("source", com.stripe.model.Source.class);
    classLookup.put("subscription", com.stripe.model.Subscription.class);
    classLookup.put("subscription_schedule", com.stripe.model.SubscriptionSchedule.class);
    classLookup.put("tax_id", com.stripe.model.TaxId.class);
    classLookup.put("tax_rate", com.stripe.model.TaxRate.class);
    classLookup.put("topup", com.stripe.model.Topup.class);
    classLookup.put("transfer", com.stripe.model.Transfer.class);

    classLookup.put("apps.install", com.stripe.model.apps.Install.class);

    classLookup.put("billing.alert", com.stripe.model.billing.Alert.class);
    classLookup.put(
        "billing.credit_balance_transaction",
        com.stripe.model.billing.CreditBalanceTransaction.class);
    classLookup.put("billing.credit_grant", com.stripe.model.billing.CreditGrant.class);
    classLookup.put("billing.meter", com.stripe.model.billing.Meter.class);

    classLookup.put(
        "billing_portal.configuration", com.stripe.model.billingportal.Configuration.class);

    classLookup.put("checkout.session", com.stripe.model.checkout.Session.class);

    classLookup.put("climate.order", com.stripe.model.climate.Order.class);
    classLookup.put("climate.product", com.stripe.model.climate.Product.class);

    classLookup.put(
        "financial_connections.account", com.stripe.model.financialconnections.Account.class);

    classLookup.put(
        "identity.verification_session", com.stripe.model.identity.VerificationSession.class);

    classLookup.put("issuing.authorization", com.stripe.model.issuing.Authorization.class);
    classLookup.put("issuing.card", com.stripe.model.issuing.Card.class);
    classLookup.put("issuing.cardholder", com.stripe.model.issuing.Cardholder.class);
    classLookup.put("issuing.dispute", com.stripe.model.issuing.Dispute.class);
    classLookup.put(
        "issuing.personalization_design", com.stripe.model.issuing.PersonalizationDesign.class);
    classLookup.put("issuing.token", com.stripe.model.issuing.Token.class);
    classLookup.put("issuing.transaction", com.stripe.model.issuing.Transaction.class);

    classLookup.put("radar.early_fraud_warning", com.stripe.model.radar.EarlyFraudWarning.class);

    classLookup.put("reporting.report_type", com.stripe.model.reporting.ReportType.class);

    classLookup.put("scheduled_query_run", com.stripe.model.sigma.ScheduledQueryRun.class);

    classLookup.put("tax.settings", com.stripe.model.tax.Settings.class);

    classLookup.put("terminal.reader", com.stripe.model.terminal.Reader.class);

    classLookup.put("test_helpers.test_clock", com.stripe.model.testhelpers.TestClock.class);

    classLookup.put("treasury.received_debit", com.stripe.model.treasury.ReceivedDebit.class);

    classLookup.put("v2.billing.contract", com.stripe.model.v2.billing.Contract.class);
    classLookup.put("v2.billing.contract_term", com.stripe.model.v2.billing.ContractTerm.class);
    classLookup.put(
        "v2.billing.contract_term_quantity_change",
        com.stripe.model.v2.billing.ContractTermQuantityChange.class);
    classLookup.put("v2.billing.meter_event", com.stripe.model.v2.billing.MeterEvent.class);
    classLookup.put(
        "v2.billing.meter_event_adjustment",
        com.stripe.model.v2.billing.MeterEventAdjustment.class);
    classLookup.put(
        "v2.billing.meter_event_session", com.stripe.model.v2.billing.MeterEventSession.class);

    classLookup.put(
        "v2.commerce.product_catalog_import",
        com.stripe.model.v2.commerce.ProductCatalogImport.class);

    classLookup.put("v2.core.account", com.stripe.model.v2.core.Account.class);
    classLookup.put("v2.core.account_link", com.stripe.model.v2.core.AccountLink.class);
    classLookup.put("v2.core.account_person", com.stripe.model.v2.core.AccountPerson.class);
    classLookup.put(
        "v2.core.account_person_token", com.stripe.model.v2.core.AccountPersonToken.class);
    classLookup.put("v2.core.account_token", com.stripe.model.v2.core.AccountToken.class);
    classLookup.put("v2.core.approval_request", com.stripe.model.v2.core.ApprovalRequest.class);
    classLookup.put("v2.core.batch_job", com.stripe.model.v2.core.BatchJob.class);
    classLookup.put("v2.core.claimable_sandbox", com.stripe.model.v2.core.ClaimableSandbox.class);
    classLookup.put("v2.core.event", com.stripe.model.v2.core.Event.class);
    classLookup.put("v2.core.event_destination", com.stripe.model.v2.core.EventDestination.class);

    classLookup.put(
        "v2.core.vault.gb_bank_account", com.stripe.model.v2.core.vault.GbBankAccount.class);
    classLookup.put(
        "v2.core.vault.us_bank_account", com.stripe.model.v2.core.vault.UsBankAccount.class);

    classLookup.put("v2.data.query_run", com.stripe.model.v2.data.QueryRun.class);
    classLookup.put("v2.data.report", com.stripe.model.v2.data.Report.class);
    classLookup.put("v2.data.report_run", com.stripe.model.v2.data.ReportRun.class);
    classLookup.put("v2.data.schema", com.stripe.model.v2.data.Schema.class);

    classLookup.put(
        "v2.data.reporting.query_run", com.stripe.model.v2.data.reporting.QueryRun.class);

    classLookup.put("v2.extend.workflow", com.stripe.model.v2.extend.Workflow.class);
    classLookup.put("v2.extend.workflow_run", com.stripe.model.v2.extend.WorkflowRun.class);

    classLookup.put("v2.iam.activity_log", com.stripe.model.v2.iam.ActivityLog.class);

    classLookup.put(
        "v2.money_management.adjustment", com.stripe.model.v2.moneymanagement.Adjustment.class);
    classLookup.put(
        "v2.money_management.currency_conversion",
        com.stripe.model.v2.moneymanagement.CurrencyConversion.class);
    classLookup.put(
        "v2.money_management.financial_account",
        com.stripe.model.v2.moneymanagement.FinancialAccount.class);
    classLookup.put(
        "v2.money_management.financial_address",
        com.stripe.model.v2.moneymanagement.FinancialAddress.class);
    classLookup.put(
        "v2.money_management.financial_address_credit_simulation",
        com.stripe.model.v2.moneymanagement.FinancialAddressCreditSimulation.class);
    classLookup.put(
        "v2.money_management.financial_address_debit_simulation",
        com.stripe.model.v2.moneymanagement.FinancialAddressDebitSimulation.class);
    classLookup.put(
        "v2.money_management.financial_address_generated_microdeposits",
        com.stripe.model.v2.moneymanagement.FinancialAddressGeneratedMicrodeposits.class);
    classLookup.put(
        "v2.money_management.inbound_transfer",
        com.stripe.model.v2.moneymanagement.InboundTransfer.class);
    classLookup.put(
        "v2.money_management.outbound_payment",
        com.stripe.model.v2.moneymanagement.OutboundPayment.class);
    classLookup.put(
        "v2.money_management.outbound_payment_quote",
        com.stripe.model.v2.moneymanagement.OutboundPaymentQuote.class);
    classLookup.put(
        "v2.money_management.outbound_setup_intent",
        com.stripe.model.v2.moneymanagement.OutboundSetupIntent.class);
    classLookup.put(
        "v2.money_management.outbound_transfer",
        com.stripe.model.v2.moneymanagement.OutboundTransfer.class);
    classLookup.put(
        "v2.money_management.payout_intent",
        com.stripe.model.v2.moneymanagement.PayoutIntent.class);
    classLookup.put(
        "v2.money_management.payout_method",
        com.stripe.model.v2.moneymanagement.PayoutMethod.class);
    classLookup.put(
        "v2.money_management.payout_methods_bank_account_spec",
        com.stripe.model.v2.moneymanagement.PayoutMethodsBankAccountSpec.class);
    classLookup.put(
        "v2.money_management.received_credit",
        com.stripe.model.v2.moneymanagement.ReceivedCredit.class);
    classLookup.put(
        "v2.money_management.received_debit",
        com.stripe.model.v2.moneymanagement.ReceivedDebit.class);
    classLookup.put(
        "v2.money_management.recipient_verification",
        com.stripe.model.v2.moneymanagement.RecipientVerification.class);
    classLookup.put(
        "v2.money_management.spending_mandate",
        com.stripe.model.v2.moneymanagement.SpendingMandate.class);
    classLookup.put(
        "v2.money_management.transaction", com.stripe.model.v2.moneymanagement.Transaction.class);
    classLookup.put(
        "v2.money_management.transaction_entry",
        com.stripe.model.v2.moneymanagement.TransactionEntry.class);

    classLookup.put(
        "v2.network.business_profile", com.stripe.model.v2.network.BusinessProfile.class);

    classLookup.put(
        "v2.orchestrated_commerce.agreement",
        com.stripe.model.v2.orchestratedcommerce.Agreement.class);

    classLookup.put(
        "v2.payments.off_session_payment", com.stripe.model.v2.payments.OffSessionPayment.class);

    classLookup.put(
        "v2.signals.account_activity", com.stripe.model.v2.signals.AccountActivity.class);
    classLookup.put(
        "v2.signals.account_evaluation", com.stripe.model.v2.signals.AccountEvaluation.class);
    classLookup.put("v2.signals.account_signal", com.stripe.model.v2.signals.AccountSignal.class);

    eventClassLookup.put(
        "v1.account.application.authorized",
        com.stripe.events.V1AccountApplicationAuthorizedEvent.class);
    eventClassLookup.put(
        "v1.account.application.deauthorized",
        com.stripe.events.V1AccountApplicationDeauthorizedEvent.class);
    eventClassLookup.put(
        "v1.account.business_type_changed",
        com.stripe.events.V1AccountBusinessTypeChangedEvent.class);
    eventClassLookup.put(
        "v1.account.details_submitted", com.stripe.events.V1AccountDetailsSubmittedEvent.class);
    eventClassLookup.put(
        "v1.account.external_account.created",
        com.stripe.events.V1AccountExternalAccountCreatedEvent.class);
    eventClassLookup.put(
        "v1.account.external_account.default_for_currency_changed",
        com.stripe.events.V1AccountExternalAccountDefaultForCurrencyChangedEvent.class);
    eventClassLookup.put(
        "v1.account.external_account.deleted",
        com.stripe.events.V1AccountExternalAccountDeletedEvent.class);
    eventClassLookup.put(
        "v1.account.external_account.errored",
        com.stripe.events.V1AccountExternalAccountErroredEvent.class);
    eventClassLookup.put(
        "v1.account.external_account.payout_method_added",
        com.stripe.events.V1AccountExternalAccountPayoutMethodAddedEvent.class);
    eventClassLookup.put(
        "v1.account.external_account.payout_method_removed",
        com.stripe.events.V1AccountExternalAccountPayoutMethodRemovedEvent.class);
    eventClassLookup.put(
        "v1.account.external_account.tokenized_account_number_deactivated",
        com.stripe.events.V1AccountExternalAccountTokenizedAccountNumberDeactivatedEvent.class);
    eventClassLookup.put(
        "v1.account.external_account.updated",
        com.stripe.events.V1AccountExternalAccountUpdatedEvent.class);
    eventClassLookup.put(
        "v1.account.external_account.verification_failed",
        com.stripe.events.V1AccountExternalAccountVerificationFailedEvent.class);
    eventClassLookup.put(
        "v1.account.requirements_changed",
        com.stripe.events.V1AccountRequirementsChangedEvent.class);
    eventClassLookup.put(
        "v1.account.tos_acceptance_changed",
        com.stripe.events.V1AccountTosAcceptanceChangedEvent.class);
    eventClassLookup.put("v1.account.updated", com.stripe.events.V1AccountUpdatedEvent.class);
    eventClassLookup.put(
        "v1.application_fee.created", com.stripe.events.V1ApplicationFeeCreatedEvent.class);
    eventClassLookup.put(
        "v1.application_fee.refund.updated",
        com.stripe.events.V1ApplicationFeeRefundUpdatedEvent.class);
    eventClassLookup.put(
        "v1.application_fee.refunded", com.stripe.events.V1ApplicationFeeRefundedEvent.class);
    eventClassLookup.put(
        "v1.apps.install.created", com.stripe.events.V1AppsInstallCreatedEvent.class);
    eventClassLookup.put(
        "v1.apps.install.deleted", com.stripe.events.V1AppsInstallDeletedEvent.class);
    eventClassLookup.put(
        "v1.apps.install.updated", com.stripe.events.V1AppsInstallUpdatedEvent.class);
    eventClassLookup.put("v1.balance.available", com.stripe.events.V1BalanceAvailableEvent.class);
    eventClassLookup.put(
        "v1.balance_settings.updated", com.stripe.events.V1BalanceSettingsUpdatedEvent.class);
    eventClassLookup.put(
        "v1.billing.alert.triggered", com.stripe.events.V1BillingAlertTriggeredEvent.class);
    eventClassLookup.put(
        "v1.billing.credit_balance_transaction.created",
        com.stripe.events.V1BillingCreditBalanceTransactionCreatedEvent.class);
    eventClassLookup.put(
        "v1.billing.credit_grant.created",
        com.stripe.events.V1BillingCreditGrantCreatedEvent.class);
    eventClassLookup.put(
        "v1.billing.credit_grant.expires_at_changed",
        com.stripe.events.V1BillingCreditGrantExpiresAtChangedEvent.class);
    eventClassLookup.put(
        "v1.billing.credit_grant.updated",
        com.stripe.events.V1BillingCreditGrantUpdatedEvent.class);
    eventClassLookup.put(
        "v1.billing.credit_grant.voided", com.stripe.events.V1BillingCreditGrantVoidedEvent.class);
    eventClassLookup.put(
        "v1.billing.meter.created", com.stripe.events.V1BillingMeterCreatedEvent.class);
    eventClassLookup.put(
        "v1.billing.meter.deactivated", com.stripe.events.V1BillingMeterDeactivatedEvent.class);
    eventClassLookup.put(
        "v1.billing.meter.error_report_triggered",
        com.stripe.events.V1BillingMeterErrorReportTriggeredEvent.class);
    eventClassLookup.put(
        "v1.billing.meter.no_meter_found", com.stripe.events.V1BillingMeterNoMeterFoundEvent.class);
    eventClassLookup.put(
        "v1.billing.meter.reactivated", com.stripe.events.V1BillingMeterReactivatedEvent.class);
    eventClassLookup.put(
        "v1.billing.meter.updated", com.stripe.events.V1BillingMeterUpdatedEvent.class);
    eventClassLookup.put(
        "v1.billing_portal.configuration.created",
        com.stripe.events.V1BillingPortalConfigurationCreatedEvent.class);
    eventClassLookup.put(
        "v1.billing_portal.configuration.deactivated",
        com.stripe.events.V1BillingPortalConfigurationDeactivatedEvent.class);
    eventClassLookup.put(
        "v1.billing_portal.configuration.features_changed",
        com.stripe.events.V1BillingPortalConfigurationFeaturesChangedEvent.class);
    eventClassLookup.put(
        "v1.billing_portal.configuration.reactivated",
        com.stripe.events.V1BillingPortalConfigurationReactivatedEvent.class);
    eventClassLookup.put(
        "v1.billing_portal.configuration.updated",
        com.stripe.events.V1BillingPortalConfigurationUpdatedEvent.class);
    eventClassLookup.put(
        "v1.billing_portal.session.created",
        com.stripe.events.V1BillingPortalSessionCreatedEvent.class);
    eventClassLookup.put("v1.capability.active", com.stripe.events.V1CapabilityActiveEvent.class);
    eventClassLookup.put(
        "v1.capability.inactive", com.stripe.events.V1CapabilityInactiveEvent.class);
    eventClassLookup.put(
        "v1.capability.requirements_changed",
        com.stripe.events.V1CapabilityRequirementsChangedEvent.class);
    eventClassLookup.put(
        "v1.capability.unrequested", com.stripe.events.V1CapabilityUnrequestedEvent.class);
    eventClassLookup.put("v1.capability.updated", com.stripe.events.V1CapabilityUpdatedEvent.class);
    eventClassLookup.put(
        "v1.cash_balance.funds_available",
        com.stripe.events.V1CashBalanceFundsAvailableEvent.class);
    eventClassLookup.put(
        "v1.charge.balance_transaction_created",
        com.stripe.events.V1ChargeBalanceTransactionCreatedEvent.class);
    eventClassLookup.put("v1.charge.captured", com.stripe.events.V1ChargeCapturedEvent.class);
    eventClassLookup.put(
        "v1.charge.dispute.appeal_needs_response",
        com.stripe.events.V1ChargeDisputeAppealNeedsResponseEvent.class);
    eventClassLookup.put(
        "v1.charge.dispute.appeal_under_review",
        com.stripe.events.V1ChargeDisputeAppealUnderReviewEvent.class);
    eventClassLookup.put(
        "v1.charge.dispute.closed", com.stripe.events.V1ChargeDisputeClosedEvent.class);
    eventClassLookup.put(
        "v1.charge.dispute.created", com.stripe.events.V1ChargeDisputeCreatedEvent.class);
    eventClassLookup.put(
        "v1.charge.dispute.enhanced_eligibility_changed",
        com.stripe.events.V1ChargeDisputeEnhancedEligibilityChangedEvent.class);
    eventClassLookup.put(
        "v1.charge.dispute.evidence_due_by_changed",
        com.stripe.events.V1ChargeDisputeEvidenceDueByChangedEvent.class);
    eventClassLookup.put(
        "v1.charge.dispute.funds_reinstated",
        com.stripe.events.V1ChargeDisputeFundsReinstatedEvent.class);
    eventClassLookup.put(
        "v1.charge.dispute.funds_withdrawn",
        com.stripe.events.V1ChargeDisputeFundsWithdrawnEvent.class);
    eventClassLookup.put(
        "v1.charge.dispute.lost", com.stripe.events.V1ChargeDisputeLostEvent.class);
    eventClassLookup.put(
        "v1.charge.dispute.needs_response",
        com.stripe.events.V1ChargeDisputeNeedsResponseEvent.class);
    eventClassLookup.put(
        "v1.charge.dispute.prevented", com.stripe.events.V1ChargeDisputePreventedEvent.class);
    eventClassLookup.put(
        "v1.charge.dispute.smart_disputes_available",
        com.stripe.events.V1ChargeDisputeSmartDisputesAvailableEvent.class);
    eventClassLookup.put(
        "v1.charge.dispute.smart_disputes_requires_evidence",
        com.stripe.events.V1ChargeDisputeSmartDisputesRequiresEvidenceEvent.class);
    eventClassLookup.put(
        "v1.charge.dispute.smart_disputes_unavailable",
        com.stripe.events.V1ChargeDisputeSmartDisputesUnavailableEvent.class);
    eventClassLookup.put(
        "v1.charge.dispute.under_review", com.stripe.events.V1ChargeDisputeUnderReviewEvent.class);
    eventClassLookup.put(
        "v1.charge.dispute.updated", com.stripe.events.V1ChargeDisputeUpdatedEvent.class);
    eventClassLookup.put(
        "v1.charge.dispute.warning_closed",
        com.stripe.events.V1ChargeDisputeWarningClosedEvent.class);
    eventClassLookup.put(
        "v1.charge.dispute.warning_needs_response",
        com.stripe.events.V1ChargeDisputeWarningNeedsResponseEvent.class);
    eventClassLookup.put(
        "v1.charge.dispute.warning_under_review",
        com.stripe.events.V1ChargeDisputeWarningUnderReviewEvent.class);
    eventClassLookup.put("v1.charge.dispute.won", com.stripe.events.V1ChargeDisputeWonEvent.class);
    eventClassLookup.put("v1.charge.disputed", com.stripe.events.V1ChargeDisputedEvent.class);
    eventClassLookup.put("v1.charge.expired", com.stripe.events.V1ChargeExpiredEvent.class);
    eventClassLookup.put("v1.charge.failed", com.stripe.events.V1ChargeFailedEvent.class);
    eventClassLookup.put(
        "v1.charge.fraud_details_updated",
        com.stripe.events.V1ChargeFraudDetailsUpdatedEvent.class);
    eventClassLookup.put("v1.charge.pending", com.stripe.events.V1ChargePendingEvent.class);
    eventClassLookup.put(
        "v1.charge.reauthorization_failed",
        com.stripe.events.V1ChargeReauthorizationFailedEvent.class);
    eventClassLookup.put(
        "v1.charge.reauthorization_succeeded",
        com.stripe.events.V1ChargeReauthorizationSucceededEvent.class);
    eventClassLookup.put(
        "v1.charge.refund.updated", com.stripe.events.V1ChargeRefundUpdatedEvent.class);
    eventClassLookup.put("v1.charge.refunded", com.stripe.events.V1ChargeRefundedEvent.class);
    eventClassLookup.put("v1.charge.succeeded", com.stripe.events.V1ChargeSucceededEvent.class);
    eventClassLookup.put("v1.charge.updated", com.stripe.events.V1ChargeUpdatedEvent.class);
    eventClassLookup.put(
        "v1.checkout.session.async_payment_failed",
        com.stripe.events.V1CheckoutSessionAsyncPaymentFailedEvent.class);
    eventClassLookup.put(
        "v1.checkout.session.async_payment_succeeded",
        com.stripe.events.V1CheckoutSessionAsyncPaymentSucceededEvent.class);
    eventClassLookup.put(
        "v1.checkout.session.completed", com.stripe.events.V1CheckoutSessionCompletedEvent.class);
    eventClassLookup.put(
        "v1.checkout.session.created", com.stripe.events.V1CheckoutSessionCreatedEvent.class);
    eventClassLookup.put(
        "v1.checkout.session.expired", com.stripe.events.V1CheckoutSessionExpiredEvent.class);
    eventClassLookup.put(
        "v1.climate.order.canceled", com.stripe.events.V1ClimateOrderCanceledEvent.class);
    eventClassLookup.put(
        "v1.climate.order.created", com.stripe.events.V1ClimateOrderCreatedEvent.class);
    eventClassLookup.put(
        "v1.climate.order.delayed", com.stripe.events.V1ClimateOrderDelayedEvent.class);
    eventClassLookup.put(
        "v1.climate.order.delivered", com.stripe.events.V1ClimateOrderDeliveredEvent.class);
    eventClassLookup.put(
        "v1.climate.order.product_substituted",
        com.stripe.events.V1ClimateOrderProductSubstitutedEvent.class);
    eventClassLookup.put(
        "v1.climate.product.created", com.stripe.events.V1ClimateProductCreatedEvent.class);
    eventClassLookup.put(
        "v1.climate.product.pricing_updated",
        com.stripe.events.V1ClimateProductPricingUpdatedEvent.class);
    eventClassLookup.put("v1.coupon.created", com.stripe.events.V1CouponCreatedEvent.class);
    eventClassLookup.put("v1.coupon.deleted", com.stripe.events.V1CouponDeletedEvent.class);
    eventClassLookup.put("v1.coupon.updated", com.stripe.events.V1CouponUpdatedEvent.class);
    eventClassLookup.put(
        "v1.credit_note.created", com.stripe.events.V1CreditNoteCreatedEvent.class);
    eventClassLookup.put(
        "v1.credit_note.updated", com.stripe.events.V1CreditNoteUpdatedEvent.class);
    eventClassLookup.put("v1.credit_note.voided", com.stripe.events.V1CreditNoteVoidedEvent.class);
    eventClassLookup.put(
        "v1.customer.address_changed", com.stripe.events.V1CustomerAddressChangedEvent.class);
    eventClassLookup.put("v1.customer.created", com.stripe.events.V1CustomerCreatedEvent.class);
    eventClassLookup.put(
        "v1.customer.default_source_changed",
        com.stripe.events.V1CustomerDefaultSourceChangedEvent.class);
    eventClassLookup.put("v1.customer.deleted", com.stripe.events.V1CustomerDeletedEvent.class);
    eventClassLookup.put(
        "v1.customer.delinquent", com.stripe.events.V1CustomerDelinquentEvent.class);
    eventClassLookup.put(
        "v1.customer.discount.created", com.stripe.events.V1CustomerDiscountCreatedEvent.class);
    eventClassLookup.put(
        "v1.customer.discount.deleted", com.stripe.events.V1CustomerDiscountDeletedEvent.class);
    eventClassLookup.put(
        "v1.customer.discount.source_changed",
        com.stripe.events.V1CustomerDiscountSourceChangedEvent.class);
    eventClassLookup.put(
        "v1.customer.discount.updated", com.stripe.events.V1CustomerDiscountUpdatedEvent.class);
    eventClassLookup.put(
        "v1.customer.invoice_settings_changed",
        com.stripe.events.V1CustomerInvoiceSettingsChangedEvent.class);
    eventClassLookup.put(
        "v1.customer.no_longer_delinquent",
        com.stripe.events.V1CustomerNoLongerDelinquentEvent.class);
    eventClassLookup.put(
        "v1.customer.no_longer_tax_exempt",
        com.stripe.events.V1CustomerNoLongerTaxExemptEvent.class);
    eventClassLookup.put(
        "v1.customer.source.errored", com.stripe.events.V1CustomerSourceErroredEvent.class);
    eventClassLookup.put(
        "v1.customer.source.expiration_changed",
        com.stripe.events.V1CustomerSourceExpirationChangedEvent.class);
    eventClassLookup.put(
        "v1.customer.source.tokenized_account_number_deactivated",
        com.stripe.events.V1CustomerSourceTokenizedAccountNumberDeactivatedEvent.class);
    eventClassLookup.put(
        "v1.customer.source.validated", com.stripe.events.V1CustomerSourceValidatedEvent.class);
    eventClassLookup.put(
        "v1.customer.source.verification_failed",
        com.stripe.events.V1CustomerSourceVerificationFailedEvent.class);
    eventClassLookup.put(
        "v1.customer.source.verified", com.stripe.events.V1CustomerSourceVerifiedEvent.class);
    eventClassLookup.put(
        "v1.customer.subscription.active",
        com.stripe.events.V1CustomerSubscriptionActiveEvent.class);
    eventClassLookup.put(
        "v1.customer.subscription.cancel_at_changed",
        com.stripe.events.V1CustomerSubscriptionCancelAtChangedEvent.class);
    eventClassLookup.put(
        "v1.customer.subscription.created",
        com.stripe.events.V1CustomerSubscriptionCreatedEvent.class);
    eventClassLookup.put(
        "v1.customer.subscription.default_payment_method_changed",
        com.stripe.events.V1CustomerSubscriptionDefaultPaymentMethodChangedEvent.class);
    eventClassLookup.put(
        "v1.customer.subscription.deleted",
        com.stripe.events.V1CustomerSubscriptionDeletedEvent.class);
    eventClassLookup.put(
        "v1.customer.subscription.incomplete",
        com.stripe.events.V1CustomerSubscriptionIncompleteEvent.class);
    eventClassLookup.put(
        "v1.customer.subscription.incomplete_expired",
        com.stripe.events.V1CustomerSubscriptionIncompleteExpiredEvent.class);
    eventClassLookup.put(
        "v1.customer.subscription.item_added",
        com.stripe.events.V1CustomerSubscriptionItemAddedEvent.class);
    eventClassLookup.put(
        "v1.customer.subscription.item_price_changed",
        com.stripe.events.V1CustomerSubscriptionItemPriceChangedEvent.class);
    eventClassLookup.put(
        "v1.customer.subscription.item_quantity_changed",
        com.stripe.events.V1CustomerSubscriptionItemQuantityChangedEvent.class);
    eventClassLookup.put(
        "v1.customer.subscription.item_removed",
        com.stripe.events.V1CustomerSubscriptionItemRemovedEvent.class);
    eventClassLookup.put(
        "v1.customer.subscription.item_tax_rates_changed",
        com.stripe.events.V1CustomerSubscriptionItemTaxRatesChangedEvent.class);
    eventClassLookup.put(
        "v1.customer.subscription.past_due",
        com.stripe.events.V1CustomerSubscriptionPastDueEvent.class);
    eventClassLookup.put(
        "v1.customer.subscription.paused",
        com.stripe.events.V1CustomerSubscriptionPausedEvent.class);
    eventClassLookup.put(
        "v1.customer.subscription.pending_update_applied",
        com.stripe.events.V1CustomerSubscriptionPendingUpdateAppliedEvent.class);
    eventClassLookup.put(
        "v1.customer.subscription.pending_update_expired",
        com.stripe.events.V1CustomerSubscriptionPendingUpdateExpiredEvent.class);
    eventClassLookup.put(
        "v1.customer.subscription.resumed",
        com.stripe.events.V1CustomerSubscriptionResumedEvent.class);
    eventClassLookup.put(
        "v1.customer.subscription.trial_end_changed",
        com.stripe.events.V1CustomerSubscriptionTrialEndChangedEvent.class);
    eventClassLookup.put(
        "v1.customer.subscription.trial_will_end",
        com.stripe.events.V1CustomerSubscriptionTrialWillEndEvent.class);
    eventClassLookup.put(
        "v1.customer.subscription.trialing",
        com.stripe.events.V1CustomerSubscriptionTrialingEvent.class);
    eventClassLookup.put(
        "v1.customer.subscription.unpaid",
        com.stripe.events.V1CustomerSubscriptionUnpaidEvent.class);
    eventClassLookup.put(
        "v1.customer.subscription.updated",
        com.stripe.events.V1CustomerSubscriptionUpdatedEvent.class);
    eventClassLookup.put(
        "v1.customer.tax_exempt", com.stripe.events.V1CustomerTaxExemptEvent.class);
    eventClassLookup.put(
        "v1.customer.tax_exempt_reverse", com.stripe.events.V1CustomerTaxExemptReverseEvent.class);
    eventClassLookup.put(
        "v1.customer.tax_id.created", com.stripe.events.V1CustomerTaxIdCreatedEvent.class);
    eventClassLookup.put(
        "v1.customer.tax_id.deleted", com.stripe.events.V1CustomerTaxIdDeletedEvent.class);
    eventClassLookup.put(
        "v1.customer.tax_id.unavailable", com.stripe.events.V1CustomerTaxIdUnavailableEvent.class);
    eventClassLookup.put(
        "v1.customer.tax_id.unverified", com.stripe.events.V1CustomerTaxIdUnverifiedEvent.class);
    eventClassLookup.put(
        "v1.customer.tax_id.updated", com.stripe.events.V1CustomerTaxIdUpdatedEvent.class);
    eventClassLookup.put(
        "v1.customer.tax_id.verified", com.stripe.events.V1CustomerTaxIdVerifiedEvent.class);
    eventClassLookup.put("v1.customer.updated", com.stripe.events.V1CustomerUpdatedEvent.class);
    eventClassLookup.put(
        "v1.customer_cash_balance_transaction.created",
        com.stripe.events.V1CustomerCashBalanceTransactionCreatedEvent.class);
    eventClassLookup.put(
        "v1.entitlements.active_entitlement_summary.entitlement_added",
        com.stripe.events.V1EntitlementsActiveEntitlementSummaryEntitlementAddedEvent.class);
    eventClassLookup.put(
        "v1.entitlements.active_entitlement_summary.entitlement_removed",
        com.stripe.events.V1EntitlementsActiveEntitlementSummaryEntitlementRemovedEvent.class);
    eventClassLookup.put(
        "v1.entitlements.active_entitlement_summary.updated",
        com.stripe.events.V1EntitlementsActiveEntitlementSummaryUpdatedEvent.class);
    eventClassLookup.put("v1.file.created", com.stripe.events.V1FileCreatedEvent.class);
    eventClassLookup.put(
        "v1.financial_connections.account.account_numbers_updated",
        com.stripe.events.V1FinancialConnectionsAccountAccountNumbersUpdatedEvent.class);
    eventClassLookup.put(
        "v1.financial_connections.account.balance_refresh_failed",
        com.stripe.events.V1FinancialConnectionsAccountBalanceRefreshFailedEvent.class);
    eventClassLookup.put(
        "v1.financial_connections.account.balance_refresh_succeeded",
        com.stripe.events.V1FinancialConnectionsAccountBalanceRefreshSucceededEvent.class);
    eventClassLookup.put(
        "v1.financial_connections.account.created",
        com.stripe.events.V1FinancialConnectionsAccountCreatedEvent.class);
    eventClassLookup.put(
        "v1.financial_connections.account.deactivated",
        com.stripe.events.V1FinancialConnectionsAccountDeactivatedEvent.class);
    eventClassLookup.put(
        "v1.financial_connections.account.disconnected",
        com.stripe.events.V1FinancialConnectionsAccountDisconnectedEvent.class);
    eventClassLookup.put(
        "v1.financial_connections.account.expected_deactivation_date_updated",
        com.stripe.events.V1FinancialConnectionsAccountExpectedDeactivationDateUpdatedEvent.class);
    eventClassLookup.put(
        "v1.financial_connections.account.inferred_balances_refresh_failed",
        com.stripe.events.V1FinancialConnectionsAccountInferredBalancesRefreshFailedEvent.class);
    eventClassLookup.put(
        "v1.financial_connections.account.inferred_balances_refresh_succeeded",
        com.stripe.events.V1FinancialConnectionsAccountInferredBalancesRefreshSucceededEvent.class);
    eventClassLookup.put(
        "v1.financial_connections.account.ownership_refresh_failed",
        com.stripe.events.V1FinancialConnectionsAccountOwnershipRefreshFailedEvent.class);
    eventClassLookup.put(
        "v1.financial_connections.account.ownership_refresh_succeeded",
        com.stripe.events.V1FinancialConnectionsAccountOwnershipRefreshSucceededEvent.class);
    eventClassLookup.put(
        "v1.financial_connections.account.reactivated",
        com.stripe.events.V1FinancialConnectionsAccountReactivatedEvent.class);
    eventClassLookup.put(
        "v1.financial_connections.account.refreshed_balance",
        com.stripe.events.V1FinancialConnectionsAccountRefreshedBalanceEvent.class);
    eventClassLookup.put(
        "v1.financial_connections.account.refreshed_ownership",
        com.stripe.events.V1FinancialConnectionsAccountRefreshedOwnershipEvent.class);
    eventClassLookup.put(
        "v1.financial_connections.account.refreshed_transactions",
        com.stripe.events.V1FinancialConnectionsAccountRefreshedTransactionsEvent.class);
    eventClassLookup.put(
        "v1.financial_connections.account.risk_intelligence_refresh_failed",
        com.stripe.events.V1FinancialConnectionsAccountRiskIntelligenceRefreshFailedEvent.class);
    eventClassLookup.put(
        "v1.financial_connections.account.risk_intelligence_refresh_succeeded",
        com.stripe.events.V1FinancialConnectionsAccountRiskIntelligenceRefreshSucceededEvent.class);
    eventClassLookup.put(
        "v1.financial_connections.account.supported_payment_method_types_updated",
        com.stripe.events.V1FinancialConnectionsAccountSupportedPaymentMethodTypesUpdatedEvent
            .class);
    eventClassLookup.put(
        "v1.financial_connections.account.transactions_refresh_failed",
        com.stripe.events.V1FinancialConnectionsAccountTransactionsRefreshFailedEvent.class);
    eventClassLookup.put(
        "v1.financial_connections.account.transactions_refresh_succeeded",
        com.stripe.events.V1FinancialConnectionsAccountTransactionsRefreshSucceededEvent.class);
    eventClassLookup.put(
        "v1.financial_connections.account.upcoming_account_number_expiry",
        com.stripe.events.V1FinancialConnectionsAccountUpcomingAccountNumberExpiryEvent.class);
    eventClassLookup.put(
        "v1.financial_connections.account.upcoming_deactivation",
        com.stripe.events.V1FinancialConnectionsAccountUpcomingDeactivationEvent.class);
    eventClassLookup.put(
        "v1.identity.verification_session.canceled",
        com.stripe.events.V1IdentityVerificationSessionCanceledEvent.class);
    eventClassLookup.put(
        "v1.identity.verification_session.created",
        com.stripe.events.V1IdentityVerificationSessionCreatedEvent.class);
    eventClassLookup.put(
        "v1.identity.verification_session.processing",
        com.stripe.events.V1IdentityVerificationSessionProcessingEvent.class);
    eventClassLookup.put(
        "v1.identity.verification_session.redacted",
        com.stripe.events.V1IdentityVerificationSessionRedactedEvent.class);
    eventClassLookup.put(
        "v1.identity.verification_session.requires_input",
        com.stripe.events.V1IdentityVerificationSessionRequiresInputEvent.class);
    eventClassLookup.put(
        "v1.identity.verification_session.verified",
        com.stripe.events.V1IdentityVerificationSessionVerifiedEvent.class);
    eventClassLookup.put("v1.invoice.created", com.stripe.events.V1InvoiceCreatedEvent.class);
    eventClassLookup.put("v1.invoice.deleted", com.stripe.events.V1InvoiceDeletedEvent.class);
    eventClassLookup.put(
        "v1.invoice.discount_added", com.stripe.events.V1InvoiceDiscountAddedEvent.class);
    eventClassLookup.put(
        "v1.invoice.discount_removed", com.stripe.events.V1InvoiceDiscountRemovedEvent.class);
    eventClassLookup.put(
        "v1.invoice.finalization_failed", com.stripe.events.V1InvoiceFinalizationFailedEvent.class);
    eventClassLookup.put("v1.invoice.finalized", com.stripe.events.V1InvoiceFinalizedEvent.class);
    eventClassLookup.put(
        "v1.invoice.line_item_added", com.stripe.events.V1InvoiceLineItemAddedEvent.class);
    eventClassLookup.put(
        "v1.invoice.line_item_pricing_changed",
        com.stripe.events.V1InvoiceLineItemPricingChangedEvent.class);
    eventClassLookup.put(
        "v1.invoice.line_item_quantity_changed",
        com.stripe.events.V1InvoiceLineItemQuantityChangedEvent.class);
    eventClassLookup.put(
        "v1.invoice.line_item_removed", com.stripe.events.V1InvoiceLineItemRemovedEvent.class);
    eventClassLookup.put(
        "v1.invoice.marked_uncollectible",
        com.stripe.events.V1InvoiceMarkedUncollectibleEvent.class);
    eventClassLookup.put("v1.invoice.overdue", com.stripe.events.V1InvoiceOverdueEvent.class);
    eventClassLookup.put("v1.invoice.overpaid", com.stripe.events.V1InvoiceOverpaidEvent.class);
    eventClassLookup.put("v1.invoice.paid", com.stripe.events.V1InvoicePaidEvent.class);
    eventClassLookup.put(
        "v1.invoice.payment_action_required",
        com.stripe.events.V1InvoicePaymentActionRequiredEvent.class);
    eventClassLookup.put(
        "v1.invoice.payment_attempt_required",
        com.stripe.events.V1InvoicePaymentAttemptRequiredEvent.class);
    eventClassLookup.put(
        "v1.invoice.payment_failed", com.stripe.events.V1InvoicePaymentFailedEvent.class);
    eventClassLookup.put(
        "v1.invoice.payment_succeeded", com.stripe.events.V1InvoicePaymentSucceededEvent.class);
    eventClassLookup.put("v1.invoice.sent", com.stripe.events.V1InvoiceSentEvent.class);
    eventClassLookup.put("v1.invoice.upcoming", com.stripe.events.V1InvoiceUpcomingEvent.class);
    eventClassLookup.put("v1.invoice.updated", com.stripe.events.V1InvoiceUpdatedEvent.class);
    eventClassLookup.put("v1.invoice.voided", com.stripe.events.V1InvoiceVoidedEvent.class);
    eventClassLookup.put("v1.invoice.will_be_due", com.stripe.events.V1InvoiceWillBeDueEvent.class);
    eventClassLookup.put(
        "v1.invoice_payment.canceled", com.stripe.events.V1InvoicePaymentCanceledEvent.class);
    eventClassLookup.put(
        "v1.invoice_payment.open", com.stripe.events.V1InvoicePaymentOpenEvent.class);
    eventClassLookup.put(
        "v1.invoice_payment.paid", com.stripe.events.V1InvoicePaymentPaidEvent.class);
    eventClassLookup.put(
        "v1.invoiceitem.amount_changed", com.stripe.events.V1InvoiceitemAmountChangedEvent.class);
    eventClassLookup.put(
        "v1.invoiceitem.created", com.stripe.events.V1InvoiceitemCreatedEvent.class);
    eventClassLookup.put(
        "v1.invoiceitem.deleted", com.stripe.events.V1InvoiceitemDeletedEvent.class);
    eventClassLookup.put(
        "v1.invoiceitem.discount_added", com.stripe.events.V1InvoiceitemDiscountAddedEvent.class);
    eventClassLookup.put(
        "v1.invoiceitem.discount_removed",
        com.stripe.events.V1InvoiceitemDiscountRemovedEvent.class);
    eventClassLookup.put(
        "v1.issuing_authorization.closed",
        com.stripe.events.V1IssuingAuthorizationClosedEvent.class);
    eventClassLookup.put(
        "v1.issuing_authorization.created",
        com.stripe.events.V1IssuingAuthorizationCreatedEvent.class);
    eventClassLookup.put(
        "v1.issuing_authorization.expired",
        com.stripe.events.V1IssuingAuthorizationExpiredEvent.class);
    eventClassLookup.put(
        "v1.issuing_authorization.reversed",
        com.stripe.events.V1IssuingAuthorizationReversedEvent.class);
    eventClassLookup.put(
        "v1.issuing_authorization.updated",
        com.stripe.events.V1IssuingAuthorizationUpdatedEvent.class);
    eventClassLookup.put(
        "v1.issuing_card.activated", com.stripe.events.V1IssuingCardActivatedEvent.class);
    eventClassLookup.put(
        "v1.issuing_card.canceled", com.stripe.events.V1IssuingCardCanceledEvent.class);
    eventClassLookup.put(
        "v1.issuing_card.card_delivered", com.stripe.events.V1IssuingCardCardDeliveredEvent.class);
    eventClassLookup.put(
        "v1.issuing_card.card_delivery_failed",
        com.stripe.events.V1IssuingCardCardDeliveryFailedEvent.class);
    eventClassLookup.put(
        "v1.issuing_card.card_returned", com.stripe.events.V1IssuingCardCardReturnedEvent.class);
    eventClassLookup.put(
        "v1.issuing_card.card_shipped", com.stripe.events.V1IssuingCardCardShippedEvent.class);
    eventClassLookup.put(
        "v1.issuing_card.created", com.stripe.events.V1IssuingCardCreatedEvent.class);
    eventClassLookup.put(
        "v1.issuing_card.deactivated", com.stripe.events.V1IssuingCardDeactivatedEvent.class);
    eventClassLookup.put(
        "v1.issuing_card.offline_pin_active",
        com.stripe.events.V1IssuingCardOfflinePinActiveEvent.class);
    eventClassLookup.put(
        "v1.issuing_card.offline_pin_blocked",
        com.stripe.events.V1IssuingCardOfflinePinBlockedEvent.class);
    eventClassLookup.put(
        "v1.issuing_card.offline_pin_updating",
        com.stripe.events.V1IssuingCardOfflinePinUpdatingEvent.class);
    eventClassLookup.put(
        "v1.issuing_card.online_pin_active",
        com.stripe.events.V1IssuingCardOnlinePinActiveEvent.class);
    eventClassLookup.put(
        "v1.issuing_card.online_pin_blocked",
        com.stripe.events.V1IssuingCardOnlinePinBlockedEvent.class);
    eventClassLookup.put(
        "v1.issuing_card.replaced", com.stripe.events.V1IssuingCardReplacedEvent.class);
    eventClassLookup.put(
        "v1.issuing_card.updated", com.stripe.events.V1IssuingCardUpdatedEvent.class);
    eventClassLookup.put(
        "v1.issuing_cardholder.activated",
        com.stripe.events.V1IssuingCardholderActivatedEvent.class);
    eventClassLookup.put(
        "v1.issuing_cardholder.billing_address_changed",
        com.stripe.events.V1IssuingCardholderBillingAddressChangedEvent.class);
    eventClassLookup.put(
        "v1.issuing_cardholder.blocked", com.stripe.events.V1IssuingCardholderBlockedEvent.class);
    eventClassLookup.put(
        "v1.issuing_cardholder.created", com.stripe.events.V1IssuingCardholderCreatedEvent.class);
    eventClassLookup.put(
        "v1.issuing_cardholder.deactivated",
        com.stripe.events.V1IssuingCardholderDeactivatedEvent.class);
    eventClassLookup.put(
        "v1.issuing_cardholder.requirements_changed",
        com.stripe.events.V1IssuingCardholderRequirementsChangedEvent.class);
    eventClassLookup.put(
        "v1.issuing_cardholder.spending_controls_changed",
        com.stripe.events.V1IssuingCardholderSpendingControlsChangedEvent.class);
    eventClassLookup.put(
        "v1.issuing_cardholder.updated", com.stripe.events.V1IssuingCardholderUpdatedEvent.class);
    eventClassLookup.put(
        "v1.issuing_dispute.closed", com.stripe.events.V1IssuingDisputeClosedEvent.class);
    eventClassLookup.put(
        "v1.issuing_dispute.created", com.stripe.events.V1IssuingDisputeCreatedEvent.class);
    eventClassLookup.put(
        "v1.issuing_dispute.expired", com.stripe.events.V1IssuingDisputeExpiredEvent.class);
    eventClassLookup.put(
        "v1.issuing_dispute.funds_reinstated",
        com.stripe.events.V1IssuingDisputeFundsReinstatedEvent.class);
    eventClassLookup.put(
        "v1.issuing_dispute.funds_rescinded",
        com.stripe.events.V1IssuingDisputeFundsRescindedEvent.class);
    eventClassLookup.put(
        "v1.issuing_dispute.lost", com.stripe.events.V1IssuingDisputeLostEvent.class);
    eventClassLookup.put(
        "v1.issuing_dispute.submitted", com.stripe.events.V1IssuingDisputeSubmittedEvent.class);
    eventClassLookup.put(
        "v1.issuing_dispute.updated", com.stripe.events.V1IssuingDisputeUpdatedEvent.class);
    eventClassLookup.put(
        "v1.issuing_dispute.won", com.stripe.events.V1IssuingDisputeWonEvent.class);
    eventClassLookup.put(
        "v1.issuing_personalization_design.activated",
        com.stripe.events.V1IssuingPersonalizationDesignActivatedEvent.class);
    eventClassLookup.put(
        "v1.issuing_personalization_design.created",
        com.stripe.events.V1IssuingPersonalizationDesignCreatedEvent.class);
    eventClassLookup.put(
        "v1.issuing_personalization_design.deactivated",
        com.stripe.events.V1IssuingPersonalizationDesignDeactivatedEvent.class);
    eventClassLookup.put(
        "v1.issuing_personalization_design.rejected",
        com.stripe.events.V1IssuingPersonalizationDesignRejectedEvent.class);
    eventClassLookup.put(
        "v1.issuing_personalization_design.updated",
        com.stripe.events.V1IssuingPersonalizationDesignUpdatedEvent.class);
    eventClassLookup.put(
        "v1.issuing_token.activated", com.stripe.events.V1IssuingTokenActivatedEvent.class);
    eventClassLookup.put(
        "v1.issuing_token.created", com.stripe.events.V1IssuingTokenCreatedEvent.class);
    eventClassLookup.put(
        "v1.issuing_token.deleted", com.stripe.events.V1IssuingTokenDeletedEvent.class);
    eventClassLookup.put(
        "v1.issuing_token.migrated", com.stripe.events.V1IssuingTokenMigratedEvent.class);
    eventClassLookup.put(
        "v1.issuing_token.suspended", com.stripe.events.V1IssuingTokenSuspendedEvent.class);
    eventClassLookup.put(
        "v1.issuing_token.updated", com.stripe.events.V1IssuingTokenUpdatedEvent.class);
    eventClassLookup.put(
        "v1.issuing_transaction.created", com.stripe.events.V1IssuingTransactionCreatedEvent.class);
    eventClassLookup.put(
        "v1.issuing_transaction.dispute_linked",
        com.stripe.events.V1IssuingTransactionDisputeLinkedEvent.class);
    eventClassLookup.put(
        "v1.issuing_transaction.purchase_details_receipt_updated",
        com.stripe.events.V1IssuingTransactionPurchaseDetailsReceiptUpdatedEvent.class);
    eventClassLookup.put(
        "v1.issuing_transaction.updated", com.stripe.events.V1IssuingTransactionUpdatedEvent.class);
    eventClassLookup.put("v1.mandate.active", com.stripe.events.V1MandateActiveEvent.class);
    eventClassLookup.put("v1.mandate.inactive", com.stripe.events.V1MandateInactiveEvent.class);
    eventClassLookup.put("v1.mandate.pending", com.stripe.events.V1MandatePendingEvent.class);
    eventClassLookup.put("v1.mandate.updated", com.stripe.events.V1MandateUpdatedEvent.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.anomalous_guaranteed",
        com.stripe.events.V1PaymentAttemptRecordEntryAnomalousGuaranteedEvent.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.authenticated",
        com.stripe.events.V1PaymentAttemptRecordEntryAuthenticatedEvent.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.authorized",
        com.stripe.events.V1PaymentAttemptRecordEntryAuthorizedEvent.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.canceled",
        com.stripe.events.V1PaymentAttemptRecordEntryCanceledEvent.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.capture_initiated",
        com.stripe.events.V1PaymentAttemptRecordEntryCaptureInitiatedEvent.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.capture_settled",
        com.stripe.events.V1PaymentAttemptRecordEntryCaptureSettledEvent.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.failed",
        com.stripe.events.V1PaymentAttemptRecordEntryFailedEvent.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.guaranteed",
        com.stripe.events.V1PaymentAttemptRecordEntryGuaranteedEvent.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.initiated",
        com.stripe.events.V1PaymentAttemptRecordEntryInitiatedEvent.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.refund_failed",
        com.stripe.events.V1PaymentAttemptRecordEntryRefundFailedEvent.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.refund_initiated",
        com.stripe.events.V1PaymentAttemptRecordEntryRefundInitiatedEvent.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.refunded",
        com.stripe.events.V1PaymentAttemptRecordEntryRefundedEvent.class);
    eventClassLookup.put(
        "v1.payment_intent.amount_capturable_updated",
        com.stripe.events.V1PaymentIntentAmountCapturableUpdatedEvent.class);
    eventClassLookup.put(
        "v1.payment_intent.canceled", com.stripe.events.V1PaymentIntentCanceledEvent.class);
    eventClassLookup.put(
        "v1.payment_intent.created", com.stripe.events.V1PaymentIntentCreatedEvent.class);
    eventClassLookup.put(
        "v1.payment_intent.partially_funded",
        com.stripe.events.V1PaymentIntentPartiallyFundedEvent.class);
    eventClassLookup.put(
        "v1.payment_intent.payment_failed",
        com.stripe.events.V1PaymentIntentPaymentFailedEvent.class);
    eventClassLookup.put(
        "v1.payment_intent.processing", com.stripe.events.V1PaymentIntentProcessingEvent.class);
    eventClassLookup.put(
        "v1.payment_intent.requires_action",
        com.stripe.events.V1PaymentIntentRequiresActionEvent.class);
    eventClassLookup.put(
        "v1.payment_intent.requires_capture",
        com.stripe.events.V1PaymentIntentRequiresCaptureEvent.class);
    eventClassLookup.put(
        "v1.payment_intent.requires_reauthorization",
        com.stripe.events.V1PaymentIntentRequiresReauthorizationEvent.class);
    eventClassLookup.put(
        "v1.payment_intent.succeeded", com.stripe.events.V1PaymentIntentSucceededEvent.class);
    eventClassLookup.put(
        "v1.payment_link.activated", com.stripe.events.V1PaymentLinkActivatedEvent.class);
    eventClassLookup.put(
        "v1.payment_link.created", com.stripe.events.V1PaymentLinkCreatedEvent.class);
    eventClassLookup.put(
        "v1.payment_link.deactivated", com.stripe.events.V1PaymentLinkDeactivatedEvent.class);
    eventClassLookup.put(
        "v1.payment_link.updated", com.stripe.events.V1PaymentLinkUpdatedEvent.class);
    eventClassLookup.put(
        "v1.payment_method.allow_redisplay_changed",
        com.stripe.events.V1PaymentMethodAllowRedisplayChangedEvent.class);
    eventClassLookup.put(
        "v1.payment_method.attached", com.stripe.events.V1PaymentMethodAttachedEvent.class);
    eventClassLookup.put(
        "v1.payment_method.automatically_updated",
        com.stripe.events.V1PaymentMethodAutomaticallyUpdatedEvent.class);
    eventClassLookup.put(
        "v1.payment_method.created", com.stripe.events.V1PaymentMethodCreatedEvent.class);
    eventClassLookup.put(
        "v1.payment_method.detached", com.stripe.events.V1PaymentMethodDetachedEvent.class);
    eventClassLookup.put(
        "v1.payment_method.updated", com.stripe.events.V1PaymentMethodUpdatedEvent.class);
    eventClassLookup.put("v1.payout.canceled", com.stripe.events.V1PayoutCanceledEvent.class);
    eventClassLookup.put("v1.payout.created", com.stripe.events.V1PayoutCreatedEvent.class);
    eventClassLookup.put("v1.payout.failed", com.stripe.events.V1PayoutFailedEvent.class);
    eventClassLookup.put("v1.payout.in_transit", com.stripe.events.V1PayoutInTransitEvent.class);
    eventClassLookup.put("v1.payout.paid", com.stripe.events.V1PayoutPaidEvent.class);
    eventClassLookup.put(
        "v1.payout.reconciliation_completed",
        com.stripe.events.V1PayoutReconciliationCompletedEvent.class);
    eventClassLookup.put("v1.payout.updated", com.stripe.events.V1PayoutUpdatedEvent.class);
    eventClassLookup.put(
        "v1.person.address_changed", com.stripe.events.V1PersonAddressChangedEvent.class);
    eventClassLookup.put("v1.person.created", com.stripe.events.V1PersonCreatedEvent.class);
    eventClassLookup.put("v1.person.deleted", com.stripe.events.V1PersonDeletedEvent.class);
    eventClassLookup.put(
        "v1.person.id_number_changed", com.stripe.events.V1PersonIdNumberChangedEvent.class);
    eventClassLookup.put(
        "v1.person.relationship_changed", com.stripe.events.V1PersonRelationshipChangedEvent.class);
    eventClassLookup.put(
        "v1.person.requirements_changed", com.stripe.events.V1PersonRequirementsChangedEvent.class);
    eventClassLookup.put("v1.person.updated", com.stripe.events.V1PersonUpdatedEvent.class);
    eventClassLookup.put("v1.plan.created", com.stripe.events.V1PlanCreatedEvent.class);
    eventClassLookup.put("v1.plan.deleted", com.stripe.events.V1PlanDeletedEvent.class);
    eventClassLookup.put("v1.plan.updated", com.stripe.events.V1PlanUpdatedEvent.class);
    eventClassLookup.put("v1.price.activated", com.stripe.events.V1PriceActivatedEvent.class);
    eventClassLookup.put("v1.price.created", com.stripe.events.V1PriceCreatedEvent.class);
    eventClassLookup.put("v1.price.deactivated", com.stripe.events.V1PriceDeactivatedEvent.class);
    eventClassLookup.put("v1.price.deleted", com.stripe.events.V1PriceDeletedEvent.class);
    eventClassLookup.put(
        "v1.price.lookup_key_changed", com.stripe.events.V1PriceLookupKeyChangedEvent.class);
    eventClassLookup.put(
        "v1.price.tax_behavior_changed", com.stripe.events.V1PriceTaxBehaviorChangedEvent.class);
    eventClassLookup.put("v1.price.updated", com.stripe.events.V1PriceUpdatedEvent.class);
    eventClassLookup.put("v1.product.activated", com.stripe.events.V1ProductActivatedEvent.class);
    eventClassLookup.put("v1.product.created", com.stripe.events.V1ProductCreatedEvent.class);
    eventClassLookup.put(
        "v1.product.deactivated", com.stripe.events.V1ProductDeactivatedEvent.class);
    eventClassLookup.put(
        "v1.product.default_price_changed",
        com.stripe.events.V1ProductDefaultPriceChangedEvent.class);
    eventClassLookup.put("v1.product.deleted", com.stripe.events.V1ProductDeletedEvent.class);
    eventClassLookup.put(
        "v1.product.tax_code_changed", com.stripe.events.V1ProductTaxCodeChangedEvent.class);
    eventClassLookup.put("v1.product.updated", com.stripe.events.V1ProductUpdatedEvent.class);
    eventClassLookup.put(
        "v1.promotion_code.created", com.stripe.events.V1PromotionCodeCreatedEvent.class);
    eventClassLookup.put(
        "v1.promotion_code.fully_redeemed",
        com.stripe.events.V1PromotionCodeFullyRedeemedEvent.class);
    eventClassLookup.put(
        "v1.promotion_code.updated", com.stripe.events.V1PromotionCodeUpdatedEvent.class);
    eventClassLookup.put("v1.quote.accepted", com.stripe.events.V1QuoteAcceptedEvent.class);
    eventClassLookup.put("v1.quote.canceled", com.stripe.events.V1QuoteCanceledEvent.class);
    eventClassLookup.put("v1.quote.created", com.stripe.events.V1QuoteCreatedEvent.class);
    eventClassLookup.put("v1.quote.finalized", com.stripe.events.V1QuoteFinalizedEvent.class);
    eventClassLookup.put(
        "v1.radar.early_fraud_warning.actionable_changed",
        com.stripe.events.V1RadarEarlyFraudWarningActionableChangedEvent.class);
    eventClassLookup.put(
        "v1.radar.early_fraud_warning.created",
        com.stripe.events.V1RadarEarlyFraudWarningCreatedEvent.class);
    eventClassLookup.put(
        "v1.radar.early_fraud_warning.updated",
        com.stripe.events.V1RadarEarlyFraudWarningUpdatedEvent.class);
    eventClassLookup.put("v1.refund.canceled", com.stripe.events.V1RefundCanceledEvent.class);
    eventClassLookup.put("v1.refund.created", com.stripe.events.V1RefundCreatedEvent.class);
    eventClassLookup.put("v1.refund.failed", com.stripe.events.V1RefundFailedEvent.class);
    eventClassLookup.put("v1.refund.pending", com.stripe.events.V1RefundPendingEvent.class);
    eventClassLookup.put(
        "v1.refund.requires_action", com.stripe.events.V1RefundRequiresActionEvent.class);
    eventClassLookup.put("v1.refund.succeeded", com.stripe.events.V1RefundSucceededEvent.class);
    eventClassLookup.put("v1.refund.updated", com.stripe.events.V1RefundUpdatedEvent.class);
    eventClassLookup.put(
        "v1.reporting.report_type.data_available",
        com.stripe.events.V1ReportingReportTypeDataAvailableEvent.class);
    eventClassLookup.put(
        "v1.reserve.hold.release_schedule_changed",
        com.stripe.events.V1ReserveHoldReleaseScheduleChangedEvent.class);
    eventClassLookup.put(
        "v1.reserve.plan.percent_changed",
        com.stripe.events.V1ReservePlanPercentChangedEvent.class);
    eventClassLookup.put("v1.review.approved", com.stripe.events.V1ReviewApprovedEvent.class);
    eventClassLookup.put("v1.review.closed", com.stripe.events.V1ReviewClosedEvent.class);
    eventClassLookup.put("v1.review.opened", com.stripe.events.V1ReviewOpenedEvent.class);
    eventClassLookup.put(
        "v1.setup_intent.canceled", com.stripe.events.V1SetupIntentCanceledEvent.class);
    eventClassLookup.put(
        "v1.setup_intent.created", com.stripe.events.V1SetupIntentCreatedEvent.class);
    eventClassLookup.put(
        "v1.setup_intent.processing", com.stripe.events.V1SetupIntentProcessingEvent.class);
    eventClassLookup.put(
        "v1.setup_intent.requires_action",
        com.stripe.events.V1SetupIntentRequiresActionEvent.class);
    eventClassLookup.put(
        "v1.setup_intent.requires_confirmation",
        com.stripe.events.V1SetupIntentRequiresConfirmationEvent.class);
    eventClassLookup.put(
        "v1.setup_intent.requires_payment_method",
        com.stripe.events.V1SetupIntentRequiresPaymentMethodEvent.class);
    eventClassLookup.put(
        "v1.setup_intent.setup_failed", com.stripe.events.V1SetupIntentSetupFailedEvent.class);
    eventClassLookup.put(
        "v1.setup_intent.succeeded", com.stripe.events.V1SetupIntentSucceededEvent.class);
    eventClassLookup.put(
        "v1.sigma.scheduled_query_run.created",
        com.stripe.events.V1SigmaScheduledQueryRunCreatedEvent.class);
    eventClassLookup.put("v1.source.canceled", com.stripe.events.V1SourceCanceledEvent.class);
    eventClassLookup.put("v1.source.chargeable", com.stripe.events.V1SourceChargeableEvent.class);
    eventClassLookup.put("v1.source.consumed", com.stripe.events.V1SourceConsumedEvent.class);
    eventClassLookup.put("v1.source.failed", com.stripe.events.V1SourceFailedEvent.class);
    eventClassLookup.put(
        "v1.source.mandate_notification.pending",
        com.stripe.events.V1SourceMandateNotificationPendingEvent.class);
    eventClassLookup.put(
        "v1.source.mandate_notification.submitted",
        com.stripe.events.V1SourceMandateNotificationSubmittedEvent.class);
    eventClassLookup.put(
        "v1.source.mandate_revoked", com.stripe.events.V1SourceMandateRevokedEvent.class);
    eventClassLookup.put("v1.source.pending", com.stripe.events.V1SourcePendingEvent.class);
    eventClassLookup.put(
        "v1.source.refund_attributes_required",
        com.stripe.events.V1SourceRefundAttributesRequiredEvent.class);
    eventClassLookup.put(
        "v1.source.transaction.failed", com.stripe.events.V1SourceTransactionFailedEvent.class);
    eventClassLookup.put(
        "v1.source.transaction.pending", com.stripe.events.V1SourceTransactionPendingEvent.class);
    eventClassLookup.put(
        "v1.source.transaction.succeeded",
        com.stripe.events.V1SourceTransactionSucceededEvent.class);
    eventClassLookup.put(
        "v1.subscription_schedule.aborted",
        com.stripe.events.V1SubscriptionScheduleAbortedEvent.class);
    eventClassLookup.put(
        "v1.subscription_schedule.canceled",
        com.stripe.events.V1SubscriptionScheduleCanceledEvent.class);
    eventClassLookup.put(
        "v1.subscription_schedule.completed",
        com.stripe.events.V1SubscriptionScheduleCompletedEvent.class);
    eventClassLookup.put(
        "v1.subscription_schedule.created",
        com.stripe.events.V1SubscriptionScheduleCreatedEvent.class);
    eventClassLookup.put(
        "v1.subscription_schedule.expiring",
        com.stripe.events.V1SubscriptionScheduleExpiringEvent.class);
    eventClassLookup.put(
        "v1.subscription_schedule.phase_added",
        com.stripe.events.V1SubscriptionSchedulePhaseAddedEvent.class);
    eventClassLookup.put(
        "v1.subscription_schedule.phase_default_tax_rates_changed",
        com.stripe.events.V1SubscriptionSchedulePhaseDefaultTaxRatesChangedEvent.class);
    eventClassLookup.put(
        "v1.subscription_schedule.phase_end_date_changed",
        com.stripe.events.V1SubscriptionSchedulePhaseEndDateChangedEvent.class);
    eventClassLookup.put(
        "v1.subscription_schedule.phase_removed",
        com.stripe.events.V1SubscriptionSchedulePhaseRemovedEvent.class);
    eventClassLookup.put(
        "v1.subscription_schedule.phase_started",
        com.stripe.events.V1SubscriptionSchedulePhaseStartedEvent.class);
    eventClassLookup.put(
        "v1.subscription_schedule.phase_trial_end_changed",
        com.stripe.events.V1SubscriptionSchedulePhaseTrialEndChangedEvent.class);
    eventClassLookup.put(
        "v1.subscription_schedule.released",
        com.stripe.events.V1SubscriptionScheduleReleasedEvent.class);
    eventClassLookup.put(
        "v1.subscription_schedule.updated",
        com.stripe.events.V1SubscriptionScheduleUpdatedEvent.class);
    eventClassLookup.put(
        "v1.tax.settings.active", com.stripe.events.V1TaxSettingsActiveEvent.class);
    eventClassLookup.put(
        "v1.tax.settings.pending", com.stripe.events.V1TaxSettingsPendingEvent.class);
    eventClassLookup.put(
        "v1.tax.settings.updated", com.stripe.events.V1TaxSettingsUpdatedEvent.class);
    eventClassLookup.put("v1.tax_rate.activated", com.stripe.events.V1TaxRateActivatedEvent.class);
    eventClassLookup.put("v1.tax_rate.created", com.stripe.events.V1TaxRateCreatedEvent.class);
    eventClassLookup.put(
        "v1.tax_rate.deactivated", com.stripe.events.V1TaxRateDeactivatedEvent.class);
    eventClassLookup.put("v1.tax_rate.updated", com.stripe.events.V1TaxRateUpdatedEvent.class);
    eventClassLookup.put(
        "v1.terminal.reader.action_failed",
        com.stripe.events.V1TerminalReaderActionFailedEvent.class);
    eventClassLookup.put(
        "v1.terminal.reader.action_succeeded",
        com.stripe.events.V1TerminalReaderActionSucceededEvent.class);
    eventClassLookup.put(
        "v1.terminal.reader.action_updated",
        com.stripe.events.V1TerminalReaderActionUpdatedEvent.class);
    eventClassLookup.put(
        "v1.test_helpers.test_clock.advancing",
        com.stripe.events.V1TestHelpersTestClockAdvancingEvent.class);
    eventClassLookup.put(
        "v1.test_helpers.test_clock.created",
        com.stripe.events.V1TestHelpersTestClockCreatedEvent.class);
    eventClassLookup.put(
        "v1.test_helpers.test_clock.deleted",
        com.stripe.events.V1TestHelpersTestClockDeletedEvent.class);
    eventClassLookup.put(
        "v1.test_helpers.test_clock.internal_failure",
        com.stripe.events.V1TestHelpersTestClockInternalFailureEvent.class);
    eventClassLookup.put(
        "v1.test_helpers.test_clock.ready",
        com.stripe.events.V1TestHelpersTestClockReadyEvent.class);
    eventClassLookup.put("v1.topup.canceled", com.stripe.events.V1TopupCanceledEvent.class);
    eventClassLookup.put("v1.topup.created", com.stripe.events.V1TopupCreatedEvent.class);
    eventClassLookup.put("v1.topup.failed", com.stripe.events.V1TopupFailedEvent.class);
    eventClassLookup.put("v1.topup.reversed", com.stripe.events.V1TopupReversedEvent.class);
    eventClassLookup.put("v1.topup.succeeded", com.stripe.events.V1TopupSucceededEvent.class);
    eventClassLookup.put("v1.transfer.created", com.stripe.events.V1TransferCreatedEvent.class);
    eventClassLookup.put("v1.transfer.reversed", com.stripe.events.V1TransferReversedEvent.class);
    eventClassLookup.put("v1.transfer.updated", com.stripe.events.V1TransferUpdatedEvent.class);
    eventClassLookup.put(
        "v1.treasury.received_debit.failed",
        com.stripe.events.V1TreasuryReceivedDebitFailedEvent.class);
    eventClassLookup.put(
        "v1.treasury.received_debit.succeeded",
        com.stripe.events.V1TreasuryReceivedDebitSucceededEvent.class);
    eventClassLookup.put(
        "v2.billing.contract.activated", com.stripe.events.V2BillingContractActivatedEvent.class);
    eventClassLookup.put(
        "v2.billing.contract.canceled", com.stripe.events.V2BillingContractCanceledEvent.class);
    eventClassLookup.put(
        "v2.billing.contract.cancellation_scheduled",
        com.stripe.events.V2BillingContractCancellationScheduledEvent.class);
    eventClassLookup.put(
        "v2.billing.contract.cancellation_unscheduled",
        com.stripe.events.V2BillingContractCancellationUnscheduledEvent.class);
    eventClassLookup.put(
        "v2.billing.contract.collection_blocked",
        com.stripe.events.V2BillingContractCollectionBlockedEvent.class);
    eventClassLookup.put(
        "v2.billing.contract.collection_current",
        com.stripe.events.V2BillingContractCollectionCurrentEvent.class);
    eventClassLookup.put(
        "v2.billing.contract.collection_past_due",
        com.stripe.events.V2BillingContractCollectionPastDueEvent.class);
    eventClassLookup.put(
        "v2.billing.contract.collection_unpaid",
        com.stripe.events.V2BillingContractCollectionUnpaidEvent.class);
    eventClassLookup.put(
        "v2.billing.contract.created", com.stripe.events.V2BillingContractCreatedEvent.class);
    eventClassLookup.put(
        "v2.billing.contract.ended", com.stripe.events.V2BillingContractEndedEvent.class);
    eventClassLookup.put(
        "v2.billing.contract.updated", com.stripe.events.V2BillingContractUpdatedEvent.class);
    eventClassLookup.put(
        "v2.billing.contract_term.created",
        com.stripe.events.V2BillingContractTermCreatedEvent.class);
    eventClassLookup.put(
        "v2.billing.contract_term.deleted",
        com.stripe.events.V2BillingContractTermDeletedEvent.class);
    eventClassLookup.put(
        "v2.billing.contract_term.pricing_override_ended",
        com.stripe.events.V2BillingContractTermPricingOverrideEndedEvent.class);
    eventClassLookup.put(
        "v2.billing.contract_term.pricing_override_started",
        com.stripe.events.V2BillingContractTermPricingOverrideStartedEvent.class);
    eventClassLookup.put(
        "v2.billing.contract_term.recurring_price_ended",
        com.stripe.events.V2BillingContractTermRecurringPriceEndedEvent.class);
    eventClassLookup.put(
        "v2.billing.contract_term.recurring_price_started",
        com.stripe.events.V2BillingContractTermRecurringPriceStartedEvent.class);
    eventClassLookup.put(
        "v2.billing.contract_term.scheduled_fee_service_period_ended",
        com.stripe.events.V2BillingContractTermScheduledFeeServicePeriodEndedEvent.class);
    eventClassLookup.put(
        "v2.billing.contract_term.scheduled_fee_service_period_started",
        com.stripe.events.V2BillingContractTermScheduledFeeServicePeriodStartedEvent.class);
    eventClassLookup.put(
        "v2.billing.contract_term.time_commitment_ended",
        com.stripe.events.V2BillingContractTermTimeCommitmentEndedEvent.class);
    eventClassLookup.put(
        "v2.billing.contract_term.time_commitment_renewed",
        com.stripe.events.V2BillingContractTermTimeCommitmentRenewedEvent.class);
    eventClassLookup.put(
        "v2.billing.contract_term.time_commitment_started",
        com.stripe.events.V2BillingContractTermTimeCommitmentStartedEvent.class);
    eventClassLookup.put(
        "v2.billing.contract_term.updated",
        com.stripe.events.V2BillingContractTermUpdatedEvent.class);
    eventClassLookup.put(
        "v2.commerce.product_catalog.imports.failed",
        com.stripe.events.V2CommerceProductCatalogImportsFailedEvent.class);
    eventClassLookup.put(
        "v2.commerce.product_catalog.imports.processing",
        com.stripe.events.V2CommerceProductCatalogImportsProcessingEvent.class);
    eventClassLookup.put(
        "v2.commerce.product_catalog.imports.succeeded",
        com.stripe.events.V2CommerceProductCatalogImportsSucceededEvent.class);
    eventClassLookup.put(
        "v2.commerce.product_catalog.imports.succeeded_with_errors",
        com.stripe.events.V2CommerceProductCatalogImportsSucceededWithErrorsEvent.class);
    eventClassLookup.put(
        "v2.core.account.closed", com.stripe.events.V2CoreAccountClosedEvent.class);
    eventClassLookup.put(
        "v2.core.account.connected", com.stripe.events.V2CoreAccountConnectedEvent.class);
    eventClassLookup.put(
        "v2.core.account.created", com.stripe.events.V2CoreAccountCreatedEvent.class);
    eventClassLookup.put(
        "v2.core.account.disconnected", com.stripe.events.V2CoreAccountDisconnectedEvent.class);
    eventClassLookup.put(
        "v2.core.account.updated", com.stripe.events.V2CoreAccountUpdatedEvent.class);
    eventClassLookup.put(
        "v2.core.account[configuration.customer].capability_status_updated",
        com.stripe.events.V2CoreAccountIncludingConfigurationCustomerCapabilityStatusUpdatedEvent
            .class);
    eventClassLookup.put(
        "v2.core.account[configuration.customer].updated",
        com.stripe.events.V2CoreAccountIncludingConfigurationCustomerUpdatedEvent.class);
    eventClassLookup.put(
        "v2.core.account[configuration.merchant].capability_status_updated",
        com.stripe.events.V2CoreAccountIncludingConfigurationMerchantCapabilityStatusUpdatedEvent
            .class);
    eventClassLookup.put(
        "v2.core.account[configuration.merchant].updated",
        com.stripe.events.V2CoreAccountIncludingConfigurationMerchantUpdatedEvent.class);
    eventClassLookup.put(
        "v2.core.account[configuration.money_manager].capability_status_updated",
        com.stripe.events
            .V2CoreAccountIncludingConfigurationMoneyManagerCapabilityStatusUpdatedEvent.class);
    eventClassLookup.put(
        "v2.core.account[configuration.money_manager].updated",
        com.stripe.events.V2CoreAccountIncludingConfigurationMoneyManagerUpdatedEvent.class);
    eventClassLookup.put(
        "v2.core.account[configuration.recipient].capability_status_updated",
        com.stripe.events.V2CoreAccountIncludingConfigurationRecipientCapabilityStatusUpdatedEvent
            .class);
    eventClassLookup.put(
        "v2.core.account[configuration.recipient].updated",
        com.stripe.events.V2CoreAccountIncludingConfigurationRecipientUpdatedEvent.class);
    eventClassLookup.put(
        "v2.core.account[defaults].updated",
        com.stripe.events.V2CoreAccountIncludingDefaultsUpdatedEvent.class);
    eventClassLookup.put(
        "v2.core.account[future_requirements].updated",
        com.stripe.events.V2CoreAccountIncludingFutureRequirementsUpdatedEvent.class);
    eventClassLookup.put(
        "v2.core.account[identity].updated",
        com.stripe.events.V2CoreAccountIncludingIdentityUpdatedEvent.class);
    eventClassLookup.put(
        "v2.core.account[requirements].updated",
        com.stripe.events.V2CoreAccountIncludingRequirementsUpdatedEvent.class);
    eventClassLookup.put(
        "v2.core.account_link.returned", com.stripe.events.V2CoreAccountLinkReturnedEvent.class);
    eventClassLookup.put(
        "v2.core.account_person.created", com.stripe.events.V2CoreAccountPersonCreatedEvent.class);
    eventClassLookup.put(
        "v2.core.account_person.deleted", com.stripe.events.V2CoreAccountPersonDeletedEvent.class);
    eventClassLookup.put(
        "v2.core.account_person.updated", com.stripe.events.V2CoreAccountPersonUpdatedEvent.class);
    eventClassLookup.put(
        "v2.core.approval_request.approved",
        com.stripe.events.V2CoreApprovalRequestApprovedEvent.class);
    eventClassLookup.put(
        "v2.core.approval_request.canceled",
        com.stripe.events.V2CoreApprovalRequestCanceledEvent.class);
    eventClassLookup.put(
        "v2.core.approval_request.created",
        com.stripe.events.V2CoreApprovalRequestCreatedEvent.class);
    eventClassLookup.put(
        "v2.core.approval_request.expired",
        com.stripe.events.V2CoreApprovalRequestExpiredEvent.class);
    eventClassLookup.put(
        "v2.core.approval_request.failed",
        com.stripe.events.V2CoreApprovalRequestFailedEvent.class);
    eventClassLookup.put(
        "v2.core.approval_request.rejected",
        com.stripe.events.V2CoreApprovalRequestRejectedEvent.class);
    eventClassLookup.put(
        "v2.core.approval_request.succeeded",
        com.stripe.events.V2CoreApprovalRequestSucceededEvent.class);
    eventClassLookup.put(
        "v2.core.batch_job.batch_failed", com.stripe.events.V2CoreBatchJobBatchFailedEvent.class);
    eventClassLookup.put(
        "v2.core.batch_job.canceled", com.stripe.events.V2CoreBatchJobCanceledEvent.class);
    eventClassLookup.put(
        "v2.core.batch_job.completed", com.stripe.events.V2CoreBatchJobCompletedEvent.class);
    eventClassLookup.put(
        "v2.core.batch_job.created", com.stripe.events.V2CoreBatchJobCreatedEvent.class);
    eventClassLookup.put(
        "v2.core.batch_job.ready_for_upload",
        com.stripe.events.V2CoreBatchJobReadyForUploadEvent.class);
    eventClassLookup.put(
        "v2.core.batch_job.timeout", com.stripe.events.V2CoreBatchJobTimeoutEvent.class);
    eventClassLookup.put(
        "v2.core.batch_job.updated", com.stripe.events.V2CoreBatchJobUpdatedEvent.class);
    eventClassLookup.put(
        "v2.core.batch_job.upload_timeout",
        com.stripe.events.V2CoreBatchJobUploadTimeoutEvent.class);
    eventClassLookup.put(
        "v2.core.batch_job.validating", com.stripe.events.V2CoreBatchJobValidatingEvent.class);
    eventClassLookup.put(
        "v2.core.batch_job.validation_failed",
        com.stripe.events.V2CoreBatchJobValidationFailedEvent.class);
    eventClassLookup.put(
        "v2.core.claimable_sandbox.claimed",
        com.stripe.events.V2CoreClaimableSandboxClaimedEvent.class);
    eventClassLookup.put(
        "v2.core.claimable_sandbox.created",
        com.stripe.events.V2CoreClaimableSandboxCreatedEvent.class);
    eventClassLookup.put(
        "v2.core.claimable_sandbox.expired",
        com.stripe.events.V2CoreClaimableSandboxExpiredEvent.class);
    eventClassLookup.put(
        "v2.core.claimable_sandbox.expiring",
        com.stripe.events.V2CoreClaimableSandboxExpiringEvent.class);
    eventClassLookup.put(
        "v2.core.claimable_sandbox.updated",
        com.stripe.events.V2CoreClaimableSandboxUpdatedEvent.class);
    eventClassLookup.put(
        "v2.core.event_destination.ping", com.stripe.events.V2CoreEventDestinationPingEvent.class);
    eventClassLookup.put(
        "v2.core.health.event_generation_failure.resolved",
        com.stripe.events.V2CoreHealthEventGenerationFailureResolvedEvent.class);
    eventClassLookup.put(
        "v2.data.query_run.created", com.stripe.events.V2DataQueryRunCreatedEvent.class);
    eventClassLookup.put(
        "v2.data.query_run.failed", com.stripe.events.V2DataQueryRunFailedEvent.class);
    eventClassLookup.put(
        "v2.data.query_run.succeeded", com.stripe.events.V2DataQueryRunSucceededEvent.class);
    eventClassLookup.put(
        "v2.data.query_run.updated", com.stripe.events.V2DataQueryRunUpdatedEvent.class);
    eventClassLookup.put(
        "v2.data.report_run.created", com.stripe.events.V2DataReportRunCreatedEvent.class);
    eventClassLookup.put(
        "v2.data.report_run.failed", com.stripe.events.V2DataReportRunFailedEvent.class);
    eventClassLookup.put(
        "v2.data.report_run.succeeded", com.stripe.events.V2DataReportRunSucceededEvent.class);
    eventClassLookup.put(
        "v2.data.report_run.updated", com.stripe.events.V2DataReportRunUpdatedEvent.class);
    eventClassLookup.put(
        "v2.data.reporting.query_run.created",
        com.stripe.events.V2DataReportingQueryRunCreatedEvent.class);
    eventClassLookup.put(
        "v2.data.reporting.query_run.failed",
        com.stripe.events.V2DataReportingQueryRunFailedEvent.class);
    eventClassLookup.put(
        "v2.data.reporting.query_run.succeeded",
        com.stripe.events.V2DataReportingQueryRunSucceededEvent.class);
    eventClassLookup.put(
        "v2.data.reporting.query_run.updated",
        com.stripe.events.V2DataReportingQueryRunUpdatedEvent.class);
    eventClassLookup.put(
        "v2.extend.workflow_run.failed", com.stripe.events.V2ExtendWorkflowRunFailedEvent.class);
    eventClassLookup.put(
        "v2.extend.workflow_run.started", com.stripe.events.V2ExtendWorkflowRunStartedEvent.class);
    eventClassLookup.put(
        "v2.extend.workflow_run.succeeded",
        com.stripe.events.V2ExtendWorkflowRunSucceededEvent.class);
    eventClassLookup.put(
        "v2.money_management.adjustment.created",
        com.stripe.events.V2MoneyManagementAdjustmentCreatedEvent.class);
    eventClassLookup.put(
        "v2.money_management.financial_account.created",
        com.stripe.events.V2MoneyManagementFinancialAccountCreatedEvent.class);
    eventClassLookup.put(
        "v2.money_management.financial_account.updated",
        com.stripe.events.V2MoneyManagementFinancialAccountUpdatedEvent.class);
    eventClassLookup.put(
        "v2.money_management.financial_address.activated",
        com.stripe.events.V2MoneyManagementFinancialAddressActivatedEvent.class);
    eventClassLookup.put(
        "v2.money_management.financial_address.failed",
        com.stripe.events.V2MoneyManagementFinancialAddressFailedEvent.class);
    eventClassLookup.put(
        "v2.money_management.inbound_transfer.available",
        com.stripe.events.V2MoneyManagementInboundTransferAvailableEvent.class);
    eventClassLookup.put(
        "v2.money_management.inbound_transfer.bank_debit_failed",
        com.stripe.events.V2MoneyManagementInboundTransferBankDebitFailedEvent.class);
    eventClassLookup.put(
        "v2.money_management.inbound_transfer.bank_debit_processing",
        com.stripe.events.V2MoneyManagementInboundTransferBankDebitProcessingEvent.class);
    eventClassLookup.put(
        "v2.money_management.inbound_transfer.bank_debit_queued",
        com.stripe.events.V2MoneyManagementInboundTransferBankDebitQueuedEvent.class);
    eventClassLookup.put(
        "v2.money_management.inbound_transfer.bank_debit_returned",
        com.stripe.events.V2MoneyManagementInboundTransferBankDebitReturnedEvent.class);
    eventClassLookup.put(
        "v2.money_management.inbound_transfer.bank_debit_succeeded",
        com.stripe.events.V2MoneyManagementInboundTransferBankDebitSucceededEvent.class);
    eventClassLookup.put(
        "v2.money_management.outbound_payment.canceled",
        com.stripe.events.V2MoneyManagementOutboundPaymentCanceledEvent.class);
    eventClassLookup.put(
        "v2.money_management.outbound_payment.created",
        com.stripe.events.V2MoneyManagementOutboundPaymentCreatedEvent.class);
    eventClassLookup.put(
        "v2.money_management.outbound_payment.failed",
        com.stripe.events.V2MoneyManagementOutboundPaymentFailedEvent.class);
    eventClassLookup.put(
        "v2.money_management.outbound_payment.posted",
        com.stripe.events.V2MoneyManagementOutboundPaymentPostedEvent.class);
    eventClassLookup.put(
        "v2.money_management.outbound_payment.returned",
        com.stripe.events.V2MoneyManagementOutboundPaymentReturnedEvent.class);
    eventClassLookup.put(
        "v2.money_management.outbound_payment.under_review",
        com.stripe.events.V2MoneyManagementOutboundPaymentUnderReviewEvent.class);
    eventClassLookup.put(
        "v2.money_management.outbound_payment.updated",
        com.stripe.events.V2MoneyManagementOutboundPaymentUpdatedEvent.class);
    eventClassLookup.put(
        "v2.money_management.outbound_transfer.canceled",
        com.stripe.events.V2MoneyManagementOutboundTransferCanceledEvent.class);
    eventClassLookup.put(
        "v2.money_management.outbound_transfer.created",
        com.stripe.events.V2MoneyManagementOutboundTransferCreatedEvent.class);
    eventClassLookup.put(
        "v2.money_management.outbound_transfer.failed",
        com.stripe.events.V2MoneyManagementOutboundTransferFailedEvent.class);
    eventClassLookup.put(
        "v2.money_management.outbound_transfer.posted",
        com.stripe.events.V2MoneyManagementOutboundTransferPostedEvent.class);
    eventClassLookup.put(
        "v2.money_management.outbound_transfer.returned",
        com.stripe.events.V2MoneyManagementOutboundTransferReturnedEvent.class);
    eventClassLookup.put(
        "v2.money_management.outbound_transfer.under_review",
        com.stripe.events.V2MoneyManagementOutboundTransferUnderReviewEvent.class);
    eventClassLookup.put(
        "v2.money_management.outbound_transfer.updated",
        com.stripe.events.V2MoneyManagementOutboundTransferUpdatedEvent.class);
    eventClassLookup.put(
        "v2.money_management.payout_intent.canceled",
        com.stripe.events.V2MoneyManagementPayoutIntentCanceledEvent.class);
    eventClassLookup.put(
        "v2.money_management.payout_intent.created",
        com.stripe.events.V2MoneyManagementPayoutIntentCreatedEvent.class);
    eventClassLookup.put(
        "v2.money_management.payout_intent.pending",
        com.stripe.events.V2MoneyManagementPayoutIntentPendingEvent.class);
    eventClassLookup.put(
        "v2.money_management.payout_intent.posted",
        com.stripe.events.V2MoneyManagementPayoutIntentPostedEvent.class);
    eventClassLookup.put(
        "v2.money_management.payout_intent.processing",
        com.stripe.events.V2MoneyManagementPayoutIntentProcessingEvent.class);
    eventClassLookup.put(
        "v2.money_management.payout_intent.requires_action",
        com.stripe.events.V2MoneyManagementPayoutIntentRequiresActionEvent.class);
    eventClassLookup.put(
        "v2.money_management.payout_intent.updated",
        com.stripe.events.V2MoneyManagementPayoutIntentUpdatedEvent.class);
    eventClassLookup.put(
        "v2.money_management.payout_method.created",
        com.stripe.events.V2MoneyManagementPayoutMethodCreatedEvent.class);
    eventClassLookup.put(
        "v2.money_management.payout_method.updated",
        com.stripe.events.V2MoneyManagementPayoutMethodUpdatedEvent.class);
    eventClassLookup.put(
        "v2.money_management.received_credit.available",
        com.stripe.events.V2MoneyManagementReceivedCreditAvailableEvent.class);
    eventClassLookup.put(
        "v2.money_management.received_credit.failed",
        com.stripe.events.V2MoneyManagementReceivedCreditFailedEvent.class);
    eventClassLookup.put(
        "v2.money_management.received_credit.returned",
        com.stripe.events.V2MoneyManagementReceivedCreditReturnedEvent.class);
    eventClassLookup.put(
        "v2.money_management.received_credit.succeeded",
        com.stripe.events.V2MoneyManagementReceivedCreditSucceededEvent.class);
    eventClassLookup.put(
        "v2.money_management.received_debit.canceled",
        com.stripe.events.V2MoneyManagementReceivedDebitCanceledEvent.class);
    eventClassLookup.put(
        "v2.money_management.received_debit.failed",
        com.stripe.events.V2MoneyManagementReceivedDebitFailedEvent.class);
    eventClassLookup.put(
        "v2.money_management.received_debit.pending",
        com.stripe.events.V2MoneyManagementReceivedDebitPendingEvent.class);
    eventClassLookup.put(
        "v2.money_management.received_debit.succeeded",
        com.stripe.events.V2MoneyManagementReceivedDebitSucceededEvent.class);
    eventClassLookup.put(
        "v2.money_management.received_debit.updated",
        com.stripe.events.V2MoneyManagementReceivedDebitUpdatedEvent.class);
    eventClassLookup.put(
        "v2.money_management.recipient_verification.created",
        com.stripe.events.V2MoneyManagementRecipientVerificationCreatedEvent.class);
    eventClassLookup.put(
        "v2.money_management.recipient_verification.updated",
        com.stripe.events.V2MoneyManagementRecipientVerificationUpdatedEvent.class);
    eventClassLookup.put(
        "v2.money_management.spending_mandate.canceled",
        com.stripe.events.V2MoneyManagementSpendingMandateCanceledEvent.class);
    eventClassLookup.put(
        "v2.money_management.spending_mandate.created",
        com.stripe.events.V2MoneyManagementSpendingMandateCreatedEvent.class);
    eventClassLookup.put(
        "v2.money_management.spending_mandate.updated",
        com.stripe.events.V2MoneyManagementSpendingMandateUpdatedEvent.class);
    eventClassLookup.put(
        "v2.money_management.transaction.created",
        com.stripe.events.V2MoneyManagementTransactionCreatedEvent.class);
    eventClassLookup.put(
        "v2.money_management.transaction.updated",
        com.stripe.events.V2MoneyManagementTransactionUpdatedEvent.class);
    eventClassLookup.put(
        "v2.orchestrated_commerce.agreement.confirmed",
        com.stripe.events.V2OrchestratedCommerceAgreementConfirmedEvent.class);
    eventClassLookup.put(
        "v2.orchestrated_commerce.agreement.created",
        com.stripe.events.V2OrchestratedCommerceAgreementCreatedEvent.class);
    eventClassLookup.put(
        "v2.orchestrated_commerce.agreement.partially_confirmed",
        com.stripe.events.V2OrchestratedCommerceAgreementPartiallyConfirmedEvent.class);
    eventClassLookup.put(
        "v2.orchestrated_commerce.agreement.terminated",
        com.stripe.events.V2OrchestratedCommerceAgreementTerminatedEvent.class);
    eventClassLookup.put(
        "v2.payments.off_session_payment.attempt_failed",
        com.stripe.events.V2PaymentsOffSessionPaymentAttemptFailedEvent.class);
    eventClassLookup.put(
        "v2.payments.off_session_payment.attempt_started",
        com.stripe.events.V2PaymentsOffSessionPaymentAttemptStartedEvent.class);
    eventClassLookup.put(
        "v2.payments.off_session_payment.canceled",
        com.stripe.events.V2PaymentsOffSessionPaymentCanceledEvent.class);
    eventClassLookup.put(
        "v2.payments.off_session_payment.created",
        com.stripe.events.V2PaymentsOffSessionPaymentCreatedEvent.class);
    eventClassLookup.put(
        "v2.payments.off_session_payment.failed",
        com.stripe.events.V2PaymentsOffSessionPaymentFailedEvent.class);
    eventClassLookup.put(
        "v2.payments.off_session_payment.paused",
        com.stripe.events.V2PaymentsOffSessionPaymentPausedEvent.class);
    eventClassLookup.put(
        "v2.payments.off_session_payment.resumed",
        com.stripe.events.V2PaymentsOffSessionPaymentResumedEvent.class);
    eventClassLookup.put(
        "v2.payments.off_session_payment.succeeded",
        com.stripe.events.V2PaymentsOffSessionPaymentSucceededEvent.class);
    eventClassLookup.put(
        "v2.signals.account_evaluation.complete",
        com.stripe.events.V2SignalsAccountEvaluationCompleteEvent.class);
    eventClassLookup.put(
        "v2.signals.account_signal.fraudulent_merchant_ready",
        com.stripe.events.V2SignalsAccountSignalFraudulentMerchantReadyEvent.class);
    eventClassLookup.put(
        "v2.signals.account_signal.fraudulent_website_ready",
        com.stripe.events.V2SignalsAccountSignalFraudulentWebsiteReadyEvent.class);
  }
}
