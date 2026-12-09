// File generated from our OpenAPI spec
package com.stripe.events;

import com.google.gson.annotations.SerializedName;
import com.stripe.exception.StripeException;
import com.stripe.model.v2.core.Account;
import com.stripe.model.v2.core.Event;
import com.stripe.model.v2.core.Event.RelatedObject;
import lombok.Getter;
import lombok.Setter;

@Getter
public final class V2CoreAccountIncludingConfigurationMoneyManagerCapabilityStatusUpdatedEvent
    extends Event {
  /** Data for the v2.core.account[configuration.money_manager].capability_status_updated event. */
  @SerializedName("data")
  V2CoreAccountIncludingConfigurationMoneyManagerCapabilityStatusUpdatedEvent.EventData data;

  @Getter
  @Setter
  public static final class EventData {
    /**
     * Open Enum. The capability which had its status updated.
     *
     * <p>One of {@code business_custodial_storage.inbound.ousd}, {@code
     * business_custodial_storage.inbound.usdc}, {@code business_custodial_storage.outbound.ousd},
     * {@code business_custodial_storage.outbound.usdc}, {@code
     * business_demand_deposit_account_fifth_third_storage.inbound.usd}, {@code
     * business_demand_deposit_account_fifth_third_storage.outbound.usd}, {@code
     * business_storage.inbound.cad}, {@code business_storage.inbound.chf}, {@code
     * business_storage.inbound.czk}, {@code business_storage.inbound.eur}, {@code
     * business_storage.inbound.gbp}, {@code business_storage.inbound.hkd}, {@code
     * business_storage.inbound.huf}, {@code business_storage.inbound.jpy}, {@code
     * business_storage.inbound.nok}, {@code business_storage.inbound.ousd}, {@code
     * business_storage.inbound.pln}, {@code business_storage.inbound.ron}, {@code
     * business_storage.inbound.sek}, {@code business_storage.inbound.usd}, {@code
     * business_storage.inbound.usdc}, {@code business_storage.inbound.zar}, {@code
     * business_storage.outbound.cad}, {@code business_storage.outbound.chf}, {@code
     * business_storage.outbound.czk}, {@code business_storage.outbound.eur}, {@code
     * business_storage.outbound.gbp}, {@code business_storage.outbound.hkd}, {@code
     * business_storage.outbound.huf}, {@code business_storage.outbound.jpy}, {@code
     * business_storage.outbound.nok}, {@code business_storage.outbound.ousd}, {@code
     * business_storage.outbound.pln}, {@code business_storage.outbound.ron}, {@code
     * business_storage.outbound.sek}, {@code business_storage.outbound.usd}, {@code
     * business_storage.outbound.usdc}, {@code business_storage.outbound.zar}, {@code
     * consumer_storage.inbound.eur}, {@code consumer_storage.inbound.gbp}, {@code
     * consumer_storage.inbound.usd}, {@code consumer_storage.inbound.usdc}, {@code
     * consumer_storage.outbound.eur}, {@code consumer_storage.outbound.gbp}, {@code
     * consumer_storage.outbound.usd}, {@code consumer_storage.outbound.usdc}, {@code
     * inbound_fundings.paper_checks}, {@code inbound_transfers.bank_accounts}, {@code
     * outbound_payments.bank_accounts}, {@code outbound_payments.cards}, {@code
     * outbound_payments.crypto_wallets}, {@code outbound_payments.financial_accounts}, {@code
     * outbound_payments.offramp.bank_accounts.brl}, {@code
     * outbound_payments.offramp.bank_accounts.cop}, {@code
     * outbound_payments.offramp.bank_accounts.eur}, {@code
     * outbound_payments.offramp.bank_accounts.gbp}, {@code
     * outbound_payments.offramp.bank_accounts.mxn}, {@code
     * outbound_payments.offramp.bank_accounts.usd}, {@code
     * outbound_payments.onramp.crypto_wallets.brl}, {@code
     * outbound_payments.onramp.crypto_wallets.cop}, {@code
     * outbound_payments.onramp.crypto_wallets.eur}, {@code
     * outbound_payments.onramp.crypto_wallets.gbp}, {@code
     * outbound_payments.onramp.crypto_wallets.mxn}, {@code
     * outbound_payments.onramp.crypto_wallets.usd}, {@code outbound_payments.paper_checks}, {@code
     * outbound_transfers.bank_accounts}, {@code outbound_transfers.crypto_wallets}, {@code
     * outbound_transfers.financial_accounts}, {@code outbound_transfers.offramp.bank_accounts.brl},
     * {@code outbound_transfers.offramp.bank_accounts.cop}, {@code
     * outbound_transfers.offramp.bank_accounts.eur}, {@code
     * outbound_transfers.offramp.bank_accounts.gbp}, {@code
     * outbound_transfers.offramp.bank_accounts.mxn}, {@code
     * outbound_transfers.offramp.bank_accounts.usd}, {@code
     * outbound_transfers.onramp.crypto_wallets.brl}, {@code
     * outbound_transfers.onramp.crypto_wallets.cop}, {@code
     * outbound_transfers.onramp.crypto_wallets.eur}, {@code
     * outbound_transfers.onramp.crypto_wallets.gbp}, {@code
     * outbound_transfers.onramp.crypto_wallets.mxn}, {@code
     * outbound_transfers.onramp.crypto_wallets.usd}, {@code received_credits.bank_accounts}, {@code
     * received_credits.crypto_wallets}, {@code received_credits.offramp.bank_accounts.brl}, {@code
     * received_credits.offramp.bank_accounts.cop}, {@code
     * received_credits.offramp.bank_accounts.eur}, {@code
     * received_credits.offramp.bank_accounts.gbp}, {@code
     * received_credits.offramp.bank_accounts.mxn}, {@code
     * received_credits.offramp.bank_accounts.usd}, {@code
     * received_credits.onramp.crypto_wallets.brl}, {@code
     * received_credits.onramp.crypto_wallets.cop}, {@code
     * received_credits.onramp.crypto_wallets.eur}, {@code
     * received_credits.onramp.crypto_wallets.gbp}, {@code
     * received_credits.onramp.crypto_wallets.mxn}, {@code
     * received_credits.onramp.crypto_wallets.usd}, or {@code received_debits.bank_accounts}.
     */
    @SerializedName("updated_capability")
    String updatedCapability;
  }

  @SerializedName("related_object")

  /** Object containing the reference to API resource relevant to the event. */
  RelatedObject relatedObject;

  /** Retrieves the related object from the API. Make an API request on every call. */
  public Account fetchRelatedObject() throws StripeException {
    return (Account) super.fetchRelatedObject(this.relatedObject);
  }
}
