package com.stripe;

// event-notification-class-imports: The beginning of the section generated from our OpenAPI spec
// - hack because we can't format java files whose imports aren't a single contiguous block
// - so _any_ imports in this file have to come from codegen
// - as do these comments, explaining the whole thing
import com.stripe.events.V1AccountApplicationAuthorizedEventNotification;
import com.stripe.events.V1AccountApplicationDeauthorizedEventNotification;
import com.stripe.events.V1AccountBusinessTypeChangedEventNotification;
import com.stripe.events.V1AccountDetailsSubmittedEventNotification;
import com.stripe.events.V1AccountExternalAccountCreatedEventNotification;
import com.stripe.events.V1AccountExternalAccountDefaultForCurrencyChangedEventNotification;
import com.stripe.events.V1AccountExternalAccountDeletedEventNotification;
import com.stripe.events.V1AccountExternalAccountErroredEventNotification;
import com.stripe.events.V1AccountExternalAccountPayoutMethodAddedEventNotification;
import com.stripe.events.V1AccountExternalAccountPayoutMethodRemovedEventNotification;
import com.stripe.events.V1AccountExternalAccountTokenizedAccountNumberDeactivatedEventNotification;
import com.stripe.events.V1AccountExternalAccountUpdatedEventNotification;
import com.stripe.events.V1AccountExternalAccountVerificationFailedEventNotification;
import com.stripe.events.V1AccountRequirementsChangedEventNotification;
import com.stripe.events.V1AccountTosAcceptanceChangedEventNotification;
import com.stripe.events.V1AccountUpdatedEventNotification;
import com.stripe.events.V1ApplicationFeeCreatedEventNotification;
import com.stripe.events.V1ApplicationFeeRefundUpdatedEventNotification;
import com.stripe.events.V1ApplicationFeeRefundedEventNotification;
import com.stripe.events.V1AppsInstallCreatedEventNotification;
import com.stripe.events.V1AppsInstallDeletedEventNotification;
import com.stripe.events.V1AppsInstallUpdatedEventNotification;
import com.stripe.events.V1BalanceAvailableEventNotification;
import com.stripe.events.V1BalanceSettingsUpdatedEventNotification;
import com.stripe.events.V1BillingAlertTriggeredEventNotification;
import com.stripe.events.V1BillingCreditBalanceTransactionCreatedEventNotification;
import com.stripe.events.V1BillingCreditGrantCreatedEventNotification;
import com.stripe.events.V1BillingCreditGrantExpiresAtChangedEventNotification;
import com.stripe.events.V1BillingCreditGrantUpdatedEventNotification;
import com.stripe.events.V1BillingCreditGrantVoidedEventNotification;
import com.stripe.events.V1BillingMeterCreatedEventNotification;
import com.stripe.events.V1BillingMeterDeactivatedEventNotification;
import com.stripe.events.V1BillingMeterErrorReportTriggeredEventNotification;
import com.stripe.events.V1BillingMeterNoMeterFoundEventNotification;
import com.stripe.events.V1BillingMeterReactivatedEventNotification;
import com.stripe.events.V1BillingMeterUpdatedEventNotification;
import com.stripe.events.V1BillingPortalConfigurationCreatedEventNotification;
import com.stripe.events.V1BillingPortalConfigurationDeactivatedEventNotification;
import com.stripe.events.V1BillingPortalConfigurationFeaturesChangedEventNotification;
import com.stripe.events.V1BillingPortalConfigurationReactivatedEventNotification;
import com.stripe.events.V1BillingPortalConfigurationUpdatedEventNotification;
import com.stripe.events.V1BillingPortalSessionCreatedEventNotification;
import com.stripe.events.V1CapabilityActiveEventNotification;
import com.stripe.events.V1CapabilityInactiveEventNotification;
import com.stripe.events.V1CapabilityRequirementsChangedEventNotification;
import com.stripe.events.V1CapabilityUnrequestedEventNotification;
import com.stripe.events.V1CapabilityUpdatedEventNotification;
import com.stripe.events.V1CashBalanceFundsAvailableEventNotification;
import com.stripe.events.V1ChargeBalanceTransactionCreatedEventNotification;
import com.stripe.events.V1ChargeCapturedEventNotification;
import com.stripe.events.V1ChargeDisputeAppealNeedsResponseEventNotification;
import com.stripe.events.V1ChargeDisputeAppealUnderReviewEventNotification;
import com.stripe.events.V1ChargeDisputeClosedEventNotification;
import com.stripe.events.V1ChargeDisputeCreatedEventNotification;
import com.stripe.events.V1ChargeDisputeEnhancedEligibilityChangedEventNotification;
import com.stripe.events.V1ChargeDisputeEvidenceDueByChangedEventNotification;
import com.stripe.events.V1ChargeDisputeFundsReinstatedEventNotification;
import com.stripe.events.V1ChargeDisputeFundsWithdrawnEventNotification;
import com.stripe.events.V1ChargeDisputeLostEventNotification;
import com.stripe.events.V1ChargeDisputeNeedsResponseEventNotification;
import com.stripe.events.V1ChargeDisputePreventedEventNotification;
import com.stripe.events.V1ChargeDisputeSmartDisputesAvailableEventNotification;
import com.stripe.events.V1ChargeDisputeSmartDisputesRequiresEvidenceEventNotification;
import com.stripe.events.V1ChargeDisputeSmartDisputesUnavailableEventNotification;
import com.stripe.events.V1ChargeDisputeUnderReviewEventNotification;
import com.stripe.events.V1ChargeDisputeUpdatedEventNotification;
import com.stripe.events.V1ChargeDisputeWarningClosedEventNotification;
import com.stripe.events.V1ChargeDisputeWarningNeedsResponseEventNotification;
import com.stripe.events.V1ChargeDisputeWarningUnderReviewEventNotification;
import com.stripe.events.V1ChargeDisputeWonEventNotification;
import com.stripe.events.V1ChargeDisputedEventNotification;
import com.stripe.events.V1ChargeExpiredEventNotification;
import com.stripe.events.V1ChargeFailedEventNotification;
import com.stripe.events.V1ChargeFraudDetailsUpdatedEventNotification;
import com.stripe.events.V1ChargePendingEventNotification;
import com.stripe.events.V1ChargeReauthorizationFailedEventNotification;
import com.stripe.events.V1ChargeReauthorizationSucceededEventNotification;
import com.stripe.events.V1ChargeRefundUpdatedEventNotification;
import com.stripe.events.V1ChargeRefundedEventNotification;
import com.stripe.events.V1ChargeSucceededEventNotification;
import com.stripe.events.V1ChargeUpdatedEventNotification;
import com.stripe.events.V1CheckoutSessionAsyncPaymentFailedEventNotification;
import com.stripe.events.V1CheckoutSessionAsyncPaymentSucceededEventNotification;
import com.stripe.events.V1CheckoutSessionCompletedEventNotification;
import com.stripe.events.V1CheckoutSessionCreatedEventNotification;
import com.stripe.events.V1CheckoutSessionExpiredEventNotification;
import com.stripe.events.V1ClimateOrderCanceledEventNotification;
import com.stripe.events.V1ClimateOrderCreatedEventNotification;
import com.stripe.events.V1ClimateOrderDelayedEventNotification;
import com.stripe.events.V1ClimateOrderDeliveredEventNotification;
import com.stripe.events.V1ClimateOrderProductSubstitutedEventNotification;
import com.stripe.events.V1ClimateProductCreatedEventNotification;
import com.stripe.events.V1ClimateProductPricingUpdatedEventNotification;
import com.stripe.events.V1CouponCreatedEventNotification;
import com.stripe.events.V1CouponDeletedEventNotification;
import com.stripe.events.V1CouponUpdatedEventNotification;
import com.stripe.events.V1CreditNoteCreatedEventNotification;
import com.stripe.events.V1CreditNoteUpdatedEventNotification;
import com.stripe.events.V1CreditNoteVoidedEventNotification;
import com.stripe.events.V1CustomerAddressChangedEventNotification;
import com.stripe.events.V1CustomerCashBalanceTransactionCreatedEventNotification;
import com.stripe.events.V1CustomerCreatedEventNotification;
import com.stripe.events.V1CustomerDefaultSourceChangedEventNotification;
import com.stripe.events.V1CustomerDeletedEventNotification;
import com.stripe.events.V1CustomerDelinquentEventNotification;
import com.stripe.events.V1CustomerDiscountCreatedEventNotification;
import com.stripe.events.V1CustomerDiscountDeletedEventNotification;
import com.stripe.events.V1CustomerDiscountSourceChangedEventNotification;
import com.stripe.events.V1CustomerDiscountUpdatedEventNotification;
import com.stripe.events.V1CustomerInvoiceSettingsChangedEventNotification;
import com.stripe.events.V1CustomerNoLongerDelinquentEventNotification;
import com.stripe.events.V1CustomerNoLongerTaxExemptEventNotification;
import com.stripe.events.V1CustomerSourceErroredEventNotification;
import com.stripe.events.V1CustomerSourceExpirationChangedEventNotification;
import com.stripe.events.V1CustomerSourceTokenizedAccountNumberDeactivatedEventNotification;
import com.stripe.events.V1CustomerSourceValidatedEventNotification;
import com.stripe.events.V1CustomerSourceVerificationFailedEventNotification;
import com.stripe.events.V1CustomerSourceVerifiedEventNotification;
import com.stripe.events.V1CustomerSubscriptionActiveEventNotification;
import com.stripe.events.V1CustomerSubscriptionCancelAtChangedEventNotification;
import com.stripe.events.V1CustomerSubscriptionCreatedEventNotification;
import com.stripe.events.V1CustomerSubscriptionDefaultPaymentMethodChangedEventNotification;
import com.stripe.events.V1CustomerSubscriptionDeletedEventNotification;
import com.stripe.events.V1CustomerSubscriptionIncompleteEventNotification;
import com.stripe.events.V1CustomerSubscriptionIncompleteExpiredEventNotification;
import com.stripe.events.V1CustomerSubscriptionItemAddedEventNotification;
import com.stripe.events.V1CustomerSubscriptionItemPriceChangedEventNotification;
import com.stripe.events.V1CustomerSubscriptionItemQuantityChangedEventNotification;
import com.stripe.events.V1CustomerSubscriptionItemRemovedEventNotification;
import com.stripe.events.V1CustomerSubscriptionItemTaxRatesChangedEventNotification;
import com.stripe.events.V1CustomerSubscriptionPastDueEventNotification;
import com.stripe.events.V1CustomerSubscriptionPausedEventNotification;
import com.stripe.events.V1CustomerSubscriptionPendingUpdateAppliedEventNotification;
import com.stripe.events.V1CustomerSubscriptionPendingUpdateExpiredEventNotification;
import com.stripe.events.V1CustomerSubscriptionResumedEventNotification;
import com.stripe.events.V1CustomerSubscriptionTrialEndChangedEventNotification;
import com.stripe.events.V1CustomerSubscriptionTrialWillEndEventNotification;
import com.stripe.events.V1CustomerSubscriptionTrialingEventNotification;
import com.stripe.events.V1CustomerSubscriptionUnpaidEventNotification;
import com.stripe.events.V1CustomerSubscriptionUpdatedEventNotification;
import com.stripe.events.V1CustomerTaxExemptEventNotification;
import com.stripe.events.V1CustomerTaxExemptReverseEventNotification;
import com.stripe.events.V1CustomerTaxIdCreatedEventNotification;
import com.stripe.events.V1CustomerTaxIdDeletedEventNotification;
import com.stripe.events.V1CustomerTaxIdUnavailableEventNotification;
import com.stripe.events.V1CustomerTaxIdUnverifiedEventNotification;
import com.stripe.events.V1CustomerTaxIdUpdatedEventNotification;
import com.stripe.events.V1CustomerTaxIdVerifiedEventNotification;
import com.stripe.events.V1CustomerUpdatedEventNotification;
import com.stripe.events.V1EntitlementsActiveEntitlementSummaryEntitlementAddedEventNotification;
import com.stripe.events.V1EntitlementsActiveEntitlementSummaryEntitlementRemovedEventNotification;
import com.stripe.events.V1EntitlementsActiveEntitlementSummaryUpdatedEventNotification;
import com.stripe.events.V1FileCreatedEventNotification;
import com.stripe.events.V1FinancialConnectionsAccountAccountNumbersUpdatedEventNotification;
import com.stripe.events.V1FinancialConnectionsAccountBalanceRefreshFailedEventNotification;
import com.stripe.events.V1FinancialConnectionsAccountBalanceRefreshSucceededEventNotification;
import com.stripe.events.V1FinancialConnectionsAccountCreatedEventNotification;
import com.stripe.events.V1FinancialConnectionsAccountDeactivatedEventNotification;
import com.stripe.events.V1FinancialConnectionsAccountDisconnectedEventNotification;
import com.stripe.events.V1FinancialConnectionsAccountExpectedDeactivationDateUpdatedEventNotification;
import com.stripe.events.V1FinancialConnectionsAccountInferredBalancesRefreshFailedEventNotification;
import com.stripe.events.V1FinancialConnectionsAccountInferredBalancesRefreshSucceededEventNotification;
import com.stripe.events.V1FinancialConnectionsAccountOwnershipRefreshFailedEventNotification;
import com.stripe.events.V1FinancialConnectionsAccountOwnershipRefreshSucceededEventNotification;
import com.stripe.events.V1FinancialConnectionsAccountReactivatedEventNotification;
import com.stripe.events.V1FinancialConnectionsAccountRefreshedBalanceEventNotification;
import com.stripe.events.V1FinancialConnectionsAccountRefreshedOwnershipEventNotification;
import com.stripe.events.V1FinancialConnectionsAccountRefreshedTransactionsEventNotification;
import com.stripe.events.V1FinancialConnectionsAccountRiskIntelligenceRefreshFailedEventNotification;
import com.stripe.events.V1FinancialConnectionsAccountRiskIntelligenceRefreshSucceededEventNotification;
import com.stripe.events.V1FinancialConnectionsAccountSupportedPaymentMethodTypesUpdatedEventNotification;
import com.stripe.events.V1FinancialConnectionsAccountTransactionsRefreshFailedEventNotification;
import com.stripe.events.V1FinancialConnectionsAccountTransactionsRefreshSucceededEventNotification;
import com.stripe.events.V1FinancialConnectionsAccountUpcomingAccountNumberExpiryEventNotification;
import com.stripe.events.V1FinancialConnectionsAccountUpcomingDeactivationEventNotification;
import com.stripe.events.V1IdentityVerificationSessionCanceledEventNotification;
import com.stripe.events.V1IdentityVerificationSessionCreatedEventNotification;
import com.stripe.events.V1IdentityVerificationSessionProcessingEventNotification;
import com.stripe.events.V1IdentityVerificationSessionRedactedEventNotification;
import com.stripe.events.V1IdentityVerificationSessionRequiresInputEventNotification;
import com.stripe.events.V1IdentityVerificationSessionVerifiedEventNotification;
import com.stripe.events.V1InvoiceCreatedEventNotification;
import com.stripe.events.V1InvoiceDeletedEventNotification;
import com.stripe.events.V1InvoiceDiscountAddedEventNotification;
import com.stripe.events.V1InvoiceDiscountRemovedEventNotification;
import com.stripe.events.V1InvoiceFinalizationFailedEventNotification;
import com.stripe.events.V1InvoiceFinalizedEventNotification;
import com.stripe.events.V1InvoiceLineItemAddedEventNotification;
import com.stripe.events.V1InvoiceLineItemPricingChangedEventNotification;
import com.stripe.events.V1InvoiceLineItemQuantityChangedEventNotification;
import com.stripe.events.V1InvoiceLineItemRemovedEventNotification;
import com.stripe.events.V1InvoiceMarkedUncollectibleEventNotification;
import com.stripe.events.V1InvoiceOverdueEventNotification;
import com.stripe.events.V1InvoiceOverpaidEventNotification;
import com.stripe.events.V1InvoicePaidEventNotification;
import com.stripe.events.V1InvoicePaymentActionRequiredEventNotification;
import com.stripe.events.V1InvoicePaymentAttemptRequiredEventNotification;
import com.stripe.events.V1InvoicePaymentCanceledEventNotification;
import com.stripe.events.V1InvoicePaymentFailedEventNotification;
import com.stripe.events.V1InvoicePaymentOpenEventNotification;
import com.stripe.events.V1InvoicePaymentPaidEventNotification;
import com.stripe.events.V1InvoicePaymentSucceededEventNotification;
import com.stripe.events.V1InvoiceSentEventNotification;
import com.stripe.events.V1InvoiceUpcomingEventNotification;
import com.stripe.events.V1InvoiceUpdatedEventNotification;
import com.stripe.events.V1InvoiceVoidedEventNotification;
import com.stripe.events.V1InvoiceWillBeDueEventNotification;
import com.stripe.events.V1InvoiceitemAmountChangedEventNotification;
import com.stripe.events.V1InvoiceitemCreatedEventNotification;
import com.stripe.events.V1InvoiceitemDeletedEventNotification;
import com.stripe.events.V1InvoiceitemDiscountAddedEventNotification;
import com.stripe.events.V1InvoiceitemDiscountRemovedEventNotification;
import com.stripe.events.V1IssuingAuthorizationClosedEventNotification;
import com.stripe.events.V1IssuingAuthorizationCreatedEventNotification;
import com.stripe.events.V1IssuingAuthorizationExpiredEventNotification;
import com.stripe.events.V1IssuingAuthorizationReversedEventNotification;
import com.stripe.events.V1IssuingAuthorizationUpdatedEventNotification;
import com.stripe.events.V1IssuingCardActivatedEventNotification;
import com.stripe.events.V1IssuingCardCanceledEventNotification;
import com.stripe.events.V1IssuingCardCardDeliveredEventNotification;
import com.stripe.events.V1IssuingCardCardDeliveryFailedEventNotification;
import com.stripe.events.V1IssuingCardCardReturnedEventNotification;
import com.stripe.events.V1IssuingCardCardShippedEventNotification;
import com.stripe.events.V1IssuingCardCreatedEventNotification;
import com.stripe.events.V1IssuingCardDeactivatedEventNotification;
import com.stripe.events.V1IssuingCardOfflinePinActiveEventNotification;
import com.stripe.events.V1IssuingCardOfflinePinBlockedEventNotification;
import com.stripe.events.V1IssuingCardOfflinePinUpdatingEventNotification;
import com.stripe.events.V1IssuingCardOnlinePinActiveEventNotification;
import com.stripe.events.V1IssuingCardOnlinePinBlockedEventNotification;
import com.stripe.events.V1IssuingCardReplacedEventNotification;
import com.stripe.events.V1IssuingCardUpdatedEventNotification;
import com.stripe.events.V1IssuingCardholderActivatedEventNotification;
import com.stripe.events.V1IssuingCardholderBillingAddressChangedEventNotification;
import com.stripe.events.V1IssuingCardholderBlockedEventNotification;
import com.stripe.events.V1IssuingCardholderCreatedEventNotification;
import com.stripe.events.V1IssuingCardholderDeactivatedEventNotification;
import com.stripe.events.V1IssuingCardholderRequirementsChangedEventNotification;
import com.stripe.events.V1IssuingCardholderSpendingControlsChangedEventNotification;
import com.stripe.events.V1IssuingCardholderUpdatedEventNotification;
import com.stripe.events.V1IssuingDisputeClosedEventNotification;
import com.stripe.events.V1IssuingDisputeCreatedEventNotification;
import com.stripe.events.V1IssuingDisputeExpiredEventNotification;
import com.stripe.events.V1IssuingDisputeFundsReinstatedEventNotification;
import com.stripe.events.V1IssuingDisputeFundsRescindedEventNotification;
import com.stripe.events.V1IssuingDisputeLostEventNotification;
import com.stripe.events.V1IssuingDisputeSubmittedEventNotification;
import com.stripe.events.V1IssuingDisputeUpdatedEventNotification;
import com.stripe.events.V1IssuingDisputeWonEventNotification;
import com.stripe.events.V1IssuingPersonalizationDesignActivatedEventNotification;
import com.stripe.events.V1IssuingPersonalizationDesignCreatedEventNotification;
import com.stripe.events.V1IssuingPersonalizationDesignDeactivatedEventNotification;
import com.stripe.events.V1IssuingPersonalizationDesignRejectedEventNotification;
import com.stripe.events.V1IssuingPersonalizationDesignUpdatedEventNotification;
import com.stripe.events.V1IssuingTokenActivatedEventNotification;
import com.stripe.events.V1IssuingTokenCreatedEventNotification;
import com.stripe.events.V1IssuingTokenDeletedEventNotification;
import com.stripe.events.V1IssuingTokenMigratedEventNotification;
import com.stripe.events.V1IssuingTokenSuspendedEventNotification;
import com.stripe.events.V1IssuingTokenUpdatedEventNotification;
import com.stripe.events.V1IssuingTransactionCreatedEventNotification;
import com.stripe.events.V1IssuingTransactionDisputeLinkedEventNotification;
import com.stripe.events.V1IssuingTransactionPurchaseDetailsReceiptUpdatedEventNotification;
import com.stripe.events.V1IssuingTransactionUpdatedEventNotification;
import com.stripe.events.V1MandateActiveEventNotification;
import com.stripe.events.V1MandateInactiveEventNotification;
import com.stripe.events.V1MandatePendingEventNotification;
import com.stripe.events.V1MandateUpdatedEventNotification;
import com.stripe.events.V1PaymentAttemptRecordEntryAnomalousGuaranteedEventNotification;
import com.stripe.events.V1PaymentAttemptRecordEntryAuthenticatedEventNotification;
import com.stripe.events.V1PaymentAttemptRecordEntryAuthorizedEventNotification;
import com.stripe.events.V1PaymentAttemptRecordEntryCanceledEventNotification;
import com.stripe.events.V1PaymentAttemptRecordEntryCaptureInitiatedEventNotification;
import com.stripe.events.V1PaymentAttemptRecordEntryCaptureSettledEventNotification;
import com.stripe.events.V1PaymentAttemptRecordEntryFailedEventNotification;
import com.stripe.events.V1PaymentAttemptRecordEntryGuaranteedEventNotification;
import com.stripe.events.V1PaymentAttemptRecordEntryInitiatedEventNotification;
import com.stripe.events.V1PaymentAttemptRecordEntryRefundFailedEventNotification;
import com.stripe.events.V1PaymentAttemptRecordEntryRefundInitiatedEventNotification;
import com.stripe.events.V1PaymentAttemptRecordEntryRefundedEventNotification;
import com.stripe.events.V1PaymentIntentAmountCapturableUpdatedEventNotification;
import com.stripe.events.V1PaymentIntentCanceledEventNotification;
import com.stripe.events.V1PaymentIntentCreatedEventNotification;
import com.stripe.events.V1PaymentIntentPartiallyFundedEventNotification;
import com.stripe.events.V1PaymentIntentPaymentFailedEventNotification;
import com.stripe.events.V1PaymentIntentProcessingEventNotification;
import com.stripe.events.V1PaymentIntentRequiresActionEventNotification;
import com.stripe.events.V1PaymentIntentRequiresCaptureEventNotification;
import com.stripe.events.V1PaymentIntentRequiresReauthorizationEventNotification;
import com.stripe.events.V1PaymentIntentSucceededEventNotification;
import com.stripe.events.V1PaymentLinkActivatedEventNotification;
import com.stripe.events.V1PaymentLinkCreatedEventNotification;
import com.stripe.events.V1PaymentLinkDeactivatedEventNotification;
import com.stripe.events.V1PaymentLinkUpdatedEventNotification;
import com.stripe.events.V1PaymentMethodAllowRedisplayChangedEventNotification;
import com.stripe.events.V1PaymentMethodAttachedEventNotification;
import com.stripe.events.V1PaymentMethodAutomaticallyUpdatedEventNotification;
import com.stripe.events.V1PaymentMethodCreatedEventNotification;
import com.stripe.events.V1PaymentMethodDetachedEventNotification;
import com.stripe.events.V1PaymentMethodUpdatedEventNotification;
import com.stripe.events.V1PayoutCanceledEventNotification;
import com.stripe.events.V1PayoutCreatedEventNotification;
import com.stripe.events.V1PayoutFailedEventNotification;
import com.stripe.events.V1PayoutInTransitEventNotification;
import com.stripe.events.V1PayoutPaidEventNotification;
import com.stripe.events.V1PayoutReconciliationCompletedEventNotification;
import com.stripe.events.V1PayoutUpdatedEventNotification;
import com.stripe.events.V1PersonAddressChangedEventNotification;
import com.stripe.events.V1PersonCreatedEventNotification;
import com.stripe.events.V1PersonDeletedEventNotification;
import com.stripe.events.V1PersonIdNumberChangedEventNotification;
import com.stripe.events.V1PersonRelationshipChangedEventNotification;
import com.stripe.events.V1PersonRequirementsChangedEventNotification;
import com.stripe.events.V1PersonUpdatedEventNotification;
import com.stripe.events.V1PlanCreatedEventNotification;
import com.stripe.events.V1PlanDeletedEventNotification;
import com.stripe.events.V1PlanUpdatedEventNotification;
import com.stripe.events.V1PriceActivatedEventNotification;
import com.stripe.events.V1PriceCreatedEventNotification;
import com.stripe.events.V1PriceDeactivatedEventNotification;
import com.stripe.events.V1PriceDeletedEventNotification;
import com.stripe.events.V1PriceLookupKeyChangedEventNotification;
import com.stripe.events.V1PriceTaxBehaviorChangedEventNotification;
import com.stripe.events.V1PriceUpdatedEventNotification;
import com.stripe.events.V1ProductActivatedEventNotification;
import com.stripe.events.V1ProductCreatedEventNotification;
import com.stripe.events.V1ProductDeactivatedEventNotification;
import com.stripe.events.V1ProductDefaultPriceChangedEventNotification;
import com.stripe.events.V1ProductDeletedEventNotification;
import com.stripe.events.V1ProductTaxCodeChangedEventNotification;
import com.stripe.events.V1ProductUpdatedEventNotification;
import com.stripe.events.V1PromotionCodeCreatedEventNotification;
import com.stripe.events.V1PromotionCodeFullyRedeemedEventNotification;
import com.stripe.events.V1PromotionCodeUpdatedEventNotification;
import com.stripe.events.V1QuoteAcceptedEventNotification;
import com.stripe.events.V1QuoteCanceledEventNotification;
import com.stripe.events.V1QuoteCreatedEventNotification;
import com.stripe.events.V1QuoteFinalizedEventNotification;
import com.stripe.events.V1RadarEarlyFraudWarningActionableChangedEventNotification;
import com.stripe.events.V1RadarEarlyFraudWarningCreatedEventNotification;
import com.stripe.events.V1RadarEarlyFraudWarningUpdatedEventNotification;
import com.stripe.events.V1RefundCanceledEventNotification;
import com.stripe.events.V1RefundCreatedEventNotification;
import com.stripe.events.V1RefundFailedEventNotification;
import com.stripe.events.V1RefundPendingEventNotification;
import com.stripe.events.V1RefundRequiresActionEventNotification;
import com.stripe.events.V1RefundSucceededEventNotification;
import com.stripe.events.V1RefundUpdatedEventNotification;
import com.stripe.events.V1ReportingReportTypeDataAvailableEventNotification;
import com.stripe.events.V1ReserveHoldReleaseScheduleChangedEventNotification;
import com.stripe.events.V1ReservePlanPercentChangedEventNotification;
import com.stripe.events.V1ReviewApprovedEventNotification;
import com.stripe.events.V1ReviewClosedEventNotification;
import com.stripe.events.V1ReviewOpenedEventNotification;
import com.stripe.events.V1SetupIntentCanceledEventNotification;
import com.stripe.events.V1SetupIntentCreatedEventNotification;
import com.stripe.events.V1SetupIntentProcessingEventNotification;
import com.stripe.events.V1SetupIntentRequiresActionEventNotification;
import com.stripe.events.V1SetupIntentRequiresConfirmationEventNotification;
import com.stripe.events.V1SetupIntentRequiresPaymentMethodEventNotification;
import com.stripe.events.V1SetupIntentSetupFailedEventNotification;
import com.stripe.events.V1SetupIntentSucceededEventNotification;
import com.stripe.events.V1SigmaScheduledQueryRunCreatedEventNotification;
import com.stripe.events.V1SourceCanceledEventNotification;
import com.stripe.events.V1SourceChargeableEventNotification;
import com.stripe.events.V1SourceConsumedEventNotification;
import com.stripe.events.V1SourceFailedEventNotification;
import com.stripe.events.V1SourceMandateNotificationPendingEventNotification;
import com.stripe.events.V1SourceMandateNotificationSubmittedEventNotification;
import com.stripe.events.V1SourceMandateRevokedEventNotification;
import com.stripe.events.V1SourcePendingEventNotification;
import com.stripe.events.V1SourceRefundAttributesRequiredEventNotification;
import com.stripe.events.V1SourceTransactionFailedEventNotification;
import com.stripe.events.V1SourceTransactionPendingEventNotification;
import com.stripe.events.V1SourceTransactionSucceededEventNotification;
import com.stripe.events.V1SubscriptionScheduleAbortedEventNotification;
import com.stripe.events.V1SubscriptionScheduleCanceledEventNotification;
import com.stripe.events.V1SubscriptionScheduleCompletedEventNotification;
import com.stripe.events.V1SubscriptionScheduleCreatedEventNotification;
import com.stripe.events.V1SubscriptionScheduleExpiringEventNotification;
import com.stripe.events.V1SubscriptionSchedulePhaseAddedEventNotification;
import com.stripe.events.V1SubscriptionSchedulePhaseDefaultTaxRatesChangedEventNotification;
import com.stripe.events.V1SubscriptionSchedulePhaseEndDateChangedEventNotification;
import com.stripe.events.V1SubscriptionSchedulePhaseRemovedEventNotification;
import com.stripe.events.V1SubscriptionSchedulePhaseStartedEventNotification;
import com.stripe.events.V1SubscriptionSchedulePhaseTrialEndChangedEventNotification;
import com.stripe.events.V1SubscriptionScheduleReleasedEventNotification;
import com.stripe.events.V1SubscriptionScheduleUpdatedEventNotification;
import com.stripe.events.V1TaxRateActivatedEventNotification;
import com.stripe.events.V1TaxRateCreatedEventNotification;
import com.stripe.events.V1TaxRateDeactivatedEventNotification;
import com.stripe.events.V1TaxRateUpdatedEventNotification;
import com.stripe.events.V1TaxSettingsActiveEventNotification;
import com.stripe.events.V1TaxSettingsPendingEventNotification;
import com.stripe.events.V1TaxSettingsUpdatedEventNotification;
import com.stripe.events.V1TerminalReaderActionFailedEventNotification;
import com.stripe.events.V1TerminalReaderActionSucceededEventNotification;
import com.stripe.events.V1TerminalReaderActionUpdatedEventNotification;
import com.stripe.events.V1TestHelpersTestClockAdvancingEventNotification;
import com.stripe.events.V1TestHelpersTestClockCreatedEventNotification;
import com.stripe.events.V1TestHelpersTestClockDeletedEventNotification;
import com.stripe.events.V1TestHelpersTestClockInternalFailureEventNotification;
import com.stripe.events.V1TestHelpersTestClockReadyEventNotification;
import com.stripe.events.V1TopupCanceledEventNotification;
import com.stripe.events.V1TopupCreatedEventNotification;
import com.stripe.events.V1TopupFailedEventNotification;
import com.stripe.events.V1TopupReversedEventNotification;
import com.stripe.events.V1TopupSucceededEventNotification;
import com.stripe.events.V1TransferCreatedEventNotification;
import com.stripe.events.V1TransferReversedEventNotification;
import com.stripe.events.V1TransferUpdatedEventNotification;
import com.stripe.events.V1TreasuryReceivedDebitFailedEventNotification;
import com.stripe.events.V1TreasuryReceivedDebitSucceededEventNotification;
import com.stripe.events.V2CommerceProductCatalogImportsFailedEventNotification;
import com.stripe.events.V2CommerceProductCatalogImportsProcessingEventNotification;
import com.stripe.events.V2CommerceProductCatalogImportsSucceededEventNotification;
import com.stripe.events.V2CommerceProductCatalogImportsSucceededWithErrorsEventNotification;
import com.stripe.events.V2CoreAccountClosedEventNotification;
import com.stripe.events.V2CoreAccountConnectedEventNotification;
import com.stripe.events.V2CoreAccountCreatedEventNotification;
import com.stripe.events.V2CoreAccountDisconnectedEventNotification;
import com.stripe.events.V2CoreAccountIncludingConfigurationCustomerCapabilityStatusUpdatedEventNotification;
import com.stripe.events.V2CoreAccountIncludingConfigurationCustomerUpdatedEventNotification;
import com.stripe.events.V2CoreAccountIncludingConfigurationMerchantCapabilityStatusUpdatedEventNotification;
import com.stripe.events.V2CoreAccountIncludingConfigurationMerchantUpdatedEventNotification;
import com.stripe.events.V2CoreAccountIncludingConfigurationRecipientCapabilityStatusUpdatedEventNotification;
import com.stripe.events.V2CoreAccountIncludingConfigurationRecipientUpdatedEventNotification;
import com.stripe.events.V2CoreAccountIncludingDefaultsUpdatedEventNotification;
import com.stripe.events.V2CoreAccountIncludingFutureRequirementsUpdatedEventNotification;
import com.stripe.events.V2CoreAccountIncludingIdentityUpdatedEventNotification;
import com.stripe.events.V2CoreAccountIncludingRequirementsUpdatedEventNotification;
import com.stripe.events.V2CoreAccountLinkReturnedEventNotification;
import com.stripe.events.V2CoreAccountPersonCreatedEventNotification;
import com.stripe.events.V2CoreAccountPersonDeletedEventNotification;
import com.stripe.events.V2CoreAccountPersonUpdatedEventNotification;
import com.stripe.events.V2CoreAccountUpdatedEventNotification;
import com.stripe.events.V2CoreClaimableSandboxClaimedEventNotification;
import com.stripe.events.V2CoreClaimableSandboxCreatedEventNotification;
import com.stripe.events.V2CoreClaimableSandboxExpiredEventNotification;
import com.stripe.events.V2CoreClaimableSandboxExpiringEventNotification;
import com.stripe.events.V2CoreClaimableSandboxUpdatedEventNotification;
import com.stripe.events.V2CoreEventDestinationPingEventNotification;
import com.stripe.events.V2MoneyManagementAdjustmentCreatedEventNotification;
import com.stripe.events.V2MoneyManagementFinancialAccountCreatedEventNotification;
import com.stripe.events.V2MoneyManagementFinancialAccountUpdatedEventNotification;
import com.stripe.events.V2MoneyManagementFinancialAddressActivatedEventNotification;
import com.stripe.events.V2MoneyManagementFinancialAddressFailedEventNotification;
import com.stripe.events.V2MoneyManagementInboundTransferAvailableEventNotification;
import com.stripe.events.V2MoneyManagementInboundTransferBankDebitFailedEventNotification;
import com.stripe.events.V2MoneyManagementInboundTransferBankDebitProcessingEventNotification;
import com.stripe.events.V2MoneyManagementInboundTransferBankDebitQueuedEventNotification;
import com.stripe.events.V2MoneyManagementInboundTransferBankDebitReturnedEventNotification;
import com.stripe.events.V2MoneyManagementInboundTransferBankDebitSucceededEventNotification;
import com.stripe.events.V2MoneyManagementOutboundPaymentCanceledEventNotification;
import com.stripe.events.V2MoneyManagementOutboundPaymentCreatedEventNotification;
import com.stripe.events.V2MoneyManagementOutboundPaymentFailedEventNotification;
import com.stripe.events.V2MoneyManagementOutboundPaymentPostedEventNotification;
import com.stripe.events.V2MoneyManagementOutboundPaymentReturnedEventNotification;
import com.stripe.events.V2MoneyManagementOutboundPaymentUnderReviewEventNotification;
import com.stripe.events.V2MoneyManagementOutboundPaymentUpdatedEventNotification;
import com.stripe.events.V2MoneyManagementPayoutIntentCanceledEventNotification;
import com.stripe.events.V2MoneyManagementPayoutIntentCreatedEventNotification;
import com.stripe.events.V2MoneyManagementPayoutIntentPendingEventNotification;
import com.stripe.events.V2MoneyManagementPayoutIntentPostedEventNotification;
import com.stripe.events.V2MoneyManagementPayoutIntentProcessingEventNotification;
import com.stripe.events.V2MoneyManagementPayoutIntentRequiresActionEventNotification;
import com.stripe.events.V2MoneyManagementPayoutIntentUpdatedEventNotification;
import com.stripe.events.V2MoneyManagementPayoutMethodCreatedEventNotification;
import com.stripe.events.V2MoneyManagementPayoutMethodUpdatedEventNotification;
import com.stripe.events.V2MoneyManagementReceivedCreditAvailableEventNotification;
import com.stripe.events.V2MoneyManagementReceivedCreditFailedEventNotification;
import com.stripe.events.V2MoneyManagementReceivedCreditReturnedEventNotification;
import com.stripe.events.V2MoneyManagementReceivedCreditSucceededEventNotification;
import com.stripe.events.V2MoneyManagementRecipientVerificationCreatedEventNotification;
import com.stripe.events.V2MoneyManagementRecipientVerificationUpdatedEventNotification;
import com.stripe.events.V2MoneyManagementTransactionCreatedEventNotification;
import com.stripe.events.V2MoneyManagementTransactionUpdatedEventNotification;
import com.stripe.events.V2SignalsAccountEvaluationCompleteEventNotification;
import com.stripe.events.V2SignalsAccountSignalFraudulentMerchantReadyEventNotification;
import com.stripe.events.V2SignalsAccountSignalFraudulentWebsiteReadyEventNotification;
import com.stripe.model.v2.core.EventNotification;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

