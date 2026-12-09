// File generated from our OpenAPI spec
package com.stripe.events;

import com.google.gson.annotations.SerializedName;
import com.stripe.exception.StripeException;
import com.stripe.model.v2.core.Event.RelatedObject;
import com.stripe.model.v2.core.EventNotification;
import com.stripe.model.v2.core.vault.OutboundRoute;
import lombok.Getter;

@Getter
public final class V2CoreVaultOutboundRouteCreatedEventNotification extends EventNotification {
  @SerializedName("related_object")

  /** Object containing the reference to API resource relevant to the event. */
  RelatedObject relatedObject;

  /** Retrieves the related object from the API. Make an API request on every call. */
  public OutboundRoute fetchRelatedObject() throws StripeException {
    return (OutboundRoute) super.fetchRelatedObject(this.relatedObject);
  }
  /** Retrieve the corresponding full event from the Stripe API. */
  @Override
  public V2CoreVaultOutboundRouteCreatedEvent fetchEvent() throws StripeException {
    return (V2CoreVaultOutboundRouteCreatedEvent) super.fetchEvent();
  }
}
