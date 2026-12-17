// File generated from our OpenAPI spec
package com.stripe.param.v2.testhelpers.moneymanagement;

import com.google.gson.annotations.SerializedName;
import com.stripe.net.ApiRequestParams;
import java.util.HashMap;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class InboundTransferFailParams extends ApiRequestParams {
  /**
   * Map of extra parameters for custom features not available in this client library. The content
   * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
   * key/value pair is serialized as if the key is a root-level field (serialized) name in this
   * param object. Effectively, this map is flattened to its parent instance.
   */
  @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
  Map<String, Object> extraParams;

  /** The failure reason to attach to the failed InboundTransfer. */
  @SerializedName("failure_reason")
  FailureReason failureReason;

  /**
   * The ACH return code to simulate, such as {@code R01}. Supported only for ACH InboundTransfers.
   * When {@code failure_reason} is omitted, it's derived from this code.
   */
  @SerializedName("return_code")
  String returnCode;

  private InboundTransferFailParams(
      Map<String, Object> extraParams, FailureReason failureReason, String returnCode) {
    this.extraParams = extraParams;
    this.failureReason = failureReason;
    this.returnCode = returnCode;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private Map<String, Object> extraParams;

    private FailureReason failureReason;

    private String returnCode;

    /** Finalize and obtain parameter instance from this builder. */
    public InboundTransferFailParams build() {
      return new InboundTransferFailParams(this.extraParams, this.failureReason, this.returnCode);
    }

    /**
     * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
     * call, and subsequent calls add additional key/value pairs to the original map. See {@link
     * InboundTransferFailParams#extraParams} for the field documentation.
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
     * See {@link InboundTransferFailParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /** The failure reason to attach to the failed InboundTransfer. */
    public Builder setFailureReason(InboundTransferFailParams.FailureReason failureReason) {
      this.failureReason = failureReason;
      return this;
    }

    /**
     * The ACH return code to simulate, such as {@code R01}. Supported only for ACH
     * InboundTransfers. When {@code failure_reason} is omitted, it's derived from this code.
     */
    public Builder setReturnCode(String returnCode) {
      this.returnCode = returnCode;
      return this;
    }
  }

  public enum FailureReason implements ApiRequestParams.EnumParam {
    @SerializedName("bank_account_closed")
    BANK_ACCOUNT_CLOSED("bank_account_closed"),

    @SerializedName("bank_account_not_found")
    BANK_ACCOUNT_NOT_FOUND("bank_account_not_found"),

    @SerializedName("bank_debit_could_not_be_processed")
    BANK_DEBIT_COULD_NOT_BE_PROCESSED("bank_debit_could_not_be_processed"),

    @SerializedName("bank_debit_not_authorized")
    BANK_DEBIT_NOT_AUTHORIZED("bank_debit_not_authorized"),

    @SerializedName("insufficient_funds")
    INSUFFICIENT_FUNDS("insufficient_funds");

    @Getter(onMethod_ = {@Override})
    private final String value;

    FailureReason(String value) {
      this.value = value;
    }
  }
}
