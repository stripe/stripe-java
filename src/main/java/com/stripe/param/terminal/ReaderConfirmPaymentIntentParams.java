// File generated from our OpenAPI spec
package com.stripe.param.terminal;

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
public class ReaderConfirmPaymentIntentParams extends ApiRequestParams {
  /** Configuration overrides for this confirmation, such as surcharge settings and return URL. */
  @SerializedName("confirm_config")
  ConfirmConfig confirmConfig;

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

  /** <strong>Required.</strong> The ID of the PaymentIntent to confirm. */
  @SerializedName("payment_intent")
  String paymentIntent;

  private ReaderConfirmPaymentIntentParams(
      ConfirmConfig confirmConfig,
      List<String> expand,
      Map<String, Object> extraParams,
      String paymentIntent) {
    this.confirmConfig = confirmConfig;
    this.expand = expand;
    this.extraParams = extraParams;
    this.paymentIntent = paymentIntent;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private ConfirmConfig confirmConfig;

    private List<String> expand;

    private Map<String, Object> extraParams;

    private String paymentIntent;

    /** Finalize and obtain parameter instance from this builder. */
    public ReaderConfirmPaymentIntentParams build() {
      return new ReaderConfirmPaymentIntentParams(
          this.confirmConfig, this.expand, this.extraParams, this.paymentIntent);
    }

    /** Configuration overrides for this confirmation, such as surcharge settings and return URL. */
    public Builder setConfirmConfig(ReaderConfirmPaymentIntentParams.ConfirmConfig confirmConfig) {
      this.confirmConfig = confirmConfig;
      return this;
    }

    /**
     * Add an element to `expand` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * ReaderConfirmPaymentIntentParams#expand} for the field documentation.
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
     * ReaderConfirmPaymentIntentParams#expand} for the field documentation.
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
     * ReaderConfirmPaymentIntentParams#extraParams} for the field documentation.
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
     * See {@link ReaderConfirmPaymentIntentParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /** <strong>Required.</strong> The ID of the PaymentIntent to confirm. */
    public Builder setPaymentIntent(String paymentIntent) {
      this.paymentIntent = paymentIntent;
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class ConfirmConfig {
    /**
     * Surcharge amount to use when confirming the PaymentIntent. Use {@code
     * confirm_config[surcharge][amount]} instead.
     */
    @SerializedName("amount_surcharge")
    Long amountSurcharge;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /**
     * The URL to redirect your customer back to after they authenticate or cancel their payment on
     * the payment method's app or site. If you'd prefer to redirect to a mobile application, you
     * can alternatively supply an application URI scheme.
     */
    @SerializedName("return_url")
    String returnUrl;

    /** Configure surcharge related parameters for the transaction. */
    @SerializedName("surcharge")
    Surcharge surcharge;

    private ConfirmConfig(
        Long amountSurcharge,
        Map<String, Object> extraParams,
        String returnUrl,
        Surcharge surcharge) {
      this.amountSurcharge = amountSurcharge;
      this.extraParams = extraParams;
      this.returnUrl = returnUrl;
      this.surcharge = surcharge;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Long amountSurcharge;

      private Map<String, Object> extraParams;

      private String returnUrl;

      private Surcharge surcharge;

      /** Finalize and obtain parameter instance from this builder. */
      public ReaderConfirmPaymentIntentParams.ConfirmConfig build() {
        return new ReaderConfirmPaymentIntentParams.ConfirmConfig(
            this.amountSurcharge, this.extraParams, this.returnUrl, this.surcharge);
      }

      /**
       * Surcharge amount to use when confirming the PaymentIntent. Use {@code
       * confirm_config[surcharge][amount]} instead.
       */
      public Builder setAmountSurcharge(Long amountSurcharge) {
        this.amountSurcharge = amountSurcharge;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * ReaderConfirmPaymentIntentParams.ConfirmConfig#extraParams} for the field documentation.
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
       * See {@link ReaderConfirmPaymentIntentParams.ConfirmConfig#extraParams} for the field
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
       * The URL to redirect your customer back to after they authenticate or cancel their payment
       * on the payment method's app or site. If you'd prefer to redirect to a mobile application,
       * you can alternatively supply an application URI scheme.
       */
      public Builder setReturnUrl(String returnUrl) {
        this.returnUrl = returnUrl;
        return this;
      }

      /** Configure surcharge related parameters for the transaction. */
      public Builder setSurcharge(
          ReaderConfirmPaymentIntentParams.ConfirmConfig.Surcharge surcharge) {
        this.surcharge = surcharge;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Surcharge {
      /** <strong>Required.</strong> The surcharge amount to apply to the transaction in cents. */
      @SerializedName("amount")
      Long amount;

      /** The consent information for the surcharge. */
      @SerializedName("consent")
      Consent consent;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      private Surcharge(Long amount, Consent consent, Map<String, Object> extraParams) {
        this.amount = amount;
        this.consent = consent;
        this.extraParams = extraParams;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Long amount;

        private Consent consent;

        private Map<String, Object> extraParams;

        /** Finalize and obtain parameter instance from this builder. */
        public ReaderConfirmPaymentIntentParams.ConfirmConfig.Surcharge build() {
          return new ReaderConfirmPaymentIntentParams.ConfirmConfig.Surcharge(
              this.amount, this.consent, this.extraParams);
        }

        /** <strong>Required.</strong> The surcharge amount to apply to the transaction in cents. */
        public Builder setAmount(Long amount) {
          this.amount = amount;
          return this;
        }

        /** The consent information for the surcharge. */
        public Builder setConsent(
            ReaderConfirmPaymentIntentParams.ConfirmConfig.Surcharge.Consent consent) {
          this.consent = consent;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link ReaderConfirmPaymentIntentParams.ConfirmConfig.Surcharge#extraParams} for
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
         * map. See {@link ReaderConfirmPaymentIntentParams.ConfirmConfig.Surcharge#extraParams} for
         * the field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Consent {
        /** <strong>Required.</strong> Whether to collect consent for surcharging. */
        @SerializedName("collection")
        Collection collection;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** The notice to display to the customer when collecting consent for surcharging. */
        @SerializedName("notice")
        String notice;

        /**
         * The simulated consent result. Only available for simulated readers in a sandbox with
         * consent collection enabled.
         */
        @SerializedName("simulated_result")
        SimulatedResult simulatedResult;

        private Consent(
            Collection collection,
            Map<String, Object> extraParams,
            String notice,
            SimulatedResult simulatedResult) {
          this.collection = collection;
          this.extraParams = extraParams;
          this.notice = notice;
          this.simulatedResult = simulatedResult;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Collection collection;

          private Map<String, Object> extraParams;

          private String notice;

          private SimulatedResult simulatedResult;

          /** Finalize and obtain parameter instance from this builder. */
          public ReaderConfirmPaymentIntentParams.ConfirmConfig.Surcharge.Consent build() {
            return new ReaderConfirmPaymentIntentParams.ConfirmConfig.Surcharge.Consent(
                this.collection, this.extraParams, this.notice, this.simulatedResult);
          }

          /** <strong>Required.</strong> Whether to collect consent for surcharging. */
          public Builder setCollection(
              ReaderConfirmPaymentIntentParams.ConfirmConfig.Surcharge.Consent.Collection
                  collection) {
            this.collection = collection;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * ReaderConfirmPaymentIntentParams.ConfirmConfig.Surcharge.Consent#extraParams} for the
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
           * ReaderConfirmPaymentIntentParams.ConfirmConfig.Surcharge.Consent#extraParams} for the
           * field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** The notice to display to the customer when collecting consent for surcharging. */
          public Builder setNotice(String notice) {
            this.notice = notice;
            return this;
          }

          /**
           * The simulated consent result. Only available for simulated readers in a sandbox with
           * consent collection enabled.
           */
          public Builder setSimulatedResult(
              ReaderConfirmPaymentIntentParams.ConfirmConfig.Surcharge.Consent.SimulatedResult
                  simulatedResult) {
            this.simulatedResult = simulatedResult;
            return this;
          }
        }

        public enum Collection implements ApiRequestParams.EnumParam {
          @SerializedName("disabled")
          DISABLED("disabled"),

          @SerializedName("enabled")
          ENABLED("enabled");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Collection(String value) {
            this.value = value;
          }
        }

        public enum SimulatedResult implements ApiRequestParams.EnumParam {
          @SerializedName("accepted")
          ACCEPTED("accepted"),

          @SerializedName("declined")
          DECLINED("declined"),

          @SerializedName("timeout")
          TIMEOUT("timeout");

          @Getter(onMethod_ = {@Override})
          private final String value;

          SimulatedResult(String value) {
            this.value = value;
          }
        }
      }
    }
  }
}
