// File generated from our OpenAPI spec
package com.stripe.model.reserve;

import com.google.gson.annotations.SerializedName;
import com.stripe.model.Dispute;
import com.stripe.model.ExpandableField;
import com.stripe.model.HasId;
import com.stripe.model.Refund;
import com.stripe.model.StripeActiveObject;
import com.stripe.model.StripeObject;
import com.stripe.net.ApiResource;
import com.stripe.net.StripeResponseGetter;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/** ReserveReleases represent the release of funds from a ReserveHold. */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class Release extends StripeObject implements HasId, StripeActiveObject {
  /**
   * Amount released. A positive integer representing how much is released in the <a
   * href="https://docs.stripe.com/currencies#zero-decimal">smallest currency unit</a>.
   */
  @SerializedName("amount")
  Long amount;

  /** Time at which the object was created. Measured in seconds since the Unix epoch. */
  @SerializedName("created")
  Long created;

  /**
   * Indicates which party created this ReserveRelease.
   *
   * <p>One of {@code application}, or {@code stripe}.
   */
  @SerializedName("created_by")
  String createdBy;

  /**
   * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency code</a>,
   * in lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported currency</a>.
   */
  @SerializedName("currency")
  String currency;

  /**
   * The balance destination to which the released funds are sent.
   *
   * <p>One of {@code other}, or {@code payments}.
   */
  @SerializedName("destination")
  String destination;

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
   * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can attach
   * to an object. This can be useful for storing additional information about the object in a
   * structured format.
   */
  @SerializedName("metadata")
  Map<String, String> metadata;

  /**
   * String representing the object's type. Objects of the same type share the same value.
   *
   * <p>Equal to {@code reserve.release}.
   */
  @SerializedName("object")
  String object;

  /**
   * The reason for the ReserveRelease, indicating why the funds were released.
   *
   * <p>One of {@code hold_expired}, {@code hold_released_early}, {@code hold_reversed}, or {@code
   * plan_disabled}.
   */
  @SerializedName("reason")
  String reason;

  /** The release timestamp of the funds. */
  @SerializedName("released_at")
  Long releasedAt;

  /** The ReserveHold this ReserveRelease is associated with. */
  @SerializedName("reserve_hold")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<Hold> reserveHold;

  /**
   * The ReservePlan ID this ReserveRelease is associated with. This field is only populated if a
   * ReserveRelease is created by a ReservePlan disable operation, or from a scheduled ReservedHold
   * expiry.
   */
  @SerializedName("reserve_plan")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<Plan> reservePlan;

  @SerializedName("source_transaction")
  SourceTransaction sourceTransaction;

  /** Get ID of expandable {@code reserveHold} object. */
  public String getReserveHold() {
    return (this.reserveHold != null) ? this.reserveHold.getId() : null;
  }

  public void setReserveHold(String id) {
    this.reserveHold = ApiResource.setExpandableFieldId(id, this.reserveHold);
  }

  /** Get expanded {@code reserveHold}. */
  public Hold getReserveHoldObject() {
    return (this.reserveHold != null) ? this.reserveHold.getExpanded() : null;
  }

  public void setReserveHoldObject(Hold expandableObject) {
    this.reserveHold = new ExpandableField<Hold>(expandableObject.getId(), expandableObject);
  }

  /** Get ID of expandable {@code reservePlan} object. */
  public String getReservePlan() {
    return (this.reservePlan != null) ? this.reservePlan.getId() : null;
  }

  public void setReservePlan(String id) {
    this.reservePlan = ApiResource.setExpandableFieldId(id, this.reservePlan);
  }

  /** Get expanded {@code reservePlan}. */
  public Plan getReservePlanObject() {
    return (this.reservePlan != null) ? this.reservePlan.getExpanded() : null;
  }

  public void setReservePlanObject(Plan expandableObject) {
    this.reservePlan = new ExpandableField<Plan>(expandableObject.getId(), expandableObject);
  }

  /**
   * For more details about SourceTransaction, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class SourceTransaction extends StripeObject implements StripeActiveObject {
    /** The ID of the dispute. */
    @SerializedName("dispute")
    @Getter(lombok.AccessLevel.NONE)
    @Setter(lombok.AccessLevel.NONE)
    ExpandableField<Dispute> dispute;

    /** The ID of the refund. */
    @SerializedName("refund")
    @Getter(lombok.AccessLevel.NONE)
    @Setter(lombok.AccessLevel.NONE)
    ExpandableField<Refund> refund;

    /**
     * The type of source transaction.
     *
     * <p>One of {@code dispute}, or {@code refund}.
     */
    @SerializedName("type")
    String type;

    /** Get ID of expandable {@code dispute} object. */
    public String getDispute() {
      return (this.dispute != null) ? this.dispute.getId() : null;
    }

    public void setDispute(String id) {
      this.dispute = ApiResource.setExpandableFieldId(id, this.dispute);
    }

    /** Get expanded {@code dispute}. */
    public Dispute getDisputeObject() {
      return (this.dispute != null) ? this.dispute.getExpanded() : null;
    }

    public void setDisputeObject(Dispute expandableObject) {
      this.dispute = new ExpandableField<Dispute>(expandableObject.getId(), expandableObject);
    }

    /** Get ID of expandable {@code refund} object. */
    public String getRefund() {
      return (this.refund != null) ? this.refund.getId() : null;
    }

    public void setRefund(String id) {
      this.refund = ApiResource.setExpandableFieldId(id, this.refund);
    }

    /** Get expanded {@code refund}. */
    public Refund getRefundObject() {
      return (this.refund != null) ? this.refund.getExpanded() : null;
    }

    public void setRefundObject(Refund expandableObject) {
      this.refund = new ExpandableField<Refund>(expandableObject.getId(), expandableObject);
    }

    @Override
    public void setResponseGetter(StripeResponseGetter responseGetter) {
      trySetResponseGetter(dispute, responseGetter);
      trySetResponseGetter(refund, responseGetter);
    }
  }

  @Override
  public void setResponseGetter(StripeResponseGetter responseGetter) {
    trySetResponseGetter(reserveHold, responseGetter);
    trySetResponseGetter(reservePlan, responseGetter);
    trySetResponseGetter(sourceTransaction, responseGetter);
  }
}
