// File generated from our OpenAPI spec
package com.stripe.param.v2.core;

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
public class EventDestinationCreateParams extends ApiRequestParams {
  /** AWS account and region where Stripe creates the EventBridge partner event source. */
  @SerializedName("amazon_eventbridge")
  AmazonEventbridge amazonEventbridge;

  /** Azure subscription, resource group, and region where Stripe creates the partner topic. */
  @SerializedName("azure_event_grid")
  AzureEventGrid azureEventGrid;

  /** An optional user-defined description of the destination's purpose. */
  @SerializedName("description")
  String description;

  /**
   * <strong>Required.</strong> The list of event types enabled for delivery to this destination.
   */
  @SerializedName("enabled_events")
  List<String> enabledEvents;

  /**
   * Filters keyed by event type. Omit this field or pass an empty object to deliver every enabled
   * event. Null is invalid.
   */
  @SerializedName("event_filters")
  Map<String, EventDestinationCreateParams.EventFilter> eventFilters;

  /**
   * Stripe API version used to compile every filter. Defaults to the request Stripe-Version when
   * omitted. Only released GA versions from 2026-03-25.dahlia through the latest released GA
   * version are accepted.
   */
  @SerializedName("event_filters_api_version")
  String eventFiltersApiVersion;

  /** <strong>Required.</strong> Whether to deliver as snapshot or thin events. */
  @SerializedName("event_payload")
  EventPayload eventPayload;

  /**
   * The account or organization scopes that can supply events. Use this with {@code enabled_events}
   * to define the subscription. {@code @self}: Receive events from the account that owns the event
   * destination. {@code @accounts}: Receive events emitted from other accounts you manage,
   * including your v1 and v2 accounts. {@code @organization_members}: Receive events from accounts
   * directly linked to the organization. {@code @organization_members/@accounts}: Receive events
   * from all accounts connected to any platform accounts in the organization.
   */
  @SerializedName("events_from")
  List<String> eventsFrom;

  /**
   * Map of extra parameters for custom features not available in this client library. The content
   * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
   * key/value pair is serialized as if the key is a root-level field (serialized) name in this
   * param object. Effectively, this map is flattened to its parent instance.
   */
  @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
  Map<String, Object> extraParams;

  /**
   * Include normally redacted webhook fields in the create response. Public API clients must
   * include {@code webhook_endpoint.signing_secret} to receive the signing secret.
   */
  @SerializedName("include")
  List<EventDestinationCreateParams.Include> include;

  /** User-defined key/value data for the destination. */
  @SerializedName("metadata")
  Map<String, String> metadata;

  /** <strong>Required.</strong> A user-defined label for identifying the destination. */
  @SerializedName("name")
  String name;

  /**
   * For snapshot events only, the Stripe API version used to render event objects; do not provide
   * this for thin events.
   */
  @SerializedName("snapshot_api_version")
  String snapshotApiVersion;

  /**
   * The initial status of the destination. Defaults to {@code enabled}. A destination created as
   * {@code disabled} receives no delivery attempts until it is enabled. After creation, use the
   * enable and disable actions to change the status.
   */
  @SerializedName("status")
  Status status;

  /**
   * <strong>Required.</strong> The delivery transport. Chosen when the destination is created and
   * cannot be changed by update.
   */
  @SerializedName("type")
  Type type;

  /**
   * Delivery target for the webhook endpoint. Live mode requires HTTPS; sandbox mode also supports
   * HTTP.
   */
  @SerializedName("webhook_endpoint")
  WebhookEndpoint webhookEndpoint;

