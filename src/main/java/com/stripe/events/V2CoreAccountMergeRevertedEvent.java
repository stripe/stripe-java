// File generated from our OpenAPI spec
package com.stripe.events;

import com.google.gson.annotations.SerializedName;
import com.stripe.exception.StripeException;
import com.stripe.model.v2.core.AccountMerge;
import com.stripe.model.v2.core.Event;
import com.stripe.model.v2.core.Event.RelatedObject;
import lombok.Getter;
import lombok.Setter;

@Getter
public final class V2CoreAccountMergeRevertedEvent extends Event {
  /** Data for the v2.core.account_merge.reverted event. */
  @SerializedName("data")
  V2CoreAccountMergeRevertedEvent.EventData data;

  @Getter
  @Setter
  public static final class EventData {
    /** The ID of the target Account. */
    @SerializedName("account_id")
    String accountId;
  }

  @SerializedName("related_object")

  /** Object containing the reference to API resource relevant to the event. */
  RelatedObject relatedObject;

  /** Retrieves the related object from the API. Make an API request on every call. */
  public AccountMerge fetchRelatedObject() throws StripeException {
    return (AccountMerge) super.fetchRelatedObject(this.relatedObject);
  }
}
