// File generated from our OpenAPI spec
package com.stripe.events;

import com.google.gson.annotations.SerializedName;
import com.stripe.exception.StripeException;
import com.stripe.model.treasury.ReceivedDebit;
import com.stripe.model.v2.core.Event.RelatedObject;
import com.stripe.model.v2.core.EventNotification;
import lombok.Getter;

@Getter
public final class V1TreasuryReceivedDebitSucceededEventNotification extends EventNotification {
  @SerializedName("related_object")

  /** Object containing the reference to API resource relevant to the event. */
  RelatedObject relatedObject;

  /** Retrieves the related object from the API. Make an API request on every call. */
  public ReceivedDebit fetchRelatedObject() throws StripeException {
    return (ReceivedDebit) super.fetchRelatedObject(this.relatedObject);
  }
  /** Retrieve the corresponding full event from the Stripe API. */
  @Override
  public V1TreasuryReceivedDebitSucceededEvent fetchEvent() throws StripeException {
    return (V1TreasuryReceivedDebitSucceededEvent) super.fetchEvent();
  }
}
