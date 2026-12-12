// File generated from our OpenAPI spec
package com.stripe.param;

import com.google.gson.annotations.SerializedName;
import com.stripe.net.ApiRequestParams;
import com.stripe.param.common.EmptyParam;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class PaymentRecordReportPaymentParams extends ApiRequestParams {
  /** <strong>Required.</strong> The amount you initially requested for this payment. */
  @SerializedName("amount_requested")
  AmountRequested amountRequested;

  /** Information about the payment attempt cancelation. */
  @SerializedName("canceled")
  Canceled canceled;

  /** Customer information for this payment. */
  @SerializedName("customer_details")
  CustomerDetails customerDetails;

  /** Indicates whether the customer was present in your checkout flow during this payment. */
  @SerializedName("customer_presence")
  CustomerPresence customerPresence;

  /** An arbitrary string attached to the object. Often useful for displaying to users. */
  @SerializedName("description")
  String description;

  /** Specifies which fields in the response should be expanded. */
  @SerializedName("expand")
  List<String> expand;

  /**
   * Map of extra parameters for custom features not available in this client library. The content
   * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
   * key/value pair is serialized as if the key is a root-level field (serialized) name in this
   * param object. Effectively, this map is flattened to its parent instance.
   */
  @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
  Map<String, Object> extraParams;

  /** Information about the payment attempt failure. */
  @SerializedName("failed")
  Failed failed;

  /** Information about the payment attempt guarantee. */
  @SerializedName("guaranteed")
  Guaranteed guaranteed;

  /**
   * <strong>Required.</strong> When the reported payment was initiated. Measured in seconds since
   * the Unix epoch.
   */
  @SerializedName("initiated_at")
  Long initiatedAt;

  /**
   * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can attach
   * to an object. This can be useful for storing additional information about the object in a
   * structured format. Individual keys can be unset by posting an empty value to them. All keys can
   * be unset by posting an empty value to {@code metadata}.
   */
  @SerializedName("metadata")
  Object metadata;

  /** The outcome of the reported payment. */
  @SerializedName("outcome")
  Outcome outcome;

  /** <strong>Required.</strong> Information about the Payment Method debited for this payment. */
  @SerializedName("payment_method_details")
  PaymentMethodDetails paymentMethodDetails;

  /** Processor information for this payment. */
  @SerializedName("processor_details")
  ProcessorDetails processorDetails;

  /** Shipping information for this payment. */
  @SerializedName("shipping_details")
  ShippingDetails shippingDetails;

  private PaymentRecordReportPaymentParams(
      AmountRequested amountRequested,
      Canceled canceled,
      CustomerDetails customerDetails,
      CustomerPresence customerPresence,
      String description,
      List<String> expand,
      Map<String, Object> extraParams,
      Failed failed,
      Guaranteed guaranteed,
      Long initiatedAt,
      Object metadata,
      Outcome outcome,
      PaymentMethodDetails paymentMethodDetails,
      ProcessorDetails processorDetails,
      ShippingDetails shippingDetails) {
    this.amountRequested = amountRequested;
    this.canceled = canceled;
    this.customerDetails = customerDetails;
    this.customerPresence = customerPresence;
    this.description = description;
    this.expand = expand;
    this.extraParams = extraParams;
    this.failed = failed;
    this.guaranteed = guaranteed;
    this.initiatedAt = initiatedAt;
    this.metadata = metadata;
    this.outcome = outcome;
    this.paymentMethodDetails = paymentMethodDetails;
    this.processorDetails = processorDetails;
    this.shippingDetails = shippingDetails;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private AmountRequested amountRequested;

    private Canceled canceled;

    private CustomerDetails customerDetails;

    private CustomerPresence customerPresence;

    private String description;

    private List<String> expand;

    private Map<String, Object> extraParams;

    private Failed failed;

    private Guaranteed guaranteed;

    private Long initiatedAt;

    private Object metadata;

    private Outcome outcome;

    private PaymentMethodDetails paymentMethodDetails;

    private ProcessorDetails processorDetails;

    private ShippingDetails shippingDetails;

    /** Finalize and obtain parameter instance from this builder. */
    public PaymentRecordReportPaymentParams build() {
      return new PaymentRecordReportPaymentParams(
          this.amountRequested,
          this.canceled,
          this.customerDetails,
          this.customerPresence,
          this.description,
          this.expand,
          this.extraParams,
          this.failed,
          this.guaranteed,
          this.initiatedAt,
          this.metadata,
          this.outcome,
          this.paymentMethodDetails,
          this.processorDetails,
          this.shippingDetails);
    }

    /** <strong>Required.</strong> The amount you initially requested for this payment. */
    public Builder setAmountRequested(
        PaymentRecordReportPaymentParams.AmountRequested amountRequested) {
      this.amountRequested = amountRequested;
      return this;
    }

    /** Information about the payment attempt cancelation. */
    public Builder setCanceled(PaymentRecordReportPaymentParams.Canceled canceled) {
      this.canceled = canceled;
      return this;
    }

    /** Customer information for this payment. */
    public Builder setCustomerDetails(
        PaymentRecordReportPaymentParams.CustomerDetails customerDetails) {
      this.customerDetails = customerDetails;
      return this;
    }

    /** Indicates whether the customer was present in your checkout flow during this payment. */
    public Builder setCustomerPresence(
        PaymentRecordReportPaymentParams.CustomerPresence customerPresence) {
      this.customerPresence = customerPresence;
      return this;
    }

    /** An arbitrary string attached to the object. Often useful for displaying to users. */
    public Builder setDescription(String description) {
      this.description = description;
      return this;
    }

    /**
     * Add an element to `expand` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * PaymentRecordReportPaymentParams#expand} for the field documentation.
     */
    public Builder addExpand(String element) {
      if (this.expand == null) {
        this.expand = new ArrayList<>();
      }
      this.expand.add(element);
      return this;
    }

    /**
     * Add all elements to `expand` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * PaymentRecordReportPaymentParams#expand} for the field documentation.
     */
    public Builder addAllExpand(List<String> elements) {
      if (this.expand == null) {
        this.expand = new ArrayList<>();
      }
      this.expand.addAll(elements);
      return this;
    }

    /**
     * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
     * call, and subsequent calls add additional key/value pairs to the original map. See {@link
     * PaymentRecordReportPaymentParams#extraParams} for the field documentation.
     */
    public Builder putExtraParam(String key, Object value) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.put(key, value);
      return this;
    }

    /**
     * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
     * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
     * See {@link PaymentRecordReportPaymentParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /** Information about the payment attempt failure. */
    public Builder setFailed(PaymentRecordReportPaymentParams.Failed failed) {
      this.failed = failed;
      return this;
    }

    /** Information about the payment attempt guarantee. */
    public Builder setGuaranteed(PaymentRecordReportPaymentParams.Guaranteed guaranteed) {
      this.guaranteed = guaranteed;
      return this;
    }

    /**
     * <strong>Required.</strong> When the reported payment was initiated. Measured in seconds since
     * the Unix epoch.
     */
    public Builder setInitiatedAt(Long initiatedAt) {
      this.initiatedAt = initiatedAt;
      return this;
    }

    /**
     * Add a key/value pair to `metadata` map. A map is initialized for the first `put/putAll` call,
     * and subsequent calls add additional key/value pairs to the original map. See {@link
     * PaymentRecordReportPaymentParams#metadata} for the field documentation.
     */
    @SuppressWarnings("unchecked")
    public Builder putMetadata(String key, String value) {
      if (this.metadata == null || this.metadata instanceof EmptyParam) {
        this.metadata = new HashMap<String, String>();
      }
      ((Map<String, String>) this.metadata).put(key, value);
      return this;
    }

    /**
     * Add all map key/value pairs to `metadata` map. A map is initialized for the first
     * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
     * See {@link PaymentRecordReportPaymentParams#metadata} for the field documentation.
     */
    @SuppressWarnings("unchecked")
    public Builder putAllMetadata(Map<String, String> map) {
      if (this.metadata == null || this.metadata instanceof EmptyParam) {
        this.metadata = new HashMap<String, String>();
      }
      ((Map<String, String>) this.metadata).putAll(map);
      return this;
    }

    /**
     * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can attach
     * to an object. This can be useful for storing additional information about the object in a
     * structured format. Individual keys can be unset by posting an empty value to them. All keys
     * can be unset by posting an empty value to {@code metadata}.
     */
    public Builder setMetadata(EmptyParam metadata) {
      this.metadata = metadata;
      return this;
    }

    /**
     * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can attach
     * to an object. This can be useful for storing additional information about the object in a
     * structured format. Individual keys can be unset by posting an empty value to them. All keys
     * can be unset by posting an empty value to {@code metadata}.
     */
    public Builder setMetadata(Map<String, String> metadata) {
      this.metadata = metadata;
      return this;
    }

    /** The outcome of the reported payment. */
    public Builder setOutcome(PaymentRecordReportPaymentParams.Outcome outcome) {
      this.outcome = outcome;
      return this;
    }

    /** <strong>Required.</strong> Information about the Payment Method debited for this payment. */
    public Builder setPaymentMethodDetails(
        PaymentRecordReportPaymentParams.PaymentMethodDetails paymentMethodDetails) {
      this.paymentMethodDetails = paymentMethodDetails;
      return this;
    }

    /** Processor information for this payment. */
    public Builder setProcessorDetails(
        PaymentRecordReportPaymentParams.ProcessorDetails processorDetails) {
      this.processorDetails = processorDetails;
      return this;
    }

    /** Shipping information for this payment. */
    public Builder setShippingDetails(
        PaymentRecordReportPaymentParams.ShippingDetails shippingDetails) {
      this.shippingDetails = shippingDetails;
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class AmountRequested {
    /**
     * <strong>Required.</strong> Three-letter <a
     * href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency code</a>, in lowercase.
     * Must be a <a href="https://stripe.com/docs/currencies">supported currency</a>.
     */
    @SerializedName("currency")
    String currency;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /**
     * <strong>Required.</strong> A positive integer representing the amount in the currency's <a
     * href="https://docs.stripe.com/currencies#zero-decimal">minor unit</a>. For example, {@code
     * 100} can represent 1 USD or 100 JPY.
     */
    @SerializedName("value")
    Long value;

    private AmountRequested(String currency, Map<String, Object> extraParams, Long value) {
      this.currency = currency;
      this.extraParams = extraParams;
      this.value = value;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private String currency;

      private Map<String, Object> extraParams;

      private Long value;

      /** Finalize and obtain parameter instance from this builder. */
      public PaymentRecordReportPaymentParams.AmountRequested build() {
        return new PaymentRecordReportPaymentParams.AmountRequested(
            this.currency, this.extraParams, this.value);
      }

      /**
       * <strong>Required.</strong> Three-letter <a
       * href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency code</a>, in
       * lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported currency</a>.
       */
      public Builder setCurrency(String currency) {
        this.currency = currency;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * PaymentRecordReportPaymentParams.AmountRequested#extraParams} for the field documentation.
       */
      public Builder putExtraParam(String key, Object value) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.put(key, value);
        return this;
      }

      /**
       * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
       * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
       * See {@link PaymentRecordReportPaymentParams.AmountRequested#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /**
       * <strong>Required.</strong> A positive integer representing the amount in the currency's <a
       * href="https://docs.stripe.com/currencies#zero-decimal">minor unit</a>. For example, {@code
       * 100} can represent 1 USD or 100 JPY.
       */
      public Builder setValue(Long value) {
        this.value = value;
        return this;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class Canceled {
    /**
     * <strong>Required.</strong> When the reported payment was canceled. Measured in seconds since
     * the Unix epoch.
     */
    @SerializedName("canceled_at")
    Long canceledAt;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** Payment evaluations associated with this reported payment. */
    @SerializedName("payment_evaluations")
    List<String> paymentEvaluations;

    /** The reason the payment attempt was canceled. */
    @SerializedName("reason")
    Reason reason;

    private Canceled(
        Long canceledAt,
        Map<String, Object> extraParams,
        List<String> paymentEvaluations,
        Reason reason) {
      this.canceledAt = canceledAt;
      this.extraParams = extraParams;
      this.paymentEvaluations = paymentEvaluations;
      this.reason = reason;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Long canceledAt;

      private Map<String, Object> extraParams;

      private List<String> paymentEvaluations;

      private Reason reason;

      /** Finalize and obtain parameter instance from this builder. */
      public PaymentRecordReportPaymentParams.Canceled build() {
        return new PaymentRecordReportPaymentParams.Canceled(
            this.canceledAt, this.extraParams, this.paymentEvaluations, this.reason);
      }

      /**
       * <strong>Required.</strong> When the reported payment was canceled. Measured in seconds
       * since the Unix epoch.
       */
      public Builder setCanceledAt(Long canceledAt) {
        this.canceledAt = canceledAt;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * PaymentRecordReportPaymentParams.Canceled#extraParams} for the field documentation.
       */
      public Builder putExtraParam(String key, Object value) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.put(key, value);
        return this;
      }

      /**
       * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
       * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
       * See {@link PaymentRecordReportPaymentParams.Canceled#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /**
       * Add an element to `paymentEvaluations` list. A list is initialized for the first
       * `add/addAll` call, and subsequent calls adds additional elements to the original list. See
       * {@link PaymentRecordReportPaymentParams.Canceled#paymentEvaluations} for the field
       * documentation.
       */
      public Builder addPaymentEvaluation(String element) {
        if (this.paymentEvaluations == null) {
          this.paymentEvaluations = new ArrayList<>();
        }
        this.paymentEvaluations.add(element);
        return this;
      }

      /**
       * Add all elements to `paymentEvaluations` list. A list is initialized for the first
       * `add/addAll` call, and subsequent calls adds additional elements to the original list. See
       * {@link PaymentRecordReportPaymentParams.Canceled#paymentEvaluations} for the field
       * documentation.
       */
      public Builder addAllPaymentEvaluation(List<String> elements) {
        if (this.paymentEvaluations == null) {
          this.paymentEvaluations = new ArrayList<>();
        }
        this.paymentEvaluations.addAll(elements);
        return this;
      }

      /** The reason the payment attempt was canceled. */
      public Builder setReason(PaymentRecordReportPaymentParams.Canceled.Reason reason) {
        this.reason = reason;
        return this;
      }
    }

    public enum Reason implements ApiRequestParams.EnumParam {
      @SerializedName("blocked_for_fraud")
      BLOCKED_FOR_FRAUD("blocked_for_fraud"),

      @SerializedName("merchant_canceled")
      MERCHANT_CANCELED("merchant_canceled"),

      @SerializedName("rerouted")
      REROUTED("rerouted");

      @Getter(onMethod_ = {@Override})
      private final String value;

      Reason(String value) {
        this.value = value;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class CustomerDetails {
    /** The customer who made the payment. */
    @SerializedName("customer")
    String customer;

    /** The customer's email address. */
    @SerializedName("email")
    String email;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** The customer's name. */
    @SerializedName("name")
    String name;

    /** The customer's phone number. */
    @SerializedName("phone")
    String phone;

    private CustomerDetails(
        String customer, String email, Map<String, Object> extraParams, String name, String phone) {
      this.customer = customer;
      this.email = email;
      this.extraParams = extraParams;
      this.name = name;
      this.phone = phone;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private String customer;

      private String email;

      private Map<String, Object> extraParams;

      private String name;

      private String phone;

      /** Finalize and obtain parameter instance from this builder. */
      public PaymentRecordReportPaymentParams.CustomerDetails build() {
        return new PaymentRecordReportPaymentParams.CustomerDetails(
            this.customer, this.email, this.extraParams, this.name, this.phone);
      }

      /** The customer who made the payment. */
      public Builder setCustomer(String customer) {
        this.customer = customer;
        return this;
      }

      /** The customer's email address. */
      public Builder setEmail(String email) {
        this.email = email;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * PaymentRecordReportPaymentParams.CustomerDetails#extraParams} for the field documentation.
       */
      public Builder putExtraParam(String key, Object value) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.put(key, value);
        return this;
      }

      /**
       * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
       * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
       * See {@link PaymentRecordReportPaymentParams.CustomerDetails#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** The customer's name. */
      public Builder setName(String name) {
        this.name = name;
        return this;
      }

      /** The customer's phone number. */
      public Builder setPhone(String phone) {
        this.phone = phone;
        return this;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class Failed {
    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /**
     * <strong>Required.</strong> When the reported payment failed. Measured in seconds since the
     * Unix epoch.
     */
    @SerializedName("failed_at")
    Long failedAt;

    /**
     * The failure code for this payment attempt. Must be one of {@code
     * payment_method_customer_decline}, {@code payment_method_provider_unknown_outcome}, {@code
     * authentication_failure}, {@code expired_payment_method}, {@code incorrect_cvc}, {@code
     * incorrect_number}, {@code incorrect_postal_code}, {@code insufficient_funds}, {@code
     * processing_error}, or {@code payment_method_restricted}.
     */
    @SerializedName("failure_code")
    FailureCode failureCode;

    /** Payment evaluations associated with this reported payment. */
    @SerializedName("payment_evaluations")
    List<String> paymentEvaluations;

    /** Processor information for this payment. */
    @SerializedName("processor_details")
    ProcessorDetails processorDetails;

    private Failed(
        Map<String, Object> extraParams,
        Long failedAt,
        FailureCode failureCode,
        List<String> paymentEvaluations,
        ProcessorDetails processorDetails) {
      this.extraParams = extraParams;
      this.failedAt = failedAt;
      this.failureCode = failureCode;
      this.paymentEvaluations = paymentEvaluations;
      this.processorDetails = processorDetails;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Map<String, Object> extraParams;

      private Long failedAt;

      private FailureCode failureCode;

      private List<String> paymentEvaluations;

      private ProcessorDetails processorDetails;

      /** Finalize and obtain parameter instance from this builder. */
      public PaymentRecordReportPaymentParams.Failed build() {
        return new PaymentRecordReportPaymentParams.Failed(
            this.extraParams,
            this.failedAt,
            this.failureCode,
            this.paymentEvaluations,
            this.processorDetails);
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * PaymentRecordReportPaymentParams.Failed#extraParams} for the field documentation.
       */
      public Builder putExtraParam(String key, Object value) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.put(key, value);
        return this;
      }

      /**
       * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
       * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
       * See {@link PaymentRecordReportPaymentParams.Failed#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /**
       * <strong>Required.</strong> When the reported payment failed. Measured in seconds since the
       * Unix epoch.
       */
      public Builder setFailedAt(Long failedAt) {
        this.failedAt = failedAt;
        return this;
      }

      /**
       * The failure code for this payment attempt. Must be one of {@code
       * payment_method_customer_decline}, {@code payment_method_provider_unknown_outcome}, {@code
       * authentication_failure}, {@code expired_payment_method}, {@code incorrect_cvc}, {@code
       * incorrect_number}, {@code incorrect_postal_code}, {@code insufficient_funds}, {@code
       * processing_error}, or {@code payment_method_restricted}.
       */
      public Builder setFailureCode(
          PaymentRecordReportPaymentParams.Failed.FailureCode failureCode) {
        this.failureCode = failureCode;
        return this;
      }

      /**
       * Add an element to `paymentEvaluations` list. A list is initialized for the first
       * `add/addAll` call, and subsequent calls adds additional elements to the original list. See
       * {@link PaymentRecordReportPaymentParams.Failed#paymentEvaluations} for the field
       * documentation.
       */
      public Builder addPaymentEvaluation(String element) {
        if (this.paymentEvaluations == null) {
          this.paymentEvaluations = new ArrayList<>();
        }
        this.paymentEvaluations.add(element);
        return this;
      }

      /**
       * Add all elements to `paymentEvaluations` list. A list is initialized for the first
       * `add/addAll` call, and subsequent calls adds additional elements to the original list. See
       * {@link PaymentRecordReportPaymentParams.Failed#paymentEvaluations} for the field
       * documentation.
       */
      public Builder addAllPaymentEvaluation(List<String> elements) {
        if (this.paymentEvaluations == null) {
          this.paymentEvaluations = new ArrayList<>();
        }
        this.paymentEvaluations.addAll(elements);
        return this;
      }

      /** Processor information for this payment. */
      public Builder setProcessorDetails(
          PaymentRecordReportPaymentParams.Failed.ProcessorDetails processorDetails) {
        this.processorDetails = processorDetails;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class ProcessorDetails {
      /** Information about the custom processor used to make this payment. */
      @SerializedName("custom")
      Custom custom;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * <strong>Required.</strong> The type of the processor details. An additional hash is
       * included on processor_details with a name matching this value. It contains additional
       * information specific to the processor.
       */
      @SerializedName("type")
      Type type;

      private ProcessorDetails(Custom custom, Map<String, Object> extraParams, Type type) {
        this.custom = custom;
        this.extraParams = extraParams;
        this.type = type;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Custom custom;

        private Map<String, Object> extraParams;

        private Type type;

        /** Finalize and obtain parameter instance from this builder. */
        public PaymentRecordReportPaymentParams.Failed.ProcessorDetails build() {
          return new PaymentRecordReportPaymentParams.Failed.ProcessorDetails(
              this.custom, this.extraParams, this.type);
        }

        /** Information about the custom processor used to make this payment. */
        public Builder setCustom(
            PaymentRecordReportPaymentParams.Failed.ProcessorDetails.Custom custom) {
          this.custom = custom;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link PaymentRecordReportPaymentParams.Failed.ProcessorDetails#extraParams} for
         * the field documentation.
         */
        public Builder putExtraParam(String key, Object value) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.put(key, value);
          return this;
        }

        /**
         * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link PaymentRecordReportPaymentParams.Failed.ProcessorDetails#extraParams} for
         * the field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /**
         * <strong>Required.</strong> The type of the processor details. An additional hash is
         * included on processor_details with a name matching this value. It contains additional
         * information specific to the processor.
         */
        public Builder setType(PaymentRecordReportPaymentParams.Failed.ProcessorDetails.Type type) {
          this.type = type;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Custom {
        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /**
         * <strong>Required.</strong> An opaque string for manual reconciliation of this payment,
         * for example a check number or a payment processor ID.
         */
        @SerializedName("payment_reference")
        String paymentReference;

        private Custom(Map<String, Object> extraParams, String paymentReference) {
          this.extraParams = extraParams;
          this.paymentReference = paymentReference;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private String paymentReference;

          /** Finalize and obtain parameter instance from this builder. */
          public PaymentRecordReportPaymentParams.Failed.ProcessorDetails.Custom build() {
            return new PaymentRecordReportPaymentParams.Failed.ProcessorDetails.Custom(
                this.extraParams, this.paymentReference);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * PaymentRecordReportPaymentParams.Failed.ProcessorDetails.Custom#extraParams} for the
           * field documentation.
           */
          public Builder putExtraParam(String key, Object value) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.put(key, value);
            return this;
          }

          /**
           * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * PaymentRecordReportPaymentParams.Failed.ProcessorDetails.Custom#extraParams} for the
           * field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /**
           * <strong>Required.</strong> An opaque string for manual reconciliation of this payment,
           * for example a check number or a payment processor ID.
           */
          public Builder setPaymentReference(String paymentReference) {
            this.paymentReference = paymentReference;
            return this;
          }
        }
      }

      public enum Type implements ApiRequestParams.EnumParam {
        @SerializedName("custom")
        CUSTOM("custom");

        @Getter(onMethod_ = {@Override})
        private final String value;

        Type(String value) {
          this.value = value;
        }
      }
    }

    public enum FailureCode implements ApiRequestParams.EnumParam {
      @SerializedName("authentication_failure")
      AUTHENTICATION_FAILURE("authentication_failure"),

      @SerializedName("expired_payment_method")
      EXPIRED_PAYMENT_METHOD("expired_payment_method"),

      @SerializedName("incorrect_cvc")
      INCORRECT_CVC("incorrect_cvc"),

      @SerializedName("incorrect_number")
      INCORRECT_NUMBER("incorrect_number"),

      @SerializedName("incorrect_postal_code")
      INCORRECT_POSTAL_CODE("incorrect_postal_code"),

      @SerializedName("insufficient_funds")
      INSUFFICIENT_FUNDS("insufficient_funds"),

      @SerializedName("payment_method_customer_decline")
      PAYMENT_METHOD_CUSTOMER_DECLINE("payment_method_customer_decline"),

      @SerializedName("payment_method_provider_unknown_outcome")
      PAYMENT_METHOD_PROVIDER_UNKNOWN_OUTCOME("payment_method_provider_unknown_outcome"),

      @SerializedName("payment_method_restricted")
      PAYMENT_METHOD_RESTRICTED("payment_method_restricted"),

      @SerializedName("processing_error")
      PROCESSING_ERROR("processing_error");

      @Getter(onMethod_ = {@Override})
      private final String value;

      FailureCode(String value) {
        this.value = value;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class Guaranteed {
    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /**
     * <strong>Required.</strong> When the reported payment was guaranteed. Measured in seconds
     * since the Unix epoch.
     */
    @SerializedName("guaranteed_at")
    Long guaranteedAt;

    /** Payment evaluations associated with this reported payment. */
    @SerializedName("payment_evaluations")
    List<String> paymentEvaluations;

    /** Processor information for this payment. */
    @SerializedName("processor_details")
    ProcessorDetails processorDetails;

    private Guaranteed(
        Map<String, Object> extraParams,
        Long guaranteedAt,
        List<String> paymentEvaluations,
        ProcessorDetails processorDetails) {
      this.extraParams = extraParams;
      this.guaranteedAt = guaranteedAt;
      this.paymentEvaluations = paymentEvaluations;
      this.processorDetails = processorDetails;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Map<String, Object> extraParams;

      private Long guaranteedAt;

      private List<String> paymentEvaluations;

      private ProcessorDetails processorDetails;

      /** Finalize and obtain parameter instance from this builder. */
      public PaymentRecordReportPaymentParams.Guaranteed build() {
        return new PaymentRecordReportPaymentParams.Guaranteed(
            this.extraParams, this.guaranteedAt, this.paymentEvaluations, this.processorDetails);
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * PaymentRecordReportPaymentParams.Guaranteed#extraParams} for the field documentation.
       */
      public Builder putExtraParam(String key, Object value) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.put(key, value);
        return this;
      }

      /**
       * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
       * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
       * See {@link PaymentRecordReportPaymentParams.Guaranteed#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /**
       * <strong>Required.</strong> When the reported payment was guaranteed. Measured in seconds
       * since the Unix epoch.
       */
      public Builder setGuaranteedAt(Long guaranteedAt) {
        this.guaranteedAt = guaranteedAt;
        return this;
      }

      /**
       * Add an element to `paymentEvaluations` list. A list is initialized for the first
       * `add/addAll` call, and subsequent calls adds additional elements to the original list. See
       * {@link PaymentRecordReportPaymentParams.Guaranteed#paymentEvaluations} for the field
       * documentation.
       */
      public Builder addPaymentEvaluation(String element) {
        if (this.paymentEvaluations == null) {
          this.paymentEvaluations = new ArrayList<>();
        }
        this.paymentEvaluations.add(element);
        return this;
      }

      /**
       * Add all elements to `paymentEvaluations` list. A list is initialized for the first
       * `add/addAll` call, and subsequent calls adds additional elements to the original list. See
       * {@link PaymentRecordReportPaymentParams.Guaranteed#paymentEvaluations} for the field
       * documentation.
       */
      public Builder addAllPaymentEvaluation(List<String> elements) {
        if (this.paymentEvaluations == null) {
          this.paymentEvaluations = new ArrayList<>();
        }
        this.paymentEvaluations.addAll(elements);
        return this;
      }

      /** Processor information for this payment. */
      public Builder setProcessorDetails(
          PaymentRecordReportPaymentParams.Guaranteed.ProcessorDetails processorDetails) {
        this.processorDetails = processorDetails;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class ProcessorDetails {
      /** Information about the custom processor used to make this payment. */
      @SerializedName("custom")
      Custom custom;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * <strong>Required.</strong> The type of the processor details. An additional hash is
       * included on processor_details with a name matching this value. It contains additional
       * information specific to the processor.
       */
      @SerializedName("type")
      Type type;

      private ProcessorDetails(Custom custom, Map<String, Object> extraParams, Type type) {
        this.custom = custom;
        this.extraParams = extraParams;
        this.type = type;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Custom custom;

        private Map<String, Object> extraParams;

        private Type type;

        /** Finalize and obtain parameter instance from this builder. */
        public PaymentRecordReportPaymentParams.Guaranteed.ProcessorDetails build() {
          return new PaymentRecordReportPaymentParams.Guaranteed.ProcessorDetails(
              this.custom, this.extraParams, this.type);
        }

        /** Information about the custom processor used to make this payment. */
        public Builder setCustom(
            PaymentRecordReportPaymentParams.Guaranteed.ProcessorDetails.Custom custom) {
          this.custom = custom;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link PaymentRecordReportPaymentParams.Guaranteed.ProcessorDetails#extraParams}
         * for the field documentation.
         */
        public Builder putExtraParam(String key, Object value) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.put(key, value);
          return this;
        }

        /**
         * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link PaymentRecordReportPaymentParams.Guaranteed.ProcessorDetails#extraParams}
         * for the field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /**
         * <strong>Required.</strong> The type of the processor details. An additional hash is
         * included on processor_details with a name matching this value. It contains additional
         * information specific to the processor.
         */
        public Builder setType(
            PaymentRecordReportPaymentParams.Guaranteed.ProcessorDetails.Type type) {
          this.type = type;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Custom {
        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /**
         * <strong>Required.</strong> An opaque string for manual reconciliation of this payment,
         * for example a check number or a payment processor ID.
         */
        @SerializedName("payment_reference")
        String paymentReference;

        private Custom(Map<String, Object> extraParams, String paymentReference) {
          this.extraParams = extraParams;
          this.paymentReference = paymentReference;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private String paymentReference;

          /** Finalize and obtain parameter instance from this builder. */
          public PaymentRecordReportPaymentParams.Guaranteed.ProcessorDetails.Custom build() {
            return new PaymentRecordReportPaymentParams.Guaranteed.ProcessorDetails.Custom(
                this.extraParams, this.paymentReference);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * PaymentRecordReportPaymentParams.Guaranteed.ProcessorDetails.Custom#extraParams} for
           * the field documentation.
           */
          public Builder putExtraParam(String key, Object value) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.put(key, value);
            return this;
          }

          /**
           * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * PaymentRecordReportPaymentParams.Guaranteed.ProcessorDetails.Custom#extraParams} for
           * the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /**
           * <strong>Required.</strong> An opaque string for manual reconciliation of this payment,
           * for example a check number or a payment processor ID.
           */
          public Builder setPaymentReference(String paymentReference) {
            this.paymentReference = paymentReference;
            return this;
          }
        }
      }

      public enum Type implements ApiRequestParams.EnumParam {
        @SerializedName("custom")
        CUSTOM("custom");

        @Getter(onMethod_ = {@Override})
        private final String value;

        Type(String value) {
          this.value = value;
        }
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class PaymentMethodDetails {
    /** The billing details associated with the method of payment. */
    @SerializedName("billing_details")
    BillingDetails billingDetails;

    /** Information about the card payment method used to make this payment. */
    @SerializedName("card")
    Card card;

    /** Information about the custom (user-defined) payment method used to make this payment. */
    @SerializedName("custom")
    Custom custom;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** ID of the Stripe Payment Method used to make this payment. */
    @SerializedName("payment_method")
    String paymentMethod;

    /**
     * The type of the payment method details. An additional hash is included on the
     * payment_method_details with a name matching this value. It contains additional information
     * specific to the type.
     */
    @SerializedName("type")
    Type type;

    /** Details about the US bank account payment method. */
    @SerializedName("us_bank_account")
    UsBankAccount usBankAccount;

    private PaymentMethodDetails(
        BillingDetails billingDetails,
        Card card,
        Custom custom,
        Map<String, Object> extraParams,
        String paymentMethod,
        Type type,
        UsBankAccount usBankAccount) {
      this.billingDetails = billingDetails;
      this.card = card;
      this.custom = custom;
      this.extraParams = extraParams;
      this.paymentMethod = paymentMethod;
      this.type = type;
      this.usBankAccount = usBankAccount;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private BillingDetails billingDetails;

      private Card card;

      private Custom custom;

      private Map<String, Object> extraParams;

      private String paymentMethod;

      private Type type;

      private UsBankAccount usBankAccount;

      /** Finalize and obtain parameter instance from this builder. */
      public PaymentRecordReportPaymentParams.PaymentMethodDetails build() {
        return new PaymentRecordReportPaymentParams.PaymentMethodDetails(
            this.billingDetails,
            this.card,
            this.custom,
            this.extraParams,
            this.paymentMethod,
            this.type,
            this.usBankAccount);
      }

      /** The billing details associated with the method of payment. */
      public Builder setBillingDetails(
          PaymentRecordReportPaymentParams.PaymentMethodDetails.BillingDetails billingDetails) {
        this.billingDetails = billingDetails;
        return this;
      }

      /** Information about the card payment method used to make this payment. */
      public Builder setCard(PaymentRecordReportPaymentParams.PaymentMethodDetails.Card card) {
        this.card = card;
        return this;
      }

      /** Information about the custom (user-defined) payment method used to make this payment. */
      public Builder setCustom(
          PaymentRecordReportPaymentParams.PaymentMethodDetails.Custom custom) {
        this.custom = custom;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * PaymentRecordReportPaymentParams.PaymentMethodDetails#extraParams} for the field
       * documentation.
       */
      public Builder putExtraParam(String key, Object value) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.put(key, value);
        return this;
      }

      /**
       * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
       * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
       * See {@link PaymentRecordReportPaymentParams.PaymentMethodDetails#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** ID of the Stripe Payment Method used to make this payment. */
      public Builder setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
        return this;
      }

      /**
       * The type of the payment method details. An additional hash is included on the
       * payment_method_details with a name matching this value. It contains additional information
       * specific to the type.
       */
      public Builder setType(PaymentRecordReportPaymentParams.PaymentMethodDetails.Type type) {
        this.type = type;
        return this;
      }

      /** Details about the US bank account payment method. */
      public Builder setUsBankAccount(
          PaymentRecordReportPaymentParams.PaymentMethodDetails.UsBankAccount usBankAccount) {
        this.usBankAccount = usBankAccount;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class BillingDetails {
      /** The billing address associated with the method of payment. */
      @SerializedName("address")
      Address address;

      /** The billing email associated with the method of payment. */
      @SerializedName("email")
      String email;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** The billing name associated with the method of payment. */
      @SerializedName("name")
      String name;

      /** The billing phone number associated with the method of payment. */
      @SerializedName("phone")
      String phone;

      private BillingDetails(
          Address address,
          String email,
          Map<String, Object> extraParams,
          String name,
          String phone) {
        this.address = address;
        this.email = email;
        this.extraParams = extraParams;
        this.name = name;
        this.phone = phone;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Address address;

        private String email;

        private Map<String, Object> extraParams;

        private String name;

        private String phone;

        /** Finalize and obtain parameter instance from this builder. */
        public PaymentRecordReportPaymentParams.PaymentMethodDetails.BillingDetails build() {
          return new PaymentRecordReportPaymentParams.PaymentMethodDetails.BillingDetails(
              this.address, this.email, this.extraParams, this.name, this.phone);
        }

        /** The billing address associated with the method of payment. */
        public Builder setAddress(
            PaymentRecordReportPaymentParams.PaymentMethodDetails.BillingDetails.Address address) {
          this.address = address;
          return this;
        }

        /** The billing email associated with the method of payment. */
        public Builder setEmail(String email) {
          this.email = email;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link
         * PaymentRecordReportPaymentParams.PaymentMethodDetails.BillingDetails#extraParams} for the
         * field documentation.
         */
        public Builder putExtraParam(String key, Object value) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.put(key, value);
          return this;
        }

        /**
         * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link
         * PaymentRecordReportPaymentParams.PaymentMethodDetails.BillingDetails#extraParams} for the
         * field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** The billing name associated with the method of payment. */
        public Builder setName(String name) {
          this.name = name;
          return this;
        }

        /** The billing phone number associated with the method of payment. */
        public Builder setPhone(String phone) {
          this.phone = phone;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Address {
        /** City, district, suburb, town, or village. */
        @SerializedName("city")
        String city;

        /**
         * Two-letter country code (<a href="https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2">ISO
         * 3166-1 alpha-2</a>).
         */
        @SerializedName("country")
        String country;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** Address line 1, such as the street, PO Box, or company name. */
        @SerializedName("line1")
        String line1;

        /** Address line 2, such as the apartment, suite, unit, or building. */
        @SerializedName("line2")
        String line2;

        /** ZIP or postal code. */
        @SerializedName("postal_code")
        String postalCode;

        /**
         * State, county, province, or region (<a
         * href="https://en.wikipedia.org/wiki/ISO_3166-2">ISO 3166-2</a>).
         */
        @SerializedName("state")
        String state;

        private Address(
            String city,
            String country,
            Map<String, Object> extraParams,
            String line1,
            String line2,
            String postalCode,
            String state) {
          this.city = city;
          this.country = country;
          this.extraParams = extraParams;
          this.line1 = line1;
          this.line2 = line2;
          this.postalCode = postalCode;
          this.state = state;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private String city;

          private String country;

          private Map<String, Object> extraParams;

          private String line1;

          private String line2;

          private String postalCode;

          private String state;

          /** Finalize and obtain parameter instance from this builder. */
          public PaymentRecordReportPaymentParams.PaymentMethodDetails.BillingDetails.Address
              build() {
            return new PaymentRecordReportPaymentParams.PaymentMethodDetails.BillingDetails.Address(
                this.city,
                this.country,
                this.extraParams,
                this.line1,
                this.line2,
                this.postalCode,
                this.state);
          }

          /** City, district, suburb, town, or village. */
          public Builder setCity(String city) {
            this.city = city;
            return this;
          }

          /**
           * Two-letter country code (<a href="https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2">ISO
           * 3166-1 alpha-2</a>).
           */
          public Builder setCountry(String country) {
            this.country = country;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * PaymentRecordReportPaymentParams.PaymentMethodDetails.BillingDetails.Address#extraParams}
           * for the field documentation.
           */
          public Builder putExtraParam(String key, Object value) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.put(key, value);
            return this;
          }

          /**
           * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * PaymentRecordReportPaymentParams.PaymentMethodDetails.BillingDetails.Address#extraParams}
           * for the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** Address line 1, such as the street, PO Box, or company name. */
          public Builder setLine1(String line1) {
            this.line1 = line1;
            return this;
          }

          /** Address line 2, such as the apartment, suite, unit, or building. */
          public Builder setLine2(String line2) {
            this.line2 = line2;
            return this;
          }

          /** ZIP or postal code. */
          public Builder setPostalCode(String postalCode) {
            this.postalCode = postalCode;
            return this;
          }

          /**
           * State, county, province, or region (<a
           * href="https://en.wikipedia.org/wiki/ISO_3166-2">ISO 3166-2</a>).
           */
          public Builder setState(String state) {
            this.state = state;
            return this;
          }
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Card {
      /** Verification checks performed on the card. */
      @SerializedName("checks")
      Checks checks;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * The merchant category code (MCC) for this payment attempt, as a four-digit string. For
       * example, {@code 5812}.
       */
      @SerializedName("mcc")
      String mcc;

      /**
       * Identifies which network this charge was processed on. Can be {@code amex}, {@code
       * cartes_bancaires}, {@code diners}, {@code discover}, {@code eftpos_au}, {@code interac},
       * {@code jcb}, {@code link}, {@code mastercard}, {@code unionpay}, {@code visa}, or {@code
       * unknown}.
       */
      @SerializedName("network")
      Network network;

      /** Advice code from the card network for the failed payment. */
      @SerializedName("network_advice_code")
      String networkAdviceCode;

      /** Decline code from the card network for the failed payment. */
      @SerializedName("network_decline_code")
      String networkDeclineCode;

      /** Populated if this transaction used 3D Secure authentication. */
      @SerializedName("three_d_secure")
      ThreeDSecure threeDSecure;

      private Card(
          Checks checks,
          Map<String, Object> extraParams,
          String mcc,
          Network network,
          String networkAdviceCode,
          String networkDeclineCode,
          ThreeDSecure threeDSecure) {
        this.checks = checks;
        this.extraParams = extraParams;
        this.mcc = mcc;
        this.network = network;
        this.networkAdviceCode = networkAdviceCode;
        this.networkDeclineCode = networkDeclineCode;
        this.threeDSecure = threeDSecure;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Checks checks;

        private Map<String, Object> extraParams;

        private String mcc;

        private Network network;

        private String networkAdviceCode;

        private String networkDeclineCode;

        private ThreeDSecure threeDSecure;

        /** Finalize and obtain parameter instance from this builder. */
        public PaymentRecordReportPaymentParams.PaymentMethodDetails.Card build() {
          return new PaymentRecordReportPaymentParams.PaymentMethodDetails.Card(
              this.checks,
              this.extraParams,
              this.mcc,
              this.network,
              this.networkAdviceCode,
              this.networkDeclineCode,
              this.threeDSecure);
        }

        /** Verification checks performed on the card. */
        public Builder setChecks(
            PaymentRecordReportPaymentParams.PaymentMethodDetails.Card.Checks checks) {
          this.checks = checks;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link PaymentRecordReportPaymentParams.PaymentMethodDetails.Card#extraParams}
         * for the field documentation.
         */
        public Builder putExtraParam(String key, Object value) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.put(key, value);
          return this;
        }

        /**
         * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link PaymentRecordReportPaymentParams.PaymentMethodDetails.Card#extraParams}
         * for the field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /**
         * The merchant category code (MCC) for this payment attempt, as a four-digit string. For
         * example, {@code 5812}.
         */
        public Builder setMcc(String mcc) {
          this.mcc = mcc;
          return this;
        }

        /**
         * Identifies which network this charge was processed on. Can be {@code amex}, {@code
         * cartes_bancaires}, {@code diners}, {@code discover}, {@code eftpos_au}, {@code interac},
         * {@code jcb}, {@code link}, {@code mastercard}, {@code unionpay}, {@code visa}, or {@code
         * unknown}.
         */
        public Builder setNetwork(
            PaymentRecordReportPaymentParams.PaymentMethodDetails.Card.Network network) {
          this.network = network;
          return this;
        }

        /** Advice code from the card network for the failed payment. */
        public Builder setNetworkAdviceCode(String networkAdviceCode) {
          this.networkAdviceCode = networkAdviceCode;
          return this;
        }

        /** Decline code from the card network for the failed payment. */
        public Builder setNetworkDeclineCode(String networkDeclineCode) {
          this.networkDeclineCode = networkDeclineCode;
          return this;
        }

        /** Populated if this transaction used 3D Secure authentication. */
        public Builder setThreeDSecure(
            PaymentRecordReportPaymentParams.PaymentMethodDetails.Card.ThreeDSecure threeDSecure) {
          this.threeDSecure = threeDSecure;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Checks {
        /** The result of the check on the cardholder's address line 1. */
        @SerializedName("address_line1_check")
        AddressLine1Check addressLine1Check;

        /** The result of the check on the cardholder's postal code. */
        @SerializedName("address_postal_code_check")
        AddressPostalCodeCheck addressPostalCodeCheck;

        /** The result of the check on the card's CVC. */
        @SerializedName("cvc_check")
        CvcCheck cvcCheck;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        private Checks(
            AddressLine1Check addressLine1Check,
            AddressPostalCodeCheck addressPostalCodeCheck,
            CvcCheck cvcCheck,
            Map<String, Object> extraParams) {
          this.addressLine1Check = addressLine1Check;
          this.addressPostalCodeCheck = addressPostalCodeCheck;
          this.cvcCheck = cvcCheck;
          this.extraParams = extraParams;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private AddressLine1Check addressLine1Check;

          private AddressPostalCodeCheck addressPostalCodeCheck;

          private CvcCheck cvcCheck;

          private Map<String, Object> extraParams;

          /** Finalize and obtain parameter instance from this builder. */
          public PaymentRecordReportPaymentParams.PaymentMethodDetails.Card.Checks build() {
            return new PaymentRecordReportPaymentParams.PaymentMethodDetails.Card.Checks(
                this.addressLine1Check,
                this.addressPostalCodeCheck,
                this.cvcCheck,
                this.extraParams);
          }

          /** The result of the check on the cardholder's address line 1. */
          public Builder setAddressLine1Check(
              PaymentRecordReportPaymentParams.PaymentMethodDetails.Card.Checks.AddressLine1Check
                  addressLine1Check) {
            this.addressLine1Check = addressLine1Check;
            return this;
          }

          /** The result of the check on the cardholder's postal code. */
          public Builder setAddressPostalCodeCheck(
              PaymentRecordReportPaymentParams.PaymentMethodDetails.Card.Checks
                      .AddressPostalCodeCheck
                  addressPostalCodeCheck) {
            this.addressPostalCodeCheck = addressPostalCodeCheck;
            return this;
          }

          /** The result of the check on the card's CVC. */
          public Builder setCvcCheck(
              PaymentRecordReportPaymentParams.PaymentMethodDetails.Card.Checks.CvcCheck cvcCheck) {
            this.cvcCheck = cvcCheck;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * PaymentRecordReportPaymentParams.PaymentMethodDetails.Card.Checks#extraParams} for the
           * field documentation.
           */
          public Builder putExtraParam(String key, Object value) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.put(key, value);
            return this;
          }

          /**
           * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * PaymentRecordReportPaymentParams.PaymentMethodDetails.Card.Checks#extraParams} for the
           * field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }
        }

        public enum AddressLine1Check implements ApiRequestParams.EnumParam {
          @SerializedName("fail")
          FAIL("fail"),

          @SerializedName("pass")
          PASS("pass"),

          @SerializedName("unavailable")
          UNAVAILABLE("unavailable"),

          @SerializedName("unchecked")
          UNCHECKED("unchecked");

          @Getter(onMethod_ = {@Override})
          private final String value;

          AddressLine1Check(String value) {
            this.value = value;
          }
        }

        public enum AddressPostalCodeCheck implements ApiRequestParams.EnumParam {
          @SerializedName("fail")
          FAIL("fail"),

          @SerializedName("pass")
          PASS("pass"),

          @SerializedName("unavailable")
          UNAVAILABLE("unavailable"),

          @SerializedName("unchecked")
          UNCHECKED("unchecked");

          @Getter(onMethod_ = {@Override})
          private final String value;

          AddressPostalCodeCheck(String value) {
            this.value = value;
          }
        }

        public enum CvcCheck implements ApiRequestParams.EnumParam {
          @SerializedName("fail")
          FAIL("fail"),

          @SerializedName("pass")
          PASS("pass"),

          @SerializedName("unavailable")
          UNAVAILABLE("unavailable"),

          @SerializedName("unchecked")
          UNCHECKED("unchecked");

          @Getter(onMethod_ = {@Override})
          private final String value;

          CvcCheck(String value) {
            this.value = value;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class ThreeDSecure {
        /**
         * For authenticated transactions: Indicates how the issuing bank authenticated the
         * customer.
         */
        @SerializedName("authentication_flow")
        AuthenticationFlow authenticationFlow;

        /**
         * The Electronic Commerce Indicator (ECI). A protocol-level field indicating what degree of
         * authentication was performed.
         */
        @SerializedName("electronic_commerce_indicator")
        ElectronicCommerceIndicator electronicCommerceIndicator;

        /** The exemption requested via 3DS and accepted by the issuer at authentication time. */
        @SerializedName("exemption_indicator")
        ExemptionIndicator exemptionIndicator;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** <strong>Required.</strong> Indicates the outcome of 3D Secure authentication. */
        @SerializedName("result")
        Result result;

        /**
         * Additional information about why 3D Secure succeeded or failed, based on the {@code
         * result}.
         */
        @SerializedName("result_reason")
        ResultReason resultReason;

        /** <strong>Required.</strong> The version of 3D Secure that was used. */
        @SerializedName("version")
        Version version;

        private ThreeDSecure(
            AuthenticationFlow authenticationFlow,
            ElectronicCommerceIndicator electronicCommerceIndicator,
            ExemptionIndicator exemptionIndicator,
            Map<String, Object> extraParams,
            Result result,
            ResultReason resultReason,
            Version version) {
          this.authenticationFlow = authenticationFlow;
          this.electronicCommerceIndicator = electronicCommerceIndicator;
          this.exemptionIndicator = exemptionIndicator;
          this.extraParams = extraParams;
          this.result = result;
          this.resultReason = resultReason;
          this.version = version;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private AuthenticationFlow authenticationFlow;

          private ElectronicCommerceIndicator electronicCommerceIndicator;

          private ExemptionIndicator exemptionIndicator;

          private Map<String, Object> extraParams;

          private Result result;

          private ResultReason resultReason;

          private Version version;

          /** Finalize and obtain parameter instance from this builder. */
          public PaymentRecordReportPaymentParams.PaymentMethodDetails.Card.ThreeDSecure build() {
            return new PaymentRecordReportPaymentParams.PaymentMethodDetails.Card.ThreeDSecure(
                this.authenticationFlow,
                this.electronicCommerceIndicator,
                this.exemptionIndicator,
                this.extraParams,
                this.result,
                this.resultReason,
                this.version);
          }

          /**
           * For authenticated transactions: Indicates how the issuing bank authenticated the
           * customer.
           */
          public Builder setAuthenticationFlow(
              PaymentRecordReportPaymentParams.PaymentMethodDetails.Card.ThreeDSecure
                      .AuthenticationFlow
                  authenticationFlow) {
            this.authenticationFlow = authenticationFlow;
            return this;
          }

          /**
           * The Electronic Commerce Indicator (ECI). A protocol-level field indicating what degree
           * of authentication was performed.
           */
          public Builder setElectronicCommerceIndicator(
              PaymentRecordReportPaymentParams.PaymentMethodDetails.Card.ThreeDSecure
                      .ElectronicCommerceIndicator
                  electronicCommerceIndicator) {
            this.electronicCommerceIndicator = electronicCommerceIndicator;
            return this;
          }

          /** The exemption requested via 3DS and accepted by the issuer at authentication time. */
          public Builder setExemptionIndicator(
              PaymentRecordReportPaymentParams.PaymentMethodDetails.Card.ThreeDSecure
                      .ExemptionIndicator
                  exemptionIndicator) {
            this.exemptionIndicator = exemptionIndicator;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * PaymentRecordReportPaymentParams.PaymentMethodDetails.Card.ThreeDSecure#extraParams}
           * for the field documentation.
           */
          public Builder putExtraParam(String key, Object value) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.put(key, value);
            return this;
          }

          /**
           * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * PaymentRecordReportPaymentParams.PaymentMethodDetails.Card.ThreeDSecure#extraParams}
           * for the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** <strong>Required.</strong> Indicates the outcome of 3D Secure authentication. */
          public Builder setResult(
              PaymentRecordReportPaymentParams.PaymentMethodDetails.Card.ThreeDSecure.Result
                  result) {
            this.result = result;
            return this;
          }

          /**
           * Additional information about why 3D Secure succeeded or failed, based on the {@code
           * result}.
           */
          public Builder setResultReason(
              PaymentRecordReportPaymentParams.PaymentMethodDetails.Card.ThreeDSecure.ResultReason
                  resultReason) {
            this.resultReason = resultReason;
            return this;
          }

          /** <strong>Required.</strong> The version of 3D Secure that was used. */
          public Builder setVersion(
              PaymentRecordReportPaymentParams.PaymentMethodDetails.Card.ThreeDSecure.Version
                  version) {
            this.version = version;
            return this;
          }
        }

        public enum AuthenticationFlow implements ApiRequestParams.EnumParam {
          @SerializedName("challenge")
          CHALLENGE("challenge"),

          @SerializedName("frictionless")
          FRICTIONLESS("frictionless");

          @Getter(onMethod_ = {@Override})
          private final String value;

          AuthenticationFlow(String value) {
            this.value = value;
          }
        }

        public enum ElectronicCommerceIndicator implements ApiRequestParams.EnumParam {
          @SerializedName("01")
          N01("01"),

          @SerializedName("02")
          N02("02"),

          @SerializedName("05")
          N05("05"),

          @SerializedName("06")
          N06("06"),

          @SerializedName("07")
          N07("07");

          @Getter(onMethod_ = {@Override})
          private final String value;

          ElectronicCommerceIndicator(String value) {
            this.value = value;
          }
        }

        public enum ExemptionIndicator implements ApiRequestParams.EnumParam {
          @SerializedName("low_risk")
          LOW_RISK("low_risk"),

          @SerializedName("none")
          NONE("none");

          @Getter(onMethod_ = {@Override})
          private final String value;

          ExemptionIndicator(String value) {
            this.value = value;
          }
        }

        public enum Result implements ApiRequestParams.EnumParam {
          @SerializedName("attempt_acknowledged")
          ATTEMPT_ACKNOWLEDGED("attempt_acknowledged"),

          @SerializedName("authenticated")
          AUTHENTICATED("authenticated"),

          @SerializedName("exempted")
          EXEMPTED("exempted"),

          @SerializedName("failed")
          FAILED("failed"),

          @SerializedName("not_supported")
          NOT_SUPPORTED("not_supported"),

          @SerializedName("processing_error")
          PROCESSING_ERROR("processing_error");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Result(String value) {
            this.value = value;
          }
        }

        public enum ResultReason implements ApiRequestParams.EnumParam {
          @SerializedName("abandoned")
          ABANDONED("abandoned"),

          @SerializedName("canceled")
          CANCELED("canceled"),

          @SerializedName("card_not_enrolled")
          CARD_NOT_ENROLLED("card_not_enrolled"),

          @SerializedName("network_not_supported")
          NETWORK_NOT_SUPPORTED("network_not_supported"),

          @SerializedName("protocol_error")
          PROTOCOL_ERROR("protocol_error"),

          @SerializedName("rejected")
          REJECTED("rejected");

          @Getter(onMethod_ = {@Override})
          private final String value;

          ResultReason(String value) {
            this.value = value;
          }
        }

        public enum Version implements ApiRequestParams.EnumParam {
          @SerializedName("1.0.2")
          N1__0__2("1.0.2"),

          @SerializedName("2.1.0")
          N2__1__0("2.1.0"),

          @SerializedName("2.2.0")
          N2__2__0("2.2.0"),

          @SerializedName("2.3.0")
          N2__3__0("2.3.0"),

          @SerializedName("2.3.1")
          N2__3__1("2.3.1");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Version(String value) {
            this.value = value;
          }
        }
      }

      public enum Network implements ApiRequestParams.EnumParam {
        @SerializedName("amex")
        AMEX("amex"),

        @SerializedName("cartes_bancaires")
        CARTES_BANCAIRES("cartes_bancaires"),

        @SerializedName("diners")
        DINERS("diners"),

        @SerializedName("discover")
        DISCOVER("discover"),

        @SerializedName("eftpos_au")
        EFTPOS_AU("eftpos_au"),

        @SerializedName("interac")
        INTERAC("interac"),

        @SerializedName("jcb")
        JCB("jcb"),

        @SerializedName("link")
        LINK("link"),

        @SerializedName("mastercard")
        MASTERCARD("mastercard"),

        @SerializedName("unionpay")
        UNIONPAY("unionpay"),

        @SerializedName("unknown")
        UNKNOWN("unknown"),

        @SerializedName("visa")
        VISA("visa");

        @Getter(onMethod_ = {@Override})
        private final String value;

        Network(String value) {
          this.value = value;
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Custom {
      /**
       * Display name for the custom (user-defined) payment method type used to make this payment.
       */
      @SerializedName("display_name")
      String displayName;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** The custom payment method type associated with this payment. */
      @SerializedName("type")
      String type;

      private Custom(String displayName, Map<String, Object> extraParams, String type) {
        this.displayName = displayName;
        this.extraParams = extraParams;
        this.type = type;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private String displayName;

        private Map<String, Object> extraParams;

        private String type;

        /** Finalize and obtain parameter instance from this builder. */
        public PaymentRecordReportPaymentParams.PaymentMethodDetails.Custom build() {
          return new PaymentRecordReportPaymentParams.PaymentMethodDetails.Custom(
              this.displayName, this.extraParams, this.type);
        }

        /**
         * Display name for the custom (user-defined) payment method type used to make this payment.
         */
        public Builder setDisplayName(String displayName) {
          this.displayName = displayName;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link PaymentRecordReportPaymentParams.PaymentMethodDetails.Custom#extraParams}
         * for the field documentation.
         */
        public Builder putExtraParam(String key, Object value) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.put(key, value);
          return this;
        }

        /**
         * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link PaymentRecordReportPaymentParams.PaymentMethodDetails.Custom#extraParams}
         * for the field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** The custom payment method type associated with this payment. */
        public Builder setType(String type) {
          this.type = type;
          return this;
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class UsBankAccount {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** NACHA ACH return code for a failed US bank account payment. */
      @SerializedName("return_code")
      String returnCode;

      private UsBankAccount(Map<String, Object> extraParams, String returnCode) {
        this.extraParams = extraParams;
        this.returnCode = returnCode;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private String returnCode;

        /** Finalize and obtain parameter instance from this builder. */
        public PaymentRecordReportPaymentParams.PaymentMethodDetails.UsBankAccount build() {
          return new PaymentRecordReportPaymentParams.PaymentMethodDetails.UsBankAccount(
              this.extraParams, this.returnCode);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link
         * PaymentRecordReportPaymentParams.PaymentMethodDetails.UsBankAccount#extraParams} for the
         * field documentation.
         */
        public Builder putExtraParam(String key, Object value) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.put(key, value);
          return this;
        }

        /**
         * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link
         * PaymentRecordReportPaymentParams.PaymentMethodDetails.UsBankAccount#extraParams} for the
         * field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** NACHA ACH return code for a failed US bank account payment. */
        public Builder setReturnCode(String returnCode) {
          this.returnCode = returnCode;
          return this;
        }
      }
    }

    public enum Type implements ApiRequestParams.EnumParam {
      @SerializedName("card")
      CARD("card"),

      @SerializedName("custom")
      CUSTOM("custom"),

      @SerializedName("us_bank_account")
      US_BANK_ACCOUNT("us_bank_account");

      @Getter(onMethod_ = {@Override})
      private final String value;

      Type(String value) {
        this.value = value;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class ProcessorDetails {
    /** Information about the custom processor used to make this payment. */
    @SerializedName("custom")
    Custom custom;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /**
     * <strong>Required.</strong> The type of the processor details. An additional hash is included
     * on processor_details with a name matching this value. It contains additional information
     * specific to the processor.
     */
    @SerializedName("type")
    Type type;

    private ProcessorDetails(Custom custom, Map<String, Object> extraParams, Type type) {
      this.custom = custom;
      this.extraParams = extraParams;
      this.type = type;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Custom custom;

      private Map<String, Object> extraParams;

      private Type type;

      /** Finalize and obtain parameter instance from this builder. */
      public PaymentRecordReportPaymentParams.ProcessorDetails build() {
        return new PaymentRecordReportPaymentParams.ProcessorDetails(
            this.custom, this.extraParams, this.type);
      }

      /** Information about the custom processor used to make this payment. */
      public Builder setCustom(PaymentRecordReportPaymentParams.ProcessorDetails.Custom custom) {
        this.custom = custom;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * PaymentRecordReportPaymentParams.ProcessorDetails#extraParams} for the field documentation.
       */
      public Builder putExtraParam(String key, Object value) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.put(key, value);
        return this;
      }

      /**
       * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
       * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
       * See {@link PaymentRecordReportPaymentParams.ProcessorDetails#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /**
       * <strong>Required.</strong> The type of the processor details. An additional hash is
       * included on processor_details with a name matching this value. It contains additional
       * information specific to the processor.
       */
      public Builder setType(PaymentRecordReportPaymentParams.ProcessorDetails.Type type) {
        this.type = type;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Custom {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * <strong>Required.</strong> An opaque string for manual reconciliation of this payment, for
       * example a check number or a payment processor ID.
       */
      @SerializedName("payment_reference")
      String paymentReference;

      private Custom(Map<String, Object> extraParams, String paymentReference) {
        this.extraParams = extraParams;
        this.paymentReference = paymentReference;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private String paymentReference;

        /** Finalize and obtain parameter instance from this builder. */
        public PaymentRecordReportPaymentParams.ProcessorDetails.Custom build() {
          return new PaymentRecordReportPaymentParams.ProcessorDetails.Custom(
              this.extraParams, this.paymentReference);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link PaymentRecordReportPaymentParams.ProcessorDetails.Custom#extraParams} for
         * the field documentation.
         */
        public Builder putExtraParam(String key, Object value) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.put(key, value);
          return this;
        }

        /**
         * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link PaymentRecordReportPaymentParams.ProcessorDetails.Custom#extraParams} for
         * the field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /**
         * <strong>Required.</strong> An opaque string for manual reconciliation of this payment,
         * for example a check number or a payment processor ID.
         */
        public Builder setPaymentReference(String paymentReference) {
          this.paymentReference = paymentReference;
          return this;
        }
      }
    }

    public enum Type implements ApiRequestParams.EnumParam {
      @SerializedName("custom")
      CUSTOM("custom");

      @Getter(onMethod_ = {@Override})
      private final String value;

      Type(String value) {
        this.value = value;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class ShippingDetails {
    /** The physical shipping address. */
    @SerializedName("address")
    Address address;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** The shipping recipient's name. */
    @SerializedName("name")
    String name;

    /** The shipping recipient's phone number. */
    @SerializedName("phone")
    String phone;

    private ShippingDetails(
        Address address, Map<String, Object> extraParams, String name, String phone) {
      this.address = address;
      this.extraParams = extraParams;
      this.name = name;
      this.phone = phone;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Address address;

      private Map<String, Object> extraParams;

      private String name;

      private String phone;

      /** Finalize and obtain parameter instance from this builder. */
      public PaymentRecordReportPaymentParams.ShippingDetails build() {
        return new PaymentRecordReportPaymentParams.ShippingDetails(
            this.address, this.extraParams, this.name, this.phone);
      }

      /** The physical shipping address. */
      public Builder setAddress(PaymentRecordReportPaymentParams.ShippingDetails.Address address) {
        this.address = address;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * PaymentRecordReportPaymentParams.ShippingDetails#extraParams} for the field documentation.
       */
      public Builder putExtraParam(String key, Object value) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.put(key, value);
        return this;
      }

      /**
       * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
       * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
       * See {@link PaymentRecordReportPaymentParams.ShippingDetails#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** The shipping recipient's name. */
      public Builder setName(String name) {
        this.name = name;
        return this;
      }

      /** The shipping recipient's phone number. */
      public Builder setPhone(String phone) {
        this.phone = phone;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Address {
      /** City, district, suburb, town, or village. */
      @SerializedName("city")
      String city;

      /**
       * Two-letter country code (<a href="https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2">ISO
       * 3166-1 alpha-2</a>).
       */
      @SerializedName("country")
      String country;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** Address line 1, such as the street, PO Box, or company name. */
      @SerializedName("line1")
      String line1;

      /** Address line 2, such as the apartment, suite, unit, or building. */
      @SerializedName("line2")
      String line2;

      /** ZIP or postal code. */
      @SerializedName("postal_code")
      String postalCode;

      /**
       * State, county, province, or region (<a href="https://en.wikipedia.org/wiki/ISO_3166-2">ISO
       * 3166-2</a>).
       */
      @SerializedName("state")
      String state;

      private Address(
          String city,
          String country,
          Map<String, Object> extraParams,
          String line1,
          String line2,
          String postalCode,
          String state) {
        this.city = city;
        this.country = country;
        this.extraParams = extraParams;
        this.line1 = line1;
        this.line2 = line2;
        this.postalCode = postalCode;
        this.state = state;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private String city;

        private String country;

        private Map<String, Object> extraParams;

        private String line1;

        private String line2;

        private String postalCode;

        private String state;

        /** Finalize and obtain parameter instance from this builder. */
        public PaymentRecordReportPaymentParams.ShippingDetails.Address build() {
          return new PaymentRecordReportPaymentParams.ShippingDetails.Address(
              this.city,
              this.country,
              this.extraParams,
              this.line1,
              this.line2,
              this.postalCode,
              this.state);
        }

        /** City, district, suburb, town, or village. */
        public Builder setCity(String city) {
          this.city = city;
          return this;
        }

        /**
         * Two-letter country code (<a href="https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2">ISO
         * 3166-1 alpha-2</a>).
         */
        public Builder setCountry(String country) {
          this.country = country;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link PaymentRecordReportPaymentParams.ShippingDetails.Address#extraParams} for
         * the field documentation.
         */
        public Builder putExtraParam(String key, Object value) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.put(key, value);
          return this;
        }

        /**
         * Add all map key/value pairs to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link PaymentRecordReportPaymentParams.ShippingDetails.Address#extraParams} for
         * the field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** Address line 1, such as the street, PO Box, or company name. */
        public Builder setLine1(String line1) {
          this.line1 = line1;
          return this;
        }

        /** Address line 2, such as the apartment, suite, unit, or building. */
        public Builder setLine2(String line2) {
          this.line2 = line2;
          return this;
        }

        /** ZIP or postal code. */
        public Builder setPostalCode(String postalCode) {
          this.postalCode = postalCode;
          return this;
        }

        /**
         * State, county, province, or region (<a
         * href="https://en.wikipedia.org/wiki/ISO_3166-2">ISO 3166-2</a>).
         */
        public Builder setState(String state) {
          this.state = state;
          return this;
        }
      }
    }
  }

  public enum CustomerPresence implements ApiRequestParams.EnumParam {
    @SerializedName("off_session")
    OFF_SESSION("off_session"),

    @SerializedName("on_session")
    ON_SESSION("on_session");

    @Getter(onMethod_ = {@Override})
    private final String value;

    CustomerPresence(String value) {
      this.value = value;
    }
  }

  public enum Outcome implements ApiRequestParams.EnumParam {
    @SerializedName("canceled")
    CANCELED("canceled"),

    @SerializedName("failed")
    FAILED("failed"),

    @SerializedName("guaranteed")
    GUARANTEED("guaranteed");

    @Getter(onMethod_ = {@Override})
    private final String value;

    Outcome(String value) {
      this.value = value;
    }
  }
}
