// File generated from our OpenAPI spec
package com.stripe.param.terminal;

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
public class ReaderReloadGiftCardParams extends ApiRequestParams {
  /**
   * <strong>Required.</strong> The amount to add to the gift card balance, in the smallest currency
   * unit.
   */
  @SerializedName("amount")
  Long amount;

  /** <strong>Required.</strong> The brand of the gift card. */
  @SerializedName("brand")
  Brand brand;

  /**
   * <strong>Required.</strong> Three-letter <a
   * href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency code</a>, in lowercase.
   * Must be a <a href="https://stripe.com/docs/currencies">supported currency</a>.
   */
  @SerializedName("currency")
  String currency;

  /** Enables cancel button on gift card operation screens. */
  @SerializedName("enable_customer_cancellation")
  Boolean enableCustomerCancellation;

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

  /** The Stripe account ID to process the gift card operation on behalf of. */
  @SerializedName("on_behalf_of")
  String onBehalfOf;

  private ReaderReloadGiftCardParams(
      Long amount,
      Brand brand,
      String currency,
      Boolean enableCustomerCancellation,
      List<String> expand,
      Map<String, Object> extraParams,
      String onBehalfOf) {
    this.amount = amount;
    this.brand = brand;
    this.currency = currency;
    this.enableCustomerCancellation = enableCustomerCancellation;
    this.expand = expand;
    this.extraParams = extraParams;
    this.onBehalfOf = onBehalfOf;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private Long amount;

    private Brand brand;

    private String currency;

    private Boolean enableCustomerCancellation;

    private List<String> expand;

    private Map<String, Object> extraParams;

    private String onBehalfOf;

    /** Finalize and obtain parameter instance from this builder. */
    public ReaderReloadGiftCardParams build() {
      return new ReaderReloadGiftCardParams(
          this.amount,
          this.brand,
          this.currency,
          this.enableCustomerCancellation,
          this.expand,
          this.extraParams,
          this.onBehalfOf);
    }

    /**
     * <strong>Required.</strong> The amount to add to the gift card balance, in the smallest
     * currency unit.
     */
    public Builder setAmount(Long amount) {
      this.amount = amount;
      return this;
    }

    /** <strong>Required.</strong> The brand of the gift card. */
    public Builder setBrand(ReaderReloadGiftCardParams.Brand brand) {
      this.brand = brand;
      return this;
    }

    /**
     * <strong>Required.</strong> Three-letter <a
     * href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency code</a>, in lowercase.
     * Must be a <a href="https://stripe.com/docs/currencies">supported currency</a>.
     */
    public Builder setCurrency(String currency) {
      this.currency = currency;
      return this;
    }

    /** Enables cancel button on gift card operation screens. */
    public Builder setEnableCustomerCancellation(Boolean enableCustomerCancellation) {
      this.enableCustomerCancellation = enableCustomerCancellation;
      return this;
    }

    /**
     * Add an element to `expand` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * ReaderReloadGiftCardParams#expand} for the field documentation.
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
     * ReaderReloadGiftCardParams#expand} for the field documentation.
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
     * ReaderReloadGiftCardParams#extraParams} for the field documentation.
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
     * See {@link ReaderReloadGiftCardParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /** The Stripe account ID to process the gift card operation on behalf of. */
    public Builder setOnBehalfOf(String onBehalfOf) {
      this.onBehalfOf = onBehalfOf;
      return this;
    }
  }

  public enum Brand implements ApiRequestParams.EnumParam {
    @SerializedName("fiserv_valuelink")
    FISERV_VALUELINK("fiserv_valuelink"),

    @SerializedName("svs")
    SVS("svs");

    @Getter(onMethod_ = {@Override})
    private final String value;

    Brand(String value) {
      this.value = value;
    }
  }
}
