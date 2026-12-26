// File generated from our OpenAPI spec
package com.stripe.model.v2.core.vault;

import com.google.gson.annotations.SerializedName;
import com.stripe.model.HasId;
import com.stripe.model.StripeObject;
import java.time.Instant;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * An OutboundRoute configures a destination for the <a
 * href="https://stripe.com/payments/outbound-proxy">outbound proxy</a>, including where Stripe
 * injects vaulted credentials and redacts response fields.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class OutboundRoute extends StripeObject implements HasId {
  /**
   * The request and response body format.
   *
   * <p>One of {@code FORM_URLENCODED}, {@code JSON}, or {@code XML}.
   */
  @SerializedName("content_type")
  String contentType;

  /** Created timestamp. */
  @SerializedName("created")
  Instant created;

  /** The destination hostname, without a scheme, port, path, or query string. */
  @SerializedName("host")
  String host;

  /** Unique identifier for the route. */
  @Getter(onMethod_ = {@Override})
  @SerializedName("id")
  String id;

  /**
   * Has the value {@code true} if the object exists in live mode or the value {@code false} if the
   * object exists in test mode.
   */
  @SerializedName("livemode")
  Boolean livemode;

  /** A name for the route. */
  @SerializedName("name")
  String name;

  /**
   * String representing the object's type. Objects of the same type share the same value of the
   * object field.
   *
   * <p>Equal to {@code v2.core.vault.outbound_route}.
   */
  @SerializedName("object")
  String object;

  /** The HTTP operation permitted by the route. */
  @SerializedName("operation")
  Operation operation;

  /** The Stripe-generated URL for making outbound requests through this route. */
  @SerializedName("proxy_url")
  String proxyUrl;

  /** Optional configuration to transform the route's requests. */
  @SerializedName("request_handling")
  RequestHandling requestHandling;

  /** Optional configuration to transform the destination's responses. */
  @SerializedName("response_handling")
  ResponseHandling responseHandling;

  /** The HTTP operation permitted by the route. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Operation extends StripeObject {
    /**
     * The HTTP method.
     *
     * <p>Equal to {@code POST}.
     */
    @SerializedName("type")
    String type;
  }

  /** Optional configuration to transform the route's requests. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class RequestHandling extends StripeObject {
    /** Injections for the request body. */
    @SerializedName("injections")
    Injections injections;

    /** Injections for the request body. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Injections extends StripeObject {
      /** Card injections. */
      @SerializedName("card")
      Card card;

      /** CVC token injections. */
      @SerializedName("cvc")
      Cvc cvc;

      /** Network token injections. */
      @SerializedName("network_token")
      NetworkToken networkToken;

      /** Token injections for 3D Secure. */
      @SerializedName("three_d_secure")
      ThreeDSecure threeDSecure;

      /** US bank account injections. */
      @SerializedName("us_bank_account")
      UsBankAccount usBankAccount;

      /** Card injections. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Card extends StripeObject {
        /** The card's CVC. */
        @SerializedName("cvc")
        Cvc cvc;

        /** The card's zero-padded expiration month. */
        @SerializedName("expiry_month")
        ExpiryMonth expiryMonth;

        /** The card's zero-padded expiration year. */
        @SerializedName("expiry_year")
        ExpiryYear expiryYear;

        /** The card number. */
        @SerializedName("number")
        Numbers number;

        /**
         * Stripe-managed network token injections. These take precedence over card injections at
         * the same location. Stripe falls back to card details when it skips token injections.
         */
        @SerializedName("stripe_managed_network_token")
        StripeManagedNetworkToken stripeManagedNetworkToken;

        /** The card's CVC. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Cvc extends StripeObject {
          /** Where to inject the value in the request body. */
          @SerializedName("location")
          String location;
        }

        /** The card's zero-padded expiration month. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class ExpiryMonth extends StripeObject {
          /** Where to inject the value in the request body. */
          @SerializedName("location")
          String location;
        }

        /** The card's zero-padded expiration year. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class ExpiryYear extends StripeObject {
          /** Where to inject the value in the request body. */
          @SerializedName("location")
          String location;
        }

        /** The card number. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Numbers extends StripeObject {
          /** Where to inject the value in the request body. */
          @SerializedName("location")
          String location;
        }

        /**
         * Stripe-managed network token injections. These take precedence over card injections at
         * the same location. Stripe falls back to card details when it skips token injections.
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class StripeManagedNetworkToken extends StripeObject {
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

          /** The network token number. */
          @SerializedName("number")
          Numbers number;

          /**
           * Whether to require a valid cryptogram. Defaults to {@code TRUE}.
           *
           * <p>One of {@code FALSE}, or {@code TRUE}.
           */
          @SerializedName("require_cryptogram")
          String requireCryptogram;

          /** Network token cryptogram injections. */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Cryptogram extends StripeObject {
            /** The network token's dynamic CVC. */
            @SerializedName("dynamic_cvc")
            DynamicCvc dynamicCvc;

            /** The full-length network token cryptogram. */
            @SerializedName("token_cryptogram")
            TokenCryptogram tokenCryptogram;

            /** The network token's dynamic CVC. */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class DynamicCvc extends StripeObject {
              /** Where to inject the value in the request body. */
              @SerializedName("location")
              String location;
            }

            /** The full-length network token cryptogram. */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = false)
            public static class TokenCryptogram extends StripeObject {
              /** Where to inject the value in the request body. */
              @SerializedName("location")
              String location;
            }
          }

          /** The electronic commerce indicator. */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class ElectronicCommerceIndicator extends StripeObject {
            /** Where to inject the value in the request body. */
            @SerializedName("location")
            String location;
          }

          /** The network token's zero-padded expiration month. */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class ExpiryMonth extends StripeObject {
            /** Where to inject the value in the request body. */
            @SerializedName("location")
            String location;
          }

          /** The network token's zero-padded expiration year. */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class ExpiryYear extends StripeObject {
            /** Where to inject the value in the request body. */
            @SerializedName("location")
            String location;
          }

          /** The network token number. */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Numbers extends StripeObject {
            /** Where to inject the value in the request body. */
            @SerializedName("location")
            String location;
          }
        }
      }

      /** CVC token injections. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Cvc extends StripeObject {
        /** The CVC. */
        @SerializedName("value")
        Value value;

        /** The CVC. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Value extends StripeObject {
          /** Where to inject the value in the request body. */
          @SerializedName("location")
          String location;
        }
      }

      /** Network token injections. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class NetworkToken extends StripeObject {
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

        /** The network token number. */
        @SerializedName("number")
        Numbers number;

        /**
         * Whether to require a valid cryptogram. Defaults to {@code TRUE}.
         *
         * <p>One of {@code FALSE}, or {@code TRUE}.
         */
        @SerializedName("require_cryptogram")
        String requireCryptogram;

        /** Network token cryptogram injections. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Cryptogram extends StripeObject {
          /** The network token's dynamic CVC. */
          @SerializedName("dynamic_cvc")
          DynamicCvc dynamicCvc;

          /** The full-length network token cryptogram. */
          @SerializedName("token_cryptogram")
          TokenCryptogram tokenCryptogram;

          /** The network token's dynamic CVC. */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class DynamicCvc extends StripeObject {
            /** Where to inject the value in the request body. */
            @SerializedName("location")
            String location;
          }

          /** The full-length network token cryptogram. */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class TokenCryptogram extends StripeObject {
            /** Where to inject the value in the request body. */
            @SerializedName("location")
            String location;
          }
        }

        /** The electronic commerce indicator. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class ElectronicCommerceIndicator extends StripeObject {
          /** Where to inject the value in the request body. */
          @SerializedName("location")
          String location;
        }

        /** The network token's zero-padded expiration month. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class ExpiryMonth extends StripeObject {
          /** Where to inject the value in the request body. */
          @SerializedName("location")
          String location;
        }

        /** The network token's zero-padded expiration year. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class ExpiryYear extends StripeObject {
          /** Where to inject the value in the request body. */
          @SerializedName("location")
          String location;
        }

        /** The network token number. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Numbers extends StripeObject {
          /** Where to inject the value in the request body. */
          @SerializedName("location")
          String location;
        }
      }

      /** Token injections for 3D Secure. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class ThreeDSecure extends StripeObject {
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

        /** The protocol version. */
        @SerializedName("protocol_version")
        ProtocolVersion protocolVersion;

        /** The authentication response. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class AuthenticationResponse extends StripeObject {
          /** Where to inject the value in the request body. */
          @SerializedName("location")
          String location;
        }

        /** The cryptogram. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class Cryptogram extends StripeObject {
          /** Where to inject the value in the request body. */
          @SerializedName("location")
          String location;
        }

        /** The cryptogram algorithm. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class CryptogramAlgorithm extends StripeObject {
          /** Where to inject the value in the request body. */
          @SerializedName("location")
          String location;
        }

        /** The directory response. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class DirectoryResponse extends StripeObject {
          /** Where to inject the value in the request body. */
          @SerializedName("location")
          String location;
        }

        /** The directory server's transaction identifier. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class DsTransactionId extends StripeObject {
          /** Where to inject the value in the request body. */
          @SerializedName("location")
          String location;
        }

        /** The electronic commerce indicator. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class ElectronicCommerceIndicator extends StripeObject {
          /** Where to inject the value in the request body. */
          @SerializedName("location")
          String location;
        }

        /** The protocol version. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class ProtocolVersion extends StripeObject {
          /** Where to inject the value in the request body. */
          @SerializedName("location")
          String location;
        }
      }

      /** US bank account injections. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class UsBankAccount extends StripeObject {
        /** The bank account number. */
        @SerializedName("account_number")
        AccountNumber accountNumber;

        /** The bank routing number. */
        @SerializedName("routing_number")
        RoutingNumber routingNumber;

        /** The bank account number. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class AccountNumber extends StripeObject {
          /** Where to inject the value in the request body. */
          @SerializedName("location")
          String location;
        }

        /** The bank routing number. */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class RoutingNumber extends StripeObject {
          /** Where to inject the value in the request body. */
          @SerializedName("location")
          String location;
        }
      }
    }
  }

  /** Optional configuration to transform the destination's responses. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class ResponseHandling extends StripeObject {
    /** Response body redactions. Omit or pass an empty list to return the response unchanged. */
    @SerializedName("redactions")
    List<OutboundRoute.ResponseHandling.Redaction> redactions;

    /**
     * For more details about Redaction, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Redaction extends StripeObject {
      /** Where to redact a value in the response body. */
      @SerializedName("location")
      String location;
    }
  }
}
