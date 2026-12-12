// File generated from our OpenAPI spec
package com.stripe.param.v2.moneymanagement;

import com.google.gson.annotations.SerializedName;
import com.stripe.net.ApiRequestParams;
import com.stripe.v2.Amount;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class OutboundTransferCreateParams extends ApiRequestParams {
  /** <strong>Required.</strong> The &quot;presentment amount&quot; for the OutboundTransfer. */
  @SerializedName("amount")
  Amount amount;

  /** Delivery options to be used to send the OutboundTransfer. */
  @SerializedName("delivery_options")
  DeliveryOptions deliveryOptions;

  /** An arbitrary string attached to the OutboundTransfer. Often useful for displaying to users. */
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

  /** <strong>Required.</strong> The FinancialAccount to pull funds from. */
  @SerializedName("from")
  From from;

  /**
   * Set of key-value pairs that you can attach to an object. This can be useful for storing
   * additional information about the object in a structured format.
   */
  @SerializedName("metadata")
  Map<String, String> metadata;

  /**
   * The recipient verification id for this OutboundTransfer. Only required for countries with
   * regulatory mandates to verify recipient names before OutboundTransfer creation.
   */
  @SerializedName("recipient_verification")
  String recipientVerification;

  /**
   * The description that appears on the receiving end for an OutboundTransfer (for example, on a
   * bank statement). Must be between 3 and 22 characters long for most payout methods (500 for
   * FinancialAccount payout methods), and not contain profanity.
   */
  @SerializedName("statement_descriptor")
  String statementDescriptor;

  /** <strong>Required.</strong> To which payout method to send the OutboundTransfer. */
  @SerializedName("to")
  To to;

  private OutboundTransferCreateParams(
      Amount amount,
      DeliveryOptions deliveryOptions,
      String description,
      Map<String, Object> extraParams,
      From from,
      Map<String, String> metadata,
      String recipientVerification,
      String statementDescriptor,
      To to) {
    this.amount = amount;
    this.deliveryOptions = deliveryOptions;
    this.description = description;
    this.extraParams = extraParams;
    this.from = from;
    this.metadata = metadata;
    this.recipientVerification = recipientVerification;
    this.statementDescriptor = statementDescriptor;
    this.to = to;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private Amount amount;

    private DeliveryOptions deliveryOptions;

    private String description;

    private Map<String, Object> extraParams;

    private From from;

    private Map<String, String> metadata;

    private String recipientVerification;

    private String statementDescriptor;

    private To to;

    /** Finalize and obtain parameter instance from this builder. */
    public OutboundTransferCreateParams build() {
      return new OutboundTransferCreateParams(
          this.amount,
          this.deliveryOptions,
          this.description,
          this.extraParams,
          this.from,
          this.metadata,
          this.recipientVerification,
          this.statementDescriptor,
          this.to);
    }

    /** <strong>Required.</strong> The &quot;presentment amount&quot; for the OutboundTransfer. */
    public Builder setAmount(Amount amount) {
      this.amount = amount;
      return this;
    }

    /** Delivery options to be used to send the OutboundTransfer. */
    public Builder setDeliveryOptions(
        OutboundTransferCreateParams.DeliveryOptions deliveryOptions) {
      this.deliveryOptions = deliveryOptions;
      return this;
    }

    /**
     * An arbitrary string attached to the OutboundTransfer. Often useful for displaying to users.
     */
    public Builder setDescription(String description) {
      this.description = description;
      return this;
    }

    /**
     * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
     * call, and subsequent calls add additional key/value pairs to the original map. See {@link
     * OutboundTransferCreateParams#extraParams} for the field documentation.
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
     * See {@link OutboundTransferCreateParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /** <strong>Required.</strong> The FinancialAccount to pull funds from. */
    public Builder setFrom(OutboundTransferCreateParams.From from) {
      this.from = from;
      return this;
    }

    /**
     * Add a key/value pair to `metadata` map. A map is initialized for the first `put/putAll` call,
     * and subsequent calls add additional key/value pairs to the original map. See {@link
     * OutboundTransferCreateParams#metadata} for the field documentation.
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
     * See {@link OutboundTransferCreateParams#metadata} for the field documentation.
     */
    public Builder putAllMetadata(Map<String, String> map) {
      if (this.metadata == null) {
        this.metadata = new HashMap<>();
      }
      this.metadata.putAll(map);
      return this;
    }

    /**
     * The recipient verification id for this OutboundTransfer. Only required for countries with
     * regulatory mandates to verify recipient names before OutboundTransfer creation.
     */
    public Builder setRecipientVerification(String recipientVerification) {
      this.recipientVerification = recipientVerification;
      return this;
    }

    /**
     * The description that appears on the receiving end for an OutboundTransfer (for example, on a
     * bank statement). Must be between 3 and 22 characters long for most payout methods (500 for
     * FinancialAccount payout methods), and not contain profanity.
     */
    public Builder setStatementDescriptor(String statementDescriptor) {
      this.statementDescriptor = statementDescriptor;
      return this;
    }

    /** <strong>Required.</strong> To which payout method to send the OutboundTransfer. */
    public Builder setTo(OutboundTransferCreateParams.To to) {
      this.to = to;
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class DeliveryOptions {
    /** Open Enum. Method for bank account. */
    @SerializedName("bank_account")
    BankAccount bankAccount;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    private DeliveryOptions(BankAccount bankAccount, Map<String, Object> extraParams) {
      this.bankAccount = bankAccount;
      this.extraParams = extraParams;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private BankAccount bankAccount;

      private Map<String, Object> extraParams;

      /** Finalize and obtain parameter instance from this builder. */
      public OutboundTransferCreateParams.DeliveryOptions build() {
        return new OutboundTransferCreateParams.DeliveryOptions(this.bankAccount, this.extraParams);
      }

      /** Open Enum. Method for bank account. */
      public Builder setBankAccount(
          OutboundTransferCreateParams.DeliveryOptions.BankAccount bankAccount) {
        this.bankAccount = bankAccount;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * OutboundTransferCreateParams.DeliveryOptions#extraParams} for the field documentation.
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
       * See {@link OutboundTransferCreateParams.DeliveryOptions#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }
    }

    public enum BankAccount implements ApiRequestParams.EnumParam {
      @SerializedName("automatic")
      AUTOMATIC("automatic"),

      @SerializedName("local")
      LOCAL("local"),

      @SerializedName("wire")
      WIRE("wire");

      @Getter(onMethod_ = {@Override})
      private final String value;

      BankAccount(String value) {
        this.value = value;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class From {
    /** <strong>Required.</strong> Describes the FinancialAmount's currency drawn from. */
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

    /** <strong>Required.</strong> The FinancialAccount that funds were pulled from. */
    @SerializedName("financial_account")
    String financialAccount;

    private From(String currency, Map<String, Object> extraParams, String financialAccount) {
      this.currency = currency;
      this.extraParams = extraParams;
      this.financialAccount = financialAccount;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private String currency;

      private Map<String, Object> extraParams;

      private String financialAccount;

      /** Finalize and obtain parameter instance from this builder. */
      public OutboundTransferCreateParams.From build() {
        return new OutboundTransferCreateParams.From(
            this.currency, this.extraParams, this.financialAccount);
      }

      /** <strong>Required.</strong> Describes the FinancialAmount's currency drawn from. */
      public Builder setCurrency(String currency) {
        this.currency = currency;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * OutboundTransferCreateParams.From#extraParams} for the field documentation.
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
       * See {@link OutboundTransferCreateParams.From#extraParams} for the field documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** <strong>Required.</strong> The FinancialAccount that funds were pulled from. */
      public Builder setFinancialAccount(String financialAccount) {
        this.financialAccount = financialAccount;
        return this;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class To {
    /**
     * Describes the currency to send to the recipient. If included, this currency must match a
     * currency supported by the payout method. Can be omitted in the following cases: - payout
     * method only supports one currency - payout method supports multiple currencies and one of the
     * currencies matches the FA currency - payout method supports multiple currencies and one of
     * the currencies matches the presentment currency Note - when both FA currency and presentment
     * currency are supported, we pick the FA currency to minimize FX.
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
     * <strong>Required.</strong> The payout method which the OutboundTransfer uses to send payout.
     */
    @SerializedName("payout_method")
    String payoutMethod;

    /** Payout method options for the OutboundTransfer. */
    @SerializedName("payout_method_options")
    PayoutMethodOptions payoutMethodOptions;

    private To(
        String currency,
        Map<String, Object> extraParams,
        String payoutMethod,
        PayoutMethodOptions payoutMethodOptions) {
      this.currency = currency;
      this.extraParams = extraParams;
      this.payoutMethod = payoutMethod;
      this.payoutMethodOptions = payoutMethodOptions;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private String currency;

      private Map<String, Object> extraParams;

      private String payoutMethod;

      private PayoutMethodOptions payoutMethodOptions;

      /** Finalize and obtain parameter instance from this builder. */
      public OutboundTransferCreateParams.To build() {
        return new OutboundTransferCreateParams.To(
            this.currency, this.extraParams, this.payoutMethod, this.payoutMethodOptions);
      }

      /**
       * Describes the currency to send to the recipient. If included, this currency must match a
       * currency supported by the payout method. Can be omitted in the following cases: - payout
       * method only supports one currency - payout method supports multiple currencies and one of
       * the currencies matches the FA currency - payout method supports multiple currencies and one
       * of the currencies matches the presentment currency Note - when both FA currency and
       * presentment currency are supported, we pick the FA currency to minimize FX.
       */
      public Builder setCurrency(String currency) {
        this.currency = currency;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * OutboundTransferCreateParams.To#extraParams} for the field documentation.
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
       * See {@link OutboundTransferCreateParams.To#extraParams} for the field documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /**
       * <strong>Required.</strong> The payout method which the OutboundTransfer uses to send
       * payout.
       */
      public Builder setPayoutMethod(String payoutMethod) {
        this.payoutMethod = payoutMethod;
        return this;
      }

      /** Payout method options for the OutboundTransfer. */
      public Builder setPayoutMethodOptions(
          OutboundTransferCreateParams.To.PayoutMethodOptions payoutMethodOptions) {
        this.payoutMethodOptions = payoutMethodOptions;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class PayoutMethodOptions {
      /** Options for bank account payout methods. */
      @SerializedName("bank_account")
      BankAccount bankAccount;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      private PayoutMethodOptions(BankAccount bankAccount, Map<String, Object> extraParams) {
        this.bankAccount = bankAccount;
        this.extraParams = extraParams;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private BankAccount bankAccount;

        private Map<String, Object> extraParams;

        /** Finalize and obtain parameter instance from this builder. */
        public OutboundTransferCreateParams.To.PayoutMethodOptions build() {
          return new OutboundTransferCreateParams.To.PayoutMethodOptions(
              this.bankAccount, this.extraParams);
        }

        /** Options for bank account payout methods. */
        public Builder setBankAccount(
            OutboundTransferCreateParams.To.PayoutMethodOptions.BankAccount bankAccount) {
          this.bankAccount = bankAccount;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link OutboundTransferCreateParams.To.PayoutMethodOptions#extraParams} for the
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
         * map. See {@link OutboundTransferCreateParams.To.PayoutMethodOptions#extraParams} for the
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

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class BankAccount {
        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** Per-network configuration options. */
        @SerializedName("preferred_network_options")
        PreferredNetworkOptions preferredNetworkOptions;

        /** <strong>Required.</strong> The preferred networks to use for this OutboundTransfer. */
        @SerializedName("preferred_networks")
        List<OutboundTransferCreateParams.To.PayoutMethodOptions.BankAccount.PreferredNetwork>
            preferredNetworks;

        private BankAccount(
            Map<String, Object> extraParams,
            PreferredNetworkOptions preferredNetworkOptions,
            List<OutboundTransferCreateParams.To.PayoutMethodOptions.BankAccount.PreferredNetwork>
                preferredNetworks) {
          this.extraParams = extraParams;
          this.preferredNetworkOptions = preferredNetworkOptions;
          this.preferredNetworks = preferredNetworks;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private PreferredNetworkOptions preferredNetworkOptions;

          private List<
                  OutboundTransferCreateParams.To.PayoutMethodOptions.BankAccount.PreferredNetwork>
              preferredNetworks;

          /** Finalize and obtain parameter instance from this builder. */
          public OutboundTransferCreateParams.To.PayoutMethodOptions.BankAccount build() {
            return new OutboundTransferCreateParams.To.PayoutMethodOptions.BankAccount(
                this.extraParams, this.preferredNetworkOptions, this.preferredNetworks);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * OutboundTransferCreateParams.To.PayoutMethodOptions.BankAccount#extraParams} for the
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
           * OutboundTransferCreateParams.To.PayoutMethodOptions.BankAccount#extraParams} for the
           * field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** Per-network configuration options. */
          public Builder setPreferredNetworkOptions(
              OutboundTransferCreateParams.To.PayoutMethodOptions.BankAccount
                      .PreferredNetworkOptions
                  preferredNetworkOptions) {
            this.preferredNetworkOptions = preferredNetworkOptions;
            return this;
          }

          /**
           * Add an element to `preferredNetworks` list. A list is initialized for the first
           * `add/addAll` call, and subsequent calls adds additional elements to the original list.
           * See {@link
           * OutboundTransferCreateParams.To.PayoutMethodOptions.BankAccount#preferredNetworks} for
           * the field documentation.
           */
          public Builder addPreferredNetwork(
              OutboundTransferCreateParams.To.PayoutMethodOptions.BankAccount.PreferredNetwork
                  element) {
            if (this.preferredNetworks == null) {
              this.preferredNetworks = new ArrayList<>();
            }
            this.preferredNetworks.add(element);
            return this;
          }

          /**
           * Add all elements to `preferredNetworks` list. A list is initialized for the first
           * `add/addAll` call, and subsequent calls adds additional elements to the original list.
           * See {@link
           * OutboundTransferCreateParams.To.PayoutMethodOptions.BankAccount#preferredNetworks} for
           * the field documentation.
           */
          public Builder addAllPreferredNetwork(
              List<OutboundTransferCreateParams.To.PayoutMethodOptions.BankAccount.PreferredNetwork>
                  elements) {
            if (this.preferredNetworks == null) {
              this.preferredNetworks = new ArrayList<>();
            }
            this.preferredNetworks.addAll(elements);
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class PreferredNetworkOptions {
          /** ACH-specific network options. */
          @SerializedName("ach")
          Ach ach;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          private PreferredNetworkOptions(Ach ach, Map<String, Object> extraParams) {
            this.ach = ach;
            this.extraParams = extraParams;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Ach ach;

            private Map<String, Object> extraParams;

            /** Finalize and obtain parameter instance from this builder. */
            public OutboundTransferCreateParams.To.PayoutMethodOptions.BankAccount
                    .PreferredNetworkOptions
                build() {
              return new OutboundTransferCreateParams.To.PayoutMethodOptions.BankAccount
                  .PreferredNetworkOptions(this.ach, this.extraParams);
            }

            /** ACH-specific network options. */
            public Builder setAch(
                OutboundTransferCreateParams.To.PayoutMethodOptions.BankAccount
                        .PreferredNetworkOptions.Ach
                    ach) {
              this.ach = ach;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * OutboundTransferCreateParams.To.PayoutMethodOptions.BankAccount.PreferredNetworkOptions#extraParams}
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
             * OutboundTransferCreateParams.To.PayoutMethodOptions.BankAccount.PreferredNetworkOptions#extraParams}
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

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class Ach {
            /** Freeform ACH addenda (max 80 characters) included in the NACHA submission. */
            @SerializedName("addenda")
            String addenda;

            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            private Ach(String addenda, Map<String, Object> extraParams) {
              this.addenda = addenda;
              this.extraParams = extraParams;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private String addenda;

              private Map<String, Object> extraParams;

              /** Finalize and obtain parameter instance from this builder. */
              public OutboundTransferCreateParams.To.PayoutMethodOptions.BankAccount
                      .PreferredNetworkOptions.Ach
                  build() {
                return new OutboundTransferCreateParams.To.PayoutMethodOptions.BankAccount
                    .PreferredNetworkOptions.Ach(this.addenda, this.extraParams);
              }

              /** Freeform ACH addenda (max 80 characters) included in the NACHA submission. */
              public Builder setAddenda(String addenda) {
                this.addenda = addenda;
                return this;
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * OutboundTransferCreateParams.To.PayoutMethodOptions.BankAccount.PreferredNetworkOptions.Ach#extraParams}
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
               * OutboundTransferCreateParams.To.PayoutMethodOptions.BankAccount.PreferredNetworkOptions.Ach#extraParams}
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
        }

        public enum PreferredNetwork implements ApiRequestParams.EnumParam {
          @SerializedName("ach")
          ACH("ach"),

          @SerializedName("becs")
          BECS("becs"),

          @SerializedName("eft")
          EFT("eft"),

          @SerializedName("fedwire")
          FEDWIRE("fedwire"),

          @SerializedName("fps")
          FPS("fps"),

          @SerializedName("npp")
          NPP("npp"),

          @SerializedName("rtp")
          RTP("rtp"),

          @SerializedName("sepa")
          SEPA("sepa"),

          @SerializedName("sepa_credit")
          SEPA_CREDIT("sepa_credit"),

          @SerializedName("sepa_instant")
          SEPA_INSTANT("sepa_instant"),

          @SerializedName("swift")
          SWIFT("swift"),

          @SerializedName("tips")
          TIPS("tips");

          @Getter(onMethod_ = {@Override})
          private final String value;

          PreferredNetwork(String value) {
            this.value = value;
          }
        }
      }
    }
  }
}
