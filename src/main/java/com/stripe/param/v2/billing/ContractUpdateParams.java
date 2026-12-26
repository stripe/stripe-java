// File generated from our OpenAPI spec
package com.stripe.param.v2.billing;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.stripe.model.StringInt64TypeAdapter;
import com.stripe.net.ApiRequestParams;
import com.stripe.param.common.EmptyParam;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class ContractUpdateParams extends ApiRequestParams {
  /**
   * Changes to the contract's terms. Stripe applies all actions together: if one action fails,
   * Stripe applies none of them. For example, to add 10 seats and end a pricing override term early
   * in one request, send two {@code update_term} actions: one that sets the seat term's {@code
   * recurring_price.quantity} to the new total, and one that sets the pricing override term's
   * {@code pricing_override.ends_at} to {@code {type: "now"}}.
   */
  @SerializedName("actions")
  List<ContractUpdateParams.Action> actions;

  /**
   * Changes to how Stripe calculates and collects the contract's invoices. Omitted settings stay
   * unchanged.
   */
  @SerializedName("billing_settings")
  BillingSettings billingSettings;

  /** Update scheduled cancellation. Applies before term actions. */
  @SerializedName("cancellation")
  Cancellation cancellation;

  /**
   * Your own reference number for the contract, for example {@code C-2026-0001}. You can change it
   * only while the contract is a {@code draft}. It must be unique among your {@code draft} and
   * {@code active} contracts. Maximum length of 200 characters.
   */
  @SerializedName("contract_number")
  Object contractNumber;

  /**
   * Map of extra parameters for custom features not available in this client library. The content
   * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
   * key/value pair is serialized as if the key is a root-level field (serialized) name in this
   * param object. Effectively, this map is flattened to its parent instance.
   */
  @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
  Map<String, Object> extraParams;

  /**
   * Extra data to add to the response. The response doesn't contain the contract's terms or billing
   * settings unless you include them. For example, pass {@code include: ["terms"]} to get the
   * terms.
   */
  @SerializedName("include")
  List<ContractUpdateParams.Include> include;

  /**
   * Set of <a href="https://stripe.com/docs/api/metadata">key-value pairs</a> that you can attach
   * to an object. To remove a key, set its value to {@code null}. Omitted keys stay unchanged.
   */
  @SerializedName("metadata")
  Map<String, Object> metadata;

  private ContractUpdateParams(
      List<ContractUpdateParams.Action> actions,
      BillingSettings billingSettings,
      Cancellation cancellation,
      Object contractNumber,
      Map<String, Object> extraParams,
      List<ContractUpdateParams.Include> include,
      Map<String, Object> metadata) {
    this.actions = actions;
    this.billingSettings = billingSettings;
    this.cancellation = cancellation;
    this.contractNumber = contractNumber;
    this.extraParams = extraParams;
    this.include = include;
    this.metadata = metadata;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private List<ContractUpdateParams.Action> actions;

    private BillingSettings billingSettings;

    private Cancellation cancellation;

    private Object contractNumber;

    private Map<String, Object> extraParams;

    private List<ContractUpdateParams.Include> include;

    private Map<String, Object> metadata;

    /** Finalize and obtain parameter instance from this builder. */
    public ContractUpdateParams build() {
      return new ContractUpdateParams(
          this.actions,
          this.billingSettings,
          this.cancellation,
          this.contractNumber,
          this.extraParams,
          this.include,
          this.metadata);
    }

    /**
     * Add an element to `actions` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * ContractUpdateParams#actions} for the field documentation.
     */
    public Builder addAction(ContractUpdateParams.Action element) {
      if (this.actions == null) {
        this.actions = new ArrayList<>();
      }
      this.actions.add(element);
      return this;
    }

    /**
     * Add all elements to `actions` list. A list is initialized for the first `add/addAll` call,
     * and subsequent calls adds additional elements to the original list. See {@link
     * ContractUpdateParams#actions} for the field documentation.
     */
    public Builder addAllAction(List<ContractUpdateParams.Action> elements) {
      if (this.actions == null) {
        this.actions = new ArrayList<>();
      }
      this.actions.addAll(elements);
      return this;
    }

    /**
     * Changes to how Stripe calculates and collects the contract's invoices. Omitted settings stay
     * unchanged.
     */
    public Builder setBillingSettings(ContractUpdateParams.BillingSettings billingSettings) {
      this.billingSettings = billingSettings;
      return this;
    }

    /** Update scheduled cancellation. Applies before term actions. */
    public Builder setCancellation(ContractUpdateParams.Cancellation cancellation) {
      this.cancellation = cancellation;
      return this;
    }

    /**
     * Your own reference number for the contract, for example {@code C-2026-0001}. You can change
     * it only while the contract is a {@code draft}. It must be unique among your {@code draft} and
     * {@code active} contracts. Maximum length of 200 characters.
     */
    public Builder setContractNumber(String contractNumber) {
      this.contractNumber = contractNumber;
      return this;
    }

    /**
     * Your own reference number for the contract, for example {@code C-2026-0001}. You can change
     * it only while the contract is a {@code draft}. It must be unique among your {@code draft} and
     * {@code active} contracts. Maximum length of 200 characters.
     */
    public Builder setContractNumber(EmptyParam contractNumber) {
      this.contractNumber = contractNumber;
      return this;
    }

    /**
     * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
     * call, and subsequent calls add additional key/value pairs to the original map. See {@link
     * ContractUpdateParams#extraParams} for the field documentation.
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
     * See {@link ContractUpdateParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /**
     * Add an element to `include` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * ContractUpdateParams#include} for the field documentation.
     */
    public Builder addInclude(ContractUpdateParams.Include element) {
      if (this.include == null) {
        this.include = new ArrayList<>();
      }
      this.include.add(element);
      return this;
    }

    /**
     * Add all elements to `include` list. A list is initialized for the first `add/addAll` call,
     * and subsequent calls adds additional elements to the original list. See {@link
     * ContractUpdateParams#include} for the field documentation.
     */
    public Builder addAllInclude(List<ContractUpdateParams.Include> elements) {
      if (this.include == null) {
        this.include = new ArrayList<>();
      }
      this.include.addAll(elements);
      return this;
    }

    /**
     * Add a key/value pair to `metadata` map. A map is initialized for the first `put/putAll` call,
     * and subsequent calls add additional key/value pairs to the original map. See {@link
     * ContractUpdateParams#metadata} for the field documentation.
     */
    public Builder putMetadata(String key, String value) {
      if (this.metadata == null) {
        this.metadata = new HashMap<>();
      }
      this.metadata.put(key, value);
      return this;
    }

    /**
     * Add a key/value pair to `metadata` map. A map is initialized for the first `put/putAll` call,
     * and subsequent calls add additional key/value pairs to the original map. See {@link
     * ContractUpdateParams#metadata} for the field documentation.
     */
    public Builder putMetadata(String key, EmptyParam value) {
      if (this.metadata == null) {
        this.metadata = new HashMap<>();
      }
      this.metadata.put(key, value);
      return this;
    }

    /**
     * Add all map key/value pairs to `metadata` map. A map is initialized for the first
     * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
     * Map values can only be one of the following types: `String`, `EmptyParam`. See {@link
     * ContractUpdateParams#metadata} for the field documentation.
     */
    public Builder putAllMetadata(Map<String, Object> map) {
      if (!map.values().stream().allMatch(v -> v instanceof String || v instanceof EmptyParam)) {
        throw new IllegalArgumentException(
            "All map values must one of the following types: String, EmptyParam");
      }
      if (this.metadata == null) {
        this.metadata = new HashMap<>();
      }
      this.metadata.putAll(map);
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class Action {
    /** A new term to add. */
    @SerializedName("add_term")
    AddTerm addTerm;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /**
     * A term to remove. On a {@code draft} contract, you can remove any {@code recurring_price},
     * {@code pricing_override}, or {@code scheduled_fee} term. On an {@code active} contract, you
     * can remove a {@code recurring_price} or {@code pricing_override} term only before it starts,
     * and a {@code scheduled_fee} term only before its first bill time.
     */
    @SerializedName("remove_term")
    RemoveTerm removeTerm;

    /**
     * <strong>Required.</strong> The kind of change: {@code add_term}, {@code update_term}, or
     * {@code remove_term}. You must also send the attribute with the same name.
     */
    @SerializedName("type")
    Type type;

    /** Changes to an existing term. */
    @SerializedName("update_term")
    UpdateTerm updateTerm;

    private Action(
        AddTerm addTerm,
        Map<String, Object> extraParams,
        RemoveTerm removeTerm,
        Type type,
        UpdateTerm updateTerm) {
      this.addTerm = addTerm;
      this.extraParams = extraParams;
      this.removeTerm = removeTerm;
      this.type = type;
      this.updateTerm = updateTerm;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private AddTerm addTerm;

      private Map<String, Object> extraParams;

      private RemoveTerm removeTerm;

      private Type type;

      private UpdateTerm updateTerm;

      /** Finalize and obtain parameter instance from this builder. */
      public ContractUpdateParams.Action build() {
        return new ContractUpdateParams.Action(
            this.addTerm, this.extraParams, this.removeTerm, this.type, this.updateTerm);
      }

      /** A new term to add. */
      public Builder setAddTerm(ContractUpdateParams.Action.AddTerm addTerm) {
        this.addTerm = addTerm;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * ContractUpdateParams.Action#extraParams} for the field documentation.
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
       * See {@link ContractUpdateParams.Action#extraParams} for the field documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /**
       * A term to remove. On a {@code draft} contract, you can remove any {@code recurring_price},
       * {@code pricing_override}, or {@code scheduled_fee} term. On an {@code active} contract, you
       * can remove a {@code recurring_price} or {@code pricing_override} term only before it
       * starts, and a {@code scheduled_fee} term only before its first bill time.
       */
      public Builder setRemoveTerm(ContractUpdateParams.Action.RemoveTerm removeTerm) {
        this.removeTerm = removeTerm;
        return this;
      }

      /**
       * <strong>Required.</strong> The kind of change: {@code add_term}, {@code update_term}, or
       * {@code remove_term}. You must also send the attribute with the same name.
       */
      public Builder setType(ContractUpdateParams.Action.Type type) {
        this.type = type;
        return this;
      }

      /** Changes to an existing term. */
      public Builder setUpdateTerm(ContractUpdateParams.Action.UpdateTerm updateTerm) {
        this.updateTerm = updateTerm;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class AddTerm {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * Your own unique name for the term, for example {@code platform_fee}. It must be unique
       * among all terms on the contract. You can use it instead of the term ID to refer to the term
       * in later requests, such as in an {@code update_term} action or in pricing override {@code
       * criteria}. You can't change it after you create the term.
       */
      @SerializedName("lookup_key")
      Object lookupKey;

      /**
       * Set of <a href="https://stripe.com/docs/api/metadata">key-value pairs</a> that you can
       * attach to an object.
       */
      @SerializedName("metadata")
      Map<String, String> metadata;

      /**
       * Details of the pricing override. Required when {@code type} is {@code pricing_override}.
       */
      @SerializedName("pricing_override")
      PricingOverride pricingOverride;

      /** Details of the recurring price. Required when {@code type} is {@code recurring_price}. */
      @SerializedName("recurring_price")
      RecurringPrice recurringPrice;

      /** Details of the scheduled fee. Required when {@code type} is {@code scheduled_fee}. */
      @SerializedName("scheduled_fee")
      ScheduledFee scheduledFee;

      /** Required when {@code type} is {@code time_commitment}. */
      @SerializedName("time_commitment")
      TimeCommitment timeCommitment;

      /**
       * <strong>Required.</strong> The kind of term. You must also send the attribute with the same
       * name. For example, if {@code type} is {@code scheduled_fee}, send {@code scheduled_fee}.
       * You can't change it after you create the term.
       */
      @SerializedName("type")
      Type type;

      private AddTerm(
          Map<String, Object> extraParams,
          Object lookupKey,
          Map<String, String> metadata,
          PricingOverride pricingOverride,
          RecurringPrice recurringPrice,
          ScheduledFee scheduledFee,
          TimeCommitment timeCommitment,
          Type type) {
        this.extraParams = extraParams;
        this.lookupKey = lookupKey;
        this.metadata = metadata;
        this.pricingOverride = pricingOverride;
        this.recurringPrice = recurringPrice;
        this.scheduledFee = scheduledFee;
        this.timeCommitment = timeCommitment;
        this.type = type;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private Object lookupKey;

        private Map<String, String> metadata;

        private PricingOverride pricingOverride;

        private RecurringPrice recurringPrice;

        private ScheduledFee scheduledFee;

        private TimeCommitment timeCommitment;

        private Type type;

        /** Finalize and obtain parameter instance from this builder. */
        public ContractUpdateParams.Action.AddTerm build() {
          return new ContractUpdateParams.Action.AddTerm(
              this.extraParams,
              this.lookupKey,
              this.metadata,
              this.pricingOverride,
              this.recurringPrice,
              this.scheduledFee,
              this.timeCommitment,
              this.type);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link ContractUpdateParams.Action.AddTerm#extraParams} for the field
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
         * map. See {@link ContractUpdateParams.Action.AddTerm#extraParams} for the field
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
         * Your own unique name for the term, for example {@code platform_fee}. It must be unique
         * among all terms on the contract. You can use it instead of the term ID to refer to the
         * term in later requests, such as in an {@code update_term} action or in pricing override
         * {@code criteria}. You can't change it after you create the term.
         */
        public Builder setLookupKey(String lookupKey) {
          this.lookupKey = lookupKey;
          return this;
        }

        /**
         * Your own unique name for the term, for example {@code platform_fee}. It must be unique
         * among all terms on the contract. You can use it instead of the term ID to refer to the
         * term in later requests, such as in an {@code update_term} action or in pricing override
         * {@code criteria}. You can't change it after you create the term.
         */
        public Builder setLookupKey(EmptyParam lookupKey) {
          this.lookupKey = lookupKey;
          return this;
        }

        /**
         * Add a key/value pair to `metadata` map. A map is initialized for the first `put/putAll`
         * call, and subsequent calls add additional key/value pairs to the original map. See {@link
         * ContractUpdateParams.Action.AddTerm#metadata} for the field documentation.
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
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link ContractUpdateParams.Action.AddTerm#metadata} for the field
         * documentation.
         */
        public Builder putAllMetadata(Map<String, String> map) {
          if (this.metadata == null) {
            this.metadata = new HashMap<>();
          }
          this.metadata.putAll(map);
          return this;
        }

        /**
         * Details of the pricing override. Required when {@code type} is {@code pricing_override}.
         */
        public Builder setPricingOverride(
            ContractUpdateParams.Action.AddTerm.PricingOverride pricingOverride) {
          this.pricingOverride = pricingOverride;
          return this;
        }

        /**
         * Details of the recurring price. Required when {@code type} is {@code recurring_price}.
         */
        public Builder setRecurringPrice(
            ContractUpdateParams.Action.AddTerm.RecurringPrice recurringPrice) {
          this.recurringPrice = recurringPrice;
          return this;
        }

        /** Details of the scheduled fee. Required when {@code type} is {@code scheduled_fee}. */
        public Builder setScheduledFee(
            ContractUpdateParams.Action.AddTerm.ScheduledFee scheduledFee) {
          this.scheduledFee = scheduledFee;
          return this;
        }

        /** Required when {@code type} is {@code time_commitment}. */
        public Builder setTimeCommitment(
            ContractUpdateParams.Action.AddTerm.TimeCommitment timeCommitment) {
          this.timeCommitment = timeCommitment;
          return this;
        }

        /**
         * <strong>Required.</strong> The kind of term. You must also send the attribute with the
         * same name. For example, if {@code type} is {@code scheduled_fee}, send {@code
         * scheduled_fee}. You can't change it after you create the term.
         */
        public Builder setType(ContractUpdateParams.Action.AddTerm.Type type) {
          this.type = type;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class PricingOverride {
        /**
         * Rules that choose which terms the override applies to. For example, {@code [{type:
         * "include", terms: [{type: "lookup_key", lookup_key: "seats"}]}]} applies the override to
         * the term with the lookup key {@code seats} only. If you omit it, the override applies to
         * all {@code recurring_price} and {@code scheduled_fee} terms on the contract. You can't
         * change it after you create the term.
         */
        @SerializedName("criteria")
        List<ContractUpdateParams.Action.AddTerm.PricingOverride.Criterion> criteria;

        /**
         * When the override stops changing prices. For example, to give a discount for the first
         * three months, set a timestamp three months after {@code starts_at}. If you omit it, the
         * override has no end date.
         */
        @SerializedName("ends_at")
        EndsAt endsAt;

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
         * How much to multiply the price by. Required when {@code type} is {@code multiply}. You
         * can't change it after you create the term.
         */
        @SerializedName("multiply")
        Multiply multiply;

        /**
         * The new price. Required when {@code type} is {@code overwrite}. You can't change it after
         * you create the term.
         */
        @SerializedName("overwrite")
        Overwrite overwrite;

        /**
         * Decides which override wins when more than one override applies to the same term at the
         * same time. Lower numbers win, so {@code 1} wins over {@code 50}. Must be from 0 to 100.
         * If you omit it, Stripe treats the override as having the lowest priority: it loses to any
         * override that has a priority. Overrides don't combine: only the winning override changes
         * the price. You can't change it after you create the term.
         */
        @SerializedName("priority")
        Long priority;

        /**
         * <strong>Required.</strong> When the override starts to change prices. Use {@code now} or
         * {@code timestamp}.
         */
        @SerializedName("starts_at")
        StartsAt startsAt;

        /**
         * <strong>Required.</strong> How the override changes the price: {@code multiply} or {@code
         * overwrite}. You must also send the attribute with the same name. You can't change it
         * after you create the term.
         */
        @SerializedName("type")
        Type type;

        private PricingOverride(
            List<ContractUpdateParams.Action.AddTerm.PricingOverride.Criterion> criteria,
            EndsAt endsAt,
            Map<String, Object> extraParams,
            Multiply multiply,
            Overwrite overwrite,
            Long priority,
            StartsAt startsAt,
            Type type) {
          this.criteria = criteria;
          this.endsAt = endsAt;
          this.extraParams = extraParams;
          this.multiply = multiply;
          this.overwrite = overwrite;
          this.priority = priority;
          this.startsAt = startsAt;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private List<ContractUpdateParams.Action.AddTerm.PricingOverride.Criterion> criteria;

          private EndsAt endsAt;

          private Map<String, Object> extraParams;

          private Multiply multiply;

          private Overwrite overwrite;

          private Long priority;

          private StartsAt startsAt;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public ContractUpdateParams.Action.AddTerm.PricingOverride build() {
            return new ContractUpdateParams.Action.AddTerm.PricingOverride(
                this.criteria,
                this.endsAt,
                this.extraParams,
                this.multiply,
                this.overwrite,
                this.priority,
                this.startsAt,
                this.type);
          }

          /**
           * Add an element to `criteria` list. A list is initialized for the first `add/addAll`
           * call, and subsequent calls adds additional elements to the original list. See {@link
           * ContractUpdateParams.Action.AddTerm.PricingOverride#criteria} for the field
           * documentation.
           */
          public Builder addCriterion(
              ContractUpdateParams.Action.AddTerm.PricingOverride.Criterion element) {
            if (this.criteria == null) {
              this.criteria = new ArrayList<>();
            }
            this.criteria.add(element);
            return this;
          }

          /**
           * Add all elements to `criteria` list. A list is initialized for the first `add/addAll`
           * call, and subsequent calls adds additional elements to the original list. See {@link
           * ContractUpdateParams.Action.AddTerm.PricingOverride#criteria} for the field
           * documentation.
           */
          public Builder addAllCriterion(
              List<ContractUpdateParams.Action.AddTerm.PricingOverride.Criterion> elements) {
            if (this.criteria == null) {
              this.criteria = new ArrayList<>();
            }
            this.criteria.addAll(elements);
            return this;
          }

          /**
           * When the override stops changing prices. For example, to give a discount for the first
           * three months, set a timestamp three months after {@code starts_at}. If you omit it, the
           * override has no end date.
           */
          public Builder setEndsAt(
              ContractUpdateParams.Action.AddTerm.PricingOverride.EndsAt endsAt) {
            this.endsAt = endsAt;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link ContractUpdateParams.Action.AddTerm.PricingOverride#extraParams} for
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
           * map. See {@link ContractUpdateParams.Action.AddTerm.PricingOverride#extraParams} for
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
           * How much to multiply the price by. Required when {@code type} is {@code multiply}. You
           * can't change it after you create the term.
           */
          public Builder setMultiply(
              ContractUpdateParams.Action.AddTerm.PricingOverride.Multiply multiply) {
            this.multiply = multiply;
            return this;
          }

          /**
           * The new price. Required when {@code type} is {@code overwrite}. You can't change it
           * after you create the term.
           */
          public Builder setOverwrite(
              ContractUpdateParams.Action.AddTerm.PricingOverride.Overwrite overwrite) {
            this.overwrite = overwrite;
            return this;
          }

          /**
           * Decides which override wins when more than one override applies to the same term at the
           * same time. Lower numbers win, so {@code 1} wins over {@code 50}. Must be from 0 to 100.
           * If you omit it, Stripe treats the override as having the lowest priority: it loses to
           * any override that has a priority. Overrides don't combine: only the winning override
           * changes the price. You can't change it after you create the term.
           */
          public Builder setPriority(Long priority) {
            this.priority = priority;
            return this;
          }

          /**
           * <strong>Required.</strong> When the override starts to change prices. Use {@code now}
           * or {@code timestamp}.
           */
          public Builder setStartsAt(
              ContractUpdateParams.Action.AddTerm.PricingOverride.StartsAt startsAt) {
            this.startsAt = startsAt;
            return this;
          }

          /**
           * <strong>Required.</strong> How the override changes the price: {@code multiply} or
           * {@code overwrite}. You must also send the attribute with the same name. You can't
           * change it after you create the term.
           */
          public Builder setType(ContractUpdateParams.Action.AddTerm.PricingOverride.Type type) {
            this.type = type;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Criterion {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /**
           * The terms that the rule names, by ID or {@code lookup_key}. For example, {@code [{type:
           * "lookup_key", lookup_key: "seats"}]}. Each entry must name a {@code recurring_price} or
           * {@code scheduled_fee} term. A pricing override can't apply to another pricing override.
           * If you omit it, the rule selects all {@code recurring_price} and {@code scheduled_fee}
           * terms.
           */
          @SerializedName("terms")
          List<ContractUpdateParams.Action.AddTerm.PricingOverride.Criterion.Term> terms;

          /**
           * <strong>Required.</strong> Whether the rule selects terms ({@code include}) or removes
           * them from the selection ({@code exclude}).
           */
          @SerializedName("type")
          Type type;

          private Criterion(
              Map<String, Object> extraParams,
              List<ContractUpdateParams.Action.AddTerm.PricingOverride.Criterion.Term> terms,
              Type type) {
            this.extraParams = extraParams;
            this.terms = terms;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private List<ContractUpdateParams.Action.AddTerm.PricingOverride.Criterion.Term> terms;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractUpdateParams.Action.AddTerm.PricingOverride.Criterion build() {
              return new ContractUpdateParams.Action.AddTerm.PricingOverride.Criterion(
                  this.extraParams, this.terms, this.type);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.AddTerm.PricingOverride.Criterion#extraParams} for the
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
             * ContractUpdateParams.Action.AddTerm.PricingOverride.Criterion#extraParams} for the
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
             * Add an element to `terms` list. A list is initialized for the first `add/addAll`
             * call, and subsequent calls adds additional elements to the original list. See {@link
             * ContractUpdateParams.Action.AddTerm.PricingOverride.Criterion#terms} for the field
             * documentation.
             */
            public Builder addTerm(
                ContractUpdateParams.Action.AddTerm.PricingOverride.Criterion.Term element) {
              if (this.terms == null) {
                this.terms = new ArrayList<>();
              }
              this.terms.add(element);
              return this;
            }

            /**
             * Add all elements to `terms` list. A list is initialized for the first `add/addAll`
             * call, and subsequent calls adds additional elements to the original list. See {@link
             * ContractUpdateParams.Action.AddTerm.PricingOverride.Criterion#terms} for the field
             * documentation.
             */
            public Builder addAllTerm(
                List<ContractUpdateParams.Action.AddTerm.PricingOverride.Criterion.Term> elements) {
              if (this.terms == null) {
                this.terms = new ArrayList<>();
              }
              this.terms.addAll(elements);
              return this;
            }

            /**
             * <strong>Required.</strong> Whether the rule selects terms ({@code include}) or
             * removes them from the selection ({@code exclude}).
             */
            public Builder setType(
                ContractUpdateParams.Action.AddTerm.PricingOverride.Criterion.Type type) {
              this.type = type;
              return this;
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class Term {
            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /**
             * The ID of the term, for example {@code ctrm_123}. Required when {@code type} is
             * {@code id}.
             */
            @SerializedName("id")
            Object id;

            /**
             * The {@code lookup_key} of the term, for example {@code seats}. Required when {@code
             * type} is {@code lookup_key}.
             */
            @SerializedName("lookup_key")
            Object lookupKey;

            /**
             * <strong>Required.</strong> How you identify the term: {@code id} or {@code
             * lookup_key}.
             */
            @SerializedName("type")
            Type type;

            private Term(Map<String, Object> extraParams, Object id, Object lookupKey, Type type) {
              this.extraParams = extraParams;
              this.id = id;
              this.lookupKey = lookupKey;
              this.type = type;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private Map<String, Object> extraParams;

              private Object id;

              private Object lookupKey;

              private Type type;

              /** Finalize and obtain parameter instance from this builder. */
              public ContractUpdateParams.Action.AddTerm.PricingOverride.Criterion.Term build() {
                return new ContractUpdateParams.Action.AddTerm.PricingOverride.Criterion.Term(
                    this.extraParams, this.id, this.lookupKey, this.type);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * ContractUpdateParams.Action.AddTerm.PricingOverride.Criterion.Term#extraParams} for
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * ContractUpdateParams.Action.AddTerm.PricingOverride.Criterion.Term#extraParams} for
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
               * The ID of the term, for example {@code ctrm_123}. Required when {@code type} is
               * {@code id}.
               */
              public Builder setId(String id) {
                this.id = id;
                return this;
              }

              /**
               * The ID of the term, for example {@code ctrm_123}. Required when {@code type} is
               * {@code id}.
               */
              public Builder setId(EmptyParam id) {
                this.id = id;
                return this;
              }

              /**
               * The {@code lookup_key} of the term, for example {@code seats}. Required when {@code
               * type} is {@code lookup_key}.
               */
              public Builder setLookupKey(String lookupKey) {
                this.lookupKey = lookupKey;
                return this;
              }

              /**
               * The {@code lookup_key} of the term, for example {@code seats}. Required when {@code
               * type} is {@code lookup_key}.
               */
              public Builder setLookupKey(EmptyParam lookupKey) {
                this.lookupKey = lookupKey;
                return this;
              }

              /**
               * <strong>Required.</strong> How you identify the term: {@code id} or {@code
               * lookup_key}.
               */
              public Builder setType(
                  ContractUpdateParams.Action.AddTerm.PricingOverride.Criterion.Term.Type type) {
                this.type = type;
                return this;
              }
            }

            public enum Type implements ApiRequestParams.EnumParam {
              @SerializedName("id")
              ID("id"),

              @SerializedName("lookup_key")
              LOOKUP_KEY("lookup_key");

              @Getter(onMethod_ = {@Override})
              private final String value;

              Type(String value) {
                this.value = value;
              }
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("exclude")
            EXCLUDE("exclude"),

            @SerializedName("include")
            INCLUDE("include");

            @Getter(onMethod_ = {@Override})
            private final String value;

            Type(String value) {
              this.value = value;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class EndsAt {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /**
           * The end time. The term stops immediately before this time. Required when {@code type}
           * is {@code timestamp}.
           */
          @SerializedName("timestamp")
          Instant timestamp;

          /**
           * <strong>Required.</strong> How to set the end time. Use {@code timestamp} to end at a
           * specific time, {@code now} to end at the current time, or {@code never} for no end
           * date.
           */
          @SerializedName("type")
          Type type;

          private EndsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
            this.extraParams = extraParams;
            this.timestamp = timestamp;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Instant timestamp;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractUpdateParams.Action.AddTerm.PricingOverride.EndsAt build() {
              return new ContractUpdateParams.Action.AddTerm.PricingOverride.EndsAt(
                  this.extraParams, this.timestamp, this.type);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.AddTerm.PricingOverride.EndsAt#extraParams} for the field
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.AddTerm.PricingOverride.EndsAt#extraParams} for the field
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
             * The end time. The term stops immediately before this time. Required when {@code type}
             * is {@code timestamp}.
             */
            public Builder setTimestamp(Instant timestamp) {
              this.timestamp = timestamp;
              return this;
            }

            /**
             * <strong>Required.</strong> How to set the end time. Use {@code timestamp} to end at a
             * specific time, {@code now} to end at the current time, or {@code never} for no end
             * date.
             */
            public Builder setType(
                ContractUpdateParams.Action.AddTerm.PricingOverride.EndsAt.Type type) {
              this.type = type;
              return this;
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("never")
            NEVER("never"),

            @SerializedName("now")
            NOW("now"),

            @SerializedName("timestamp")
            TIMESTAMP("timestamp");

            @Getter(onMethod_ = {@Override})
            private final String value;

            Type(String value) {
              this.value = value;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Multiply {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /**
           * <strong>Required.</strong> The number to multiply the original price by, as a decimal
           * string. For example, {@code "0.85"} gives 15% off, {@code "1.1"} adds 10%, and {@code
           * "0"} makes the item free. Must not be negative.
           */
          @SerializedName("factor")
          Object factor;

          private Multiply(Map<String, Object> extraParams, Object factor) {
            this.extraParams = extraParams;
            this.factor = factor;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Object factor;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractUpdateParams.Action.AddTerm.PricingOverride.Multiply build() {
              return new ContractUpdateParams.Action.AddTerm.PricingOverride.Multiply(
                  this.extraParams, this.factor);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.AddTerm.PricingOverride.Multiply#extraParams} for the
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
             * ContractUpdateParams.Action.AddTerm.PricingOverride.Multiply#extraParams} for the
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
             * <strong>Required.</strong> The number to multiply the original price by, as a decimal
             * string. For example, {@code "0.85"} gives 15% off, {@code "1.1"} adds 10%, and {@code
             * "0"} makes the item free. Must not be negative.
             */
            public Builder setFactor(BigDecimal factor) {
              this.factor = factor;
              return this;
            }

            /**
             * <strong>Required.</strong> The number to multiply the original price by, as a decimal
             * string. For example, {@code "0.85"} gives 15% off, {@code "1.1"} adds 10%, and {@code
             * "0"} makes the item free. Must not be negative.
             */
            public Builder setFactor(EmptyParam factor) {
              this.factor = factor;
              return this;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class Overwrite {
          /**
           * How the new price calculates the amount. With {@code per_unit}, each unit costs {@code
           * unit_amount_decimal}. With {@code tiered}, the price depends on the quantity, as set in
           * {@code tiers}.
           */
          @SerializedName("billing_scheme")
          BillingScheme billingScheme;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /**
           * The price tiers, from the lowest quantity to the highest. Leave out {@code up_to} on
           * the last tier.
           */
          @SerializedName("tiers")
          List<ContractUpdateParams.Action.AddTerm.PricingOverride.Overwrite.Tier> tiers;

          /**
           * How Stripe uses {@code tiers}: {@code graduated} or {@code volume}. Required when
           * {@code billing_scheme} is {@code tiered}. For more information, see <a
           * href="https://stripe.com/docs/subscriptions/pricing-models/tiered-pricing">tiered
           * pricing</a>.
           */
          @SerializedName("tiers_mode")
          TiersMode tiersMode;

          /**
           * The new price of one unit in the smallest currency unit, as a decimal string. For
           * example, {@code "1500"} in {@code usd} is $15.00 per unit. Must not be negative.
           */
          @SerializedName("unit_amount_decimal")
          Object unitAmountDecimal;

          private Overwrite(
              BillingScheme billingScheme,
              Map<String, Object> extraParams,
              List<ContractUpdateParams.Action.AddTerm.PricingOverride.Overwrite.Tier> tiers,
              TiersMode tiersMode,
              Object unitAmountDecimal) {
            this.billingScheme = billingScheme;
            this.extraParams = extraParams;
            this.tiers = tiers;
            this.tiersMode = tiersMode;
            this.unitAmountDecimal = unitAmountDecimal;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private BillingScheme billingScheme;

            private Map<String, Object> extraParams;

            private List<ContractUpdateParams.Action.AddTerm.PricingOverride.Overwrite.Tier> tiers;

            private TiersMode tiersMode;

            private Object unitAmountDecimal;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractUpdateParams.Action.AddTerm.PricingOverride.Overwrite build() {
              return new ContractUpdateParams.Action.AddTerm.PricingOverride.Overwrite(
                  this.billingScheme,
                  this.extraParams,
                  this.tiers,
                  this.tiersMode,
                  this.unitAmountDecimal);
            }

            /**
             * How the new price calculates the amount. With {@code per_unit}, each unit costs
             * {@code unit_amount_decimal}. With {@code tiered}, the price depends on the quantity,
             * as set in {@code tiers}.
             */
            public Builder setBillingScheme(
                ContractUpdateParams.Action.AddTerm.PricingOverride.Overwrite.BillingScheme
                    billingScheme) {
              this.billingScheme = billingScheme;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.AddTerm.PricingOverride.Overwrite#extraParams} for the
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
             * ContractUpdateParams.Action.AddTerm.PricingOverride.Overwrite#extraParams} for the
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
             * Add an element to `tiers` list. A list is initialized for the first `add/addAll`
             * call, and subsequent calls adds additional elements to the original list. See {@link
             * ContractUpdateParams.Action.AddTerm.PricingOverride.Overwrite#tiers} for the field
             * documentation.
             */
            public Builder addTier(
                ContractUpdateParams.Action.AddTerm.PricingOverride.Overwrite.Tier element) {
              if (this.tiers == null) {
                this.tiers = new ArrayList<>();
              }
              this.tiers.add(element);
              return this;
            }

            /**
             * Add all elements to `tiers` list. A list is initialized for the first `add/addAll`
             * call, and subsequent calls adds additional elements to the original list. See {@link
             * ContractUpdateParams.Action.AddTerm.PricingOverride.Overwrite#tiers} for the field
             * documentation.
             */
            public Builder addAllTier(
                List<ContractUpdateParams.Action.AddTerm.PricingOverride.Overwrite.Tier> elements) {
              if (this.tiers == null) {
                this.tiers = new ArrayList<>();
              }
              this.tiers.addAll(elements);
              return this;
            }

            /**
             * How Stripe uses {@code tiers}: {@code graduated} or {@code volume}. Required when
             * {@code billing_scheme} is {@code tiered}. For more information, see <a
             * href="https://stripe.com/docs/subscriptions/pricing-models/tiered-pricing">tiered
             * pricing</a>.
             */
            public Builder setTiersMode(
                ContractUpdateParams.Action.AddTerm.PricingOverride.Overwrite.TiersMode tiersMode) {
              this.tiersMode = tiersMode;
              return this;
            }

            /**
             * The new price of one unit in the smallest currency unit, as a decimal string. For
             * example, {@code "1500"} in {@code usd} is $15.00 per unit. Must not be negative.
             */
            public Builder setUnitAmountDecimal(BigDecimal unitAmountDecimal) {
              this.unitAmountDecimal = unitAmountDecimal;
              return this;
            }

            /**
             * The new price of one unit in the smallest currency unit, as a decimal string. For
             * example, {@code "1500"} in {@code usd} is $15.00 per unit. Must not be negative.
             */
            public Builder setUnitAmountDecimal(EmptyParam unitAmountDecimal) {
              this.unitAmountDecimal = unitAmountDecimal;
              return this;
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class Tier {
            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /**
             * A fixed amount for the tier in the smallest currency unit, as a decimal string. With
             * {@code graduated}, Stripe adds the flat amount of each tier that the quantity
             * reaches. With {@code volume}, Stripe adds only the flat amount of the selected tier.
             * Must not be negative.
             */
            @SerializedName("flat_amount_decimal")
            Object flatAmountDecimal;

            /**
             * The price of each unit in this tier in the smallest currency unit, as a decimal
             * string. Must not be negative.
             */
            @SerializedName("unit_amount_decimal")
            Object unitAmountDecimal;

            /**
             * The largest quantity in this tier, as a positive whole number. The tier includes this
             * quantity. Leave it out on the last tier, which has no upper limit.
             */
            @SerializedName("up_to")
            @JsonAdapter(StringInt64TypeAdapter.class)
            Long upTo;

            private Tier(
                Map<String, Object> extraParams,
                Object flatAmountDecimal,
                Object unitAmountDecimal,
                Long upTo) {
              this.extraParams = extraParams;
              this.flatAmountDecimal = flatAmountDecimal;
              this.unitAmountDecimal = unitAmountDecimal;
              this.upTo = upTo;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private Map<String, Object> extraParams;

              private Object flatAmountDecimal;

              private Object unitAmountDecimal;

              private Long upTo;

              /** Finalize and obtain parameter instance from this builder. */
              public ContractUpdateParams.Action.AddTerm.PricingOverride.Overwrite.Tier build() {
                return new ContractUpdateParams.Action.AddTerm.PricingOverride.Overwrite.Tier(
                    this.extraParams, this.flatAmountDecimal, this.unitAmountDecimal, this.upTo);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * ContractUpdateParams.Action.AddTerm.PricingOverride.Overwrite.Tier#extraParams} for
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
               * Add all map key/value pairs to `extraParams` map. A map is initialized for the
               * first `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * ContractUpdateParams.Action.AddTerm.PricingOverride.Overwrite.Tier#extraParams} for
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
               * A fixed amount for the tier in the smallest currency unit, as a decimal string.
               * With {@code graduated}, Stripe adds the flat amount of each tier that the quantity
               * reaches. With {@code volume}, Stripe adds only the flat amount of the selected
               * tier. Must not be negative.
               */
              public Builder setFlatAmountDecimal(BigDecimal flatAmountDecimal) {
                this.flatAmountDecimal = flatAmountDecimal;
                return this;
              }

              /**
               * A fixed amount for the tier in the smallest currency unit, as a decimal string.
               * With {@code graduated}, Stripe adds the flat amount of each tier that the quantity
               * reaches. With {@code volume}, Stripe adds only the flat amount of the selected
               * tier. Must not be negative.
               */
              public Builder setFlatAmountDecimal(EmptyParam flatAmountDecimal) {
                this.flatAmountDecimal = flatAmountDecimal;
                return this;
              }

              /**
               * The price of each unit in this tier in the smallest currency unit, as a decimal
               * string. Must not be negative.
               */
              public Builder setUnitAmountDecimal(BigDecimal unitAmountDecimal) {
                this.unitAmountDecimal = unitAmountDecimal;
                return this;
              }

              /**
               * The price of each unit in this tier in the smallest currency unit, as a decimal
               * string. Must not be negative.
               */
              public Builder setUnitAmountDecimal(EmptyParam unitAmountDecimal) {
                this.unitAmountDecimal = unitAmountDecimal;
                return this;
              }

              /**
               * The largest quantity in this tier, as a positive whole number. The tier includes
               * this quantity. Leave it out on the last tier, which has no upper limit.
               */
              public Builder setUpTo(Long upTo) {
                this.upTo = upTo;
                return this;
              }
            }
          }

          public enum BillingScheme implements ApiRequestParams.EnumParam {
            @SerializedName("per_unit")
            PER_UNIT("per_unit"),

            @SerializedName("tiered")
            TIERED("tiered");

            @Getter(onMethod_ = {@Override})
            private final String value;

            BillingScheme(String value) {
              this.value = value;
            }
          }

          public enum TiersMode implements ApiRequestParams.EnumParam {
            @SerializedName("graduated")
            GRADUATED("graduated"),

            @SerializedName("volume")
            VOLUME("volume");

            @Getter(onMethod_ = {@Override})
            private final String value;

            TiersMode(String value) {
              this.value = value;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class StartsAt {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** The start time. Required when {@code type} is {@code timestamp}. */
          @SerializedName("timestamp")
          Instant timestamp;

          /**
           * <strong>Required.</strong> How to set the start time. Use {@code now} to start at the
           * current time, or {@code timestamp} to start at a specific time.
           */
          @SerializedName("type")
          Type type;

          private StartsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
            this.extraParams = extraParams;
            this.timestamp = timestamp;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Instant timestamp;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractUpdateParams.Action.AddTerm.PricingOverride.StartsAt build() {
              return new ContractUpdateParams.Action.AddTerm.PricingOverride.StartsAt(
                  this.extraParams, this.timestamp, this.type);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.AddTerm.PricingOverride.StartsAt#extraParams} for the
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
             * ContractUpdateParams.Action.AddTerm.PricingOverride.StartsAt#extraParams} for the
             * field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** The start time. Required when {@code type} is {@code timestamp}. */
            public Builder setTimestamp(Instant timestamp) {
              this.timestamp = timestamp;
              return this;
            }

            /**
             * <strong>Required.</strong> How to set the start time. Use {@code now} to start at the
             * current time, or {@code timestamp} to start at a specific time.
             */
            public Builder setType(
                ContractUpdateParams.Action.AddTerm.PricingOverride.StartsAt.Type type) {
              this.type = type;
              return this;
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("now")
            NOW("now"),

            @SerializedName("timestamp")
            TIMESTAMP("timestamp");

            @Getter(onMethod_ = {@Override})
            private final String value;

            Type(String value) {
              this.value = value;
            }
          }
        }

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("multiply")
          MULTIPLY("multiply"),

          @SerializedName("overwrite")
          OVERWRITE("overwrite");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Type(String value) {
            this.value = value;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class RecurringPrice {
        /**
         * When the term ends. If you omit it, the term is open-ended and continues until you
         * manually end it or cancel the contract.
         */
        @SerializedName("ends_at")
        EndsAt endsAt;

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
         * <strong>Required.</strong> The ID of a recurring price, for example {@code price_123}.
         * The price sets the amount and the billing interval, such as $20 per seat each month. The
         * price must support the contract's currency. You can't change the price after you create
         * the term. To bill a different price, add a new term and end this one.
         */
        @SerializedName("price")
        Object price;

        /** The number of units, for example {@code "50"} for 50 seats. Defaults to {@code "1"}. */
        @SerializedName("quantity")
        Object quantity;

        /**
         * <strong>Required.</strong> When the term starts. Use {@code now} to start at the current
         * time, or {@code timestamp} to start at a specific time.
         */
        @SerializedName("starts_at")
        StartsAt startsAt;

        private RecurringPrice(
            EndsAt endsAt,
            Map<String, Object> extraParams,
            Object price,
            Object quantity,
            StartsAt startsAt) {
          this.endsAt = endsAt;
          this.extraParams = extraParams;
          this.price = price;
          this.quantity = quantity;
          this.startsAt = startsAt;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private EndsAt endsAt;

          private Map<String, Object> extraParams;

          private Object price;

          private Object quantity;

          private StartsAt startsAt;

          /** Finalize and obtain parameter instance from this builder. */
          public ContractUpdateParams.Action.AddTerm.RecurringPrice build() {
            return new ContractUpdateParams.Action.AddTerm.RecurringPrice(
                this.endsAt, this.extraParams, this.price, this.quantity, this.startsAt);
          }

          /**
           * When the term ends. If you omit it, the term is open-ended and continues until you
           * manually end it or cancel the contract.
           */
          public Builder setEndsAt(
              ContractUpdateParams.Action.AddTerm.RecurringPrice.EndsAt endsAt) {
            this.endsAt = endsAt;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link ContractUpdateParams.Action.AddTerm.RecurringPrice#extraParams} for the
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
           * map. See {@link ContractUpdateParams.Action.AddTerm.RecurringPrice#extraParams} for the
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
           * <strong>Required.</strong> The ID of a recurring price, for example {@code price_123}.
           * The price sets the amount and the billing interval, such as $20 per seat each month.
           * The price must support the contract's currency. You can't change the price after you
           * create the term. To bill a different price, add a new term and end this one.
           */
          public Builder setPrice(String price) {
            this.price = price;
            return this;
          }

          /**
           * <strong>Required.</strong> The ID of a recurring price, for example {@code price_123}.
           * The price sets the amount and the billing interval, such as $20 per seat each month.
           * The price must support the contract's currency. You can't change the price after you
           * create the term. To bill a different price, add a new term and end this one.
           */
          public Builder setPrice(EmptyParam price) {
            this.price = price;
            return this;
          }

          /**
           * The number of units, for example {@code "50"} for 50 seats. Defaults to {@code "1"}.
           */
          public Builder setQuantity(BigDecimal quantity) {
            this.quantity = quantity;
            return this;
          }

          /**
           * The number of units, for example {@code "50"} for 50 seats. Defaults to {@code "1"}.
           */
          public Builder setQuantity(EmptyParam quantity) {
            this.quantity = quantity;
            return this;
          }

          /**
           * <strong>Required.</strong> When the term starts. Use {@code now} to start at the
           * current time, or {@code timestamp} to start at a specific time.
           */
          public Builder setStartsAt(
              ContractUpdateParams.Action.AddTerm.RecurringPrice.StartsAt startsAt) {
            this.startsAt = startsAt;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class EndsAt {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /**
           * The end time. The term stops immediately before this time. Required when {@code type}
           * is {@code timestamp}.
           */
          @SerializedName("timestamp")
          Instant timestamp;

          /**
           * <strong>Required.</strong> How to set the end time. Use {@code timestamp} to end at a
           * specific time, {@code now} to end at the current time, or {@code never} for no end
           * date.
           */
          @SerializedName("type")
          Type type;

          private EndsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
            this.extraParams = extraParams;
            this.timestamp = timestamp;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Instant timestamp;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractUpdateParams.Action.AddTerm.RecurringPrice.EndsAt build() {
              return new ContractUpdateParams.Action.AddTerm.RecurringPrice.EndsAt(
                  this.extraParams, this.timestamp, this.type);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.AddTerm.RecurringPrice.EndsAt#extraParams} for the field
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.AddTerm.RecurringPrice.EndsAt#extraParams} for the field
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
             * The end time. The term stops immediately before this time. Required when {@code type}
             * is {@code timestamp}.
             */
            public Builder setTimestamp(Instant timestamp) {
              this.timestamp = timestamp;
              return this;
            }

            /**
             * <strong>Required.</strong> How to set the end time. Use {@code timestamp} to end at a
             * specific time, {@code now} to end at the current time, or {@code never} for no end
             * date.
             */
            public Builder setType(
                ContractUpdateParams.Action.AddTerm.RecurringPrice.EndsAt.Type type) {
              this.type = type;
              return this;
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("never")
            NEVER("never"),

            @SerializedName("now")
            NOW("now"),

            @SerializedName("timestamp")
            TIMESTAMP("timestamp");

            @Getter(onMethod_ = {@Override})
            private final String value;

            Type(String value) {
              this.value = value;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class StartsAt {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** The start time. Required when {@code type} is {@code timestamp}. */
          @SerializedName("timestamp")
          Instant timestamp;

          /**
           * <strong>Required.</strong> How to set the start time. Use {@code now} to start at the
           * current time, or {@code timestamp} to start at a specific time.
           */
          @SerializedName("type")
          Type type;

          private StartsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
            this.extraParams = extraParams;
            this.timestamp = timestamp;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Instant timestamp;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractUpdateParams.Action.AddTerm.RecurringPrice.StartsAt build() {
              return new ContractUpdateParams.Action.AddTerm.RecurringPrice.StartsAt(
                  this.extraParams, this.timestamp, this.type);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.AddTerm.RecurringPrice.StartsAt#extraParams} for the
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
             * ContractUpdateParams.Action.AddTerm.RecurringPrice.StartsAt#extraParams} for the
             * field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** The start time. Required when {@code type} is {@code timestamp}. */
            public Builder setTimestamp(Instant timestamp) {
              this.timestamp = timestamp;
              return this;
            }

            /**
             * <strong>Required.</strong> How to set the start time. Use {@code now} to start at the
             * current time, or {@code timestamp} to start at a specific time.
             */
            public Builder setType(
                ContractUpdateParams.Action.AddTerm.RecurringPrice.StartsAt.Type type) {
              this.type = type;
              return this;
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("now")
            NOW("now"),

            @SerializedName("timestamp")
            TIMESTAMP("timestamp");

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
      public static class ScheduledFee {
        /**
         * <strong>Required.</strong> The payments of the fee, with the amount and bill time of
         * each.
         */
        @SerializedName("bill_schedule")
        BillSchedule billSchedule;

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
         * <strong>Required.</strong> The ID of the product to bill, for example {@code prod_123}.
         * You can't change the product after you create the term.
         */
        @SerializedName("product")
        Object product;

        /**
         * The period that the fee pays for, for example the year of onboarding support that a setup
         * fee covers. Stripe shows this period on the invoice and uses it for revenue recognition.
         */
        @SerializedName("service_period")
        ServicePeriod servicePeriod;

        private ScheduledFee(
            BillSchedule billSchedule,
            Map<String, Object> extraParams,
            Object product,
            ServicePeriod servicePeriod) {
          this.billSchedule = billSchedule;
          this.extraParams = extraParams;
          this.product = product;
          this.servicePeriod = servicePeriod;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private BillSchedule billSchedule;

          private Map<String, Object> extraParams;

          private Object product;

          private ServicePeriod servicePeriod;

          /** Finalize and obtain parameter instance from this builder. */
          public ContractUpdateParams.Action.AddTerm.ScheduledFee build() {
            return new ContractUpdateParams.Action.AddTerm.ScheduledFee(
                this.billSchedule, this.extraParams, this.product, this.servicePeriod);
          }

          /**
           * <strong>Required.</strong> The payments of the fee, with the amount and bill time of
           * each.
           */
          public Builder setBillSchedule(
              ContractUpdateParams.Action.AddTerm.ScheduledFee.BillSchedule billSchedule) {
            this.billSchedule = billSchedule;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link ContractUpdateParams.Action.AddTerm.ScheduledFee#extraParams} for the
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
           * map. See {@link ContractUpdateParams.Action.AddTerm.ScheduledFee#extraParams} for the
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
           * <strong>Required.</strong> The ID of the product to bill, for example {@code prod_123}.
           * You can't change the product after you create the term.
           */
          public Builder setProduct(String product) {
            this.product = product;
            return this;
          }

          /**
           * <strong>Required.</strong> The ID of the product to bill, for example {@code prod_123}.
           * You can't change the product after you create the term.
           */
          public Builder setProduct(EmptyParam product) {
            this.product = product;
            return this;
          }

          /**
           * The period that the fee pays for, for example the year of onboarding support that a
           * setup fee covers. Stripe shows this period on the invoice and uses it for revenue
           * recognition.
           */
          public Builder setServicePeriod(
              ContractUpdateParams.Action.AddTerm.ScheduledFee.ServicePeriod servicePeriod) {
            this.servicePeriod = servicePeriod;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class BillSchedule {
          /** The payments, from 1 to 10. Each payment has an amount and a bill time. */
          @SerializedName("custom")
          List<ContractUpdateParams.Action.AddTerm.ScheduledFee.BillSchedule.Custom> custom;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /**
           * <strong>Required.</strong> The kind of schedule. Use {@code custom} and list each
           * payment in {@code custom}.
           */
          @SerializedName("type")
          Type type;

          private BillSchedule(
              List<ContractUpdateParams.Action.AddTerm.ScheduledFee.BillSchedule.Custom> custom,
              Map<String, Object> extraParams,
              Type type) {
            this.custom = custom;
            this.extraParams = extraParams;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private List<ContractUpdateParams.Action.AddTerm.ScheduledFee.BillSchedule.Custom>
                custom;

            private Map<String, Object> extraParams;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractUpdateParams.Action.AddTerm.ScheduledFee.BillSchedule build() {
              return new ContractUpdateParams.Action.AddTerm.ScheduledFee.BillSchedule(
                  this.custom, this.extraParams, this.type);
            }

            /**
             * Add an element to `custom` list. A list is initialized for the first `add/addAll`
             * call, and subsequent calls adds additional elements to the original list. See {@link
             * ContractUpdateParams.Action.AddTerm.ScheduledFee.BillSchedule#custom} for the field
             * documentation.
             */
            public Builder addCustom(
                ContractUpdateParams.Action.AddTerm.ScheduledFee.BillSchedule.Custom element) {
              if (this.custom == null) {
                this.custom = new ArrayList<>();
              }
              this.custom.add(element);
              return this;
            }

            /**
             * Add all elements to `custom` list. A list is initialized for the first `add/addAll`
             * call, and subsequent calls adds additional elements to the original list. See {@link
             * ContractUpdateParams.Action.AddTerm.ScheduledFee.BillSchedule#custom} for the field
             * documentation.
             */
            public Builder addAllCustom(
                List<ContractUpdateParams.Action.AddTerm.ScheduledFee.BillSchedule.Custom>
                    elements) {
              if (this.custom == null) {
                this.custom = new ArrayList<>();
              }
              this.custom.addAll(elements);
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.AddTerm.ScheduledFee.BillSchedule#extraParams} for the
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
             * ContractUpdateParams.Action.AddTerm.ScheduledFee.BillSchedule#extraParams} for the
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
             * <strong>Required.</strong> The kind of schedule. Use {@code custom} and list each
             * payment in {@code custom}.
             */
            public Builder setType(
                ContractUpdateParams.Action.AddTerm.ScheduledFee.BillSchedule.Type type) {
              this.type = type;
              return this;
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class Custom {
            /**
             * <strong>Required.</strong> When Stripe bills this payment. Use type {@code now} to
             * bill at the current time, or provide a specific timestamp. Stripe sets the time once
             * per request, so a retry with the same idempotency key keeps the same time.
             */
            @SerializedName("bill_at")
            BillAt billAt;

            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /**
             * The number of units, as a decimal string. Must be greater than zero. Defaults to
             * {@code "1"}.
             */
            @SerializedName("quantity")
            Object quantity;

            /**
             * <strong>Required.</strong> The price of one unit in the smallest currency unit, as a
             * decimal string. For example, {@code "250000"} in {@code usd} is $2,500.00. Must be
             * greater than zero.
             */
            @SerializedName("unit_amount_decimal")
            Object unitAmountDecimal;

            private Custom(
                BillAt billAt,
                Map<String, Object> extraParams,
                Object quantity,
                Object unitAmountDecimal) {
              this.billAt = billAt;
              this.extraParams = extraParams;
              this.quantity = quantity;
              this.unitAmountDecimal = unitAmountDecimal;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private BillAt billAt;

              private Map<String, Object> extraParams;

              private Object quantity;

              private Object unitAmountDecimal;

              /** Finalize and obtain parameter instance from this builder. */
              public ContractUpdateParams.Action.AddTerm.ScheduledFee.BillSchedule.Custom build() {
                return new ContractUpdateParams.Action.AddTerm.ScheduledFee.BillSchedule.Custom(
                    this.billAt, this.extraParams, this.quantity, this.unitAmountDecimal);
              }

              /**
               * <strong>Required.</strong> When Stripe bills this payment. Use type {@code now} to
               * bill at the current time, or provide a specific timestamp. Stripe sets the time
               * once per request, so a retry with the same idempotency key keeps the same time.
               */
              public Builder setBillAt(
                  ContractUpdateParams.Action.AddTerm.ScheduledFee.BillSchedule.Custom.BillAt
                      billAt) {
                this.billAt = billAt;
                return this;
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * ContractUpdateParams.Action.AddTerm.ScheduledFee.BillSchedule.Custom#extraParams}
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
               * ContractUpdateParams.Action.AddTerm.ScheduledFee.BillSchedule.Custom#extraParams}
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
               * The number of units, as a decimal string. Must be greater than zero. Defaults to
               * {@code "1"}.
               */
              public Builder setQuantity(BigDecimal quantity) {
                this.quantity = quantity;
                return this;
              }

              /**
               * The number of units, as a decimal string. Must be greater than zero. Defaults to
               * {@code "1"}.
               */
              public Builder setQuantity(EmptyParam quantity) {
                this.quantity = quantity;
                return this;
              }

              /**
               * <strong>Required.</strong> The price of one unit in the smallest currency unit, as
               * a decimal string. For example, {@code "250000"} in {@code usd} is $2,500.00. Must
               * be greater than zero.
               */
              public Builder setUnitAmountDecimal(BigDecimal unitAmountDecimal) {
                this.unitAmountDecimal = unitAmountDecimal;
                return this;
              }

              /**
               * <strong>Required.</strong> The price of one unit in the smallest currency unit, as
               * a decimal string. For example, {@code "250000"} in {@code usd} is $2,500.00. Must
               * be greater than zero.
               */
              public Builder setUnitAmountDecimal(EmptyParam unitAmountDecimal) {
                this.unitAmountDecimal = unitAmountDecimal;
                return this;
              }
            }

            @Getter
            @EqualsAndHashCode(callSuper = false)
            public static class BillAt {
              /**
               * Map of extra parameters for custom features not available in this client library.
               * The content in this map is not serialized under this field's
               * {@code @SerializedName} value. Instead, each key/value pair is serialized as if the
               * key is a root-level field (serialized) name in this param object. Effectively, this
               * map is flattened to its parent instance.
               */
              @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
              Map<String, Object> extraParams;

              /**
               * The timestamp at which the entry should be billed. Required if {@code type} is
               * {@code timestamp}.
               */
              @SerializedName("timestamp")
              Instant timestamp;

              /**
               * <strong>Required.</strong> How to set the bill time. Use {@code now} to bill at the
               * current time, or {@code timestamp} to bill at a specific time.
               */
              @SerializedName("type")
              Type type;

              private BillAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
                this.extraParams = extraParams;
                this.timestamp = timestamp;
                this.type = type;
              }

              public static Builder builder() {
                return new Builder();
              }

              public static class Builder {
                private Map<String, Object> extraParams;

                private Instant timestamp;

                private Type type;

                /** Finalize and obtain parameter instance from this builder. */
                public ContractUpdateParams.Action.AddTerm.ScheduledFee.BillSchedule.Custom.BillAt
                    build() {
                  return new ContractUpdateParams.Action.AddTerm.ScheduledFee.BillSchedule.Custom
                      .BillAt(this.extraParams, this.timestamp, this.type);
                }

                /**
                 * Add a key/value pair to `extraParams` map. A map is initialized for the first
                 * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                 * original map. See {@link
                 * ContractUpdateParams.Action.AddTerm.ScheduledFee.BillSchedule.Custom.BillAt#extraParams}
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
                 * ContractUpdateParams.Action.AddTerm.ScheduledFee.BillSchedule.Custom.BillAt#extraParams}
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
                 * The timestamp at which the entry should be billed. Required if {@code type} is
                 * {@code timestamp}.
                 */
                public Builder setTimestamp(Instant timestamp) {
                  this.timestamp = timestamp;
                  return this;
                }

                /**
                 * <strong>Required.</strong> How to set the bill time. Use {@code now} to bill at
                 * the current time, or {@code timestamp} to bill at a specific time.
                 */
                public Builder setType(
                    ContractUpdateParams.Action.AddTerm.ScheduledFee.BillSchedule.Custom.BillAt.Type
                        type) {
                  this.type = type;
                  return this;
                }
              }

              public enum Type implements ApiRequestParams.EnumParam {
                @SerializedName("now")
                NOW("now"),

                @SerializedName("timestamp")
                TIMESTAMP("timestamp");

                @Getter(onMethod_ = {@Override})
                private final String value;

                Type(String value) {
                  this.value = value;
                }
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
        public static class ServicePeriod {
          /**
           * <strong>Required.</strong> The exclusive end of the service period. Must be after
           * {@code starts_at}.
           */
          @SerializedName("ends_at")
          EndsAt endsAt;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> The inclusive start of the service period. */
          @SerializedName("starts_at")
          StartsAt startsAt;

          private ServicePeriod(EndsAt endsAt, Map<String, Object> extraParams, StartsAt startsAt) {
            this.endsAt = endsAt;
            this.extraParams = extraParams;
            this.startsAt = startsAt;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private EndsAt endsAt;

            private Map<String, Object> extraParams;

            private StartsAt startsAt;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractUpdateParams.Action.AddTerm.ScheduledFee.ServicePeriod build() {
              return new ContractUpdateParams.Action.AddTerm.ScheduledFee.ServicePeriod(
                  this.endsAt, this.extraParams, this.startsAt);
            }

            /**
             * <strong>Required.</strong> The exclusive end of the service period. Must be after
             * {@code starts_at}.
             */
            public Builder setEndsAt(
                ContractUpdateParams.Action.AddTerm.ScheduledFee.ServicePeriod.EndsAt endsAt) {
              this.endsAt = endsAt;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.AddTerm.ScheduledFee.ServicePeriod#extraParams} for the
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
             * ContractUpdateParams.Action.AddTerm.ScheduledFee.ServicePeriod#extraParams} for the
             * field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> The inclusive start of the service period. */
            public Builder setStartsAt(
                ContractUpdateParams.Action.AddTerm.ScheduledFee.ServicePeriod.StartsAt startsAt) {
              this.startsAt = startsAt;
              return this;
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class EndsAt {
            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /** The start time. Required when {@code type} is {@code timestamp}. */
            @SerializedName("timestamp")
            Instant timestamp;

            /**
             * <strong>Required.</strong> How to set the start time. Use {@code now} to start at the
             * current time, or {@code timestamp} to start at a specific time.
             */
            @SerializedName("type")
            Type type;

            private EndsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
              this.extraParams = extraParams;
              this.timestamp = timestamp;
              this.type = type;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private Map<String, Object> extraParams;

              private Instant timestamp;

              private Type type;

              /** Finalize and obtain parameter instance from this builder. */
              public ContractUpdateParams.Action.AddTerm.ScheduledFee.ServicePeriod.EndsAt build() {
                return new ContractUpdateParams.Action.AddTerm.ScheduledFee.ServicePeriod.EndsAt(
                    this.extraParams, this.timestamp, this.type);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * ContractUpdateParams.Action.AddTerm.ScheduledFee.ServicePeriod.EndsAt#extraParams}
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
               * ContractUpdateParams.Action.AddTerm.ScheduledFee.ServicePeriod.EndsAt#extraParams}
               * for the field documentation.
               */
              public Builder putAllExtraParam(Map<String, Object> map) {
                if (this.extraParams == null) {
                  this.extraParams = new HashMap<>();
                }
                this.extraParams.putAll(map);
                return this;
              }

              /** The start time. Required when {@code type} is {@code timestamp}. */
              public Builder setTimestamp(Instant timestamp) {
                this.timestamp = timestamp;
                return this;
              }

              /**
               * <strong>Required.</strong> How to set the start time. Use {@code now} to start at
               * the current time, or {@code timestamp} to start at a specific time.
               */
              public Builder setType(
                  ContractUpdateParams.Action.AddTerm.ScheduledFee.ServicePeriod.EndsAt.Type type) {
                this.type = type;
                return this;
              }
            }

            public enum Type implements ApiRequestParams.EnumParam {
              @SerializedName("now")
              NOW("now"),

              @SerializedName("timestamp")
              TIMESTAMP("timestamp");

              @Getter(onMethod_ = {@Override})
              private final String value;

              Type(String value) {
                this.value = value;
              }
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class StartsAt {
            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /** The start time. Required when {@code type} is {@code timestamp}. */
            @SerializedName("timestamp")
            Instant timestamp;

            /**
             * <strong>Required.</strong> How to set the start time. Use {@code now} to start at the
             * current time, or {@code timestamp} to start at a specific time.
             */
            @SerializedName("type")
            Type type;

            private StartsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
              this.extraParams = extraParams;
              this.timestamp = timestamp;
              this.type = type;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private Map<String, Object> extraParams;

              private Instant timestamp;

              private Type type;

              /** Finalize and obtain parameter instance from this builder. */
              public ContractUpdateParams.Action.AddTerm.ScheduledFee.ServicePeriod.StartsAt
                  build() {
                return new ContractUpdateParams.Action.AddTerm.ScheduledFee.ServicePeriod.StartsAt(
                    this.extraParams, this.timestamp, this.type);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * ContractUpdateParams.Action.AddTerm.ScheduledFee.ServicePeriod.StartsAt#extraParams}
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
               * ContractUpdateParams.Action.AddTerm.ScheduledFee.ServicePeriod.StartsAt#extraParams}
               * for the field documentation.
               */
              public Builder putAllExtraParam(Map<String, Object> map) {
                if (this.extraParams == null) {
                  this.extraParams = new HashMap<>();
                }
                this.extraParams.putAll(map);
                return this;
              }

              /** The start time. Required when {@code type} is {@code timestamp}. */
              public Builder setTimestamp(Instant timestamp) {
                this.timestamp = timestamp;
                return this;
              }

              /**
               * <strong>Required.</strong> How to set the start time. Use {@code now} to start at
               * the current time, or {@code timestamp} to start at a specific time.
               */
              public Builder setType(
                  ContractUpdateParams.Action.AddTerm.ScheduledFee.ServicePeriod.StartsAt.Type
                      type) {
                this.type = type;
                return this;
              }
            }

            public enum Type implements ApiRequestParams.EnumParam {
              @SerializedName("now")
              NOW("now"),

              @SerializedName("timestamp")
              TIMESTAMP("timestamp");

              @Getter(onMethod_ = {@Override})
              private final String value;

              Type(String value) {
                this.value = value;
              }
            }
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class TimeCommitment {
        /** When the commitment ends. Omission means no end. */
        @SerializedName("ends_at")
        EndsAt endsAt;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** Required when {@code type} is {@code notice_period}. */
        @SerializedName("notice_period")
        NoticePeriod noticePeriod;

        /** Required when {@code type} is {@code recurring_interval}. */
        @SerializedName("recurring_interval")
        RecurringInterval recurringInterval;

        /** <strong>Required.</strong> When the commitment starts. */
        @SerializedName("starts_at")
        StartsAt startsAt;

        /** <strong>Required.</strong> The type of cancellation restriction to impose. */
        @SerializedName("type")
        Type type;

        private TimeCommitment(
            EndsAt endsAt,
            Map<String, Object> extraParams,
            NoticePeriod noticePeriod,
            RecurringInterval recurringInterval,
            StartsAt startsAt,
            Type type) {
          this.endsAt = endsAt;
          this.extraParams = extraParams;
          this.noticePeriod = noticePeriod;
          this.recurringInterval = recurringInterval;
          this.startsAt = startsAt;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private EndsAt endsAt;

          private Map<String, Object> extraParams;

          private NoticePeriod noticePeriod;

          private RecurringInterval recurringInterval;

          private StartsAt startsAt;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public ContractUpdateParams.Action.AddTerm.TimeCommitment build() {
            return new ContractUpdateParams.Action.AddTerm.TimeCommitment(
                this.endsAt,
                this.extraParams,
                this.noticePeriod,
                this.recurringInterval,
                this.startsAt,
                this.type);
          }

          /** When the commitment ends. Omission means no end. */
          public Builder setEndsAt(
              ContractUpdateParams.Action.AddTerm.TimeCommitment.EndsAt endsAt) {
            this.endsAt = endsAt;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link ContractUpdateParams.Action.AddTerm.TimeCommitment#extraParams} for the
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
           * map. See {@link ContractUpdateParams.Action.AddTerm.TimeCommitment#extraParams} for the
           * field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** Required when {@code type} is {@code notice_period}. */
          public Builder setNoticePeriod(
              ContractUpdateParams.Action.AddTerm.TimeCommitment.NoticePeriod noticePeriod) {
            this.noticePeriod = noticePeriod;
            return this;
          }

          /** Required when {@code type} is {@code recurring_interval}. */
          public Builder setRecurringInterval(
              ContractUpdateParams.Action.AddTerm.TimeCommitment.RecurringInterval
                  recurringInterval) {
            this.recurringInterval = recurringInterval;
            return this;
          }

          /** <strong>Required.</strong> When the commitment starts. */
          public Builder setStartsAt(
              ContractUpdateParams.Action.AddTerm.TimeCommitment.StartsAt startsAt) {
            this.startsAt = startsAt;
            return this;
          }

          /** <strong>Required.</strong> The type of cancellation restriction to impose. */
          public Builder setType(ContractUpdateParams.Action.AddTerm.TimeCommitment.Type type) {
            this.type = type;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class EndsAt {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** The end timestamp. Required only when {@code type} is {@code timestamp}. */
          @SerializedName("timestamp")
          Instant timestamp;

          /** <strong>Required.</strong> The type of {@code ends_at}. */
          @SerializedName("type")
          Type type;

          private EndsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
            this.extraParams = extraParams;
            this.timestamp = timestamp;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Instant timestamp;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractUpdateParams.Action.AddTerm.TimeCommitment.EndsAt build() {
              return new ContractUpdateParams.Action.AddTerm.TimeCommitment.EndsAt(
                  this.extraParams, this.timestamp, this.type);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.AddTerm.TimeCommitment.EndsAt#extraParams} for the field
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.AddTerm.TimeCommitment.EndsAt#extraParams} for the field
             * documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** The end timestamp. Required only when {@code type} is {@code timestamp}. */
            public Builder setTimestamp(Instant timestamp) {
              this.timestamp = timestamp;
              return this;
            }

            /** <strong>Required.</strong> The type of {@code ends_at}. */
            public Builder setType(
                ContractUpdateParams.Action.AddTerm.TimeCommitment.EndsAt.Type type) {
              this.type = type;
              return this;
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("never")
            NEVER("never"),

            @SerializedName("timestamp")
            TIMESTAMP("timestamp");

            @Getter(onMethod_ = {@Override})
            private final String value;

            Type(String value) {
              this.value = value;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class NoticePeriod {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> The interval type of notice period commitment. */
          @SerializedName("interval")
          Interval interval;

          /** The number of intervals in the notice period. Defaults to 1 when omitted. */
          @SerializedName("interval_count")
          Long intervalCount;

          private NoticePeriod(
              Map<String, Object> extraParams, Interval interval, Long intervalCount) {
            this.extraParams = extraParams;
            this.interval = interval;
            this.intervalCount = intervalCount;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Interval interval;

            private Long intervalCount;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractUpdateParams.Action.AddTerm.TimeCommitment.NoticePeriod build() {
              return new ContractUpdateParams.Action.AddTerm.TimeCommitment.NoticePeriod(
                  this.extraParams, this.interval, this.intervalCount);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.AddTerm.TimeCommitment.NoticePeriod#extraParams} for the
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
             * ContractUpdateParams.Action.AddTerm.TimeCommitment.NoticePeriod#extraParams} for the
             * field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> The interval type of notice period commitment. */
            public Builder setInterval(
                ContractUpdateParams.Action.AddTerm.TimeCommitment.NoticePeriod.Interval interval) {
              this.interval = interval;
              return this;
            }

            /** The number of intervals in the notice period. Defaults to 1 when omitted. */
            public Builder setIntervalCount(Long intervalCount) {
              this.intervalCount = intervalCount;
              return this;
            }
          }

          public enum Interval implements ApiRequestParams.EnumParam {
            @SerializedName("day")
            DAY("day"),

            @SerializedName("month")
            MONTH("month"),

            @SerializedName("week")
            WEEK("week"),

            @SerializedName("year")
            YEAR("year");

            @Getter(onMethod_ = {@Override})
            private final String value;

            Interval(String value) {
              this.value = value;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class RecurringInterval {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> The interval type of recurring interval commitment. */
          @SerializedName("interval")
          Interval interval;

          /** The number of intervals in the recurring interval. Defaults to 1 when omitted. */
          @SerializedName("interval_count")
          Long intervalCount;

          private RecurringInterval(
              Map<String, Object> extraParams, Interval interval, Long intervalCount) {
            this.extraParams = extraParams;
            this.interval = interval;
            this.intervalCount = intervalCount;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Interval interval;

            private Long intervalCount;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractUpdateParams.Action.AddTerm.TimeCommitment.RecurringInterval build() {
              return new ContractUpdateParams.Action.AddTerm.TimeCommitment.RecurringInterval(
                  this.extraParams, this.interval, this.intervalCount);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.AddTerm.TimeCommitment.RecurringInterval#extraParams} for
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
             * ContractUpdateParams.Action.AddTerm.TimeCommitment.RecurringInterval#extraParams} for
             * the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> The interval type of recurring interval commitment. */
            public Builder setInterval(
                ContractUpdateParams.Action.AddTerm.TimeCommitment.RecurringInterval.Interval
                    interval) {
              this.interval = interval;
              return this;
            }

            /** The number of intervals in the recurring interval. Defaults to 1 when omitted. */
            public Builder setIntervalCount(Long intervalCount) {
              this.intervalCount = intervalCount;
              return this;
            }
          }

          public enum Interval implements ApiRequestParams.EnumParam {
            @SerializedName("day")
            DAY("day"),

            @SerializedName("month")
            MONTH("month"),

            @SerializedName("week")
            WEEK("week"),

            @SerializedName("year")
            YEAR("year");

            @Getter(onMethod_ = {@Override})
            private final String value;

            Interval(String value) {
              this.value = value;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class StartsAt {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** The start timestamp. Required only when {@code type} is {@code timestamp}. */
          @SerializedName("timestamp")
          Instant timestamp;

          /** <strong>Required.</strong> The type of {@code starts_at}. */
          @SerializedName("type")
          Type type;

          private StartsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
            this.extraParams = extraParams;
            this.timestamp = timestamp;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Instant timestamp;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractUpdateParams.Action.AddTerm.TimeCommitment.StartsAt build() {
              return new ContractUpdateParams.Action.AddTerm.TimeCommitment.StartsAt(
                  this.extraParams, this.timestamp, this.type);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.AddTerm.TimeCommitment.StartsAt#extraParams} for the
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
             * ContractUpdateParams.Action.AddTerm.TimeCommitment.StartsAt#extraParams} for the
             * field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** The start timestamp. Required only when {@code type} is {@code timestamp}. */
            public Builder setTimestamp(Instant timestamp) {
              this.timestamp = timestamp;
              return this;
            }

            /** <strong>Required.</strong> The type of {@code starts_at}. */
            public Builder setType(
                ContractUpdateParams.Action.AddTerm.TimeCommitment.StartsAt.Type type) {
              this.type = type;
              return this;
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("activation")
            ACTIVATION("activation"),

            @SerializedName("now")
            NOW("now"),

            @SerializedName("timestamp")
            TIMESTAMP("timestamp");

            @Getter(onMethod_ = {@Override})
            private final String value;

            Type(String value) {
              this.value = value;
            }
          }
        }

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("billing_period")
          BILLING_PERIOD("billing_period"),

          @SerializedName("full_term")
          FULL_TERM("full_term"),

          @SerializedName("notice_period")
          NOTICE_PERIOD("notice_period"),

          @SerializedName("recurring_interval")
          RECURRING_INTERVAL("recurring_interval");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Type(String value) {
            this.value = value;
          }
        }
      }

      public enum Type implements ApiRequestParams.EnumParam {
        @SerializedName("pricing_override")
        PRICING_OVERRIDE("pricing_override"),

        @SerializedName("recurring_price")
        RECURRING_PRICE("recurring_price"),

        @SerializedName("scheduled_fee")
        SCHEDULED_FEE("scheduled_fee"),

        @SerializedName("time_commitment")
        TIME_COMMITMENT("time_commitment");

        @Getter(onMethod_ = {@Override})
        private final String value;

        Type(String value) {
          this.value = value;
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class RemoveTerm {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * <strong>Required.</strong> The term to remove, by ID or {@code lookup_key}. On a {@code
       * draft} contract, you can remove any {@code recurring_price}, {@code pricing_override}, or
       * {@code scheduled_fee} term. On an {@code active} contract, you can remove a {@code
       * recurring_price} or {@code pricing_override} term only before it starts, and a {@code
       * scheduled_fee} term only before its first bill time.
       */
      @SerializedName("term")
      Term term;

      private RemoveTerm(Map<String, Object> extraParams, Term term) {
        this.extraParams = extraParams;
        this.term = term;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private Term term;

        /** Finalize and obtain parameter instance from this builder. */
        public ContractUpdateParams.Action.RemoveTerm build() {
          return new ContractUpdateParams.Action.RemoveTerm(this.extraParams, this.term);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link ContractUpdateParams.Action.RemoveTerm#extraParams} for the field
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
         * map. See {@link ContractUpdateParams.Action.RemoveTerm#extraParams} for the field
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
         * <strong>Required.</strong> The term to remove, by ID or {@code lookup_key}. On a {@code
         * draft} contract, you can remove any {@code recurring_price}, {@code pricing_override}, or
         * {@code scheduled_fee} term. On an {@code active} contract, you can remove a {@code
         * recurring_price} or {@code pricing_override} term only before it starts, and a {@code
         * scheduled_fee} term only before its first bill time.
         */
        public Builder setTerm(ContractUpdateParams.Action.RemoveTerm.Term term) {
          this.term = term;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Term {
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
         * The ID of the term, for example {@code ctrm_123}. Required when {@code type} is {@code
         * id}.
         */
        @SerializedName("id")
        Object id;

        /**
         * The {@code lookup_key} of the term, for example {@code seats}. Required when {@code type}
         * is {@code lookup_key}.
         */
        @SerializedName("lookup_key")
        Object lookupKey;

        /**
         * <strong>Required.</strong> How you identify the term: {@code id} or {@code lookup_key}.
         */
        @SerializedName("type")
        Type type;

        private Term(Map<String, Object> extraParams, Object id, Object lookupKey, Type type) {
          this.extraParams = extraParams;
          this.id = id;
          this.lookupKey = lookupKey;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private Object id;

          private Object lookupKey;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public ContractUpdateParams.Action.RemoveTerm.Term build() {
            return new ContractUpdateParams.Action.RemoveTerm.Term(
                this.extraParams, this.id, this.lookupKey, this.type);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link ContractUpdateParams.Action.RemoveTerm.Term#extraParams} for the field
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
           * map. See {@link ContractUpdateParams.Action.RemoveTerm.Term#extraParams} for the field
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
           * The ID of the term, for example {@code ctrm_123}. Required when {@code type} is {@code
           * id}.
           */
          public Builder setId(String id) {
            this.id = id;
            return this;
          }

          /**
           * The ID of the term, for example {@code ctrm_123}. Required when {@code type} is {@code
           * id}.
           */
          public Builder setId(EmptyParam id) {
            this.id = id;
            return this;
          }

          /**
           * The {@code lookup_key} of the term, for example {@code seats}. Required when {@code
           * type} is {@code lookup_key}.
           */
          public Builder setLookupKey(String lookupKey) {
            this.lookupKey = lookupKey;
            return this;
          }

          /**
           * The {@code lookup_key} of the term, for example {@code seats}. Required when {@code
           * type} is {@code lookup_key}.
           */
          public Builder setLookupKey(EmptyParam lookupKey) {
            this.lookupKey = lookupKey;
            return this;
          }

          /**
           * <strong>Required.</strong> How you identify the term: {@code id} or {@code lookup_key}.
           */
          public Builder setType(ContractUpdateParams.Action.RemoveTerm.Term.Type type) {
            this.type = type;
            return this;
          }
        }

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("id")
          ID("id"),

          @SerializedName("lookup_key")
          LOOKUP_KEY("lookup_key");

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
    public static class UpdateTerm {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * Set of <a href="https://stripe.com/docs/api/metadata">key-value pairs</a> that you can
       * attach to an object. To remove a key, set its value to {@code null}. Omitted keys stay
       * unchanged.
       */
      @SerializedName("metadata")
      Map<String, Object> metadata;

      /**
       * Changes to a {@code pricing_override} term. You can change only its dates. To change the
       * price, criteria, or priority of an override that hasn't started, remove it and add a new
       * one. For an override that has started, set its {@code ends_at} to {@code {type: "now"}} and
       * add a new override.
       */
      @SerializedName("pricing_override")
      PricingOverride pricingOverride;

      /** Changes to a {@code recurring_price} term. */
      @SerializedName("recurring_price")
      RecurringPrice recurringPrice;

      /** Changes to a {@code scheduled_fee} term. */
      @SerializedName("scheduled_fee")
      ScheduledFee scheduledFee;

      /** <strong>Required.</strong> The term to update, by ID or {@code lookup_key}. */
      @SerializedName("term")
      Term term;

      /** Must match the existing term's type. The time commitment type is immutable. */
      @SerializedName("time_commitment")
      TimeCommitment timeCommitment;

      private UpdateTerm(
          Map<String, Object> extraParams,
          Map<String, Object> metadata,
          PricingOverride pricingOverride,
          RecurringPrice recurringPrice,
          ScheduledFee scheduledFee,
          Term term,
          TimeCommitment timeCommitment) {
        this.extraParams = extraParams;
        this.metadata = metadata;
        this.pricingOverride = pricingOverride;
        this.recurringPrice = recurringPrice;
        this.scheduledFee = scheduledFee;
        this.term = term;
        this.timeCommitment = timeCommitment;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private Map<String, Object> metadata;

        private PricingOverride pricingOverride;

        private RecurringPrice recurringPrice;

        private ScheduledFee scheduledFee;

        private Term term;

        private TimeCommitment timeCommitment;

        /** Finalize and obtain parameter instance from this builder. */
        public ContractUpdateParams.Action.UpdateTerm build() {
          return new ContractUpdateParams.Action.UpdateTerm(
              this.extraParams,
              this.metadata,
              this.pricingOverride,
              this.recurringPrice,
              this.scheduledFee,
              this.term,
              this.timeCommitment);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link ContractUpdateParams.Action.UpdateTerm#extraParams} for the field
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
         * map. See {@link ContractUpdateParams.Action.UpdateTerm#extraParams} for the field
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
         * Add a key/value pair to `metadata` map. A map is initialized for the first `put/putAll`
         * call, and subsequent calls add additional key/value pairs to the original map. See {@link
         * ContractUpdateParams.Action.UpdateTerm#metadata} for the field documentation.
         */
        public Builder putMetadata(String key, String value) {
          if (this.metadata == null) {
            this.metadata = new HashMap<>();
          }
          this.metadata.put(key, value);
          return this;
        }

        /**
         * Add a key/value pair to `metadata` map. A map is initialized for the first `put/putAll`
         * call, and subsequent calls add additional key/value pairs to the original map. See {@link
         * ContractUpdateParams.Action.UpdateTerm#metadata} for the field documentation.
         */
        public Builder putMetadata(String key, EmptyParam value) {
          if (this.metadata == null) {
            this.metadata = new HashMap<>();
          }
          this.metadata.put(key, value);
          return this;
        }

        /**
         * Add all map key/value pairs to `metadata` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. Map values can only be one of the following types: `String`, `EmptyParam`. See
         * {@link ContractUpdateParams.Action.UpdateTerm#metadata} for the field documentation.
         */
        public Builder putAllMetadata(Map<String, Object> map) {
          if (!map.values().stream()
              .allMatch(v -> v instanceof String || v instanceof EmptyParam)) {
            throw new IllegalArgumentException(
                "All map values must one of the following types: String, EmptyParam");
          }
          if (this.metadata == null) {
            this.metadata = new HashMap<>();
          }
          this.metadata.putAll(map);
          return this;
        }

        /**
         * Changes to a {@code pricing_override} term. You can change only its dates. To change the
         * price, criteria, or priority of an override that hasn't started, remove it and add a new
         * one. For an override that has started, set its {@code ends_at} to {@code {type: "now"}}
         * and add a new override.
         */
        public Builder setPricingOverride(
            ContractUpdateParams.Action.UpdateTerm.PricingOverride pricingOverride) {
          this.pricingOverride = pricingOverride;
          return this;
        }

        /** Changes to a {@code recurring_price} term. */
        public Builder setRecurringPrice(
            ContractUpdateParams.Action.UpdateTerm.RecurringPrice recurringPrice) {
          this.recurringPrice = recurringPrice;
          return this;
        }

        /** Changes to a {@code scheduled_fee} term. */
        public Builder setScheduledFee(
            ContractUpdateParams.Action.UpdateTerm.ScheduledFee scheduledFee) {
          this.scheduledFee = scheduledFee;
          return this;
        }

        /** <strong>Required.</strong> The term to update, by ID or {@code lookup_key}. */
        public Builder setTerm(ContractUpdateParams.Action.UpdateTerm.Term term) {
          this.term = term;
          return this;
        }

        /** Must match the existing term's type. The time commitment type is immutable. */
        public Builder setTimeCommitment(
            ContractUpdateParams.Action.UpdateTerm.TimeCommitment timeCommitment) {
          this.timeCommitment = timeCommitment;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class PricingOverride {
        /**
         * A new end time. For example, use {@code {type: "now"}} to end a pricing override term
         * early, or {@code {type: "never"}} to remove its end date.
         */
        @SerializedName("ends_at")
        EndsAt endsAt;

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
         * A new start time: {@code now} or {@code timestamp}. You can change it only before the
         * override starts.
         */
        @SerializedName("starts_at")
        StartsAt startsAt;

        private PricingOverride(EndsAt endsAt, Map<String, Object> extraParams, StartsAt startsAt) {
          this.endsAt = endsAt;
          this.extraParams = extraParams;
          this.startsAt = startsAt;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private EndsAt endsAt;

          private Map<String, Object> extraParams;

          private StartsAt startsAt;

          /** Finalize and obtain parameter instance from this builder. */
          public ContractUpdateParams.Action.UpdateTerm.PricingOverride build() {
            return new ContractUpdateParams.Action.UpdateTerm.PricingOverride(
                this.endsAt, this.extraParams, this.startsAt);
          }

          /**
           * A new end time. For example, use {@code {type: "now"}} to end a pricing override term
           * early, or {@code {type: "never"}} to remove its end date.
           */
          public Builder setEndsAt(
              ContractUpdateParams.Action.UpdateTerm.PricingOverride.EndsAt endsAt) {
            this.endsAt = endsAt;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link ContractUpdateParams.Action.UpdateTerm.PricingOverride#extraParams} for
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
           * map. See {@link ContractUpdateParams.Action.UpdateTerm.PricingOverride#extraParams} for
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
           * A new start time: {@code now} or {@code timestamp}. You can change it only before the
           * override starts.
           */
          public Builder setStartsAt(
              ContractUpdateParams.Action.UpdateTerm.PricingOverride.StartsAt startsAt) {
            this.startsAt = startsAt;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class EndsAt {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /**
           * The end time. The term stops immediately before this time. Required when {@code type}
           * is {@code timestamp}.
           */
          @SerializedName("timestamp")
          Instant timestamp;

          /**
           * <strong>Required.</strong> How to set the end time. Use {@code timestamp} to end at a
           * specific time, {@code now} to end at the current time, or {@code never} for no end
           * date.
           */
          @SerializedName("type")
          Type type;

          private EndsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
            this.extraParams = extraParams;
            this.timestamp = timestamp;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Instant timestamp;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractUpdateParams.Action.UpdateTerm.PricingOverride.EndsAt build() {
              return new ContractUpdateParams.Action.UpdateTerm.PricingOverride.EndsAt(
                  this.extraParams, this.timestamp, this.type);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.UpdateTerm.PricingOverride.EndsAt#extraParams} for the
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
             * ContractUpdateParams.Action.UpdateTerm.PricingOverride.EndsAt#extraParams} for the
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
             * The end time. The term stops immediately before this time. Required when {@code type}
             * is {@code timestamp}.
             */
            public Builder setTimestamp(Instant timestamp) {
              this.timestamp = timestamp;
              return this;
            }

            /**
             * <strong>Required.</strong> How to set the end time. Use {@code timestamp} to end at a
             * specific time, {@code now} to end at the current time, or {@code never} for no end
             * date.
             */
            public Builder setType(
                ContractUpdateParams.Action.UpdateTerm.PricingOverride.EndsAt.Type type) {
              this.type = type;
              return this;
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("never")
            NEVER("never"),

            @SerializedName("now")
            NOW("now"),

            @SerializedName("timestamp")
            TIMESTAMP("timestamp");

            @Getter(onMethod_ = {@Override})
            private final String value;

            Type(String value) {
              this.value = value;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class StartsAt {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** The start time. Required when {@code type} is {@code timestamp}. */
          @SerializedName("timestamp")
          Instant timestamp;

          /**
           * <strong>Required.</strong> How to set the start time. Use {@code now} to start at the
           * current time, or {@code timestamp} to start at a specific time.
           */
          @SerializedName("type")
          Type type;

          private StartsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
            this.extraParams = extraParams;
            this.timestamp = timestamp;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Instant timestamp;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractUpdateParams.Action.UpdateTerm.PricingOverride.StartsAt build() {
              return new ContractUpdateParams.Action.UpdateTerm.PricingOverride.StartsAt(
                  this.extraParams, this.timestamp, this.type);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.UpdateTerm.PricingOverride.StartsAt#extraParams} for the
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
             * ContractUpdateParams.Action.UpdateTerm.PricingOverride.StartsAt#extraParams} for the
             * field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** The start time. Required when {@code type} is {@code timestamp}. */
            public Builder setTimestamp(Instant timestamp) {
              this.timestamp = timestamp;
              return this;
            }

            /**
             * <strong>Required.</strong> How to set the start time. Use {@code now} to start at the
             * current time, or {@code timestamp} to start at a specific time.
             */
            public Builder setType(
                ContractUpdateParams.Action.UpdateTerm.PricingOverride.StartsAt.Type type) {
              this.type = type;
              return this;
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("now")
            NOW("now"),

            @SerializedName("timestamp")
            TIMESTAMP("timestamp");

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
      public static class RecurringPrice {
        /**
         * A new end time. For example, use {@code {type: "now"}} to end the term at the current
         * time, or {@code {type: "never"}} to remove its end date.
         */
        @SerializedName("ends_at")
        EndsAt endsAt;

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
         * The new number of units, for example {@code "60"} for 60 seats. For a term that has
         * started, the new quantity takes effect at the current time, and Stripe prorates the
         * change. For a term that hasn't started, this changes its starting quantity. You can't
         * change the quantity of a term that has ended.
         */
        @SerializedName("quantity")
        Object quantity;

        /** A new start time. You can change it only before the term starts. */
        @SerializedName("starts_at")
        StartsAt startsAt;

        private RecurringPrice(
            EndsAt endsAt, Map<String, Object> extraParams, Object quantity, StartsAt startsAt) {
          this.endsAt = endsAt;
          this.extraParams = extraParams;
          this.quantity = quantity;
          this.startsAt = startsAt;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private EndsAt endsAt;

          private Map<String, Object> extraParams;

          private Object quantity;

          private StartsAt startsAt;

          /** Finalize and obtain parameter instance from this builder. */
          public ContractUpdateParams.Action.UpdateTerm.RecurringPrice build() {
            return new ContractUpdateParams.Action.UpdateTerm.RecurringPrice(
                this.endsAt, this.extraParams, this.quantity, this.startsAt);
          }

          /**
           * A new end time. For example, use {@code {type: "now"}} to end the term at the current
           * time, or {@code {type: "never"}} to remove its end date.
           */
          public Builder setEndsAt(
              ContractUpdateParams.Action.UpdateTerm.RecurringPrice.EndsAt endsAt) {
            this.endsAt = endsAt;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link ContractUpdateParams.Action.UpdateTerm.RecurringPrice#extraParams} for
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
           * map. See {@link ContractUpdateParams.Action.UpdateTerm.RecurringPrice#extraParams} for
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
           * The new number of units, for example {@code "60"} for 60 seats. For a term that has
           * started, the new quantity takes effect at the current time, and Stripe prorates the
           * change. For a term that hasn't started, this changes its starting quantity. You can't
           * change the quantity of a term that has ended.
           */
          public Builder setQuantity(BigDecimal quantity) {
            this.quantity = quantity;
            return this;
          }

          /**
           * The new number of units, for example {@code "60"} for 60 seats. For a term that has
           * started, the new quantity takes effect at the current time, and Stripe prorates the
           * change. For a term that hasn't started, this changes its starting quantity. You can't
           * change the quantity of a term that has ended.
           */
          public Builder setQuantity(EmptyParam quantity) {
            this.quantity = quantity;
            return this;
          }

          /** A new start time. You can change it only before the term starts. */
          public Builder setStartsAt(
              ContractUpdateParams.Action.UpdateTerm.RecurringPrice.StartsAt startsAt) {
            this.startsAt = startsAt;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class EndsAt {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /**
           * The end time. The term stops immediately before this time. Required when {@code type}
           * is {@code timestamp}.
           */
          @SerializedName("timestamp")
          Instant timestamp;

          /**
           * <strong>Required.</strong> How to set the end time. Use {@code timestamp} to end at a
           * specific time, {@code now} to end at the current time, or {@code never} for no end
           * date.
           */
          @SerializedName("type")
          Type type;

          private EndsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
            this.extraParams = extraParams;
            this.timestamp = timestamp;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Instant timestamp;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractUpdateParams.Action.UpdateTerm.RecurringPrice.EndsAt build() {
              return new ContractUpdateParams.Action.UpdateTerm.RecurringPrice.EndsAt(
                  this.extraParams, this.timestamp, this.type);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.UpdateTerm.RecurringPrice.EndsAt#extraParams} for the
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
             * ContractUpdateParams.Action.UpdateTerm.RecurringPrice.EndsAt#extraParams} for the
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
             * The end time. The term stops immediately before this time. Required when {@code type}
             * is {@code timestamp}.
             */
            public Builder setTimestamp(Instant timestamp) {
              this.timestamp = timestamp;
              return this;
            }

            /**
             * <strong>Required.</strong> How to set the end time. Use {@code timestamp} to end at a
             * specific time, {@code now} to end at the current time, or {@code never} for no end
             * date.
             */
            public Builder setType(
                ContractUpdateParams.Action.UpdateTerm.RecurringPrice.EndsAt.Type type) {
              this.type = type;
              return this;
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("never")
            NEVER("never"),

            @SerializedName("now")
            NOW("now"),

            @SerializedName("timestamp")
            TIMESTAMP("timestamp");

            @Getter(onMethod_ = {@Override})
            private final String value;

            Type(String value) {
              this.value = value;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class StartsAt {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** The start time. Required when {@code type} is {@code timestamp}. */
          @SerializedName("timestamp")
          Instant timestamp;

          /**
           * <strong>Required.</strong> How to set the start time. Use {@code now} to start at the
           * current time, or {@code timestamp} to start at a specific time.
           */
          @SerializedName("type")
          Type type;

          private StartsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
            this.extraParams = extraParams;
            this.timestamp = timestamp;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Instant timestamp;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractUpdateParams.Action.UpdateTerm.RecurringPrice.StartsAt build() {
              return new ContractUpdateParams.Action.UpdateTerm.RecurringPrice.StartsAt(
                  this.extraParams, this.timestamp, this.type);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.UpdateTerm.RecurringPrice.StartsAt#extraParams} for the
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
             * ContractUpdateParams.Action.UpdateTerm.RecurringPrice.StartsAt#extraParams} for the
             * field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** The start time. Required when {@code type} is {@code timestamp}. */
            public Builder setTimestamp(Instant timestamp) {
              this.timestamp = timestamp;
              return this;
            }

            /**
             * <strong>Required.</strong> How to set the start time. Use {@code now} to start at the
             * current time, or {@code timestamp} to start at a specific time.
             */
            public Builder setType(
                ContractUpdateParams.Action.UpdateTerm.RecurringPrice.StartsAt.Type type) {
              this.type = type;
              return this;
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("now")
            NOW("now"),

            @SerializedName("timestamp")
            TIMESTAMP("timestamp");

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
      public static class ScheduledFee {
        /**
         * A new list of the payments that Stripe hasn't billed yet. It replaces all unbilled
         * payments. Payments that Stripe already billed can't change.
         */
        @SerializedName("bill_schedule")
        BillSchedule billSchedule;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** A new service period. */
        @SerializedName("service_period")
        ServicePeriod servicePeriod;

        private ScheduledFee(
            BillSchedule billSchedule,
            Map<String, Object> extraParams,
            ServicePeriod servicePeriod) {
          this.billSchedule = billSchedule;
          this.extraParams = extraParams;
          this.servicePeriod = servicePeriod;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private BillSchedule billSchedule;

          private Map<String, Object> extraParams;

          private ServicePeriod servicePeriod;

          /** Finalize and obtain parameter instance from this builder. */
          public ContractUpdateParams.Action.UpdateTerm.ScheduledFee build() {
            return new ContractUpdateParams.Action.UpdateTerm.ScheduledFee(
                this.billSchedule, this.extraParams, this.servicePeriod);
          }

          /**
           * A new list of the payments that Stripe hasn't billed yet. It replaces all unbilled
           * payments. Payments that Stripe already billed can't change.
           */
          public Builder setBillSchedule(
              ContractUpdateParams.Action.UpdateTerm.ScheduledFee.BillSchedule billSchedule) {
            this.billSchedule = billSchedule;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link ContractUpdateParams.Action.UpdateTerm.ScheduledFee#extraParams} for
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
           * map. See {@link ContractUpdateParams.Action.UpdateTerm.ScheduledFee#extraParams} for
           * the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** A new service period. */
          public Builder setServicePeriod(
              ContractUpdateParams.Action.UpdateTerm.ScheduledFee.ServicePeriod servicePeriod) {
            this.servicePeriod = servicePeriod;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class BillSchedule {
          /**
           * Up to 10 payments that replace all unbilled payments. Payments that Stripe already
           * billed stay unchanged. To cancel all unbilled payments, send an empty list.
           */
          @SerializedName("custom")
          List<ContractUpdateParams.Action.UpdateTerm.ScheduledFee.BillSchedule.Custom> custom;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /**
           * <strong>Required.</strong> The kind of schedule. Use {@code custom} and list each
           * payment in {@code custom}.
           */
          @SerializedName("type")
          Type type;

          private BillSchedule(
              List<ContractUpdateParams.Action.UpdateTerm.ScheduledFee.BillSchedule.Custom> custom,
              Map<String, Object> extraParams,
              Type type) {
            this.custom = custom;
            this.extraParams = extraParams;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private List<ContractUpdateParams.Action.UpdateTerm.ScheduledFee.BillSchedule.Custom>
                custom;

            private Map<String, Object> extraParams;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractUpdateParams.Action.UpdateTerm.ScheduledFee.BillSchedule build() {
              return new ContractUpdateParams.Action.UpdateTerm.ScheduledFee.BillSchedule(
                  this.custom, this.extraParams, this.type);
            }

            /**
             * Add an element to `custom` list. A list is initialized for the first `add/addAll`
             * call, and subsequent calls adds additional elements to the original list. See {@link
             * ContractUpdateParams.Action.UpdateTerm.ScheduledFee.BillSchedule#custom} for the
             * field documentation.
             */
            public Builder addCustom(
                ContractUpdateParams.Action.UpdateTerm.ScheduledFee.BillSchedule.Custom element) {
              if (this.custom == null) {
                this.custom = new ArrayList<>();
              }
              this.custom.add(element);
              return this;
            }

            /**
             * Add all elements to `custom` list. A list is initialized for the first `add/addAll`
             * call, and subsequent calls adds additional elements to the original list. See {@link
             * ContractUpdateParams.Action.UpdateTerm.ScheduledFee.BillSchedule#custom} for the
             * field documentation.
             */
            public Builder addAllCustom(
                List<ContractUpdateParams.Action.UpdateTerm.ScheduledFee.BillSchedule.Custom>
                    elements) {
              if (this.custom == null) {
                this.custom = new ArrayList<>();
              }
              this.custom.addAll(elements);
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.UpdateTerm.ScheduledFee.BillSchedule#extraParams} for the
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
             * ContractUpdateParams.Action.UpdateTerm.ScheduledFee.BillSchedule#extraParams} for the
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
             * <strong>Required.</strong> The kind of schedule. Use {@code custom} and list each
             * payment in {@code custom}.
             */
            public Builder setType(
                ContractUpdateParams.Action.UpdateTerm.ScheduledFee.BillSchedule.Type type) {
              this.type = type;
              return this;
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class Custom {
            /**
             * <strong>Required.</strong> When Stripe bills this payment. Use type {@code now} to
             * bill at the current time, or provide a specific timestamp. Stripe sets the time once
             * per request, so a retry with the same idempotency key keeps the same time.
             */
            @SerializedName("bill_at")
            BillAt billAt;

            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /**
             * The number of units, as a decimal string. Must be greater than zero. Defaults to
             * {@code "1"}.
             */
            @SerializedName("quantity")
            Object quantity;

            /**
             * <strong>Required.</strong> The price of one unit in the smallest currency unit, as a
             * decimal string. For example, {@code "250000"} in {@code usd} is $2,500.00. Must be
             * greater than zero.
             */
            @SerializedName("unit_amount_decimal")
            Object unitAmountDecimal;

            private Custom(
                BillAt billAt,
                Map<String, Object> extraParams,
                Object quantity,
                Object unitAmountDecimal) {
              this.billAt = billAt;
              this.extraParams = extraParams;
              this.quantity = quantity;
              this.unitAmountDecimal = unitAmountDecimal;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private BillAt billAt;

              private Map<String, Object> extraParams;

              private Object quantity;

              private Object unitAmountDecimal;

              /** Finalize and obtain parameter instance from this builder. */
              public ContractUpdateParams.Action.UpdateTerm.ScheduledFee.BillSchedule.Custom
                  build() {
                return new ContractUpdateParams.Action.UpdateTerm.ScheduledFee.BillSchedule.Custom(
                    this.billAt, this.extraParams, this.quantity, this.unitAmountDecimal);
              }

              /**
               * <strong>Required.</strong> When Stripe bills this payment. Use type {@code now} to
               * bill at the current time, or provide a specific timestamp. Stripe sets the time
               * once per request, so a retry with the same idempotency key keeps the same time.
               */
              public Builder setBillAt(
                  ContractUpdateParams.Action.UpdateTerm.ScheduledFee.BillSchedule.Custom.BillAt
                      billAt) {
                this.billAt = billAt;
                return this;
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * ContractUpdateParams.Action.UpdateTerm.ScheduledFee.BillSchedule.Custom#extraParams}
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
               * ContractUpdateParams.Action.UpdateTerm.ScheduledFee.BillSchedule.Custom#extraParams}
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
               * The number of units, as a decimal string. Must be greater than zero. Defaults to
               * {@code "1"}.
               */
              public Builder setQuantity(BigDecimal quantity) {
                this.quantity = quantity;
                return this;
              }

              /**
               * The number of units, as a decimal string. Must be greater than zero. Defaults to
               * {@code "1"}.
               */
              public Builder setQuantity(EmptyParam quantity) {
                this.quantity = quantity;
                return this;
              }

              /**
               * <strong>Required.</strong> The price of one unit in the smallest currency unit, as
               * a decimal string. For example, {@code "250000"} in {@code usd} is $2,500.00. Must
               * be greater than zero.
               */
              public Builder setUnitAmountDecimal(BigDecimal unitAmountDecimal) {
                this.unitAmountDecimal = unitAmountDecimal;
                return this;
              }

              /**
               * <strong>Required.</strong> The price of one unit in the smallest currency unit, as
               * a decimal string. For example, {@code "250000"} in {@code usd} is $2,500.00. Must
               * be greater than zero.
               */
              public Builder setUnitAmountDecimal(EmptyParam unitAmountDecimal) {
                this.unitAmountDecimal = unitAmountDecimal;
                return this;
              }
            }

            @Getter
            @EqualsAndHashCode(callSuper = false)
            public static class BillAt {
              /**
               * Map of extra parameters for custom features not available in this client library.
               * The content in this map is not serialized under this field's
               * {@code @SerializedName} value. Instead, each key/value pair is serialized as if the
               * key is a root-level field (serialized) name in this param object. Effectively, this
               * map is flattened to its parent instance.
               */
              @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
              Map<String, Object> extraParams;

              /**
               * The timestamp at which the entry should be billed. Required if {@code type} is
               * {@code timestamp}.
               */
              @SerializedName("timestamp")
              Instant timestamp;

              /**
               * <strong>Required.</strong> How to set the bill time. Use {@code now} to bill at the
               * current time, or {@code timestamp} to bill at a specific time.
               */
              @SerializedName("type")
              Type type;

              private BillAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
                this.extraParams = extraParams;
                this.timestamp = timestamp;
                this.type = type;
              }

              public static Builder builder() {
                return new Builder();
              }

              public static class Builder {
                private Map<String, Object> extraParams;

                private Instant timestamp;

                private Type type;

                /** Finalize and obtain parameter instance from this builder. */
                public ContractUpdateParams.Action.UpdateTerm.ScheduledFee.BillSchedule.Custom
                        .BillAt
                    build() {
                  return new ContractUpdateParams.Action.UpdateTerm.ScheduledFee.BillSchedule.Custom
                      .BillAt(this.extraParams, this.timestamp, this.type);
                }

                /**
                 * Add a key/value pair to `extraParams` map. A map is initialized for the first
                 * `put/putAll` call, and subsequent calls add additional key/value pairs to the
                 * original map. See {@link
                 * ContractUpdateParams.Action.UpdateTerm.ScheduledFee.BillSchedule.Custom.BillAt#extraParams}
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
                 * ContractUpdateParams.Action.UpdateTerm.ScheduledFee.BillSchedule.Custom.BillAt#extraParams}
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
                 * The timestamp at which the entry should be billed. Required if {@code type} is
                 * {@code timestamp}.
                 */
                public Builder setTimestamp(Instant timestamp) {
                  this.timestamp = timestamp;
                  return this;
                }

                /**
                 * <strong>Required.</strong> How to set the bill time. Use {@code now} to bill at
                 * the current time, or {@code timestamp} to bill at a specific time.
                 */
                public Builder setType(
                    ContractUpdateParams.Action.UpdateTerm.ScheduledFee.BillSchedule.Custom.BillAt
                            .Type
                        type) {
                  this.type = type;
                  return this;
                }
              }

              public enum Type implements ApiRequestParams.EnumParam {
                @SerializedName("now")
                NOW("now"),

                @SerializedName("timestamp")
                TIMESTAMP("timestamp");

                @Getter(onMethod_ = {@Override})
                private final String value;

                Type(String value) {
                  this.value = value;
                }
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
        public static class ServicePeriod {
          /**
           * <strong>Required.</strong> The exclusive end of the service period. Must be after
           * {@code starts_at}.
           */
          @SerializedName("ends_at")
          EndsAt endsAt;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> The inclusive start of the service period. */
          @SerializedName("starts_at")
          StartsAt startsAt;

          private ServicePeriod(EndsAt endsAt, Map<String, Object> extraParams, StartsAt startsAt) {
            this.endsAt = endsAt;
            this.extraParams = extraParams;
            this.startsAt = startsAt;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private EndsAt endsAt;

            private Map<String, Object> extraParams;

            private StartsAt startsAt;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractUpdateParams.Action.UpdateTerm.ScheduledFee.ServicePeriod build() {
              return new ContractUpdateParams.Action.UpdateTerm.ScheduledFee.ServicePeriod(
                  this.endsAt, this.extraParams, this.startsAt);
            }

            /**
             * <strong>Required.</strong> The exclusive end of the service period. Must be after
             * {@code starts_at}.
             */
            public Builder setEndsAt(
                ContractUpdateParams.Action.UpdateTerm.ScheduledFee.ServicePeriod.EndsAt endsAt) {
              this.endsAt = endsAt;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.UpdateTerm.ScheduledFee.ServicePeriod#extraParams} for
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
             * ContractUpdateParams.Action.UpdateTerm.ScheduledFee.ServicePeriod#extraParams} for
             * the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> The inclusive start of the service period. */
            public Builder setStartsAt(
                ContractUpdateParams.Action.UpdateTerm.ScheduledFee.ServicePeriod.StartsAt
                    startsAt) {
              this.startsAt = startsAt;
              return this;
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class EndsAt {
            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /** The start time. Required when {@code type} is {@code timestamp}. */
            @SerializedName("timestamp")
            Instant timestamp;

            /**
             * <strong>Required.</strong> How to set the start time. Use {@code now} to start at the
             * current time, or {@code timestamp} to start at a specific time.
             */
            @SerializedName("type")
            Type type;

            private EndsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
              this.extraParams = extraParams;
              this.timestamp = timestamp;
              this.type = type;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private Map<String, Object> extraParams;

              private Instant timestamp;

              private Type type;

              /** Finalize and obtain parameter instance from this builder. */
              public ContractUpdateParams.Action.UpdateTerm.ScheduledFee.ServicePeriod.EndsAt
                  build() {
                return new ContractUpdateParams.Action.UpdateTerm.ScheduledFee.ServicePeriod.EndsAt(
                    this.extraParams, this.timestamp, this.type);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * ContractUpdateParams.Action.UpdateTerm.ScheduledFee.ServicePeriod.EndsAt#extraParams}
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
               * ContractUpdateParams.Action.UpdateTerm.ScheduledFee.ServicePeriod.EndsAt#extraParams}
               * for the field documentation.
               */
              public Builder putAllExtraParam(Map<String, Object> map) {
                if (this.extraParams == null) {
                  this.extraParams = new HashMap<>();
                }
                this.extraParams.putAll(map);
                return this;
              }

              /** The start time. Required when {@code type} is {@code timestamp}. */
              public Builder setTimestamp(Instant timestamp) {
                this.timestamp = timestamp;
                return this;
              }

              /**
               * <strong>Required.</strong> How to set the start time. Use {@code now} to start at
               * the current time, or {@code timestamp} to start at a specific time.
               */
              public Builder setType(
                  ContractUpdateParams.Action.UpdateTerm.ScheduledFee.ServicePeriod.EndsAt.Type
                      type) {
                this.type = type;
                return this;
              }
            }

            public enum Type implements ApiRequestParams.EnumParam {
              @SerializedName("now")
              NOW("now"),

              @SerializedName("timestamp")
              TIMESTAMP("timestamp");

              @Getter(onMethod_ = {@Override})
              private final String value;

              Type(String value) {
                this.value = value;
              }
            }
          }

          @Getter
          @EqualsAndHashCode(callSuper = false)
          public static class StartsAt {
            /**
             * Map of extra parameters for custom features not available in this client library. The
             * content in this map is not serialized under this field's {@code @SerializedName}
             * value. Instead, each key/value pair is serialized as if the key is a root-level field
             * (serialized) name in this param object. Effectively, this map is flattened to its
             * parent instance.
             */
            @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
            Map<String, Object> extraParams;

            /** The start time. Required when {@code type} is {@code timestamp}. */
            @SerializedName("timestamp")
            Instant timestamp;

            /**
             * <strong>Required.</strong> How to set the start time. Use {@code now} to start at the
             * current time, or {@code timestamp} to start at a specific time.
             */
            @SerializedName("type")
            Type type;

            private StartsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
              this.extraParams = extraParams;
              this.timestamp = timestamp;
              this.type = type;
            }

            public static Builder builder() {
              return new Builder();
            }

            public static class Builder {
              private Map<String, Object> extraParams;

              private Instant timestamp;

              private Type type;

              /** Finalize and obtain parameter instance from this builder. */
              public ContractUpdateParams.Action.UpdateTerm.ScheduledFee.ServicePeriod.StartsAt
                  build() {
                return new ContractUpdateParams.Action.UpdateTerm.ScheduledFee.ServicePeriod
                    .StartsAt(this.extraParams, this.timestamp, this.type);
              }

              /**
               * Add a key/value pair to `extraParams` map. A map is initialized for the first
               * `put/putAll` call, and subsequent calls add additional key/value pairs to the
               * original map. See {@link
               * ContractUpdateParams.Action.UpdateTerm.ScheduledFee.ServicePeriod.StartsAt#extraParams}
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
               * ContractUpdateParams.Action.UpdateTerm.ScheduledFee.ServicePeriod.StartsAt#extraParams}
               * for the field documentation.
               */
              public Builder putAllExtraParam(Map<String, Object> map) {
                if (this.extraParams == null) {
                  this.extraParams = new HashMap<>();
                }
                this.extraParams.putAll(map);
                return this;
              }

              /** The start time. Required when {@code type} is {@code timestamp}. */
              public Builder setTimestamp(Instant timestamp) {
                this.timestamp = timestamp;
                return this;
              }

              /**
               * <strong>Required.</strong> How to set the start time. Use {@code now} to start at
               * the current time, or {@code timestamp} to start at a specific time.
               */
              public Builder setType(
                  ContractUpdateParams.Action.UpdateTerm.ScheduledFee.ServicePeriod.StartsAt.Type
                      type) {
                this.type = type;
                return this;
              }
            }

            public enum Type implements ApiRequestParams.EnumParam {
              @SerializedName("now")
              NOW("now"),

              @SerializedName("timestamp")
              TIMESTAMP("timestamp");

              @Getter(onMethod_ = {@Override})
              private final String value;

              Type(String value) {
                this.value = value;
              }
            }
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Term {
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
         * The ID of the term, for example {@code ctrm_123}. Required when {@code type} is {@code
         * id}.
         */
        @SerializedName("id")
        Object id;

        /**
         * The {@code lookup_key} of the term, for example {@code seats}. Required when {@code type}
         * is {@code lookup_key}.
         */
        @SerializedName("lookup_key")
        Object lookupKey;

        /**
         * <strong>Required.</strong> How you identify the term: {@code id} or {@code lookup_key}.
         */
        @SerializedName("type")
        Type type;

        private Term(Map<String, Object> extraParams, Object id, Object lookupKey, Type type) {
          this.extraParams = extraParams;
          this.id = id;
          this.lookupKey = lookupKey;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private Map<String, Object> extraParams;

          private Object id;

          private Object lookupKey;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public ContractUpdateParams.Action.UpdateTerm.Term build() {
            return new ContractUpdateParams.Action.UpdateTerm.Term(
                this.extraParams, this.id, this.lookupKey, this.type);
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link ContractUpdateParams.Action.UpdateTerm.Term#extraParams} for the field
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
           * map. See {@link ContractUpdateParams.Action.UpdateTerm.Term#extraParams} for the field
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
           * The ID of the term, for example {@code ctrm_123}. Required when {@code type} is {@code
           * id}.
           */
          public Builder setId(String id) {
            this.id = id;
            return this;
          }

          /**
           * The ID of the term, for example {@code ctrm_123}. Required when {@code type} is {@code
           * id}.
           */
          public Builder setId(EmptyParam id) {
            this.id = id;
            return this;
          }

          /**
           * The {@code lookup_key} of the term, for example {@code seats}. Required when {@code
           * type} is {@code lookup_key}.
           */
          public Builder setLookupKey(String lookupKey) {
            this.lookupKey = lookupKey;
            return this;
          }

          /**
           * The {@code lookup_key} of the term, for example {@code seats}. Required when {@code
           * type} is {@code lookup_key}.
           */
          public Builder setLookupKey(EmptyParam lookupKey) {
            this.lookupKey = lookupKey;
            return this;
          }

          /**
           * <strong>Required.</strong> How you identify the term: {@code id} or {@code lookup_key}.
           */
          public Builder setType(ContractUpdateParams.Action.UpdateTerm.Term.Type type) {
            this.type = type;
            return this;
          }
        }

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("id")
          ID("id"),

          @SerializedName("lookup_key")
          LOOKUP_KEY("lookup_key");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Type(String value) {
            this.value = value;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class TimeCommitment {
        /** When the commitment ends. {@code null} means the commitment has no end. */
        @SerializedName("ends_at")
        EndsAt endsAt;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** Update the {@code notice_period} commitment. */
        @SerializedName("notice_period")
        NoticePeriod noticePeriod;

        /** Update the {@code recurring_interval} commitment. */
        @SerializedName("recurring_interval")
        RecurringInterval recurringInterval;

        /** When the commitment starts. */
        @SerializedName("starts_at")
        StartsAt startsAt;

        private TimeCommitment(
            EndsAt endsAt,
            Map<String, Object> extraParams,
            NoticePeriod noticePeriod,
            RecurringInterval recurringInterval,
            StartsAt startsAt) {
          this.endsAt = endsAt;
          this.extraParams = extraParams;
          this.noticePeriod = noticePeriod;
          this.recurringInterval = recurringInterval;
          this.startsAt = startsAt;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private EndsAt endsAt;

          private Map<String, Object> extraParams;

          private NoticePeriod noticePeriod;

          private RecurringInterval recurringInterval;

          private StartsAt startsAt;

          /** Finalize and obtain parameter instance from this builder. */
          public ContractUpdateParams.Action.UpdateTerm.TimeCommitment build() {
            return new ContractUpdateParams.Action.UpdateTerm.TimeCommitment(
                this.endsAt,
                this.extraParams,
                this.noticePeriod,
                this.recurringInterval,
                this.startsAt);
          }

          /** When the commitment ends. {@code null} means the commitment has no end. */
          public Builder setEndsAt(
              ContractUpdateParams.Action.UpdateTerm.TimeCommitment.EndsAt endsAt) {
            this.endsAt = endsAt;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link ContractUpdateParams.Action.UpdateTerm.TimeCommitment#extraParams} for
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
           * map. See {@link ContractUpdateParams.Action.UpdateTerm.TimeCommitment#extraParams} for
           * the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** Update the {@code notice_period} commitment. */
          public Builder setNoticePeriod(
              ContractUpdateParams.Action.UpdateTerm.TimeCommitment.NoticePeriod noticePeriod) {
            this.noticePeriod = noticePeriod;
            return this;
          }

          /** Update the {@code recurring_interval} commitment. */
          public Builder setRecurringInterval(
              ContractUpdateParams.Action.UpdateTerm.TimeCommitment.RecurringInterval
                  recurringInterval) {
            this.recurringInterval = recurringInterval;
            return this;
          }

          /** When the commitment starts. */
          public Builder setStartsAt(
              ContractUpdateParams.Action.UpdateTerm.TimeCommitment.StartsAt startsAt) {
            this.startsAt = startsAt;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class EndsAt {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** The end timestamp. Required only when {@code type} is {@code timestamp}. */
          @SerializedName("timestamp")
          Instant timestamp;

          /** <strong>Required.</strong> The type of {@code ends_at}. */
          @SerializedName("type")
          Type type;

          private EndsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
            this.extraParams = extraParams;
            this.timestamp = timestamp;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Instant timestamp;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractUpdateParams.Action.UpdateTerm.TimeCommitment.EndsAt build() {
              return new ContractUpdateParams.Action.UpdateTerm.TimeCommitment.EndsAt(
                  this.extraParams, this.timestamp, this.type);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.UpdateTerm.TimeCommitment.EndsAt#extraParams} for the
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
             * ContractUpdateParams.Action.UpdateTerm.TimeCommitment.EndsAt#extraParams} for the
             * field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** The end timestamp. Required only when {@code type} is {@code timestamp}. */
            public Builder setTimestamp(Instant timestamp) {
              this.timestamp = timestamp;
              return this;
            }

            /** <strong>Required.</strong> The type of {@code ends_at}. */
            public Builder setType(
                ContractUpdateParams.Action.UpdateTerm.TimeCommitment.EndsAt.Type type) {
              this.type = type;
              return this;
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("never")
            NEVER("never"),

            @SerializedName("now")
            NOW("now"),

            @SerializedName("timestamp")
            TIMESTAMP("timestamp");

            @Getter(onMethod_ = {@Override})
            private final String value;

            Type(String value) {
              this.value = value;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class NoticePeriod {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> The interval type of notice period commitment. */
          @SerializedName("interval")
          Interval interval;

          /** The number of intervals in the notice period. Defaults to 1 when omitted. */
          @SerializedName("interval_count")
          Long intervalCount;

          private NoticePeriod(
              Map<String, Object> extraParams, Interval interval, Long intervalCount) {
            this.extraParams = extraParams;
            this.interval = interval;
            this.intervalCount = intervalCount;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Interval interval;

            private Long intervalCount;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractUpdateParams.Action.UpdateTerm.TimeCommitment.NoticePeriod build() {
              return new ContractUpdateParams.Action.UpdateTerm.TimeCommitment.NoticePeriod(
                  this.extraParams, this.interval, this.intervalCount);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.UpdateTerm.TimeCommitment.NoticePeriod#extraParams} for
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
             * ContractUpdateParams.Action.UpdateTerm.TimeCommitment.NoticePeriod#extraParams} for
             * the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> The interval type of notice period commitment. */
            public Builder setInterval(
                ContractUpdateParams.Action.UpdateTerm.TimeCommitment.NoticePeriod.Interval
                    interval) {
              this.interval = interval;
              return this;
            }

            /** The number of intervals in the notice period. Defaults to 1 when omitted. */
            public Builder setIntervalCount(Long intervalCount) {
              this.intervalCount = intervalCount;
              return this;
            }
          }

          public enum Interval implements ApiRequestParams.EnumParam {
            @SerializedName("day")
            DAY("day"),

            @SerializedName("month")
            MONTH("month"),

            @SerializedName("week")
            WEEK("week"),

            @SerializedName("year")
            YEAR("year");

            @Getter(onMethod_ = {@Override})
            private final String value;

            Interval(String value) {
              this.value = value;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class RecurringInterval {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** <strong>Required.</strong> The interval type of recurring interval commitment. */
          @SerializedName("interval")
          Interval interval;

          /** The number of intervals in the recurring interval. Defaults to 1 when omitted. */
          @SerializedName("interval_count")
          Long intervalCount;

          private RecurringInterval(
              Map<String, Object> extraParams, Interval interval, Long intervalCount) {
            this.extraParams = extraParams;
            this.interval = interval;
            this.intervalCount = intervalCount;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Interval interval;

            private Long intervalCount;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractUpdateParams.Action.UpdateTerm.TimeCommitment.RecurringInterval build() {
              return new ContractUpdateParams.Action.UpdateTerm.TimeCommitment.RecurringInterval(
                  this.extraParams, this.interval, this.intervalCount);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.UpdateTerm.TimeCommitment.RecurringInterval#extraParams}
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
             * ContractUpdateParams.Action.UpdateTerm.TimeCommitment.RecurringInterval#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** <strong>Required.</strong> The interval type of recurring interval commitment. */
            public Builder setInterval(
                ContractUpdateParams.Action.UpdateTerm.TimeCommitment.RecurringInterval.Interval
                    interval) {
              this.interval = interval;
              return this;
            }

            /** The number of intervals in the recurring interval. Defaults to 1 when omitted. */
            public Builder setIntervalCount(Long intervalCount) {
              this.intervalCount = intervalCount;
              return this;
            }
          }

          public enum Interval implements ApiRequestParams.EnumParam {
            @SerializedName("day")
            DAY("day"),

            @SerializedName("month")
            MONTH("month"),

            @SerializedName("week")
            WEEK("week"),

            @SerializedName("year")
            YEAR("year");

            @Getter(onMethod_ = {@Override})
            private final String value;

            Interval(String value) {
              this.value = value;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class StartsAt {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /** The start timestamp. Required only when {@code type} is {@code timestamp}. */
          @SerializedName("timestamp")
          Instant timestamp;

          /** <strong>Required.</strong> The type of {@code starts_at}. */
          @SerializedName("type")
          Type type;

          private StartsAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
            this.extraParams = extraParams;
            this.timestamp = timestamp;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Instant timestamp;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public ContractUpdateParams.Action.UpdateTerm.TimeCommitment.StartsAt build() {
              return new ContractUpdateParams.Action.UpdateTerm.TimeCommitment.StartsAt(
                  this.extraParams, this.timestamp, this.type);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * ContractUpdateParams.Action.UpdateTerm.TimeCommitment.StartsAt#extraParams} for the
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
             * ContractUpdateParams.Action.UpdateTerm.TimeCommitment.StartsAt#extraParams} for the
             * field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /** The start timestamp. Required only when {@code type} is {@code timestamp}. */
            public Builder setTimestamp(Instant timestamp) {
              this.timestamp = timestamp;
              return this;
            }

            /** <strong>Required.</strong> The type of {@code starts_at}. */
            public Builder setType(
                ContractUpdateParams.Action.UpdateTerm.TimeCommitment.StartsAt.Type type) {
              this.type = type;
              return this;
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("activation")
            ACTIVATION("activation"),

            @SerializedName("now")
            NOW("now"),

            @SerializedName("timestamp")
            TIMESTAMP("timestamp");

            @Getter(onMethod_ = {@Override})
            private final String value;

            Type(String value) {
              this.value = value;
            }
          }
        }
      }
    }

    public enum Type implements ApiRequestParams.EnumParam {
      @SerializedName("add_term")
      ADD_TERM("add_term"),

      @SerializedName("remove_term")
      REMOVE_TERM("remove_term"),

      @SerializedName("update_term")
      UPDATE_TERM("update_term");

      @Getter(onMethod_ = {@Override})
      private final String value;

      Type(String value) {
        this.value = value;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class BillingSettings {
    /**
     * How Stripe collects payment. With {@code charge_automatically}, Stripe charges the customer's
     * payment method. With {@code send_invoice}, Stripe emails the invoice and the customer pays it
     * by the due date.
     */
    @SerializedName("collection_method")
    CollectionMethod collectionMethod;

    /**
     * The ID of the payment method to charge for the contract's invoices, for example {@code
     * pm_123}. To fall back to the customer's default payment method, set this to {@code null} or
     * an empty string. Omitted values stay unchanged.
     */
    @SerializedName("default_payment_method")
    Object defaultPaymentMethod;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /**
     * How long the customer has to pay an invoice before it's past due. For example, {@code
     * {interval: "day", interval_count: 30}} gives the customer 30 days. You can set this only when
     * {@code collection_method} is {@code send_invoice}.
     */
    @SerializedName("invoice_time_until_due")
    InvoiceTimeUntilDue invoiceTimeUntilDue;

    /**
     * The ID of a payment method configuration, for example {@code pmc_123}. It controls which
     * payment methods the customer can use to pay invoices. To fall back to the customer's setting
     * or your account's default, set this to {@code null} or an empty string.
     */
    @SerializedName("payment_method_configuration")
    Object paymentMethodConfiguration;

    /**
     * How Stripe calculates tax on the contract's invoices. For example, use {@code {type:
     * "automatic"}} to let Stripe Tax calculate tax.
     */
    @SerializedName("tax")
    Tax tax;

    private BillingSettings(
        CollectionMethod collectionMethod,
        Object defaultPaymentMethod,
        Map<String, Object> extraParams,
        InvoiceTimeUntilDue invoiceTimeUntilDue,
        Object paymentMethodConfiguration,
        Tax tax) {
      this.collectionMethod = collectionMethod;
      this.defaultPaymentMethod = defaultPaymentMethod;
      this.extraParams = extraParams;
      this.invoiceTimeUntilDue = invoiceTimeUntilDue;
      this.paymentMethodConfiguration = paymentMethodConfiguration;
      this.tax = tax;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private CollectionMethod collectionMethod;

      private Object defaultPaymentMethod;

      private Map<String, Object> extraParams;

      private InvoiceTimeUntilDue invoiceTimeUntilDue;

      private Object paymentMethodConfiguration;

      private Tax tax;

      /** Finalize and obtain parameter instance from this builder. */
      public ContractUpdateParams.BillingSettings build() {
        return new ContractUpdateParams.BillingSettings(
            this.collectionMethod,
            this.defaultPaymentMethod,
            this.extraParams,
            this.invoiceTimeUntilDue,
            this.paymentMethodConfiguration,
            this.tax);
      }

      /**
       * How Stripe collects payment. With {@code charge_automatically}, Stripe charges the
       * customer's payment method. With {@code send_invoice}, Stripe emails the invoice and the
       * customer pays it by the due date.
       */
      public Builder setCollectionMethod(
          ContractUpdateParams.BillingSettings.CollectionMethod collectionMethod) {
        this.collectionMethod = collectionMethod;
        return this;
      }

      /**
       * The ID of the payment method to charge for the contract's invoices, for example {@code
       * pm_123}. To fall back to the customer's default payment method, set this to {@code null} or
       * an empty string. Omitted values stay unchanged.
       */
      public Builder setDefaultPaymentMethod(String defaultPaymentMethod) {
        this.defaultPaymentMethod = defaultPaymentMethod;
        return this;
      }

      /**
       * The ID of the payment method to charge for the contract's invoices, for example {@code
       * pm_123}. To fall back to the customer's default payment method, set this to {@code null} or
       * an empty string. Omitted values stay unchanged.
       */
      public Builder setDefaultPaymentMethod(EmptyParam defaultPaymentMethod) {
        this.defaultPaymentMethod = defaultPaymentMethod;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * ContractUpdateParams.BillingSettings#extraParams} for the field documentation.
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
       * See {@link ContractUpdateParams.BillingSettings#extraParams} for the field documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /**
       * How long the customer has to pay an invoice before it's past due. For example, {@code
       * {interval: "day", interval_count: 30}} gives the customer 30 days. You can set this only
       * when {@code collection_method} is {@code send_invoice}.
       */
      public Builder setInvoiceTimeUntilDue(
          ContractUpdateParams.BillingSettings.InvoiceTimeUntilDue invoiceTimeUntilDue) {
        this.invoiceTimeUntilDue = invoiceTimeUntilDue;
        return this;
      }

      /**
       * The ID of a payment method configuration, for example {@code pmc_123}. It controls which
       * payment methods the customer can use to pay invoices. To fall back to the customer's
       * setting or your account's default, set this to {@code null} or an empty string.
       */
      public Builder setPaymentMethodConfiguration(String paymentMethodConfiguration) {
        this.paymentMethodConfiguration = paymentMethodConfiguration;
        return this;
      }

      /**
       * The ID of a payment method configuration, for example {@code pmc_123}. It controls which
       * payment methods the customer can use to pay invoices. To fall back to the customer's
       * setting or your account's default, set this to {@code null} or an empty string.
       */
      public Builder setPaymentMethodConfiguration(EmptyParam paymentMethodConfiguration) {
        this.paymentMethodConfiguration = paymentMethodConfiguration;
        return this;
      }

      /**
       * How Stripe calculates tax on the contract's invoices. For example, use {@code {type:
       * "automatic"}} to let Stripe Tax calculate tax.
       */
      public Builder setTax(ContractUpdateParams.BillingSettings.Tax tax) {
        this.tax = tax;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class InvoiceTimeUntilDue {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * <strong>Required.</strong> The unit of time: {@code day}, {@code week}, {@code month}, or
       * {@code year}.
       */
      @SerializedName("interval")
      Interval interval;

      /**
       * <strong>Required.</strong> The number of units. For example, {@code 30} with an {@code
       * interval} of {@code day} is 30 days.
       */
      @SerializedName("interval_count")
      Long intervalCount;

      private InvoiceTimeUntilDue(
          Map<String, Object> extraParams, Interval interval, Long intervalCount) {
        this.extraParams = extraParams;
        this.interval = interval;
        this.intervalCount = intervalCount;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private Interval interval;

        private Long intervalCount;

        /** Finalize and obtain parameter instance from this builder. */
        public ContractUpdateParams.BillingSettings.InvoiceTimeUntilDue build() {
          return new ContractUpdateParams.BillingSettings.InvoiceTimeUntilDue(
              this.extraParams, this.interval, this.intervalCount);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link ContractUpdateParams.BillingSettings.InvoiceTimeUntilDue#extraParams} for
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
         * map. See {@link ContractUpdateParams.BillingSettings.InvoiceTimeUntilDue#extraParams} for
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
         * <strong>Required.</strong> The unit of time: {@code day}, {@code week}, {@code month}, or
         * {@code year}.
         */
        public Builder setInterval(
            ContractUpdateParams.BillingSettings.InvoiceTimeUntilDue.Interval interval) {
          this.interval = interval;
          return this;
        }

        /**
         * <strong>Required.</strong> The number of units. For example, {@code 30} with an {@code
         * interval} of {@code day} is 30 days.
         */
        public Builder setIntervalCount(Long intervalCount) {
          this.intervalCount = intervalCount;
          return this;
        }
      }

      public enum Interval implements ApiRequestParams.EnumParam {
        @SerializedName("day")
        DAY("day"),

        @SerializedName("month")
        MONTH("month"),

        @SerializedName("week")
        WEEK("week"),

        @SerializedName("year")
        YEAR("year");

        @Getter(onMethod_ = {@Override})
        private final String value;

        Interval(String value) {
          this.value = value;
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Tax {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * <strong>Required.</strong> How Stripe calculates tax. Use {@code automatic} to let Stripe
       * Tax calculate tax based on the customer's information.
       */
      @SerializedName("type")
      Type type;

      private Tax(Map<String, Object> extraParams, Type type) {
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
        public ContractUpdateParams.BillingSettings.Tax build() {
          return new ContractUpdateParams.BillingSettings.Tax(this.extraParams, this.type);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link ContractUpdateParams.BillingSettings.Tax#extraParams} for the field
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
         * map. See {@link ContractUpdateParams.BillingSettings.Tax#extraParams} for the field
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
         * <strong>Required.</strong> How Stripe calculates tax. Use {@code automatic} to let Stripe
         * Tax calculate tax based on the customer's information.
         */
        public Builder setType(ContractUpdateParams.BillingSettings.Tax.Type type) {
          this.type = type;
          return this;
        }
      }

      public enum Type implements ApiRequestParams.EnumParam {
        @SerializedName("automatic")
        AUTOMATIC("automatic"),

        @SerializedName("off")
        OFF("off");

        @Getter(onMethod_ = {@Override})
        private final String value;

        Type(String value) {
          this.value = value;
        }
      }
    }

    public enum CollectionMethod implements ApiRequestParams.EnumParam {
      @SerializedName("charge_automatically")
      CHARGE_AUTOMATICALLY("charge_automatically"),

      @SerializedName("send_invoice")
      SEND_INVOICE("send_invoice");

      @Getter(onMethod_ = {@Override})
      private final String value;

      CollectionMethod(String value) {
        this.value = value;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class Cancellation {
    /**
     * Set {@code type} to {@code none} to remove a pending cancellation. Omission leaves it
     * unchanged.
     */
    @SerializedName("effective_at")
    EffectiveAt effectiveAt;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    private Cancellation(EffectiveAt effectiveAt, Map<String, Object> extraParams) {
      this.effectiveAt = effectiveAt;
      this.extraParams = extraParams;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private EffectiveAt effectiveAt;

      private Map<String, Object> extraParams;

      /** Finalize and obtain parameter instance from this builder. */
      public ContractUpdateParams.Cancellation build() {
        return new ContractUpdateParams.Cancellation(this.effectiveAt, this.extraParams);
      }

      /**
       * Set {@code type} to {@code none} to remove a pending cancellation. Omission leaves it
       * unchanged.
       */
      public Builder setEffectiveAt(ContractUpdateParams.Cancellation.EffectiveAt effectiveAt) {
        this.effectiveAt = effectiveAt;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * ContractUpdateParams.Cancellation#extraParams} for the field documentation.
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
       * See {@link ContractUpdateParams.Cancellation#extraParams} for the field documentation.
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
    public static class EffectiveAt {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /** <strong>Required.</strong> The cancellation update to apply. */
      @SerializedName("type")
      Type type;

      private EffectiveAt(Map<String, Object> extraParams, Type type) {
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
        public ContractUpdateParams.Cancellation.EffectiveAt build() {
          return new ContractUpdateParams.Cancellation.EffectiveAt(this.extraParams, this.type);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link ContractUpdateParams.Cancellation.EffectiveAt#extraParams} for the field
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
         * map. See {@link ContractUpdateParams.Cancellation.EffectiveAt#extraParams} for the field
         * documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }

        /** <strong>Required.</strong> The cancellation update to apply. */
        public Builder setType(ContractUpdateParams.Cancellation.EffectiveAt.Type type) {
          this.type = type;
          return this;
        }
      }

      public enum Type implements ApiRequestParams.EnumParam {
        @SerializedName("none")
        NONE("none");

        @Getter(onMethod_ = {@Override})
        private final String value;

        Type(String value) {
          this.value = value;
        }
      }
    }
  }

  public enum Include implements ApiRequestParams.EnumParam {
    @SerializedName("billing_settings")
    BILLING_SETTINGS("billing_settings"),

    @SerializedName("terms")
    TERMS("terms");

    @Getter(onMethod_ = {@Override})
    private final String value;

    Include(String value) {
      this.value = value;
    }
  }
}
