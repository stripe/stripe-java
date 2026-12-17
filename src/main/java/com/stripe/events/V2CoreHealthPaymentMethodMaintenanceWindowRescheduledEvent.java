// File generated from our OpenAPI spec
package com.stripe.events;

import com.google.gson.annotations.SerializedName;
import com.stripe.model.v2.core.Event;
import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

@Getter
public final class V2CoreHealthPaymentMethodMaintenanceWindowRescheduledEvent extends Event {
  /** Data for the v2.core.health.payment_method_maintenance_window.rescheduled event. */
  @SerializedName("data")
  V2CoreHealthPaymentMethodMaintenanceWindowRescheduledEvent.EventData data;

  @Getter
  @Setter
  public static final class EventData {
    /** The insight ID. */
    @SerializedName("health_insight")
    String healthInsight;
    /** The maintenance window. */
    @SerializedName("maintenance_window")
    MaintenanceWindow maintenanceWindow;
    /** A short description of the insight. */
    @SerializedName("summary")
    String summary;

    public static final class MaintenanceWindow {
      /** The scheduled end time. */
      @SerializedName("ends_at")
      Instant endsAt;
      /**
       * The payment method affected by maintenance.
       *
       * <p>One of {@code bancontact}, {@code blik}, {@code ideal}, {@code p24}, or {@code swish}.
       */
      @SerializedName("payment_method_type")
      String paymentMethodType;
      /** The scheduled start time. Must be before ends_at. */
      @SerializedName("starts_at")
      Instant startsAt;
    }
  }
}
