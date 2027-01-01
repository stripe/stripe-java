// File generated from our OpenAPI spec
package com.stripe.model;

import com.google.gson.annotations.SerializedName;
import com.stripe.net.ApiResource;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/** A connected account's effective pricing groups. */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class PricingGroupMembership extends StripeObject implements StripeActiveObject {
  /**
   * Effective instant payouts pricing group. Null for custom pricing or when no default group
   * exists.
   */
  @SerializedName("instant_payouts_pricing_group")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<PricingGroup> instantPayoutsPricingGroup;

  /**
   * If the object exists in live mode, the value is {@code true}. Otherwise, the value is {@code
   * false}, including for objects in a sandbox.
   */
  @SerializedName("livemode")
  Boolean livemode;

  /**
   * String representing the object's type. Objects of the same type share the same value.
   *
   * <p>Equal to {@code pricing_group_membership}.
   */
  @SerializedName("object")
  String object;

  /** Effective payments pricing group. Null for custom pricing or when no default group exists. */
  @SerializedName("payments_pricing_group")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<PricingGroup> paymentsPricingGroup;

  /** Get ID of expandable {@code instantPayoutsPricingGroup} object. */
  public String getInstantPayoutsPricingGroup() {
    return (this.instantPayoutsPricingGroup != null)
        ? this.instantPayoutsPricingGroup.getId()
        : null;
  }

  public void setInstantPayoutsPricingGroup(String id) {
    this.instantPayoutsPricingGroup =
        ApiResource.setExpandableFieldId(id, this.instantPayoutsPricingGroup);
  }

  /** Get expanded {@code instantPayoutsPricingGroup}. */
  public PricingGroup getInstantPayoutsPricingGroupObject() {
    return (this.instantPayoutsPricingGroup != null)
        ? this.instantPayoutsPricingGroup.getExpanded()
        : null;
  }

  public void setInstantPayoutsPricingGroupObject(PricingGroup expandableObject) {
    this.instantPayoutsPricingGroup =
        new ExpandableField<PricingGroup>(expandableObject.getId(), expandableObject);
  }

  /** Get ID of expandable {@code paymentsPricingGroup} object. */
  public String getPaymentsPricingGroup() {
    return (this.paymentsPricingGroup != null) ? this.paymentsPricingGroup.getId() : null;
  }

  public void setPaymentsPricingGroup(String id) {
    this.paymentsPricingGroup = ApiResource.setExpandableFieldId(id, this.paymentsPricingGroup);
  }

  /** Get expanded {@code paymentsPricingGroup}. */
  public PricingGroup getPaymentsPricingGroupObject() {
    return (this.paymentsPricingGroup != null) ? this.paymentsPricingGroup.getExpanded() : null;
  }

  public void setPaymentsPricingGroupObject(PricingGroup expandableObject) {
    this.paymentsPricingGroup =
        new ExpandableField<PricingGroup>(expandableObject.getId(), expandableObject);
  }

  @Override
  public void forEachActiveChild(
      java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
    visitActiveChild(instantPayoutsPricingGroup, visitor);
    visitActiveChild(paymentsPricingGroup, visitor);
  }
}