// event-notification-class-imports: The end of the section generated from our OpenAPI spec

/**
 * Shared registration and dispatch machinery for {@link StripeEventNotificationHandler} and {@link
 * StripeEventNotificationHandlerWithoutVerification}.
 *
 * <p>Package-private, because it's an implementation detail: the user-facing types live at the top
 * level of this package instead ({@link EventNotificationCallback}, {@link
 * EventNotificationFallbackCallback}, {@link UnhandledNotificationDetails}).
 *
 * <p>The self type {@code T} lets the generated {@code on*} methods return the concrete handler
 * type. Returning this class instead would break fluent chaining for callers outside {@code
 * com.stripe}, who cannot access members of a type they can't see.
 */
abstract class StripeEventNotificationHandlerBase<T extends StripeEventNotificationHandlerBase<T>> {
  // this is intentionally naiive to avoid the performance cost of interacting with `volatile`. We
  // expect that registrations are done synchronously at startup time and handling will happen
  // async, so thread-safe reads aren't important here.
  boolean hasHandledEvent = false;

  final StripeClient client;
  private final EventNotificationFallbackCallback fallbackCallback;
  private EventNotificationPreHandleCallback preHandleCallback;
  private final HashMap<String, EventNotificationCallback<? extends EventNotification>>
      registeredHandlers = new HashMap<>();

