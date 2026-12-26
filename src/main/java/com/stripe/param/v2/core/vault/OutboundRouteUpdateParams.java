// File generated from our OpenAPI spec
package com.stripe.param.v2.core.vault;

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
public class OutboundRouteUpdateParams extends ApiRequestParams {
  /** The request and response body format. */
  @SerializedName("content_type")
  ContentType contentType;

  /**
   * Map of extra parameters for custom features not available in this client library. The content
   * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
   * key/value pair is serialized as if the key is a root-level field (serialized) name in this
   * param object. Effectively, this map is flattened to its parent instance.
   */
  @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
  Map<String, Object> extraParams;

  /** The destination hostname, without a scheme, port, path, or query string. */
  @SerializedName("host")
  Object host;

  /** A name for the route. */
  @SerializedName("name")
  Object name;

  /** The HTTP operation permitted by the route. */
  @SerializedName("operation")
  Operation operation;

  /**
   * Replaces the entire {@code request_handling} configuration. Pass an empty object to remove the
   * existing configuration.
   */
  @SerializedName("request_handling")
  RequestHandling requestHandling;

  /**
   * Replaces the entire {@code response_handling} configuration. Pass an empty object or an empty
   * {@code redactions} list to remove the existing configuration.
   */
  @SerializedName("response_handling")
  ResponseHandling responseHandling;

