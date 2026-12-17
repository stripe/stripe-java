// File generated from our OpenAPI spec
package com.stripe.model.radar;

import com.google.gson.annotations.SerializedName;
import com.stripe.exception.StripeException;
import com.stripe.model.HasId;
import com.stripe.model.StripeObject;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.param.radar.CustomerEvaluationCreateParams;
import com.stripe.param.radar.CustomerEvaluationRetrieveParams;
import com.stripe.param.radar.CustomerEvaluationUpdateParams;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/** Customer Evaluation resource returned by the Radar Customer Evaluations API. */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class CustomerEvaluation extends ApiResource implements HasId {
  /** Time at which the object was created. Measured in seconds since the Unix epoch. */
  @SerializedName("created_at")
  Long createdAt;

  /** The ID of the Customer to associate with this CustomerEvaluation. */
  @SerializedName("customer")
  String customer;

  /**
   * The type of evaluation event.
   *
   * <p>One of {@code login}, or {@code registration}.
   */
  @SerializedName("event_type")
  String eventType;

  /** A list of events that have been reported on this customer evaluation. */
  @SerializedName("events")
  List<CustomerEvaluation.Event> events;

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
   * <p>Equal to {@code radar.customer_evaluation}.
   */
  @SerializedName("object")
  String object;

  /** A hash of signal objects providing Radar's evaluation of the customer. */
  @SerializedName("signals")
  Signals signals;

  /** The outcome status reported for this evaluation: allowed, restricted, or blocked. */
  @SerializedName("status")
  String status;

  /** Creates a new {@code CustomerEvaluation} object. */
  public static CustomerEvaluation create(Map<String, Object> params) throws StripeException {
    return create(params, (RequestOptions) null);
  }

  /** Creates a new {@code CustomerEvaluation} object. */
  public static CustomerEvaluation create(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = "/v1/radar/customer_evaluations";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getGlobalResponseGetter().request(request, CustomerEvaluation.class);
  }

  /** Creates a new {@code CustomerEvaluation} object. */
  public static CustomerEvaluation create(CustomerEvaluationCreateParams params)
      throws StripeException {
    return create(params, (RequestOptions) null);
  }

  /** Creates a new {@code CustomerEvaluation} object. */
  public static CustomerEvaluation create(
      CustomerEvaluationCreateParams params, RequestOptions options) throws StripeException {
    String path = "/v1/radar/customer_evaluations";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, CustomerEvaluation.class);
  }

  /** Retrieves an {@code CustomerEvaluation} object. */
  public static CustomerEvaluation retrieve(String customerEvaluation) throws StripeException {
    return retrieve(customerEvaluation, (Map<String, Object>) null, (RequestOptions) null);
  }

  /** Retrieves an {@code CustomerEvaluation} object. */
  public static CustomerEvaluation retrieve(String customerEvaluation, RequestOptions options)
      throws StripeException {
    return retrieve(customerEvaluation, (Map<String, Object>) null, options);
  }

  /** Retrieves an {@code CustomerEvaluation} object. */
  public static CustomerEvaluation retrieve(
      String customerEvaluation, Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/radar/customer_evaluations/%s", ApiResource.urlEncodeId(customerEvaluation));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, CustomerEvaluation.class);
  }

  /** Retrieves an {@code CustomerEvaluation} object. */
  public static CustomerEvaluation retrieve(
      String customerEvaluation, CustomerEvaluationRetrieveParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/radar/customer_evaluations/%s", ApiResource.urlEncodeId(customerEvaluation));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, CustomerEvaluation.class);
  }

  /** Reports an event on a {@code CustomerEvaluation} object. */
  public CustomerEvaluation update(Map<String, Object> params) throws StripeException {
    return update(params, (RequestOptions) null);
  }

  /** Reports an event on a {@code CustomerEvaluation} object. */
  public CustomerEvaluation update(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/radar/customer_evaluations/%s/report", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, CustomerEvaluation.class);
  }

  /** Reports an event on a {@code CustomerEvaluation} object. */
  public CustomerEvaluation update(CustomerEvaluationUpdateParams params) throws StripeException {
    return update(params, (RequestOptions) null);
  }

  /** Reports an event on a {@code CustomerEvaluation} object. */
  public CustomerEvaluation update(CustomerEvaluationUpdateParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/radar/customer_evaluations/%s/report", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, CustomerEvaluation.class);
  }

  /** Event object representing an event reported for a Customer Evaluation via the report API. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Event extends StripeObject {
    /** Data about a failed login event. */
    @SerializedName("login_failed")
    LoginFailed loginFailed;

    /** Time at which the event occurred. Measured in seconds since the Unix epoch. */
    @SerializedName("occurred_at")
    Long occurredAt;

    /** Data about a failed registration event. */
    @SerializedName("registration_failed")
    RegistrationFailed registrationFailed;

    /** The type of event that occurred. */
    @SerializedName("type")
    String type;

    /** Data about a failed login event. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class LoginFailed extends StripeObject {
      /** The reason why this login failed. */
      @SerializedName("reason")
      String reason;
    }

    /** Data about a failed registration event. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class RegistrationFailed extends StripeObject {
      /** The reason why this registration failed. */
      @SerializedName("reason")
      String reason;
    }
  }

  /** Customer Evaluation Signals resource returned by the Radar Customer Evaluations API. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Signals extends StripeObject {
    @SerializedName("account_sharing")
    AccountSharing accountSharing;

    @SerializedName("multi_accounting")
    MultiAccounting multiAccounting;

    /**
     * For more details about AccountSharing, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class AccountSharing extends StripeObject {
      @SerializedName("additional_details")
      AdditionalDetails additionalDetails;

      /** Time at which the signal was evaluated. Measured in seconds since the Unix epoch. */
      @SerializedName("evaluated_at")
      Long evaluatedAt;

      /**
       * The risk level for this signal.
       *
       * <p>One of {@code elevated}, {@code highest}, {@code low}, {@code normal}, {@code
       * not_assessed}, or {@code unknown}.
       */
      @SerializedName("risk_level")
      String riskLevel;

      /** Score for this signal (between 0.0 and 100.0). */
      @SerializedName("score")
      BigDecimal score;

      /**
       * For more details about AdditionalDetails, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class AdditionalDetails extends StripeObject {
        /** Whether the email address is disposable. */
        @SerializedName("is_disposable_email")
        Boolean isDisposableEmail;
      }
    }

    /**
     * For more details about MultiAccounting, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class MultiAccounting extends StripeObject {
      @SerializedName("additional_details")
      AdditionalDetails additionalDetails;

      /** Time at which the signal was evaluated. Measured in seconds since the Unix epoch. */
      @SerializedName("evaluated_at")
      Long evaluatedAt;

      /**
       * The risk level for this signal.
       *
       * <p>One of {@code elevated}, {@code highest}, {@code low}, {@code normal}, {@code
       * not_assessed}, or {@code unknown}.
       */
      @SerializedName("risk_level")
      String riskLevel;

      /** Score for this signal (between 0.0 and 100.0). */
      @SerializedName("score")
      BigDecimal score;

      /**
       * For more details about AdditionalDetails, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class AdditionalDetails extends StripeObject {
        /** Whether the device fingerprint is reused. */
        @SerializedName("is_device_fingerprint_reuse")
        Boolean isDeviceFingerprintReuse;

        /** Whether the email address is disposable. */
        @SerializedName("is_disposable_email")
        Boolean isDisposableEmail;

        /** Whether the email address is reused. */
        @SerializedName("is_email_reuse")
        Boolean isEmailReuse;

        /** Whether the IP address is reused. */
        @SerializedName("is_ip_reuse")
        Boolean isIpReuse;
      }
    }
  }
}