  StripeEventNotificationHandlerBase(
      StripeClient client, EventNotificationFallbackCallback fallbackCallback) {
    this.client = client;
    this.fallbackCallback = fallbackCallback;
  }

  /**
   * Callbacks are expected to be registered once on startup, so registering anything after handling
   * has begun indicates a bug.
   */
  private void assertCanRegister() {
    if (hasHandledEvent) {
      throw new IllegalStateException(
          "Cannot register new callbacks after an event has been handled. This is indicative of a bug.");
    }
  }

  private <E extends EventNotification> void register(
      String eventType, EventNotificationCallback<E> handler) {
    assertCanRegister();

    if (this.registeredHandlers.containsKey(eventType)) {
      throw new IllegalArgumentException(
          "Callback for event type \"" + eventType + "\" is already registered");
    }
    this.registeredHandlers.put(eventType, handler);
  }

  /**
   * Registers a function that will be run before any event-specific callbacks. A useful place to
   * store event-agnostic logic, such as logging or checking for <a
   * href="https://docs.stripe.com/webhooks#handle-duplicate-events">duplicate event deliveries</a>.
   *
   * <p>Returning {@code true} causes handling to continue as normal; returning {@code false}
   * returns from {@code handle()} immediately, so neither the registered callback nor the fallback
   * callback are called.
   *
   * @param callback the hook to run before handling continues
   * @return this handler, for chaining
   */
  public T preHandle(EventNotificationPreHandleCallback callback) {
    assertCanRegister();

    if (this.preHandleCallback != null) {
      throw new IllegalArgumentException("A preHandle callback is already registered");
    }
    this.preHandleCallback = callback;
    return self();
  }

  /** Lets the generated {@code on*} methods return the concrete handler type for chaining. */
  @SuppressWarnings("unchecked")
  final T self() {
    return (T) this;
  }

  @SuppressWarnings("unchecked")
  void dispatch(EventNotification eventNotification) {
    EventNotificationCallback<? extends EventNotification> handler =
        registeredHandlers.get(eventNotification.getType());

    // Create a new client with the event's context for thread-safe processing
    StripeClient eventClient = this.client.withStripeContext(eventNotification.context);

    if (this.preHandleCallback != null
        && !this.preHandleCallback.process(eventNotification, eventClient)) {
      return;
    }

    if (handler == null) {
      boolean isKnownEventType =
          !(eventNotification instanceof com.stripe.events.UnknownEventNotification);
      UnhandledNotificationDetails details = new UnhandledNotificationDetails(isKnownEventType);

      this.fallbackCallback.process(eventNotification, eventClient, details);
    } else {
      // this is technically unsafe but we control the registration API so should be ok
      ((EventNotificationCallback<EventNotification>) handler)
          .process(eventNotification, eventClient);
    }
  }

  // notification-handler-methods: The beginning of the section generated from our OpenAPI spec
  public T onV1AccountApplicationAuthorized(
      EventNotificationCallback<V1AccountApplicationAuthorizedEventNotification> callback) {
    this.register("v1.account.application.authorized", callback);
    return self();
  }

  public T onV1AccountApplicationDeauthorized(
      EventNotificationCallback<V1AccountApplicationDeauthorizedEventNotification> callback) {
    this.register("v1.account.application.deauthorized", callback);
    return self();
  }

  public T onV1AccountBusinessTypeChanged(
      EventNotificationCallback<V1AccountBusinessTypeChangedEventNotification> callback) {
    this.register("v1.account.business_type_changed", callback);
    return self();
  }

  public T onV1AccountDetailsSubmitted(
      EventNotificationCallback<V1AccountDetailsSubmittedEventNotification> callback) {
    this.register("v1.account.details_submitted", callback);
    return self();
  }

  public T onV1AccountExternalAccountCreated(
      EventNotificationCallback<V1AccountExternalAccountCreatedEventNotification> callback) {
    this.register("v1.account.external_account.created", callback);
    return self();
  }

  public T onV1AccountExternalAccountDefaultForCurrencyChanged(
      EventNotificationCallback<V1AccountExternalAccountDefaultForCurrencyChangedEventNotification>
          callback) {
    this.register("v1.account.external_account.default_for_currency_changed", callback);
    return self();
  }

  public T onV1AccountExternalAccountDeleted(
      EventNotificationCallback<V1AccountExternalAccountDeletedEventNotification> callback) {
    this.register("v1.account.external_account.deleted", callback);
    return self();
  }

  public T onV1AccountExternalAccountErrored(
      EventNotificationCallback<V1AccountExternalAccountErroredEventNotification> callback) {
    this.register("v1.account.external_account.errored", callback);
    return self();
  }

  public T onV1AccountExternalAccountPayoutMethodAdded(
      EventNotificationCallback<V1AccountExternalAccountPayoutMethodAddedEventNotification>
          callback) {
    this.register("v1.account.external_account.payout_method_added", callback);
    return self();
  }

  public T onV1AccountExternalAccountPayoutMethodRemoved(
      EventNotificationCallback<V1AccountExternalAccountPayoutMethodRemovedEventNotification>
          callback) {
    this.register("v1.account.external_account.payout_method_removed", callback);
    return self();
  }

  public T onV1AccountExternalAccountTokenizedAccountNumberDeactivated(
      EventNotificationCallback<
              V1AccountExternalAccountTokenizedAccountNumberDeactivatedEventNotification>
          callback) {
    this.register("v1.account.external_account.tokenized_account_number_deactivated", callback);
    return self();
  }

  public T onV1AccountExternalAccountUpdated(
      EventNotificationCallback<V1AccountExternalAccountUpdatedEventNotification> callback) {
    this.register("v1.account.external_account.updated", callback);
    return self();
  }

  public T onV1AccountExternalAccountVerificationFailed(
      EventNotificationCallback<V1AccountExternalAccountVerificationFailedEventNotification>
          callback) {
    this.register("v1.account.external_account.verification_failed", callback);
    return self();
  }

  public T onV1AccountRequirementsChanged(
      EventNotificationCallback<V1AccountRequirementsChangedEventNotification> callback) {
    this.register("v1.account.requirements_changed", callback);
    return self();
  }

  public T onV1AccountTosAcceptanceChanged(
      EventNotificationCallback<V1AccountTosAcceptanceChangedEventNotification> callback) {
    this.register("v1.account.tos_acceptance_changed", callback);
    return self();
  }

  public T onV1AccountUpdated(
      EventNotificationCallback<V1AccountUpdatedEventNotification> callback) {
    this.register("v1.account.updated", callback);
    return self();
  }

  public T onV1ApplicationFeeCreated(
      EventNotificationCallback<V1ApplicationFeeCreatedEventNotification> callback) {
    this.register("v1.application_fee.created", callback);
    return self();
  }

  public T onV1ApplicationFeeRefundUpdated(
      EventNotificationCallback<V1ApplicationFeeRefundUpdatedEventNotification> callback) {
    this.register("v1.application_fee.refund.updated", callback);
    return self();
  }

  public T onV1ApplicationFeeRefunded(
      EventNotificationCallback<V1ApplicationFeeRefundedEventNotification> callback) {
    this.register("v1.application_fee.refunded", callback);
    return self();
  }

  public T onV1AppsInstallCreated(
      EventNotificationCallback<V1AppsInstallCreatedEventNotification> callback) {
    this.register("v1.apps.install.created", callback);
    return self();
  }

  public T onV1AppsInstallDeleted(
      EventNotificationCallback<V1AppsInstallDeletedEventNotification> callback) {
    this.register("v1.apps.install.deleted", callback);
    return self();
  }

  public T onV1AppsInstallUpdated(
      EventNotificationCallback<V1AppsInstallUpdatedEventNotification> callback) {
    this.register("v1.apps.install.updated", callback);
    return self();
  }

  public T onV1BalanceAvailable(
      EventNotificationCallback<V1BalanceAvailableEventNotification> callback) {
    this.register("v1.balance.available", callback);
    return self();
  }

  public T onV1BalanceSettingsUpdated(
      EventNotificationCallback<V1BalanceSettingsUpdatedEventNotification> callback) {
    this.register("v1.balance_settings.updated", callback);
    return self();
  }

  public T onV1BillingAlertTriggered(
      EventNotificationCallback<V1BillingAlertTriggeredEventNotification> callback) {
    this.register("v1.billing.alert.triggered", callback);
    return self();
  }

  public T onV1BillingCreditBalanceTransactionCreated(
      EventNotificationCallback<V1BillingCreditBalanceTransactionCreatedEventNotification>
          callback) {
    this.register("v1.billing.credit_balance_transaction.created", callback);
    return self();
  }

  public T onV1BillingCreditGrantCreated(
      EventNotificationCallback<V1BillingCreditGrantCreatedEventNotification> callback) {
    this.register("v1.billing.credit_grant.created", callback);
    return self();
  }

  public T onV1BillingCreditGrantExpiresAtChanged(
      EventNotificationCallback<V1BillingCreditGrantExpiresAtChangedEventNotification> callback) {
    this.register("v1.billing.credit_grant.expires_at_changed", callback);
    return self();
  }

  public T onV1BillingCreditGrantUpdated(
      EventNotificationCallback<V1BillingCreditGrantUpdatedEventNotification> callback) {
    this.register("v1.billing.credit_grant.updated", callback);
    return self();
  }

  public T onV1BillingCreditGrantVoided(
      EventNotificationCallback<V1BillingCreditGrantVoidedEventNotification> callback) {
    this.register("v1.billing.credit_grant.voided", callback);
    return self();
  }

  public T onV1BillingMeterCreated(
      EventNotificationCallback<V1BillingMeterCreatedEventNotification> callback) {
    this.register("v1.billing.meter.created", callback);
    return self();
  }

  public T onV1BillingMeterDeactivated(
      EventNotificationCallback<V1BillingMeterDeactivatedEventNotification> callback) {
    this.register("v1.billing.meter.deactivated", callback);
    return self();
  }

  public T onV1BillingMeterErrorReportTriggered(
      EventNotificationCallback<V1BillingMeterErrorReportTriggeredEventNotification> callback) {
    this.register("v1.billing.meter.error_report_triggered", callback);
    return self();
  }

  public T onV1BillingMeterNoMeterFound(
      EventNotificationCallback<V1BillingMeterNoMeterFoundEventNotification> callback) {
    this.register("v1.billing.meter.no_meter_found", callback);
    return self();
  }

  public T onV1BillingMeterReactivated(
      EventNotificationCallback<V1BillingMeterReactivatedEventNotification> callback) {
    this.register("v1.billing.meter.reactivated", callback);
    return self();
  }

  public T onV1BillingMeterUpdated(
      EventNotificationCallback<V1BillingMeterUpdatedEventNotification> callback) {
    this.register("v1.billing.meter.updated", callback);
    return self();
  }

  public T onV1BillingPortalConfigurationCreated(
      EventNotificationCallback<V1BillingPortalConfigurationCreatedEventNotification> callback) {
    this.register("v1.billing_portal.configuration.created", callback);
    return self();
  }

  public T onV1BillingPortalConfigurationDeactivated(
      EventNotificationCallback<V1BillingPortalConfigurationDeactivatedEventNotification>
          callback) {
    this.register("v1.billing_portal.configuration.deactivated", callback);
    return self();
  }

  public T onV1BillingPortalConfigurationFeaturesChanged(
      EventNotificationCallback<V1BillingPortalConfigurationFeaturesChangedEventNotification>
          callback) {
    this.register("v1.billing_portal.configuration.features_changed", callback);
    return self();
  }

  public T onV1BillingPortalConfigurationReactivated(
      EventNotificationCallback<V1BillingPortalConfigurationReactivatedEventNotification>
          callback) {
    this.register("v1.billing_portal.configuration.reactivated", callback);
    return self();
  }

  public T onV1BillingPortalConfigurationUpdated(
      EventNotificationCallback<V1BillingPortalConfigurationUpdatedEventNotification> callback) {
    this.register("v1.billing_portal.configuration.updated", callback);
    return self();
  }

  public T onV1BillingPortalSessionCreated(
      EventNotificationCallback<V1BillingPortalSessionCreatedEventNotification> callback) {
    this.register("v1.billing_portal.session.created", callback);
    return self();
  }

  public T onV1CapabilityActive(
      EventNotificationCallback<V1CapabilityActiveEventNotification> callback) {
    this.register("v1.capability.active", callback);
    return self();
  }

  public T onV1CapabilityInactive(
      EventNotificationCallback<V1CapabilityInactiveEventNotification> callback) {
    this.register("v1.capability.inactive", callback);
    return self();
  }

  public T onV1CapabilityRequirementsChanged(
      EventNotificationCallback<V1CapabilityRequirementsChangedEventNotification> callback) {
    this.register("v1.capability.requirements_changed", callback);
    return self();
  }

  public T onV1CapabilityUnrequested(
      EventNotificationCallback<V1CapabilityUnrequestedEventNotification> callback) {
    this.register("v1.capability.unrequested", callback);
    return self();
  }

  public T onV1CapabilityUpdated(
      EventNotificationCallback<V1CapabilityUpdatedEventNotification> callback) {
    this.register("v1.capability.updated", callback);
    return self();
  }

  public T onV1CashBalanceFundsAvailable(
      EventNotificationCallback<V1CashBalanceFundsAvailableEventNotification> callback) {
    this.register("v1.cash_balance.funds_available", callback);
    return self();
  }

  public T onV1ChargeBalanceTransactionCreated(
      EventNotificationCallback<V1ChargeBalanceTransactionCreatedEventNotification> callback) {
    this.register("v1.charge.balance_transaction_created", callback);
    return self();
  }

  public T onV1ChargeCaptured(
      EventNotificationCallback<V1ChargeCapturedEventNotification> callback) {
    this.register("v1.charge.captured", callback);
    return self();
  }

  public T onV1ChargeDisputeAppealNeedsResponse(
      EventNotificationCallback<V1ChargeDisputeAppealNeedsResponseEventNotification> callback) {
    this.register("v1.charge.dispute.appeal_needs_response", callback);
    return self();
  }

  public T onV1ChargeDisputeAppealUnderReview(
      EventNotificationCallback<V1ChargeDisputeAppealUnderReviewEventNotification> callback) {
    this.register("v1.charge.dispute.appeal_under_review", callback);
    return self();
  }

  public T onV1ChargeDisputeClosed(
      EventNotificationCallback<V1ChargeDisputeClosedEventNotification> callback) {
    this.register("v1.charge.dispute.closed", callback);
    return self();
  }

  public T onV1ChargeDisputeCreated(
      EventNotificationCallback<V1ChargeDisputeCreatedEventNotification> callback) {
    this.register("v1.charge.dispute.created", callback);
    return self();
  }

  public T onV1ChargeDisputeEnhancedEligibilityChanged(
      EventNotificationCallback<V1ChargeDisputeEnhancedEligibilityChangedEventNotification>
          callback) {
    this.register("v1.charge.dispute.enhanced_eligibility_changed", callback);
    return self();
  }

  public T onV1ChargeDisputeEvidenceDueByChanged(
      EventNotificationCallback<V1ChargeDisputeEvidenceDueByChangedEventNotification> callback) {
    this.register("v1.charge.dispute.evidence_due_by_changed", callback);
    return self();
  }

  public T onV1ChargeDisputeFundsReinstated(
      EventNotificationCallback<V1ChargeDisputeFundsReinstatedEventNotification> callback) {
    this.register("v1.charge.dispute.funds_reinstated", callback);
    return self();
  }

  public T onV1ChargeDisputeFundsWithdrawn(
      EventNotificationCallback<V1ChargeDisputeFundsWithdrawnEventNotification> callback) {
    this.register("v1.charge.dispute.funds_withdrawn", callback);
    return self();
  }

  public T onV1ChargeDisputeLost(
      EventNotificationCallback<V1ChargeDisputeLostEventNotification> callback) {
    this.register("v1.charge.dispute.lost", callback);
    return self();
  }

  public T onV1ChargeDisputeNeedsResponse(
      EventNotificationCallback<V1ChargeDisputeNeedsResponseEventNotification> callback) {
    this.register("v1.charge.dispute.needs_response", callback);
    return self();
  }

  public T onV1ChargeDisputePrevented(
      EventNotificationCallback<V1ChargeDisputePreventedEventNotification> callback) {
    this.register("v1.charge.dispute.prevented", callback);
    return self();
  }

  public T onV1ChargeDisputeSmartDisputesAvailable(
      EventNotificationCallback<V1ChargeDisputeSmartDisputesAvailableEventNotification> callback) {
    this.register("v1.charge.dispute.smart_disputes_available", callback);
    return self();
  }

  public T onV1ChargeDisputeSmartDisputesRequiresEvidence(
      EventNotificationCallback<V1ChargeDisputeSmartDisputesRequiresEvidenceEventNotification>
          callback) {
    this.register("v1.charge.dispute.smart_disputes_requires_evidence", callback);
    return self();
  }

  public T onV1ChargeDisputeSmartDisputesUnavailable(
      EventNotificationCallback<V1ChargeDisputeSmartDisputesUnavailableEventNotification>
          callback) {
    this.register("v1.charge.dispute.smart_disputes_unavailable", callback);
    return self();
  }

