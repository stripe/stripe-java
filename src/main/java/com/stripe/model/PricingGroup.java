// File generated from our OpenAPI spec
package com.stripe.model;

import com.google.gson.annotations.SerializedName;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/** A platform-owned group of accounts that inherit a pricing configuration. */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class PricingGroup extends StripeObject implements HasId {
  /** Name of the group. Default groups are named Default. */
  @SerializedName("display_name")
  String displayName;

  /** Unique identifier for the object. */
  @Getter(onMethod_ = {@Override})
  @SerializedName("id")
  String id;

  /**
   * If the object exists in live mode, the value is {@code true}. Otherwise, the value is {@code
   * false}, including for objects in a sandbox.
   */
  @SerializedName("livemode")
  Boolean livemode;

  /**
   * String representing the object's type. Objects of the same type share the same value.
   *
   * <p>Equal to {@code pricing_group}.
   */
  @SerializedName("object")
  String object;

  /**
   * Product pricing governed by this group.
   *
   * <p>One of {@code instant_payouts}, or {@code payments}.
   */
  @SerializedName("pricing_type")
  String pricingType;

  /**
   * ID of the pricing configuration assigned to this group. Null if no configuration is assigned or
   * its ID is unavailable.
   */
  @SerializedName("profile_config")
  String profileConfig;

  /**
   * Kind of pricing group.
   *
   * <p>One of {@code default}, or {@code named}.
   */
  @SerializedName("type")
  String type;
}
