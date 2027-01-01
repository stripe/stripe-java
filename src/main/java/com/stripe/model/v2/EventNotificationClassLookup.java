// File generated from our OpenAPI spec
package com.stripe.model.v2;

import com.stripe.model.v2.core.EventNotification;
import java.util.HashMap;
import java.util.Map;

/**
 * Event data class look up used in event deserialization. The key to look up is `object` string of
 * the model.
 *
 * <p>For internal use by Stripe SDK only.
 */
public final class EventNotificationClassLookup {
  public static final Map<String, Class<? extends EventNotification>> eventClassLookup =
      new HashMap<>();

  static {
    eventClassLookup.put(
        "v1.account.application.authorized",
        com.stripe.events.V1AccountApplicationAuthorizedEventNotification.class);
    eventClassLookup.put(
        "v1.account.application.deauthorized",
        com.stripe.events.V1AccountApplicationDeauthorizedEventNotification.class);
    eventClassLookup.put(
        "v1.account.business_type_changed",
        com.stripe.events.V1AccountBusinessTypeChangedEventNotification.class);
    eventClassLookup.put(
        "v1.account.details_submitted",
        com.stripe.events.V1AccountDetailsSubmittedEventNotification.class);
    eventClassLookup.put(
        "v1.account.external_account.created",
        com.stripe.events.V1AccountExternalAccountCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.account.external_account.default_for_currency_changed",
        com.stripe.events.V1AccountExternalAccountDefaultForCurrencyChangedEventNotification.class);
    eventClassLookup.put(
        "v1.account.external_account.deleted",
        com.stripe.events.V1AccountExternalAccountDeletedEventNotification.class);
    eventClassLookup.put(
        "v1.account.external_account.errored",
        com.stripe.events.V1AccountExternalAccountErroredEventNotification.class);
    eventClassLookup.put(
        "v1.account.external_account.payout_method_added",
        com.stripe.events.V1AccountExternalAccountPayoutMethodAddedEventNotification.class);
    eventClassLookup.put(
        "v1.account.external_account.payout_method_removed",
        com.stripe.events.V1AccountExternalAccountPayoutMethodRemovedEventNotification.class);
    eventClassLookup.put(
        "v1.account.external_account.tokenized_account_number_deactivated",
        com.stripe.events.V1AccountExternalAccountTokenizedAccountNumberDeactivatedEventNotification
            .class);
    eventClassLookup.put(
        "v1.account.external_account.updated",
        com.stripe.events.V1AccountExternalAccountUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.account.external_account.verification_failed",
        com.stripe.events.V1AccountExternalAccountVerificationFailedEventNotification.class);
    eventClassLookup.put(
        "v1.account.requirements_changed",
        com.stripe.events.V1AccountRequirementsChangedEventNotification.class);
    eventClassLookup.put(
        "v1.account.tos_acceptance_changed",
        com.stripe.events.V1AccountTosAcceptanceChangedEventNotification.class);
    eventClassLookup.put(
        "v1.account.updated", com.stripe.events.V1AccountUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.application_fee.created",
        com.stripe.events.V1ApplicationFeeCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.application_fee.refund.updated",
        com.stripe.events.V1ApplicationFeeRefundUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.application_fee.refunded",
        com.stripe.events.V1ApplicationFeeRefundedEventNotification.class);
    eventClassLookup.put(
        "v1.apps.install.created", com.stripe.events.V1AppsInstallCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.apps.install.deleted", com.stripe.events.V1AppsInstallDeletedEventNotification.class);
    eventClassLookup.put(
        "v1.apps.install.updated", com.stripe.events.V1AppsInstallUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.balance.available", com.stripe.events.V1BalanceAvailableEventNotification.class);
    eventClassLookup.put(
        "v1.balance_settings.updated",
        com.stripe.events.V1BalanceSettingsUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.billing.alert.triggered",
        com.stripe.events.V1BillingAlertTriggeredEventNotification.class);
    eventClassLookup.put(
        "v1.billing.credit_balance_transaction.created",
        com.stripe.events.V1BillingCreditBalanceTransactionCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.billing.credit_grant.created",
        com.stripe.events.V1BillingCreditGrantCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.billing.credit_grant.expires_at_changed",
        com.stripe.events.V1BillingCreditGrantExpiresAtChangedEventNotification.class);
    eventClassLookup.put(
        "v1.billing.credit_grant.updated",
        com.stripe.events.V1BillingCreditGrantUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.billing.credit_grant.voided",
        com.stripe.events.V1BillingCreditGrantVoidedEventNotification.class);
    eventClassLookup.put(
        "v1.billing.meter.created", com.stripe.events.V1BillingMeterCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.billing.meter.deactivated",
        com.stripe.events.V1BillingMeterDeactivatedEventNotification.class);
    eventClassLookup.put(
        "v1.billing.meter.error_report_triggered",
        com.stripe.events.V1BillingMeterErrorReportTriggeredEventNotification.class);
    eventClassLookup.put(
        "v1.billing.meter.no_meter_found",
        com.stripe.events.V1BillingMeterNoMeterFoundEventNotification.class);
    eventClassLookup.put(
        "v1.billing.meter.reactivated",
        com.stripe.events.V1BillingMeterReactivatedEventNotification.class);
    eventClassLookup.put(
        "v1.billing.meter.updated", com.stripe.events.V1BillingMeterUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.billing_portal.configuration.created",
        com.stripe.events.V1BillingPortalConfigurationCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.billing_portal.configuration.deactivated",
        com.stripe.events.V1BillingPortalConfigurationDeactivatedEventNotification.class);
    eventClassLookup.put(
        "v1.billing_portal.configuration.features_changed",
        com.stripe.events.V1BillingPortalConfigurationFeaturesChangedEventNotification.class);
    eventClassLookup.put(
        "v1.billing_portal.configuration.reactivated",
        com.stripe.events.V1BillingPortalConfigurationReactivatedEventNotification.class);
    eventClassLookup.put(
        "v1.billing_portal.configuration.updated",
        com.stripe.events.V1BillingPortalConfigurationUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.billing_portal.session.created",
        com.stripe.events.V1BillingPortalSessionCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.capability.active", com.stripe.events.V1CapabilityActiveEventNotification.class);
    eventClassLookup.put(
        "v1.capability.inactive", com.stripe.events.V1CapabilityInactiveEventNotification.class);
    eventClassLookup.put(
        "v1.capability.requirements_changed",
        com.stripe.events.V1CapabilityRequirementsChangedEventNotification.class);
    eventClassLookup.put(
        "v1.capability.unrequested",
        com.stripe.events.V1CapabilityUnrequestedEventNotification.class);
    eventClassLookup.put(
        "v1.capability.updated", com.stripe.events.V1CapabilityUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.cash_balance.funds_available",
        com.stripe.events.V1CashBalanceFundsAvailableEventNotification.class);
    eventClassLookup.put(
        "v1.charge.balance_transaction_created",
        com.stripe.events.V1ChargeBalanceTransactionCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.charge.captured", com.stripe.events.V1ChargeCapturedEventNotification.class);
    eventClassLookup.put(
        "v1.charge.dispute.appeal_needs_response",
        com.stripe.events.V1ChargeDisputeAppealNeedsResponseEventNotification.class);
    eventClassLookup.put(
        "v1.charge.dispute.appeal_under_review",
        com.stripe.events.V1ChargeDisputeAppealUnderReviewEventNotification.class);
    eventClassLookup.put(
        "v1.charge.dispute.closed", com.stripe.events.V1ChargeDisputeClosedEventNotification.class);
    eventClassLookup.put(
        "v1.charge.dispute.created",
        com.stripe.events.V1ChargeDisputeCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.charge.dispute.enhanced_eligibility_changed",
        com.stripe.events.V1ChargeDisputeEnhancedEligibilityChangedEventNotification.class);
    eventClassLookup.put(
        "v1.charge.dispute.evidence_due_by_changed",
        com.stripe.events.V1ChargeDisputeEvidenceDueByChangedEventNotification.class);
    eventClassLookup.put(
        "v1.charge.dispute.funds_reinstated",
        com.stripe.events.V1ChargeDisputeFundsReinstatedEventNotification.class);
    eventClassLookup.put(
        "v1.charge.dispute.funds_withdrawn",
        com.stripe.events.V1ChargeDisputeFundsWithdrawnEventNotification.class);
    eventClassLookup.put(
        "v1.charge.dispute.lost", com.stripe.events.V1ChargeDisputeLostEventNotification.class);
    eventClassLookup.put(
        "v1.charge.dispute.needs_response",
        com.stripe.events.V1ChargeDisputeNeedsResponseEventNotification.class);
    eventClassLookup.put(
        "v1.charge.dispute.prevented",
        com.stripe.events.V1ChargeDisputePreventedEventNotification.class);
    eventClassLookup.put(
        "v1.charge.dispute.smart_disputes_available",
        com.stripe.events.V1ChargeDisputeSmartDisputesAvailableEventNotification.class);
    eventClassLookup.put(
        "v1.charge.dispute.smart_disputes_requires_evidence",
        com.stripe.events.V1ChargeDisputeSmartDisputesRequiresEvidenceEventNotification.class);
    eventClassLookup.put(
        "v1.charge.dispute.smart_disputes_unavailable",
        com.stripe.events.V1ChargeDisputeSmartDisputesUnavailableEventNotification.class);
    eventClassLookup.put(
        "v1.charge.dispute.under_review",
        com.stripe.events.V1ChargeDisputeUnderReviewEventNotification.class);
    eventClassLookup.put(
        "v1.charge.dispute.updated",
        com.stripe.events.V1ChargeDisputeUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.charge.dispute.warning_closed",
        com.stripe.events.V1ChargeDisputeWarningClosedEventNotification.class);
    eventClassLookup.put(
        "v1.charge.dispute.warning_needs_response",
        com.stripe.events.V1ChargeDisputeWarningNeedsResponseEventNotification.class);
    eventClassLookup.put(
        "v1.charge.dispute.warning_under_review",
        com.stripe.events.V1ChargeDisputeWarningUnderReviewEventNotification.class);
    eventClassLookup.put(
        "v1.charge.dispute.won", com.stripe.events.V1ChargeDisputeWonEventNotification.class);
    eventClassLookup.put(
        "v1.charge.disputed", com.stripe.events.V1ChargeDisputedEventNotification.class);
    eventClassLookup.put(
        "v1.charge.expired", com.stripe.events.V1ChargeExpiredEventNotification.class);
    eventClassLookup.put(
        "v1.charge.failed", com.stripe.events.V1ChargeFailedEventNotification.class);
    eventClassLookup.put(
        "v1.charge.fraud_details_updated",
        com.stripe.events.V1ChargeFraudDetailsUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.charge.pending", com.stripe.events.V1ChargePendingEventNotification.class);
    eventClassLookup.put(
        "v1.charge.reauthorization_failed",
        com.stripe.events.V1ChargeReauthorizationFailedEventNotification.class);
    eventClassLookup.put(
        "v1.charge.reauthorization_succeeded",
        com.stripe.events.V1ChargeReauthorizationSucceededEventNotification.class);
    eventClassLookup.put(
        "v1.charge.refund.updated", com.stripe.events.V1ChargeRefundUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.charge.refunded", com.stripe.events.V1ChargeRefundedEventNotification.class);
    eventClassLookup.put(
        "v1.charge.succeeded", com.stripe.events.V1ChargeSucceededEventNotification.class);
    eventClassLookup.put(
        "v1.charge.updated", com.stripe.events.V1ChargeUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.checkout.session.async_payment_failed",
        com.stripe.events.V1CheckoutSessionAsyncPaymentFailedEventNotification.class);
    eventClassLookup.put(
        "v1.checkout.session.async_payment_succeeded",
        com.stripe.events.V1CheckoutSessionAsyncPaymentSucceededEventNotification.class);
    eventClassLookup.put(
        "v1.checkout.session.completed",
        com.stripe.events.V1CheckoutSessionCompletedEventNotification.class);
    eventClassLookup.put(
        "v1.checkout.session.created",
        com.stripe.events.V1CheckoutSessionCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.checkout.session.expired",
        com.stripe.events.V1CheckoutSessionExpiredEventNotification.class);
    eventClassLookup.put(
        "v1.climate.order.canceled",
        com.stripe.events.V1ClimateOrderCanceledEventNotification.class);
    eventClassLookup.put(
        "v1.climate.order.created", com.stripe.events.V1ClimateOrderCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.climate.order.delayed", com.stripe.events.V1ClimateOrderDelayedEventNotification.class);
    eventClassLookup.put(
        "v1.climate.order.delivered",
        com.stripe.events.V1ClimateOrderDeliveredEventNotification.class);
    eventClassLookup.put(
        "v1.climate.order.product_substituted",
        com.stripe.events.V1ClimateOrderProductSubstitutedEventNotification.class);
    eventClassLookup.put(
        "v1.climate.product.created",
        com.stripe.events.V1ClimateProductCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.climate.product.pricing_updated",
        com.stripe.events.V1ClimateProductPricingUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.coupon.created", com.stripe.events.V1CouponCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.coupon.deleted", com.stripe.events.V1CouponDeletedEventNotification.class);
    eventClassLookup.put(
        "v1.coupon.updated", com.stripe.events.V1CouponUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.credit_note.created", com.stripe.events.V1CreditNoteCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.credit_note.updated", com.stripe.events.V1CreditNoteUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.credit_note.voided", com.stripe.events.V1CreditNoteVoidedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.address_changed",
        com.stripe.events.V1CustomerAddressChangedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.created", com.stripe.events.V1CustomerCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.default_source_changed",
        com.stripe.events.V1CustomerDefaultSourceChangedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.deleted", com.stripe.events.V1CustomerDeletedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.delinquent", com.stripe.events.V1CustomerDelinquentEventNotification.class);
    eventClassLookup.put(
        "v1.customer.discount.created",
        com.stripe.events.V1CustomerDiscountCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.discount.deleted",
        com.stripe.events.V1CustomerDiscountDeletedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.discount.source_changed",
        com.stripe.events.V1CustomerDiscountSourceChangedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.discount.updated",
        com.stripe.events.V1CustomerDiscountUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.invoice_settings_changed",
        com.stripe.events.V1CustomerInvoiceSettingsChangedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.no_longer_delinquent",
        com.stripe.events.V1CustomerNoLongerDelinquentEventNotification.class);
    eventClassLookup.put(
        "v1.customer.no_longer_tax_exempt",
        com.stripe.events.V1CustomerNoLongerTaxExemptEventNotification.class);
    eventClassLookup.put(
        "v1.customer.source.errored",
        com.stripe.events.V1CustomerSourceErroredEventNotification.class);
    eventClassLookup.put(
        "v1.customer.source.expiration_changed",
        com.stripe.events.V1CustomerSourceExpirationChangedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.source.tokenized_account_number_deactivated",
        com.stripe.events.V1CustomerSourceTokenizedAccountNumberDeactivatedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.source.validated",
        com.stripe.events.V1CustomerSourceValidatedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.source.verification_failed",
        com.stripe.events.V1CustomerSourceVerificationFailedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.source.verified",
        com.stripe.events.V1CustomerSourceVerifiedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.subscription.active",
        com.stripe.events.V1CustomerSubscriptionActiveEventNotification.class);
    eventClassLookup.put(
        "v1.customer.subscription.cancel_at_changed",
        com.stripe.events.V1CustomerSubscriptionCancelAtChangedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.subscription.created",
        com.stripe.events.V1CustomerSubscriptionCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.subscription.default_payment_method_changed",
        com.stripe.events.V1CustomerSubscriptionDefaultPaymentMethodChangedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.subscription.deleted",
        com.stripe.events.V1CustomerSubscriptionDeletedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.subscription.incomplete",
        com.stripe.events.V1CustomerSubscriptionIncompleteEventNotification.class);
    eventClassLookup.put(
        "v1.customer.subscription.incomplete_expired",
        com.stripe.events.V1CustomerSubscriptionIncompleteExpiredEventNotification.class);
    eventClassLookup.put(
        "v1.customer.subscription.item_added",
        com.stripe.events.V1CustomerSubscriptionItemAddedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.subscription.item_price_changed",
        com.stripe.events.V1CustomerSubscriptionItemPriceChangedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.subscription.item_quantity_changed",
        com.stripe.events.V1CustomerSubscriptionItemQuantityChangedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.subscription.item_removed",
        com.stripe.events.V1CustomerSubscriptionItemRemovedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.subscription.item_tax_rates_changed",
        com.stripe.events.V1CustomerSubscriptionItemTaxRatesChangedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.subscription.past_due",
        com.stripe.events.V1CustomerSubscriptionPastDueEventNotification.class);
    eventClassLookup.put(
        "v1.customer.subscription.paused",
        com.stripe.events.V1CustomerSubscriptionPausedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.subscription.pending_update_applied",
        com.stripe.events.V1CustomerSubscriptionPendingUpdateAppliedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.subscription.pending_update_expired",
        com.stripe.events.V1CustomerSubscriptionPendingUpdateExpiredEventNotification.class);
    eventClassLookup.put(
        "v1.customer.subscription.resumed",
        com.stripe.events.V1CustomerSubscriptionResumedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.subscription.trial_end_changed",
        com.stripe.events.V1CustomerSubscriptionTrialEndChangedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.subscription.trial_will_end",
        com.stripe.events.V1CustomerSubscriptionTrialWillEndEventNotification.class);
    eventClassLookup.put(
        "v1.customer.subscription.trialing",
        com.stripe.events.V1CustomerSubscriptionTrialingEventNotification.class);
    eventClassLookup.put(
        "v1.customer.subscription.unpaid",
        com.stripe.events.V1CustomerSubscriptionUnpaidEventNotification.class);
    eventClassLookup.put(
        "v1.customer.subscription.updated",
        com.stripe.events.V1CustomerSubscriptionUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.tax_exempt", com.stripe.events.V1CustomerTaxExemptEventNotification.class);
    eventClassLookup.put(
        "v1.customer.tax_exempt_reverse",
        com.stripe.events.V1CustomerTaxExemptReverseEventNotification.class);
    eventClassLookup.put(
        "v1.customer.tax_id.created",
        com.stripe.events.V1CustomerTaxIdCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.tax_id.deleted",
        com.stripe.events.V1CustomerTaxIdDeletedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.tax_id.unavailable",
        com.stripe.events.V1CustomerTaxIdUnavailableEventNotification.class);
    eventClassLookup.put(
        "v1.customer.tax_id.unverified",
        com.stripe.events.V1CustomerTaxIdUnverifiedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.tax_id.updated",
        com.stripe.events.V1CustomerTaxIdUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.tax_id.verified",
        com.stripe.events.V1CustomerTaxIdVerifiedEventNotification.class);
    eventClassLookup.put(
        "v1.customer.updated", com.stripe.events.V1CustomerUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.customer_cash_balance_transaction.created",
        com.stripe.events.V1CustomerCashBalanceTransactionCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.entitlements.active_entitlement_summary.entitlement_added",
        com.stripe.events.V1EntitlementsActiveEntitlementSummaryEntitlementAddedEventNotification
            .class);
    eventClassLookup.put(
        "v1.entitlements.active_entitlement_summary.entitlement_removed",
        com.stripe.events.V1EntitlementsActiveEntitlementSummaryEntitlementRemovedEventNotification
            .class);
    eventClassLookup.put(
        "v1.entitlements.active_entitlement_summary.updated",
        com.stripe.events.V1EntitlementsActiveEntitlementSummaryUpdatedEventNotification.class);
    eventClassLookup.put("v1.file.created", com.stripe.events.V1FileCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.financial_connections.account.account_numbers_updated",
        com.stripe.events.V1FinancialConnectionsAccountAccountNumbersUpdatedEventNotification
            .class);
    eventClassLookup.put(
        "v1.financial_connections.account.balance_refresh_failed",
        com.stripe.events.V1FinancialConnectionsAccountBalanceRefreshFailedEventNotification.class);
    eventClassLookup.put(
        "v1.financial_connections.account.balance_refresh_succeeded",
        com.stripe.events.V1FinancialConnectionsAccountBalanceRefreshSucceededEventNotification
            .class);
    eventClassLookup.put(
        "v1.financial_connections.account.created",
        com.stripe.events.V1FinancialConnectionsAccountCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.financial_connections.account.deactivated",
        com.stripe.events.V1FinancialConnectionsAccountDeactivatedEventNotification.class);
    eventClassLookup.put(
        "v1.financial_connections.account.disconnected",
        com.stripe.events.V1FinancialConnectionsAccountDisconnectedEventNotification.class);
    eventClassLookup.put(
        "v1.financial_connections.account.expected_deactivation_date_updated",
        com.stripe.events
            .V1FinancialConnectionsAccountExpectedDeactivationDateUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.financial_connections.account.inferred_balances_refresh_failed",
        com.stripe.events
            .V1FinancialConnectionsAccountInferredBalancesRefreshFailedEventNotification.class);
    eventClassLookup.put(
        "v1.financial_connections.account.inferred_balances_refresh_succeeded",
        com.stripe.events
            .V1FinancialConnectionsAccountInferredBalancesRefreshSucceededEventNotification.class);
    eventClassLookup.put(
        "v1.financial_connections.account.ownership_refresh_failed",
        com.stripe.events.V1FinancialConnectionsAccountOwnershipRefreshFailedEventNotification
            .class);
    eventClassLookup.put(
        "v1.financial_connections.account.ownership_refresh_succeeded",
        com.stripe.events.V1FinancialConnectionsAccountOwnershipRefreshSucceededEventNotification
            .class);
    eventClassLookup.put(
        "v1.financial_connections.account.reactivated",
        com.stripe.events.V1FinancialConnectionsAccountReactivatedEventNotification.class);
    eventClassLookup.put(
        "v1.financial_connections.account.refreshed_balance",
        com.stripe.events.V1FinancialConnectionsAccountRefreshedBalanceEventNotification.class);
    eventClassLookup.put(
        "v1.financial_connections.account.refreshed_ownership",
        com.stripe.events.V1FinancialConnectionsAccountRefreshedOwnershipEventNotification.class);
    eventClassLookup.put(
        "v1.financial_connections.account.refreshed_transactions",
        com.stripe.events.V1FinancialConnectionsAccountRefreshedTransactionsEventNotification
            .class);
    eventClassLookup.put(
        "v1.financial_connections.account.risk_intelligence_refresh_failed",
        com.stripe.events
            .V1FinancialConnectionsAccountRiskIntelligenceRefreshFailedEventNotification.class);
    eventClassLookup.put(
        "v1.financial_connections.account.risk_intelligence_refresh_succeeded",
        com.stripe.events
            .V1FinancialConnectionsAccountRiskIntelligenceRefreshSucceededEventNotification.class);
    eventClassLookup.put(
        "v1.financial_connections.account.supported_payment_method_types_updated",
        com.stripe.events
            .V1FinancialConnectionsAccountSupportedPaymentMethodTypesUpdatedEventNotification
            .class);
    eventClassLookup.put(
        "v1.financial_connections.account.transactions_refresh_failed",
        com.stripe.events.V1FinancialConnectionsAccountTransactionsRefreshFailedEventNotification
            .class);
    eventClassLookup.put(
        "v1.financial_connections.account.transactions_refresh_succeeded",
        com.stripe.events.V1FinancialConnectionsAccountTransactionsRefreshSucceededEventNotification
            .class);
    eventClassLookup.put(
        "v1.financial_connections.account.upcoming_account_number_expiry",
        com.stripe.events.V1FinancialConnectionsAccountUpcomingAccountNumberExpiryEventNotification
            .class);
    eventClassLookup.put(
        "v1.financial_connections.account.upcoming_deactivation",
        com.stripe.events.V1FinancialConnectionsAccountUpcomingDeactivationEventNotification.class);
    eventClassLookup.put(
        "v1.identity.verification_session.canceled",
        com.stripe.events.V1IdentityVerificationSessionCanceledEventNotification.class);
    eventClassLookup.put(
        "v1.identity.verification_session.created",
        com.stripe.events.V1IdentityVerificationSessionCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.identity.verification_session.processing",
        com.stripe.events.V1IdentityVerificationSessionProcessingEventNotification.class);
    eventClassLookup.put(
        "v1.identity.verification_session.redacted",
        com.stripe.events.V1IdentityVerificationSessionRedactedEventNotification.class);
    eventClassLookup.put(
        "v1.identity.verification_session.requires_input",
        com.stripe.events.V1IdentityVerificationSessionRequiresInputEventNotification.class);
    eventClassLookup.put(
        "v1.identity.verification_session.verified",
        com.stripe.events.V1IdentityVerificationSessionVerifiedEventNotification.class);
    eventClassLookup.put(
        "v1.invoice.created", com.stripe.events.V1InvoiceCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.invoice.deleted", com.stripe.events.V1InvoiceDeletedEventNotification.class);
    eventClassLookup.put(
        "v1.invoice.discount_added",
        com.stripe.events.V1InvoiceDiscountAddedEventNotification.class);
    eventClassLookup.put(
        "v1.invoice.discount_removed",
        com.stripe.events.V1InvoiceDiscountRemovedEventNotification.class);
    eventClassLookup.put(
        "v1.invoice.finalization_failed",
        com.stripe.events.V1InvoiceFinalizationFailedEventNotification.class);
    eventClassLookup.put(
        "v1.invoice.finalized", com.stripe.events.V1InvoiceFinalizedEventNotification.class);
    eventClassLookup.put(
        "v1.invoice.line_item_added",
        com.stripe.events.V1InvoiceLineItemAddedEventNotification.class);
    eventClassLookup.put(
        "v1.invoice.line_item_pricing_changed",
        com.stripe.events.V1InvoiceLineItemPricingChangedEventNotification.class);
    eventClassLookup.put(
        "v1.invoice.line_item_quantity_changed",
        com.stripe.events.V1InvoiceLineItemQuantityChangedEventNotification.class);
    eventClassLookup.put(
        "v1.invoice.line_item_removed",
        com.stripe.events.V1InvoiceLineItemRemovedEventNotification.class);
    eventClassLookup.put(
        "v1.invoice.marked_uncollectible",
        com.stripe.events.V1InvoiceMarkedUncollectibleEventNotification.class);
    eventClassLookup.put(
        "v1.invoice.overdue", com.stripe.events.V1InvoiceOverdueEventNotification.class);
    eventClassLookup.put(
        "v1.invoice.overpaid", com.stripe.events.V1InvoiceOverpaidEventNotification.class);
    eventClassLookup.put("v1.invoice.paid", com.stripe.events.V1InvoicePaidEventNotification.class);
    eventClassLookup.put(
        "v1.invoice.payment_action_required",
        com.stripe.events.V1InvoicePaymentActionRequiredEventNotification.class);
    eventClassLookup.put(
        "v1.invoice.payment_attempt_required",
        com.stripe.events.V1InvoicePaymentAttemptRequiredEventNotification.class);
    eventClassLookup.put(
        "v1.invoice.payment_failed",
        com.stripe.events.V1InvoicePaymentFailedEventNotification.class);
    eventClassLookup.put(
        "v1.invoice.payment_succeeded",
        com.stripe.events.V1InvoicePaymentSucceededEventNotification.class);
    eventClassLookup.put("v1.invoice.sent", com.stripe.events.V1InvoiceSentEventNotification.class);
    eventClassLookup.put(
        "v1.invoice.upcoming", com.stripe.events.V1InvoiceUpcomingEventNotification.class);
    eventClassLookup.put(
        "v1.invoice.updated", com.stripe.events.V1InvoiceUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.invoice.voided", com.stripe.events.V1InvoiceVoidedEventNotification.class);
    eventClassLookup.put(
        "v1.invoice.will_be_due", com.stripe.events.V1InvoiceWillBeDueEventNotification.class);
    eventClassLookup.put(
        "v1.invoice_payment.canceled",
        com.stripe.events.V1InvoicePaymentCanceledEventNotification.class);
    eventClassLookup.put(
        "v1.invoice_payment.open", com.stripe.events.V1InvoicePaymentOpenEventNotification.class);
    eventClassLookup.put(
        "v1.invoice_payment.paid", com.stripe.events.V1InvoicePaymentPaidEventNotification.class);
    eventClassLookup.put(
        "v1.invoiceitem.amount_changed",
        com.stripe.events.V1InvoiceitemAmountChangedEventNotification.class);
    eventClassLookup.put(
        "v1.invoiceitem.created", com.stripe.events.V1InvoiceitemCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.invoiceitem.deleted", com.stripe.events.V1InvoiceitemDeletedEventNotification.class);
    eventClassLookup.put(
        "v1.invoiceitem.discount_added",
        com.stripe.events.V1InvoiceitemDiscountAddedEventNotification.class);
    eventClassLookup.put(
        "v1.invoiceitem.discount_removed",
        com.stripe.events.V1InvoiceitemDiscountRemovedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_authorization.closed",
        com.stripe.events.V1IssuingAuthorizationClosedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_authorization.created",
        com.stripe.events.V1IssuingAuthorizationCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_authorization.expired",
        com.stripe.events.V1IssuingAuthorizationExpiredEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_authorization.reversed",
        com.stripe.events.V1IssuingAuthorizationReversedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_authorization.updated",
        com.stripe.events.V1IssuingAuthorizationUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_card.activated",
        com.stripe.events.V1IssuingCardActivatedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_card.canceled", com.stripe.events.V1IssuingCardCanceledEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_card.card_delivered",
        com.stripe.events.V1IssuingCardCardDeliveredEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_card.card_delivery_failed",
        com.stripe.events.V1IssuingCardCardDeliveryFailedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_card.card_returned",
        com.stripe.events.V1IssuingCardCardReturnedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_card.card_shipped",
        com.stripe.events.V1IssuingCardCardShippedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_card.created", com.stripe.events.V1IssuingCardCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_card.deactivated",
        com.stripe.events.V1IssuingCardDeactivatedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_card.offline_pin_active",
        com.stripe.events.V1IssuingCardOfflinePinActiveEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_card.offline_pin_blocked",
        com.stripe.events.V1IssuingCardOfflinePinBlockedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_card.offline_pin_updating",
        com.stripe.events.V1IssuingCardOfflinePinUpdatingEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_card.online_pin_active",
        com.stripe.events.V1IssuingCardOnlinePinActiveEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_card.online_pin_blocked",
        com.stripe.events.V1IssuingCardOnlinePinBlockedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_card.replaced", com.stripe.events.V1IssuingCardReplacedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_card.updated", com.stripe.events.V1IssuingCardUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_cardholder.activated",
        com.stripe.events.V1IssuingCardholderActivatedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_cardholder.billing_address_changed",
        com.stripe.events.V1IssuingCardholderBillingAddressChangedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_cardholder.blocked",
        com.stripe.events.V1IssuingCardholderBlockedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_cardholder.created",
        com.stripe.events.V1IssuingCardholderCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_cardholder.deactivated",
        com.stripe.events.V1IssuingCardholderDeactivatedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_cardholder.requirements_changed",
        com.stripe.events.V1IssuingCardholderRequirementsChangedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_cardholder.spending_controls_changed",
        com.stripe.events.V1IssuingCardholderSpendingControlsChangedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_cardholder.updated",
        com.stripe.events.V1IssuingCardholderUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_dispute.closed",
        com.stripe.events.V1IssuingDisputeClosedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_dispute.created",
        com.stripe.events.V1IssuingDisputeCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_dispute.expired",
        com.stripe.events.V1IssuingDisputeExpiredEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_dispute.funds_reinstated",
        com.stripe.events.V1IssuingDisputeFundsReinstatedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_dispute.funds_rescinded",
        com.stripe.events.V1IssuingDisputeFundsRescindedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_dispute.lost", com.stripe.events.V1IssuingDisputeLostEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_dispute.submitted",
        com.stripe.events.V1IssuingDisputeSubmittedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_dispute.updated",
        com.stripe.events.V1IssuingDisputeUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_dispute.won", com.stripe.events.V1IssuingDisputeWonEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_personalization_design.activated",
        com.stripe.events.V1IssuingPersonalizationDesignActivatedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_personalization_design.created",
        com.stripe.events.V1IssuingPersonalizationDesignCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_personalization_design.deactivated",
        com.stripe.events.V1IssuingPersonalizationDesignDeactivatedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_personalization_design.rejected",
        com.stripe.events.V1IssuingPersonalizationDesignRejectedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_personalization_design.updated",
        com.stripe.events.V1IssuingPersonalizationDesignUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_token.activated",
        com.stripe.events.V1IssuingTokenActivatedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_token.created", com.stripe.events.V1IssuingTokenCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_token.deleted", com.stripe.events.V1IssuingTokenDeletedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_token.migrated",
        com.stripe.events.V1IssuingTokenMigratedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_token.suspended",
        com.stripe.events.V1IssuingTokenSuspendedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_token.updated", com.stripe.events.V1IssuingTokenUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_transaction.created",
        com.stripe.events.V1IssuingTransactionCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_transaction.dispute_linked",
        com.stripe.events.V1IssuingTransactionDisputeLinkedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_transaction.purchase_details_receipt_updated",
        com.stripe.events.V1IssuingTransactionPurchaseDetailsReceiptUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.issuing_transaction.updated",
        com.stripe.events.V1IssuingTransactionUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.mandate.active", com.stripe.events.V1MandateActiveEventNotification.class);
    eventClassLookup.put(
        "v1.mandate.inactive", com.stripe.events.V1MandateInactiveEventNotification.class);
    eventClassLookup.put(
        "v1.mandate.pending", com.stripe.events.V1MandatePendingEventNotification.class);
    eventClassLookup.put(
        "v1.mandate.updated", com.stripe.events.V1MandateUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.anomalous_guaranteed",
        com.stripe.events.V1PaymentAttemptRecordEntryAnomalousGuaranteedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.authenticated",
        com.stripe.events.V1PaymentAttemptRecordEntryAuthenticatedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.authorized",
        com.stripe.events.V1PaymentAttemptRecordEntryAuthorizedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.canceled",
        com.stripe.events.V1PaymentAttemptRecordEntryCanceledEventNotification.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.capture_initiated",
        com.stripe.events.V1PaymentAttemptRecordEntryCaptureInitiatedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.capture_settled",
        com.stripe.events.V1PaymentAttemptRecordEntryCaptureSettledEventNotification.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.failed",
        com.stripe.events.V1PaymentAttemptRecordEntryFailedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.guaranteed",
        com.stripe.events.V1PaymentAttemptRecordEntryGuaranteedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.initiated",
        com.stripe.events.V1PaymentAttemptRecordEntryInitiatedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.refund_failed",
        com.stripe.events.V1PaymentAttemptRecordEntryRefundFailedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.refund_initiated",
        com.stripe.events.V1PaymentAttemptRecordEntryRefundInitiatedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_attempt_record_entry.refunded",
        com.stripe.events.V1PaymentAttemptRecordEntryRefundedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_intent.amount_capturable_updated",
        com.stripe.events.V1PaymentIntentAmountCapturableUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_intent.canceled",
        com.stripe.events.V1PaymentIntentCanceledEventNotification.class);
    eventClassLookup.put(
        "v1.payment_intent.created",
        com.stripe.events.V1PaymentIntentCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_intent.partially_funded",
        com.stripe.events.V1PaymentIntentPartiallyFundedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_intent.payment_failed",
        com.stripe.events.V1PaymentIntentPaymentFailedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_intent.processing",
        com.stripe.events.V1PaymentIntentProcessingEventNotification.class);
    eventClassLookup.put(
        "v1.payment_intent.requires_action",
        com.stripe.events.V1PaymentIntentRequiresActionEventNotification.class);
    eventClassLookup.put(
        "v1.payment_intent.requires_capture",
        com.stripe.events.V1PaymentIntentRequiresCaptureEventNotification.class);
    eventClassLookup.put(
        "v1.payment_intent.requires_reauthorization",
        com.stripe.events.V1PaymentIntentRequiresReauthorizationEventNotification.class);
    eventClassLookup.put(
        "v1.payment_intent.succeeded",
        com.stripe.events.V1PaymentIntentSucceededEventNotification.class);
    eventClassLookup.put(
        "v1.payment_link.activated",
        com.stripe.events.V1PaymentLinkActivatedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_link.created", com.stripe.events.V1PaymentLinkCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_link.deactivated",
        com.stripe.events.V1PaymentLinkDeactivatedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_link.updated", com.stripe.events.V1PaymentLinkUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_method.allow_redisplay_changed",
        com.stripe.events.V1PaymentMethodAllowRedisplayChangedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_method.attached",
        com.stripe.events.V1PaymentMethodAttachedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_method.automatically_updated",
        com.stripe.events.V1PaymentMethodAutomaticallyUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_method.created",
        com.stripe.events.V1PaymentMethodCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_method.detached",
        com.stripe.events.V1PaymentMethodDetachedEventNotification.class);
    eventClassLookup.put(
        "v1.payment_method.updated",
        com.stripe.events.V1PaymentMethodUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.payout.canceled", com.stripe.events.V1PayoutCanceledEventNotification.class);
    eventClassLookup.put(
        "v1.payout.created", com.stripe.events.V1PayoutCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.payout.failed", com.stripe.events.V1PayoutFailedEventNotification.class);
    eventClassLookup.put(
        "v1.payout.in_transit", com.stripe.events.V1PayoutInTransitEventNotification.class);
    eventClassLookup.put("v1.payout.paid", com.stripe.events.V1PayoutPaidEventNotification.class);
    eventClassLookup.put(
        "v1.payout.reconciliation_completed",
        com.stripe.events.V1PayoutReconciliationCompletedEventNotification.class);
    eventClassLookup.put(
        "v1.payout.updated", com.stripe.events.V1PayoutUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.person.address_changed",
        com.stripe.events.V1PersonAddressChangedEventNotification.class);
    eventClassLookup.put(
        "v1.person.created", com.stripe.events.V1PersonCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.person.deleted", com.stripe.events.V1PersonDeletedEventNotification.class);
    eventClassLookup.put(
        "v1.person.id_number_changed",
        com.stripe.events.V1PersonIdNumberChangedEventNotification.class);
    eventClassLookup.put(
        "v1.person.relationship_changed",
        com.stripe.events.V1PersonRelationshipChangedEventNotification.class);
    eventClassLookup.put(
        "v1.person.requirements_changed",
        com.stripe.events.V1PersonRequirementsChangedEventNotification.class);
    eventClassLookup.put(
        "v1.person.updated", com.stripe.events.V1PersonUpdatedEventNotification.class);
    eventClassLookup.put("v1.plan.created", com.stripe.events.V1PlanCreatedEventNotification.class);
    eventClassLookup.put("v1.plan.deleted", com.stripe.events.V1PlanDeletedEventNotification.class);
    eventClassLookup.put("v1.plan.updated", com.stripe.events.V1PlanUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.price.activated", com.stripe.events.V1PriceActivatedEventNotification.class);
    eventClassLookup.put(
        "v1.price.created", com.stripe.events.V1PriceCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.price.deactivated", com.stripe.events.V1PriceDeactivatedEventNotification.class);
    eventClassLookup.put(
        "v1.price.deleted", com.stripe.events.V1PriceDeletedEventNotification.class);
    eventClassLookup.put(
        "v1.price.lookup_key_changed",
        com.stripe.events.V1PriceLookupKeyChangedEventNotification.class);
    eventClassLookup.put(
        "v1.price.tax_behavior_changed",
        com.stripe.events.V1PriceTaxBehaviorChangedEventNotification.class);
    eventClassLookup.put(
        "v1.price.updated", com.stripe.events.V1PriceUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.product.activated", com.stripe.events.V1ProductActivatedEventNotification.class);
    eventClassLookup.put(
        "v1.product.created", com.stripe.events.V1ProductCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.product.deactivated", com.stripe.events.V1ProductDeactivatedEventNotification.class);
    eventClassLookup.put(
        "v1.product.default_price_changed",
        com.stripe.events.V1ProductDefaultPriceChangedEventNotification.class);
    eventClassLookup.put(
        "v1.product.deleted", com.stripe.events.V1ProductDeletedEventNotification.class);
    eventClassLookup.put(
        "v1.product.tax_code_changed",
        com.stripe.events.V1ProductTaxCodeChangedEventNotification.class);
    eventClassLookup.put(
        "v1.product.updated", com.stripe.events.V1ProductUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.promotion_code.created",
        com.stripe.events.V1PromotionCodeCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.promotion_code.fully_redeemed",
        com.stripe.events.V1PromotionCodeFullyRedeemedEventNotification.class);
    eventClassLookup.put(
        "v1.promotion_code.updated",
        com.stripe.events.V1PromotionCodeUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.quote.accepted", com.stripe.events.V1QuoteAcceptedEventNotification.class);
    eventClassLookup.put(
        "v1.quote.canceled", com.stripe.events.V1QuoteCanceledEventNotification.class);
    eventClassLookup.put(
        "v1.quote.created", com.stripe.events.V1QuoteCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.quote.finalized", com.stripe.events.V1QuoteFinalizedEventNotification.class);
    eventClassLookup.put(
        "v1.radar.early_fraud_warning.actionable_changed",
        com.stripe.events.V1RadarEarlyFraudWarningActionableChangedEventNotification.class);
    eventClassLookup.put(
        "v1.radar.early_fraud_warning.created",
        com.stripe.events.V1RadarEarlyFraudWarningCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.radar.early_fraud_warning.updated",
        com.stripe.events.V1RadarEarlyFraudWarningUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.refund.canceled", com.stripe.events.V1RefundCanceledEventNotification.class);
    eventClassLookup.put(
        "v1.refund.created", com.stripe.events.V1RefundCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.refund.failed", com.stripe.events.V1RefundFailedEventNotification.class);
    eventClassLookup.put(
        "v1.refund.pending", com.stripe.events.V1RefundPendingEventNotification.class);
    eventClassLookup.put(
        "v1.refund.requires_action",
        com.stripe.events.V1RefundRequiresActionEventNotification.class);
    eventClassLookup.put(
        "v1.refund.succeeded", com.stripe.events.V1RefundSucceededEventNotification.class);
    eventClassLookup.put(
        "v1.refund.updated", com.stripe.events.V1RefundUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.reporting.report_type.data_available",
        com.stripe.events.V1ReportingReportTypeDataAvailableEventNotification.class);
    eventClassLookup.put(
        "v1.reserve.hold.release_schedule_changed",
        com.stripe.events.V1ReserveHoldReleaseScheduleChangedEventNotification.class);
    eventClassLookup.put(
        "v1.reserve.plan.percent_changed",
        com.stripe.events.V1ReservePlanPercentChangedEventNotification.class);
    eventClassLookup.put(
        "v1.review.approved", com.stripe.events.V1ReviewApprovedEventNotification.class);
    eventClassLookup.put(
        "v1.review.closed", com.stripe.events.V1ReviewClosedEventNotification.class);
    eventClassLookup.put(
        "v1.review.opened", com.stripe.events.V1ReviewOpenedEventNotification.class);
    eventClassLookup.put(
        "v1.setup_intent.canceled", com.stripe.events.V1SetupIntentCanceledEventNotification.class);
    eventClassLookup.put(
        "v1.setup_intent.created", com.stripe.events.V1SetupIntentCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.setup_intent.processing",
        com.stripe.events.V1SetupIntentProcessingEventNotification.class);
    eventClassLookup.put(
        "v1.setup_intent.requires_action",
        com.stripe.events.V1SetupIntentRequiresActionEventNotification.class);
    eventClassLookup.put(
        "v1.setup_intent.requires_confirmation",
        com.stripe.events.V1SetupIntentRequiresConfirmationEventNotification.class);
    eventClassLookup.put(
        "v1.setup_intent.requires_payment_method",
        com.stripe.events.V1SetupIntentRequiresPaymentMethodEventNotification.class);
    eventClassLookup.put(
        "v1.setup_intent.setup_failed",
        com.stripe.events.V1SetupIntentSetupFailedEventNotification.class);
    eventClassLookup.put(
        "v1.setup_intent.succeeded",
        com.stripe.events.V1SetupIntentSucceededEventNotification.class);
    eventClassLookup.put(
        "v1.sigma.scheduled_query_run.created",
        com.stripe.events.V1SigmaScheduledQueryRunCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.source.canceled", com.stripe.events.V1SourceCanceledEventNotification.class);
    eventClassLookup.put(
        "v1.source.chargeable", com.stripe.events.V1SourceChargeableEventNotification.class);
    eventClassLookup.put(
        "v1.source.consumed", com.stripe.events.V1SourceConsumedEventNotification.class);
    eventClassLookup.put(
        "v1.source.failed", com.stripe.events.V1SourceFailedEventNotification.class);
    eventClassLookup.put(
        "v1.source.mandate_notification.pending",
        com.stripe.events.V1SourceMandateNotificationPendingEventNotification.class);
    eventClassLookup.put(
        "v1.source.mandate_notification.submitted",
        com.stripe.events.V1SourceMandateNotificationSubmittedEventNotification.class);
    eventClassLookup.put(
        "v1.source.mandate_revoked",
        com.stripe.events.V1SourceMandateRevokedEventNotification.class);
    eventClassLookup.put(
        "v1.source.pending", com.stripe.events.V1SourcePendingEventNotification.class);
    eventClassLookup.put(
        "v1.source.refund_attributes_required",
        com.stripe.events.V1SourceRefundAttributesRequiredEventNotification.class);
    eventClassLookup.put(
        "v1.source.transaction.failed",
        com.stripe.events.V1SourceTransactionFailedEventNotification.class);
    eventClassLookup.put(
        "v1.source.transaction.pending",
        com.stripe.events.V1SourceTransactionPendingEventNotification.class);
    eventClassLookup.put(
        "v1.source.transaction.succeeded",
        com.stripe.events.V1SourceTransactionSucceededEventNotification.class);
    eventClassLookup.put(
        "v1.subscription_schedule.aborted",
        com.stripe.events.V1SubscriptionScheduleAbortedEventNotification.class);
    eventClassLookup.put(
        "v1.subscription_schedule.canceled",
        com.stripe.events.V1SubscriptionScheduleCanceledEventNotification.class);
    eventClassLookup.put(
        "v1.subscription_schedule.completed",
        com.stripe.events.V1SubscriptionScheduleCompletedEventNotification.class);
    eventClassLookup.put(
        "v1.subscription_schedule.created",
        com.stripe.events.V1SubscriptionScheduleCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.subscription_schedule.expiring",
        com.stripe.events.V1SubscriptionScheduleExpiringEventNotification.class);
    eventClassLookup.put(
        "v1.subscription_schedule.phase_added",
        com.stripe.events.V1SubscriptionSchedulePhaseAddedEventNotification.class);
    eventClassLookup.put(
        "v1.subscription_schedule.phase_default_tax_rates_changed",
        com.stripe.events.V1SubscriptionSchedulePhaseDefaultTaxRatesChangedEventNotification.class);
    eventClassLookup.put(
        "v1.subscription_schedule.phase_end_date_changed",
        com.stripe.events.V1SubscriptionSchedulePhaseEndDateChangedEventNotification.class);
    eventClassLookup.put(
        "v1.subscription_schedule.phase_removed",
        com.stripe.events.V1SubscriptionSchedulePhaseRemovedEventNotification.class);
    eventClassLookup.put(
        "v1.subscription_schedule.phase_started",
        com.stripe.events.V1SubscriptionSchedulePhaseStartedEventNotification.class);
    eventClassLookup.put(
        "v1.subscription_schedule.phase_trial_end_changed",
        com.stripe.events.V1SubscriptionSchedulePhaseTrialEndChangedEventNotification.class);
    eventClassLookup.put(
        "v1.subscription_schedule.released",
        com.stripe.events.V1SubscriptionScheduleReleasedEventNotification.class);
    eventClassLookup.put(
        "v1.subscription_schedule.updated",
        com.stripe.events.V1SubscriptionScheduleUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.tax.settings.active", com.stripe.events.V1TaxSettingsActiveEventNotification.class);
    eventClassLookup.put(
        "v1.tax.settings.pending", com.stripe.events.V1TaxSettingsPendingEventNotification.class);
    eventClassLookup.put(
        "v1.tax.settings.updated", com.stripe.events.V1TaxSettingsUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.tax_rate.activated", com.stripe.events.V1TaxRateActivatedEventNotification.class);
    eventClassLookup.put(
        "v1.tax_rate.created", com.stripe.events.V1TaxRateCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.tax_rate.deactivated", com.stripe.events.V1TaxRateDeactivatedEventNotification.class);
    eventClassLookup.put(
        "v1.tax_rate.updated", com.stripe.events.V1TaxRateUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.terminal.reader.action_failed",
        com.stripe.events.V1TerminalReaderActionFailedEventNotification.class);
    eventClassLookup.put(
        "v1.terminal.reader.action_succeeded",
        com.stripe.events.V1TerminalReaderActionSucceededEventNotification.class);
    eventClassLookup.put(
        "v1.terminal.reader.action_updated",
        com.stripe.events.V1TerminalReaderActionUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.test_helpers.test_clock.advancing",
        com.stripe.events.V1TestHelpersTestClockAdvancingEventNotification.class);
    eventClassLookup.put(
        "v1.test_helpers.test_clock.created",
        com.stripe.events.V1TestHelpersTestClockCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.test_helpers.test_clock.deleted",
        com.stripe.events.V1TestHelpersTestClockDeletedEventNotification.class);
    eventClassLookup.put(
        "v1.test_helpers.test_clock.internal_failure",
        com.stripe.events.V1TestHelpersTestClockInternalFailureEventNotification.class);
    eventClassLookup.put(
        "v1.test_helpers.test_clock.ready",
        com.stripe.events.V1TestHelpersTestClockReadyEventNotification.class);
    eventClassLookup.put(
        "v1.topup.canceled", com.stripe.events.V1TopupCanceledEventNotification.class);
    eventClassLookup.put(
        "v1.topup.created", com.stripe.events.V1TopupCreatedEventNotification.class);
    eventClassLookup.put("v1.topup.failed", com.stripe.events.V1TopupFailedEventNotification.class);
    eventClassLookup.put(
        "v1.topup.reversed", com.stripe.events.V1TopupReversedEventNotification.class);
    eventClassLookup.put(
        "v1.topup.succeeded", com.stripe.events.V1TopupSucceededEventNotification.class);
    eventClassLookup.put(
        "v1.transfer.created", com.stripe.events.V1TransferCreatedEventNotification.class);
    eventClassLookup.put(
        "v1.transfer.reversed", com.stripe.events.V1TransferReversedEventNotification.class);
    eventClassLookup.put(
        "v1.transfer.updated", com.stripe.events.V1TransferUpdatedEventNotification.class);
    eventClassLookup.put(
        "v1.treasury.received_debit.failed",
        com.stripe.events.V1TreasuryReceivedDebitFailedEventNotification.class);
    eventClassLookup.put(
        "v1.treasury.received_debit.succeeded",
        com.stripe.events.V1TreasuryReceivedDebitSucceededEventNotification.class);
    eventClassLookup.put(
        "v2.commerce.product_catalog.imports.failed",
        com.stripe.events.V2CommerceProductCatalogImportsFailedEventNotification.class);
    eventClassLookup.put(
        "v2.commerce.product_catalog.imports.processing",
        com.stripe.events.V2CommerceProductCatalogImportsProcessingEventNotification.class);
    eventClassLookup.put(
        "v2.commerce.product_catalog.imports.succeeded",
        com.stripe.events.V2CommerceProductCatalogImportsSucceededEventNotification.class);
    eventClassLookup.put(
        "v2.commerce.product_catalog.imports.succeeded_with_errors",
        com.stripe.events.V2CommerceProductCatalogImportsSucceededWithErrorsEventNotification
            .class);
    eventClassLookup.put(
        "v2.core.account.closed", com.stripe.events.V2CoreAccountClosedEventNotification.class);
    eventClassLookup.put(
        "v2.core.account.connected",
        com.stripe.events.V2CoreAccountConnectedEventNotification.class);
    eventClassLookup.put(
        "v2.core.account.created", com.stripe.events.V2CoreAccountCreatedEventNotification.class);
    eventClassLookup.put(
        "v2.core.account.disconnected",
        com.stripe.events.V2CoreAccountDisconnectedEventNotification.class);
    eventClassLookup.put(
        "v2.core.account.updated", com.stripe.events.V2CoreAccountUpdatedEventNotification.class);
    eventClassLookup.put(
        "v2.core.account[configuration.customer].capability_status_updated",
        com.stripe.events
            .V2CoreAccountIncludingConfigurationCustomerCapabilityStatusUpdatedEventNotification
            .class);
    eventClassLookup.put(
        "v2.core.account[configuration.customer].updated",
        com.stripe.events.V2CoreAccountIncludingConfigurationCustomerUpdatedEventNotification
            .class);
    eventClassLookup.put(
        "v2.core.account[configuration.merchant].capability_status_updated",
        com.stripe.events
            .V2CoreAccountIncludingConfigurationMerchantCapabilityStatusUpdatedEventNotification
            .class);
    eventClassLookup.put(
        "v2.core.account[configuration.merchant].updated",
        com.stripe.events.V2CoreAccountIncludingConfigurationMerchantUpdatedEventNotification
            .class);
    eventClassLookup.put(
        "v2.core.account[configuration.recipient].capability_status_updated",
        com.stripe.events
            .V2CoreAccountIncludingConfigurationRecipientCapabilityStatusUpdatedEventNotification
            .class);
    eventClassLookup.put(
        "v2.core.account[configuration.recipient].updated",
        com.stripe.events.V2CoreAccountIncludingConfigurationRecipientUpdatedEventNotification
            .class);
    eventClassLookup.put(
        "v2.core.account[defaults].updated",
        com.stripe.events.V2CoreAccountIncludingDefaultsUpdatedEventNotification.class);
    eventClassLookup.put(
        "v2.core.account[future_requirements].updated",
        com.stripe.events.V2CoreAccountIncludingFutureRequirementsUpdatedEventNotification.class);
    eventClassLookup.put(
        "v2.core.account[identity].updated",
        com.stripe.events.V2CoreAccountIncludingIdentityUpdatedEventNotification.class);
    eventClassLookup.put(
        "v2.core.account[requirements].updated",
        com.stripe.events.V2CoreAccountIncludingRequirementsUpdatedEventNotification.class);
    eventClassLookup.put(
        "v2.core.account_link.returned",
        com.stripe.events.V2CoreAccountLinkReturnedEventNotification.class);
    eventClassLookup.put(
        "v2.core.account_person.created",
        com.stripe.events.V2CoreAccountPersonCreatedEventNotification.class);
    eventClassLookup.put(
        "v2.core.account_person.deleted",
        com.stripe.events.V2CoreAccountPersonDeletedEventNotification.class);
    eventClassLookup.put(
        "v2.core.account_person.updated",
        com.stripe.events.V2CoreAccountPersonUpdatedEventNotification.class);
    eventClassLookup.put(
        "v2.core.claimable_sandbox.claimed",
        com.stripe.events.V2CoreClaimableSandboxClaimedEventNotification.class);
    eventClassLookup.put(
        "v2.core.claimable_sandbox.created",
        com.stripe.events.V2CoreClaimableSandboxCreatedEventNotification.class);
    eventClassLookup.put(
        "v2.core.claimable_sandbox.expired",
        com.stripe.events.V2CoreClaimableSandboxExpiredEventNotification.class);
    eventClassLookup.put(
        "v2.core.claimable_sandbox.expiring",
        com.stripe.events.V2CoreClaimableSandboxExpiringEventNotification.class);
    eventClassLookup.put(
        "v2.core.claimable_sandbox.updated",
        com.stripe.events.V2CoreClaimableSandboxUpdatedEventNotification.class);
    eventClassLookup.put(
        "v2.core.event_destination.ping",
        com.stripe.events.V2CoreEventDestinationPingEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.adjustment.created",
        com.stripe.events.V2MoneyManagementAdjustmentCreatedEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.financial_account.created",
        com.stripe.events.V2MoneyManagementFinancialAccountCreatedEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.financial_account.updated",
        com.stripe.events.V2MoneyManagementFinancialAccountUpdatedEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.financial_address.activated",
        com.stripe.events.V2MoneyManagementFinancialAddressActivatedEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.financial_address.failed",
        com.stripe.events.V2MoneyManagementFinancialAddressFailedEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.inbound_transfer.available",
        com.stripe.events.V2MoneyManagementInboundTransferAvailableEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.inbound_transfer.bank_debit_failed",
        com.stripe.events.V2MoneyManagementInboundTransferBankDebitFailedEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.inbound_transfer.bank_debit_processing",
        com.stripe.events.V2MoneyManagementInboundTransferBankDebitProcessingEventNotification
            .class);
    eventClassLookup.put(
        "v2.money_management.inbound_transfer.bank_debit_queued",
        com.stripe.events.V2MoneyManagementInboundTransferBankDebitQueuedEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.inbound_transfer.bank_debit_returned",
        com.stripe.events.V2MoneyManagementInboundTransferBankDebitReturnedEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.inbound_transfer.bank_debit_succeeded",
        com.stripe.events.V2MoneyManagementInboundTransferBankDebitSucceededEventNotification
            .class);
    eventClassLookup.put(
        "v2.money_management.outbound_payment.canceled",
        com.stripe.events.V2MoneyManagementOutboundPaymentCanceledEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.outbound_payment.created",
        com.stripe.events.V2MoneyManagementOutboundPaymentCreatedEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.outbound_payment.failed",
        com.stripe.events.V2MoneyManagementOutboundPaymentFailedEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.outbound_payment.posted",
        com.stripe.events.V2MoneyManagementOutboundPaymentPostedEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.outbound_payment.returned",
        com.stripe.events.V2MoneyManagementOutboundPaymentReturnedEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.outbound_payment.under_review",
        com.stripe.events.V2MoneyManagementOutboundPaymentUnderReviewEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.outbound_payment.updated",
        com.stripe.events.V2MoneyManagementOutboundPaymentUpdatedEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.payout_intent.canceled",
        com.stripe.events.V2MoneyManagementPayoutIntentCanceledEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.payout_intent.created",
        com.stripe.events.V2MoneyManagementPayoutIntentCreatedEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.payout_intent.pending",
        com.stripe.events.V2MoneyManagementPayoutIntentPendingEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.payout_intent.posted",
        com.stripe.events.V2MoneyManagementPayoutIntentPostedEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.payout_intent.processing",
        com.stripe.events.V2MoneyManagementPayoutIntentProcessingEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.payout_intent.requires_action",
        com.stripe.events.V2MoneyManagementPayoutIntentRequiresActionEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.payout_intent.updated",
        com.stripe.events.V2MoneyManagementPayoutIntentUpdatedEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.payout_method.created",
        com.stripe.events.V2MoneyManagementPayoutMethodCreatedEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.payout_method.updated",
        com.stripe.events.V2MoneyManagementPayoutMethodUpdatedEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.received_credit.available",
        com.stripe.events.V2MoneyManagementReceivedCreditAvailableEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.received_credit.failed",
        com.stripe.events.V2MoneyManagementReceivedCreditFailedEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.received_credit.returned",
        com.stripe.events.V2MoneyManagementReceivedCreditReturnedEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.received_credit.succeeded",
        com.stripe.events.V2MoneyManagementReceivedCreditSucceededEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.recipient_verification.created",
        com.stripe.events.V2MoneyManagementRecipientVerificationCreatedEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.recipient_verification.updated",
        com.stripe.events.V2MoneyManagementRecipientVerificationUpdatedEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.transaction.created",
        com.stripe.events.V2MoneyManagementTransactionCreatedEventNotification.class);
    eventClassLookup.put(
        "v2.money_management.transaction.updated",
        com.stripe.events.V2MoneyManagementTransactionUpdatedEventNotification.class);
    eventClassLookup.put(
        "v2.signals.account_evaluation.complete",
        com.stripe.events.V2SignalsAccountEvaluationCompleteEventNotification.class);
    eventClassLookup.put(
        "v2.signals.account_signal.fraudulent_merchant_ready",
        com.stripe.events.V2SignalsAccountSignalFraudulentMerchantReadyEventNotification.class);
    eventClassLookup.put(
        "v2.signals.account_signal.fraudulent_website_ready",
        com.stripe.events.V2SignalsAccountSignalFraudulentWebsiteReadyEventNotification.class);
  }
}