  public T onV1ChargeDisputeUnderReview(
      EventNotificationCallback<V1ChargeDisputeUnderReviewEventNotification> callback) {
    this.register("v1.charge.dispute.under_review", callback);
    return self();
  }

  public T onV1ChargeDisputeUpdated(
      EventNotificationCallback<V1ChargeDisputeUpdatedEventNotification> callback) {
    this.register("v1.charge.dispute.updated", callback);
    return self();
  }

  public T onV1ChargeDisputeWarningClosed(
      EventNotificationCallback<V1ChargeDisputeWarningClosedEventNotification> callback) {
    this.register("v1.charge.dispute.warning_closed", callback);
    return self();
  }

  public T onV1ChargeDisputeWarningNeedsResponse(
      EventNotificationCallback<V1ChargeDisputeWarningNeedsResponseEventNotification> callback) {
    this.register("v1.charge.dispute.warning_needs_response", callback);
    return self();
  }

  public T onV1ChargeDisputeWarningUnderReview(
      EventNotificationCallback<V1ChargeDisputeWarningUnderReviewEventNotification> callback) {
    this.register("v1.charge.dispute.warning_under_review", callback);
    return self();
  }

  public T onV1ChargeDisputeWon(
      EventNotificationCallback<V1ChargeDisputeWonEventNotification> callback) {
    this.register("v1.charge.dispute.won", callback);
    return self();
  }

  public T onV1ChargeDisputed(
      EventNotificationCallback<V1ChargeDisputedEventNotification> callback) {
    this.register("v1.charge.disputed", callback);
    return self();
  }

  public T onV1ChargeExpired(EventNotificationCallback<V1ChargeExpiredEventNotification> callback) {
    this.register("v1.charge.expired", callback);
    return self();
  }

  public T onV1ChargeFailed(EventNotificationCallback<V1ChargeFailedEventNotification> callback) {
    this.register("v1.charge.failed", callback);
    return self();
  }

  public T onV1ChargeFraudDetailsUpdated(
      EventNotificationCallback<V1ChargeFraudDetailsUpdatedEventNotification> callback) {
    this.register("v1.charge.fraud_details_updated", callback);
    return self();
  }

  public T onV1ChargePending(EventNotificationCallback<V1ChargePendingEventNotification> callback) {
    this.register("v1.charge.pending", callback);
    return self();
  }

  public T onV1ChargeReauthorizationFailed(
      EventNotificationCallback<V1ChargeReauthorizationFailedEventNotification> callback) {
    this.register("v1.charge.reauthorization_failed", callback);
    return self();
  }

  public T onV1ChargeReauthorizationSucceeded(
      EventNotificationCallback<V1ChargeReauthorizationSucceededEventNotification> callback) {
    this.register("v1.charge.reauthorization_succeeded", callback);
    return self();
  }

  public T onV1ChargeRefundUpdated(
      EventNotificationCallback<V1ChargeRefundUpdatedEventNotification> callback) {
    this.register("v1.charge.refund.updated", callback);
    return self();
  }

  public T onV1ChargeRefunded(
      EventNotificationCallback<V1ChargeRefundedEventNotification> callback) {
    this.register("v1.charge.refunded", callback);
    return self();
  }

  public T onV1ChargeSucceeded(
      EventNotificationCallback<V1ChargeSucceededEventNotification> callback) {
    this.register("v1.charge.succeeded", callback);
    return self();
  }

  public T onV1ChargeUpdated(EventNotificationCallback<V1ChargeUpdatedEventNotification> callback) {
    this.register("v1.charge.updated", callback);
    return self();
  }

  public T onV1CheckoutSessionAsyncPaymentFailed(
      EventNotificationCallback<V1CheckoutSessionAsyncPaymentFailedEventNotification> callback) {
    this.register("v1.checkout.session.async_payment_failed", callback);
    return self();
  }

  public T onV1CheckoutSessionAsyncPaymentSucceeded(
      EventNotificationCallback<V1CheckoutSessionAsyncPaymentSucceededEventNotification> callback) {
    this.register("v1.checkout.session.async_payment_succeeded", callback);
    return self();
  }

  public T onV1CheckoutSessionCompleted(
      EventNotificationCallback<V1CheckoutSessionCompletedEventNotification> callback) {
    this.register("v1.checkout.session.completed", callback);
    return self();
  }

  public T onV1CheckoutSessionCreated(
      EventNotificationCallback<V1CheckoutSessionCreatedEventNotification> callback) {
    this.register("v1.checkout.session.created", callback);
    return self();
  }

  public T onV1CheckoutSessionExpired(
      EventNotificationCallback<V1CheckoutSessionExpiredEventNotification> callback) {
    this.register("v1.checkout.session.expired", callback);
    return self();
  }

  public T onV1ClimateOrderCanceled(
      EventNotificationCallback<V1ClimateOrderCanceledEventNotification> callback) {
    this.register("v1.climate.order.canceled", callback);
    return self();
  }

  public T onV1ClimateOrderCreated(
      EventNotificationCallback<V1ClimateOrderCreatedEventNotification> callback) {
    this.register("v1.climate.order.created", callback);
    return self();
  }

  public T onV1ClimateOrderDelayed(
      EventNotificationCallback<V1ClimateOrderDelayedEventNotification> callback) {
    this.register("v1.climate.order.delayed", callback);
    return self();
  }

  public T onV1ClimateOrderDelivered(
      EventNotificationCallback<V1ClimateOrderDeliveredEventNotification> callback) {
    this.register("v1.climate.order.delivered", callback);
    return self();
  }

  public T onV1ClimateOrderProductSubstituted(
      EventNotificationCallback<V1ClimateOrderProductSubstitutedEventNotification> callback) {
    this.register("v1.climate.order.product_substituted", callback);
    return self();
  }

  public T onV1ClimateProductCreated(
      EventNotificationCallback<V1ClimateProductCreatedEventNotification> callback) {
    this.register("v1.climate.product.created", callback);
    return self();
  }

  public T onV1ClimateProductPricingUpdated(
      EventNotificationCallback<V1ClimateProductPricingUpdatedEventNotification> callback) {
    this.register("v1.climate.product.pricing_updated", callback);
    return self();
  }

  public T onV1CouponCreated(EventNotificationCallback<V1CouponCreatedEventNotification> callback) {
    this.register("v1.coupon.created", callback);
    return self();
  }

  public T onV1CouponDeleted(EventNotificationCallback<V1CouponDeletedEventNotification> callback) {
    this.register("v1.coupon.deleted", callback);
    return self();
  }

  public T onV1CouponUpdated(EventNotificationCallback<V1CouponUpdatedEventNotification> callback) {
    this.register("v1.coupon.updated", callback);
    return self();
  }

  public T onV1CreditNoteCreated(
      EventNotificationCallback<V1CreditNoteCreatedEventNotification> callback) {
    this.register("v1.credit_note.created", callback);
    return self();
  }

  public T onV1CreditNoteUpdated(
      EventNotificationCallback<V1CreditNoteUpdatedEventNotification> callback) {
    this.register("v1.credit_note.updated", callback);
    return self();
  }

  public T onV1CreditNoteVoided(
      EventNotificationCallback<V1CreditNoteVoidedEventNotification> callback) {
    this.register("v1.credit_note.voided", callback);
    return self();
  }

  public T onV1CustomerAddressChanged(
      EventNotificationCallback<V1CustomerAddressChangedEventNotification> callback) {
    this.register("v1.customer.address_changed", callback);
    return self();
  }

  public T onV1CustomerCreated(
      EventNotificationCallback<V1CustomerCreatedEventNotification> callback) {
    this.register("v1.customer.created", callback);
    return self();
  }

  public T onV1CustomerDefaultSourceChanged(
      EventNotificationCallback<V1CustomerDefaultSourceChangedEventNotification> callback) {
    this.register("v1.customer.default_source_changed", callback);
    return self();
  }

  public T onV1CustomerDeleted(
      EventNotificationCallback<V1CustomerDeletedEventNotification> callback) {
    this.register("v1.customer.deleted", callback);
    return self();
  }

  public T onV1CustomerDelinquent(
      EventNotificationCallback<V1CustomerDelinquentEventNotification> callback) {
    this.register("v1.customer.delinquent", callback);
    return self();
  }

  public T onV1CustomerDiscountCreated(
      EventNotificationCallback<V1CustomerDiscountCreatedEventNotification> callback) {
    this.register("v1.customer.discount.created", callback);
    return self();
  }

  public T onV1CustomerDiscountDeleted(
      EventNotificationCallback<V1CustomerDiscountDeletedEventNotification> callback) {
    this.register("v1.customer.discount.deleted", callback);
    return self();
  }

  public T onV1CustomerDiscountSourceChanged(
      EventNotificationCallback<V1CustomerDiscountSourceChangedEventNotification> callback) {
    this.register("v1.customer.discount.source_changed", callback);
    return self();
  }

  public T onV1CustomerDiscountUpdated(
      EventNotificationCallback<V1CustomerDiscountUpdatedEventNotification> callback) {
    this.register("v1.customer.discount.updated", callback);
    return self();
  }

  public T onV1CustomerInvoiceSettingsChanged(
      EventNotificationCallback<V1CustomerInvoiceSettingsChangedEventNotification> callback) {
    this.register("v1.customer.invoice_settings_changed", callback);
    return self();
  }

  public T onV1CustomerNoLongerDelinquent(
      EventNotificationCallback<V1CustomerNoLongerDelinquentEventNotification> callback) {
    this.register("v1.customer.no_longer_delinquent", callback);
    return self();
  }

  public T onV1CustomerNoLongerTaxExempt(
      EventNotificationCallback<V1CustomerNoLongerTaxExemptEventNotification> callback) {
    this.register("v1.customer.no_longer_tax_exempt", callback);
    return self();
  }

  public T onV1CustomerSourceErrored(
      EventNotificationCallback<V1CustomerSourceErroredEventNotification> callback) {
    this.register("v1.customer.source.errored", callback);
    return self();
  }

  public T onV1CustomerSourceExpirationChanged(
      EventNotificationCallback<V1CustomerSourceExpirationChangedEventNotification> callback) {
    this.register("v1.customer.source.expiration_changed", callback);
    return self();
  }

  public T onV1CustomerSourceTokenizedAccountNumberDeactivated(
      EventNotificationCallback<V1CustomerSourceTokenizedAccountNumberDeactivatedEventNotification>
          callback) {
    this.register("v1.customer.source.tokenized_account_number_deactivated", callback);
    return self();
  }

  public T onV1CustomerSourceValidated(
      EventNotificationCallback<V1CustomerSourceValidatedEventNotification> callback) {
    this.register("v1.customer.source.validated", callback);
    return self();
  }

  public T onV1CustomerSourceVerificationFailed(
      EventNotificationCallback<V1CustomerSourceVerificationFailedEventNotification> callback) {
    this.register("v1.customer.source.verification_failed", callback);
    return self();
  }

  public T onV1CustomerSourceVerified(
      EventNotificationCallback<V1CustomerSourceVerifiedEventNotification> callback) {
    this.register("v1.customer.source.verified", callback);
    return self();
  }

  public T onV1CustomerSubscriptionActive(
      EventNotificationCallback<V1CustomerSubscriptionActiveEventNotification> callback) {
    this.register("v1.customer.subscription.active", callback);
    return self();
  }

  public T onV1CustomerSubscriptionCancelAtChanged(
      EventNotificationCallback<V1CustomerSubscriptionCancelAtChangedEventNotification> callback) {
    this.register("v1.customer.subscription.cancel_at_changed", callback);
    return self();
  }

  public T onV1CustomerSubscriptionCreated(
      EventNotificationCallback<V1CustomerSubscriptionCreatedEventNotification> callback) {
    this.register("v1.customer.subscription.created", callback);
    return self();
  }

  public T onV1CustomerSubscriptionDefaultPaymentMethodChanged(
      EventNotificationCallback<V1CustomerSubscriptionDefaultPaymentMethodChangedEventNotification>
          callback) {
    this.register("v1.customer.subscription.default_payment_method_changed", callback);
    return self();
  }

  public T onV1CustomerSubscriptionDeleted(
      EventNotificationCallback<V1CustomerSubscriptionDeletedEventNotification> callback) {
    this.register("v1.customer.subscription.deleted", callback);
    return self();
  }

  public T onV1CustomerSubscriptionIncomplete(
      EventNotificationCallback<V1CustomerSubscriptionIncompleteEventNotification> callback) {
    this.register("v1.customer.subscription.incomplete", callback);
    return self();
  }

  public T onV1CustomerSubscriptionIncompleteExpired(
      EventNotificationCallback<V1CustomerSubscriptionIncompleteExpiredEventNotification>
          callback) {
    this.register("v1.customer.subscription.incomplete_expired", callback);
    return self();
  }

  public T onV1CustomerSubscriptionItemAdded(
      EventNotificationCallback<V1CustomerSubscriptionItemAddedEventNotification> callback) {
    this.register("v1.customer.subscription.item_added", callback);
    return self();
  }

  public T onV1CustomerSubscriptionItemPriceChanged(
      EventNotificationCallback<V1CustomerSubscriptionItemPriceChangedEventNotification> callback) {
    this.register("v1.customer.subscription.item_price_changed", callback);
    return self();
  }

  public T onV1CustomerSubscriptionItemQuantityChanged(
      EventNotificationCallback<V1CustomerSubscriptionItemQuantityChangedEventNotification>
          callback) {
    this.register("v1.customer.subscription.item_quantity_changed", callback);
    return self();
  }

  public T onV1CustomerSubscriptionItemRemoved(
      EventNotificationCallback<V1CustomerSubscriptionItemRemovedEventNotification> callback) {
    this.register("v1.customer.subscription.item_removed", callback);
    return self();
  }

  public T onV1CustomerSubscriptionItemTaxRatesChanged(
      EventNotificationCallback<V1CustomerSubscriptionItemTaxRatesChangedEventNotification>
          callback) {
    this.register("v1.customer.subscription.item_tax_rates_changed", callback);
    return self();
  }

  public T onV1CustomerSubscriptionPastDue(
      EventNotificationCallback<V1CustomerSubscriptionPastDueEventNotification> callback) {
    this.register("v1.customer.subscription.past_due", callback);
    return self();
  }

  public T onV1CustomerSubscriptionPaused(
      EventNotificationCallback<V1CustomerSubscriptionPausedEventNotification> callback) {
    this.register("v1.customer.subscription.paused", callback);
    return self();
  }

  public T onV1CustomerSubscriptionPendingUpdateApplied(
      EventNotificationCallback<V1CustomerSubscriptionPendingUpdateAppliedEventNotification>
          callback) {
    this.register("v1.customer.subscription.pending_update_applied", callback);
    return self();
  }

  public T onV1CustomerSubscriptionPendingUpdateExpired(
      EventNotificationCallback<V1CustomerSubscriptionPendingUpdateExpiredEventNotification>
          callback) {
    this.register("v1.customer.subscription.pending_update_expired", callback);
    return self();
  }

  public T onV1CustomerSubscriptionResumed(
      EventNotificationCallback<V1CustomerSubscriptionResumedEventNotification> callback) {
    this.register("v1.customer.subscription.resumed", callback);
    return self();
  }

  public T onV1CustomerSubscriptionTrialEndChanged(
      EventNotificationCallback<V1CustomerSubscriptionTrialEndChangedEventNotification> callback) {
    this.register("v1.customer.subscription.trial_end_changed", callback);
    return self();
  }

  public T onV1CustomerSubscriptionTrialWillEnd(
      EventNotificationCallback<V1CustomerSubscriptionTrialWillEndEventNotification> callback) {
    this.register("v1.customer.subscription.trial_will_end", callback);
    return self();
  }

  public T onV1CustomerSubscriptionTrialing(
      EventNotificationCallback<V1CustomerSubscriptionTrialingEventNotification> callback) {
    this.register("v1.customer.subscription.trialing", callback);
    return self();
  }

  public T onV1CustomerSubscriptionUnpaid(
      EventNotificationCallback<V1CustomerSubscriptionUnpaidEventNotification> callback) {
    this.register("v1.customer.subscription.unpaid", callback);
    return self();
  }

  public T onV1CustomerSubscriptionUpdated(
      EventNotificationCallback<V1CustomerSubscriptionUpdatedEventNotification> callback) {
    this.register("v1.customer.subscription.updated", callback);
    return self();
  }

  public T onV1CustomerTaxExempt(
      EventNotificationCallback<V1CustomerTaxExemptEventNotification> callback) {
    this.register("v1.customer.tax_exempt", callback);
    return self();
  }

  public T onV1CustomerTaxExemptReverse(
      EventNotificationCallback<V1CustomerTaxExemptReverseEventNotification> callback) {
    this.register("v1.customer.tax_exempt_reverse", callback);
    return self();
  }

  public T onV1CustomerTaxIdCreated(
      EventNotificationCallback<V1CustomerTaxIdCreatedEventNotification> callback) {
    this.register("v1.customer.tax_id.created", callback);
    return self();
  }

  public T onV1CustomerTaxIdDeleted(
      EventNotificationCallback<V1CustomerTaxIdDeletedEventNotification> callback) {
    this.register("v1.customer.tax_id.deleted", callback);
    return self();
  }

  public T onV1CustomerTaxIdUnavailable(
      EventNotificationCallback<V1CustomerTaxIdUnavailableEventNotification> callback) {
    this.register("v1.customer.tax_id.unavailable", callback);
    return self();
  }

  public T onV1CustomerTaxIdUnverified(
      EventNotificationCallback<V1CustomerTaxIdUnverifiedEventNotification> callback) {
    this.register("v1.customer.tax_id.unverified", callback);
    return self();
  }

  public T onV1CustomerTaxIdUpdated(
      EventNotificationCallback<V1CustomerTaxIdUpdatedEventNotification> callback) {
    this.register("v1.customer.tax_id.updated", callback);
    return self();
  }

  public T onV1CustomerTaxIdVerified(
      EventNotificationCallback<V1CustomerTaxIdVerifiedEventNotification> callback) {
    this.register("v1.customer.tax_id.verified", callback);
    return self();
  }

  public T onV1CustomerUpdated(
      EventNotificationCallback<V1CustomerUpdatedEventNotification> callback) {
    this.register("v1.customer.updated", callback);
    return self();
  }

  public T onV1CustomerCashBalanceTransactionCreated(
      EventNotificationCallback<V1CustomerCashBalanceTransactionCreatedEventNotification>
          callback) {
    this.register("v1.customer_cash_balance_transaction.created", callback);
    return self();
  }

