// File generated from our OpenAPI spec
package com.stripe.param.v2.billing;

import com.google.gson.annotations.SerializedName;
import com.stripe.net.ApiRequestParams;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class ContractCancelParams extends ApiRequestParams {
  /** Optional cancellation comment. */
  @SerializedName("comment")
  String comment;

  /** When cancellation takes effect. Requests immediate cancellation if omitted. */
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

  /** Optional cancellation feedback. */
  @SerializedName("feedback")
  Feedback feedback;

  /**
   * Extra data to add to the response. The response doesn't contain the contract's terms or billing
   * settings unless you include them. For example, pass {@code include: ["terms"]} to get the
   * terms.
   */
  @SerializedName("include")
  List<ContractCancelParams.Include> include;

  /**
   * Whether Stripe prorates charges for partial service periods when the cancellation takes effect.
   * With {@code prorated}, Stripe credits the unused part of a period that the customer already
   * paid for. With {@code none}, Stripe doesn't create debits or credits. Defaults to {@code
   * prorated}. To specify per-term proration behavior, use {@code terms}.
   */
  @SerializedName("proration_behavior")
  ProrationBehavior prorationBehavior;

  /**
   * Proration settings for specific terms. Each entry overrides the top-level {@code
   * proration_behavior} for one term. For example, set {@code proration_behavior: "none"} for a
   * term to not give a credit for that term only.
   */
  @SerializedName("terms")
  List<ContractCancelParams.Term> terms;

  private ContractCancelParams(
      String comment,
      EffectiveAt effectiveAt,
      Map<String, Object> extraParams,
      Feedback feedback,
      List<ContractCancelParams.Include> include,
      ProrationBehavior prorationBehavior,
      List<ContractCancelParams.Term> terms) {
    this.comment = comment;
    this.effectiveAt = effectiveAt;
    this.extraParams = extraParams;
    this.feedback = feedback;
    this.include = include;
    this.prorationBehavior = prorationBehavior;
    this.terms = terms;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private String comment;

    private EffectiveAt effectiveAt;

    private Map<String, Object> extraParams;

    private Feedback feedback;

    private List<ContractCancelParams.Include> include;

    private ProrationBehavior prorationBehavior;

    private List<ContractCancelParams.Term> terms;

    /** Finalize and obtain parameter instance from this builder. */
    public ContractCancelParams build() {
      return new ContractCancelParams(
          this.comment,
          this.effectiveAt,
          this.extraParams,
          this.feedback,
          this.include,
          this.prorationBehavior,
          this.terms);
    }

    /** Optional cancellation comment. */
    public Builder setComment(String comment) {
      this.comment = comment;
      return this;
    }

    /** When cancellation takes effect. Requests immediate cancellation if omitted. */
    public Builder setEffectiveAt(ContractCancelParams.EffectiveAt effectiveAt) {
      this.effectiveAt = effectiveAt;
      return this;
    }

    /**
     * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
     * call, and subsequent calls add additional key/value pairs to the original map. See {@link
     * ContractCancelParams#extraParams} for the field documentation.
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
     * See {@link ContractCancelParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /** Optional cancellation feedback. */
    public Builder setFeedback(ContractCancelParams.Feedback feedback) {
      this.feedback = feedback;
      return this;
    }

    /**
     * Add an element to `include` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * ContractCancelParams#include} for the field documentation.
     */
    public Builder addInclude(ContractCancelParams.Include element) {
      if (this.include == null) {
        this.include = new ArrayList<>();
      }
      this.include.add(element);
      return this;
    }

    /**
     * Add all elements to `include` list. A list is initialized for the first `add/addAll` call,
     * and subsequent calls adds additional elements to the original list. See {@link
     * ContractCancelParams#include} for the field documentation.
     */
    public Builder addAllInclude(List<ContractCancelParams.Include> elements) {
      if (this.include == null) {
        this.include = new ArrayList<>();
      }
      this.include.addAll(elements);
      return this;
    }

    /**
     * Whether Stripe prorates charges for partial service periods when the cancellation takes
     * effect. With {@code prorated}, Stripe credits the unused part of a period that the customer
     * already paid for. With {@code none}, Stripe doesn't create debits or credits. Defaults to
     * {@code prorated}. To specify per-term proration behavior, use {@code terms}.
     */
    public Builder setProrationBehavior(ContractCancelParams.ProrationBehavior prorationBehavior) {
      this.prorationBehavior = prorationBehavior;
      return this;
    }

    /**
     * Add an element to `terms` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * ContractCancelParams#terms} for the field documentation.
     */
    public Builder addTerm(ContractCancelParams.Term element) {
      if (this.terms == null) {
        this.terms = new ArrayList<>();
      }
      this.terms.add(element);
      return this;
    }

    /**
     * Add all elements to `terms` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * ContractCancelParams#terms} for the field documentation.
     */
    public Builder addAllTerm(List<ContractCancelParams.Term> elements) {
      if (this.terms == null) {
        this.terms = new ArrayList<>();
      }
      this.terms.addAll(elements);
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class EffectiveAt {
    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** The cancellation timestamp. Required only when {@code type} is {@code timestamp}. */
    @SerializedName("timestamp")
    Instant timestamp;

    /** <strong>Required.</strong> How to determine the cancellation timestamp. */
    @SerializedName("type")
    Type type;

    private EffectiveAt(Map<String, Object> extraParams, Instant timestamp, Type type) {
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
      public ContractCancelParams.EffectiveAt build() {
        return new ContractCancelParams.EffectiveAt(this.extraParams, this.timestamp, this.type);
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * ContractCancelParams.EffectiveAt#extraParams} for the field documentation.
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
       * See {@link ContractCancelParams.EffectiveAt#extraParams} for the field documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** The cancellation timestamp. Required only when {@code type} is {@code timestamp}. */
      public Builder setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
        return this;
      }

      /** <strong>Required.</strong> How to determine the cancellation timestamp. */
      public Builder setType(ContractCancelParams.EffectiveAt.Type type) {
        this.type = type;
        return this;
      }
    }

    public enum Type implements ApiRequestParams.EnumParam {
      @SerializedName("billing_period_end")
      BILLING_PERIOD_END("billing_period_end"),

      @SerializedName("now")
      NOW("now"),

      @SerializedName("timestamp")
      TIMESTAMP("timestamp"),

      @SerializedName("time_commitment_end")
      TIME_COMMITMENT_END("time_commitment_end");

      @Getter(onMethod_ = {@Override})
      private final String value;

      Type(String value) {
        this.value = value;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class Term {
    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /**
     * Whether Stripe prorates charges for partial service periods of this term: {@code prorated} or
     * {@code none}. If you omit it, Stripe uses the top-level {@code proration_behavior} of the
     * request.
     */
    @SerializedName("proration_behavior")
    ProrationBehavior prorationBehavior;

    /**
     * <strong>Required.</strong> The term that this setting applies to, by ID or {@code
     * lookup_key}.
     */
    @SerializedName("term")
    InnerTerm term;

    private Term(
        Map<String, Object> extraParams, ProrationBehavior prorationBehavior, InnerTerm term) {
      this.extraParams = extraParams;
      this.prorationBehavior = prorationBehavior;
      this.term = term;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Map<String, Object> extraParams;

      private ProrationBehavior prorationBehavior;

      private InnerTerm term;

      /** Finalize and obtain parameter instance from this builder. */
      public ContractCancelParams.Term build() {
        return new ContractCancelParams.Term(this.extraParams, this.prorationBehavior, this.term);
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * ContractCancelParams.Term#extraParams} for the field documentation.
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
       * See {@link ContractCancelParams.Term#extraParams} for the field documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /**
       * Whether Stripe prorates charges for partial service periods of this term: {@code prorated}
       * or {@code none}. If you omit it, Stripe uses the top-level {@code proration_behavior} of
       * the request.
       */
      public Builder setProrationBehavior(
          ContractCancelParams.Term.ProrationBehavior prorationBehavior) {
        this.prorationBehavior = prorationBehavior;
        return this;
      }

      /**
       * <strong>Required.</strong> The term that this setting applies to, by ID or {@code
       * lookup_key}.
       */
      public Builder setTerm(ContractCancelParams.Term.InnerTerm term) {
        this.term = term;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class InnerTerm {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * The ID of the term, for example {@code ctrm_123}. Required when {@code type} is {@code id}.
       */
      @SerializedName("id")
      String id;

      /**
       * The {@code lookup_key} of the term, for example {@code seats}. Required when {@code type}
       * is {@code lookup_key}.
       */
      @SerializedName("lookup_key")
      String lookupKey;

      /** <strong>Required.</strong> How you identify the term: {@code id} or {@code lookup_key}. */
      @SerializedName("type")
      Type type;

      private InnerTerm(Map<String, Object> extraParams, String id, String lookupKey, Type type) {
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

        private String id;

        private String lookupKey;

        private Type type;

        /** Finalize and obtain parameter instance from this builder. */
        public ContractCancelParams.Term.InnerTerm build() {
          return new ContractCancelParams.Term.InnerTerm(
              this.extraParams, this.id, this.lookupKey, this.type);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link ContractCancelParams.Term.InnerTerm#extraParams} for the field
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
         * map. See {@link ContractCancelParams.Term.InnerTerm#extraParams} for the field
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
         * The {@code lookup_key} of the term, for example {@code seats}. Required when {@code type}
         * is {@code lookup_key}.
         */
        public Builder setLookupKey(String lookupKey) {
          this.lookupKey = lookupKey;
          return this;
        }

        /**
         * <strong>Required.</strong> How you identify the term: {@code id} or {@code lookup_key}.
         */
        public Builder setType(ContractCancelParams.Term.InnerTerm.Type type) {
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

    public enum ProrationBehavior implements ApiRequestParams.EnumParam {
      @SerializedName("none")
      NONE("none"),

      @SerializedName("prorated")
      PRORATED("prorated");

      @Getter(onMethod_ = {@Override})
      private final String value;

      ProrationBehavior(String value) {
        this.value = value;
      }
    }
  }

  public enum Feedback implements ApiRequestParams.EnumParam {
    @SerializedName("customer_service")
    CUSTOMER_SERVICE("customer_service"),

    @SerializedName("low_quality")
    LOW_QUALITY("low_quality"),

    @SerializedName("missing_features")
    MISSING_FEATURES("missing_features"),

    @SerializedName("other")
    OTHER("other"),

    @SerializedName("switched_service")
    SWITCHED_SERVICE("switched_service"),

    @SerializedName("too_complex")
    TOO_COMPLEX("too_complex"),

    @SerializedName("too_expensive")
    TOO_EXPENSIVE("too_expensive"),

    @SerializedName("unused")
    UNUSED("unused");

    @Getter(onMethod_ = {@Override})
    private final String value;

    Feedback(String value) {
      this.value = value;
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

  public enum ProrationBehavior implements ApiRequestParams.EnumParam {
    @SerializedName("none")
    NONE("none"),

    @SerializedName("prorated")
    PRORATED("prorated");

    @Getter(onMethod_ = {@Override})
    private final String value;

    ProrationBehavior(String value) {
      this.value = value;
    }
  }
}
