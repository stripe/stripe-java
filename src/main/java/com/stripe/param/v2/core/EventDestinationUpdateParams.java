// File generated from our OpenAPI spec
package com.stripe.param.v2.core;

import com.google.gson.annotations.SerializedName;
import com.stripe.net.ApiRequestParams;
import com.stripe.param.common.EmptyParam;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class EventDestinationUpdateParams extends ApiRequestParams {
  /**
   * An optional user-defined description of the destination's purpose; it does not control routing.
   */
  @SerializedName("description")
  Object description;

  /**
   * The list of event types enabled for delivery to this destination. Event scopes are configured
   * when the destination is created.
   */
  @SerializedName("enabled_events")
  List<String> enabledEvents;

  /**
   * Filters keyed by event type. Omit this field to leave stored filters unchanged. A null value
   * removes the filter for that event type. Null for the whole field is invalid.
   */
  @SerializedName("event_filters")
  Map<String, Object> eventFilters;

  /**
   * Stripe API version used to compile filters changed by this update. When omitted, the stored
   * version is kept. The first filters added to a destination use the request Stripe-Version when
   * this field is omitted.
   */
  @SerializedName("event_filters_api_version")
  Object eventFiltersApiVersion;

  /**
   * Map of extra parameters for custom features not available in this client library. The content
   * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
   * key/value pair is serialized as if the key is a root-level field (serialized) name in this
   * param object. Effectively, this map is flattened to its parent instance.
   */
  @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
  Map<String, Object> extraParams;

  /** Include the normally redacted {@code webhook_endpoint.url} in the response. */
  @SerializedName("include")
  List<EventDestinationUpdateParams.Include> include;

  /** Metadata. */
  @SerializedName("metadata")
  Map<String, Object> metadata;

  /** A user-defined label for identifying the destination; it does not control routing. */
  @SerializedName("name")
  Object name;

  /**
   * New delivery target for the webhook endpoint. Live mode requires HTTPS; sandbox mode also
   * supports HTTP.
   */
  @SerializedName("webhook_endpoint")
  WebhookEndpoint webhookEndpoint;

  private EventDestinationUpdateParams(
      Object description,
      List<String> enabledEvents,
      Map<String, Object> eventFilters,
      Object eventFiltersApiVersion,
      Map<String, Object> extraParams,
      List<EventDestinationUpdateParams.Include> include,
      Map<String, Object> metadata,
      Object name,
      WebhookEndpoint webhookEndpoint) {
    this.description = description;
    this.enabledEvents = enabledEvents;
    this.eventFilters = eventFilters;
    this.eventFiltersApiVersion = eventFiltersApiVersion;
    this.extraParams = extraParams;
    this.include = include;
    this.metadata = metadata;
    this.name = name;
    this.webhookEndpoint = webhookEndpoint;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private Object description;

    private List<String> enabledEvents;

    private Map<String, Object> eventFilters;

    private Object eventFiltersApiVersion;

    private Map<String, Object> extraParams;

    private List<EventDestinationUpdateParams.Include> include;

    private Map<String, Object> metadata;

    private Object name;

    private WebhookEndpoint webhookEndpoint;

    /** Finalize and obtain parameter instance from this builder. */
    public EventDestinationUpdateParams build() {
      return new EventDestinationUpdateParams(
          this.description,
          this.enabledEvents,
          this.eventFilters,
          this.eventFiltersApiVersion,
          this.extraParams,
          this.include,
          this.metadata,
          this.name,
          this.webhookEndpoint);
    }

    /**
     * An optional user-defined description of the destination's purpose; it does not control
     * routing.
     */
    public Builder setDescription(String description) {
      this.description = description;
      return this;
    }

    /**
     * An optional user-defined description of the destination's purpose; it does not control
     * routing.
     */
    public Builder setDescription(EmptyParam description) {
      this.description = description;
      return this;
    }

    /**
     * Add an element to `enabledEvents` list. A list is initialized for the first `add/addAll`
     * call, and subsequent calls adds additional elements to the original list. See {@link
     * EventDestinationUpdateParams#enabledEvents} for the field documentation.
     */
    public Builder addEnabledEvent(String element) {
      if (this.enabledEvents == null) {
        this.enabledEvents = new ArrayList<>();
      }
      this.enabledEvents.add(element);
      return this;
    }

    /**
     * Add all elements to `enabledEvents` list. A list is initialized for the first `add/addAll`
     * call, and subsequent calls adds additional elements to the original list. See {@link
     * EventDestinationUpdateParams#enabledEvents} for the field documentation.
     */
    public Builder addAllEnabledEvent(List<String> elements) {
      if (this.enabledEvents == null) {
        this.enabledEvents = new ArrayList<>();
      }
      this.enabledEvents.addAll(elements);
      return this;
    }

    /**
     * Add a key/value pair to `eventFilters` map. A map is initialized for the first `put/putAll`
     * call, and subsequent calls add additional key/value pairs to the original map. See {@link
     * EventDestinationUpdateParams#eventFilters} for the field documentation.
     */
    public Builder putEventFilter(String key, EventDestinationUpdateParams.EventFilter value) {
      if (this.eventFilters == null) {
        this.eventFilters = new HashMap<>();
      }
      this.eventFilters.put(key, value);
      return this;
    }

    /**
     * Add a key/value pair to `eventFilters` map. A map is initialized for the first `put/putAll`
     * call, and subsequent calls add additional key/value pairs to the original map. See {@link
     * EventDestinationUpdateParams#eventFilters} for the field documentation.
     */
    public Builder putEventFilter(String key, EmptyParam value) {
      if (this.eventFilters == null) {
        this.eventFilters = new HashMap<>();
      }
      this.eventFilters.put(key, value);
      return this;
    }

    /**
     * Add all map key/value pairs to `eventFilters` map. A map is initialized for the first
     * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
     * Map values can only be one of the following types: `EventFilter`, `EmptyParam`. See {@link
     * EventDestinationUpdateParams#eventFilters} for the field documentation.
     */
    public Builder putAllEventFilter(Map<String, Object> map) {
      if (!map.values().stream()
          .allMatch(v -> v instanceof EventFilter || v instanceof EmptyParam)) {
        throw new IllegalArgumentException(
            "All map values must one of the following types: EventFilter, EmptyParam");
      }
      if (this.eventFilters == null) {
        this.eventFilters = new HashMap<>();
      }
      this.eventFilters.putAll(map);
      return this;
    }

    /**
     * Stripe API version used to compile filters changed by this update. When omitted, the stored
     * version is kept. The first filters added to a destination use the request Stripe-Version when
     * this field is omitted.
     */
    public Builder setEventFiltersApiVersion(String eventFiltersApiVersion) {
      this.eventFiltersApiVersion = eventFiltersApiVersion;
      return this;
    }

    /**
     * Stripe API version used to compile filters changed by this update. When omitted, the stored
     * version is kept. The first filters added to a destination use the request Stripe-Version when
     * this field is omitted.
     */
    public Builder setEventFiltersApiVersion(EmptyParam eventFiltersApiVersion) {
      this.eventFiltersApiVersion = eventFiltersApiVersion;
      return this;
    }

    /**
     * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
     * call, and subsequent calls add additional key/value pairs to the original map. See {@link
     * EventDestinationUpdateParams#extraParams} for the field documentation.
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
     * See {@link EventDestinationUpdateParams#extraParams} for the field documentation.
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
     * EventDestinationUpdateParams#include} for the field documentation.
     */
    public Builder addInclude(EventDestinationUpdateParams.Include element) {
      if (this.include == null) {
        this.include = new ArrayList<>();
      }
      this.include.add(element);
      return this;
    }

    /**
     * Add all elements to `include` list. A list is initialized for the first `add/addAll` call,
     * and subsequent calls adds additional elements to the original list. See {@link
     * EventDestinationUpdateParams#include} for the field documentation.
     */
    public Builder addAllInclude(List<EventDestinationUpdateParams.Include> elements) {
      if (this.include == null) {
        this.include = new ArrayList<>();
      }
      this.include.addAll(elements);
      return this;
    }

    /**
     * Add a key/value pair to `metadata` map. A map is initialized for the first `put/putAll` call,
     * and subsequent calls add additional key/value pairs to the original map. See {@link
     * EventDestinationUpdateParams#metadata} for the field documentation.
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
     * EventDestinationUpdateParams#metadata} for the field documentation.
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
     * EventDestinationUpdateParams#metadata} for the field documentation.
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

    /** A user-defined label for identifying the destination; it does not control routing. */
    public Builder setName(String name) {
      this.name = name;
      return this;
    }

    /** A user-defined label for identifying the destination; it does not control routing. */
    public Builder setName(EmptyParam name) {
      this.name = name;
      return this;
    }

    /**
     * New delivery target for the webhook endpoint. Live mode requires HTTPS; sandbox mode also
     * supports HTTP.
     */
    public Builder setWebhookEndpoint(
        EventDestinationUpdateParams.WebhookEndpoint webhookEndpoint) {
      this.webhookEndpoint = webhookEndpoint;
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class EventFilter {
    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** <strong>Required.</strong> The language of the filter expression. */
    @SerializedName("language")
    Language language;

    /**
     * <strong>Required.</strong> The TypeScript expression. Present when language is typescript.
     */
    @SerializedName("typescript")
    Typescript typescript;

    private EventFilter(Map<String, Object> extraParams, Language language, Typescript typescript) {
      this.extraParams = extraParams;
      this.language = language;
      this.typescript = typescript;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Map<String, Object> extraParams;

      private Language language;

      private Typescript typescript;

      /** Finalize and obtain parameter instance from this builder. */
      public EventDestinationUpdateParams.EventFilter build() {
        return new EventDestinationUpdateParams.EventFilter(
            this.extraParams, this.language, this.typescript);
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * EventDestinationUpdateParams.EventFilter#extraParams} for the field documentation.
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
       * See {@link EventDestinationUpdateParams.EventFilter#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** <strong>Required.</strong> The language of the filter expression. */
      public Builder setLanguage(EventDestinationUpdateParams.EventFilter.Language language) {
        this.language = language;
        return this;
      }

      /**
       * <strong>Required.</strong> The TypeScript expression. Present when language is typescript.
       */
      public Builder setTypescript(EventDestinationUpdateParams.EventFilter.Typescript typescript) {
        this.typescript = typescript;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class Typescript {
      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * <strong>Required.</strong> TypeScript expression evaluated against the thin event. Must
       * return a boolean.
       */
      @SerializedName("source")
      Object source;

      private Typescript(Map<String, Object> extraParams, Object source) {
        this.extraParams = extraParams;
        this.source = source;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private Object source;

        /** Finalize and obtain parameter instance from this builder. */
        public EventDestinationUpdateParams.EventFilter.Typescript build() {
          return new EventDestinationUpdateParams.EventFilter.Typescript(
              this.extraParams, this.source);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link EventDestinationUpdateParams.EventFilter.Typescript#extraParams} for the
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
         * map. See {@link EventDestinationUpdateParams.EventFilter.Typescript#extraParams} for the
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
         * <strong>Required.</strong> TypeScript expression evaluated against the thin event. Must
         * return a boolean.
         */
        public Builder setSource(String source) {
          this.source = source;
          return this;
        }

        /**
         * <strong>Required.</strong> TypeScript expression evaluated against the thin event. Must
         * return a boolean.
         */
        public Builder setSource(EmptyParam source) {
          this.source = source;
          return this;
        }
      }
    }

    public enum Language implements ApiRequestParams.EnumParam {
      @SerializedName("typescript")
      TYPESCRIPT("typescript");

      @Getter(onMethod_ = {@Override})
      private final String value;

      Language(String value) {
        this.value = value;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class WebhookEndpoint {
    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /**
     * <strong>Required.</strong> The URL where Stripe sends matching events. Live mode requires
     * HTTPS; sandbox mode also supports HTTP.
     */
    @SerializedName("url")
    Object url;

    private WebhookEndpoint(Map<String, Object> extraParams, Object url) {
      this.extraParams = extraParams;
      this.url = url;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Map<String, Object> extraParams;

      private Object url;

      /** Finalize and obtain parameter instance from this builder. */
      public EventDestinationUpdateParams.WebhookEndpoint build() {
        return new EventDestinationUpdateParams.WebhookEndpoint(this.extraParams, this.url);
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * EventDestinationUpdateParams.WebhookEndpoint#extraParams} for the field documentation.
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
       * See {@link EventDestinationUpdateParams.WebhookEndpoint#extraParams} for the field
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
       * <strong>Required.</strong> The URL where Stripe sends matching events. Live mode requires
       * HTTPS; sandbox mode also supports HTTP.
       */
      public Builder setUrl(String url) {
        this.url = url;
        return this;
      }

      /**
       * <strong>Required.</strong> The URL where Stripe sends matching events. Live mode requires
       * HTTPS; sandbox mode also supports HTTP.
       */
      public Builder setUrl(EmptyParam url) {
        this.url = url;
        return this;
      }
    }
  }

  public enum Include implements ApiRequestParams.EnumParam {
    @SerializedName("webhook_endpoint.url")
    WEBHOOK_ENDPOINT__URL("webhook_endpoint.url");

    @Getter(onMethod_ = {@Override})
    private final String value;

    Include(String value) {
      this.value = value;
    }
  }
}
