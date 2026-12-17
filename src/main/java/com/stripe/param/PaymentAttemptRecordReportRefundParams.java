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
public class PaymentAttemptRecordReportRefundParams extends ApiRequestParams {
  /**
   * The amount to refund, as an object with {@code currency} and a positive integer {@code value}
   * in the <a href="https://docs.stripe.com/currencies#zero-decimal">smallest currency unit</a>.
   * Can refund only up to the remaining, unrefunded amount of the payment.
   */
  @SerializedName("amount")
  Amount amount;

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

  /** Information about the refund failure. */
  @SerializedName("failed")
  Failed failed;

  /** When the reported refund was initiated. Measured in seconds since the Unix epoch. */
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

  /** The outcome of the reported refund. */
  @SerializedName("outcome")
  Outcome outcome;

  /** <strong>Required.</strong> Processor information for this refund. */
  @SerializedName("processor_details")
  ProcessorDetails processorDetails;

  /**
   * The reason for the refund. One of {@code duplicate}, {@code fraudulent}, or {@code
   * requested_by_customer}.
   */
  @SerializedName("reason")
  Reason reason;

  /** A key to group refunds together. */
  @SerializedName("refund_group")
  String refundGroup;

  /** Information about the payment attempt refund. */
  @SerializedName("refunded")
  Refunded refunded;

