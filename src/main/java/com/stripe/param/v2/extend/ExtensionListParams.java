// File generated from our OpenAPI spec
package com.stripe.param.v2.extend;

import com.google.gson.annotations.SerializedName;
import com.stripe.net.ApiRequestParams;
import java.util.HashMap;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class ExtensionListParams extends ApiRequestParams {
  /**
   * Map of extra parameters for custom features not available in this client library. The content
   * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
   * key/value pair is serialized as if the key is a root-level field (serialized) name in this
   * param object. Effectively, this map is flattened to its parent instance.
   */
  @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
  Map<String, Object> extraParams;

  /** Only return Extensions implementing this interface. */
  @SerializedName("interface_id")
  String interfaceId;

  /** Maximum number of results to return, from 1 to 100. Defaults to 10. */
  @SerializedName("limit")
  Long limit;

  private ExtensionListParams(Map<String, Object> extraParams, String interfaceId, Long limit) {
    this.extraParams = extraParams;
    this.interfaceId = interfaceId;
    this.limit = limit;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private Map<String, Object> extraParams;

    private String interfaceId;

    private Long limit;

    /** Finalize and obtain parameter instance from this builder. */
    public ExtensionListParams build() {
      return new ExtensionListParams(this.extraParams, this.interfaceId, this.limit);
    }

    /**
     * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
     * call, and subsequent calls add additional key/value pairs to the original map. See {@link
     * ExtensionListParams#extraParams} for the field documentation.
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
     * See {@link ExtensionListParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /** Only return Extensions implementing this interface. */
    public Builder setInterfaceId(String interfaceId) {
      this.interfaceId = interfaceId;
      return this;
    }

    /** Maximum number of results to return, from 1 to 100. Defaults to 10. */
    public Builder setLimit(Long limit) {
      this.limit = limit;
      return this;
    }
  }
}