  public T onV1EntitlementsActiveEntitlementSummaryEntitlementAdded(
      EventNotificationCallback<
              V1EntitlementsActiveEntitlementSummaryEntitlementAddedEventNotification>
          callback) {
    this.register("v1.entitlements.active_entitlement_summary.entitlement_added", callback);
    return self();
  }

  public T onV1EntitlementsActiveEntitlementSummaryEntitlementRemoved(
      EventNotificationCallback<
              V1EntitlementsActiveEntitlementSummaryEntitlementRemovedEventNotification>
          callback) {
    this.register("v1.entitlements.active_entitlement_summary.entitlement_removed", callback);
    return self();
  }

  public T onV1EntitlementsActiveEntitlementSummaryUpdated(
      EventNotificationCallback<V1EntitlementsActiveEntitlementSummaryUpdatedEventNotification>
          callback) {
    this.register("v1.entitlements.active_entitlement_summary.updated", callback);
    return self();
  }

  public T onV1FileCreated(EventNotificationCallback<V1FileCreatedEventNotification> callback) {
    this.register("v1.file.created", callback);
    return self();
  }

  public T onV1FinancialConnectionsAccountAccountNumbersUpdated(
      EventNotificationCallback<V1FinancialConnectionsAccountAccountNumbersUpdatedEventNotification>
          callback) {
    this.register("v1.financial_connections.account.account_numbers_updated", callback);
    return self();
  }

  public T onV1FinancialConnectionsAccountBalanceRefreshFailed(
      EventNotificationCallback<V1FinancialConnectionsAccountBalanceRefreshFailedEventNotification>
          callback) {
    this.register("v1.financial_connections.account.balance_refresh_failed", callback);
    return self();
  }

  public T onV1FinancialConnectionsAccountBalanceRefreshSucceeded(
      EventNotificationCallback<
              V1FinancialConnectionsAccountBalanceRefreshSucceededEventNotification>
          callback) {
    this.register("v1.financial_connections.account.balance_refresh_succeeded", callback);
    return self();
  }

  public T onV1FinancialConnectionsAccountCreated(
      EventNotificationCallback<V1FinancialConnectionsAccountCreatedEventNotification> callback) {
    this.register("v1.financial_connections.account.created", callback);
    return self();
  }

  public T onV1FinancialConnectionsAccountDeactivated(
      EventNotificationCallback<V1FinancialConnectionsAccountDeactivatedEventNotification>
          callback) {
    this.register("v1.financial_connections.account.deactivated", callback);
    return self();
  }

  public T onV1FinancialConnectionsAccountDisconnected(
      EventNotificationCallback<V1FinancialConnectionsAccountDisconnectedEventNotification>
          callback) {
    this.register("v1.financial_connections.account.disconnected", callback);
    return self();
  }

  public T onV1FinancialConnectionsAccountExpectedDeactivationDateUpdated(
      EventNotificationCallback<
              V1FinancialConnectionsAccountExpectedDeactivationDateUpdatedEventNotification>
          callback) {
    this.register("v1.financial_connections.account.expected_deactivation_date_updated", callback);
    return self();
  }

  public T onV1FinancialConnectionsAccountInferredBalancesRefreshFailed(
      EventNotificationCallback<
              V1FinancialConnectionsAccountInferredBalancesRefreshFailedEventNotification>
          callback) {
    this.register("v1.financial_connections.account.inferred_balances_refresh_failed", callback);
    return self();
  }

  public T onV1FinancialConnectionsAccountInferredBalancesRefreshSucceeded(
      EventNotificationCallback<
              V1FinancialConnectionsAccountInferredBalancesRefreshSucceededEventNotification>
          callback) {
    this.register("v1.financial_connections.account.inferred_balances_refresh_succeeded", callback);
    return self();
  }

  public T onV1FinancialConnectionsAccountOwnershipRefreshFailed(
      EventNotificationCallback<
              V1FinancialConnectionsAccountOwnershipRefreshFailedEventNotification>
          callback) {
    this.register("v1.financial_connections.account.ownership_refresh_failed", callback);
    return self();
  }

  public T onV1FinancialConnectionsAccountOwnershipRefreshSucceeded(
      EventNotificationCallback<
              V1FinancialConnectionsAccountOwnershipRefreshSucceededEventNotification>
          callback) {
    this.register("v1.financial_connections.account.ownership_refresh_succeeded", callback);
    return self();
  }

  public T onV1FinancialConnectionsAccountReactivated(
      EventNotificationCallback<V1FinancialConnectionsAccountReactivatedEventNotification>
          callback) {
    this.register("v1.financial_connections.account.reactivated", callback);
    return self();
  }

  public T onV1FinancialConnectionsAccountRefreshedBalance(
      EventNotificationCallback<V1FinancialConnectionsAccountRefreshedBalanceEventNotification>
          callback) {
    this.register("v1.financial_connections.account.refreshed_balance", callback);
    return self();
  }

  public T onV1FinancialConnectionsAccountRefreshedOwnership(
      EventNotificationCallback<V1FinancialConnectionsAccountRefreshedOwnershipEventNotification>
          callback) {
    this.register("v1.financial_connections.account.refreshed_ownership", callback);
    return self();
  }

  public T onV1FinancialConnectionsAccountRefreshedTransactions(
      EventNotificationCallback<V1FinancialConnectionsAccountRefreshedTransactionsEventNotification>
          callback) {
    this.register("v1.financial_connections.account.refreshed_transactions", callback);
    return self();
  }

  public T onV1FinancialConnectionsAccountRiskIntelligenceRefreshFailed(
      EventNotificationCallback<
              V1FinancialConnectionsAccountRiskIntelligenceRefreshFailedEventNotification>
          callback) {
    this.register("v1.financial_connections.account.risk_intelligence_refresh_failed", callback);
    return self();
  }

  public T onV1FinancialConnectionsAccountRiskIntelligenceRefreshSucceeded(
      EventNotificationCallback<
              V1FinancialConnectionsAccountRiskIntelligenceRefreshSucceededEventNotification>
          callback) {
    this.register("v1.financial_connections.account.risk_intelligence_refresh_succeeded", callback);
    return self();
  }

  public T onV1FinancialConnectionsAccountSupportedPaymentMethodTypesUpdated(
      EventNotificationCallback<
              V1FinancialConnectionsAccountSupportedPaymentMethodTypesUpdatedEventNotification>
          callback) {
    this.register(
        "v1.financial_connections.account.supported_payment_method_types_updated", callback);
    return self();
  }

  public T onV1FinancialConnectionsAccountTransactionsRefreshFailed(
      EventNotificationCallback<
              V1FinancialConnectionsAccountTransactionsRefreshFailedEventNotification>
          callback) {
    this.register("v1.financial_connections.account.transactions_refresh_failed", callback);
    return self();
  }

  public T onV1FinancialConnectionsAccountTransactionsRefreshSucceeded(
      EventNotificationCallback<
              V1FinancialConnectionsAccountTransactionsRefreshSucceededEventNotification>
          callback) {
    this.register("v1.financial_connections.account.transactions_refresh_succeeded", callback);
    return self();
  }

  public T onV1FinancialConnectionsAccountUpcomingAccountNumberExpiry(
      EventNotificationCallback<
              V1FinancialConnectionsAccountUpcomingAccountNumberExpiryEventNotification>
          callback) {
    this.register("v1.financial_connections.account.upcoming_account_number_expiry", callback);
    return self();
  }

  public T onV1FinancialConnectionsAccountUpcomingDeactivation(
      EventNotificationCallback<V1FinancialConnectionsAccountUpcomingDeactivationEventNotification>
          callback) {
    this.register("v1.financial_connections.account.upcoming_deactivation", callback);
    return self();
  }

  public T onV1IdentityVerificationSessionCanceled(
      EventNotificationCallback<V1IdentityVerificationSessionCanceledEventNotification> callback) {
    this.register("v1.identity.verification_session.canceled", callback);
    return self();
  }

  public T onV1IdentityVerificationSessionCreated(
      EventNotificationCallback<V1IdentityVerificationSessionCreatedEventNotification> callback) {
    this.register("v1.identity.verification_session.created", callback);
    return self();
  }

  public T onV1IdentityVerificationSessionProcessing(
      EventNotificationCallback<V1IdentityVerificationSessionProcessingEventNotification>
          callback) {
    this.register("v1.identity.verification_session.processing", callback);
    return self();
  }

  public T onV1IdentityVerificationSessionRedacted(
      EventNotificationCallback<V1IdentityVerificationSessionRedactedEventNotification> callback) {
    this.register("v1.identity.verification_session.redacted", callback);
    return self();
  }

  public T onV1IdentityVerificationSessionRequiresInput(
      EventNotificationCallback<V1IdentityVerificationSessionRequiresInputEventNotification>
          callback) {
    this.register("v1.identity.verification_session.requires_input", callback);
    return self();
  }

  public T onV1IdentityVerificationSessionVerified(
      EventNotificationCallback<V1IdentityVerificationSessionVerifiedEventNotification> callback) {
    this.register("v1.identity.verification_session.verified", callback);
    return self();
  }

  public T onV1InvoiceCreated(
      EventNotificationCallback<V1InvoiceCreatedEventNotification> callback) {
    this.register("v1.invoice.created", callback);
    return self();
  }

  public T onV1InvoiceDeleted(
      EventNotificationCallback<V1InvoiceDeletedEventNotification> callback) {
    this.register("v1.invoice.deleted", callback);
    return self();
  }

  public T onV1InvoiceDiscountAdded(
      EventNotificationCallback<V1InvoiceDiscountAddedEventNotification> callback) {
    this.register("v1.invoice.discount_added", callback);
    return self();
  }

  public T onV1InvoiceDiscountRemoved(
      EventNotificationCallback<V1InvoiceDiscountRemovedEventNotification> callback) {
    this.register("v1.invoice.discount_removed", callback);
    return self();
  }

  public T onV1InvoiceFinalizationFailed(
      EventNotificationCallback<V1InvoiceFinalizationFailedEventNotification> callback) {
    this.register("v1.invoice.finalization_failed", callback);
    return self();
  }

  public T onV1InvoiceFinalized(
      EventNotificationCallback<V1InvoiceFinalizedEventNotification> callback) {
    this.register("v1.invoice.finalized", callback);
    return self();
  }

  public T onV1InvoiceLineItemAdded(
      EventNotificationCallback<V1InvoiceLineItemAddedEventNotification> callback) {
    this.register("v1.invoice.line_item_added", callback);
    return self();
  }

  public T onV1InvoiceLineItemPricingChanged(
      EventNotificationCallback<V1InvoiceLineItemPricingChangedEventNotification> callback) {
    this.register("v1.invoice.line_item_pricing_changed", callback);
    return self();
  }

  public T onV1InvoiceLineItemQuantityChanged(
      EventNotificationCallback<V1InvoiceLineItemQuantityChangedEventNotification> callback) {
    this.register("v1.invoice.line_item_quantity_changed", callback);
    return self();
  }

  public T onV1InvoiceLineItemRemoved(
      EventNotificationCallback<V1InvoiceLineItemRemovedEventNotification> callback) {
    this.register("v1.invoice.line_item_removed", callback);
    return self();
  }

  public T onV1InvoiceMarkedUncollectible(
      EventNotificationCallback<V1InvoiceMarkedUncollectibleEventNotification> callback) {
    this.register("v1.invoice.marked_uncollectible", callback);
    return self();
  }

  public T onV1InvoiceOverdue(
      EventNotificationCallback<V1InvoiceOverdueEventNotification> callback) {
    this.register("v1.invoice.overdue", callback);
    return self();
  }

  public T onV1InvoiceOverpaid(
      EventNotificationCallback<V1InvoiceOverpaidEventNotification> callback) {
    this.register("v1.invoice.overpaid", callback);
    return self();
  }

  public T onV1InvoicePaid(EventNotificationCallback<V1InvoicePaidEventNotification> callback) {
    this.register("v1.invoice.paid", callback);
    return self();
  }

  public T onV1InvoicePaymentActionRequired(
      EventNotificationCallback<V1InvoicePaymentActionRequiredEventNotification> callback) {
    this.register("v1.invoice.payment_action_required", callback);
    return self();
  }

  public T onV1InvoicePaymentAttemptRequired(
      EventNotificationCallback<V1InvoicePaymentAttemptRequiredEventNotification> callback) {
    this.register("v1.invoice.payment_attempt_required", callback);
    return self();
  }

  public T onV1InvoicePaymentFailed(
      EventNotificationCallback<V1InvoicePaymentFailedEventNotification> callback) {
    this.register("v1.invoice.payment_failed", callback);
    return self();
  }

  public T onV1InvoicePaymentSucceeded(
      EventNotificationCallback<V1InvoicePaymentSucceededEventNotification> callback) {
    this.register("v1.invoice.payment_succeeded", callback);
    return self();
  }

  public T onV1InvoiceSent(EventNotificationCallback<V1InvoiceSentEventNotification> callback) {
    this.register("v1.invoice.sent", callback);
    return self();
  }

  public T onV1InvoiceUpcoming(
      EventNotificationCallback<V1InvoiceUpcomingEventNotification> callback) {
    this.register("v1.invoice.upcoming", callback);
    return self();
  }

  public T onV1InvoiceUpdated(
      EventNotificationCallback<V1InvoiceUpdatedEventNotification> callback) {
    this.register("v1.invoice.updated", callback);
    return self();
  }

  public T onV1InvoiceVoided(EventNotificationCallback<V1InvoiceVoidedEventNotification> callback) {
    this.register("v1.invoice.voided", callback);
    return self();
  }

  public T onV1InvoiceWillBeDue(
      EventNotificationCallback<V1InvoiceWillBeDueEventNotification> callback) {
    this.register("v1.invoice.will_be_due", callback);
    return self();
  }

  public T onV1InvoicePaymentCanceled(
      EventNotificationCallback<V1InvoicePaymentCanceledEventNotification> callback) {
    this.register("v1.invoice_payment.canceled", callback);
    return self();
  }

  public T onV1InvoicePaymentOpen(
      EventNotificationCallback<V1InvoicePaymentOpenEventNotification> callback) {
    this.register("v1.invoice_payment.open", callback);
    return self();
  }

  public T onV1InvoicePaymentPaid(
      EventNotificationCallback<V1InvoicePaymentPaidEventNotification> callback) {
    this.register("v1.invoice_payment.paid", callback);
    return self();
  }

  public T onV1InvoiceitemAmountChanged(
      EventNotificationCallback<V1InvoiceitemAmountChangedEventNotification> callback) {
    this.register("v1.invoiceitem.amount_changed", callback);
    return self();
  }

  public T onV1InvoiceitemCreated(
      EventNotificationCallback<V1InvoiceitemCreatedEventNotification> callback) {
    this.register("v1.invoiceitem.created", callback);
    return self();
  }

  public T onV1InvoiceitemDeleted(
      EventNotificationCallback<V1InvoiceitemDeletedEventNotification> callback) {
    this.register("v1.invoiceitem.deleted", callback);
    return self();
  }

  public T onV1InvoiceitemDiscountAdded(
      EventNotificationCallback<V1InvoiceitemDiscountAddedEventNotification> callback) {
    this.register("v1.invoiceitem.discount_added", callback);
    return self();
  }

  public T onV1InvoiceitemDiscountRemoved(
      EventNotificationCallback<V1InvoiceitemDiscountRemovedEventNotification> callback) {
    this.register("v1.invoiceitem.discount_removed", callback);
    return self();
  }

  public T onV1IssuingAuthorizationClosed(
      EventNotificationCallback<V1IssuingAuthorizationClosedEventNotification> callback) {
    this.register("v1.issuing_authorization.closed", callback);
    return self();
  }

  public T onV1IssuingAuthorizationCreated(
      EventNotificationCallback<V1IssuingAuthorizationCreatedEventNotification> callback) {
    this.register("v1.issuing_authorization.created", callback);
    return self();
  }

  public T onV1IssuingAuthorizationExpired(
      EventNotificationCallback<V1IssuingAuthorizationExpiredEventNotification> callback) {
    this.register("v1.issuing_authorization.expired", callback);
    return self();
  }

  public T onV1IssuingAuthorizationReversed(
      EventNotificationCallback<V1IssuingAuthorizationReversedEventNotification> callback) {
    this.register("v1.issuing_authorization.reversed", callback);
    return self();
  }

  public T onV1IssuingAuthorizationUpdated(
      EventNotificationCallback<V1IssuingAuthorizationUpdatedEventNotification> callback) {
    this.register("v1.issuing_authorization.updated", callback);
    return self();
  }

  public T onV1IssuingCardActivated(
      EventNotificationCallback<V1IssuingCardActivatedEventNotification> callback) {
    this.register("v1.issuing_card.activated", callback);
    return self();
  }

  public T onV1IssuingCardCanceled(
      EventNotificationCallback<V1IssuingCardCanceledEventNotification> callback) {
    this.register("v1.issuing_card.canceled", callback);
    return self();
  }

  public T onV1IssuingCardCardDelivered(
      EventNotificationCallback<V1IssuingCardCardDeliveredEventNotification> callback) {
    this.register("v1.issuing_card.card_delivered", callback);
    return self();
  }

  public T onV1IssuingCardCardDeliveryFailed(
      EventNotificationCallback<V1IssuingCardCardDeliveryFailedEventNotification> callback) {
    this.register("v1.issuing_card.card_delivery_failed", callback);
    return self();
  }

  public T onV1IssuingCardCardReturned(
      EventNotificationCallback<V1IssuingCardCardReturnedEventNotification> callback) {
    this.register("v1.issuing_card.card_returned", callback);
    return self();
  }

  public T onV1IssuingCardCardShipped(
      EventNotificationCallback<V1IssuingCardCardShippedEventNotification> callback) {
    this.register("v1.issuing_card.card_shipped", callback);
    return self();
  }

  public T onV1IssuingCardCreated(
      EventNotificationCallback<V1IssuingCardCreatedEventNotification> callback) {
    this.register("v1.issuing_card.created", callback);
    return self();
  }

  public T onV1IssuingCardDeactivated(
      EventNotificationCallback<V1IssuingCardDeactivatedEventNotification> callback) {
    this.register("v1.issuing_card.deactivated", callback);
    return self();
  }

  public T onV1IssuingCardOfflinePinActive(
      EventNotificationCallback<V1IssuingCardOfflinePinActiveEventNotification> callback) {
    this.register("v1.issuing_card.offline_pin_active", callback);
    return self();
  }

  public T onV1IssuingCardOfflinePinBlocked(
      EventNotificationCallback<V1IssuingCardOfflinePinBlockedEventNotification> callback) {
    this.register("v1.issuing_card.offline_pin_blocked", callback);
    return self();
  }

  public T onV1IssuingCardOfflinePinUpdating(
      EventNotificationCallback<V1IssuingCardOfflinePinUpdatingEventNotification> callback) {
    this.register("v1.issuing_card.offline_pin_updating", callback);
    return self();
  }

