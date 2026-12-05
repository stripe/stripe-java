// File generated from our OpenAPI spec
package com.stripe.model.entitlements;

import com.google.gson.annotations.SerializedName;
import com.stripe.model.StripeActiveObject;
import com.stripe.model.StripeObject;
import com.stripe.net.StripeResponseGetter;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/** A summary of a customer's active entitlements. */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class ActiveEntitlementSummary extends StripeObject implements StripeActiveObject {
  /** The customer that is entitled to this feature. */
  @SerializedName("customer")
  String customer;

  /** The list of entitlements this customer has. */
  @SerializedName("entitlements")
  ActiveEntitlementCollection entitlements;

  /**
   * If the object exists in live mode, the value is {@code true}. Otherwise, the value is {@code
   * false}, including for objects in a sandbox.
   */
  @SerializedName("livemode")
  Boolean livemode;

  /**
   * String representing the object's type. Objects of the same type share the same value.
   *
   * <p>Equal to {@code entitlements.active_entitlement_summary}.
   */
  @SerializedName("object")
  String object;

  @Override
  public void setResponseGetter(StripeResponseGetter responseGetter) {
    trySetResponseGetter(entitlements, responseGetter);
  }
}
