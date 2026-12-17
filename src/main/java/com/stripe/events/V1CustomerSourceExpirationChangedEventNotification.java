// File generated from our OpenAPI spec
package com.stripe.events;

import com.stripe.exception.StripeException;
import com.stripe.model.v2.core.EventNotification;

public final class V1CustomerSourceExpirationChangedEventNotification extends EventNotification {
  /** Retrieve the corresponding full event from the Stripe API. */
  @Override
  public V1CustomerSourceExpirationChangedEvent fetchEvent() throws StripeException {
    return (V1CustomerSourceExpirationChangedEvent) super.fetchEvent();
  }
}