  public T onV1IssuingCardOnlinePinActive(
      EventNotificationCallback<V1IssuingCardOnlinePinActiveEventNotification> callback) {
    this.register("v1.issuing_card.online_pin_active", callback);
    return self();
  }

  public T onV1IssuingCardOnlinePinBlocked(
      EventNotificationCallback<V1IssuingCardOnlinePinBlockedEventNotification> callback) {
    this.register("v1.issuing_card.online_pin_blocked", callback);
    return self();
  }

  public T onV1IssuingCardReplaced(
      EventNotificationCallback<V1IssuingCardReplacedEventNotification> callback) {
    this.register("v1.issuing_card.replaced", callback);
    return self();
  }

  public T onV1IssuingCardUpdated(
      EventNotificationCallback<V1IssuingCardUpdatedEventNotification> callback) {
    this.register("v1.issuing_card.updated", callback);
    return self();
  }

  public T onV1IssuingCardholderActivated(
      EventNotificationCallback<V1IssuingCardholderActivatedEventNotification> callback) {
    this.register("v1.issuing_cardholder.activated", callback);
    return self();
  }

  public T onV1IssuingCardholderBillingAddressChanged(
      EventNotificationCallback<V1IssuingCardholderBillingAddressChangedEventNotification>
          callback) {
    this.register("v1.issuing_cardholder.billing_address_changed", callback);
    return self();
  }

  public T onV1IssuingCardholderBlocked(
      EventNotificationCallback<V1IssuingCardholderBlockedEventNotification> callback) {
    this.register("v1.issuing_cardholder.blocked", callback);
    return self();
  }

  public T onV1IssuingCardholderCreated(
      EventNotificationCallback<V1IssuingCardholderCreatedEventNotification> callback) {
    this.register("v1.issuing_cardholder.created", callback);
    return self();
  }

  public T onV1IssuingCardholderDeactivated(
      EventNotificationCallback<V1IssuingCardholderDeactivatedEventNotification> callback) {
    this.register("v1.issuing_cardholder.deactivated", callback);
    return self();
  }

  public T onV1IssuingCardholderRequirementsChanged(
      EventNotificationCallback<V1IssuingCardholderRequirementsChangedEventNotification> callback) {
    this.register("v1.issuing_cardholder.requirements_changed", callback);
    return self();
  }

  public T onV1IssuingCardholderSpendingControlsChanged(
      EventNotificationCallback<V1IssuingCardholderSpendingControlsChangedEventNotification>
          callback) {
    this.register("v1.issuing_cardholder.spending_controls_changed", callback);
    return self();
  }

  public T onV1IssuingCardholderUpdated(
      EventNotificationCallback<V1IssuingCardholderUpdatedEventNotification> callback) {
    this.register("v1.issuing_cardholder.updated", callback);
    return self();
  }

  public T onV1IssuingDisputeClosed(
      EventNotificationCallback<V1IssuingDisputeClosedEventNotification> callback) {
    this.register("v1.issuing_dispute.closed", callback);
    return self();
  }

  public T onV1IssuingDisputeCreated(
      EventNotificationCallback<V1IssuingDisputeCreatedEventNotification> callback) {
    this.register("v1.issuing_dispute.created", callback);
    return self();
  }

  public T onV1IssuingDisputeExpired(
      EventNotificationCallback<V1IssuingDisputeExpiredEventNotification> callback) {
    this.register("v1.issuing_dispute.expired", callback);
    return self();
  }

  public T onV1IssuingDisputeFundsReinstated(
      EventNotificationCallback<V1IssuingDisputeFundsReinstatedEventNotification> callback) {
    this.register("v1.issuing_dispute.funds_reinstated", callback);
    return self();
  }

  public T onV1IssuingDisputeFundsRescinded(
      EventNotificationCallback<V1IssuingDisputeFundsRescindedEventNotification> callback) {
    this.register("v1.issuing_dispute.funds_rescinded", callback);
    return self();
  }

  public T onV1IssuingDisputeLost(
      EventNotificationCallback<V1IssuingDisputeLostEventNotification> callback) {
    this.register("v1.issuing_dispute.lost", callback);
    return self();
  }

  public T onV1IssuingDisputeSubmitted(
      EventNotificationCallback<V1IssuingDisputeSubmittedEventNotification> callback) {
    this.register("v1.issuing_dispute.submitted", callback);
    return self();
  }

  public T onV1IssuingDisputeUpdated(
      EventNotificationCallback<V1IssuingDisputeUpdatedEventNotification> callback) {
    this.register("v1.issuing_dispute.updated", callback);
    return self();
  }

  public T onV1IssuingDisputeWon(
      EventNotificationCallback<V1IssuingDisputeWonEventNotification> callback) {
    this.register("v1.issuing_dispute.won", callback);
    return self();
  }

  public T onV1IssuingPersonalizationDesignActivated(
      EventNotificationCallback<V1IssuingPersonalizationDesignActivatedEventNotification>
          callback) {
    this.register("v1.issuing_personalization_design.activated", callback);
    return self();
  }

  public T onV1IssuingPersonalizationDesignCreated(
      EventNotificationCallback<V1IssuingPersonalizationDesignCreatedEventNotification> callback) {
    this.register("v1.issuing_personalization_design.created", callback);
    return self();
  }

  public T onV1IssuingPersonalizationDesignDeactivated(
      EventNotificationCallback<V1IssuingPersonalizationDesignDeactivatedEventNotification>
          callback) {
    this.register("v1.issuing_personalization_design.deactivated", callback);
    return self();
  }

  public T onV1IssuingPersonalizationDesignRejected(
      EventNotificationCallback<V1IssuingPersonalizationDesignRejectedEventNotification> callback) {
    this.register("v1.issuing_personalization_design.rejected", callback);
    return self();
  }

  public T onV1IssuingPersonalizationDesignUpdated(
      EventNotificationCallback<V1IssuingPersonalizationDesignUpdatedEventNotification> callback) {
    this.register("v1.issuing_personalization_design.updated", callback);
    return self();
  }

  public T onV1IssuingTokenActivated(
      EventNotificationCallback<V1IssuingTokenActivatedEventNotification> callback) {
    this.register("v1.issuing_token.activated", callback);
    return self();
  }

  public T onV1IssuingTokenCreated(
      EventNotificationCallback<V1IssuingTokenCreatedEventNotification> callback) {
    this.register("v1.issuing_token.created", callback);
    return self();
  }

  public T onV1IssuingTokenDeleted(
      EventNotificationCallback<V1IssuingTokenDeletedEventNotification> callback) {
    this.register("v1.issuing_token.deleted", callback);
    return self();
  }

  public T onV1IssuingTokenMigrated(
      EventNotificationCallback<V1IssuingTokenMigratedEventNotification> callback) {
    this.register("v1.issuing_token.migrated", callback);
    return self();
  }

  public T onV1IssuingTokenSuspended(
      EventNotificationCallback<V1IssuingTokenSuspendedEventNotification> callback) {
    this.register("v1.issuing_token.suspended", callback);
    return self();
  }

  public T onV1IssuingTokenUpdated(
      EventNotificationCallback<V1IssuingTokenUpdatedEventNotification> callback) {
    this.register("v1.issuing_token.updated", callback);
    return self();
  }

  public T onV1IssuingTransactionCreated(
      EventNotificationCallback<V1IssuingTransactionCreatedEventNotification> callback) {
    this.register("v1.issuing_transaction.created", callback);
    return self();
  }

  public T onV1IssuingTransactionDisputeLinked(
      EventNotificationCallback<V1IssuingTransactionDisputeLinkedEventNotification> callback) {
    this.register("v1.issuing_transaction.dispute_linked", callback);
    return self();
  }

  public T onV1IssuingTransactionPurchaseDetailsReceiptUpdated(
      EventNotificationCallback<V1IssuingTransactionPurchaseDetailsReceiptUpdatedEventNotification>
          callback) {
    this.register("v1.issuing_transaction.purchase_details_receipt_updated", callback);
    return self();
  }

  public T onV1IssuingTransactionUpdated(
      EventNotificationCallback<V1IssuingTransactionUpdatedEventNotification> callback) {
    this.register("v1.issuing_transaction.updated", callback);
    return self();
  }

  public T onV1MandateActive(EventNotificationCallback<V1MandateActiveEventNotification> callback) {
    this.register("v1.mandate.active", callback);
    return self();
  }

  public T onV1MandateInactive(
      EventNotificationCallback<V1MandateInactiveEventNotification> callback) {
    this.register("v1.mandate.inactive", callback);
    return self();
  }

  public T onV1MandatePending(
      EventNotificationCallback<V1MandatePendingEventNotification> callback) {
    this.register("v1.mandate.pending", callback);
    return self();
  }

  public T onV1MandateUpdated(
      EventNotificationCallback<V1MandateUpdatedEventNotification> callback) {
    this.register("v1.mandate.updated", callback);
    return self();
  }

  public T onV1PaymentAttemptRecordEntryAnomalousGuaranteed(
      EventNotificationCallback<V1PaymentAttemptRecordEntryAnomalousGuaranteedEventNotification>
          callback) {
    this.register("v1.payment_attempt_record_entry.anomalous_guaranteed", callback);
    return self();
  }

  public T onV1PaymentAttemptRecordEntryAuthenticated(
      EventNotificationCallback<V1PaymentAttemptRecordEntryAuthenticatedEventNotification>
          callback) {
    this.register("v1.payment_attempt_record_entry.authenticated", callback);
    return self();
  }

  public T onV1PaymentAttemptRecordEntryAuthorized(
      EventNotificationCallback<V1PaymentAttemptRecordEntryAuthorizedEventNotification> callback) {
    this.register("v1.payment_attempt_record_entry.authorized", callback);
    return self();
  }

  public T onV1PaymentAttemptRecordEntryCanceled(
      EventNotificationCallback<V1PaymentAttemptRecordEntryCanceledEventNotification> callback) {
    this.register("v1.payment_attempt_record_entry.canceled", callback);
    return self();
  }

  public T onV1PaymentAttemptRecordEntryCaptureInitiated(
      EventNotificationCallback<V1PaymentAttemptRecordEntryCaptureInitiatedEventNotification>
          callback) {
    this.register("v1.payment_attempt_record_entry.capture_initiated", callback);
    return self();
  }

  public T onV1PaymentAttemptRecordEntryCaptureSettled(
      EventNotificationCallback<V1PaymentAttemptRecordEntryCaptureSettledEventNotification>
          callback) {
    this.register("v1.payment_attempt_record_entry.capture_settled", callback);
    return self();
  }

  public T onV1PaymentAttemptRecordEntryFailed(
      EventNotificationCallback<V1PaymentAttemptRecordEntryFailedEventNotification> callback) {
    this.register("v1.payment_attempt_record_entry.failed", callback);
    return self();
  }

  public T onV1PaymentAttemptRecordEntryGuaranteed(
      EventNotificationCallback<V1PaymentAttemptRecordEntryGuaranteedEventNotification> callback) {
    this.register("v1.payment_attempt_record_entry.guaranteed", callback);
    return self();
  }

  public T onV1PaymentAttemptRecordEntryInitiated(
      EventNotificationCallback<V1PaymentAttemptRecordEntryInitiatedEventNotification> callback) {
    this.register("v1.payment_attempt_record_entry.initiated", callback);
    return self();
  }

  public T onV1PaymentAttemptRecordEntryRefundFailed(
      EventNotificationCallback<V1PaymentAttemptRecordEntryRefundFailedEventNotification>
          callback) {
    this.register("v1.payment_attempt_record_entry.refund_failed", callback);
    return self();
  }

  public T onV1PaymentAttemptRecordEntryRefundInitiated(
      EventNotificationCallback<V1PaymentAttemptRecordEntryRefundInitiatedEventNotification>
          callback) {
    this.register("v1.payment_attempt_record_entry.refund_initiated", callback);
    return self();
  }

  public T onV1PaymentAttemptRecordEntryRefunded(
      EventNotificationCallback<V1PaymentAttemptRecordEntryRefundedEventNotification> callback) {
    this.register("v1.payment_attempt_record_entry.refunded", callback);
    return self();
  }

  public T onV1PaymentIntentAmountCapturableUpdated(
      EventNotificationCallback<V1PaymentIntentAmountCapturableUpdatedEventNotification> callback) {
    this.register("v1.payment_intent.amount_capturable_updated", callback);
    return self();
  }

  public T onV1PaymentIntentCanceled(
      EventNotificationCallback<V1PaymentIntentCanceledEventNotification> callback) {
    this.register("v1.payment_intent.canceled", callback);
    return self();
  }

  public T onV1PaymentIntentCreated(
      EventNotificationCallback<V1PaymentIntentCreatedEventNotification> callback) {
    this.register("v1.payment_intent.created", callback);
    return self();
  }

  public T onV1PaymentIntentPartiallyFunded(
      EventNotificationCallback<V1PaymentIntentPartiallyFundedEventNotification> callback) {
    this.register("v1.payment_intent.partially_funded", callback);
    return self();
  }

  public T onV1PaymentIntentPaymentFailed(
      EventNotificationCallback<V1PaymentIntentPaymentFailedEventNotification> callback) {
    this.register("v1.payment_intent.payment_failed", callback);
    return self();
  }

  public T onV1PaymentIntentProcessing(
      EventNotificationCallback<V1PaymentIntentProcessingEventNotification> callback) {
    this.register("v1.payment_intent.processing", callback);
    return self();
  }

  public T onV1PaymentIntentRequiresAction(
      EventNotificationCallback<V1PaymentIntentRequiresActionEventNotification> callback) {
    this.register("v1.payment_intent.requires_action", callback);
    return self();
  }

  public T onV1PaymentIntentRequiresCapture(
      EventNotificationCallback<V1PaymentIntentRequiresCaptureEventNotification> callback) {
    this.register("v1.payment_intent.requires_capture", callback);
    return self();
  }

  public T onV1PaymentIntentRequiresReauthorization(
      EventNotificationCallback<V1PaymentIntentRequiresReauthorizationEventNotification> callback) {
    this.register("v1.payment_intent.requires_reauthorization", callback);
    return self();
  }

  public T onV1PaymentIntentSucceeded(
      EventNotificationCallback<V1PaymentIntentSucceededEventNotification> callback) {
    this.register("v1.payment_intent.succeeded", callback);
    return self();
  }

  public T onV1PaymentLinkActivated(
      EventNotificationCallback<V1PaymentLinkActivatedEventNotification> callback) {
    this.register("v1.payment_link.activated", callback);
    return self();
  }

  public T onV1PaymentLinkCreated(
      EventNotificationCallback<V1PaymentLinkCreatedEventNotification> callback) {
    this.register("v1.payment_link.created", callback);
    return self();
  }

  public T onV1PaymentLinkDeactivated(
      EventNotificationCallback<V1PaymentLinkDeactivatedEventNotification> callback) {
    this.register("v1.payment_link.deactivated", callback);
    return self();
  }

  public T onV1PaymentLinkUpdated(
      EventNotificationCallback<V1PaymentLinkUpdatedEventNotification> callback) {
    this.register("v1.payment_link.updated", callback);
    return self();
  }

  public T onV1PaymentMethodAllowRedisplayChanged(
      EventNotificationCallback<V1PaymentMethodAllowRedisplayChangedEventNotification> callback) {
    this.register("v1.payment_method.allow_redisplay_changed", callback);
    return self();
  }

  public T onV1PaymentMethodAttached(
      EventNotificationCallback<V1PaymentMethodAttachedEventNotification> callback) {
    this.register("v1.payment_method.attached", callback);
    return self();
  }

  public T onV1PaymentMethodAutomaticallyUpdated(
      EventNotificationCallback<V1PaymentMethodAutomaticallyUpdatedEventNotification> callback) {
    this.register("v1.payment_method.automatically_updated", callback);
    return self();
  }

  public T onV1PaymentMethodCreated(
      EventNotificationCallback<V1PaymentMethodCreatedEventNotification> callback) {
    this.register("v1.payment_method.created", callback);
    return self();
  }

  public T onV1PaymentMethodDetached(
      EventNotificationCallback<V1PaymentMethodDetachedEventNotification> callback) {
    this.register("v1.payment_method.detached", callback);
    return self();
  }

  public T onV1PaymentMethodUpdated(
      EventNotificationCallback<V1PaymentMethodUpdatedEventNotification> callback) {
    this.register("v1.payment_method.updated", callback);
    return self();
  }

  public T onV1PayoutCanceled(
      EventNotificationCallback<V1PayoutCanceledEventNotification> callback) {
    this.register("v1.payout.canceled", callback);
    return self();
  }

  public T onV1PayoutCreated(EventNotificationCallback<V1PayoutCreatedEventNotification> callback) {
    this.register("v1.payout.created", callback);
    return self();
  }

  public T onV1PayoutFailed(EventNotificationCallback<V1PayoutFailedEventNotification> callback) {
    this.register("v1.payout.failed", callback);
    return self();
  }

  public T onV1PayoutInTransit(
      EventNotificationCallback<V1PayoutInTransitEventNotification> callback) {
    this.register("v1.payout.in_transit", callback);
    return self();
  }

  public T onV1PayoutPaid(EventNotificationCallback<V1PayoutPaidEventNotification> callback) {
    this.register("v1.payout.paid", callback);
    return self();
  }

  public T onV1PayoutReconciliationCompleted(
      EventNotificationCallback<V1PayoutReconciliationCompletedEventNotification> callback) {
    this.register("v1.payout.reconciliation_completed", callback);
    return self();
  }

  public T onV1PayoutUpdated(EventNotificationCallback<V1PayoutUpdatedEventNotification> callback) {
    this.register("v1.payout.updated", callback);
    return self();
  }

  public T onV1PersonAddressChanged(
      EventNotificationCallback<V1PersonAddressChangedEventNotification> callback) {
    this.register("v1.person.address_changed", callback);
    return self();
  }

  public T onV1PersonCreated(EventNotificationCallback<V1PersonCreatedEventNotification> callback) {
    this.register("v1.person.created", callback);
    return self();
  }

  public T onV1PersonDeleted(EventNotificationCallback<V1PersonDeletedEventNotification> callback) {
    this.register("v1.person.deleted", callback);
    return self();
  }

  public T onV1PersonIdNumberChanged(
      EventNotificationCallback<V1PersonIdNumberChangedEventNotification> callback) {
    this.register("v1.person.id_number_changed", callback);
    return self();
  }

  public T onV1PersonRelationshipChanged(
      EventNotificationCallback<V1PersonRelationshipChangedEventNotification> callback) {
    this.register("v1.person.relationship_changed", callback);
    return self();
  }

  public T onV1PersonRequirementsChanged(
      EventNotificationCallback<V1PersonRequirementsChangedEventNotification> callback) {
    this.register("v1.person.requirements_changed", callback);
    return self();
  }

