// File generated from our OpenAPI spec
package com.stripe.param.v2.extend.extensions;

import com.google.gson.annotations.SerializedName;
import com.stripe.net.ApiRequestParams;
import java.util.HashMap;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class VersionInvokeParams extends ApiRequestParams {
  /**
   * Map of extra parameters for custom features not available in this client library. The content
   * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
   * key/value pair is serialized as if the key is a root-level field (serialized) name in this
   * param object. Effectively, this map is flattened to its parent instance.
   */
  @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
  Map<String, Object> extraParams;

  /** Input to pass to the invoke method. Must satisfy the version's input schema. */
  @SerializedName("input")
  Map<String, Object> input;

  private VersionInvokeParams(Map<String, Object> extraParams, Map<String, Object> input) {
    this.extraParams = extraParams;
    this.input = input;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private Map<String, Object> extraParams;

    private Map<String, Object> input;

    /** Finalize and obtain parameter instance from this builder. */
    public VersionInvokeParams build() {
      return new VersionInvokeParams(this.extraParams, this.input);
    }

    /**
     * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
     * call, and subsequent calls add additional key/value pairs to the original map. See {@link
     * VersionInvokeParams#extraParams} for the field documentation.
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
     * See {@link VersionInvokeParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /**
     * Add a key/value pair to `input` map. A map is initialized for the first `put/putAll` call,
     * and subsequent calls add additional key/value pairs to the original map. See {@link
     * VersionInvokeParams#input} for the field documentation.
     */
    public Builder putInput(String key, Object value) {
      if (this.input == null) {
        this.input = new HashMap<>();
      }
      this.input.put(key, value);
      return this;
    }

    /**
     * Add all map key/value pairs to `input` map. A map is initialized for the first `put/putAll`
     * call, and subsequent calls add additional key/value pairs to the original map. See {@link
     * VersionInvokeParams#input} for the field documentation.
     */
    public Builder putAllInput(Map<String, Object> map) {
      if (this.input == null) {
        this.input = new HashMap<>();
      }
      this.input.putAll(map);
      return this;
    }
  }
}