  private PaymentAttemptRecordReportRefundParams(
      Amount amount,
      List<String> expand,
      Map<String, Object> extraParams,
      Failed failed,
      Long initiatedAt,
      Object metadata,
      Outcome outcome,
      ProcessorDetails processorDetails,
      Reason reason,
      String refundGroup,
      Refunded refunded) {
    this.amount = amount;
    this.expand = expand;
    this.extraParams = extraParams;
    this.failed = failed;
    this.initiatedAt = initiatedAt;
    this.metadata = metadata;
    this.outcome = outcome;
    this.processorDetails = processorDetails;
    this.reason = reason;
    this.refundGroup = refundGroup;
    this.refunded = refunded;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private Amount amount;

    private List<String> expand;

    private Map<String, Object> extraParams;

    private Failed failed;

    private Long initiatedAt;

    private Object metadata;

    private Outcome outcome;

    private ProcessorDetails processorDetails;

    private Reason reason;

    private String refundGroup;

    private Refunded refunded;

    /** Finalize and obtain parameter instance from this builder. */
    public PaymentAttemptRecordReportRefundParams build() {
      return new PaymentAttemptRecordReportRefundParams(
          this.amount,
          this.expand,
          this.extraParams,
          this.failed,
          this.initiatedAt,
          this.metadata,
          this.outcome,
          this.processorDetails,
          this.reason,
          this.refundGroup,
          this.refunded);
    }

    /**
     * The amount to refund, as an object with {@code currency} and a positive integer {@code value}
     * in the <a href="https://docs.stripe.com/currencies#zero-decimal">smallest currency unit</a>.
     * Can refund only up to the remaining, unrefunded amount of the payment.
     */
    public Builder setAmount(PaymentAttemptRecordReportRefundParams.Amount amount) {
      this.amount = amount;
      return this;
    }

    /**
     * Add an element to `expand` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * PaymentAttemptRecordReportRefundParams#expand} for the field documentation.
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
     * PaymentAttemptRecordReportRefundParams#expand} for the field documentation.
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
     * PaymentAttemptRecordReportRefundParams#extraParams} for the field documentation.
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
     * See {@link PaymentAttemptRecordReportRefundParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /** Information about the refund failure. */
    public Builder setFailed(PaymentAttemptRecordReportRefundParams.Failed failed) {
      this.failed = failed;
      return this;
    }

    /** When the reported refund was initiated. Measured in seconds since the Unix epoch. */
    public Builder setInitiatedAt(Long initiatedAt) {
      this.initiatedAt = initiatedAt;
      return this;
    }

    /**
     * Add a key/value pair to `metadata` map. A map is initialized for the first `put/putAll` call,
     * and subsequent calls add additional key/value pairs to the original map. See {@link
     * PaymentAttemptRecordReportRefundParams#metadata} for the field documentation.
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
     * See {@link PaymentAttemptRecordReportRefundParams#metadata} for the field documentation.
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

    /** The outcome of the reported refund. */
    public Builder setOutcome(PaymentAttemptRecordReportRefundParams.Outcome outcome) {
      this.outcome = outcome;
      return this;
    }

    /** <strong>Required.</strong> Processor information for this refund. */
    public Builder setProcessorDetails(
        PaymentAttemptRecordReportRefundParams.ProcessorDetails processorDetails) {
      this.processorDetails = processorDetails;
      return this;
    }

    /**
     * The reason for the refund. One of {@code duplicate}, {@code fraudulent}, or {@code
     * requested_by_customer}.
     */
    public Builder setReason(PaymentAttemptRecordReportRefundParams.Reason reason) {
      this.reason = reason;
      return this;
    }

    /** A key to group refunds together. */
    public Builder setRefundGroup(String refundGroup) {
      this.refundGroup = refundGroup;
      return this;
    }

    /** Information about the payment attempt refund. */
    public Builder setRefunded(PaymentAttemptRecordReportRefundParams.Refunded refunded) {
      this.refunded = refunded;
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class Amount {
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

    private Amount(String currency, Map<String, Object> extraParams, Long value) {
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
      public PaymentAttemptRecordReportRefundParams.Amount build() {
        return new PaymentAttemptRecordReportRefundParams.Amount(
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
       * PaymentAttemptRecordReportRefundParams.Amount#extraParams} for the field documentation.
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
       * See {@link PaymentAttemptRecordReportRefundParams.Amount#extraParams} for the field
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
  public static class Failed {
    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** When the reported refund failed. Measured in seconds since the Unix epoch. */
    @SerializedName("failed_at")
    Long failedAt;

    /**
     * Provides the reason for the refund failure. Possible values are: {@code lost_or_stolen_card},
     * {@code expired_or_canceled_card}, {@code charge_for_pending_refund_disputed}, {@code
     * insufficient_funds}, {@code declined}, {@code merchant_request}, or {@code unknown}.
     */
    @SerializedName("failure_reason")
    FailureReason failureReason;

    private Failed(Map<String, Object> extraParams, Long failedAt, FailureReason failureReason) {
      this.extraParams = extraParams;
      this.failedAt = failedAt;
      this.failureReason = failureReason;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Map<String, Object> extraParams;

      private Long failedAt;

      private FailureReason failureReason;

      /** Finalize and obtain parameter instance from this builder. */
      public PaymentAttemptRecordReportRefundParams.Failed build() {
        return new PaymentAttemptRecordReportRefundParams.Failed(
            this.extraParams, this.failedAt, this.failureReason);
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * PaymentAttemptRecordReportRefundParams.Failed#extraParams} for the field documentation.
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
       * See {@link PaymentAttemptRecordReportRefundParams.Failed#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** When the reported refund failed. Measured in seconds since the Unix epoch. */
      public Builder setFailedAt(Long failedAt) {
        this.failedAt = failedAt;
        return this;
      }

      /**
       * Provides the reason for the refund failure. Possible values are: {@code
       * lost_or_stolen_card}, {@code expired_or_canceled_card}, {@code
       * charge_for_pending_refund_disputed}, {@code insufficient_funds}, {@code declined}, {@code
       * merchant_request}, or {@code unknown}.
       */
      public Builder setFailureReason(
          PaymentAttemptRecordReportRefundParams.Failed.FailureReason failureReason) {
        this.failureReason = failureReason;
        return this;
      }
    }

    public enum FailureReason implements ApiRequestParams.EnumParam {
      @SerializedName("charge_for_pending_refund_disputed")
      CHARGE_FOR_PENDING_REFUND_DISPUTED("charge_for_pending_refund_disputed"),

      @SerializedName("declined")
      DECLINED("declined"),

      @SerializedName("expired_or_canceled_card")
      EXPIRED_OR_CANCELED_CARD("expired_or_canceled_card"),

      @SerializedName("insufficient_funds")
      INSUFFICIENT_FUNDS("insufficient_funds"),

      @SerializedName("lost_or_stolen_card")
      LOST_OR_STOLEN_CARD("lost_or_stolen_card"),

      @SerializedName("merchant_request")
      MERCHANT_REQUEST("merchant_request"),

      @SerializedName("unknown")
      UNKNOWN("unknown");

      @Getter(onMethod_ = {@Override})
      private final String value;

      FailureReason(String value) {
        this.value = value;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class ProcessorDetails {
    /** Information about the custom processor used to make this refund. */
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
      public PaymentAttemptRecordReportRefundParams.ProcessorDetails build() {
        return new PaymentAttemptRecordReportRefundParams.ProcessorDetails(
            this.custom, this.extraParams, this.type);
      }

      /** Information about the custom processor used to make this refund. */
      public Builder setCustom(
          PaymentAttemptRecordReportRefundParams.ProcessorDetails.Custom custom) {
        this.custom = custom;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * PaymentAttemptRecordReportRefundParams.ProcessorDetails#extraParams} for the field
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
       * See {@link PaymentAttemptRecordReportRefundParams.ProcessorDetails#extraParams} for the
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
       * <strong>Required.</strong> The type of the processor details. An additional hash is
       * included on processor_details with a name matching this value. It contains additional
       * information specific to the processor.
       */
      public Builder setType(PaymentAttemptRecordReportRefundParams.ProcessorDetails.Type type) {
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
       * <strong>Required.</strong> A reference to the external refund. This field must be unique
       * across all refunds.
       */
      @SerializedName("refund_reference")
      String refundReference;

      private Custom(Map<String, Object> extraParams, String refundReference) {
        this.extraParams = extraParams;
        this.refundReference = refundReference;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private String refundReference;

        /** Finalize and obtain parameter instance from this builder. */
        public PaymentAttemptRecordReportRefundParams.ProcessorDetails.Custom build() {
          return new PaymentAttemptRecordReportRefundParams.ProcessorDetails.Custom(
              this.extraParams, this.refundReference);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link
         * PaymentAttemptRecordReportRefundParams.ProcessorDetails.Custom#extraParams} for the field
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
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link
         * PaymentAttemptRecordReportRefundParams.ProcessorDetails.Custom#extraParams} for the field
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
         * <strong>Required.</strong> A reference to the external refund. This field must be unique
         * across all refunds.
         */
        public Builder setRefundReference(String refundReference) {
          this.refundReference = refundReference;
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
  public static class Refunded {
    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /**
     * <strong>Required.</strong> When the reported refund completed. Measured in seconds since the
     * Unix epoch.
     */
    @SerializedName("refunded_at")
    Long refundedAt;

    private Refunded(Map<String, Object> extraParams, Long refundedAt) {
      this.extraParams = extraParams;
      this.refundedAt = refundedAt;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Map<String, Object> extraParams;

      private Long refundedAt;

      /** Finalize and obtain parameter instance from this builder. */
      public PaymentAttemptRecordReportRefundParams.Refunded build() {
        return new PaymentAttemptRecordReportRefundParams.Refunded(
            this.extraParams, this.refundedAt);
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * PaymentAttemptRecordReportRefundParams.Refunded#extraParams} for the field documentation.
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
       * See {@link PaymentAttemptRecordReportRefundParams.Refunded#extraParams} for the field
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
       * <strong>Required.</strong> When the reported refund completed. Measured in seconds since
       * the Unix epoch.
       */
      public Builder setRefundedAt(Long refundedAt) {
        this.refundedAt = refundedAt;
        return this;
      }
    }
  }

  public enum Outcome implements ApiRequestParams.EnumParam {
    @SerializedName("failed")
    FAILED("failed"),

    @SerializedName("refunded")
    REFUNDED("refunded");

    @Getter(onMethod_ = {@Override})
    private final String value;

    Outcome(String value) {
      this.value = value;
    }
  }

  public enum Reason implements ApiRequestParams.EnumParam {
    @SerializedName("duplicate")
    DUPLICATE("duplicate"),

    @SerializedName("fraudulent")
    FRAUDULENT("fraudulent"),

    @SerializedName("requested_by_customer")
    REQUESTED_BY_CUSTOMER("requested_by_customer");

    @Getter(onMethod_ = {@Override})
    private final String value;

    Reason(String value) {
      this.value = value;
    }
  }
}
