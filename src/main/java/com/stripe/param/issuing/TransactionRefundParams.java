// File generated from our OpenAPI spec
package com.stripe.param.issuing;

import com.google.gson.annotations.SerializedName;
import com.stripe.net.ApiRequestParams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class TransactionRefundParams extends ApiRequestParams {
  /**
   * Details about ATM activity to simulate on the refund Transaction. Omitted or null fields fall
   * back to the original Transaction's {@code atm_data}. Only allowed when the original
   * Transaction's {@code merchant_data.category} is {@code automated_cash_disburse}.
   */
  @SerializedName("atm_data")
  AtmData atmData;

  /** Specifies which fields in the response should be expanded. */
  @SerializedName("expand")
  List<String> expand;

  /**
   * Map of extra parameters for custom features not available in this client library. The content
   * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
   * key/value pair is serialized as if the key is a root-level field (serialized) name in this
   * param object. Effectively, this map is flattened to its parent instance.
   */
  @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
  Map<String, Object> extraParams;

  /**
   * The total amount to attempt to refund. This amount is in the provided currency, or defaults to
   * the cards currency, and in the <a
   * href="https://docs.stripe.com/currencies#zero-decimal">smallest currency unit</a>.
   */
  @SerializedName("refund_amount")
  Long refundAmount;

  private TransactionRefundParams(
      AtmData atmData, List<String> expand, Map<String, Object> extraParams, Long refundAmount) {
    this.atmData = atmData;
    this.expand = expand;
    this.extraParams = extraParams;
    this.refundAmount = refundAmount;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private AtmData atmData;

    private List<String> expand;

    private Map<String, Object> extraParams;

    private Long refundAmount;

    /** Finalize and obtain parameter instance from this builder. */
    public TransactionRefundParams build() {
      return new TransactionRefundParams(
          this.atmData, this.expand, this.extraParams, this.refundAmount);
    }

    /**
     * Details about ATM activity to simulate on the refund Transaction. Omitted or null fields fall
     * back to the original Transaction's {@code atm_data}. Only allowed when the original
     * Transaction's {@code merchant_data.category} is {@code automated_cash_disburse}.
     */
    public Builder setAtmData(TransactionRefundParams.AtmData atmData) {
      this.atmData = atmData;
      return this;
    }

    /**
     * Add an element to `expand` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * TransactionRefundParams#expand} for the field documentation.
     */
    public Builder addExpand(String element) {
      if (this.expand == null) {
        this.expand = new ArrayList<>();
      }
      this.expand.add(element);
      return this;
    }

    /**
     * Add all elements to `expand` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * TransactionRefundParams#expand} for the field documentation.
     */
    public Builder addAllExpand(List<String> elements) {
      if (this.expand == null) {
        this.expand = new ArrayList<>();
      }
      this.expand.addAll(elements);
      return this;
    }

    /**
     * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
     * call, and subsequent calls add additional key/value pairs to the original map. See {@link
     * TransactionRefundParams#extraParams} for the field documentation.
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
     * See {@link TransactionRefundParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /**
     * The total amount to attempt to refund. This amount is in the provided currency, or defaults
     * to the cards currency, and in the <a
     * href="https://docs.stripe.com/currencies#zero-decimal">smallest currency unit</a>.
     */
    public Builder setRefundAmount(Long refundAmount) {
      this.refundAmount = refundAmount;
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class AtmData {
    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** The ATM location to simulate, such as a street address or branch descriptor. */
    @SerializedName("location_descriptor")
    String locationDescriptor;

    /** The ATM institution or operator name, label, or identifier to simulate. */
    @SerializedName("name_descriptor")
    String nameDescriptor;

    private AtmData(
        Map<String, Object> extraParams, String locationDescriptor, String nameDescriptor) {
      this.extraParams = extraParams;
      this.locationDescriptor = locationDescriptor;
      this.nameDescriptor = nameDescriptor;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Map<String, Object> extraParams;

      private String locationDescriptor;

      private String nameDescriptor;

      /** Finalize and obtain parameter instance from this builder. */
      public TransactionRefundParams.AtmData build() {
        return new TransactionRefundParams.AtmData(
            this.extraParams, this.locationDescriptor, this.nameDescriptor);
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * TransactionRefundParams.AtmData#extraParams} for the field documentation.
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
       * See {@link TransactionRefundParams.AtmData#extraParams} for the field documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** The ATM location to simulate, such as a street address or branch descriptor. */
      public Builder setLocationDescriptor(String locationDescriptor) {
        this.locationDescriptor = locationDescriptor;
        return this;
      }

      /** The ATM institution or operator name, label, or identifier to simulate. */
      public Builder setNameDescriptor(String nameDescriptor) {
        this.nameDescriptor = nameDescriptor;
        return this;
      }
    }
  }
}