  private EventDestinationCreateParams(
      AmazonEventbridge amazonEventbridge,
      AzureEventGrid azureEventGrid,
      String description,
      List<String> enabledEvents,
      Map<String, EventDestinationCreateParams.EventFilter> eventFilters,
      String eventFiltersApiVersion,
      EventPayload eventPayload,
      List<String> eventsFrom,
      Map<String, Object> extraParams,
      List<EventDestinationCreateParams.Include> include,
      Map<String, String> metadata,
      String name,
      String snapshotApiVersion,
      Status status,
      Type type,
      WebhookEndpoint webhookEndpoint) {
    this.amazonEventbridge = amazonEventbridge;
    this.azureEventGrid = azureEventGrid;
    this.description = description;
    this.enabledEvents = enabledEvents;
    this.eventFilters = eventFilters;
    this.eventFiltersApiVersion = eventFiltersApiVersion;
    this.eventPayload = eventPayload;
    this.eventsFrom = eventsFrom;
    this.extraParams = extraParams;
    this.include = include;
    this.metadata = metadata;
    this.name = name;
    this.snapshotApiVersion = snapshotApiVersion;
    this.status = status;
    this.type = type;
    this.webhookEndpoint = webhookEndpoint;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private AmazonEventbridge amazonEventbridge;

    private AzureEventGrid azureEventGrid;

    private String description;

    private List<String> enabledEvents;

    private Map<String, EventDestinationCreateParams.EventFilter> eventFilters;

    private String eventFiltersApiVersion;

    private EventPayload eventPayload;

    private List<String> eventsFrom;

    private Map<String, Object> extraParams;

    private List<EventDestinationCreateParams.Include> include;

    private Map<String, String> metadata;

    private String name;

    private String snapshotApiVersion;

    private Status status;

    private Type type;

    private WebhookEndpoint webhookEndpoint;

    /** Finalize and obtain parameter instance from this builder. */
    public EventDestinationCreateParams build() {
      return new EventDestinationCreateParams(
          this.amazonEventbridge,
          this.azureEventGrid,
          this.description,
          this.enabledEvents,
          this.eventFilters,
          this.eventFiltersApiVersion,
          this.eventPayload,
          this.eventsFrom,
          this.extraParams,
          this.include,
          this.metadata,
          this.name,
          this.snapshotApiVersion,
          this.status,
          this.type,
          this.webhookEndpoint);
    }

    /** AWS account and region where Stripe creates the EventBridge partner event source. */
    public Builder setAmazonEventbridge(
        EventDestinationCreateParams.AmazonEventbridge amazonEventbridge) {
      this.amazonEventbridge = amazonEventbridge;
      return this;
    }

    /** Azure subscription, resource group, and region where Stripe creates the partner topic. */
    public Builder setAzureEventGrid(EventDestinationCreateParams.AzureEventGrid azureEventGrid) {
      this.azureEventGrid = azureEventGrid;
      return this;
    }

    /** An optional user-defined description of the destination's purpose. */
    public Builder setDescription(String description) {
      this.description = description;
      return this;
    }

    /**
     * Add an element to `enabledEvents` list. A list is initialized for the first `add/addAll`
     * call, and subsequent calls adds additional elements to the original list. See {@link
     * EventDestinationCreateParams#enabledEvents} for the field documentation.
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
     * EventDestinationCreateParams#enabledEvents} for the field documentation.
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
     * EventDestinationCreateParams#eventFilters} for the field documentation.
     */
    public Builder putEventFilter(String key, EventDestinationCreateParams.EventFilter value) {
      if (this.eventFilters == null) {
        this.eventFilters = new HashMap<>();
      }
      this.eventFilters.put(key, value);
      return this;
    }

    /**
     * Add all map key/value pairs to `eventFilters` map. A map is initialized for the first
     * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
     * See {@link EventDestinationCreateParams#eventFilters} for the field documentation.
     */
    public Builder putAllEventFilter(Map<String, EventDestinationCreateParams.EventFilter> map) {
      if (this.eventFilters == null) {
        this.eventFilters = new HashMap<>();
      }
      this.eventFilters.putAll(map);
      return this;
    }

    /**
     * Stripe API version used to compile every filter. Defaults to the request Stripe-Version when
     * omitted. Only released GA versions from 2026-03-25.dahlia through the latest released GA
     * version are accepted.
     */
    public Builder setEventFiltersApiVersion(String eventFiltersApiVersion) {
      this.eventFiltersApiVersion = eventFiltersApiVersion;
      return this;
    }

    /** <strong>Required.</strong> Whether to deliver as snapshot or thin events. */
    public Builder setEventPayload(EventDestinationCreateParams.EventPayload eventPayload) {
      this.eventPayload = eventPayload;
      return this;
    }

    /**
     * Add an element to `eventsFrom` list. A list is initialized for the first `add/addAll` call,
     * and subsequent calls adds additional elements to the original list. See {@link
     * EventDestinationCreateParams#eventsFrom} for the field documentation.
     */
    public Builder addEventsFrom(String element) {
      if (this.eventsFrom == null) {
        this.eventsFrom = new ArrayList<>();
      }
      this.eventsFrom.add(element);
      return this;
    }

    /**
     * Add all elements to `eventsFrom` list. A list is initialized for the first `add/addAll` call,
     * and subsequent calls adds additional elements to the original list. See {@link
     * EventDestinationCreateParams#eventsFrom} for the field documentation.
     */
    public Builder addAllEventsFrom(List<String> elements) {
      if (this.eventsFrom == null) {
        this.eventsFrom = new ArrayList<>();
      }
      this.eventsFrom.addAll(elements);
      return this;
    }

    /**
     * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
     * call, and subsequent calls add additional key/value pairs to the original map. See {@link
     * EventDestinationCreateParams#extraParams} for the field documentation.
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
     * See {@link EventDestinationCreateParams#extraParams} for the field documentation.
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
     * EventDestinationCreateParams#include} for the field documentation.
     */
    public Builder addInclude(EventDestinationCreateParams.Include element) {
      if (this.include == null) {
        this.include = new ArrayList<>();
      }
      this.include.add(element);
      return this;
    }

    /**
     * Add all elements to `include` list. A list is initialized for the first `add/addAll` call,
     * and subsequent calls adds additional elements to the original list. See {@link
     * EventDestinationCreateParams#include} for the field documentation.
     */
    public Builder addAllInclude(List<EventDestinationCreateParams.Include> elements) {
      if (this.include == null) {
        this.include = new ArrayList<>();
      }
      this.include.addAll(elements);
      return this;
    }

    /**
     * Add a key/value pair to `metadata` map. A map is initialized for the first `put/putAll` call,
     * and subsequent calls add additional key/value pairs to the original map. See {@link
     * EventDestinationCreateParams#metadata} for the field documentation.
     */
    public Builder putMetadata(String key, String value) {
      if (this.metadata == null) {
        this.metadata = new HashMap<>();
      }
      this.metadata.put(key, value);
      return this;
    }

    /**
     * Add all map key/value pairs to `metadata` map. A map is initialized for the first
     * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
     * See {@link EventDestinationCreateParams#metadata} for the field documentation.
     */
    public Builder putAllMetadata(Map<String, String> map) {
      if (this.metadata == null) {
        this.metadata = new HashMap<>();
      }
      this.metadata.putAll(map);
      return this;
    }

    /** <strong>Required.</strong> A user-defined label for identifying the destination. */
    public Builder setName(String name) {
      this.name = name;
      return this;
    }

    /**
     * For snapshot events only, the Stripe API version used to render event objects; do not provide
     * this for thin events.
     */
    public Builder setSnapshotApiVersion(String snapshotApiVersion) {
      this.snapshotApiVersion = snapshotApiVersion;
      return this;
    }

    /**
     * The initial status of the destination. Defaults to {@code enabled}. A destination created as
     * {@code disabled} receives no delivery attempts until it is enabled. After creation, use the
     * enable and disable actions to change the status.
     */
    public Builder setStatus(EventDestinationCreateParams.Status status) {
      this.status = status;
      return this;
    }

    /**
     * <strong>Required.</strong> The delivery transport. Chosen when the destination is created and
     * cannot be changed by update.
     */
    public Builder setType(EventDestinationCreateParams.Type type) {
      this.type = type;
      return this;
    }

    /**
     * Delivery target for the webhook endpoint. Live mode requires HTTPS; sandbox mode also
     * supports HTTP.
     */
    public Builder setWebhookEndpoint(
        EventDestinationCreateParams.WebhookEndpoint webhookEndpoint) {
      this.webhookEndpoint = webhookEndpoint;
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class AmazonEventbridge {
    /**
     * <strong>Required.</strong> Your AWS account where Stripe creates the partner event source.
     */
    @SerializedName("aws_account_id")
    String awsAccountId;

    /** <strong>Required.</strong> The AWS region where Stripe creates the partner event source. */
    @SerializedName("aws_region")
    String awsRegion;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    private AmazonEventbridge(
        String awsAccountId, String awsRegion, Map<String, Object> extraParams) {
      this.awsAccountId = awsAccountId;
      this.awsRegion = awsRegion;
      this.extraParams = extraParams;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private String awsAccountId;

      private String awsRegion;

      private Map<String, Object> extraParams;

      /** Finalize and obtain parameter instance from this builder. */
      public EventDestinationCreateParams.AmazonEventbridge build() {
        return new EventDestinationCreateParams.AmazonEventbridge(
            this.awsAccountId, this.awsRegion, this.extraParams);
      }

      /**
       * <strong>Required.</strong> Your AWS account where Stripe creates the partner event source.
       */
      public Builder setAwsAccountId(String awsAccountId) {
        this.awsAccountId = awsAccountId;
        return this;
      }

      /**
       * <strong>Required.</strong> The AWS region where Stripe creates the partner event source.
       */
      public Builder setAwsRegion(String awsRegion) {
        this.awsRegion = awsRegion;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * EventDestinationCreateParams.AmazonEventbridge#extraParams} for the field documentation.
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
       * See {@link EventDestinationCreateParams.AmazonEventbridge#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class AzureEventGrid {
    /** <strong>Required.</strong> The Azure region where Stripe creates the partner topic. */
    @SerializedName("azure_region")
    String azureRegion;

    /**
     * <strong>Required.</strong> The Azure resource group where Stripe creates the partner topic.
     */
    @SerializedName("azure_resource_group_name")
    String azureResourceGroupName;

    /** <strong>Required.</strong> The Azure subscription where Stripe creates the partner topic. */
    @SerializedName("azure_subscription_id")
    String azureSubscriptionId;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    private AzureEventGrid(
        String azureRegion,
        String azureResourceGroupName,
        String azureSubscriptionId,
        Map<String, Object> extraParams) {
      this.azureRegion = azureRegion;
      this.azureResourceGroupName = azureResourceGroupName;
      this.azureSubscriptionId = azureSubscriptionId;
      this.extraParams = extraParams;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private String azureRegion;

      private String azureResourceGroupName;

      private String azureSubscriptionId;

      private Map<String, Object> extraParams;

      /** Finalize and obtain parameter instance from this builder. */
      public EventDestinationCreateParams.AzureEventGrid build() {
        return new EventDestinationCreateParams.AzureEventGrid(
            this.azureRegion,
            this.azureResourceGroupName,
            this.azureSubscriptionId,
            this.extraParams);
      }

      /** <strong>Required.</strong> The Azure region where Stripe creates the partner topic. */
      public Builder setAzureRegion(String azureRegion) {
        this.azureRegion = azureRegion;
        return this;
      }

      /**
       * <strong>Required.</strong> The Azure resource group where Stripe creates the partner topic.
       */
      public Builder setAzureResourceGroupName(String azureResourceGroupName) {
        this.azureResourceGroupName = azureResourceGroupName;
        return this;
      }

      /**
       * <strong>Required.</strong> The Azure subscription where Stripe creates the partner topic.
       */
      public Builder setAzureSubscriptionId(String azureSubscriptionId) {
        this.azureSubscriptionId = azureSubscriptionId;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * EventDestinationCreateParams.AzureEventGrid#extraParams} for the field documentation.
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
       * See {@link EventDestinationCreateParams.AzureEventGrid#extraParams} for the field
       * documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }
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
      public EventDestinationCreateParams.EventFilter build() {
        return new EventDestinationCreateParams.EventFilter(
            this.extraParams, this.language, this.typescript);
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * EventDestinationCreateParams.EventFilter#extraParams} for the field documentation.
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
       * See {@link EventDestinationCreateParams.EventFilter#extraParams} for the field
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
      public Builder setLanguage(EventDestinationCreateParams.EventFilter.Language language) {
        this.language = language;
        return this;
      }

      /**
       * <strong>Required.</strong> The TypeScript expression. Present when language is typescript.
       */
      public Builder setTypescript(EventDestinationCreateParams.EventFilter.Typescript typescript) {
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
      String source;

      private Typescript(Map<String, Object> extraParams, String source) {
        this.extraParams = extraParams;
        this.source = source;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Map<String, Object> extraParams;

        private String source;

        /** Finalize and obtain parameter instance from this builder. */
        public EventDestinationCreateParams.EventFilter.Typescript build() {
          return new EventDestinationCreateParams.EventFilter.Typescript(
              this.extraParams, this.source);
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link EventDestinationCreateParams.EventFilter.Typescript#extraParams} for the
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
         * map. See {@link EventDestinationCreateParams.EventFilter.Typescript#extraParams} for the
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
    String url;

    private WebhookEndpoint(Map<String, Object> extraParams, String url) {
      this.extraParams = extraParams;
      this.url = url;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Map<String, Object> extraParams;

      private String url;

      /** Finalize and obtain parameter instance from this builder. */
      public EventDestinationCreateParams.WebhookEndpoint build() {
        return new EventDestinationCreateParams.WebhookEndpoint(this.extraParams, this.url);
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * EventDestinationCreateParams.WebhookEndpoint#extraParams} for the field documentation.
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
       * See {@link EventDestinationCreateParams.WebhookEndpoint#extraParams} for the field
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
    }
  }

  public enum EventPayload implements ApiRequestParams.EnumParam {
    @SerializedName("snapshot")
    SNAPSHOT("snapshot"),

    @SerializedName("thin")
    THIN("thin");

    @Getter(onMethod_ = {@Override})
    private final String value;

    EventPayload(String value) {
      this.value = value;
    }
  }

  public enum Include implements ApiRequestParams.EnumParam {
    @SerializedName("webhook_endpoint.signing_secret")
    WEBHOOK_ENDPOINT__SIGNING_SECRET("webhook_endpoint.signing_secret"),

    @SerializedName("webhook_endpoint.url")
    WEBHOOK_ENDPOINT__URL("webhook_endpoint.url");

    @Getter(onMethod_ = {@Override})
    private final String value;

    Include(String value) {
      this.value = value;
    }
  }

  public enum Status implements ApiRequestParams.EnumParam {
    @SerializedName("disabled")
    DISABLED("disabled"),

    @SerializedName("enabled")
    ENABLED("enabled");

    @Getter(onMethod_ = {@Override})
    private final String value;

    Status(String value) {
      this.value = value;
    }
  }

  public enum Type implements ApiRequestParams.EnumParam {
    @SerializedName("amazon_eventbridge")
    AMAZON_EVENTBRIDGE("amazon_eventbridge"),

    @SerializedName("azure_event_grid")
    AZURE_EVENT_GRID("azure_event_grid"),

    @SerializedName("webhook_endpoint")
    WEBHOOK_ENDPOINT("webhook_endpoint");

    @Getter(onMethod_ = {@Override})
    private final String value;

    Type(String value) {
      this.value = value;
    }
  }
}
