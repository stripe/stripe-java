// File generated from our OpenAPI spec
package com.stripe.model.terminal;

import com.google.gson.annotations.SerializedName;
import com.stripe.exception.StripeException;
import com.stripe.model.Charge;
import com.stripe.model.ExpandableField;
import com.stripe.model.GiftCardOperation;
import com.stripe.model.HasId;
import com.stripe.model.MetadataStore;
import com.stripe.model.PaymentIntent;
import com.stripe.model.PaymentMethod;
import com.stripe.model.Refund;
import com.stripe.model.SetupIntent;
import com.stripe.model.StripeActiveObject;
import com.stripe.model.StripeError;
import com.stripe.model.StripeObject;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.param.terminal.ReaderActivateGiftCardParams;
import com.stripe.param.terminal.ReaderCancelActionParams;
import com.stripe.param.terminal.ReaderCashoutGiftCardParams;
import com.stripe.param.terminal.ReaderCheckGiftCardBalanceParams;
import com.stripe.param.terminal.ReaderCollectInputsParams;
import com.stripe.param.terminal.ReaderCollectPaymentMethodParams;
import com.stripe.param.terminal.ReaderConfirmPaymentIntentParams;
import com.stripe.param.terminal.ReaderCreateParams;
import com.stripe.param.terminal.ReaderListParams;
import com.stripe.param.terminal.ReaderPresentPaymentMethodParams;
import com.stripe.param.terminal.ReaderProcessPaymentIntentParams;
import com.stripe.param.terminal.ReaderProcessSetupIntentParams;
import com.stripe.param.terminal.ReaderRefundPaymentParams;
import com.stripe.param.terminal.ReaderReloadGiftCardParams;
import com.stripe.param.terminal.ReaderRetrieveParams;
import com.stripe.param.terminal.ReaderSetReaderDisplayParams;
import com.stripe.param.terminal.ReaderSucceedInputCollectionParams;
import com.stripe.param.terminal.ReaderTimeoutInputCollectionParams;
import com.stripe.param.terminal.ReaderUpdateParams;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * A Reader represents a physical device for accepting payment details.
 *
 * <p>Related guide: <a href="https://docs.stripe.com/terminal/payments/connect-reader">Connecting
 * to a reader</a>
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class Reader extends ApiResource implements HasId, MetadataStore<Reader> {
  /** The most recent action performed by the reader. */
  @SerializedName("action")
  Action action;

  /** Always true for a deleted object. */
  @SerializedName("deleted")
  Boolean deleted;

  /** Details about the last deployment for this Reader. */
  @SerializedName("deployment_details")
  DeploymentDetails deploymentDetails;

  /** The DeviceDeployGroup which this reader belongs to. */
  @SerializedName("device_deploy_group")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<DeviceDeployGroup> deviceDeployGroup;

  /**
   * The reported device health of the reader. Device health is currently available only for smart
   * readers. {@code needs_attention} indicates a reported security issue. Informational only,
   * reports can originate from unauthenticated devices, so this field should not be used to block
   * payments or money movement.
   *
   * <p>One of {@code needs_attention}, {@code no_issues_detected}, or {@code unavailable}.
   */
  @SerializedName("device_health")
  String deviceHealth;

  /**
   * The reported conditions affecting the reader's device health. Empty when device health is
   * unavailable or no conditions are reported. Informational only, reports can originate from
   * unauthenticated devices, so this field should not be used to block payments or money movement.
   */
  @SerializedName("device_health_details")
  List<Reader.DeviceHealthDetail> deviceHealthDetails;

  /** The current software version of the reader. */
  @SerializedName("device_sw_version")
  String deviceSwVersion;

  /**
   * Device type of the reader.
   *
   * <p>One of {@code bbpos_chipper2x}, {@code bbpos_wisepad3}, {@code bbpos_wisepos_e}, {@code
   * mobile_phone_reader}, {@code simulated_stripe_s700}, {@code simulated_stripe_s710}, {@code
   * simulated_stripe_t600}, {@code simulated_verifone_m425}, {@code simulated_verifone_p630},
   * {@code simulated_verifone_ux700}, {@code simulated_verifone_v660p}, {@code
   * simulated_wisepos_e}, {@code stripe_m2}, {@code stripe_s700}, {@code stripe_s700_devkit},
   * {@code stripe_s710}, {@code stripe_s710_devkit}, {@code stripe_t600}, {@code
   * stripe_t600_devkit}, {@code verifone_P400}, {@code verifone_m425}, {@code verifone_p630},
   * {@code verifone_ux700}, {@code verifone_ux700_devkit}, {@code verifone_v660p}, or {@code
   * verifone_v660p_devkit}.
   */
  @SerializedName("device_type")
  String deviceType;

  /** Unique identifier for the object. */
  @Getter(onMethod_ = {@Override})
  @SerializedName("id")
  String id;

  /** The local IP address of the reader. */
  @SerializedName("ip_address")
  String ipAddress;

  /** Custom label given to the reader for easier identification. */
  @SerializedName("label")
  String label;

  /**
   * The last time this reader reported to Stripe backend. Measured in seconds since the Unix epoch.
   */
  @SerializedName("last_reported_at")
  Long lastReportedAt;

  /**
   * The last time this reader reported to Stripe backend. Timestamp is measured in milliseconds
   * since the Unix epoch. Unlike most other Stripe timestamp fields which use seconds, this field
   * uses milliseconds.
   */
  @SerializedName("last_seen_at")
  Long lastSeenAt;

  /**
   * If the object exists in live mode, the value is {@code true}. Otherwise, the value is {@code
   * false}, including for objects in a sandbox.
   */
  @SerializedName("livemode")
  Boolean livemode;

  /** The location identifier of the reader. */
  @SerializedName("location")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<Location> location;

  /**
   * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can attach
   * to an object. This can be useful for storing additional information about the object in a
   * structured format.
   */
  @Getter(onMethod_ = {@Override})
  @SerializedName("metadata")
  Map<String, String> metadata;

  /**
   * String representing the object's type. Objects of the same type share the same value.
   *
   * <p>Equal to {@code terminal.reader}.
   */
  @SerializedName("object")
  String object;

  /** Serial number of the reader. */
  @SerializedName("serial_number")
  String serialNumber;

  /** A description of software versions on this reader. */
  @SerializedName("software")
  Software software;

  /**
   * The networking status of the reader. This value is {@code null} for mobile readers. We do not
   * recommend using this field in flows that may block taking payments.
   *
   * <p>One of {@code offline}, or {@code online}.
   */
  @SerializedName("status")
  String status;

  /** Get ID of expandable {@code deviceDeployGroup} object. */
  public String getDeviceDeployGroup() {
    return (this.deviceDeployGroup != null) ? this.deviceDeployGroup.getId() : null;
  }

  public void setDeviceDeployGroup(String id) {
    this.deviceDeployGroup = ApiResource.setExpandableFieldId(id, this.deviceDeployGroup);
  }

  /** Get expanded {@code deviceDeployGroup}. */
  public DeviceDeployGroup getDeviceDeployGroupObject() {
    return (this.deviceDeployGroup != null) ? this.deviceDeployGroup.getExpanded() : null;
  }

  public void setDeviceDeployGroupObject(DeviceDeployGroup expandableObject) {
    this.deviceDeployGroup =
        new ExpandableField<DeviceDeployGroup>(expandableObject.getId(), expandableObject);
  }

  /** Get ID of expandable {@code location} object. */
  public String getLocation() {
    return (this.location != null) ? this.location.getId() : null;
  }

  public void setLocation(String id) {
    this.location = ApiResource.setExpandableFieldId(id, this.location);
  }

  /** Get expanded {@code location}. */
  public Location getLocationObject() {
    return (this.location != null) ? this.location.getExpanded() : null;
  }

  public void setLocationObject(Location expandableObject) {
    this.location = new ExpandableField<Location>(expandableObject.getId(), expandableObject);
  }

  /** Initiates a gift card activation flow on a Reader and optionally sets its balance. */
  public Reader activateGiftCard(Map<String, Object> params) throws StripeException {
    return activateGiftCard(params, (RequestOptions) null);
  }

  /** Initiates a gift card activation flow on a Reader and optionally sets its balance. */
  public Reader activateGiftCard(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/activate_gift_card", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, Reader.class);
  }

  /** Initiates a gift card activation flow on a Reader and optionally sets its balance. */
  public Reader activateGiftCard(ReaderActivateGiftCardParams params) throws StripeException {
    return activateGiftCard(params, (RequestOptions) null);
  }

  /** Initiates a gift card activation flow on a Reader and optionally sets its balance. */
  public Reader activateGiftCard(ReaderActivateGiftCardParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/activate_gift_card", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, Reader.class);
  }

  /**
   * Cancels the current reader action. See <a
   * href="https://stripe.com/docs/terminal/payments/collect-card-payment?terminal-sdk-platform=server-driven#programmatic-cancellation">Programmatic
   * Cancellation</a> for more details.
   */
  public Reader cancelAction() throws StripeException {
    return cancelAction((Map<String, Object>) null, (RequestOptions) null);
  }

  /**
   * Cancels the current reader action. See <a
   * href="https://stripe.com/docs/terminal/payments/collect-card-payment?terminal-sdk-platform=server-driven#programmatic-cancellation">Programmatic
   * Cancellation</a> for more details.
   */
  public Reader cancelAction(RequestOptions options) throws StripeException {
    return cancelAction((Map<String, Object>) null, options);
  }

  /**
   * Cancels the current reader action. See <a
   * href="https://stripe.com/docs/terminal/payments/collect-card-payment?terminal-sdk-platform=server-driven#programmatic-cancellation">Programmatic
   * Cancellation</a> for more details.
   */
  public Reader cancelAction(Map<String, Object> params) throws StripeException {
    return cancelAction(params, (RequestOptions) null);
  }

  /**
   * Cancels the current reader action. See <a
   * href="https://stripe.com/docs/terminal/payments/collect-card-payment?terminal-sdk-platform=server-driven#programmatic-cancellation">Programmatic
   * Cancellation</a> for more details.
   */
  public Reader cancelAction(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/cancel_action", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, Reader.class);
  }

  /**
   * Cancels the current reader action. See <a
   * href="https://stripe.com/docs/terminal/payments/collect-card-payment?terminal-sdk-platform=server-driven#programmatic-cancellation">Programmatic
   * Cancellation</a> for more details.
   */
  public Reader cancelAction(ReaderCancelActionParams params) throws StripeException {
    return cancelAction(params, (RequestOptions) null);
  }

  /**
   * Cancels the current reader action. See <a
   * href="https://stripe.com/docs/terminal/payments/collect-card-payment?terminal-sdk-platform=server-driven#programmatic-cancellation">Programmatic
   * Cancellation</a> for more details.
   */
  public Reader cancelAction(ReaderCancelActionParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/cancel_action", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, Reader.class);
  }

  /** Initiates a gift card cashout flow on a Reader. A cashout sets the gift card balance to 0. */
  public Reader cashoutGiftCard(Map<String, Object> params) throws StripeException {
    return cashoutGiftCard(params, (RequestOptions) null);
  }

  /** Initiates a gift card cashout flow on a Reader. A cashout sets the gift card balance to 0. */
  public Reader cashoutGiftCard(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/cashout_gift_card", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, Reader.class);
  }

  /** Initiates a gift card cashout flow on a Reader. A cashout sets the gift card balance to 0. */
  public Reader cashoutGiftCard(ReaderCashoutGiftCardParams params) throws StripeException {
    return cashoutGiftCard(params, (RequestOptions) null);
  }

  /** Initiates a gift card cashout flow on a Reader. A cashout sets the gift card balance to 0. */
  public Reader cashoutGiftCard(ReaderCashoutGiftCardParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/cashout_gift_card", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, Reader.class);
  }

  /** Initiates a gift card balance check flow on a Reader. */
  public Reader checkGiftCardBalance(Map<String, Object> params) throws StripeException {
    return checkGiftCardBalance(params, (RequestOptions) null);
  }

  /** Initiates a gift card balance check flow on a Reader. */
  public Reader checkGiftCardBalance(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/check_gift_card_balance",
            ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, Reader.class);
  }

  /** Initiates a gift card balance check flow on a Reader. */
  public Reader checkGiftCardBalance(ReaderCheckGiftCardBalanceParams params)
      throws StripeException {
    return checkGiftCardBalance(params, (RequestOptions) null);
  }

  /** Initiates a gift card balance check flow on a Reader. */
  public Reader checkGiftCardBalance(
      ReaderCheckGiftCardBalanceParams params, RequestOptions options) throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/check_gift_card_balance",
            ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, Reader.class);
  }

  /**
   * Initiates an <a href="https://stripe.com/docs/terminal/features/collect-inputs">input
   * collection flow</a> on a Reader to display input forms and collect information from your
   * customers.
   */
  public Reader collectInputs(Map<String, Object> params) throws StripeException {
    return collectInputs(params, (RequestOptions) null);
  }

  /**
   * Initiates an <a href="https://stripe.com/docs/terminal/features/collect-inputs">input
   * collection flow</a> on a Reader to display input forms and collect information from your
   * customers.
   */
  public Reader collectInputs(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/collect_inputs", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, Reader.class);
  }

  /**
   * Initiates an <a href="https://stripe.com/docs/terminal/features/collect-inputs">input
   * collection flow</a> on a Reader to display input forms and collect information from your
   * customers.
   */
  public Reader collectInputs(ReaderCollectInputsParams params) throws StripeException {
    return collectInputs(params, (RequestOptions) null);
  }

  /**
   * Initiates an <a href="https://stripe.com/docs/terminal/features/collect-inputs">input
   * collection flow</a> on a Reader to display input forms and collect information from your
   * customers.
   */
  public Reader collectInputs(ReaderCollectInputsParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/collect_inputs", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, Reader.class);
  }

  /**
   * Initiates a payment flow on a Reader and updates the PaymentIntent with card details before
   * manual confirmation. See <a
   * href="https://stripe.com/docs/terminal/payments/collect-card-payment?terminal-sdk-platform=server-driven&process=inspect#collect-a-paymentmethod">Collecting
   * a Payment method</a> for more details.
   */
  public Reader collectPaymentMethod(Map<String, Object> params) throws StripeException {
    return collectPaymentMethod(params, (RequestOptions) null);
  }

  /**
   * Initiates a payment flow on a Reader and updates the PaymentIntent with card details before
   * manual confirmation. See <a
   * href="https://stripe.com/docs/terminal/payments/collect-card-payment?terminal-sdk-platform=server-driven&process=inspect#collect-a-paymentmethod">Collecting
   * a Payment method</a> for more details.
   */
  public Reader collectPaymentMethod(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/collect_payment_method",
            ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, Reader.class);
  }

  /**
   * Initiates a payment flow on a Reader and updates the PaymentIntent with card details before
   * manual confirmation. See <a
   * href="https://stripe.com/docs/terminal/payments/collect-card-payment?terminal-sdk-platform=server-driven&process=inspect#collect-a-paymentmethod">Collecting
   * a Payment method</a> for more details.
   */
  public Reader collectPaymentMethod(ReaderCollectPaymentMethodParams params)
      throws StripeException {
    return collectPaymentMethod(params, (RequestOptions) null);
  }

  /**
   * Initiates a payment flow on a Reader and updates the PaymentIntent with card details before
   * manual confirmation. See <a
   * href="https://stripe.com/docs/terminal/payments/collect-card-payment?terminal-sdk-platform=server-driven&process=inspect#collect-a-paymentmethod">Collecting
   * a Payment method</a> for more details.
   */
  public Reader collectPaymentMethod(
      ReaderCollectPaymentMethodParams params, RequestOptions options) throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/collect_payment_method",
            ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, Reader.class);
  }

  /**
   * Finalizes a payment on a Reader. See <a
   * href="https://stripe.com/docs/terminal/payments/collect-card-payment?terminal-sdk-platform=server-driven&process=inspect#confirm-the-paymentintent">Confirming
   * a Payment</a> for more details.
   */
  public Reader confirmPaymentIntent(Map<String, Object> params) throws StripeException {
    return confirmPaymentIntent(params, (RequestOptions) null);
  }

  /**
   * Finalizes a payment on a Reader. See <a
   * href="https://stripe.com/docs/terminal/payments/collect-card-payment?terminal-sdk-platform=server-driven&process=inspect#confirm-the-paymentintent">Confirming
   * a Payment</a> for more details.
   */
  public Reader confirmPaymentIntent(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/confirm_payment_intent",
            ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, Reader.class);
  }

  /**
   * Finalizes a payment on a Reader. See <a
   * href="https://stripe.com/docs/terminal/payments/collect-card-payment?terminal-sdk-platform=server-driven&process=inspect#confirm-the-paymentintent">Confirming
   * a Payment</a> for more details.
   */
  public Reader confirmPaymentIntent(ReaderConfirmPaymentIntentParams params)
      throws StripeException {
    return confirmPaymentIntent(params, (RequestOptions) null);
  }

  /**
   * Finalizes a payment on a Reader. See <a
   * href="https://stripe.com/docs/terminal/payments/collect-card-payment?terminal-sdk-platform=server-driven&process=inspect#confirm-the-paymentintent">Confirming
   * a Payment</a> for more details.
   */
  public Reader confirmPaymentIntent(
      ReaderConfirmPaymentIntentParams params, RequestOptions options) throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/confirm_payment_intent",
            ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, Reader.class);
  }

  /** Creates a new {@code Reader} object. */
  public static Reader create(Map<String, Object> params) throws StripeException {
    return create(params, (RequestOptions) null);
  }

  /** Creates a new {@code Reader} object. */
  public static Reader create(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = "/v1/terminal/readers";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getGlobalResponseGetter().request(request, Reader.class);
  }

  /** Creates a new {@code Reader} object. */
  public static Reader create(ReaderCreateParams params) throws StripeException {
    return create(params, (RequestOptions) null);
  }

  /** Creates a new {@code Reader} object. */
  public static Reader create(ReaderCreateParams params, RequestOptions options)
      throws StripeException {
    String path = "/v1/terminal/readers";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, Reader.class);
  }

  /** Deletes a {@code Reader} object. */
  public Reader delete() throws StripeException {
    return delete((Map<String, Object>) null, (RequestOptions) null);
  }

  /** Deletes a {@code Reader} object. */
  public Reader delete(RequestOptions options) throws StripeException {
    return delete((Map<String, Object>) null, options);
  }

  /** Deletes a {@code Reader} object. */
  public Reader delete(Map<String, Object> params) throws StripeException {
    return delete(params, (RequestOptions) null);
  }

  /** Deletes a {@code Reader} object. */
  public Reader delete(Map<String, Object> params, RequestOptions options) throws StripeException {
    String path = String.format("/v1/terminal/readers/%s", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.DELETE, path, params, options);
    return getResponseGetter().request(request, Reader.class);
  }

  /** Returns a list of {@code Reader} objects. */
  public static ReaderCollection list(Map<String, Object> params) throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /** Returns a list of {@code Reader} objects. */
  public static ReaderCollection list(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = "/v1/terminal/readers";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, ReaderCollection.class);
  }

  /** Returns a list of {@code Reader} objects. */
  public static ReaderCollection list(ReaderListParams params) throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /** Returns a list of {@code Reader} objects. */
  public static ReaderCollection list(ReaderListParams params, RequestOptions options)
      throws StripeException {
    String path = "/v1/terminal/readers";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, ReaderCollection.class);
  }

  /**
   * Initiates a payment flow on a Reader. See <a
   * href="https://stripe.com/docs/terminal/payments/collect-card-payment?terminal-sdk-platform=server-driven&process=immediately#process-payment">process
   * the payment</a> for more details.
   */
  public Reader processPaymentIntent(Map<String, Object> params) throws StripeException {
    return processPaymentIntent(params, (RequestOptions) null);
  }

  /**
   * Initiates a payment flow on a Reader. See <a
   * href="https://stripe.com/docs/terminal/payments/collect-card-payment?terminal-sdk-platform=server-driven&process=immediately#process-payment">process
   * the payment</a> for more details.
   */
  public Reader processPaymentIntent(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/process_payment_intent",
            ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, Reader.class);
  }

  /**
   * Initiates a payment flow on a Reader. See <a
   * href="https://stripe.com/docs/terminal/payments/collect-card-payment?terminal-sdk-platform=server-driven&process=immediately#process-payment">process
   * the payment</a> for more details.
   */
  public Reader processPaymentIntent(ReaderProcessPaymentIntentParams params)
      throws StripeException {
    return processPaymentIntent(params, (RequestOptions) null);
  }

  /**
   * Initiates a payment flow on a Reader. See <a
   * href="https://stripe.com/docs/terminal/payments/collect-card-payment?terminal-sdk-platform=server-driven&process=immediately#process-payment">process
   * the payment</a> for more details.
   */
  public Reader processPaymentIntent(
      ReaderProcessPaymentIntentParams params, RequestOptions options) throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/process_payment_intent",
            ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, Reader.class);
  }

  /**
   * Initiates a SetupIntent flow on a Reader. See <a
   * href="https://stripe.com/docs/terminal/features/saving-payment-details/save-directly">Save
   * directly without charging</a> for more details.
   */
  public Reader processSetupIntent(Map<String, Object> params) throws StripeException {
    return processSetupIntent(params, (RequestOptions) null);
  }

  /**
   * Initiates a SetupIntent flow on a Reader. See <a
   * href="https://stripe.com/docs/terminal/features/saving-payment-details/save-directly">Save
   * directly without charging</a> for more details.
   */
  public Reader processSetupIntent(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/process_setup_intent", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, Reader.class);
  }

  /**
   * Initiates a SetupIntent flow on a Reader. See <a
   * href="https://stripe.com/docs/terminal/features/saving-payment-details/save-directly">Save
   * directly without charging</a> for more details.
   */
  public Reader processSetupIntent(ReaderProcessSetupIntentParams params) throws StripeException {
    return processSetupIntent(params, (RequestOptions) null);
  }

  /**
   * Initiates a SetupIntent flow on a Reader. See <a
   * href="https://stripe.com/docs/terminal/features/saving-payment-details/save-directly">Save
   * directly without charging</a> for more details.
   */
  public Reader processSetupIntent(ReaderProcessSetupIntentParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/process_setup_intent", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, Reader.class);
  }

  /**
   * Initiates an in-person refund on a Reader. See <a
   * href="https://stripe.com/docs/terminal/payments/regional?integration-country=CA#refund-an-interac-payment">Refund
   * an Interac Payment</a> for more details.
   */
  public Reader refundPayment() throws StripeException {
    return refundPayment((Map<String, Object>) null, (RequestOptions) null);
  }

  /**
   * Initiates an in-person refund on a Reader. See <a
   * href="https://stripe.com/docs/terminal/payments/regional?integration-country=CA#refund-an-interac-payment">Refund
   * an Interac Payment</a> for more details.
   */
  public Reader refundPayment(RequestOptions options) throws StripeException {
    return refundPayment((Map<String, Object>) null, options);
  }

  /**
   * Initiates an in-person refund on a Reader. See <a
   * href="https://stripe.com/docs/terminal/payments/regional?integration-country=CA#refund-an-interac-payment">Refund
   * an Interac Payment</a> for more details.
   */
  public Reader refundPayment(Map<String, Object> params) throws StripeException {
    return refundPayment(params, (RequestOptions) null);
  }

  /**
   * Initiates an in-person refund on a Reader. See <a
   * href="https://stripe.com/docs/terminal/payments/regional?integration-country=CA#refund-an-interac-payment">Refund
   * an Interac Payment</a> for more details.
   */
  public Reader refundPayment(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/refund_payment", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, Reader.class);
  }

  /**
   * Initiates an in-person refund on a Reader. See <a
   * href="https://stripe.com/docs/terminal/payments/regional?integration-country=CA#refund-an-interac-payment">Refund
   * an Interac Payment</a> for more details.
   */
  public Reader refundPayment(ReaderRefundPaymentParams params) throws StripeException {
    return refundPayment(params, (RequestOptions) null);
  }

  /**
   * Initiates an in-person refund on a Reader. See <a
   * href="https://stripe.com/docs/terminal/payments/regional?integration-country=CA#refund-an-interac-payment">Refund
   * an Interac Payment</a> for more details.
   */
  public Reader refundPayment(ReaderRefundPaymentParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/refund_payment", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, Reader.class);
  }

  /**
   * Initiates a gift card reload flow on a Reader by adding the specified amount to its balance.
   */
  public Reader reloadGiftCard(Map<String, Object> params) throws StripeException {
    return reloadGiftCard(params, (RequestOptions) null);
  }

  /**
   * Initiates a gift card reload flow on a Reader by adding the specified amount to its balance.
   */
  public Reader reloadGiftCard(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/reload_gift_card", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, Reader.class);
  }

  /**
   * Initiates a gift card reload flow on a Reader by adding the specified amount to its balance.
   */
  public Reader reloadGiftCard(ReaderReloadGiftCardParams params) throws StripeException {
    return reloadGiftCard(params, (RequestOptions) null);
  }

  /**
   * Initiates a gift card reload flow on a Reader by adding the specified amount to its balance.
   */
  public Reader reloadGiftCard(ReaderReloadGiftCardParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/reload_gift_card", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, Reader.class);
  }

  /** Retrieves a {@code Reader} object. */
  public static Reader retrieve(String reader) throws StripeException {
    return retrieve(reader, (Map<String, Object>) null, (RequestOptions) null);
  }

  /** Retrieves a {@code Reader} object. */
  public static Reader retrieve(String reader, RequestOptions options) throws StripeException {
    return retrieve(reader, (Map<String, Object>) null, options);
  }

  /** Retrieves a {@code Reader} object. */
  public static Reader retrieve(String reader, Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = String.format("/v1/terminal/readers/%s", ApiResource.urlEncodeId(reader));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, Reader.class);
  }

  /** Retrieves a {@code Reader} object. */
  public static Reader retrieve(String reader, ReaderRetrieveParams params, RequestOptions options)
      throws StripeException {
    String path = String.format("/v1/terminal/readers/%s", ApiResource.urlEncodeId(reader));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, Reader.class);
  }

  /**
   * Sets the reader display to show <a
   * href="https://stripe.com/docs/terminal/features/display">cart details</a>.
   */
  public Reader setReaderDisplay(Map<String, Object> params) throws StripeException {
    return setReaderDisplay(params, (RequestOptions) null);
  }

  /**
   * Sets the reader display to show <a
   * href="https://stripe.com/docs/terminal/features/display">cart details</a>.
   */
  public Reader setReaderDisplay(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/set_reader_display", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, Reader.class);
  }

  /**
   * Sets the reader display to show <a
   * href="https://stripe.com/docs/terminal/features/display">cart details</a>.
   */
  public Reader setReaderDisplay(ReaderSetReaderDisplayParams params) throws StripeException {
    return setReaderDisplay(params, (RequestOptions) null);
  }

  /**
   * Sets the reader display to show <a
   * href="https://stripe.com/docs/terminal/features/display">cart details</a>.
   */
  public Reader setReaderDisplay(ReaderSetReaderDisplayParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v1/terminal/readers/%s/set_reader_display", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, Reader.class);
  }

  /**
   * Updates a {@code Reader} object by setting the values of the parameters passed. Any parameters
   * not provided will be left unchanged.
   */
  @Override
  public Reader update(Map<String, Object> params) throws StripeException {
    return update(params, (RequestOptions) null);
  }

  /**
   * Updates a {@code Reader} object by setting the values of the parameters passed. Any parameters
   * not provided will be left unchanged.
   */
  @Override
  public Reader update(Map<String, Object> params, RequestOptions options) throws StripeException {
    String path = String.format("/v1/terminal/readers/%s", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, Reader.class);
  }

  /**
   * Updates a {@code Reader} object by setting the values of the parameters passed. Any parameters
   * not provided will be left unchanged.
   */
  public Reader update(ReaderUpdateParams params) throws StripeException {
    return update(params, (RequestOptions) null);
  }

  /**
   * Updates a {@code Reader} object by setting the values of the parameters passed. Any parameters
   * not provided will be left unchanged.
   */
  public Reader update(ReaderUpdateParams params, RequestOptions options) throws StripeException {
    String path = String.format("/v1/terminal/readers/%s", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, Reader.class);
  }

  /** Represents an action performed by the reader. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Action extends StripeObject implements StripeActiveObject {
    /** Represents a reader action to activate a gift card. */
    @SerializedName("activate_gift_card")
    ActivateGiftCard activateGiftCard;

    /**
     * The reader action failed due to an <a href="https://docs.stripe.com/api/errors">API
     * error</a>. Only present when {@code status} is {@code failed} and the underlying failure was
     * an API error. Avoid parsing the {@code message} field for programmatic logic; use {@code
     * type} or {@code code} instead. The {@code message} field is for display to humans only and
     * may be updated at anytime. Requires <a
     * href="https://docs.stripe.com/terminal/readers/stripe-reader-s700-s710#reader-software-version">reader
     * version</a> 2.42 or later. Readers on older versions always return null.
     */
    @SerializedName("api_error")
    StripeError apiError;

    /** Represents a reader action to cash out a gift card. */
    @SerializedName("cashout_gift_card")
    CashoutGiftCard cashoutGiftCard;

    /** Represents a reader action to check a gift card balance. */
    @SerializedName("check_gift_card_balance")
    CheckGiftCardBalance checkGiftCardBalance;

    /** Represents a reader action to collect customer inputs. */
    @SerializedName("collect_inputs")
    CollectInputs collectInputs;

    /** Represents a reader action to collect a payment method. */
    @SerializedName("collect_payment_method")
    CollectPaymentMethod collectPaymentMethod;

    /** Represents a reader action to confirm a payment. */
    @SerializedName("confirm_payment_intent")
    ConfirmPaymentIntent confirmPaymentIntent;

    /** Represents a reader action to deactivate a gift card. */
    @SerializedName("deactivate_gift_card")
    DeactivateGiftCard deactivateGiftCard;

    /** Failure code, only set if status is {@code failed}. */
    @SerializedName("failure_code")
    String failureCode;

    /** Detailed failure message, only set if status is {@code failed}. */
    @SerializedName("failure_message")
    String failureMessage;

    /** Represents a reader action to print content. */
    @SerializedName("print_content")
    PrintContent printContent;

    /** Represents a reader action to process a payment intent. */
    @SerializedName("process_payment_intent")
    ProcessPaymentIntent processPaymentIntent;

    /** Represents a reader action to process a setup intent. */
    @SerializedName("process_setup_intent")
    ProcessSetupIntent processSetupIntent;

    /** Represents a reader action to refund a payment. */
    @SerializedName("refund_payment")
    RefundPayment refundPayment;

    /** Represents a reader action to reload a gift card. */
    @SerializedName("reload_gift_card")
    ReloadGiftCard reloadGiftCard;

    /** Represents a reader action to set the reader display. */
    @SerializedName("set_reader_display")
    SetReaderDisplay setReaderDisplay;

    /**
     * Status of the action performed by the reader.
     *
     * <p>One of {@code failed}, {@code in_progress}, or {@code succeeded}.
     */
    @SerializedName("status")
    String status;

    /**
     * Type of action performed by the reader.
     *
     * <p>One of {@code activate_gift_card}, {@code cashout_gift_card}, {@code
     * check_gift_card_balance}, {@code collect_inputs}, {@code collect_payment_method}, {@code
     * confirm_payment_intent}, {@code deactivate_gift_card}, {@code print_content}, {@code
     * process_payment_intent}, {@code process_setup_intent}, {@code refund_payment}, {@code
     * reload_gift_card}, or {@code set_reader_display}.
     */
    @SerializedName("type")
    String type;

    /** Represents a reader action to activate a gift card. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class ActivateGiftCard extends StripeObject implements StripeActiveObject {
      /** The gift card used in this reader action. */
      @SerializedName("gift_card")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<com.stripe.model.GiftCard> giftCard;

      /** The GiftCardOperation created for this reader action. */
      @SerializedName("gift_card_operation")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<GiftCardOperation> giftCardOperation;

      /** Get ID of expandable {@code giftCard} object. */
      public String getGiftCard() {
        return (this.giftCard != null) ? this.giftCard.getId() : null;
      }

      public void setGiftCard(String id) {
        this.giftCard = ApiResource.setExpandableFieldId(id, this.giftCard);
      }

      /** Get expanded {@code giftCard}. */
      public com.stripe.model.GiftCard getGiftCardObject() {
        return (this.giftCard != null) ? this.giftCard.getExpanded() : null;
      }

      public void setGiftCardObject(com.stripe.model.GiftCard expandableObject) {
        this.giftCard =
            new ExpandableField<com.stripe.model.GiftCard>(
                expandableObject.getId(), expandableObject);
      }

      /** Get ID of expandable {@code giftCardOperation} object. */
      public String getGiftCardOperation() {
        return (this.giftCardOperation != null) ? this.giftCardOperation.getId() : null;
      }

      public void setGiftCardOperation(String id) {
        this.giftCardOperation = ApiResource.setExpandableFieldId(id, this.giftCardOperation);
      }

      /** Get expanded {@code giftCardOperation}. */
      public GiftCardOperation getGiftCardOperationObject() {
        return (this.giftCardOperation != null) ? this.giftCardOperation.getExpanded() : null;
      }

      public void setGiftCardOperationObject(GiftCardOperation expandableObject) {
        this.giftCardOperation =
            new ExpandableField<GiftCardOperation>(expandableObject.getId(), expandableObject);
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(giftCard, visitor);
        visitActiveChild(giftCardOperation, visitor);
      }
    }

    /** Represents a reader action to cash out a gift card. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class CashoutGiftCard extends StripeObject implements StripeActiveObject {
      /** The gift card used in this reader action. */
      @SerializedName("gift_card")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<com.stripe.model.GiftCard> giftCard;

      /** The GiftCardOperation created for this reader action. */
      @SerializedName("gift_card_operation")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<GiftCardOperation> giftCardOperation;

      /** Get ID of expandable {@code giftCard} object. */
      public String getGiftCard() {
        return (this.giftCard != null) ? this.giftCard.getId() : null;
      }

      public void setGiftCard(String id) {
        this.giftCard = ApiResource.setExpandableFieldId(id, this.giftCard);
      }

      /** Get expanded {@code giftCard}. */
      public com.stripe.model.GiftCard getGiftCardObject() {
        return (this.giftCard != null) ? this.giftCard.getExpanded() : null;
      }

      public void setGiftCardObject(com.stripe.model.GiftCard expandableObject) {
        this.giftCard =
            new ExpandableField<com.stripe.model.GiftCard>(
                expandableObject.getId(), expandableObject);
      }

      /** Get ID of expandable {@code giftCardOperation} object. */
      public String getGiftCardOperation() {
        return (this.giftCardOperation != null) ? this.giftCardOperation.getId() : null;
      }

      public void setGiftCardOperation(String id) {
        this.giftCardOperation = ApiResource.setExpandableFieldId(id, this.giftCardOperation);
      }

      /** Get expanded {@code giftCardOperation}. */
      public GiftCardOperation getGiftCardOperationObject() {
        return (this.giftCardOperation != null) ? this.giftCardOperation.getExpanded() : null;
      }

      public void setGiftCardOperationObject(GiftCardOperation expandableObject) {
        this.giftCardOperation =
            new ExpandableField<GiftCardOperation>(expandableObject.getId(), expandableObject);
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(giftCard, visitor);
        visitActiveChild(giftCardOperation, visitor);
      }
    }

    /** Represents a reader action to check a gift card balance. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class CheckGiftCardBalance extends StripeObject implements StripeActiveObject {
      /** The gift card used in this reader action. */
      @SerializedName("gift_card")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<com.stripe.model.GiftCard> giftCard;

      /** The GiftCardOperation created for this reader action. */
      @SerializedName("gift_card_operation")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<GiftCardOperation> giftCardOperation;

      /** Get ID of expandable {@code giftCard} object. */
      public String getGiftCard() {
        return (this.giftCard != null) ? this.giftCard.getId() : null;
      }

      public void setGiftCard(String id) {
        this.giftCard = ApiResource.setExpandableFieldId(id, this.giftCard);
      }

      /** Get expanded {@code giftCard}. */
      public com.stripe.model.GiftCard getGiftCardObject() {
        return (this.giftCard != null) ? this.giftCard.getExpanded() : null;
      }

      public void setGiftCardObject(com.stripe.model.GiftCard expandableObject) {
        this.giftCard =
            new ExpandableField<com.stripe.model.GiftCard>(
                expandableObject.getId(), expandableObject);
      }

      /** Get ID of expandable {@code giftCardOperation} object. */
      public String getGiftCardOperation() {
        return (this.giftCardOperation != null) ? this.giftCardOperation.getId() : null;
      }

      public void setGiftCardOperation(String id) {
        this.giftCardOperation = ApiResource.setExpandableFieldId(id, this.giftCardOperation);
      }

      /** Get expanded {@code giftCardOperation}. */
      public GiftCardOperation getGiftCardOperationObject() {
        return (this.giftCardOperation != null) ? this.giftCardOperation.getExpanded() : null;
      }

      public void setGiftCardOperationObject(GiftCardOperation expandableObject) {
        this.giftCardOperation =
            new ExpandableField<GiftCardOperation>(expandableObject.getId(), expandableObject);
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(giftCard, visitor);
        visitActiveChild(giftCardOperation, visitor);
      }
    }

    /** Represents a reader action to collect customer inputs. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class CollectInputs extends StripeObject {
      /** List of inputs to be collected. */
      @SerializedName("inputs")
      List<Reader.Action.CollectInputs.Input> inputs;

      /**
       * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can
       * attach to an object. This can be useful for storing additional information about the object
       * in a structured format.
       */
      @SerializedName("metadata")
      Map<String, String> metadata;

      /** Represents an input to be collected using the reader. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Input extends StripeObject {
        /** Default text of input being collected. */
        @SerializedName("custom_text")
        CustomText customText;

        /** Information about a email being collected using a reader. */
        @SerializedName("email")
        Email email;

        /** Information about a number being collected using a reader. */
        @SerializedName("numeric")
        Numeric numeric;

        /** Information about a phone number being collected using a reader. */
        @SerializedName("phone")
        Phone phone;

        /** Indicate that this input is required, disabling the skip button. */
        @SerializedName("required")
        Boolean required;

        /** Information about a selection being collected using a reader. */
        @SerializedName("selection")
        Selection selection;

        /** Information about a signature being collected using a reader. */
        @SerializedName("signature")
        Signature signature;

        /** Indicate that this input was skipped by the user. */
        @SerializedName("skipped")
        Boolean skipped;

        /** Information about text being collected using a reader. */
        @SerializedName("text")
        Text text;

        /** List of toggles being collected. Values are present if collection is complete. */
        @SerializedName("toggles")
        List<Reader.Action.CollectInputs.Input.Toggle> toggles;

        /**
         * Type of input being collected.
         *
         * <p>One of {@code email}, {@code numeric}, {@code phone}, {@code selection}, {@code
         * signature}, or {@code text}.
         */
        @SerializedName("type")
        String type;

        /** Represents custom text to be displayed when collecting the input using a reader. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class CustomText extends StripeObject {
          /** Customize the default description for this input. */
          @SerializedName("description")
          String description;

          /** Customize the default label for this input's skip button. */
          @SerializedName("skip_button")
          String skipButton;

          /** Customize the default label for this input's submit button. */
          @SerializedName("submit_button")
          String submitButton;

          /** Customize the default title for this input. */
          @SerializedName("title")
          String title;
        }

        /** Information about a email being collected using a reader. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Email extends StripeObject {
          /** The collected email address. */
          @SerializedName("value")
          String value;
        }

        /** Information about a number being collected using a reader. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Numeric extends StripeObject {
          /** The collected number. */
          @SerializedName("value")
          String value;
        }

        /** Information about a phone number being collected using a reader. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Phone extends StripeObject {
          /** The collected phone number. */
          @SerializedName("value")
          String value;
        }

        /** Information about a selection being collected using a reader. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Selection extends StripeObject implements HasId {
          /** List of possible choices to be selected. */
          @SerializedName("choices")
          List<Reader.Action.CollectInputs.Input.Selection.Choice> choices;

          /** The id of the selected choice. */
          @Getter(onMethod_ = {@Override})
          @SerializedName("id")
          String id;

          /** The text of the selected choice. */
          @SerializedName("text")
          String text;

          /** Choice to be selected on a Reader. */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Choice extends StripeObject implements HasId {
            /** The identifier for the selected choice. Maximum 50 characters. */
            @Getter(onMethod_ = {@Override})
            @SerializedName("id")
            String id;

            /** The button style for the choice. Can be {@code primary} or {@code secondary}. */
            @SerializedName("style")
            String style;

            /** The text to be selected. Maximum 30 characters. */
            @SerializedName("text")
            String text;
          }
        }

        /** Information about a signature being collected using a reader. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Signature extends StripeObject {
          /** The File ID of a collected signature image. */
          @SerializedName("value")
          String value;
        }

        /** Information about text being collected using a reader. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Text extends StripeObject {
          /** The collected text value. */
          @SerializedName("value")
          String value;
        }

        /** Information about an input's toggle. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Toggle extends StripeObject {
          /** The toggle's default value. Can be {@code enabled} or {@code disabled}. */
          @SerializedName("default_value")
          String defaultValue;

          /** The toggle's description text. Maximum 50 characters. */
          @SerializedName("description")
          String description;

          /** The toggle's title text. Maximum 50 characters. */
          @SerializedName("title")
          String title;

          /** The toggle's collected value. Can be {@code enabled} or {@code disabled}. */
          @SerializedName("value")
          String value;
        }
      }
    }

    /** Represents a reader action to collect a payment method. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class CollectPaymentMethod extends StripeObject implements StripeActiveObject {
      /** Account the payment intent belongs to. */
      @SerializedName("account")
      String account;

      /** Represents a per-transaction override of a reader configuration. */
      @SerializedName("collect_config")
      CollectConfig collectConfig;

      /**
       * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency
       * code</a>, in lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported
       * currency</a>.
       */
      @SerializedName("currency")
      String currency;

      /** Most recent PaymentIntent processed by the reader. */
      @SerializedName("payment_intent")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<PaymentIntent> paymentIntent;

      /**
       * PaymentMethod objects represent your customer's payment instruments. You can use them with
       * <a href="https://docs.stripe.com/payments/payment-intents">PaymentIntents</a> to collect
       * payments or save them to Customer objects to store instrument details for future payments.
       *
       * <p>Related guides: <a href="https://docs.stripe.com/payments/payment-methods">Payment
       * Methods</a> and <a href="https://docs.stripe.com/payments/more-payment-scenarios">More
       * Payment Scenarios</a>.
       */
      @SerializedName("payment_method")
      PaymentMethod paymentMethod;

      /** Represents a surcharge to be displayed on the reader. */
      @SerializedName("surcharge")
      Surcharge surcharge;

      /** Get ID of expandable {@code paymentIntent} object. */
      public String getPaymentIntent() {
        return (this.paymentIntent != null) ? this.paymentIntent.getId() : null;
      }

      public void setPaymentIntent(String id) {
        this.paymentIntent = ApiResource.setExpandableFieldId(id, this.paymentIntent);
      }

      /** Get expanded {@code paymentIntent}. */
      public PaymentIntent getPaymentIntentObject() {
        return (this.paymentIntent != null) ? this.paymentIntent.getExpanded() : null;
      }

      public void setPaymentIntentObject(PaymentIntent expandableObject) {
        this.paymentIntent =
            new ExpandableField<PaymentIntent>(expandableObject.getId(), expandableObject);
      }

      /** Represents a per-transaction override of a reader configuration. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class CollectConfig extends StripeObject {
        /** Enable customer-initiated cancellation when processing this payment. */
        @SerializedName("enable_customer_cancellation")
        Boolean enableCustomerCancellation;

        /** Override showing a tipping selection screen on this transaction. */
        @SerializedName("skip_tipping")
        Boolean skipTipping;

        /** Surcharge notice to be displayed to the cardholder on the reader screen. */
        @SerializedName("surcharge_notice")
        String surchargeNotice;

        /** Represents a per-transaction tipping configuration. */
        @SerializedName("tipping")
        Tipping tipping;

        /** Represents a per-transaction tipping configuration. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Tipping extends StripeObject {
          /**
           * Amount used to calculate tip suggestions on tipping selection screen for this
           * transaction. Must be a non-negative integer in the smallest currency unit (e.g., 100
           * cents to represent $1.00 or 100 to represent ¥100, a zero-decimal currency).
           */
          @SerializedName("amount_eligible")
          Long amountEligible;
        }
      }

      /** Represents a surcharge to be displayed on the reader. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Surcharge extends StripeObject {
        /**
         * The maximum surcharge amount allowed for this PaymentIntent. Not returned when surcharge
         * validation is disabled.
         */
        @SerializedName("maximum_amount")
        Long maximumAmount;

        /**
         * Whether a surcharge can be applied to this PaymentIntent.
         *
         * <p>One of {@code available}, or {@code unavailable}.
         */
        @SerializedName("status")
        String status;
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(paymentIntent, visitor);
        visitActiveChild(paymentMethod, visitor);
      }
    }

    /** Represents a reader action to confirm a payment. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class ConfirmPaymentIntent extends StripeObject implements StripeActiveObject {
      /** Account the payment intent belongs to. */
      @SerializedName("account")
      String account;

      /** Represents a per-transaction override of a reader configuration. */
      @SerializedName("confirm_config")
      ConfirmConfig confirmConfig;

      /**
       * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency
       * code</a>, in lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported
       * currency</a>.
       */
      @SerializedName("currency")
      String currency;

      /** Most recent PaymentIntent processed by the reader. */
      @SerializedName("payment_intent")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<PaymentIntent> paymentIntent;

      /** Get ID of expandable {@code paymentIntent} object. */
      public String getPaymentIntent() {
        return (this.paymentIntent != null) ? this.paymentIntent.getId() : null;
      }

      public void setPaymentIntent(String id) {
        this.paymentIntent = ApiResource.setExpandableFieldId(id, this.paymentIntent);
      }

      /** Get expanded {@code paymentIntent}. */
      public PaymentIntent getPaymentIntentObject() {
        return (this.paymentIntent != null) ? this.paymentIntent.getExpanded() : null;
      }

      public void setPaymentIntentObject(PaymentIntent expandableObject) {
        this.paymentIntent =
            new ExpandableField<PaymentIntent>(expandableObject.getId(), expandableObject);
      }

      /** Represents a per-transaction override of a reader configuration. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class ConfirmConfig extends StripeObject {
        /** Surcharge amount to be used when confirming the PaymentIntent. */
        @SerializedName("amount_surcharge")
        Long amountSurcharge;

        /**
         * If the customer doesn't abandon authenticating the payment, they're redirected to this
         * URL after completion.
         */
        @SerializedName("return_url")
        String returnUrl;

        /** Configure surcharge related parameters for the transaction. */
        @SerializedName("surcharge")
        Surcharge surcharge;

        /** Represents surcharge configuration for a transaction. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Surcharge extends StripeObject {
          /** Surcharge amount to be used when confirming the PaymentIntent. */
          @SerializedName("amount")
          Long amount;

          /** The consent information for the surcharge. */
          @SerializedName("consent")
          Consent consent;

          /** Represents surcharge consent configuration for a transaction. */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Consent extends StripeObject {
            /**
             * Surcharge amount to be used when confirming the PaymentIntent
             *
             * <p>One of {@code disabled}, or {@code enabled}.
             */
            @SerializedName("collection")
            String collection;

            /** The notice to display to the customer when collecting consent for surcharging. */
            @SerializedName("notice")
            String notice;
          }
        }
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(paymentIntent, visitor);
      }
    }

    /** Represents a reader action to deactivate a gift card. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class DeactivateGiftCard extends StripeObject implements StripeActiveObject {
      /** The gift card used in this reader action. */
      @SerializedName("gift_card")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<com.stripe.model.GiftCard> giftCard;

      /** The GiftCardOperation created for this reader action. */
      @SerializedName("gift_card_operation")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<GiftCardOperation> giftCardOperation;

      /** Get ID of expandable {@code giftCard} object. */
      public String getGiftCard() {
        return (this.giftCard != null) ? this.giftCard.getId() : null;
      }

      public void setGiftCard(String id) {
        this.giftCard = ApiResource.setExpandableFieldId(id, this.giftCard);
      }

      /** Get expanded {@code giftCard}. */
      public com.stripe.model.GiftCard getGiftCardObject() {
        return (this.giftCard != null) ? this.giftCard.getExpanded() : null;
      }

      public void setGiftCardObject(com.stripe.model.GiftCard expandableObject) {
        this.giftCard =
            new ExpandableField<com.stripe.model.GiftCard>(
                expandableObject.getId(), expandableObject);
      }

      /** Get ID of expandable {@code giftCardOperation} object. */
      public String getGiftCardOperation() {
        return (this.giftCardOperation != null) ? this.giftCardOperation.getId() : null;
      }

      public void setGiftCardOperation(String id) {
        this.giftCardOperation = ApiResource.setExpandableFieldId(id, this.giftCardOperation);
      }

      /** Get expanded {@code giftCardOperation}. */
      public GiftCardOperation getGiftCardOperationObject() {
        return (this.giftCardOperation != null) ? this.giftCardOperation.getExpanded() : null;
      }

      public void setGiftCardOperationObject(GiftCardOperation expandableObject) {
        this.giftCardOperation =
            new ExpandableField<GiftCardOperation>(expandableObject.getId(), expandableObject);
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(giftCard, visitor);
        visitActiveChild(giftCardOperation, visitor);
      }
    }

    /** Represents a reader action to print content. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class PrintContent extends StripeObject {
      /** Metadata of an uploaded file. */
      @SerializedName("image")
      Image image;

      /**
       * The type of content to print. Currently supports {@code image}.
       *
       * <p>Equal to {@code image}.
       */
      @SerializedName("type")
      String type;

      /** Metadata of an uploaded file. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Image extends StripeObject {
        /** Creation time of the object (in seconds since the Unix epoch). */
        @SerializedName("created_at")
        Long createdAt;

        /** The original name of the uploaded file (e.g. {@code receipt.png}). */
        @SerializedName("filename")
        String filename;

        /** The size (in bytes) of the uploaded file. */
        @SerializedName("size")
        Long size;

        /** The format of the uploaded file. */
        @SerializedName("type")
        String type;
      }
    }

    /** Represents a reader action to process a payment intent. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class ProcessPaymentIntent extends StripeObject implements StripeActiveObject {
      /** Account the payment intent belongs to. */
      @SerializedName("account")
      String account;

      /** Most recent PaymentIntent processed by the reader. */
      @SerializedName("payment_intent")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<PaymentIntent> paymentIntent;

      /** Represents a per-transaction override of a reader configuration. */
      @SerializedName("process_config")
      ProcessConfig processConfig;

      /** Get ID of expandable {@code paymentIntent} object. */
      public String getPaymentIntent() {
        return (this.paymentIntent != null) ? this.paymentIntent.getId() : null;
      }

      public void setPaymentIntent(String id) {
        this.paymentIntent = ApiResource.setExpandableFieldId(id, this.paymentIntent);
      }

      /** Get expanded {@code paymentIntent}. */
      public PaymentIntent getPaymentIntentObject() {
        return (this.paymentIntent != null) ? this.paymentIntent.getExpanded() : null;
      }

      public void setPaymentIntentObject(PaymentIntent expandableObject) {
        this.paymentIntent =
            new ExpandableField<PaymentIntent>(expandableObject.getId(), expandableObject);
      }

      /** Represents a per-transaction override of a reader configuration. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class ProcessConfig extends StripeObject {
        /** Enable customer-initiated cancellation when processing this payment. */
        @SerializedName("enable_customer_cancellation")
        Boolean enableCustomerCancellation;

        /**
         * If the customer doesn't abandon authenticating the payment, they're redirected to this
         * URL after completion.
         */
        @SerializedName("return_url")
        String returnUrl;

        /** Override showing a tipping selection screen on this transaction. */
        @SerializedName("skip_tipping")
        Boolean skipTipping;

        /** Represents a per-transaction tipping configuration. */
        @SerializedName("tipping")
        Tipping tipping;

        /** Represents a per-transaction tipping configuration. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Tipping extends StripeObject {
          /**
           * Amount used to calculate tip suggestions on tipping selection screen for this
           * transaction. Must be a non-negative integer in the smallest currency unit (e.g., 100
           * cents to represent $1.00 or 100 to represent ¥100, a zero-decimal currency).
           */
          @SerializedName("amount_eligible")
          Long amountEligible;
        }
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(paymentIntent, visitor);
      }
    }

    /** Represents a reader action to process a setup intent. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class ProcessSetupIntent extends StripeObject implements StripeActiveObject {
      /**
       * ID of a card PaymentMethod generated from the card_present PaymentMethod that may be
       * attached to a Customer for future transactions. Only present if it was possible to generate
       * a card PaymentMethod.
       */
      @SerializedName("generated_card")
      String generatedCard;

      /** Represents a per-setup override of a reader configuration. */
      @SerializedName("process_config")
      ProcessConfig processConfig;

      /** Most recent SetupIntent processed by the reader. */
      @SerializedName("setup_intent")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<SetupIntent> setupIntent;

      /** Get ID of expandable {@code setupIntent} object. */
      public String getSetupIntent() {
        return (this.setupIntent != null) ? this.setupIntent.getId() : null;
      }

      public void setSetupIntent(String id) {
        this.setupIntent = ApiResource.setExpandableFieldId(id, this.setupIntent);
      }

      /** Get expanded {@code setupIntent}. */
      public SetupIntent getSetupIntentObject() {
        return (this.setupIntent != null) ? this.setupIntent.getExpanded() : null;
      }

      public void setSetupIntentObject(SetupIntent expandableObject) {
        this.setupIntent =
            new ExpandableField<SetupIntent>(expandableObject.getId(), expandableObject);
      }

      /** Represents a per-setup override of a reader configuration. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class ProcessConfig extends StripeObject {
        /** Enable customer-initiated cancellation when processing this SetupIntent. */
        @SerializedName("enable_customer_cancellation")
        Boolean enableCustomerCancellation;
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(setupIntent, visitor);
      }
    }

    /** Represents a reader action to refund a payment. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class RefundPayment extends StripeObject implements StripeActiveObject {
      /** Account the payment intent belongs to. */
      @SerializedName("account")
      String account;

      /** The amount being refunded. */
      @SerializedName("amount")
      Long amount;

      /** Charge that is being refunded. */
      @SerializedName("charge")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<Charge> charge;

      /**
       * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can
       * attach to an object. This can be useful for storing additional information about the object
       * in a structured format.
       */
      @SerializedName("metadata")
      Map<String, String> metadata;

      /** Payment intent that is being refunded. */
      @SerializedName("payment_intent")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<PaymentIntent> paymentIntent;

      /**
       * The reason for the refund.
       *
       * <p>One of {@code duplicate}, {@code fraudulent}, or {@code requested_by_customer}.
       */
      @SerializedName("reason")
      String reason;

      /** Unique identifier for the refund object. */
      @SerializedName("refund")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<Refund> refund;

      /**
       * Boolean indicating whether the application fee should be refunded when refunding this
       * charge. If a full charge refund is given, the full application fee will be refunded.
       * Otherwise, the application fee will be refunded in an amount proportional to the amount of
       * the charge refunded. An application fee can be refunded only by the application that
       * created the charge.
       */
      @SerializedName("refund_application_fee")
      Boolean refundApplicationFee;

      /** Represents a per-transaction override of a reader configuration. */
      @SerializedName("refund_payment_config")
      RefundPaymentConfig refundPaymentConfig;

      /**
       * Boolean indicating whether the transfer should be reversed when refunding this charge. The
       * transfer will be reversed proportionally to the amount being refunded (either the entire or
       * partial amount). A transfer can be reversed only by the application that created the
       * charge.
       */
      @SerializedName("reverse_transfer")
      Boolean reverseTransfer;

      /** Get ID of expandable {@code charge} object. */
      public String getCharge() {
        return (this.charge != null) ? this.charge.getId() : null;
      }

      public void setCharge(String id) {
        this.charge = ApiResource.setExpandableFieldId(id, this.charge);
      }

      /** Get expanded {@code charge}. */
      public Charge getChargeObject() {
        return (this.charge != null) ? this.charge.getExpanded() : null;
      }

      public void setChargeObject(Charge expandableObject) {
        this.charge = new ExpandableField<Charge>(expandableObject.getId(), expandableObject);
      }

      /** Get ID of expandable {@code paymentIntent} object. */
      public String getPaymentIntent() {
        return (this.paymentIntent != null) ? this.paymentIntent.getId() : null;
      }

      public void setPaymentIntent(String id) {
        this.paymentIntent = ApiResource.setExpandableFieldId(id, this.paymentIntent);
      }

      /** Get expanded {@code paymentIntent}. */
      public PaymentIntent getPaymentIntentObject() {
        return (this.paymentIntent != null) ? this.paymentIntent.getExpanded() : null;
      }

      public void setPaymentIntentObject(PaymentIntent expandableObject) {
        this.paymentIntent =
            new ExpandableField<PaymentIntent>(expandableObject.getId(), expandableObject);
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

      /** Represents a per-transaction override of a reader configuration. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class RefundPaymentConfig extends StripeObject {
        /** Enable customer-initiated cancellation when refunding this payment. */
        @SerializedName("enable_customer_cancellation")
        Boolean enableCustomerCancellation;

        /** Represents the destination gift card configuration for a refund. */
        @SerializedName("gift_card")
        com.stripe.model.terminal.Reader.Action.RefundPayment.RefundPaymentConfig.GiftCard giftCard;

        /** Represents the destination gift card configuration for a refund. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class GiftCard extends StripeObject {
          /**
           * The brand of the destination gift card collected on the reader.
           *
           * <p>One of {@code fiserv_valuelink}, or {@code svs}.
           */
          @SerializedName("brand")
          String brand;

          /**
           * The gift card operation to perform with the refund amount.
           *
           * <p>One of {@code activation}, or {@code reload}.
           */
          @SerializedName("operation_type")
          String operationType;
        }
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(charge, visitor);
        visitActiveChild(paymentIntent, visitor);
        visitActiveChild(refund, visitor);
      }
    }

    /** Represents a reader action to reload a gift card. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class ReloadGiftCard extends StripeObject implements StripeActiveObject {
      /** The gift card used in this reader action. */
      @SerializedName("gift_card")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<com.stripe.model.GiftCard> giftCard;

      /** The GiftCardOperation created for this reader action. */
      @SerializedName("gift_card_operation")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<GiftCardOperation> giftCardOperation;

      /** Get ID of expandable {@code giftCard} object. */
      public String getGiftCard() {
        return (this.giftCard != null) ? this.giftCard.getId() : null;
      }

      public void setGiftCard(String id) {
        this.giftCard = ApiResource.setExpandableFieldId(id, this.giftCard);
      }

      /** Get expanded {@code giftCard}. */
      public com.stripe.model.GiftCard getGiftCardObject() {
        return (this.giftCard != null) ? this.giftCard.getExpanded() : null;
      }

      public void setGiftCardObject(com.stripe.model.GiftCard expandableObject) {
        this.giftCard =
            new ExpandableField<com.stripe.model.GiftCard>(
                expandableObject.getId(), expandableObject);
      }

      /** Get ID of expandable {@code giftCardOperation} object. */
      public String getGiftCardOperation() {
        return (this.giftCardOperation != null) ? this.giftCardOperation.getId() : null;
      }

      public void setGiftCardOperation(String id) {
        this.giftCardOperation = ApiResource.setExpandableFieldId(id, this.giftCardOperation);
      }

      /** Get expanded {@code giftCardOperation}. */
      public GiftCardOperation getGiftCardOperationObject() {
        return (this.giftCardOperation != null) ? this.giftCardOperation.getExpanded() : null;
      }

      public void setGiftCardOperationObject(GiftCardOperation expandableObject) {
        this.giftCardOperation =
            new ExpandableField<GiftCardOperation>(expandableObject.getId(), expandableObject);
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(giftCard, visitor);
        visitActiveChild(giftCardOperation, visitor);
      }
    }

    /** Represents a reader action to set the reader display. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class SetReaderDisplay extends StripeObject {
      /** Cart object to be displayed by the reader, including line items, amounts, and currency. */
      @SerializedName("cart")
      Cart cart;

      /**
       * Type of information to be displayed by the reader. Only {@code cart} is currently
       * supported.
       *
       * <p>Equal to {@code cart}.
       */
      @SerializedName("type")
      String type;

      /** Represents a cart to be displayed on the reader. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Cart extends StripeObject {
        /**
         * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency
         * code</a>, in lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported
         * currency</a>.
         */
        @SerializedName("currency")
        String currency;

        /** List of line items in the cart. */
        @SerializedName("line_items")
        List<Reader.Action.SetReaderDisplay.Cart.LineItem> lineItems;

        /**
         * Tax amount for the entire cart. A positive integer in the <a
         * href="https://docs.stripe.com/currencies#zero-decimal">smallest currency unit</a>.
         */
        @SerializedName("tax")
        Long tax;

        /**
         * Total amount for the entire cart, including tax. A positive integer in the <a
         * href="https://docs.stripe.com/currencies#zero-decimal">smallest currency unit</a>.
         */
        @SerializedName("total")
        Long total;

        /** Represents a line item to be displayed on the reader. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class LineItem extends StripeObject {
          /**
           * The amount of the line item. A positive integer in the <a
           * href="https://docs.stripe.com/currencies#zero-decimal">smallest currency unit</a>.
           */
          @SerializedName("amount")
          Long amount;

          /** Description of the line item. */
          @SerializedName("description")
          String description;

          /** The quantity of the line item. */
          @SerializedName("quantity")
          Long quantity;
        }
      }
    }

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      visitActiveChild(activateGiftCard, visitor);
      visitActiveChild(apiError, visitor);
      visitActiveChild(cashoutGiftCard, visitor);
      visitActiveChild(checkGiftCardBalance, visitor);
      visitActiveChild(collectPaymentMethod, visitor);
      visitActiveChild(confirmPaymentIntent, visitor);
      visitActiveChild(deactivateGiftCard, visitor);
      visitActiveChild(processPaymentIntent, visitor);
      visitActiveChild(processSetupIntent, visitor);
      visitActiveChild(refundPayment, visitor);
      visitActiveChild(reloadGiftCard, visitor);
    }
  }

  /** Details about the last deployment for this Reader. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class DeploymentDetails extends StripeObject {
    /**
     * The result of the update
     *
     * <p>One of {@code deferred_battery_insufficient}, {@code deferred_user}, {@code
     * failed_download}, {@code failed_install}, {@code failed_unknown}, {@code pending}, {@code
     * served}, or {@code success}.
     */
    @SerializedName("completion_status")
    String completionStatus;

    /** The DeployPlan this reader most recently checked for updates against. */
    @SerializedName("latest_deploy_plan")
    String latestDeployPlan;
  }

  /**
   * For more details about DeviceHealthDetail, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class DeviceHealthDetail extends StripeObject {
    /**
     * The type of condition affecting the reader's device health.
     *
     * <p>Equal to {@code unrecoverable_tamper}.
     */
    @SerializedName("type")
    String type;
  }

  /** Represents an upstream software bundle installed on this reader. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Software extends StripeObject implements StripeActiveObject {
    /** list of installed android apks on this reader. */
    @SerializedName("device_asset_versions")
    List<ExpandableField<DeviceAssetVersion>> deviceAssetVersions;

    /** A description of software versions on this reader. */
    @SerializedName("version")
    String version;

    /** Get IDs of expandable {@code deviceAssetVersions} object list. */
    public List<String> getDeviceAssetVersions() {
      return (this.deviceAssetVersions != null)
          ? this.deviceAssetVersions.stream().map(x -> x.getId()).collect(Collectors.toList())
          : null;
    }

    public void setDeviceAssetVersions(List<String> ids) {
      if (ids == null) {
        this.deviceAssetVersions = null;
        return;
      }
      if (this.deviceAssetVersions != null
          && this.deviceAssetVersions.stream()
              .map(x -> x.getId())
              .collect(Collectors.toList())
              .equals(ids)) {
        // noop if the ids are equal to what are already present
        return;
      }
      this.deviceAssetVersions =
          (ids != null)
              ? ids.stream()
                  .map(id -> new ExpandableField<DeviceAssetVersion>(id, null))
                  .collect(Collectors.toList())
              : null;
    }

    /** Get expanded {@code deviceAssetVersions}. */
    public List<DeviceAssetVersion> getDeviceAssetVersionObjects() {
      return (this.deviceAssetVersions != null)
          ? this.deviceAssetVersions.stream().map(x -> x.getExpanded()).collect(Collectors.toList())
          : null;
    }

    public void setDeviceAssetVersionObjects(List<DeviceAssetVersion> objs) {
      this.deviceAssetVersions =
          objs != null
              ? objs.stream()
                  .map(x -> new ExpandableField<DeviceAssetVersion>(x.getId(), x))
                  .collect(Collectors.toList())
              : null;
    }

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      if (deviceAssetVersions != null) {
        deviceAssetVersions.forEach(x -> visitActiveChild(x, visitor));
      }
    }
  }

  public TestHelpers getTestHelpers() {
    return new TestHelpers(this);
  }

  public static class TestHelpers {
    private final Reader resource;

    private TestHelpers(Reader resource) {
      this.resource = resource;
    }

    /**
     * Presents a payment method on a simulated reader. Can be used to simulate accepting a payment,
     * saving a card or refunding a transaction.
     */
    public Reader presentPaymentMethod() throws StripeException {
      return presentPaymentMethod((Map<String, Object>) null, (RequestOptions) null);
    }

    /**
     * Presents a payment method on a simulated reader. Can be used to simulate accepting a payment,
     * saving a card or refunding a transaction.
     */
    public Reader presentPaymentMethod(RequestOptions options) throws StripeException {
      return presentPaymentMethod((Map<String, Object>) null, options);
    }

    /**
     * Presents a payment method on a simulated reader. Can be used to simulate accepting a payment,
     * saving a card or refunding a transaction.
     */
    public Reader presentPaymentMethod(Map<String, Object> params) throws StripeException {
      return presentPaymentMethod(params, (RequestOptions) null);
    }

    /**
     * Presents a payment method on a simulated reader. Can be used to simulate accepting a payment,
     * saving a card or refunding a transaction.
     */
    public Reader presentPaymentMethod(Map<String, Object> params, RequestOptions options)
        throws StripeException {
      String path =
          String.format(
              "/v1/test_helpers/terminal/readers/%s/present_payment_method",
              ApiResource.urlEncodeId(this.resource.getId()));
      ApiRequest request =
          resource.buildApiRequest(
              BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
      return resource.getResponseGetter().request(request, Reader.class);
    }

    /**
     * Presents a payment method on a simulated reader. Can be used to simulate accepting a payment,
     * saving a card or refunding a transaction.
     */
    public Reader presentPaymentMethod(ReaderPresentPaymentMethodParams params)
        throws StripeException {
      return presentPaymentMethod(params, (RequestOptions) null);
    }

    /**
     * Presents a payment method on a simulated reader. Can be used to simulate accepting a payment,
     * saving a card or refunding a transaction.
     */
    public Reader presentPaymentMethod(
        ReaderPresentPaymentMethodParams params, RequestOptions options) throws StripeException {
      String path =
          String.format(
              "/v1/test_helpers/terminal/readers/%s/present_payment_method",
              ApiResource.urlEncodeId(this.resource.getId()));
      ApiResource.checkNullTypedParams(path, params);
      ApiRequest request =
          resource.buildApiRequest(
              BaseAddress.API,
              ApiResource.RequestMethod.POST,
              path,
              ApiRequestParams.paramsToMap(params),
              options);
      return resource.getResponseGetter().request(request, Reader.class);
    }

    /** Use this endpoint to trigger a successful input collection on a simulated reader. */
    public Reader succeedInputCollection() throws StripeException {
      return succeedInputCollection((Map<String, Object>) null, (RequestOptions) null);
    }

    /** Use this endpoint to trigger a successful input collection on a simulated reader. */
    public Reader succeedInputCollection(RequestOptions options) throws StripeException {
      return succeedInputCollection((Map<String, Object>) null, options);
    }

    /** Use this endpoint to trigger a successful input collection on a simulated reader. */
    public Reader succeedInputCollection(Map<String, Object> params) throws StripeException {
      return succeedInputCollection(params, (RequestOptions) null);
    }

    /** Use this endpoint to trigger a successful input collection on a simulated reader. */
    public Reader succeedInputCollection(Map<String, Object> params, RequestOptions options)
        throws StripeException {
      String path =
          String.format(
              "/v1/test_helpers/terminal/readers/%s/succeed_input_collection",
              ApiResource.urlEncodeId(this.resource.getId()));
      ApiRequest request =
          resource.buildApiRequest(
              BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
      return resource.getResponseGetter().request(request, Reader.class);
    }

    /** Use this endpoint to trigger a successful input collection on a simulated reader. */
    public Reader succeedInputCollection(ReaderSucceedInputCollectionParams params)
        throws StripeException {
      return succeedInputCollection(params, (RequestOptions) null);
    }

    /** Use this endpoint to trigger a successful input collection on a simulated reader. */
    public Reader succeedInputCollection(
        ReaderSucceedInputCollectionParams params, RequestOptions options) throws StripeException {
      String path =
          String.format(
              "/v1/test_helpers/terminal/readers/%s/succeed_input_collection",
              ApiResource.urlEncodeId(this.resource.getId()));
      ApiResource.checkNullTypedParams(path, params);
      ApiRequest request =
          resource.buildApiRequest(
              BaseAddress.API,
              ApiResource.RequestMethod.POST,
              path,
              ApiRequestParams.paramsToMap(params),
              options);
      return resource.getResponseGetter().request(request, Reader.class);
    }

    /**
     * Use this endpoint to complete an input collection with a timeout error on a simulated reader.
     */
    public Reader timeoutInputCollection() throws StripeException {
      return timeoutInputCollection((Map<String, Object>) null, (RequestOptions) null);
    }

    /**
     * Use this endpoint to complete an input collection with a timeout error on a simulated reader.
     */
    public Reader timeoutInputCollection(RequestOptions options) throws StripeException {
      return timeoutInputCollection((Map<String, Object>) null, options);
    }

    /**
     * Use this endpoint to complete an input collection with a timeout error on a simulated reader.
     */
    public Reader timeoutInputCollection(Map<String, Object> params) throws StripeException {
      return timeoutInputCollection(params, (RequestOptions) null);
    }

    /**
     * Use this endpoint to complete an input collection with a timeout error on a simulated reader.
     */
    public Reader timeoutInputCollection(Map<String, Object> params, RequestOptions options)
        throws StripeException {
      String path =
          String.format(
              "/v1/test_helpers/terminal/readers/%s/timeout_input_collection",
              ApiResource.urlEncodeId(this.resource.getId()));
      ApiRequest request =
          resource.buildApiRequest(
              BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
      return resource.getResponseGetter().request(request, Reader.class);
    }

    /**
     * Use this endpoint to complete an input collection with a timeout error on a simulated reader.
     */
    public Reader timeoutInputCollection(ReaderTimeoutInputCollectionParams params)
        throws StripeException {
      return timeoutInputCollection(params, (RequestOptions) null);
    }

    /**
     * Use this endpoint to complete an input collection with a timeout error on a simulated reader.
     */
    public Reader timeoutInputCollection(
        ReaderTimeoutInputCollectionParams params, RequestOptions options) throws StripeException {
      String path =
          String.format(
              "/v1/test_helpers/terminal/readers/%s/timeout_input_collection",
              ApiResource.urlEncodeId(this.resource.getId()));
      ApiResource.checkNullTypedParams(path, params);
      ApiRequest request =
          resource.buildApiRequest(
              BaseAddress.API,
              ApiResource.RequestMethod.POST,
              path,
              ApiRequestParams.paramsToMap(params),
              options);
      return resource.getResponseGetter().request(request, Reader.class);
    }
  }

  @Override
  public void forEachActiveChild(
      java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
    visitActiveChild(action, visitor);
    visitActiveChild(deviceDeployGroup, visitor);
    visitActiveChild(location, visitor);
    visitActiveChild(software, visitor);
  }
}
