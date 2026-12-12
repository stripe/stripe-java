// File generated from our OpenAPI spec
package com.stripe.events;

import com.stripe.exception.StripeException;
import com.stripe.model.v2.core.EventNotification;

public final class V2CoreHealthPaymentMethodMaintenanceWindowRescheduledEventNotification
    extends EventNotification {
  /** Retrieve the corresponding full event from the Stripe API. */
  @Override
  public V2CoreHealthPaymentMethodMaintenanceWindowRescheduledEvent fetchEvent()
      throws StripeException {
    return (V2CoreHealthPaymentMethodMaintenanceWindowRescheduledEvent) super.fetchEvent();
  }
}
