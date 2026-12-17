// File generated from our OpenAPI spec
package com.stripe.param.radar;

import com.google.gson.annotations.SerializedName;
import com.stripe.net.ApiRequestParams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class PaymentEvaluationCreateParams extends ApiRequestParams {
  /** Details about the Client Device Metadata to associate with the payment evaluation. */
  @SerializedName("client_device_metadata_details")
  ClientDeviceMetadataDetails clientDeviceMetadataDetails;

  /**
   * <strong>Required.</strong> Details about the customer associated with the payment evaluation.
   */
  @SerializedName("customer_details")
  CustomerDetails customerDetails;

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

  /**
   * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can attach
   * to an object. This can be useful for storing additional information about the object in a
   * structured format. Individual keys can be unset by posting an empty value to them. All keys can
   * be unset by posting an empty value to {@code metadata}.
   */
  @SerializedName("metadata")
  Map<String, String> metadata;

  /** <strong>Required.</strong> Details about the payment. */
  @SerializedName("payment_details")
  PaymentDetails paymentDetails;

  /**
   * The signals to return in the Payment Evaluation response. Must include {@code
   * fraudulent_payment}. If omitted, defaults to requesting only {@code fraudulent_payment}.
   */
  @SerializedName("requested_signals")
  List<PaymentEvaluationCreateParams.RequestedSignal> requestedSignals;

  private PaymentEvaluationCreateParams(
      ClientDeviceMetadataDetails clientDeviceMetadataDetails,
      CustomerDetails customerDetails,
      List<String> expand,
      Map<String, Object> extraParams,
      Map<String, String> metadata,
      PaymentDetails paymentDetails,
      List<PaymentEvaluationCreateParams.RequestedSignal> requestedSignals) {
    this.clientDeviceMetadataDetails = clientDeviceMetadataDetails;
    this.customerDetails = customerDetails;
    this.expand = expand;
    this.extraParams = extraParams;
    this.metadata = metadata;
    this.paymentDetails = paymentDetails;
    this.requestedSignals = requestedSignals;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private ClientDeviceMetadataDetails clientDeviceMetadataDetails;

    private CustomerDetails customerDetails;

    private List<String> expand;

    private Map<String, Object> extraParams;

    private Map<String, String> metadata;

    private PaymentDetails paymentDetails;

    private List<PaymentEvaluationCreateParams.RequestedSignal> requestedSignals;

    /** Finalize and obtain parameter instance from this builder. */
    public PaymentEvaluationCreateParams build() {
      return new PaymentEvaluationCreateParams(
          this.clientDeviceMetadataDetails,
          this.customerDetails,
          this.expand,
          this.extraParams,
          this.metadata,
          this.paymentDetails,
          this.requestedSignals);
    }

    /** Details about the Client Device Metadata to associate with the payment evaluation. */
    public Builder setClientDeviceMetadataDetails(
        PaymentEvaluationCreateParams.ClientDeviceMetadataDetails clientDeviceMetadataDetails) {
      this.clientDeviceMetadataDetails = clientDeviceMetadataDetails;
      return this;
    }

    /**
     * <strong>Required.</strong> Details about the customer associated with the payment evaluation.
     */
    public Builder setCustomerDetails(
        PaymentEvaluationCreateParams.CustomerDetails customerDetails) {
      this.customerDetails = customerDetails;
      return this;
    }

    /**
     * Add an element to `expand` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * PaymentEvaluationCreateParams#expand} for the field documentation.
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
     * PaymentEvaluationCreateParams#expand} for the field documentation.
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
     * PaymentEvaluationCreateParams#extraParams} for the field documentation.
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
     * See {@link PaymentEvaluationCreateParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /**
     * Add a key/value pair to `metadata` map. A map is initialized for the first `put/putAll` call,
     * and subsequent calls add additional key/value pairs to the original map. See {@link
     * PaymentEvaluationCreateParams#metadata} for the field documentation.
     */
    public Builder putMetadata(String key, String value) {
      if (this.metadata == null) {
        this.metadata = new HashMap<>();
      }
      this.metadata.put(key, value);
      return this;
    }

    /**
     * Add all map key/value pairs to `metadata` map. A map is initialized for the first
     * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
     * See {@link PaymentEvaluationCreateParams#metadata} for the field documentation.
     */
    public Builder putAllMetadata(Map<String, String> map) {
      if (this.metadata == null) {
        this.metadata = new HashMap<>();
      }
      this.metadata.putAll(map);
      return this;
    }

    /** <strong>Required.</strong> Details about the payment. */
    public Builder setPaymentDetails(PaymentEvaluationCreateParams.PaymentDetails paymentDetails) {
      this.paymentDetails = paymentDetails;
      return this;
    }

    /**
     * Add an element to `requestedSignals` list. A list is initialized for the first `add/addAll`
     * call, and subsequent calls adds additional elements to the original list. See {@link
     * PaymentEvaluationCreateParams#requestedSignals} for the field documentation.
     */
    public Builder addRequestedSignal(PaymentEvaluationCreateParams.RequestedSignal element) {
      if (this.requestedSignals == null) {
        this.requestedSignals = new ArrayList<>();
      }
      this.requestedSignals.add(element);
      return this;
    }

    /**
     * Add all elements to `requestedSignals` list. A list is initialized for the first `add/addAll`
     * call, and subsequent calls adds additional elements to the original list. See {@link
     * PaymentEvaluationCreateParams#requestedSignals} for the field documentation.
     */
    public Builder addAllRequestedSignal(
        List<PaymentEvaluationCreateParams.RequestedSignal> elements) {
      if (this.requestedSignals == null) {
        this.requestedSignals = new ArrayList<>();
      }
      this.requestedSignals.addAll(elements);
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class ClientDeviceMetadataDetails {
    /**
     * Direct client device attributes such as IP address and user agent. Use this as an alternative
     * to radar_session when a Radar Session isn't available.
     */
    @SerializedName("data")
    Data data;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /**
     * <strong>Required.</strong> ID for the Radar Session to associate with the payment evaluation.
     * A <a href="https://docs.stripe.com/radar/radar-session">Radar Session</a> is a snapshot of
     * the browser metadata and device details that help Radar make more accurate predictions on
     * your payments.
     */
    @SerializedName("radar_session")
    String radarSession;

    private ClientDeviceMetadataDetails(
        Data data, Map<String, Object> extraParams, String radarSession) {
      this.data = data;
      this.extraParams = extraParams;
      this.radarSession = radarSession;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Data data;

      private Map<String, Object> extraParams;

      private String radarSession;

      /** Finalize and obtain parameter instance from this builder. */
      public PaymentEvaluationCreateParams.ClientDeviceMetadataDetails build() {
        return new PaymentEvaluationCreateParams.ClientDeviceMetadataDetails(
            this.data, this.extraParams, this.radarSession);
      }

      /**
       * Direct client device attributes such as IP address and user agent. Use this as an
       * alternative to radar_session when a Radar Session isn't available.
       */
      public Builder setData(PaymentEvaluationCreateParams.ClientDeviceMetadataDetails.Data data) {
        this.data = data;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * PaymentEvaluationCreateParams.ClientDeviceMetadataDetails#extraParams} for the field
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
       * See {@link PaymentEvaluationCreateParams.ClientDeviceMetadataDetails#extraParams} for the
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
       * <strong>Required.</strong> ID for the Radar Session to associate with the payment
       * evaluation. A <a href="https://docs.stripe.com/radar/radar-session">Radar Session</a> is a
       * snapshot of the browser metadata and device details that help Radar make more accurate
       * predictions on your payments.
       */
      public Builder setRadarSession(String radarSession) {
        this.radarSession = radarSession;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Data {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** <strong>Required.</strong> The IP address of the client device. */
      @SerializedName("ip")
      String ip;

      /** Pasted fields from the checkout flow. */
      @SerializedName("pasted_fields")
      List<PaymentEvaluationCreateParams.ClientDeviceMetadataDetails.Data.PastedField> pastedFields;

      /** The referrer of the client device. */
      @SerializedName("referrer")
      String referrer;

      /** The time on page in milliseconds. */
      @SerializedName("time_on_page_ms")
      Long timeOnPageMs;

      /** <strong>Required.</strong> The user agent of the client device. */
      @SerializedName("user_agent")
      String userAgent;

      private Data(
          Map<String, Object> extraParams,
          String ip,
          List<PaymentEvaluationCreateParams.ClientDeviceMetadataDetails.Data.PastedField>
              pastedFields,
          String referrer,
          Long timeOnPageMs,
          String userAgent) {
        this.extraParams = extraParams;
        this.ip = ip;
        this.pastedFields = pastedFields;
        this.referrer = referrer;
        this.timeOnPageMs = timeOnPageMs;
        this.userAgent = userAgent;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private String ip;

        private List<PaymentEvaluationCreateParams.ClientDeviceMetadataDetails.Data.PastedField>
            pastedFields;

        private String referrer;

        private Long timeOnPageMs;

        private String userAgent;

        /** Finalize and obtain parameter instance from this builder. */
        public PaymentEvaluationCreateParams.ClientDeviceMetadataDetails.Data build() {
          return new PaymentEvaluationCreateParams.ClientDeviceMetadataDetails.Data(
              this.extraParams,
              this.ip,
              this.pastedFields,
              this.referrer,
              this.timeOnPageMs,
              this.userAgent);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link
         * PaymentEvaluationCreateParams.ClientDeviceMetadataDetails.Data#extraParams} for the field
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
         * PaymentEvaluationCreateParams.ClientDeviceMetadataDetails.Data#extraParams} for the field
         * documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** <strong>Required.</strong> The IP address of the client device. */
        public Builder setIp(String ip) {
          this.ip = ip;
          return this;
        }

        /**
         * Add an element to `pastedFields` list. A list is initialized for the first `add/addAll`
         * call, and subsequent calls adds additional elements to the original list. See {@link
         * PaymentEvaluationCreateParams.ClientDeviceMetadataDetails.Data#pastedFields} for the
         * field documentation.
         */
        public Builder addPastedField(
            PaymentEvaluationCreateParams.ClientDeviceMetadataDetails.Data.PastedField element) {
          if (this.pastedFields == null) {
            this.pastedFields = new ArrayList<>();
          }
          this.pastedFields.add(element);
          return this;
        }

        /**
         * Add all elements to `pastedFields` list. A list is initialized for the first `add/addAll`
         * call, and subsequent calls adds additional elements to the original list. See {@link
         * PaymentEvaluationCreateParams.ClientDeviceMetadataDetails.Data#pastedFields} for the
         * field documentation.
         */
        public Builder addAllPastedField(
            List<PaymentEvaluationCreateParams.ClientDeviceMetadataDetails.Data.PastedField>
                elements) {
          if (this.pastedFields == null) {
            this.pastedFields = new ArrayList<>();
          }
          this.pastedFields.addAll(elements);
          return this;
        }

        /** The referrer of the client device. */
        public Builder setReferrer(String referrer) {
          this.referrer = referrer;
          return this;
        }

        /** The time on page in milliseconds. */
        public Builder setTimeOnPageMs(Long timeOnPageMs) {
          this.timeOnPageMs = timeOnPageMs;
          return this;
        }

        /** <strong>Required.</strong> The user agent of the client device. */
        public Builder setUserAgent(String userAgent) {
          this.userAgent = userAgent;
          return this;
        }
      }

      public enum PastedField implements ApiRequestParams.EnumParam {
        @SerializedName("cvc")
        CVC("cvc"),

        @SerializedName("exp")
        EXP("exp"),

        @SerializedName("number")
        NUMBER("number"),

        @SerializedName("zip")
        ZIP("zip");

        @Getter(onMethod_ = {@Override})
        private final String value;

        PastedField(String value) {
          this.value = value;
        }
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class CustomerDetails {
    /** The ID of the customer associated with the payment evaluation. */
    @SerializedName("customer")
    String customer;

    /** The ID of the Account representing the customer associated with the payment evaluation. */
    @SerializedName("customer_account")
    String customerAccount;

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

    /** The customer's full name or business name. */
    @SerializedName("name")
    String name;

    /** The customer's phone number. */
    @SerializedName("phone")
    String phone;

    private CustomerDetails(
        String customer,
        String customerAccount,
        String email,
        Map<String, Object> extraParams,
        String name,
        String phone) {
      this.customer = customer;
      this.customerAccount = customerAccount;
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

      private String customerAccount;

      private String email;

      private Map<String, Object> extraParams;

      private String name;

      private String phone;

      /** Finalize and obtain parameter instance from this builder. */
      public PaymentEvaluationCreateParams.CustomerDetails build() {
        return new PaymentEvaluationCreateParams.CustomerDetails(
            this.customer,
            this.customerAccount,
            this.email,
            this.extraParams,
            this.name,
            this.phone);
      }

      /** The ID of the customer associated with the payment evaluation. */
      public Builder setCustomer(String customer) {
        this.customer = customer;
        return this;
      }

      /** The ID of the Account representing the customer associated with the payment evaluation. */
      public Builder setCustomerAccount(String customerAccount) {
        this.customerAccount = customerAccount;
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
       * PaymentEvaluationCreateParams.CustomerDetails#extraParams} for the field documentation.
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
       * See {@link PaymentEvaluationCreateParams.CustomerDetails#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** The customer's full name or business name. */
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
  public static class PaymentDetails {
    /**
     * <strong>Required.</strong> The intended amount to collect with this payment. A positive
     * integer representing how much to charge in the <a
     * href="https://docs.stripe.com/currencies#zero-decimal">smallest currency unit</a> (for
     * example, 100 cents to charge 1.00 USD or 100 to charge 100 Yen, a zero-decimal currency).
     */
    @SerializedName("amount")
    Long amount;

    /**
     * <strong>Required.</strong> Three-letter <a
     * href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency code</a>, in lowercase.
     * Must be a <a href="https://stripe.com/docs/currencies">supported currency</a>.
     */
    @SerializedName("currency")
    String currency;

    /** An arbitrary string attached to the object. Often useful for displaying to users. */
    @SerializedName("description")
    String description;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** Details about the payment's customer presence and type. */
    @SerializedName("money_movement_details")
    MoneyMovementDetails moneyMovementDetails;

    /** <strong>Required.</strong> Details about the payment method to use for the payment. */
    @SerializedName("payment_method_details")
    PaymentMethodDetails paymentMethodDetails;

    /** Shipping details for the payment evaluation. */
    @SerializedName("shipping_details")
    ShippingDetails shippingDetails;

    /** Payment statement descriptor. */
    @SerializedName("statement_descriptor")
    String statementDescriptor;

    private PaymentDetails(
        Long amount,
        String currency,
        String description,
        Map<String, Object> extraParams,
        MoneyMovementDetails moneyMovementDetails,
        PaymentMethodDetails paymentMethodDetails,
        ShippingDetails shippingDetails,
        String statementDescriptor) {
      this.amount = amount;
      this.currency = currency;
      this.description = description;
      this.extraParams = extraParams;
      this.moneyMovementDetails = moneyMovementDetails;
      this.paymentMethodDetails = paymentMethodDetails;
      this.shippingDetails = shippingDetails;
      this.statementDescriptor = statementDescriptor;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Long amount;

      private String currency;

      private String description;

      private Map<String, Object> extraParams;

      private MoneyMovementDetails moneyMovementDetails;

      private PaymentMethodDetails paymentMethodDetails;

      private ShippingDetails shippingDetails;

      private String statementDescriptor;

      /** Finalize and obtain parameter instance from this builder. */
      public PaymentEvaluationCreateParams.PaymentDetails build() {
        return new PaymentEvaluationCreateParams.PaymentDetails(
            this.amount,
            this.currency,
            this.description,
            this.extraParams,
            this.moneyMovementDetails,
            this.paymentMethodDetails,
            this.shippingDetails,
            this.statementDescriptor);
      }

      /**
       * <strong>Required.</strong> The intended amount to collect with this payment. A positive
       * integer representing how much to charge in the <a
       * href="https://docs.stripe.com/currencies#zero-decimal">smallest currency unit</a> (for
       * example, 100 cents to charge 1.00 USD or 100 to charge 100 Yen, a zero-decimal currency).
       */
      public Builder setAmount(Long amount) {
        this.amount = amount;
        return this;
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

      /** An arbitrary string attached to the object. Often useful for displaying to users. */
      public Builder setDescription(String description) {
        this.description = description;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * PaymentEvaluationCreateParams.PaymentDetails#extraParams} for the field documentation.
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
       * See {@link PaymentEvaluationCreateParams.PaymentDetails#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** Details about the payment's customer presence and type. */
      public Builder setMoneyMovementDetails(
          PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails moneyMovementDetails) {
        this.moneyMovementDetails = moneyMovementDetails;
        return this;
      }

      /** <strong>Required.</strong> Details about the payment method to use for the payment. */
      public Builder setPaymentMethodDetails(
          PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails paymentMethodDetails) {
        this.paymentMethodDetails = paymentMethodDetails;
        return this;
      }

      /** Shipping details for the payment evaluation. */
      public Builder setShippingDetails(
          PaymentEvaluationCreateParams.PaymentDetails.ShippingDetails shippingDetails) {
        this.shippingDetails = shippingDetails;
        return this;
      }

      /** Payment statement descriptor. */
      public Builder setStatementDescriptor(String statementDescriptor) {
        this.statementDescriptor = statementDescriptor;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class MoneyMovementDetails {
      /** Describes card money movement details. */
      @SerializedName("card")
      Card card;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** <strong>Required.</strong> Describes the type of money movement. */
      @SerializedName("money_movement_type")
      MoneyMovementType moneyMovementType;

      /** Describes SEPA debit money movement details. */
      @SerializedName("sepa_debit")
      SepaDebit sepaDebit;

      /** Describes US bank account money movement details. */
      @SerializedName("us_bank_account")
      UsBankAccount usBankAccount;

      private MoneyMovementDetails(
          Card card,
          Map<String, Object> extraParams,
          MoneyMovementType moneyMovementType,
          SepaDebit sepaDebit,
          UsBankAccount usBankAccount) {
        this.card = card;
        this.extraParams = extraParams;
        this.moneyMovementType = moneyMovementType;
        this.sepaDebit = sepaDebit;
        this.usBankAccount = usBankAccount;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Card card;

        private Map<String, Object> extraParams;

        private MoneyMovementType moneyMovementType;

        private SepaDebit sepaDebit;

        private UsBankAccount usBankAccount;

        /** Finalize and obtain parameter instance from this builder. */
        public PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails build() {
          return new PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails(
              this.card,
              this.extraParams,
              this.moneyMovementType,
              this.sepaDebit,
              this.usBankAccount);
        }

        /** Describes card money movement details. */
        public Builder setCard(
            PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails.Card card) {
          this.card = card;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link
         * PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails#extraParams} for the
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
         * PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails#extraParams} for the
         * field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** <strong>Required.</strong> Describes the type of money movement. */
        public Builder setMoneyMovementType(
            PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails.MoneyMovementType
                moneyMovementType) {
          this.moneyMovementType = moneyMovementType;
          return this;
        }

        /** Describes SEPA debit money movement details. */
        public Builder setSepaDebit(
            PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails.SepaDebit sepaDebit) {
          this.sepaDebit = sepaDebit;
          return this;
        }

        /** Describes US bank account money movement details. */
        public Builder setUsBankAccount(
            PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails.UsBankAccount
                usBankAccount) {
          this.usBankAccount = usBankAccount;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Card {
        /** Describes the presence of the customer during the payment. */
        @SerializedName("customer_presence")
        CustomerPresence customerPresence;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** Describes the type of payment. */
        @SerializedName("payment_type")
        PaymentType paymentType;

        private Card(
            CustomerPresence customerPresence,
            Map<String, Object> extraParams,
            PaymentType paymentType) {
          this.customerPresence = customerPresence;
          this.extraParams = extraParams;
          this.paymentType = paymentType;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private CustomerPresence customerPresence;

          private Map<String, Object> extraParams;

          private PaymentType paymentType;

          /** Finalize and obtain parameter instance from this builder. */
          public PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails.Card build() {
            return new PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails.Card(
                this.customerPresence, this.extraParams, this.paymentType);
          }

          /** Describes the presence of the customer during the payment. */
          public Builder setCustomerPresence(
              PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails.Card
                      .CustomerPresence
                  customerPresence) {
            this.customerPresence = customerPresence;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails.Card#extraParams} for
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
           * PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails.Card#extraParams} for
           * the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** Describes the type of payment. */
          public Builder setPaymentType(
              PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails.Card.PaymentType
                  paymentType) {
            this.paymentType = paymentType;
            return this;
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

        public enum PaymentType implements ApiRequestParams.EnumParam {
          @SerializedName("one_off")
          ONE_OFF("one_off"),

          @SerializedName("recurring")
          RECURRING("recurring"),

          @SerializedName("setup_one_off")
          SETUP_ONE_OFF("setup_one_off"),

          @SerializedName("setup_recurring")
          SETUP_RECURRING("setup_recurring");

          @Getter(onMethod_ = {@Override})
          private final String value;

          PaymentType(String value) {
            this.value = value;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class SepaDebit {
        /**
         * Supply the SEPA Creditor Identifier configured for the intended debit with your selected
         * processor. Obtain it from your processor's SEPA configuration API or onboarding/support
         * information. Do not supply a statement descriptor, IBAN, processor merchant-account ID,
         * or mandate reference. If the creditor identifier is unknown, omit it.
         */
        @SerializedName("creditor_id")
        String creditorId;

        /** Describes the presence of the customer during the payment. */
        @SerializedName("customer_presence")
        CustomerPresence customerPresence;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** Describes whether this payment is one-off or recurring. */
        @SerializedName("payment_type")
        PaymentType paymentType;

        private SepaDebit(
            String creditorId,
            CustomerPresence customerPresence,
            Map<String, Object> extraParams,
            PaymentType paymentType) {
          this.creditorId = creditorId;
          this.customerPresence = customerPresence;
          this.extraParams = extraParams;
          this.paymentType = paymentType;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private String creditorId;

          private CustomerPresence customerPresence;

          private Map<String, Object> extraParams;

          private PaymentType paymentType;

          /** Finalize and obtain parameter instance from this builder. */
          public PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails.SepaDebit
              build() {
            return new PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails.SepaDebit(
                this.creditorId, this.customerPresence, this.extraParams, this.paymentType);
          }

          /**
           * Supply the SEPA Creditor Identifier configured for the intended debit with your
           * selected processor. Obtain it from your processor's SEPA configuration API or
           * onboarding/support information. Do not supply a statement descriptor, IBAN, processor
           * merchant-account ID, or mandate reference. If the creditor identifier is unknown, omit
           * it.
           */
          public Builder setCreditorId(String creditorId) {
            this.creditorId = creditorId;
            return this;
          }

          /** Describes the presence of the customer during the payment. */
          public Builder setCustomerPresence(
              PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails.SepaDebit
                      .CustomerPresence
                  customerPresence) {
            this.customerPresence = customerPresence;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails.SepaDebit#extraParams}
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
           * PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails.SepaDebit#extraParams}
           * for the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** Describes whether this payment is one-off or recurring. */
          public Builder setPaymentType(
              PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails.SepaDebit
                      .PaymentType
                  paymentType) {
            this.paymentType = paymentType;
            return this;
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

        public enum PaymentType implements ApiRequestParams.EnumParam {
          @SerializedName("one_off")
          ONE_OFF("one_off"),

          @SerializedName("recurring")
          RECURRING("recurring");

          @Getter(onMethod_ = {@Override})
          private final String value;

          PaymentType(String value) {
            this.value = value;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class UsBankAccount {
        /** Describes the presence of the customer during the payment. */
        @SerializedName("customer_presence")
        CustomerPresence customerPresence;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** Describes the type of US bank account payment. */
        @SerializedName("payment_type")
        PaymentType paymentType;

        private UsBankAccount(
            CustomerPresence customerPresence,
            Map<String, Object> extraParams,
            PaymentType paymentType) {
          this.customerPresence = customerPresence;
          this.extraParams = extraParams;
          this.paymentType = paymentType;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private CustomerPresence customerPresence;

          private Map<String, Object> extraParams;

          private PaymentType paymentType;

          /** Finalize and obtain parameter instance from this builder. */
          public PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails.UsBankAccount
              build() {
            return new PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails
                .UsBankAccount(this.customerPresence, this.extraParams, this.paymentType);
          }

          /** Describes the presence of the customer during the payment. */
          public Builder setCustomerPresence(
              PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails.UsBankAccount
                      .CustomerPresence
                  customerPresence) {
            this.customerPresence = customerPresence;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails.UsBankAccount#extraParams}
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
           * PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails.UsBankAccount#extraParams}
           * for the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** Describes the type of US bank account payment. */
          public Builder setPaymentType(
              PaymentEvaluationCreateParams.PaymentDetails.MoneyMovementDetails.UsBankAccount
                      .PaymentType
                  paymentType) {
            this.paymentType = paymentType;
            return this;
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

        public enum PaymentType implements ApiRequestParams.EnumParam {
          @SerializedName("one_off")
          ONE_OFF("one_off"),

          @SerializedName("recurring")
          RECURRING("recurring");

          @Getter(onMethod_ = {@Override})
          private final String value;

          PaymentType(String value) {
            this.value = value;
          }
        }
      }

      public enum MoneyMovementType implements ApiRequestParams.EnumParam {
        @SerializedName("card")
        CARD("card"),

        @SerializedName("sepa_debit")
        SEPA_DEBIT("sepa_debit"),

        @SerializedName("us_bank_account")
        US_BANK_ACCOUNT("us_bank_account");

        @Getter(onMethod_ = {@Override})
        private final String value;

        MoneyMovementType(String value) {
          this.value = value;
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class PaymentMethodDetails {
      /** Billing information associated with the payment evaluation. */
      @SerializedName("billing_details")
      BillingDetails billingDetails;

      /** Masked/raw PAN card details to use as an alternative to a payment_method token. */
      @SerializedName("card")
      Card card;

      /** Inline Cash App Pay details. */
      @SerializedName("cashapp")
      Cashapp cashapp;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** <strong>Required.</strong> ID of the payment method used in this payment evaluation. */
      @SerializedName("payment_method")
      String paymentMethod;

      /** Inline PayPal details. */
      @SerializedName("paypal")
      Paypal paypal;

      /**
       * Type of the inline payment method details. Required when {@code payment_method} is omitted.
       */
      @SerializedName("type")
      Type type;

      private PaymentMethodDetails(
          BillingDetails billingDetails,
          Card card,
          Cashapp cashapp,
          Map<String, Object> extraParams,
          String paymentMethod,
          Paypal paypal,
          Type type) {
        this.billingDetails = billingDetails;
        this.card = card;
        this.cashapp = cashapp;
        this.extraParams = extraParams;
        this.paymentMethod = paymentMethod;
        this.paypal = paypal;
        this.type = type;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private BillingDetails billingDetails;

        private Card card;

        private Cashapp cashapp;

        private Map<String, Object> extraParams;

        private String paymentMethod;

        private Paypal paypal;

        private Type type;

        /** Finalize and obtain parameter instance from this builder. */
        public PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails build() {
          return new PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails(
              this.billingDetails,
              this.card,
              this.cashapp,
              this.extraParams,
              this.paymentMethod,
              this.paypal,
              this.type);
        }

        /** Billing information associated with the payment evaluation. */
        public Builder setBillingDetails(
            PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.BillingDetails
                billingDetails) {
          this.billingDetails = billingDetails;
          return this;
        }

        /** Masked/raw PAN card details to use as an alternative to a payment_method token. */
        public Builder setCard(
            PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.Card card) {
          this.card = card;
          return this;
        }

        /** Inline Cash App Pay details. */
        public Builder setCashapp(
            PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.Cashapp cashapp) {
          this.cashapp = cashapp;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link
         * PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails#extraParams} for the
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
         * PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails#extraParams} for the
         * field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** <strong>Required.</strong> ID of the payment method used in this payment evaluation. */
        public Builder setPaymentMethod(String paymentMethod) {
          this.paymentMethod = paymentMethod;
          return this;
        }

        /** Inline PayPal details. */
        public Builder setPaypal(
            PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.Paypal paypal) {
          this.paypal = paypal;
          return this;
        }

        /**
         * Type of the inline payment method details. Required when {@code payment_method} is
         * omitted.
         */
        public Builder setType(
            PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.Type type) {
          this.type = type;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class BillingDetails {
        /** Billing address. */
        @SerializedName("address")
        Address address;

        /** Email address. */
        @SerializedName("email")
        String email;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** Full name. */
        @SerializedName("name")
        String name;

        /** Billing phone number (including extension). */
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
          public PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.BillingDetails
              build() {
            return new PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails
                .BillingDetails(this.address, this.email, this.extraParams, this.name, this.phone);
          }

          /** Billing address. */
          public Builder setAddress(
              PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.BillingDetails
                      .Address
                  address) {
            this.address = address;
            return this;
          }

          /** Email address. */
          public Builder setEmail(String email) {
            this.email = email;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.BillingDetails#extraParams}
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
           * PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.BillingDetails#extraParams}
           * for the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** Full name. */
          public Builder setName(String name) {
            this.name = name;
            return this;
          }

          /** Billing phone number (including extension). */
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
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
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
            public PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.BillingDetails
                    .Address
                build() {
              return new PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails
                  .BillingDetails.Address(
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
             * Two-letter country code (<a
             * href="https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2">ISO 3166-1 alpha-2</a>).
             */
            public Builder setCountry(String country) {
              this.country = country;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.BillingDetails.Address#extraParams}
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.BillingDetails.Address#extraParams}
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
        /** The CVC of the card. */
        @SerializedName("cvc")
        String cvc;

        /** <strong>Required.</strong> Two-digit number representing the card's expiration month. */
        @SerializedName("exp_month")
        Long expMonth;

        /** <strong>Required.</strong> Four-digit number representing the card's expiration year. */
        @SerializedName("exp_year")
        Long expYear;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** First six digits of the card number. */
        @SerializedName("first6")
        String first6;

        /** Last four digits of the card number. */
        @SerializedName("last4")
        String last4;

        /** The card number, as a string without any separators. */
        @SerializedName("number")
        String number;

        private Card(
            String cvc,
            Long expMonth,
            Long expYear,
            Map<String, Object> extraParams,
            String first6,
            String last4,
            String number) {
          this.cvc = cvc;
          this.expMonth = expMonth;
          this.expYear = expYear;
          this.extraParams = extraParams;
          this.first6 = first6;
          this.last4 = last4;
          this.number = number;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private String cvc;

          private Long expMonth;

          private Long expYear;

          private Map<String, Object> extraParams;

          private String first6;

          private String last4;

          private String number;

          /** Finalize and obtain parameter instance from this builder. */
          public PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.Card build() {
            return new PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.Card(
                this.cvc,
                this.expMonth,
                this.expYear,
                this.extraParams,
                this.first6,
                this.last4,
                this.number);
          }

          /** The CVC of the card. */
          public Builder setCvc(String cvc) {
            this.cvc = cvc;
            return this;
          }

          /**
           * <strong>Required.</strong> Two-digit number representing the card's expiration month.
           */
          public Builder setExpMonth(Long expMonth) {
            this.expMonth = expMonth;
            return this;
          }

          /**
           * <strong>Required.</strong> Four-digit number representing the card's expiration year.
           */
          public Builder setExpYear(Long expYear) {
            this.expYear = expYear;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.Card#extraParams} for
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
           * PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.Card#extraParams} for
           * the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** First six digits of the card number. */
          public Builder setFirst6(String first6) {
            this.first6 = first6;
            return this;
          }

          /** Last four digits of the card number. */
          public Builder setLast4(String last4) {
            this.last4 = last4;
            return this;
          }

          /** The card number, as a string without any separators. */
          public Builder setNumber(String number) {
            this.number = number;
            return this;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Cashapp {
        /**
         * <strong>Required.</strong> A unique and immutable identifier assigned by Cash App to
         * every buyer.
         */
        @SerializedName("buyer_id")
        String buyerId;

        /** A public identifier for buyers using Cash App. */
        @SerializedName("cashtag")
        String cashtag;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        private Cashapp(String buyerId, String cashtag, Map<String, Object> extraParams) {
          this.buyerId = buyerId;
          this.cashtag = cashtag;
          this.extraParams = extraParams;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private String buyerId;

          private String cashtag;

          private Map<String, Object> extraParams;

          /** Finalize and obtain parameter instance from this builder. */
          public PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.Cashapp build() {
            return new PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.Cashapp(
                this.buyerId, this.cashtag, this.extraParams);
          }

          /**
           * <strong>Required.</strong> A unique and immutable identifier assigned by Cash App to
           * every buyer.
           */
          public Builder setBuyerId(String buyerId) {
            this.buyerId = buyerId;
            return this;
          }

          /** A public identifier for buyers using Cash App. */
          public Builder setCashtag(String cashtag) {
            this.cashtag = cashtag;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.Cashapp#extraParams}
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
           * PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.Cashapp#extraParams}
           * for the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Paypal {
        /** Two-letter ISO code representing the buyer's country. */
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

        /** <strong>Required.</strong> PayPal account owner's email. */
        @SerializedName("payer_email")
        String payerEmail;

        /**
         * <strong>Required.</strong> PayPal account PayerID. This identifier uniquely identifies
         * the PayPal customer.
         */
        @SerializedName("payer_id")
        String payerId;

        /** PayPal account owner's full name. */
        @SerializedName("payer_name")
        String payerName;

        private Paypal(
            String country,
            Map<String, Object> extraParams,
            String payerEmail,
            String payerId,
            String payerName) {
          this.country = country;
          this.extraParams = extraParams;
          this.payerEmail = payerEmail;
          this.payerId = payerId;
          this.payerName = payerName;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private String country;

          private Map<String, Object> extraParams;

          private String payerEmail;

          private String payerId;

          private String payerName;

          /** Finalize and obtain parameter instance from this builder. */
          public PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.Paypal build() {
            return new PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.Paypal(
                this.country, this.extraParams, this.payerEmail, this.payerId, this.payerName);
          }

          /** Two-letter ISO code representing the buyer's country. */
          public Builder setCountry(String country) {
            this.country = country;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.Paypal#extraParams}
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
           * PaymentEvaluationCreateParams.PaymentDetails.PaymentMethodDetails.Paypal#extraParams}
           * for the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** <strong>Required.</strong> PayPal account owner's email. */
          public Builder setPayerEmail(String payerEmail) {
            this.payerEmail = payerEmail;
            return this;
          }

          /**
           * <strong>Required.</strong> PayPal account PayerID. This identifier uniquely identifies
           * the PayPal customer.
           */
          public Builder setPayerId(String payerId) {
            this.payerId = payerId;
            return this;
          }

          /** PayPal account owner's full name. */
          public Builder setPayerName(String payerName) {
            this.payerName = payerName;
            return this;
          }
        }
      }

      public enum Type implements ApiRequestParams.EnumParam {
        @SerializedName("card")
        CARD("card"),

        @SerializedName("cashapp")
        CASHAPP("cashapp"),

        @SerializedName("paypal")
        PAYPAL("paypal");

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
      /** Shipping address. */
      @SerializedName("address")
      Address address;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** Shipping name. */
      @SerializedName("name")
      String name;

      /** Shipping phone number. */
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
        public PaymentEvaluationCreateParams.PaymentDetails.ShippingDetails build() {
          return new PaymentEvaluationCreateParams.PaymentDetails.ShippingDetails(
              this.address, this.extraParams, this.name, this.phone);
        }

        /** Shipping address. */
        public Builder setAddress(
            PaymentEvaluationCreateParams.PaymentDetails.ShippingDetails.Address address) {
          this.address = address;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link PaymentEvaluationCreateParams.PaymentDetails.ShippingDetails#extraParams}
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
         * map. See {@link PaymentEvaluationCreateParams.PaymentDetails.ShippingDetails#extraParams}
         * for the field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** Shipping name. */
        public Builder setName(String name) {
          this.name = name;
          return this;
        }

        /** Shipping phone number. */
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
          public PaymentEvaluationCreateParams.PaymentDetails.ShippingDetails.Address build() {
            return new PaymentEvaluationCreateParams.PaymentDetails.ShippingDetails.Address(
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
           * PaymentEvaluationCreateParams.PaymentDetails.ShippingDetails.Address#extraParams} for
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
           * PaymentEvaluationCreateParams.PaymentDetails.ShippingDetails.Address#extraParams} for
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
  }

  public enum RequestedSignal implements ApiRequestParams.EnumParam {
    @SerializedName("bank_initiated_return")
    BANK_INITIATED_RETURN("bank_initiated_return"),

    @SerializedName("bot")
    BOT("bot"),

    @SerializedName("card_testing")
    CARD_TESTING("card_testing"),

    @SerializedName("early_fraud_warning")
    EARLY_FRAUD_WARNING("early_fraud_warning"),

    @SerializedName("fraudulent_dispute")
    FRAUDULENT_DISPUTE("fraudulent_dispute"),

    @SerializedName("fraudulent_payment")
    FRAUDULENT_PAYMENT("fraudulent_payment");

    @Getter(onMethod_ = {@Override})
    private final String value;

    RequestedSignal(String value) {
      this.value = value;
    }
  }
}
