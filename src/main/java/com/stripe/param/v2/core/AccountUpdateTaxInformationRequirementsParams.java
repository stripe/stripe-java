// File generated from our OpenAPI spec
package com.stripe.param.v2.core;

import com.google.gson.annotations.SerializedName;
import com.stripe.net.ApiRequestParams;
import java.util.HashMap;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class AccountUpdateTaxInformationRequirementsParams extends ApiRequestParams {
  /**
   * Map of extra parameters for custom features not available in this client library. The content
   * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
   * key/value pair is serialized as if the key is a root-level field (serialized) name in this
   * param object. Effectively, this map is flattened to its parent instance.
   */
  @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
  Map<String, Object> extraParams;

  /**
   * W-8/W-9 collection options. Requires a recipient configuration when provided. Omitting these
   * options leaves enrollment and tax information requests unchanged.
   */
  @SerializedName("us_w8_or_w9")
  UsW8OrW9 usW8OrW9;

  private AccountUpdateTaxInformationRequirementsParams(
      Map<String, Object> extraParams, UsW8OrW9 usW8OrW9) {
    this.extraParams = extraParams;
    this.usW8OrW9 = usW8OrW9;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private Map<String, Object> extraParams;

    private UsW8OrW9 usW8OrW9;

    /** Finalize and obtain parameter instance from this builder. */
    public AccountUpdateTaxInformationRequirementsParams build() {
      return new AccountUpdateTaxInformationRequirementsParams(this.extraParams, this.usW8OrW9);
    }

    /**
     * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
     * call, and subsequent calls add additional key/value pairs to the original map. See {@link
     * AccountUpdateTaxInformationRequirementsParams#extraParams} for the field documentation.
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
     * See {@link AccountUpdateTaxInformationRequirementsParams#extraParams} for the field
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
     * W-8/W-9 collection options. Requires a recipient configuration when provided. Omitting these
     * options leaves enrollment and tax information requests unchanged.
     */
    public Builder setUsW8OrW9(AccountUpdateTaxInformationRequirementsParams.UsW8OrW9 usW8OrW9) {
      this.usW8OrW9 = usW8OrW9;
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class UsW8OrW9 {
    /**
     * Whether to block payouts until collection is complete. Defaults to false; currently has no
     * effect.
     */
    @SerializedName("block_payouts")
    Boolean blockPayouts;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /**
     * <strong>Required.</strong> Whether to enroll in W-8/W-9 collection. Setting this to true
     * creates or reuses a tax information request. Setting this to false disables enrollment and
     * discards a pending request, preserving completed requests.
     */
    @SerializedName("requested")
    Boolean requested;

    private UsW8OrW9(Boolean blockPayouts, Map<String, Object> extraParams, Boolean requested) {
      this.blockPayouts = blockPayouts;
      this.extraParams = extraParams;
      this.requested = requested;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Boolean blockPayouts;

      private Map<String, Object> extraParams;

      private Boolean requested;

      /** Finalize and obtain parameter instance from this builder. */
      public AccountUpdateTaxInformationRequirementsParams.UsW8OrW9 build() {
        return new AccountUpdateTaxInformationRequirementsParams.UsW8OrW9(
            this.blockPayouts, this.extraParams, this.requested);
      }

      /**
       * Whether to block payouts until collection is complete. Defaults to false; currently has no
       * effect.
       */
      public Builder setBlockPayouts(Boolean blockPayouts) {
        this.blockPayouts = blockPayouts;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * AccountUpdateTaxInformationRequirementsParams.UsW8OrW9#extraParams} for the field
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
       * See {@link AccountUpdateTaxInformationRequirementsParams.UsW8OrW9#extraParams} for the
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
       * <strong>Required.</strong> Whether to enroll in W-8/W-9 collection. Setting this to true
       * creates or reuses a tax information request. Setting this to false disables enrollment and
       * discards a pending request, preserving completed requests.
       */
      public Builder setRequested(Boolean requested) {
        this.requested = requested;
        return this;
      }
    }
  }
}
