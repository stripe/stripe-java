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
public class DeviceAssetCreateParams extends ApiRequestParams {
  /** Metadata about the DeviceAsset if the type is android_apk. */
  @SerializedName("android_apk")
  AndroidApk androidApk;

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

  /** <strong>Required.</strong> Name of this DeviceAsset */
  @SerializedName("name")
  String name;

  /** <strong>Required.</strong> Type of this DeviceAsset */
  @SerializedName("type")
  Type type;

  private DeviceAssetCreateParams(
      AndroidApk androidApk,
      List<String> expand,
      Map<String, Object> extraParams,
      String name,
      Type type) {
    this.androidApk = androidApk;
    this.expand = expand;
    this.extraParams = extraParams;
    this.name = name;
    this.type = type;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private AndroidApk androidApk;

    private List<String> expand;

    private Map<String, Object> extraParams;

    private String name;

    private Type type;

    /** Finalize and obtain parameter instance from this builder. */
    public DeviceAssetCreateParams build() {
      return new DeviceAssetCreateParams(
          this.androidApk, this.expand, this.extraParams, this.name, this.type);
    }

    /** Metadata about the DeviceAsset if the type is android_apk. */
    public Builder setAndroidApk(DeviceAssetCreateParams.AndroidApk androidApk) {
      this.androidApk = androidApk;
      return this;
    }

    /**
     * Add an element to `expand` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * DeviceAssetCreateParams#expand} for the field documentation.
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
     * DeviceAssetCreateParams#expand} for the field documentation.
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
     * DeviceAssetCreateParams#extraParams} for the field documentation.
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
     * See {@link DeviceAssetCreateParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /** <strong>Required.</strong> Name of this DeviceAsset */
    public Builder setName(String name) {
      this.name = name;
      return this;
    }

    /** <strong>Required.</strong> Type of this DeviceAsset */
    public Builder setType(DeviceAssetCreateParams.Type type) {
      this.type = type;
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class AndroidApk {
    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /**
     * <strong>Required.</strong> The app's Android application ID. Must contain at least two
     * dot-separated segments, each starting with an ASCII letter and containing only ASCII letters,
     * digits, or underscores. Must be 95 characters or fewer.
     */
    @SerializedName("package_name")
    String packageName;

    private AndroidApk(Map<String, Object> extraParams, String packageName) {
      this.extraParams = extraParams;
      this.packageName = packageName;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Map<String, Object> extraParams;

      private String packageName;

      /** Finalize and obtain parameter instance from this builder. */
      public DeviceAssetCreateParams.AndroidApk build() {
        return new DeviceAssetCreateParams.AndroidApk(this.extraParams, this.packageName);
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * DeviceAssetCreateParams.AndroidApk#extraParams} for the field documentation.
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
       * See {@link DeviceAssetCreateParams.AndroidApk#extraParams} for the field documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /**
       * <strong>Required.</strong> The app's Android application ID. Must contain at least two
       * dot-separated segments, each starting with an ASCII letter and containing only ASCII
       * letters, digits, or underscores. Must be 95 characters or fewer.
       */
      public Builder setPackageName(String packageName) {
        this.packageName = packageName;
        return this;
      }
    }
  }

  public enum Type implements ApiRequestParams.EnumParam {
    @SerializedName("android_apk")
    ANDROID_APK("android_apk");

    @Getter(onMethod_ = {@Override})
    private final String value;

    Type(String value) {
      this.value = value;
    }
  }
}