  public T onV1PersonUpdated(EventNotificationCallback<V1PersonUpdatedEventNotification> callback) {
    this.register("v1.person.updated", callback);
    return self();
  }

  public T onV1PlanCreated(EventNotificationCallback<V1PlanCreatedEventNotification> callback) {
    this.register("v1.plan.created", callback);
    return self();
  }

  public T onV1PlanDeleted(EventNotificationCallback<V1PlanDeletedEventNotification> callback) {
    this.register("v1.plan.deleted", callback);
    return self();
  }

  public T onV1PlanUpdated(EventNotificationCallback<V1PlanUpdatedEventNotification> callback) {
    this.register("v1.plan.updated", callback);
    return self();
  }

  public T onV1PriceActivated(
      EventNotificationCallback<V1PriceActivatedEventNotification> callback) {
    this.register("v1.price.activated", callback);
    return self();
  }

  public T onV1PriceCreated(EventNotificationCallback<V1PriceCreatedEventNotification> callback) {
    this.register("v1.price.created", callback);
    return self();
  }

  public T onV1PriceDeactivated(
      EventNotificationCallback<V1PriceDeactivatedEventNotification> callback) {
    this.register("v1.price.deactivated", callback);
    return self();
  }

  public T onV1PriceDeleted(EventNotificationCallback<V1PriceDeletedEventNotification> callback) {
    this.register("v1.price.deleted", callback);
    return self();
  }

  public T onV1PriceLookupKeyChanged(
      EventNotificationCallback<V1PriceLookupKeyChangedEventNotification> callback) {
    this.register("v1.price.lookup_key_changed", callback);
    return self();
  }

  public T onV1PriceTaxBehaviorChanged(
      EventNotificationCallback<V1PriceTaxBehaviorChangedEventNotification> callback) {
    this.register("v1.price.tax_behavior_changed", callback);
    return self();
  }

  public T onV1PriceUpdated(EventNotificationCallback<V1PriceUpdatedEventNotification> callback) {
    this.register("v1.price.updated", callback);
    return self();
  }

  public T onV1ProductActivated(
      EventNotificationCallback<V1ProductActivatedEventNotification> callback) {
    this.register("v1.product.activated", callback);
    return self();
  }

  public T onV1ProductCreated(
      EventNotificationCallback<V1ProductCreatedEventNotification> callback) {
    this.register("v1.product.created", callback);
    return self();
  }

  public T onV1ProductDeactivated(
      EventNotificationCallback<V1ProductDeactivatedEventNotification> callback) {
    this.register("v1.product.deactivated", callback);
    return self();
  }

  public T onV1ProductDefaultPriceChanged(
      EventNotificationCallback<V1ProductDefaultPriceChangedEventNotification> callback) {
    this.register("v1.product.default_price_changed", callback);
    return self();
  }

  public T onV1ProductDeleted(
      EventNotificationCallback<V1ProductDeletedEventNotification> callback) {
    this.register("v1.product.deleted", callback);
    return self();
  }

  public T onV1ProductTaxCodeChanged(
      EventNotificationCallback<V1ProductTaxCodeChangedEventNotification> callback) {
    this.register("v1.product.tax_code_changed", callback);
    return self();
  }

  public T onV1ProductUpdated(
      EventNotificationCallback<V1ProductUpdatedEventNotification> callback) {
    this.register("v1.product.updated", callback);
    return self();
  }

  public T onV1PromotionCodeCreated(
      EventNotificationCallback<V1PromotionCodeCreatedEventNotification> callback) {
    this.register("v1.promotion_code.created", callback);
    return self();
  }

  public T onV1PromotionCodeFullyRedeemed(
      EventNotificationCallback<V1PromotionCodeFullyRedeemedEventNotification> callback) {
    this.register("v1.promotion_code.fully_redeemed", callback);
    return self();
  }

  public T onV1PromotionCodeUpdated(
      EventNotificationCallback<V1PromotionCodeUpdatedEventNotification> callback) {
    this.register("v1.promotion_code.updated", callback);
    return self();
  }

  public T onV1QuoteAccepted(EventNotificationCallback<V1QuoteAcceptedEventNotification> callback) {
    this.register("v1.quote.accepted", callback);
    return self();
  }

  public T onV1QuoteCanceled(EventNotificationCallback<V1QuoteCanceledEventNotification> callback) {
    this.register("v1.quote.canceled", callback);
    return self();
  }

  public T onV1QuoteCreated(EventNotificationCallback<V1QuoteCreatedEventNotification> callback) {
    this.register("v1.quote.created", callback);
    return self();
  }

  public T onV1QuoteFinalized(
      EventNotificationCallback<V1QuoteFinalizedEventNotification> callback) {
    this.register("v1.quote.finalized", callback);
    return self();
  }

  public T onV1RadarEarlyFraudWarningActionableChanged(
      EventNotificationCallback<V1RadarEarlyFraudWarningActionableChangedEventNotification>
          callback) {
    this.register("v1.radar.early_fraud_warning.actionable_changed", callback);
    return self();
  }

  public T onV1RadarEarlyFraudWarningCreated(
      EventNotificationCallback<V1RadarEarlyFraudWarningCreatedEventNotification> callback) {
    this.register("v1.radar.early_fraud_warning.created", callback);
    return self();
  }

  public T onV1RadarEarlyFraudWarningUpdated(
      EventNotificationCallback<V1RadarEarlyFraudWarningUpdatedEventNotification> callback) {
    this.register("v1.radar.early_fraud_warning.updated", callback);
    return self();
  }

  public T onV1RefundCanceled(
      EventNotificationCallback<V1RefundCanceledEventNotification> callback) {
    this.register("v1.refund.canceled", callback);
    return self();
  }

  public T onV1RefundCreated(EventNotificationCallback<V1RefundCreatedEventNotification> callback) {
    this.register("v1.refund.created", callback);
    return self();
  }

  public T onV1RefundFailed(EventNotificationCallback<V1RefundFailedEventNotification> callback) {
    this.register("v1.refund.failed", callback);
    return self();
  }

  public T onV1RefundPending(EventNotificationCallback<V1RefundPendingEventNotification> callback) {
    this.register("v1.refund.pending", callback);
    return self();
  }

  public T onV1RefundRequiresAction(
      EventNotificationCallback<V1RefundRequiresActionEventNotification> callback) {
    this.register("v1.refund.requires_action", callback);
    return self();
  }

  public T onV1RefundSucceeded(
      EventNotificationCallback<V1RefundSucceededEventNotification> callback) {
    this.register("v1.refund.succeeded", callback);
    return self();
  }

  public T onV1RefundUpdated(EventNotificationCallback<V1RefundUpdatedEventNotification> callback) {
    this.register("v1.refund.updated", callback);
    return self();
  }

  public T onV1ReportingReportTypeDataAvailable(
      EventNotificationCallback<V1ReportingReportTypeDataAvailableEventNotification> callback) {
    this.register("v1.reporting.report_type.data_available", callback);
    return self();
  }

  public T onV1ReserveHoldReleaseScheduleChanged(
      EventNotificationCallback<V1ReserveHoldReleaseScheduleChangedEventNotification> callback) {
    this.register("v1.reserve.hold.release_schedule_changed", callback);
    return self();
  }

  public T onV1ReservePlanPercentChanged(
      EventNotificationCallback<V1ReservePlanPercentChangedEventNotification> callback) {
    this.register("v1.reserve.plan.percent_changed", callback);
    return self();
  }

  public T onV1ReviewApproved(
      EventNotificationCallback<V1ReviewApprovedEventNotification> callback) {
    this.register("v1.review.approved", callback);
    return self();
  }

  public T onV1ReviewClosed(EventNotificationCallback<V1ReviewClosedEventNotification> callback) {
    this.register("v1.review.closed", callback);
    return self();
  }

  public T onV1ReviewOpened(EventNotificationCallback<V1ReviewOpenedEventNotification> callback) {
    this.register("v1.review.opened", callback);
    return self();
  }

  public T onV1SetupIntentCanceled(
      EventNotificationCallback<V1SetupIntentCanceledEventNotification> callback) {
    this.register("v1.setup_intent.canceled", callback);
    return self();
  }

  public T onV1SetupIntentCreated(
      EventNotificationCallback<V1SetupIntentCreatedEventNotification> callback) {
    this.register("v1.setup_intent.created", callback);
    return self();
  }

  public T onV1SetupIntentProcessing(
      EventNotificationCallback<V1SetupIntentProcessingEventNotification> callback) {
    this.register("v1.setup_intent.processing", callback);
    return self();
  }

  public T onV1SetupIntentRequiresAction(
      EventNotificationCallback<V1SetupIntentRequiresActionEventNotification> callback) {
    this.register("v1.setup_intent.requires_action", callback);
    return self();
  }

  public T onV1SetupIntentRequiresConfirmation(
      EventNotificationCallback<V1SetupIntentRequiresConfirmationEventNotification> callback) {
    this.register("v1.setup_intent.requires_confirmation", callback);
    return self();
  }

  public T onV1SetupIntentRequiresPaymentMethod(
      EventNotificationCallback<V1SetupIntentRequiresPaymentMethodEventNotification> callback) {
    this.register("v1.setup_intent.requires_payment_method", callback);
    return self();
  }

  public T onV1SetupIntentSetupFailed(
      EventNotificationCallback<V1SetupIntentSetupFailedEventNotification> callback) {
    this.register("v1.setup_intent.setup_failed", callback);
    return self();
  }

  public T onV1SetupIntentSucceeded(
      EventNotificationCallback<V1SetupIntentSucceededEventNotification> callback) {
    this.register("v1.setup_intent.succeeded", callback);
    return self();
  }

  public T onV1SigmaScheduledQueryRunCreated(
      EventNotificationCallback<V1SigmaScheduledQueryRunCreatedEventNotification> callback) {
    this.register("v1.sigma.scheduled_query_run.created", callback);
    return self();
  }

  public T onV1SourceCanceled(
      EventNotificationCallback<V1SourceCanceledEventNotification> callback) {
    this.register("v1.source.canceled", callback);
    return self();
  }

  public T onV1SourceChargeable(
      EventNotificationCallback<V1SourceChargeableEventNotification> callback) {
    this.register("v1.source.chargeable", callback);
    return self();
  }

  public T onV1SourceConsumed(
      EventNotificationCallback<V1SourceConsumedEventNotification> callback) {
    this.register("v1.source.consumed", callback);
    return self();
  }

  public T onV1SourceFailed(EventNotificationCallback<V1SourceFailedEventNotification> callback) {
    this.register("v1.source.failed", callback);
    return self();
  }

  public T onV1SourceMandateNotificationPending(
      EventNotificationCallback<V1SourceMandateNotificationPendingEventNotification> callback) {
    this.register("v1.source.mandate_notification.pending", callback);
    return self();
  }

  public T onV1SourceMandateNotificationSubmitted(
      EventNotificationCallback<V1SourceMandateNotificationSubmittedEventNotification> callback) {
    this.register("v1.source.mandate_notification.submitted", callback);
    return self();
  }

  public T onV1SourceMandateRevoked(
      EventNotificationCallback<V1SourceMandateRevokedEventNotification> callback) {
    this.register("v1.source.mandate_revoked", callback);
    return self();
  }

  public T onV1SourcePending(EventNotificationCallback<V1SourcePendingEventNotification> callback) {
    this.register("v1.source.pending", callback);
    return self();
  }

  public T onV1SourceRefundAttributesRequired(
      EventNotificationCallback<V1SourceRefundAttributesRequiredEventNotification> callback) {
    this.register("v1.source.refund_attributes_required", callback);
    return self();
  }

  public T onV1SourceTransactionFailed(
      EventNotificationCallback<V1SourceTransactionFailedEventNotification> callback) {
    this.register("v1.source.transaction.failed", callback);
    return self();
  }

  public T onV1SourceTransactionPending(
      EventNotificationCallback<V1SourceTransactionPendingEventNotification> callback) {
    this.register("v1.source.transaction.pending", callback);
    return self();
  }

  public T onV1SourceTransactionSucceeded(
      EventNotificationCallback<V1SourceTransactionSucceededEventNotification> callback) {
    this.register("v1.source.transaction.succeeded", callback);
    return self();
  }

  public T onV1SubscriptionScheduleAborted(
      EventNotificationCallback<V1SubscriptionScheduleAbortedEventNotification> callback) {
    this.register("v1.subscription_schedule.aborted", callback);
    return self();
  }

  public T onV1SubscriptionScheduleCanceled(
      EventNotificationCallback<V1SubscriptionScheduleCanceledEventNotification> callback) {
    this.register("v1.subscription_schedule.canceled", callback);
    return self();
  }

  public T onV1SubscriptionScheduleCompleted(
      EventNotificationCallback<V1SubscriptionScheduleCompletedEventNotification> callback) {
    this.register("v1.subscription_schedule.completed", callback);
    return self();
  }

  public T onV1SubscriptionScheduleCreated(
      EventNotificationCallback<V1SubscriptionScheduleCreatedEventNotification> callback) {
    this.register("v1.subscription_schedule.created", callback);
    return self();
  }

  public T onV1SubscriptionScheduleExpiring(
      EventNotificationCallback<V1SubscriptionScheduleExpiringEventNotification> callback) {
    this.register("v1.subscription_schedule.expiring", callback);
    return self();
  }

  public T onV1SubscriptionSchedulePhaseAdded(
      EventNotificationCallback<V1SubscriptionSchedulePhaseAddedEventNotification> callback) {
    this.register("v1.subscription_schedule.phase_added", callback);
    return self();
  }

  public T onV1SubscriptionSchedulePhaseDefaultTaxRatesChanged(
      EventNotificationCallback<V1SubscriptionSchedulePhaseDefaultTaxRatesChangedEventNotification>
          callback) {
    this.register("v1.subscription_schedule.phase_default_tax_rates_changed", callback);
    return self();
  }

  public T onV1SubscriptionSchedulePhaseEndDateChanged(
      EventNotificationCallback<V1SubscriptionSchedulePhaseEndDateChangedEventNotification>
          callback) {
    this.register("v1.subscription_schedule.phase_end_date_changed", callback);
    return self();
  }

  public T onV1SubscriptionSchedulePhaseRemoved(
      EventNotificationCallback<V1SubscriptionSchedulePhaseRemovedEventNotification> callback) {
    this.register("v1.subscription_schedule.phase_removed", callback);
    return self();
  }

  public T onV1SubscriptionSchedulePhaseStarted(
      EventNotificationCallback<V1SubscriptionSchedulePhaseStartedEventNotification> callback) {
    this.register("v1.subscription_schedule.phase_started", callback);
    return self();
  }

  public T onV1SubscriptionSchedulePhaseTrialEndChanged(
      EventNotificationCallback<V1SubscriptionSchedulePhaseTrialEndChangedEventNotification>
          callback) {
    this.register("v1.subscription_schedule.phase_trial_end_changed", callback);
    return self();
  }

  public T onV1SubscriptionScheduleReleased(
      EventNotificationCallback<V1SubscriptionScheduleReleasedEventNotification> callback) {
    this.register("v1.subscription_schedule.released", callback);
    return self();
  }

  public T onV1SubscriptionScheduleUpdated(
      EventNotificationCallback<V1SubscriptionScheduleUpdatedEventNotification> callback) {
    this.register("v1.subscription_schedule.updated", callback);
    return self();
  }

  public T onV1TaxSettingsActive(
      EventNotificationCallback<V1TaxSettingsActiveEventNotification> callback) {
    this.register("v1.tax.settings.active", callback);
    return self();
  }

  public T onV1TaxSettingsPending(
      EventNotificationCallback<V1TaxSettingsPendingEventNotification> callback) {
    this.register("v1.tax.settings.pending", callback);
    return self();
  }

  public T onV1TaxSettingsUpdated(
      EventNotificationCallback<V1TaxSettingsUpdatedEventNotification> callback) {
    this.register("v1.tax.settings.updated", callback);
    return self();
  }

  public T onV1TaxRateActivated(
      EventNotificationCallback<V1TaxRateActivatedEventNotification> callback) {
    this.register("v1.tax_rate.activated", callback);
    return self();
  }

  public T onV1TaxRateCreated(
      EventNotificationCallback<V1TaxRateCreatedEventNotification> callback) {
    this.register("v1.tax_rate.created", callback);
    return self();
  }

  public T onV1TaxRateDeactivated(
      EventNotificationCallback<V1TaxRateDeactivatedEventNotification> callback) {
    this.register("v1.tax_rate.deactivated", callback);
    return self();
  }

  public T onV1TaxRateUpdated(
      EventNotificationCallback<V1TaxRateUpdatedEventNotification> callback) {
    this.register("v1.tax_rate.updated", callback);
    return self();
  }

  public T onV1TerminalReaderActionFailed(
      EventNotificationCallback<V1TerminalReaderActionFailedEventNotification> callback) {
    this.register("v1.terminal.reader.action_failed", callback);
    return self();
  }

  public T onV1TerminalReaderActionSucceeded(
      EventNotificationCallback<V1TerminalReaderActionSucceededEventNotification> callback) {
    this.register("v1.terminal.reader.action_succeeded", callback);
    return self();
  }

  public T onV1TerminalReaderActionUpdated(
      EventNotificationCallback<V1TerminalReaderActionUpdatedEventNotification> callback) {
    this.register("v1.terminal.reader.action_updated", callback);
    return self();
  }

  public T onV1TestHelpersTestClockAdvancing(
      EventNotificationCallback<V1TestHelpersTestClockAdvancingEventNotification> callback) {
    this.register("v1.test_helpers.test_clock.advancing", callback);
    return self();
  }

  public T onV1TestHelpersTestClockCreated(
      EventNotificationCallback<V1TestHelpersTestClockCreatedEventNotification> callback) {
    this.register("v1.test_helpers.test_clock.created", callback);
    return self();
  }

  public T onV1TestHelpersTestClockDeleted(
      EventNotificationCallback<V1TestHelpersTestClockDeletedEventNotification> callback) {
    this.register("v1.test_helpers.test_clock.deleted", callback);
    return self();
  }

  public T onV1TestHelpersTestClockInternalFailure(
      EventNotificationCallback<V1TestHelpersTestClockInternalFailureEventNotification> callback) {
    this.register("v1.test_helpers.test_clock.internal_failure", callback);
    return self();
  }

  public T onV1TestHelpersTestClockReady(
      EventNotificationCallback<V1TestHelpersTestClockReadyEventNotification> callback) {
    this.register("v1.test_helpers.test_clock.ready", callback);
    return self();
  }

  public T onV1TopupCanceled(EventNotificationCallback<V1TopupCanceledEventNotification> callback) {
    this.register("v1.topup.canceled", callback);
    return self();
  }

  public T onV1TopupCreated(EventNotificationCallback<V1TopupCreatedEventNotification> callback) {
    this.register("v1.topup.created", callback);
    return self();
  }