  private OutboundRouteUpdateParams(
      ContentType contentType,
      Map<String, Object> extraParams,
      Object host,
      Object name,
      Operation operation,
      RequestHandling requestHandling,
      ResponseHandling responseHandling) {
    this.contentType = contentType;
    this.extraParams = extraParams;
    this.host = host;
    this.name = name;
    this.operation = operation;
    this.requestHandling = requestHandling;
    this.responseHandling = responseHandling;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private ContentType contentType;

    private Map<String, Object> extraParams;

    private Object host;

    private Object name;

    private Operation operation;

    private RequestHandling requestHandling;

    private ResponseHandling responseHandling;

    /** Finalize and obtain parameter instance from this builder. */
    public OutboundRouteUpdateParams build() {
      return new OutboundRouteUpdateParams(
          this.contentType,
          this.extraParams,
          this.host,
          this.name,
          this.operation,
          this.requestHandling,
          this.responseHandling);
    }

    /** The request and response body format. */
    public Builder setContentType(OutboundRouteUpdateParams.ContentType contentType) {
      this.contentType = contentType;
      return this;
    }

    /**
     * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
     * call, and subsequent calls add additional key/value pairs to the original map. See {@link
     * OutboundRouteUpdateParams#extraParams} for the field documentation.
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
     * See {@link OutboundRouteUpdateParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /** The destination hostname, without a scheme, port, path, or query string. */
    public Builder setHost(String host) {
      this.host = host;
      return this;
    }

    /** The destination hostname, without a scheme, port, path, or query string. */
    public Builder setHost(EmptyParam host) {
      this.host = host;
      return this;
    }

    /** A name for the route. */
    public Builder setName(String name) {
      this.name = name;
      return this;
    }

    /** A name for the route. */
    public Builder setName(EmptyParam name) {
      this.name = name;
      return this;
    }

    /** The HTTP operation permitted by the route. */
    public Builder setOperation(OutboundRouteUpdateParams.Operation operation) {
      this.operation = operation;
      return this;
    }

    /**
     * Replaces the entire {@code request_handling} configuration. Pass an empty object to remove
     * the existing configuration.
     */
    public Builder setRequestHandling(OutboundRouteUpdateParams.RequestHandling requestHandling) {
      this.requestHandling = requestHandling;
      return this;
    }

    /**
     * Replaces the entire {@code response_handling} configuration. Pass an empty object or an empty
     * {@code redactions} list to remove the existing configuration.
     */
    public Builder setResponseHandling(
        OutboundRouteUpdateParams.ResponseHandling responseHandling) {
      this.responseHandling = responseHandling;
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class Operation {
    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** <strong>Required.</strong> The HTTP method. */
    @SerializedName("type")
    Type type;

    private Operation(Map<String, Object> extraParams, Type type) {
      this.extraParams = extraParams;
      this.type = type;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Map<String, Object> extraParams;

      private Type type;

      /** Finalize and obtain parameter instance from this builder. */
      public OutboundRouteUpdateParams.Operation build() {
        return new OutboundRouteUpdateParams.Operation(this.extraParams, this.type);
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * OutboundRouteUpdateParams.Operation#extraParams} for the field documentation.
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
       * See {@link OutboundRouteUpdateParams.Operation#extraParams} for the field documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** <strong>Required.</strong> The HTTP method. */
      public Builder setType(OutboundRouteUpdateParams.Operation.Type type) {
        this.type = type;
        return this;
      }
    }

    public enum Type implements ApiRequestParams.EnumParam {
      @SerializedName("POST")
      POST("POST");

      @Getter(onMethod_ = {@Override})
      private final String value;

      Type(String value) {
        this.value = value;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class RequestHandling {
    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** Injections for the request body. */
    @SerializedName("injections")
    Injections injections;

    private RequestHandling(Map<String, Object> extraParams, Injections injections) {
      this.extraParams = extraParams;
      this.injections = injections;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Map<String, Object> extraParams;

      private Injections injections;

      /** Finalize and obtain parameter instance from this builder. */
      public OutboundRouteUpdateParams.RequestHandling build() {
        return new OutboundRouteUpdateParams.RequestHandling(this.extraParams, this.injections);
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * OutboundRouteUpdateParams.RequestHandling#extraParams} for the field documentation.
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
       * See {@link OutboundRouteUpdateParams.RequestHandling#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** Injections for the request body. */
      public Builder setInjections(
          OutboundRouteUpdateParams.RequestHandling.Injections injections) {
        this.injections = injections;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Injections {
      /** Card injections. */
      @SerializedName("card")
      Card card;

      /** CVC token injections. */
      @SerializedName("cvc")
      Cvc cvc;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** Network token injections. */
      @SerializedName("network_token")
      NetworkToken networkToken;

      /** Token injections for 3D Secure. */
      @SerializedName("three_d_secure")
      ThreeDSecure threeDSecure;

      /** US bank account injections. */
      @SerializedName("us_bank_account")
      UsBankAccount usBankAccount;

      private Injections(
          Card card,
          Cvc cvc,
          Map<String, Object> extraParams,
          NetworkToken networkToken,
          ThreeDSecure threeDSecure,
          UsBankAccount usBankAccount) {
        this.card = card;
        this.cvc = cvc;
        this.extraParams = extraParams;
        this.networkToken = networkToken;
        this.threeDSecure = threeDSecure;
        this.usBankAccount = usBankAccount;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Card card;

        private Cvc cvc;

        private Map<String, Object> extraParams;

        private NetworkToken networkToken;

        private ThreeDSecure threeDSecure;

        private UsBankAccount usBankAccount;

        /** Finalize and obtain parameter instance from this builder. */
        public OutboundRouteUpdateParams.RequestHandling.Injections build() {
          return new OutboundRouteUpdateParams.RequestHandling.Injections(
              this.card,
              this.cvc,
              this.extraParams,
              this.networkToken,
              this.threeDSecure,
              this.usBankAccount);
        }

        /** Card injections. */
        public Builder setCard(OutboundRouteUpdateParams.RequestHandling.Injections.Card card) {
          this.card = card;
          return this;
        }

        /** CVC token injections. */
        public Builder setCvc(OutboundRouteUpdateParams.RequestHandling.Injections.Cvc cvc) {
          this.cvc = cvc;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link OutboundRouteUpdateParams.RequestHandling.Injections#extraParams} for the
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
         * map. See {@link OutboundRouteUpdateParams.RequestHandling.Injections#extraParams} for the
         * field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** Network token injections. */
        public Builder setNetworkToken(
            OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken networkToken) {
          this.networkToken = networkToken;
          return this;
        }

        /** Token injections for 3D Secure. */
        public Builder setThreeDSecure(
            OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure threeDSecure) {
          this.threeDSecure = threeDSecure;
          return this;
        }

        /** US bank account injections. */
        public Builder setUsBankAccount(
            OutboundRouteUpdateParams.RequestHandling.Injections.UsBankAccount usBankAccount) {
          this.usBankAccount = usBankAccount;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Card {
        /** The card's CVC. */
        @SerializedName("cvc")
        Cvc cvc;

        /** The card's zero-padded expiration month. */
        @SerializedName("expiry_month")
        ExpiryMonth expiryMonth;

        /** The card's zero-padded expiration year. */
        @SerializedName("expiry_year")
        ExpiryYear expiryYear;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** The card number. */
        @SerializedName("number")
        Numbers number;

        /**
         * Stripe-managed network token injections. These take precedence over card injections at
         * the same location. Stripe falls back to card details when it skips token injections.
         */
        @SerializedName("stripe_managed_network_token")
        StripeManagedNetworkToken stripeManagedNetworkToken;

        private Card(
            Cvc cvc,
            ExpiryMonth expiryMonth,
            ExpiryYear expiryYear,
            Map<String, Object> extraParams,
            Numbers number,
            StripeManagedNetworkToken stripeManagedNetworkToken) {
          this.cvc = cvc;
          this.expiryMonth = expiryMonth;
          this.expiryYear = expiryYear;
          this.extraParams = extraParams;
          this.number = number;
          this.stripeManagedNetworkToken = stripeManagedNetworkToken;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Cvc cvc;

          private ExpiryMonth expiryMonth;

          private ExpiryYear expiryYear;

          private Map<String, Object> extraParams;

          private Numbers number;

          private StripeManagedNetworkToken stripeManagedNetworkToken;

          /** Finalize and obtain parameter instance from this builder. */
          public OutboundRouteUpdateParams.RequestHandling.Injections.Card build() {
            return new OutboundRouteUpdateParams.RequestHandling.Injections.Card(
                this.cvc,
                this.expiryMonth,
                this.expiryYear,
                this.extraParams,
                this.number,
                this.stripeManagedNetworkToken);
          }

          /** The card's CVC. */
          public Builder setCvc(OutboundRouteUpdateParams.RequestHandling.Injections.Card.Cvc cvc) {
            this.cvc = cvc;
            return this;
          }

          /** The card's zero-padded expiration month. */
          public Builder setExpiryMonth(
              OutboundRouteUpdateParams.RequestHandling.Injections.Card.ExpiryMonth expiryMonth) {
            this.expiryMonth = expiryMonth;
            return this;
          }

          /** The card's zero-padded expiration year. */
          public Builder setExpiryYear(
              OutboundRouteUpdateParams.RequestHandling.Injections.Card.ExpiryYear expiryYear) {
            this.expiryYear = expiryYear;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link OutboundRouteUpdateParams.RequestHandling.Injections.Card#extraParams}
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
           * map. See {@link OutboundRouteUpdateParams.RequestHandling.Injections.Card#extraParams}
           * for the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** The card number. */
          public Builder setNumber(
              OutboundRouteUpdateParams.RequestHandling.Injections.Card.Numbers number) {
            this.number = number;
            return this;
          }

          /**
           * Stripe-managed network token injections. These take precedence over card injections at
           * the same location. Stripe falls back to card details when it skips token injections.
           */
          public Builder setStripeManagedNetworkToken(
              OutboundRouteUpdateParams.RequestHandling.Injections.Card.StripeManagedNetworkToken
                  stripeManagedNetworkToken) {
            this.stripeManagedNetworkToken = stripeManagedNetworkToken;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Cvc {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> Where to inject the value in the request body. */
          @SerializedName("location")
          Object location;

          private Cvc(Map<String, Object> extraParams, Object location) {
            this.extraParams = extraParams;
            this.location = location;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Object location;

            /** Finalize and obtain parameter instance from this builder. */
            public OutboundRouteUpdateParams.RequestHandling.Injections.Card.Cvc build() {
              return new OutboundRouteUpdateParams.RequestHandling.Injections.Card.Cvc(
                  this.extraParams, this.location);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.Card.Cvc#extraParams} for the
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.Card.Cvc#extraParams} for the
             * field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(String location) {
              this.location = location;
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(EmptyParam location) {
              this.location = location;
              return this;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class ExpiryMonth {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> Where to inject the value in the request body. */
          @SerializedName("location")
          Object location;

          private ExpiryMonth(Map<String, Object> extraParams, Object location) {
            this.extraParams = extraParams;
            this.location = location;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Object location;

            /** Finalize and obtain parameter instance from this builder. */
            public OutboundRouteUpdateParams.RequestHandling.Injections.Card.ExpiryMonth build() {
              return new OutboundRouteUpdateParams.RequestHandling.Injections.Card.ExpiryMonth(
                  this.extraParams, this.location);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.Card.ExpiryMonth#extraParams}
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
             * OutboundRouteUpdateParams.RequestHandling.Injections.Card.ExpiryMonth#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(String location) {
              this.location = location;
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(EmptyParam location) {
              this.location = location;
              return this;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class ExpiryYear {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> Where to inject the value in the request body. */
          @SerializedName("location")
          Object location;

          private ExpiryYear(Map<String, Object> extraParams, Object location) {
            this.extraParams = extraParams;
            this.location = location;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Object location;

            /** Finalize and obtain parameter instance from this builder. */
            public OutboundRouteUpdateParams.RequestHandling.Injections.Card.ExpiryYear build() {
              return new OutboundRouteUpdateParams.RequestHandling.Injections.Card.ExpiryYear(
                  this.extraParams, this.location);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.Card.ExpiryYear#extraParams} for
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.Card.ExpiryYear#extraParams} for
             * the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(String location) {
              this.location = location;
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(EmptyParam location) {
              this.location = location;
              return this;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Numbers {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> Where to inject the value in the request body. */
          @SerializedName("location")
          Object location;

          private Numbers(Map<String, Object> extraParams, Object location) {
            this.extraParams = extraParams;
            this.location = location;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Object location;

            /** Finalize and obtain parameter instance from this builder. */
            public OutboundRouteUpdateParams.RequestHandling.Injections.Card.Numbers build() {
              return new OutboundRouteUpdateParams.RequestHandling.Injections.Card.Numbers(
                  this.extraParams, this.location);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.Card.Numbers#extraParams} for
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.Card.Numbers#extraParams} for
             * the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(String location) {
              this.location = location;
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(EmptyParam location) {
              this.location = location;
              return this;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class StripeManagedNetworkToken {
          /** Network token cryptogram injections. */
          @SerializedName("cryptogram")
          Cryptogram cryptogram;

          /** The electronic commerce indicator. */
          @SerializedName("electronic_commerce_indicator")
          ElectronicCommerceIndicator electronicCommerceIndicator;

          /** The network token's zero-padded expiration month. */
          @SerializedName("expiry_month")
          ExpiryMonth expiryMonth;

          /** The network token's zero-padded expiration year. */
          @SerializedName("expiry_year")
          ExpiryYear expiryYear;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** The network token number. */
          @SerializedName("number")
          Numbers number;

          /** Whether to require a valid cryptogram. Defaults to {@code TRUE}. */
          @SerializedName("require_cryptogram")
          RequireCryptogram requireCryptogram;

          private StripeManagedNetworkToken(
              Cryptogram cryptogram,
              ElectronicCommerceIndicator electronicCommerceIndicator,
              ExpiryMonth expiryMonth,
              ExpiryYear expiryYear,
              Map<String, Object> extraParams,
              Numbers number,
              RequireCryptogram requireCryptogram) {
            this.cryptogram = cryptogram;
            this.electronicCommerceIndicator = electronicCommerceIndicator;
            this.expiryMonth = expiryMonth;
            this.expiryYear = expiryYear;
            this.extraParams = extraParams;
            this.number = number;
            this.requireCryptogram = requireCryptogram;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Cryptogram cryptogram;

            private ElectronicCommerceIndicator electronicCommerceIndicator;

            private ExpiryMonth expiryMonth;

            private ExpiryYear expiryYear;

            private Map<String, Object> extraParams;

            private Numbers number;

            private RequireCryptogram requireCryptogram;

            /** Finalize and obtain parameter instance from this builder. */
            public OutboundRouteUpdateParams.RequestHandling.Injections.Card
                    .StripeManagedNetworkToken
                build() {
              return new OutboundRouteUpdateParams.RequestHandling.Injections.Card
                  .StripeManagedNetworkToken(
                  this.cryptogram,
                  this.electronicCommerceIndicator,
                  this.expiryMonth,
                  this.expiryYear,
                  this.extraParams,
                  this.number,
                  this.requireCryptogram);
            }

            /** Network token cryptogram injections. */
            public Builder setCryptogram(
                OutboundRouteUpdateParams.RequestHandling.Injections.Card.StripeManagedNetworkToken
                        .Cryptogram
                    cryptogram) {
              this.cryptogram = cryptogram;
              return this;
            }

            /** The electronic commerce indicator. */
            public Builder setElectronicCommerceIndicator(
                OutboundRouteUpdateParams.RequestHandling.Injections.Card.StripeManagedNetworkToken
                        .ElectronicCommerceIndicator
                    electronicCommerceIndicator) {
              this.electronicCommerceIndicator = electronicCommerceIndicator;
              return this;
            }

            /** The network token's zero-padded expiration month. */
            public Builder setExpiryMonth(
                OutboundRouteUpdateParams.RequestHandling.Injections.Card.StripeManagedNetworkToken
                        .ExpiryMonth
                    expiryMonth) {
              this.expiryMonth = expiryMonth;
              return this;
            }

            /** The network token's zero-padded expiration year. */
            public Builder setExpiryYear(
                OutboundRouteUpdateParams.RequestHandling.Injections.Card.StripeManagedNetworkToken
                        .ExpiryYear
                    expiryYear) {
              this.expiryYear = expiryYear;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.Card.StripeManagedNetworkToken#extraParams}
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
             * OutboundRouteUpdateParams.RequestHandling.Injections.Card.StripeManagedNetworkToken#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** The network token number. */
            public Builder setNumber(
                OutboundRouteUpdateParams.RequestHandling.Injections.Card.StripeManagedNetworkToken
                        .Numbers
                    number) {
              this.number = number;
              return this;
            }

            /** Whether to require a valid cryptogram. Defaults to {@code TRUE}. */
            public Builder setRequireCryptogram(
                OutboundRouteUpdateParams.RequestHandling.Injections.Card.StripeManagedNetworkToken
                        .RequireCryptogram
                    requireCryptogram) {
              this.requireCryptogram = requireCryptogram;
              return this;
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class Cryptogram {
            /** The network token's dynamic CVC. */
            @SerializedName("dynamic_cvc")
            DynamicCvc dynamicCvc;

            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /** The full-length network token cryptogram. */
            @SerializedName("token_cryptogram")
            TokenCryptogram tokenCryptogram;

            private Cryptogram(
                DynamicCvc dynamicCvc,
                Map<String, Object> extraParams,
                TokenCryptogram tokenCryptogram) {
              this.dynamicCvc = dynamicCvc;
              this.extraParams = extraParams;
              this.tokenCryptogram = tokenCryptogram;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private DynamicCvc dynamicCvc;

              private Map<String, Object> extraParams;

              private TokenCryptogram tokenCryptogram;

              /** Finalize and obtain parameter instance from this builder. */
              public OutboundRouteUpdateParams.RequestHandling.Injections.Card
                      .StripeManagedNetworkToken.Cryptogram
                  build() {
                return new OutboundRouteUpdateParams.RequestHandling.Injections.Card
                    .StripeManagedNetworkToken.Cryptogram(
                    this.dynamicCvc, this.extraParams, this.tokenCryptogram);
              }

              /** The network token's dynamic CVC. */
              public Builder setDynamicCvc(
                  OutboundRouteUpdateParams.RequestHandling.Injections.Card
                          .StripeManagedNetworkToken.Cryptogram.DynamicCvc
                      dynamicCvc) {
                this.dynamicCvc = dynamicCvc;
                return this;
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * OutboundRouteUpdateParams.RequestHandling.Injections.Card.StripeManagedNetworkToken.Cryptogram#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * OutboundRouteUpdateParams.RequestHandling.Injections.Card.StripeManagedNetworkToken.Cryptogram#extraParams}
               * for the field documentation.
               */
              public Builder putAllExtraParam(Map<String, Object> map) {
                if (this.extraParams == null) {
                  this.extraParams = new HashMap<>();
                }
                this.extraParams.putAll(map);
                return this;
              }

              /** The full-length network token cryptogram. */
              public Builder setTokenCryptogram(
                  OutboundRouteUpdateParams.RequestHandling.Injections.Card
                          .StripeManagedNetworkToken.Cryptogram.TokenCryptogram
                      tokenCryptogram) {
                this.tokenCryptogram = tokenCryptogram;
                return this;
              }
            }

            @Getter
            @EqualsAndHashCode(callSuper = false)
            public static class DynamicCvc {
              /**
               * Map of extra parameters for custom features not available in this client library.
               * The content in this map is not serialized under this field's
               * {@code @SerializedName} value. Instead, each key/value pair is serialized as if the
               * key is a root-level field (serialized) name in this param object. Effectively, this
               * map is flattened to its parent instance.
               */
              @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
              Map<String, Object> extraParams;

              /** <strong>Required.</strong> Where to inject the value in the request body. */
              @SerializedName("location")
              Object location;

              private DynamicCvc(Map<String, Object> extraParams, Object location) {
                this.extraParams = extraParams;
                this.location = location;
              }

              public static Builder builder() {
                return new Builder();
              }

              public static class Builder {
                private Map<String, Object> extraParams;

                private Object location;

                /** Finalize and obtain parameter instance from this builder. */
                public OutboundRouteUpdateParams.RequestHandling.Injections.Card
                        .StripeManagedNetworkToken.Cryptogram.DynamicCvc
                    build() {
                  return new OutboundRouteUpdateParams.RequestHandling.Injections.Card
                      .StripeManagedNetworkToken.Cryptogram.DynamicCvc(
                      this.extraParams, this.location);
                }

                /**
                 * Add a key/value pair to `extraParams` map. A map is initialized for the first
                 * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                 * original map. See {@link
                 * OutboundRouteUpdateParams.RequestHandling.Injections.Card.StripeManagedNetworkToken.Cryptogram.DynamicCvc#extraParams}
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
                 * Add all map key/value pairs to `extraParams` map. A map is initialized for the
                 * first `put/putAll` call, and subsequent calls add additional key/value pairs to
                 * the original map. See {@link
                 * OutboundRouteUpdateParams.RequestHandling.Injections.Card.StripeManagedNetworkToken.Cryptogram.DynamicCvc#extraParams}
                 * for the field documentation.
                 */
                public Builder putAllExtraParam(Map<String, Object> map) {
                  if (this.extraParams == null) {
                    this.extraParams = new HashMap<>();
                  }
                  this.extraParams.putAll(map);
                  return this;
                }

                /** <strong>Required.</strong> Where to inject the value in the request body. */
                public Builder setLocation(String location) {
                  this.location = location;
                  return this;
                }

                /** <strong>Required.</strong> Where to inject the value in the request body. */
                public Builder setLocation(EmptyParam location) {
                  this.location = location;
                  return this;
                }
              }
            }

            @Getter
            @EqualsAndHashCode(callSuper = false)
            public static class TokenCryptogram {
              /**
               * Map of extra parameters for custom features not available in this client library.
               * The content in this map is not serialized under this field's
               * {@code @SerializedName} value. Instead, each key/value pair is serialized as if the
               * key is a root-level field (serialized) name in this param object. Effectively, this
               * map is flattened to its parent instance.
               */
              @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
              Map<String, Object> extraParams;

              /** <strong>Required.</strong> Where to inject the value in the request body. */
              @SerializedName("location")
              Object location;

              private TokenCryptogram(Map<String, Object> extraParams, Object location) {
                this.extraParams = extraParams;
                this.location = location;
              }

              public static Builder builder() {
                return new Builder();
              }

              public static class Builder {
                private Map<String, Object> extraParams;

                private Object location;

                /** Finalize and obtain parameter instance from this builder. */
                public OutboundRouteUpdateParams.RequestHandling.Injections.Card
                        .StripeManagedNetworkToken.Cryptogram.TokenCryptogram
                    build() {
                  return new OutboundRouteUpdateParams.RequestHandling.Injections.Card
                      .StripeManagedNetworkToken.Cryptogram.TokenCryptogram(
                      this.extraParams, this.location);
                }

                /**
                 * Add a key/value pair to `extraParams` map. A map is initialized for the first
                 * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                 * original map. See {@link
                 * OutboundRouteUpdateParams.RequestHandling.Injections.Card.StripeManagedNetworkToken.Cryptogram.TokenCryptogram#extraParams}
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
                 * Add all map key/value pairs to `extraParams` map. A map is initialized for the
                 * first `put/putAll` call, and subsequent calls add additional key/value pairs to
                 * the original map. See {@link
                 * OutboundRouteUpdateParams.RequestHandling.Injections.Card.StripeManagedNetworkToken.Cryptogram.TokenCryptogram#extraParams}
                 * for the field documentation.
                 */
                public Builder putAllExtraParam(Map<String, Object> map) {
                  if (this.extraParams == null) {
                    this.extraParams = new HashMap<>();
                  }
                  this.extraParams.putAll(map);
                  return this;
                }

                /** <strong>Required.</strong> Where to inject the value in the request body. */
                public Builder setLocation(String location) {
                  this.location = location;
                  return this;
                }

                /** <strong>Required.</strong> Where to inject the value in the request body. */
                public Builder setLocation(EmptyParam location) {
                  this.location = location;
                  return this;
                }
              }
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class ElectronicCommerceIndicator {
            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            @SerializedName("location")
            Object location;

            private ElectronicCommerceIndicator(Map<String, Object> extraParams, Object location) {
              this.extraParams = extraParams;
              this.location = location;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private Map<String, Object> extraParams;

              private Object location;

              /** Finalize and obtain parameter instance from this builder. */
              public OutboundRouteUpdateParams.RequestHandling.Injections.Card
                      .StripeManagedNetworkToken.ElectronicCommerceIndicator
                  build() {
                return new OutboundRouteUpdateParams.RequestHandling.Injections.Card
                    .StripeManagedNetworkToken.ElectronicCommerceIndicator(
                    this.extraParams, this.location);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * OutboundRouteUpdateParams.RequestHandling.Injections.Card.StripeManagedNetworkToken.ElectronicCommerceIndicator#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * OutboundRouteUpdateParams.RequestHandling.Injections.Card.StripeManagedNetworkToken.ElectronicCommerceIndicator#extraParams}
               * for the field documentation.
               */
              public Builder putAllExtraParam(Map<String, Object> map) {
                if (this.extraParams == null) {
                  this.extraParams = new HashMap<>();
                }
                this.extraParams.putAll(map);
                return this;
              }

              /** <strong>Required.</strong> Where to inject the value in the request body. */
              public Builder setLocation(String location) {
                this.location = location;
                return this;
              }

              /** <strong>Required.</strong> Where to inject the value in the request body. */
              public Builder setLocation(EmptyParam location) {
                this.location = location;
                return this;
              }
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class ExpiryMonth {
            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            @SerializedName("location")
            Object location;

            private ExpiryMonth(Map<String, Object> extraParams, Object location) {
              this.extraParams = extraParams;
              this.location = location;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private Map<String, Object> extraParams;

              private Object location;

              /** Finalize and obtain parameter instance from this builder. */
              public OutboundRouteUpdateParams.RequestHandling.Injections.Card
                      .StripeManagedNetworkToken.ExpiryMonth
                  build() {
                return new OutboundRouteUpdateParams.RequestHandling.Injections.Card
                    .StripeManagedNetworkToken.ExpiryMonth(this.extraParams, this.location);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * OutboundRouteUpdateParams.RequestHandling.Injections.Card.StripeManagedNetworkToken.ExpiryMonth#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * OutboundRouteUpdateParams.RequestHandling.Injections.Card.StripeManagedNetworkToken.ExpiryMonth#extraParams}
               * for the field documentation.
               */
              public Builder putAllExtraParam(Map<String, Object> map) {
                if (this.extraParams == null) {
                  this.extraParams = new HashMap<>();
                }
                this.extraParams.putAll(map);
                return this;
              }

              /** <strong>Required.</strong> Where to inject the value in the request body. */
              public Builder setLocation(String location) {
                this.location = location;
                return this;
              }

              /** <strong>Required.</strong> Where to inject the value in the request body. */
              public Builder setLocation(EmptyParam location) {
                this.location = location;
                return this;
              }
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class ExpiryYear {
            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            @SerializedName("location")
            Object location;

            private ExpiryYear(Map<String, Object> extraParams, Object location) {
              this.extraParams = extraParams;
              this.location = location;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private Map<String, Object> extraParams;

              private Object location;

              /** Finalize and obtain parameter instance from this builder. */
              public OutboundRouteUpdateParams.RequestHandling.Injections.Card
                      .StripeManagedNetworkToken.ExpiryYear
                  build() {
                return new OutboundRouteUpdateParams.RequestHandling.Injections.Card
                    .StripeManagedNetworkToken.ExpiryYear(this.extraParams, this.location);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * OutboundRouteUpdateParams.RequestHandling.Injections.Card.StripeManagedNetworkToken.ExpiryYear#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * OutboundRouteUpdateParams.RequestHandling.Injections.Card.StripeManagedNetworkToken.ExpiryYear#extraParams}
               * for the field documentation.
               */
              public Builder putAllExtraParam(Map<String, Object> map) {
                if (this.extraParams == null) {
                  this.extraParams = new HashMap<>();
                }
                this.extraParams.putAll(map);
                return this;
              }

              /** <strong>Required.</strong> Where to inject the value in the request body. */
              public Builder setLocation(String location) {
                this.location = location;
                return this;
              }

              /** <strong>Required.</strong> Where to inject the value in the request body. */
              public Builder setLocation(EmptyParam location) {
                this.location = location;
                return this;
              }
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class Numbers {
            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            @SerializedName("location")
            Object location;

            private Numbers(Map<String, Object> extraParams, Object location) {
              this.extraParams = extraParams;
              this.location = location;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private Map<String, Object> extraParams;

              private Object location;

              /** Finalize and obtain parameter instance from this builder. */
              public OutboundRouteUpdateParams.RequestHandling.Injections.Card
                      .StripeManagedNetworkToken.Numbers
                  build() {
                return new OutboundRouteUpdateParams.RequestHandling.Injections.Card
                    .StripeManagedNetworkToken.Numbers(this.extraParams, this.location);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * OutboundRouteUpdateParams.RequestHandling.Injections.Card.StripeManagedNetworkToken.Numbers#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * OutboundRouteUpdateParams.RequestHandling.Injections.Card.StripeManagedNetworkToken.Numbers#extraParams}
               * for the field documentation.
               */
              public Builder putAllExtraParam(Map<String, Object> map) {
                if (this.extraParams == null) {
                  this.extraParams = new HashMap<>();
                }
                this.extraParams.putAll(map);
                return this;
              }

              /** <strong>Required.</strong> Where to inject the value in the request body. */
              public Builder setLocation(String location) {
                this.location = location;
                return this;
              }

              /** <strong>Required.</strong> Where to inject the value in the request body. */
              public Builder setLocation(EmptyParam location) {
                this.location = location;
                return this;
              }
            }
          }

          public enum RequireCryptogram implements ApiRequestParams.EnumParam {
            @SerializedName("FALSE")
            FALSE("FALSE"),

            @SerializedName("TRUE")
            TRUE("TRUE");

            @Getter(onMethod_ = {@Override})
            private final String value;

            RequireCryptogram(String value) {
              this.value = value;
            }
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Cvc {
        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** The CVC. */
        @SerializedName("value")
        Value value;

        private Cvc(Map<String, Object> extraParams, Value value) {
          this.extraParams = extraParams;
          this.value = value;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private Value value;

          /** Finalize and obtain parameter instance from this builder. */
          public OutboundRouteUpdateParams.RequestHandling.Injections.Cvc build() {
            return new OutboundRouteUpdateParams.RequestHandling.Injections.Cvc(
                this.extraParams, this.value);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link OutboundRouteUpdateParams.RequestHandling.Injections.Cvc#extraParams}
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
           * map. See {@link OutboundRouteUpdateParams.RequestHandling.Injections.Cvc#extraParams}
           * for the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** The CVC. */
          public Builder setValue(
              OutboundRouteUpdateParams.RequestHandling.Injections.Cvc.Value value) {
            this.value = value;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Value {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> Where to inject the value in the request body. */
          @SerializedName("location")
          Object location;

          private Value(Map<String, Object> extraParams, Object location) {
            this.extraParams = extraParams;
            this.location = location;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Object location;

            /** Finalize and obtain parameter instance from this builder. */
            public OutboundRouteUpdateParams.RequestHandling.Injections.Cvc.Value build() {
              return new OutboundRouteUpdateParams.RequestHandling.Injections.Cvc.Value(
                  this.extraParams, this.location);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.Cvc.Value#extraParams} for the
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.Cvc.Value#extraParams} for the
             * field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(String location) {
              this.location = location;
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(EmptyParam location) {
              this.location = location;
              return this;
            }
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class NetworkToken {
        /** Network token cryptogram injections. */
        @SerializedName("cryptogram")
        Cryptogram cryptogram;

        /** The electronic commerce indicator. */
        @SerializedName("electronic_commerce_indicator")
        ElectronicCommerceIndicator electronicCommerceIndicator;

        /** The network token's zero-padded expiration month. */
        @SerializedName("expiry_month")
        ExpiryMonth expiryMonth;

        /** The network token's zero-padded expiration year. */
        @SerializedName("expiry_year")
        ExpiryYear expiryYear;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** The network token number. */
        @SerializedName("number")
        Numbers number;

        /** Whether to require a valid cryptogram. Defaults to {@code TRUE}. */
        @SerializedName("require_cryptogram")
        RequireCryptogram requireCryptogram;

        private NetworkToken(
            Cryptogram cryptogram,
            ElectronicCommerceIndicator electronicCommerceIndicator,
            ExpiryMonth expiryMonth,
            ExpiryYear expiryYear,
            Map<String, Object> extraParams,
            Numbers number,
            RequireCryptogram requireCryptogram) {
          this.cryptogram = cryptogram;
          this.electronicCommerceIndicator = electronicCommerceIndicator;
          this.expiryMonth = expiryMonth;
          this.expiryYear = expiryYear;
          this.extraParams = extraParams;
          this.number = number;
          this.requireCryptogram = requireCryptogram;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Cryptogram cryptogram;

          private ElectronicCommerceIndicator electronicCommerceIndicator;

          private ExpiryMonth expiryMonth;

          private ExpiryYear expiryYear;

          private Map<String, Object> extraParams;

          private Numbers number;

          private RequireCryptogram requireCryptogram;

          /** Finalize and obtain parameter instance from this builder. */
          public OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken build() {
            return new OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken(
                this.cryptogram,
                this.electronicCommerceIndicator,
                this.expiryMonth,
                this.expiryYear,
                this.extraParams,
                this.number,
                this.requireCryptogram);
          }

          /** Network token cryptogram injections. */
          public Builder setCryptogram(
              OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.Cryptogram
                  cryptogram) {
            this.cryptogram = cryptogram;
            return this;
          }

          /** The electronic commerce indicator. */
          public Builder setElectronicCommerceIndicator(
              OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken
                      .ElectronicCommerceIndicator
                  electronicCommerceIndicator) {
            this.electronicCommerceIndicator = electronicCommerceIndicator;
            return this;
          }

          /** The network token's zero-padded expiration month. */
          public Builder setExpiryMonth(
              OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.ExpiryMonth
                  expiryMonth) {
            this.expiryMonth = expiryMonth;
            return this;
          }

          /** The network token's zero-padded expiration year. */
          public Builder setExpiryYear(
              OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.ExpiryYear
                  expiryYear) {
            this.expiryYear = expiryYear;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken#extraParams} for the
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
           * OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken#extraParams} for the
           * field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** The network token number. */
          public Builder setNumber(
              OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.Numbers number) {
            this.number = number;
            return this;
          }

          /** Whether to require a valid cryptogram. Defaults to {@code TRUE}. */
          public Builder setRequireCryptogram(
              OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.RequireCryptogram
                  requireCryptogram) {
            this.requireCryptogram = requireCryptogram;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Cryptogram {
          /** The network token's dynamic CVC. */
          @SerializedName("dynamic_cvc")
          DynamicCvc dynamicCvc;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** The full-length network token cryptogram. */
          @SerializedName("token_cryptogram")
          TokenCryptogram tokenCryptogram;

          private Cryptogram(
              DynamicCvc dynamicCvc,
              Map<String, Object> extraParams,
              TokenCryptogram tokenCryptogram) {
            this.dynamicCvc = dynamicCvc;
            this.extraParams = extraParams;
            this.tokenCryptogram = tokenCryptogram;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private DynamicCvc dynamicCvc;

            private Map<String, Object> extraParams;

            private TokenCryptogram tokenCryptogram;

            /** Finalize and obtain parameter instance from this builder. */
            public OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.Cryptogram
                build() {
              return new OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken
                  .Cryptogram(this.dynamicCvc, this.extraParams, this.tokenCryptogram);
            }

            /** The network token's dynamic CVC. */
            public Builder setDynamicCvc(
                OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.Cryptogram
                        .DynamicCvc
                    dynamicCvc) {
              this.dynamicCvc = dynamicCvc;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.Cryptogram#extraParams}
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
             * OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.Cryptogram#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** The full-length network token cryptogram. */
            public Builder setTokenCryptogram(
                OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.Cryptogram
                        .TokenCryptogram
                    tokenCryptogram) {
              this.tokenCryptogram = tokenCryptogram;
              return this;
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class DynamicCvc {
            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            @SerializedName("location")
            Object location;

            private DynamicCvc(Map<String, Object> extraParams, Object location) {
              this.extraParams = extraParams;
              this.location = location;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private Map<String, Object> extraParams;

              private Object location;

              /** Finalize and obtain parameter instance from this builder. */
              public OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.Cryptogram
                      .DynamicCvc
                  build() {
                return new OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken
                    .Cryptogram.DynamicCvc(this.extraParams, this.location);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.Cryptogram.DynamicCvc#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.Cryptogram.DynamicCvc#extraParams}
               * for the field documentation.
               */
              public Builder putAllExtraParam(Map<String, Object> map) {
                if (this.extraParams == null) {
                  this.extraParams = new HashMap<>();
                }
                this.extraParams.putAll(map);
                return this;
              }

              /** <strong>Required.</strong> Where to inject the value in the request body. */
              public Builder setLocation(String location) {
                this.location = location;
                return this;
              }

              /** <strong>Required.</strong> Where to inject the value in the request body. */
              public Builder setLocation(EmptyParam location) {
                this.location = location;
                return this;
              }
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class TokenCryptogram {
            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            @SerializedName("location")
            Object location;

            private TokenCryptogram(Map<String, Object> extraParams, Object location) {
              this.extraParams = extraParams;
              this.location = location;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private Map<String, Object> extraParams;

              private Object location;

              /** Finalize and obtain parameter instance from this builder. */
              public OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.Cryptogram
                      .TokenCryptogram
                  build() {
                return new OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken
                    .Cryptogram.TokenCryptogram(this.extraParams, this.location);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.Cryptogram.TokenCryptogram#extraParams}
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.Cryptogram.TokenCryptogram#extraParams}
               * for the field documentation.
               */
              public Builder putAllExtraParam(Map<String, Object> map) {
                if (this.extraParams == null) {
                  this.extraParams = new HashMap<>();
                }
                this.extraParams.putAll(map);
                return this;
              }

              /** <strong>Required.</strong> Where to inject the value in the request body. */
              public Builder setLocation(String location) {
                this.location = location;
                return this;
              }

              /** <strong>Required.</strong> Where to inject the value in the request body. */
              public Builder setLocation(EmptyParam location) {
                this.location = location;
                return this;
              }
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class ElectronicCommerceIndicator {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> Where to inject the value in the request body. */
          @SerializedName("location")
          Object location;

          private ElectronicCommerceIndicator(Map<String, Object> extraParams, Object location) {
            this.extraParams = extraParams;
            this.location = location;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Object location;

            /** Finalize and obtain parameter instance from this builder. */
            public OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken
                    .ElectronicCommerceIndicator
                build() {
              return new OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken
                  .ElectronicCommerceIndicator(this.extraParams, this.location);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.ElectronicCommerceIndicator#extraParams}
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
             * OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.ElectronicCommerceIndicator#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(String location) {
              this.location = location;
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(EmptyParam location) {
              this.location = location;
              return this;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class ExpiryMonth {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> Where to inject the value in the request body. */
          @SerializedName("location")
          Object location;

          private ExpiryMonth(Map<String, Object> extraParams, Object location) {
            this.extraParams = extraParams;
            this.location = location;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Object location;

            /** Finalize and obtain parameter instance from this builder. */
            public OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.ExpiryMonth
                build() {
              return new OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken
                  .ExpiryMonth(this.extraParams, this.location);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.ExpiryMonth#extraParams}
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
             * OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.ExpiryMonth#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(String location) {
              this.location = location;
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(EmptyParam location) {
              this.location = location;
              return this;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class ExpiryYear {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> Where to inject the value in the request body. */
          @SerializedName("location")
          Object location;

          private ExpiryYear(Map<String, Object> extraParams, Object location) {
            this.extraParams = extraParams;
            this.location = location;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Object location;

            /** Finalize and obtain parameter instance from this builder. */
            public OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.ExpiryYear
                build() {
              return new OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken
                  .ExpiryYear(this.extraParams, this.location);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.ExpiryYear#extraParams}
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
             * OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.ExpiryYear#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(String location) {
              this.location = location;
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(EmptyParam location) {
              this.location = location;
              return this;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Numbers {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> Where to inject the value in the request body. */
          @SerializedName("location")
          Object location;

          private Numbers(Map<String, Object> extraParams, Object location) {
            this.extraParams = extraParams;
            this.location = location;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Object location;

            /** Finalize and obtain parameter instance from this builder. */
            public OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.Numbers
                build() {
              return new OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.Numbers(
                  this.extraParams, this.location);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.Numbers#extraParams}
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
             * OutboundRouteUpdateParams.RequestHandling.Injections.NetworkToken.Numbers#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(String location) {
              this.location = location;
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(EmptyParam location) {
              this.location = location;
              return this;
            }
          }
        }

        public enum RequireCryptogram implements ApiRequestParams.EnumParam {
          @SerializedName("FALSE")
          FALSE("FALSE"),

          @SerializedName("TRUE")
          TRUE("TRUE");

          @Getter(onMethod_ = {@Override})
          private final String value;

          RequireCryptogram(String value) {
            this.value = value;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class ThreeDSecure {
        /** The authentication response. */
        @SerializedName("authentication_response")
        AuthenticationResponse authenticationResponse;

        /** The cryptogram. */
        @SerializedName("cryptogram")
        Cryptogram cryptogram;

        /** The cryptogram algorithm. */
        @SerializedName("cryptogram_algorithm")
        CryptogramAlgorithm cryptogramAlgorithm;

        /** The directory response. */
        @SerializedName("directory_response")
        DirectoryResponse directoryResponse;

        /** The directory server's transaction identifier. */
        @SerializedName("ds_transaction_id")
        DsTransactionId dsTransactionId;

        /** The electronic commerce indicator. */
        @SerializedName("electronic_commerce_indicator")
        ElectronicCommerceIndicator electronicCommerceIndicator;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** The protocol version. */
        @SerializedName("protocol_version")
        ProtocolVersion protocolVersion;

        private ThreeDSecure(
            AuthenticationResponse authenticationResponse,
            Cryptogram cryptogram,
            CryptogramAlgorithm cryptogramAlgorithm,
            DirectoryResponse directoryResponse,
            DsTransactionId dsTransactionId,
            ElectronicCommerceIndicator electronicCommerceIndicator,
            Map<String, Object> extraParams,
            ProtocolVersion protocolVersion) {
          this.authenticationResponse = authenticationResponse;
          this.cryptogram = cryptogram;
          this.cryptogramAlgorithm = cryptogramAlgorithm;
          this.directoryResponse = directoryResponse;
          this.dsTransactionId = dsTransactionId;
          this.electronicCommerceIndicator = electronicCommerceIndicator;
          this.extraParams = extraParams;
          this.protocolVersion = protocolVersion;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private AuthenticationResponse authenticationResponse;

          private Cryptogram cryptogram;

          private CryptogramAlgorithm cryptogramAlgorithm;

          private DirectoryResponse directoryResponse;

          private DsTransactionId dsTransactionId;

          private ElectronicCommerceIndicator electronicCommerceIndicator;

          private Map<String, Object> extraParams;

          private ProtocolVersion protocolVersion;

          /** Finalize and obtain parameter instance from this builder. */
          public OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure build() {
            return new OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure(
                this.authenticationResponse,
                this.cryptogram,
                this.cryptogramAlgorithm,
                this.directoryResponse,
                this.dsTransactionId,
                this.electronicCommerceIndicator,
                this.extraParams,
                this.protocolVersion);
          }

          /** The authentication response. */
          public Builder setAuthenticationResponse(
              OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure
                      .AuthenticationResponse
                  authenticationResponse) {
            this.authenticationResponse = authenticationResponse;
            return this;
          }

          /** The cryptogram. */
          public Builder setCryptogram(
              OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure.Cryptogram
                  cryptogram) {
            this.cryptogram = cryptogram;
            return this;
          }

          /** The cryptogram algorithm. */
          public Builder setCryptogramAlgorithm(
              OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure.CryptogramAlgorithm
                  cryptogramAlgorithm) {
            this.cryptogramAlgorithm = cryptogramAlgorithm;
            return this;
          }

          /** The directory response. */
          public Builder setDirectoryResponse(
              OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure.DirectoryResponse
                  directoryResponse) {
            this.directoryResponse = directoryResponse;
            return this;
          }

          /** The directory server's transaction identifier. */
          public Builder setDsTransactionId(
              OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure.DsTransactionId
                  dsTransactionId) {
            this.dsTransactionId = dsTransactionId;
            return this;
          }

          /** The electronic commerce indicator. */
          public Builder setElectronicCommerceIndicator(
              OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure
                      .ElectronicCommerceIndicator
                  electronicCommerceIndicator) {
            this.electronicCommerceIndicator = electronicCommerceIndicator;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure#extraParams} for the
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
           * OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure#extraParams} for the
           * field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** The protocol version. */
          public Builder setProtocolVersion(
              OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure.ProtocolVersion
                  protocolVersion) {
            this.protocolVersion = protocolVersion;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class AuthenticationResponse {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> Where to inject the value in the request body. */
          @SerializedName("location")
          Object location;

          private AuthenticationResponse(Map<String, Object> extraParams, Object location) {
            this.extraParams = extraParams;
            this.location = location;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Object location;

            /** Finalize and obtain parameter instance from this builder. */
            public OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure
                    .AuthenticationResponse
                build() {
              return new OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure
                  .AuthenticationResponse(this.extraParams, this.location);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure.AuthenticationResponse#extraParams}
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
             * OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure.AuthenticationResponse#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(String location) {
              this.location = location;
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(EmptyParam location) {
              this.location = location;
              return this;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Cryptogram {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> Where to inject the value in the request body. */
          @SerializedName("location")
          Object location;

          private Cryptogram(Map<String, Object> extraParams, Object location) {
            this.extraParams = extraParams;
            this.location = location;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Object location;

            /** Finalize and obtain parameter instance from this builder. */
            public OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure.Cryptogram
                build() {
              return new OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure
                  .Cryptogram(this.extraParams, this.location);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure.Cryptogram#extraParams}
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
             * OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure.Cryptogram#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(String location) {
              this.location = location;
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(EmptyParam location) {
              this.location = location;
              return this;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class CryptogramAlgorithm {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> Where to inject the value in the request body. */
          @SerializedName("location")
          Object location;

          private CryptogramAlgorithm(Map<String, Object> extraParams, Object location) {
            this.extraParams = extraParams;
            this.location = location;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Object location;

            /** Finalize and obtain parameter instance from this builder. */
            public OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure
                    .CryptogramAlgorithm
                build() {
              return new OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure
                  .CryptogramAlgorithm(this.extraParams, this.location);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure.CryptogramAlgorithm#extraParams}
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
             * OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure.CryptogramAlgorithm#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(String location) {
              this.location = location;
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(EmptyParam location) {
              this.location = location;
              return this;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class DirectoryResponse {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> Where to inject the value in the request body. */
          @SerializedName("location")
          Object location;

          private DirectoryResponse(Map<String, Object> extraParams, Object location) {
            this.extraParams = extraParams;
            this.location = location;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Object location;

            /** Finalize and obtain parameter instance from this builder. */
            public OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure
                    .DirectoryResponse
                build() {
              return new OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure
                  .DirectoryResponse(this.extraParams, this.location);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure.DirectoryResponse#extraParams}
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
             * OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure.DirectoryResponse#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(String location) {
              this.location = location;
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(EmptyParam location) {
              this.location = location;
              return this;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class DsTransactionId {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> Where to inject the value in the request body. */
          @SerializedName("location")
          Object location;

          private DsTransactionId(Map<String, Object> extraParams, Object location) {
            this.extraParams = extraParams;
            this.location = location;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Object location;

            /** Finalize and obtain parameter instance from this builder. */
            public OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure.DsTransactionId
                build() {
              return new OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure
                  .DsTransactionId(this.extraParams, this.location);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure.DsTransactionId#extraParams}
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
             * OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure.DsTransactionId#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(String location) {
              this.location = location;
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(EmptyParam location) {
              this.location = location;
              return this;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class ElectronicCommerceIndicator {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> Where to inject the value in the request body. */
          @SerializedName("location")
          Object location;

          private ElectronicCommerceIndicator(Map<String, Object> extraParams, Object location) {
            this.extraParams = extraParams;
            this.location = location;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Object location;

            /** Finalize and obtain parameter instance from this builder. */
            public OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure
                    .ElectronicCommerceIndicator
                build() {
              return new OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure
                  .ElectronicCommerceIndicator(this.extraParams, this.location);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure.ElectronicCommerceIndicator#extraParams}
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
             * OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure.ElectronicCommerceIndicator#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(String location) {
              this.location = location;
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(EmptyParam location) {
              this.location = location;
              return this;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class ProtocolVersion {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> Where to inject the value in the request body. */
          @SerializedName("location")
          Object location;

          private ProtocolVersion(Map<String, Object> extraParams, Object location) {
            this.extraParams = extraParams;
            this.location = location;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Object location;

            /** Finalize and obtain parameter instance from this builder. */
            public OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure.ProtocolVersion
                build() {
              return new OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure
                  .ProtocolVersion(this.extraParams, this.location);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure.ProtocolVersion#extraParams}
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
             * OutboundRouteUpdateParams.RequestHandling.Injections.ThreeDSecure.ProtocolVersion#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(String location) {
              this.location = location;
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(EmptyParam location) {
              this.location = location;
              return this;
            }
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class UsBankAccount {
        /** The bank account number. */
        @SerializedName("account_number")
        AccountNumber accountNumber;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** The bank routing number. */
        @SerializedName("routing_number")
        RoutingNumber routingNumber;

        private UsBankAccount(
            AccountNumber accountNumber,
            Map<String, Object> extraParams,
            RoutingNumber routingNumber) {
          this.accountNumber = accountNumber;
          this.extraParams = extraParams;
          this.routingNumber = routingNumber;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private AccountNumber accountNumber;

          private Map<String, Object> extraParams;

          private RoutingNumber routingNumber;

          /** Finalize and obtain parameter instance from this builder. */
          public OutboundRouteUpdateParams.RequestHandling.Injections.UsBankAccount build() {
            return new OutboundRouteUpdateParams.RequestHandling.Injections.UsBankAccount(
                this.accountNumber, this.extraParams, this.routingNumber);
          }

          /** The bank account number. */
          public Builder setAccountNumber(
              OutboundRouteUpdateParams.RequestHandling.Injections.UsBankAccount.AccountNumber
                  accountNumber) {
            this.accountNumber = accountNumber;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * OutboundRouteUpdateParams.RequestHandling.Injections.UsBankAccount#extraParams} for the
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
           * OutboundRouteUpdateParams.RequestHandling.Injections.UsBankAccount#extraParams} for the
           * field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** The bank routing number. */
          public Builder setRoutingNumber(
              OutboundRouteUpdateParams.RequestHandling.Injections.UsBankAccount.RoutingNumber
                  routingNumber) {
            this.routingNumber = routingNumber;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class AccountNumber {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> Where to inject the value in the request body. */
          @SerializedName("location")
          Object location;

          private AccountNumber(Map<String, Object> extraParams, Object location) {
            this.extraParams = extraParams;
            this.location = location;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Object location;

            /** Finalize and obtain parameter instance from this builder. */
            public OutboundRouteUpdateParams.RequestHandling.Injections.UsBankAccount.AccountNumber
                build() {
              return new OutboundRouteUpdateParams.RequestHandling.Injections.UsBankAccount
                  .AccountNumber(this.extraParams, this.location);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.UsBankAccount.AccountNumber#extraParams}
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
             * OutboundRouteUpdateParams.RequestHandling.Injections.UsBankAccount.AccountNumber#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(String location) {
              this.location = location;
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(EmptyParam location) {
              this.location = location;
              return this;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class RoutingNumber {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> Where to inject the value in the request body. */
          @SerializedName("location")
          Object location;

          private RoutingNumber(Map<String, Object> extraParams, Object location) {
            this.extraParams = extraParams;
            this.location = location;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Object location;

            /** Finalize and obtain parameter instance from this builder. */
            public OutboundRouteUpdateParams.RequestHandling.Injections.UsBankAccount.RoutingNumber
                build() {
              return new OutboundRouteUpdateParams.RequestHandling.Injections.UsBankAccount
                  .RoutingNumber(this.extraParams, this.location);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundRouteUpdateParams.RequestHandling.Injections.UsBankAccount.RoutingNumber#extraParams}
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
             * OutboundRouteUpdateParams.RequestHandling.Injections.UsBankAccount.RoutingNumber#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(String location) {
              this.location = location;
              return this;
            }

            /** <strong>Required.</strong> Where to inject the value in the request body. */
            public Builder setLocation(EmptyParam location) {
              this.location = location;
              return this;
            }
          }
        }
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class ResponseHandling {
    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** Response body redactions. Omit or pass an empty list to return the response unchanged. */
    @SerializedName("redactions")
    List<OutboundRouteUpdateParams.ResponseHandling.Redaction> redactions;

    private ResponseHandling(
        Map<String, Object> extraParams,
        List<OutboundRouteUpdateParams.ResponseHandling.Redaction> redactions) {
      this.extraParams = extraParams;
      this.redactions = redactions;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Map<String, Object> extraParams;

      private List<OutboundRouteUpdateParams.ResponseHandling.Redaction> redactions;

      /** Finalize and obtain parameter instance from this builder. */
      public OutboundRouteUpdateParams.ResponseHandling build() {
        return new OutboundRouteUpdateParams.ResponseHandling(this.extraParams, this.redactions);
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * OutboundRouteUpdateParams.ResponseHandling#extraParams} for the field documentation.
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
       * See {@link OutboundRouteUpdateParams.ResponseHandling#extraParams} for the field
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
       * Add an element to `redactions` list. A list is initialized for the first `add/addAll` call,
       * and subsequent calls adds additional elements to the original list. See {@link
       * OutboundRouteUpdateParams.ResponseHandling#redactions} for the field documentation.
       */
      public Builder addRedaction(OutboundRouteUpdateParams.ResponseHandling.Redaction element) {
        if (this.redactions == null) {
          this.redactions = new ArrayList<>();
        }
        this.redactions.add(element);
        return this;
      }

      /**
       * Add all elements to `redactions` list. A list is initialized for the first `add/addAll`
       * call, and subsequent calls adds additional elements to the original list. See {@link
       * OutboundRouteUpdateParams.ResponseHandling#redactions} for the field documentation.
       */
      public Builder addAllRedaction(
          List<OutboundRouteUpdateParams.ResponseHandling.Redaction> elements) {
        if (this.redactions == null) {
          this.redactions = new ArrayList<>();
        }
        this.redactions.addAll(elements);
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Redaction {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** <strong>Required.</strong> Where to redact a value in the response body. */
      @SerializedName("location")
      Object location;

      private Redaction(Map<String, Object> extraParams, Object location) {
        this.extraParams = extraParams;
        this.location = location;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private Object location;

        /** Finalize and obtain parameter instance from this builder. */
        public OutboundRouteUpdateParams.ResponseHandling.Redaction build() {
          return new OutboundRouteUpdateParams.ResponseHandling.Redaction(
              this.extraParams, this.location);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link OutboundRouteUpdateParams.ResponseHandling.Redaction#extraParams} for the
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
         * map. See {@link OutboundRouteUpdateParams.ResponseHandling.Redaction#extraParams} for the
         * field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** <strong>Required.</strong> Where to redact a value in the response body. */
        public Builder setLocation(String location) {
          this.location = location;
          return this;
        }

        /** <strong>Required.</strong> Where to redact a value in the response body. */
        public Builder setLocation(EmptyParam location) {
          this.location = location;
          return this;
        }
      }
    }
  }

  public enum ContentType implements ApiRequestParams.EnumParam {
    @SerializedName("FORM_URLENCODED")
    FORM_URLENCODED("FORM_URLENCODED"),

    @SerializedName("JSON")
    JSON("JSON"),

    @SerializedName("XML")
    XML("XML");

    @Getter(onMethod_ = {@Override})
    private final String value;

    ContentType(String value) {
      this.value = value;
    }
  }
}
