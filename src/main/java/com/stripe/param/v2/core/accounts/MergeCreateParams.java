// File generated from our OpenAPI spec
package com.stripe.param.v2.core.accounts;

import com.google.gson.annotations.SerializedName;
import com.stripe.net.ApiRequestParams;
import java.util.HashMap;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class MergeCreateParams extends ApiRequestParams {
  /**
   * Map of extra parameters for custom features not available in this client library. The content
   * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
   * key/value pair is serialized as if the key is a root-level field (serialized) name in this
   * param object. Effectively, this map is flattened to its parent instance.
   */
  @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
  Map<String, Object> extraParams;

  /**
   * Whether to fill {@code null} fields on the target Account with corresponding values from the
   * source when those fields would otherwise cause a conflict. If {@code true}, Stripe uses the
   * source values, which may change the status of capabilities on the target Account. If {@code
   * false}, Stripe reports those conflicts instead. Defaults to {@code false} for a new merge. If
   * omitted when resubmitting a failed merge, Stripe uses the previously set value.
   */
  @SerializedName("populate_null_target_fields_from_source")
  Boolean populateNullTargetFieldsFromSource;

  /** <strong>Required.</strong> The source resource to merge onto the target Account. */
  @SerializedName("source")
  Source source;

  private MergeCreateParams(
      Map<String, Object> extraParams, Boolean populateNullTargetFieldsFromSource, Source source) {
    this.extraParams = extraParams;
    this.populateNullTargetFieldsFromSource = populateNullTargetFieldsFromSource;
    this.source = source;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private Map<String, Object> extraParams;

    private Boolean populateNullTargetFieldsFromSource;

    private Source source;

    /** Finalize and obtain parameter instance from this builder. */
    public MergeCreateParams build() {
      return new MergeCreateParams(
          this.extraParams, this.populateNullTargetFieldsFromSource, this.source);
    }

    /**
     * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
     * call, and subsequent calls add additional key/value pairs to the original map. See {@link
     * MergeCreateParams#extraParams} for the field documentation.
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
     * See {@link MergeCreateParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /**
     * Whether to fill {@code null} fields on the target Account with corresponding values from the
     * source when those fields would otherwise cause a conflict. If {@code true}, Stripe uses the
     * source values, which may change the status of capabilities on the target Account. If {@code
     * false}, Stripe reports those conflicts instead. Defaults to {@code false} for a new merge. If
     * omitted when resubmitting a failed merge, Stripe uses the previously set value.
     */
    public Builder setPopulateNullTargetFieldsFromSource(
        Boolean populateNullTargetFieldsFromSource) {
      this.populateNullTargetFieldsFromSource = populateNullTargetFieldsFromSource;
      return this;
    }

    /** <strong>Required.</strong> The source resource to merge onto the target Account. */
    public Builder setSource(MergeCreateParams.Source source) {
      this.source = source;
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class Source {
    /**
     * ID of the <a href="https://docs.stripe.com/api/customers/object">Customer</a>. Required when
     * {@code source.type} is {@code customer}.
     */
    @SerializedName("customer")
    String customer;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** <strong>Required.</strong> The type of source resource to merge. */
    @SerializedName("type")
    Type type;

    private Source(String customer, Map<String, Object> extraParams, Type type) {
      this.customer = customer;
      this.extraParams = extraParams;
      this.type = type;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private String customer;

      private Map<String, Object> extraParams;

      private Type type;

      /** Finalize and obtain parameter instance from this builder. */
      public MergeCreateParams.Source build() {
        return new MergeCreateParams.Source(this.customer, this.extraParams, this.type);
      }

      /**
       * ID of the <a href="https://docs.stripe.com/api/customers/object">Customer</a>. Required
       * when {@code source.type} is {@code customer}.
       */
      public Builder setCustomer(String customer) {
        this.customer = customer;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * MergeCreateParams.Source#extraParams} for the field documentation.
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
       * See {@link MergeCreateParams.Source#extraParams} for the field documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** <strong>Required.</strong> The type of source resource to merge. */
      public Builder setType(MergeCreateParams.Source.Type type) {
        this.type = type;
        return this;
      }
    }

    public enum Type implements ApiRequestParams.EnumParam {
      @SerializedName("customer")
      CUSTOMER("customer");

      @Getter(onMethod_ = {@Override})
      private final String value;

      Type(String value) {
        this.value = value;
      }
    }
  }
}