  public T onV1TopupFailed(EventNotificationCallback<V1TopupFailedEventNotification> callback) {
    this.register("v1.topup.failed", callback);
    return self();
  }

  public T onV1TopupReversed(EventNotificationCallback<V1TopupReversedEventNotification> callback) {
    this.register("v1.topup.reversed", callback);
    return self();
  }

  public T onV1TopupSucceeded(
      EventNotificationCallback<V1TopupSucceededEventNotification> callback) {
    this.register("v1.topup.succeeded", callback);
    return self();
  }

  public T onV1TransferCreated(
      EventNotificationCallback<V1TransferCreatedEventNotification> callback) {
    this.register("v1.transfer.created", callback);
    return self();
  }

  public T onV1TransferReversed(
      EventNotificationCallback<V1TransferReversedEventNotification> callback) {
    this.register("v1.transfer.reversed", callback);
    return self();
  }

  public T onV1TransferUpdated(
      EventNotificationCallback<V1TransferUpdatedEventNotification> callback) {
    this.register("v1.transfer.updated", callback);
    return self();
  }

  public T onV1TreasuryReceivedDebitFailed(
      EventNotificationCallback<V1TreasuryReceivedDebitFailedEventNotification> callback) {
    this.register("v1.treasury.received_debit.failed", callback);
    return self();
  }

  public T onV1TreasuryReceivedDebitSucceeded(
      EventNotificationCallback<V1TreasuryReceivedDebitSucceededEventNotification> callback) {
    this.register("v1.treasury.received_debit.succeeded", callback);
    return self();
  }

  public T onV2CommerceProductCatalogImportsFailed(
      EventNotificationCallback<V2CommerceProductCatalogImportsFailedEventNotification> callback) {
    this.register("v2.commerce.product_catalog.imports.failed", callback);
    return self();
  }

  public T onV2CommerceProductCatalogImportsProcessing(
      EventNotificationCallback<V2CommerceProductCatalogImportsProcessingEventNotification>
          callback) {
    this.register("v2.commerce.product_catalog.imports.processing", callback);
    return self();
  }

  public T onV2CommerceProductCatalogImportsSucceeded(
      EventNotificationCallback<V2CommerceProductCatalogImportsSucceededEventNotification>
          callback) {
    this.register("v2.commerce.product_catalog.imports.succeeded", callback);
    return self();
  }

  public T onV2CommerceProductCatalogImportsSucceededWithErrors(
      EventNotificationCallback<V2CommerceProductCatalogImportsSucceededWithErrorsEventNotification>
          callback) {
    this.register("v2.commerce.product_catalog.imports.succeeded_with_errors", callback);
    return self();
  }

  public T onV2CoreAccountClosed(
      EventNotificationCallback<V2CoreAccountClosedEventNotification> callback) {
    this.register("v2.core.account.closed", callback);
    return self();
  }

  public T onV2CoreAccountConnected(
      EventNotificationCallback<V2CoreAccountConnectedEventNotification> callback) {
    this.register("v2.core.account.connected", callback);
    return self();
  }

  public T onV2CoreAccountCreated(
      EventNotificationCallback<V2CoreAccountCreatedEventNotification> callback) {
    this.register("v2.core.account.created", callback);
    return self();
  }

  public T onV2CoreAccountDisconnected(
      EventNotificationCallback<V2CoreAccountDisconnectedEventNotification> callback) {
    this.register("v2.core.account.disconnected", callback);
    return self();
  }

  public T onV2CoreAccountUpdated(
      EventNotificationCallback<V2CoreAccountUpdatedEventNotification> callback) {
    this.register("v2.core.account.updated", callback);
    return self();
  }

  public T onV2CoreAccountIncludingConfigurationCustomerCapabilityStatusUpdated(
      EventNotificationCallback<
              V2CoreAccountIncludingConfigurationCustomerCapabilityStatusUpdatedEventNotification>
          callback) {
    this.register("v2.core.account[configuration.customer].capability_status_updated", callback);
    return self();
  }

  public T onV2CoreAccountIncludingConfigurationCustomerUpdated(
      EventNotificationCallback<V2CoreAccountIncludingConfigurationCustomerUpdatedEventNotification>
          callback) {
    this.register("v2.core.account[configuration.customer].updated", callback);
    return self();
  }

  public T onV2CoreAccountIncludingConfigurationMerchantCapabilityStatusUpdated(
      EventNotificationCallback<
              V2CoreAccountIncludingConfigurationMerchantCapabilityStatusUpdatedEventNotification>
          callback) {
    this.register("v2.core.account[configuration.merchant].capability_status_updated", callback);
    return self();
  }

  public T onV2CoreAccountIncludingConfigurationMerchantUpdated(
      EventNotificationCallback<V2CoreAccountIncludingConfigurationMerchantUpdatedEventNotification>
          callback) {
    this.register("v2.core.account[configuration.merchant].updated", callback);
    return self();
  }

  public T onV2CoreAccountIncludingConfigurationRecipientCapabilityStatusUpdated(
      EventNotificationCallback<
              V2CoreAccountIncludingConfigurationRecipientCapabilityStatusUpdatedEventNotification>
          callback) {
    this.register("v2.core.account[configuration.recipient].capability_status_updated", callback);
    return self();
  }

  public T onV2CoreAccountIncludingConfigurationRecipientUpdated(
      EventNotificationCallback<
              V2CoreAccountIncludingConfigurationRecipientUpdatedEventNotification>
          callback) {
    this.register("v2.core.account[configuration.recipient].updated", callback);
    return self();
  }

  public T onV2CoreAccountIncludingDefaultsUpdated(
      EventNotificationCallback<V2CoreAccountIncludingDefaultsUpdatedEventNotification> callback) {
    this.register("v2.core.account[defaults].updated", callback);
    return self();
  }

  public T onV2CoreAccountIncludingFutureRequirementsUpdated(
      EventNotificationCallback<V2CoreAccountIncludingFutureRequirementsUpdatedEventNotification>
          callback) {
    this.register("v2.core.account[future_requirements].updated", callback);
    return self();
  }

  public T onV2CoreAccountIncludingIdentityUpdated(
      EventNotificationCallback<V2CoreAccountIncludingIdentityUpdatedEventNotification> callback) {
    this.register("v2.core.account[identity].updated", callback);
    return self();
  }

  public T onV2CoreAccountIncludingRequirementsUpdated(
      EventNotificationCallback<V2CoreAccountIncludingRequirementsUpdatedEventNotification>
          callback) {
    this.register("v2.core.account[requirements].updated", callback);
    return self();
  }

  public T onV2CoreAccountLinkReturned(
      EventNotificationCallback<V2CoreAccountLinkReturnedEventNotification> callback) {
    this.register("v2.core.account_link.returned", callback);
    return self();
  }

  public T onV2CoreAccountPersonCreated(
      EventNotificationCallback<V2CoreAccountPersonCreatedEventNotification> callback) {
    this.register("v2.core.account_person.created", callback);
    return self();
  }

  public T onV2CoreAccountPersonDeleted(
      EventNotificationCallback<V2CoreAccountPersonDeletedEventNotification> callback) {
    this.register("v2.core.account_person.deleted", callback);
    return self();
  }

  public T onV2CoreAccountPersonUpdated(
      EventNotificationCallback<V2CoreAccountPersonUpdatedEventNotification> callback) {
    this.register("v2.core.account_person.updated", callback);
    return self();
  }

  public T onV2CoreClaimableSandboxClaimed(
      EventNotificationCallback<V2CoreClaimableSandboxClaimedEventNotification> callback) {
    this.register("v2.core.claimable_sandbox.claimed", callback);
    return self();
  }

  public T onV2CoreClaimableSandboxCreated(
      EventNotificationCallback<V2CoreClaimableSandboxCreatedEventNotification> callback) {
    this.register("v2.core.claimable_sandbox.created", callback);
    return self();
  }

  public T onV2CoreClaimableSandboxExpired(
      EventNotificationCallback<V2CoreClaimableSandboxExpiredEventNotification> callback) {
    this.register("v2.core.claimable_sandbox.expired", callback);
    return self();
  }

  public T onV2CoreClaimableSandboxExpiring(
      EventNotificationCallback<V2CoreClaimableSandboxExpiringEventNotification> callback) {
    this.register("v2.core.claimable_sandbox.expiring", callback);
    return self();
  }

  public T onV2CoreClaimableSandboxUpdated(
      EventNotificationCallback<V2CoreClaimableSandboxUpdatedEventNotification> callback) {
    this.register("v2.core.claimable_sandbox.updated", callback);
    return self();
  }

  public T onV2CoreEventDestinationPing(
      EventNotificationCallback<V2CoreEventDestinationPingEventNotification> callback) {
    this.register("v2.core.event_destination.ping", callback);
    return self();
  }

  public T onV2MoneyManagementAdjustmentCreated(
      EventNotificationCallback<V2MoneyManagementAdjustmentCreatedEventNotification> callback) {
    this.register("v2.money_management.adjustment.created", callback);
    return self();
  }

  public T onV2MoneyManagementFinancialAccountCreated(
      EventNotificationCallback<V2MoneyManagementFinancialAccountCreatedEventNotification>
          callback) {
    this.register("v2.money_management.financial_account.created", callback);
    return self();
  }

  public T onV2MoneyManagementFinancialAccountUpdated(
      EventNotificationCallback<V2MoneyManagementFinancialAccountUpdatedEventNotification>
          callback) {
    this.register("v2.money_management.financial_account.updated", callback);
    return self();
  }

  public T onV2MoneyManagementFinancialAddressActivated(
      EventNotificationCallback<V2MoneyManagementFinancialAddressActivatedEventNotification>
          callback) {
    this.register("v2.money_management.financial_address.activated", callback);
    return self();
  }

  public T onV2MoneyManagementFinancialAddressFailed(
      EventNotificationCallback<V2MoneyManagementFinancialAddressFailedEventNotification>
          callback) {
    this.register("v2.money_management.financial_address.failed", callback);
    return self();
  }

  public T onV2MoneyManagementInboundTransferAvailable(
      EventNotificationCallback<V2MoneyManagementInboundTransferAvailableEventNotification>
          callback) {
    this.register("v2.money_management.inbound_transfer.available", callback);
    return self();
  }

  public T onV2MoneyManagementInboundTransferBankDebitFailed(
      EventNotificationCallback<V2MoneyManagementInboundTransferBankDebitFailedEventNotification>
          callback) {
    this.register("v2.money_management.inbound_transfer.bank_debit_failed", callback);
    return self();
  }

  public T onV2MoneyManagementInboundTransferBankDebitProcessing(
      EventNotificationCallback<
              V2MoneyManagementInboundTransferBankDebitProcessingEventNotification>
          callback) {
    this.register("v2.money_management.inbound_transfer.bank_debit_processing", callback);
    return self();
  }

  public T onV2MoneyManagementInboundTransferBankDebitQueued(
      EventNotificationCallback<V2MoneyManagementInboundTransferBankDebitQueuedEventNotification>
          callback) {
    this.register("v2.money_management.inbound_transfer.bank_debit_queued", callback);
    return self();
  }

  public T onV2MoneyManagementInboundTransferBankDebitReturned(
      EventNotificationCallback<V2MoneyManagementInboundTransferBankDebitReturnedEventNotification>
          callback) {
    this.register("v2.money_management.inbound_transfer.bank_debit_returned", callback);
    return self();
  }

  public T onV2MoneyManagementInboundTransferBankDebitSucceeded(
      EventNotificationCallback<V2MoneyManagementInboundTransferBankDebitSucceededEventNotification>
          callback) {
    this.register("v2.money_management.inbound_transfer.bank_debit_succeeded", callback);
    return self();
  }

  public T onV2MoneyManagementOutboundPaymentCanceled(
      EventNotificationCallback<V2MoneyManagementOutboundPaymentCanceledEventNotification>
          callback) {
    this.register("v2.money_management.outbound_payment.canceled", callback);
    return self();
  }

  public T onV2MoneyManagementOutboundPaymentCreated(
      EventNotificationCallback<V2MoneyManagementOutboundPaymentCreatedEventNotification>
          callback) {
    this.register("v2.money_management.outbound_payment.created", callback);
    return self();
  }

  public T onV2MoneyManagementOutboundPaymentFailed(
      EventNotificationCallback<V2MoneyManagementOutboundPaymentFailedEventNotification> callback) {
    this.register("v2.money_management.outbound_payment.failed", callback);
    return self();
  }

  public T onV2MoneyManagementOutboundPaymentPosted(
      EventNotificationCallback<V2MoneyManagementOutboundPaymentPostedEventNotification> callback) {
    this.register("v2.money_management.outbound_payment.posted", callback);
    return self();
  }

  public T onV2MoneyManagementOutboundPaymentReturned(
      EventNotificationCallback<V2MoneyManagementOutboundPaymentReturnedEventNotification>
          callback) {
    this.register("v2.money_management.outbound_payment.returned", callback);
    return self();
  }

  public T onV2MoneyManagementOutboundPaymentUnderReview(
      EventNotificationCallback<V2MoneyManagementOutboundPaymentUnderReviewEventNotification>
          callback) {
    this.register("v2.money_management.outbound_payment.under_review", callback);
    return self();
  }

  public T onV2MoneyManagementOutboundPaymentUpdated(
      EventNotificationCallback<V2MoneyManagementOutboundPaymentUpdatedEventNotification>
          callback) {
    this.register("v2.money_management.outbound_payment.updated", callback);
    return self();
  }

  public T onV2MoneyManagementPayoutIntentCanceled(
      EventNotificationCallback<V2MoneyManagementPayoutIntentCanceledEventNotification> callback) {
    this.register("v2.money_management.payout_intent.canceled", callback);
    return self();
  }

  public T onV2MoneyManagementPayoutIntentCreated(
      EventNotificationCallback<V2MoneyManagementPayoutIntentCreatedEventNotification> callback) {
    this.register("v2.money_management.payout_intent.created", callback);
    return self();
  }

  public T onV2MoneyManagementPayoutIntentPending(
      EventNotificationCallback<V2MoneyManagementPayoutIntentPendingEventNotification> callback) {
    this.register("v2.money_management.payout_intent.pending", callback);
    return self();
  }

  public T onV2MoneyManagementPayoutIntentPosted(
      EventNotificationCallback<V2MoneyManagementPayoutIntentPostedEventNotification> callback) {
    this.register("v2.money_management.payout_intent.posted", callback);
    return self();
  }

  public T onV2MoneyManagementPayoutIntentProcessing(
      EventNotificationCallback<V2MoneyManagementPayoutIntentProcessingEventNotification>
          callback) {
    this.register("v2.money_management.payout_intent.processing", callback);
    return self();
  }

  public T onV2MoneyManagementPayoutIntentRequiresAction(
      EventNotificationCallback<V2MoneyManagementPayoutIntentRequiresActionEventNotification>
          callback) {
    this.register("v2.money_management.payout_intent.requires_action", callback);
    return self();
  }

  public T onV2MoneyManagementPayoutIntentUpdated(
      EventNotificationCallback<V2MoneyManagementPayoutIntentUpdatedEventNotification> callback) {
    this.register("v2.money_management.payout_intent.updated", callback);
    return self();
  }

  public T onV2MoneyManagementPayoutMethodCreated(
      EventNotificationCallback<V2MoneyManagementPayoutMethodCreatedEventNotification> callback) {
    this.register("v2.money_management.payout_method.created", callback);
    return self();
  }

  public T onV2MoneyManagementPayoutMethodUpdated(
      EventNotificationCallback<V2MoneyManagementPayoutMethodUpdatedEventNotification> callback) {
    this.register("v2.money_management.payout_method.updated", callback);
    return self();
  }

  public T onV2MoneyManagementReceivedCreditAvailable(
      EventNotificationCallback<V2MoneyManagementReceivedCreditAvailableEventNotification>
          callback) {
    this.register("v2.money_management.received_credit.available", callback);
    return self();
  }

  public T onV2MoneyManagementReceivedCreditFailed(
      EventNotificationCallback<V2MoneyManagementReceivedCreditFailedEventNotification> callback) {
    this.register("v2.money_management.received_credit.failed", callback);
    return self();
  }

  public T onV2MoneyManagementReceivedCreditReturned(
      EventNotificationCallback<V2MoneyManagementReceivedCreditReturnedEventNotification>
          callback) {
    this.register("v2.money_management.received_credit.returned", callback);
    return self();
  }

  public T onV2MoneyManagementReceivedCreditSucceeded(
      EventNotificationCallback<V2MoneyManagementReceivedCreditSucceededEventNotification>
          callback) {
    this.register("v2.money_management.received_credit.succeeded", callback);
    return self();
  }

  public T onV2MoneyManagementRecipientVerificationCreated(
      EventNotificationCallback<V2MoneyManagementRecipientVerificationCreatedEventNotification>
          callback) {
    this.register("v2.money_management.recipient_verification.created", callback);
    return self();
  }

  public T onV2MoneyManagementRecipientVerificationUpdated(
      EventNotificationCallback<V2MoneyManagementRecipientVerificationUpdatedEventNotification>
          callback) {
    this.register("v2.money_management.recipient_verification.updated", callback);
    return self();
  }

  public T onV2MoneyManagementTransactionCreated(
      EventNotificationCallback<V2MoneyManagementTransactionCreatedEventNotification> callback) {
    this.register("v2.money_management.transaction.created", callback);
    return self();
  }

  public T onV2MoneyManagementTransactionUpdated(
      EventNotificationCallback<V2MoneyManagementTransactionUpdatedEventNotification> callback) {
    this.register("v2.money_management.transaction.updated", callback);
    return self();
  }

  public T onV2SignalsAccountEvaluationComplete(
      EventNotificationCallback<V2SignalsAccountEvaluationCompleteEventNotification> callback) {
    this.register("v2.signals.account_evaluation.complete", callback);
    return self();
  }

  public T onV2SignalsAccountSignalFraudulentMerchantReady(
      EventNotificationCallback<V2SignalsAccountSignalFraudulentMerchantReadyEventNotification>
          callback) {
    this.register("v2.signals.account_signal.fraudulent_merchant_ready", callback);
    return self();
  }

  public T onV2SignalsAccountSignalFraudulentWebsiteReady(
      EventNotificationCallback<V2SignalsAccountSignalFraudulentWebsiteReadyEventNotification>
          callback) {
    this.register("v2.signals.account_signal.fraudulent_website_ready", callback);
    return self();
  }
  // notification-handler-methods: The end of the section generated from our OpenAPI spec

  /**
   * Get a sorted list of all registered event types.
   *
   * @return A sorted list of event type strings
   */
  public List<String> getRegisteredEventTypes() {
    List<String> eventTypes = new ArrayList<>(this.registeredHandlers.keySet());
    Collections.sort(eventTypes);
    return eventTypes;
  }
}
