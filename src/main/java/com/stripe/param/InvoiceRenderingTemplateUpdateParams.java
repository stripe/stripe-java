// File generated from our OpenAPI spec
package com.stripe.param;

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
public class InvoiceRenderingTemplateUpdateParams extends ApiRequestParams {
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
   * Deprecated: use rendering_settings.line_items.hidden_if_zero. Controls how individual line
   * items are displayed on the invoice, visible to customers.
   */
  @SerializedName("line_item_policy")
  Object lineItemPolicy;

  /**
   * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can attach
   * to an object. This can be useful for storing additional information about the object in a
   * structured format.
   */
  @SerializedName("metadata")
  Object metadata;

  /** Nickname for the template that is hidden from customers. */
  @SerializedName("nickname")
  Object nickname;

  /** Rendering settings for invoices using this template. */
  @SerializedName("rendering_settings")
  RenderingSettings renderingSettings;

  /**
   * Deprecated: use rendering_settings.line_items.summary_items. Controls the grouping of line
   * items into summary items which are displayed on the invoice, visible to customers. The policies
   * are applied in order - only ungrouped line items from the previous policy are considered by the
   * following policies.
   */
  @SerializedName("summary_item_policies")
  Object summaryItemPolicies;

  private InvoiceRenderingTemplateUpdateParams(
      List<String> expand,
      Map<String, Object> extraParams,
      Object lineItemPolicy,
      Object metadata,
      Object nickname,
      RenderingSettings renderingSettings,
      Object summaryItemPolicies) {
    this.expand = expand;
    this.extraParams = extraParams;
    this.lineItemPolicy = lineItemPolicy;
    this.metadata = metadata;
    this.nickname = nickname;
    this.renderingSettings = renderingSettings;
    this.summaryItemPolicies = summaryItemPolicies;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private List<String> expand;

    private Map<String, Object> extraParams;

    private Object lineItemPolicy;

    private Object metadata;

    private Object nickname;

    private RenderingSettings renderingSettings;

    private Object summaryItemPolicies;

    /** Finalize and obtain parameter instance from this builder. */
    public InvoiceRenderingTemplateUpdateParams build() {
      return new InvoiceRenderingTemplateUpdateParams(
          this.expand,
          this.extraParams,
          this.lineItemPolicy,
          this.metadata,
          this.nickname,
          this.renderingSettings,
          this.summaryItemPolicies);
    }

    /**
     * Add an element to `expand` list. A list is initialized for the first `add/addAll` call, and
     * subsequent calls adds additional elements to the original list. See {@link
     * InvoiceRenderingTemplateUpdateParams#expand} for the field documentation.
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
     * InvoiceRenderingTemplateUpdateParams#expand} for the field documentation.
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
     * InvoiceRenderingTemplateUpdateParams#extraParams} for the field documentation.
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
     * See {@link InvoiceRenderingTemplateUpdateParams#extraParams} for the field documentation.
     */
    public Builder putAllExtraParam(Map<String, Object> map) {
      if (this.extraParams == null) {
        this.extraParams = new HashMap<>();
      }
      this.extraParams.putAll(map);
      return this;
    }

    /**
     * Deprecated: use rendering_settings.line_items.hidden_if_zero. Controls how individual line
     * items are displayed on the invoice, visible to customers.
     */
    public Builder setLineItemPolicy(
        InvoiceRenderingTemplateUpdateParams.LineItemPolicy lineItemPolicy) {
      this.lineItemPolicy = lineItemPolicy;
      return this;
    }

    /**
     * Deprecated: use rendering_settings.line_items.hidden_if_zero. Controls how individual line
     * items are displayed on the invoice, visible to customers.
     */
    public Builder setLineItemPolicy(EmptyParam lineItemPolicy) {
      this.lineItemPolicy = lineItemPolicy;
      return this;
    }

    /**
     * Add a key/value pair to `metadata` map. A map is initialized for the first `put/putAll` call,
     * and subsequent calls add additional key/value pairs to the original map. See {@link
     * InvoiceRenderingTemplateUpdateParams#metadata} for the field documentation.
     */
    @SuppressWarnings("unchecked")
    public Builder putMetadata(String key, String value) {
      if (this.metadata == null || this.metadata instanceof EmptyParam) {
        this.metadata = new HashMap<String, String>();
      }
      ((Map<String, String>) this.metadata).put(key, value);
      return this;
    }

    /**
     * Add all map key/value pairs to `metadata` map. A map is initialized for the first
     * `put/putAll` call, and subsequent calls add additional key/value pairs to the original map.
     * See {@link InvoiceRenderingTemplateUpdateParams#metadata} for the field documentation.
     */
    @SuppressWarnings("unchecked")
    public Builder putAllMetadata(Map<String, String> map) {
      if (this.metadata == null || this.metadata instanceof EmptyParam) {
        this.metadata = new HashMap<String, String>();
      }
      ((Map<String, String>) this.metadata).putAll(map);
      return this;
    }

    /**
     * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can attach
     * to an object. This can be useful for storing additional information about the object in a
     * structured format.
     */
    public Builder setMetadata(EmptyParam metadata) {
      this.metadata = metadata;
      return this;
    }

    /**
     * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can attach
     * to an object. This can be useful for storing additional information about the object in a
     * structured format.
     */
    public Builder setMetadata(Map<String, String> metadata) {
      this.metadata = metadata;
      return this;
    }

    /** Nickname for the template that is hidden from customers. */
    public Builder setNickname(String nickname) {
      this.nickname = nickname;
      return this;
    }

    /** Nickname for the template that is hidden from customers. */
    public Builder setNickname(EmptyParam nickname) {
      this.nickname = nickname;
      return this;
    }

    /** Rendering settings for invoices using this template. */
    public Builder setRenderingSettings(
        InvoiceRenderingTemplateUpdateParams.RenderingSettings renderingSettings) {
      this.renderingSettings = renderingSettings;
      return this;
    }

    /**
     * Add an element to `summaryItemPolicies` list. A list is initialized for the first
     * `add/addAll` call, and subsequent calls adds additional elements to the original list. See
     * {@link InvoiceRenderingTemplateUpdateParams#summaryItemPolicies} for the field documentation.
     */
    @SuppressWarnings("unchecked")
    public Builder addSummaryItemPolicy(
        InvoiceRenderingTemplateUpdateParams.SummaryItemPolicy element) {
      if (this.summaryItemPolicies == null || this.summaryItemPolicies instanceof EmptyParam) {
        this.summaryItemPolicies =
            new ArrayList<InvoiceRenderingTemplateUpdateParams.SummaryItemPolicy>();
      }
      ((List<InvoiceRenderingTemplateUpdateParams.SummaryItemPolicy>) this.summaryItemPolicies)
          .add(element);
      return this;
    }

    /**
     * Add all elements to `summaryItemPolicies` list. A list is initialized for the first
     * `add/addAll` call, and subsequent calls adds additional elements to the original list. See
     * {@link InvoiceRenderingTemplateUpdateParams#summaryItemPolicies} for the field documentation.
     */
    @SuppressWarnings("unchecked")
    public Builder addAllSummaryItemPolicy(
        List<InvoiceRenderingTemplateUpdateParams.SummaryItemPolicy> elements) {
      if (this.summaryItemPolicies == null || this.summaryItemPolicies instanceof EmptyParam) {
        this.summaryItemPolicies =
            new ArrayList<InvoiceRenderingTemplateUpdateParams.SummaryItemPolicy>();
      }
      ((List<InvoiceRenderingTemplateUpdateParams.SummaryItemPolicy>) this.summaryItemPolicies)
          .addAll(elements);
      return this;
    }

    /**
     * Deprecated: use rendering_settings.line_items.summary_items. Controls the grouping of line
     * items into summary items which are displayed on the invoice, visible to customers. The
     * policies are applied in order - only ungrouped line items from the previous policy are
     * considered by the following policies.
     */
    public Builder setSummaryItemPolicies(EmptyParam summaryItemPolicies) {
      this.summaryItemPolicies = summaryItemPolicies;
      return this;
    }

    /**
     * Deprecated: use rendering_settings.line_items.summary_items. Controls the grouping of line
     * items into summary items which are displayed on the invoice, visible to customers. The
     * policies are applied in order - only ungrouped line items from the previous policy are
     * considered by the following policies.
     */
    public Builder setSummaryItemPolicies(
        List<InvoiceRenderingTemplateUpdateParams.SummaryItemPolicy> summaryItemPolicies) {
      this.summaryItemPolicies = summaryItemPolicies;
      return this;
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class LineItemPolicy {
    /**
     * A CEL expression that takes a line item and returns a boolean indicating whether to display
     * it on the invoice.
     */
    @SerializedName("display")
    Object display;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    private LineItemPolicy(Object display, Map<String, Object> extraParams) {
      this.display = display;
      this.extraParams = extraParams;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Object display;

      private Map<String, Object> extraParams;

      /** Finalize and obtain parameter instance from this builder. */
      public InvoiceRenderingTemplateUpdateParams.LineItemPolicy build() {
        return new InvoiceRenderingTemplateUpdateParams.LineItemPolicy(
            this.display, this.extraParams);
      }

      /**
       * A CEL expression that takes a line item and returns a boolean indicating whether to display
       * it on the invoice.
       */
      public Builder setDisplay(String display) {
        this.display = display;
        return this;
      }

      /**
       * A CEL expression that takes a line item and returns a boolean indicating whether to display
       * it on the invoice.
       */
      public Builder setDisplay(EmptyParam display) {
        this.display = display;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * InvoiceRenderingTemplateUpdateParams.LineItemPolicy#extraParams} for the field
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
       * See {@link InvoiceRenderingTemplateUpdateParams.LineItemPolicy#extraParams} for the field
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
  public static class RenderingSettings {
    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /** Rendering settings for the invoice PDF. */
    @SerializedName("invoice_pdf")
    InvoicePdf invoicePdf;

    /** Rendering settings for invoice line items. */
    @SerializedName("line_items")
    Object lineItems;

    private RenderingSettings(
        Map<String, Object> extraParams, InvoicePdf invoicePdf, Object lineItems) {
      this.extraParams = extraParams;
      this.invoicePdf = invoicePdf;
      this.lineItems = lineItems;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private Map<String, Object> extraParams;

      private InvoicePdf invoicePdf;

      private Object lineItems;

      /** Finalize and obtain parameter instance from this builder. */
      public InvoiceRenderingTemplateUpdateParams.RenderingSettings build() {
        return new InvoiceRenderingTemplateUpdateParams.RenderingSettings(
            this.extraParams, this.invoicePdf, this.lineItems);
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * InvoiceRenderingTemplateUpdateParams.RenderingSettings#extraParams} for the field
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
       * See {@link InvoiceRenderingTemplateUpdateParams.RenderingSettings#extraParams} for the
       * field documentation.
       */
      public Builder putAllExtraParam(Map<String, Object> map) {
        if (this.extraParams == null) {
          this.extraParams = new HashMap<>();
        }
        this.extraParams.putAll(map);
        return this;
      }

      /** Rendering settings for the invoice PDF. */
      public Builder setInvoicePdf(
          InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf invoicePdf) {
        this.invoicePdf = invoicePdf;
        return this;
      }

      /** Rendering settings for invoice line items. */
      public Builder setLineItems(
          InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems lineItems) {
        this.lineItems = lineItems;
        return this;
      }

      /** Rendering settings for invoice line items. */
      public Builder setLineItems(EmptyParam lineItems) {
        this.lineItems = lineItems;
        return this;
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class InvoicePdf {
      /**
       * The complete replacement order of at most 20 invoice PDF blocks. Keys retain saved
       * configuration when its hash is omitted. Omitted custom blocks are removed; include every
       * default type exactly once. Omit blocks to preserve settings, or supply an empty string to
       * reset to defaults.
       */
      @SerializedName("blocks")
      Object blocks;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      private InvoicePdf(Object blocks, Map<String, Object> extraParams) {
        this.blocks = blocks;
        this.extraParams = extraParams;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Object blocks;

        private Map<String, Object> extraParams;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf build() {
          return new InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf(
              this.blocks, this.extraParams);
        }

        /**
         * Add an element to `blocks` list. A list is initialized for the first `add/addAll` call,
         * and subsequent calls adds additional elements to the original list. See {@link
         * InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf#blocks} for the field
         * documentation.
         */
        @SuppressWarnings("unchecked")
        public Builder addBlock(
            InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block element) {
          if (this.blocks == null || this.blocks instanceof EmptyParam) {
            this.blocks =
                new ArrayList<
                    InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block>();
          }
          ((List<InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block>)
                  this.blocks)
              .add(element);
          return this;
        }

        /**
         * Add all elements to `blocks` list. A list is initialized for the first `add/addAll` call,
         * and subsequent calls adds additional elements to the original list. See {@link
         * InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf#blocks} for the field
         * documentation.
         */
        @SuppressWarnings("unchecked")
        public Builder addAllBlock(
            List<InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block>
                elements) {
          if (this.blocks == null || this.blocks instanceof EmptyParam) {
            this.blocks =
                new ArrayList<
                    InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block>();
          }
          ((List<InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block>)
                  this.blocks)
              .addAll(elements);
          return this;
        }

        /**
         * The complete replacement order of at most 20 invoice PDF blocks. Keys retain saved
         * configuration when its hash is omitted. Omitted custom blocks are removed; include every
         * default type exactly once. Omit blocks to preserve settings, or supply an empty string to
         * reset to defaults.
         */
        public Builder setBlocks(EmptyParam blocks) {
          this.blocks = blocks;
          return this;
        }

        /**
         * The complete replacement order of at most 20 invoice PDF blocks. Keys retain saved
         * configuration when its hash is omitted. Omitted custom blocks are removed; include every
         * default type exactly once. Omit blocks to preserve settings, or supply an empty string to
         * reset to defaults.
         */
        public Builder setBlocks(
            List<InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block> blocks) {
          this.blocks = blocks;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link
         * InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf#extraParams} for the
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
         * map. See {@link
         * InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf#extraParams} for the
         * field documentation.
         */
        public Builder putAllExtraParam(Map<String, Object> map) {
          if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
          }
          this.extraParams.putAll(map);
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Block {
        /**
         * Configuration for a repeatable block whose HTML comes from a CEL expression. Omit this
         * hash on a keyed update to retain the saved expression; supply it to replace the
         * expression.
         */
        @SerializedName("custom_html_cel")
        CustomHtmlCel customHtmlCel;

        /**
         * Configuration for a repeatable literal text block. Omit this hash on a keyed update to
         * retain saved text; supply it to replace the text.
         */
        @SerializedName("custom_plain_text")
        CustomPlainText customPlainText;

        /** Configuration for a custom CEL text block. */
        @SerializedName("custom_plain_text_cel")
        CustomPlainTextCel customPlainTextCel;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /** A unique key within this template's blocks. Generated when omitted. */
        @SerializedName("key")
        Object key;

        /**
         * The type of content block. Required when updating a block without a key matching an
         * existing block in the current template version. For a matching key, omit type to retain
         * the existing type; if supplied, it must match.
         */
        @SerializedName("type")
        Type type;

        private Block(
            CustomHtmlCel customHtmlCel,
            CustomPlainText customPlainText,
            CustomPlainTextCel customPlainTextCel,
            Map<String, Object> extraParams,
            Object key,
            Type type) {
          this.customHtmlCel = customHtmlCel;
          this.customPlainText = customPlainText;
          this.customPlainTextCel = customPlainTextCel;
          this.extraParams = extraParams;
          this.key = key;
          this.type = type;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private CustomHtmlCel customHtmlCel;

          private CustomPlainText customPlainText;

          private CustomPlainTextCel customPlainTextCel;

          private Map<String, Object> extraParams;

          private Object key;

          private Type type;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block build() {
            return new InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block(
                this.customHtmlCel,
                this.customPlainText,
                this.customPlainTextCel,
                this.extraParams,
                this.key,
                this.type);
          }

          /**
           * Configuration for a repeatable block whose HTML comes from a CEL expression. Omit this
           * hash on a keyed update to retain the saved expression; supply it to replace the
           * expression.
           */
          public Builder setCustomHtmlCel(
              InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block.CustomHtmlCel
                  customHtmlCel) {
            this.customHtmlCel = customHtmlCel;
            return this;
          }

          /**
           * Configuration for a repeatable literal text block. Omit this hash on a keyed update to
           * retain saved text; supply it to replace the text.
           */
          public Builder setCustomPlainText(
              InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block
                      .CustomPlainText
                  customPlainText) {
            this.customPlainText = customPlainText;
            return this;
          }

          /** Configuration for a custom CEL text block. */
          public Builder setCustomPlainTextCel(
              InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block
                      .CustomPlainTextCel
                  customPlainTextCel) {
            this.customPlainTextCel = customPlainTextCel;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block#extraParams}
           * for the field documentation.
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
           * map. See {@link
           * InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block#extraParams}
           * for the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /** A unique key within this template's blocks. Generated when omitted. */
          public Builder setKey(String key) {
            this.key = key;
            return this;
          }

          /** A unique key within this template's blocks. Generated when omitted. */
          public Builder setKey(EmptyParam key) {
            this.key = key;
            return this;
          }

          /**
           * The type of content block. Required when updating a block without a key matching an
           * existing block in the current template version. For a matching key, omit type to retain
           * the existing type; if supplied, it must match.
           */
          public Builder setType(
              InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block.Type type) {
            this.type = type;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class CustomHtmlCel {
          /**
           * A CEL expression that returns an HTML string, at most 5,000 characters. Required when
           * {@code type} is {@code code_snippet}; rejected otherwise.
           */
          @SerializedName("code_snippet")
          Object codeSnippet;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /**
           * ID of a File containing one CEL expression that returns an HTML string, as UTF-8 text.
           * Required when {@code type} is {@code file}; rejected otherwise.
           */
          @SerializedName("file")
          Object file;

          /** <strong>Required.</strong> How the CEL expression is supplied. */
          @SerializedName("type")
          Type type;

          private CustomHtmlCel(
              Object codeSnippet, Map<String, Object> extraParams, Object file, Type type) {
            this.codeSnippet = codeSnippet;
            this.extraParams = extraParams;
            this.file = file;
            this.type = type;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Object codeSnippet;

            private Map<String, Object> extraParams;

            private Object file;

            private Type type;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block
                    .CustomHtmlCel
                build() {
              return new InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block
                  .CustomHtmlCel(this.codeSnippet, this.extraParams, this.file, this.type);
            }

            /**
             * A CEL expression that returns an HTML string, at most 5,000 characters. Required when
             * {@code type} is {@code code_snippet}; rejected otherwise.
             */
            public Builder setCodeSnippet(String codeSnippet) {
              this.codeSnippet = codeSnippet;
              return this;
            }

            /**
             * A CEL expression that returns an HTML string, at most 5,000 characters. Required when
             * {@code type} is {@code code_snippet}; rejected otherwise.
             */
            public Builder setCodeSnippet(EmptyParam codeSnippet) {
              this.codeSnippet = codeSnippet;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block.CustomHtmlCel#extraParams}
             * for the field documentation.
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block.CustomHtmlCel#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /**
             * ID of a File containing one CEL expression that returns an HTML string, as UTF-8
             * text. Required when {@code type} is {@code file}; rejected otherwise.
             */
            public Builder setFile(String file) {
              this.file = file;
              return this;
            }

            /**
             * ID of a File containing one CEL expression that returns an HTML string, as UTF-8
             * text. Required when {@code type} is {@code file}; rejected otherwise.
             */
            public Builder setFile(EmptyParam file) {
              this.file = file;
              return this;
            }

            /** <strong>Required.</strong> How the CEL expression is supplied. */
            public Builder setType(
                InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block
                        .CustomHtmlCel.Type
                    type) {
              this.type = type;
              return this;
            }
          }

          public enum Type implements ApiRequestParams.EnumParam {
            @SerializedName("code_snippet")
            CODE_SNIPPET("code_snippet"),

            @SerializedName("file")
            FILE("file");

            @Getter(onMethod_ = {@Override})
            private final String value;

            Type(String value) {
              this.value = value;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class CustomPlainText {
          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          /**
           * <strong>Required.</strong> Literal text to render, preserving whitespace and newlines.
           * Required, at most 10,000 characters; an empty string renders no text.
           */
          @SerializedName("plain_text")
          Object plainText;

          private CustomPlainText(Map<String, Object> extraParams, Object plainText) {
            this.extraParams = extraParams;
            this.plainText = plainText;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Map<String, Object> extraParams;

            private Object plainText;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block
                    .CustomPlainText
                build() {
              return new InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block
                  .CustomPlainText(this.extraParams, this.plainText);
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block.CustomPlainText#extraParams}
             * for the field documentation.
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block.CustomPlainText#extraParams}
             * for the field documentation.
             */
            public Builder putAllExtraParam(Map<String, Object> map) {
              if (this.extraParams == null) {
                this.extraParams = new HashMap<>();
              }
              this.extraParams.putAll(map);
              return this;
            }

            /**
             * <strong>Required.</strong> Literal text to render, preserving whitespace and
             * newlines. Required, at most 10,000 characters; an empty string renders no text.
             */
            public Builder setPlainText(String plainText) {
              this.plainText = plainText;
              return this;
            }

            /**
             * <strong>Required.</strong> Literal text to render, preserving whitespace and
             * newlines. Required, at most 10,000 characters; an empty string renders no text.
             */
            public Builder setPlainText(EmptyParam plainText) {
              this.plainText = plainText;
              return this;
            }
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class CustomPlainTextCel {
          /**
           * <strong>Required.</strong> A CEL expression that returns text using the invoice
           * context.
           */
          @SerializedName("cel_expression")
          Object celExpression;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          private CustomPlainTextCel(Object celExpression, Map<String, Object> extraParams) {
            this.celExpression = celExpression;
            this.extraParams = extraParams;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Object celExpression;

            private Map<String, Object> extraParams;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block
                    .CustomPlainTextCel
                build() {
              return new InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block
                  .CustomPlainTextCel(this.celExpression, this.extraParams);
            }

            /**
             * <strong>Required.</strong> A CEL expression that returns text using the invoice
             * context.
             */
            public Builder setCelExpression(String celExpression) {
              this.celExpression = celExpression;
              return this;
            }

            /**
             * <strong>Required.</strong> A CEL expression that returns text using the invoice
             * context.
             */
            public Builder setCelExpression(EmptyParam celExpression) {
              this.celExpression = celExpression;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block.CustomPlainTextCel#extraParams}
             * for the field documentation.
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceRenderingTemplateUpdateParams.RenderingSettings.InvoicePdf.Block.CustomPlainTextCel#extraParams}
             * for the field documentation.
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

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("custom_html_cel")
          CUSTOM_HTML_CEL("custom_html_cel"),

          @SerializedName("custom_plain_text")
          CUSTOM_PLAIN_TEXT("custom_plain_text"),

          @SerializedName("custom_plain_text_cel")
          CUSTOM_PLAIN_TEXT_CEL("custom_plain_text_cel"),

          @SerializedName("footer_content")
          FOOTER_CONTENT("footer_content"),

          @SerializedName("invoice_details")
          INVOICE_DETAILS("invoice_details"),

          @SerializedName("line_items")
          LINE_ITEMS("line_items"),

          @SerializedName("parties")
          PARTIES("parties"),

          @SerializedName("payment_remittance_instructions")
          PAYMENT_REMITTANCE_INSTRUCTIONS("payment_remittance_instructions"),

          @SerializedName("qr_code")
          QR_CODE("qr_code"),

          @SerializedName("status_and_memo")
          STATUS_AND_MEMO("status_and_memo"),

          @SerializedName("tax_footnotes")
          TAX_FOOTNOTES("tax_footnotes"),

          @SerializedName("title_and_logo")
          TITLE_AND_LOGO("title_and_logo");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Type(String value) {
            this.value = value;
          }
        }
      }
    }

    @Getter
    @EqualsAndHashCode(callSuper = false)
    public static class LineItems {
      /**
       * The complete ordered column list, up to ten columns including description, quantity,
       * unit_price, tax, and amount exactly once each. Match existing columns by key; omitted
       * custom columns are removed. Omit to preserve settings, or pass an empty string to restore
       * the default table. Empty lists are rejected.
       */
      @SerializedName("columns")
      Object columns;

      /**
       * Map of extra parameters for custom features not available in this client library. The
       * content in this map is not serialized under this field's {@code @SerializedName} value.
       * Instead, each key/value pair is serialized as if the key is a root-level field (serialized)
       * name in this param object. Effectively, this map is flattened to its parent instance.
       */
      @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
      Map<String, Object> extraParams;

      /**
       * A boolean CEL expression. Hide a line when its amount is zero and the expression is true.
       * Maximum 1,024 characters. Omit to preserve; send an empty string to clear.
       */
      @SerializedName("hidden_if_zero")
      Object hiddenIfZero;

      /**
       * Summary policies applied in order to ungrouped lines. At most ten entries. Omit to
       * preserve; send an empty string to remove all policies.
       */
      @SerializedName("summary_items")
      Object summaryItems;

      private LineItems(
          Object columns,
          Map<String, Object> extraParams,
          Object hiddenIfZero,
          Object summaryItems) {
        this.columns = columns;
        this.extraParams = extraParams;
        this.hiddenIfZero = hiddenIfZero;
        this.summaryItems = summaryItems;
      }

      public static Builder builder() {
        return new Builder();
      }

      public static class Builder {
        private Object columns;

        private Map<String, Object> extraParams;

        private Object hiddenIfZero;

        private Object summaryItems;

        /** Finalize and obtain parameter instance from this builder. */
        public InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems build() {
          return new InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems(
              this.columns, this.extraParams, this.hiddenIfZero, this.summaryItems);
        }

        /**
         * Add an element to `columns` list. A list is initialized for the first `add/addAll` call,
         * and subsequent calls adds additional elements to the original list. See {@link
         * InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems#columns} for the field
         * documentation.
         */
        @SuppressWarnings("unchecked")
        public Builder addColumn(
            InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.Column element) {
          if (this.columns == null || this.columns instanceof EmptyParam) {
            this.columns =
                new ArrayList<
                    InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.Column>();
          }
          ((List<InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.Column>)
                  this.columns)
              .add(element);
          return this;
        }

        /**
         * Add all elements to `columns` list. A list is initialized for the first `add/addAll`
         * call, and subsequent calls adds additional elements to the original list. See {@link
         * InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems#columns} for the field
         * documentation.
         */
        @SuppressWarnings("unchecked")
        public Builder addAllColumn(
            List<InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.Column>
                elements) {
          if (this.columns == null || this.columns instanceof EmptyParam) {
            this.columns =
                new ArrayList<
                    InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.Column>();
          }
          ((List<InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.Column>)
                  this.columns)
              .addAll(elements);
          return this;
        }

        /**
         * The complete ordered column list, up to ten columns including description, quantity,
         * unit_price, tax, and amount exactly once each. Match existing columns by key; omitted
         * custom columns are removed. Omit to preserve settings, or pass an empty string to restore
         * the default table. Empty lists are rejected.
         */
        public Builder setColumns(EmptyParam columns) {
          this.columns = columns;
          return this;
        }

        /**
         * The complete ordered column list, up to ten columns including description, quantity,
         * unit_price, tax, and amount exactly once each. Match existing columns by key; omitted
         * custom columns are removed. Omit to preserve settings, or pass an empty string to restore
         * the default table. Empty lists are rejected.
         */
        public Builder setColumns(
            List<InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.Column> columns) {
          this.columns = columns;
          return this;
        }

        /**
         * Add a key/value pair to `extraParams` map. A map is initialized for the first
         * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
         * map. See {@link
         * InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems#extraParams} for the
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
         * map. See {@link
         * InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems#extraParams} for the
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
         * A boolean CEL expression. Hide a line when its amount is zero and the expression is true.
         * Maximum 1,024 characters. Omit to preserve; send an empty string to clear.
         */
        public Builder setHiddenIfZero(String hiddenIfZero) {
          this.hiddenIfZero = hiddenIfZero;
          return this;
        }

        /**
         * A boolean CEL expression. Hide a line when its amount is zero and the expression is true.
         * Maximum 1,024 characters. Omit to preserve; send an empty string to clear.
         */
        public Builder setHiddenIfZero(EmptyParam hiddenIfZero) {
          this.hiddenIfZero = hiddenIfZero;
          return this;
        }

        /**
         * Add an element to `summaryItems` list. A list is initialized for the first `add/addAll`
         * call, and subsequent calls adds additional elements to the original list. See {@link
         * InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems#summaryItems} for the
         * field documentation.
         */
        @SuppressWarnings("unchecked")
        public Builder addSummaryItem(
            InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.SummaryItem element) {
          if (this.summaryItems == null || this.summaryItems instanceof EmptyParam) {
            this.summaryItems =
                new ArrayList<
                    InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.SummaryItem>();
          }
          ((List<InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.SummaryItem>)
                  this.summaryItems)
              .add(element);
          return this;
        }

        /**
         * Add all elements to `summaryItems` list. A list is initialized for the first `add/addAll`
         * call, and subsequent calls adds additional elements to the original list. See {@link
         * InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems#summaryItems} for the
         * field documentation.
         */
        @SuppressWarnings("unchecked")
        public Builder addAllSummaryItem(
            List<InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.SummaryItem>
                elements) {
          if (this.summaryItems == null || this.summaryItems instanceof EmptyParam) {
            this.summaryItems =
                new ArrayList<
                    InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.SummaryItem>();
          }
          ((List<InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.SummaryItem>)
                  this.summaryItems)
              .addAll(elements);
          return this;
        }

        /**
         * Summary policies applied in order to ungrouped lines. At most ten entries. Omit to
         * preserve; send an empty string to remove all policies.
         */
        public Builder setSummaryItems(EmptyParam summaryItems) {
          this.summaryItems = summaryItems;
          return this;
        }

        /**
         * Summary policies applied in order to ungrouped lines. At most ten entries. Omit to
         * preserve; send an empty string to remove all policies.
         */
        public Builder setSummaryItems(
            List<InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.SummaryItem>
                summaryItems) {
          this.summaryItems = summaryItems;
          return this;
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class Column {
        /** Configuration for a custom column. Rejected for standard columns. */
        @SerializedName("custom_plain_text_cel")
        CustomPlainTextCel customPlainTextCel;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /**
         * A unique key within this template's columns. Generated when omitted. Maximum 100 ASCII
         * letters, digits, underscores, or hyphens.
         */
        @SerializedName("key")
        Object key;

        /**
         * The column heading. Standard columns use the localized default heading when empty.
         * Omission preserves an existing column's label. Custom columns require a nonempty label.
         */
        @SerializedName("label")
        Object label;

        /**
         * The column type. Required for a new key; immutable for an existing key. Omit to retain
         * the existing type.
         */
        @SerializedName("type")
        Type type;

        /**
         * Tax defaults to auto, following invoice tax-display rules, and can be overridden with
         * visible or hidden. Other columns default to visible and support visible or hidden.
         * Omission preserves an existing column's visibility.
         */
        @SerializedName("visibility")
        Visibility visibility;

        private Column(
            CustomPlainTextCel customPlainTextCel,
            Map<String, Object> extraParams,
            Object key,
            Object label,
            Type type,
            Visibility visibility) {
          this.customPlainTextCel = customPlainTextCel;
          this.extraParams = extraParams;
          this.key = key;
          this.label = label;
          this.type = type;
          this.visibility = visibility;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private CustomPlainTextCel customPlainTextCel;

          private Map<String, Object> extraParams;

          private Object key;

          private Object label;

          private Type type;

          private Visibility visibility;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.Column build() {
            return new InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.Column(
                this.customPlainTextCel,
                this.extraParams,
                this.key,
                this.label,
                this.type,
                this.visibility);
          }

          /** Configuration for a custom column. Rejected for standard columns. */
          public Builder setCustomPlainTextCel(
              InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.Column
                      .CustomPlainTextCel
                  customPlainTextCel) {
            this.customPlainTextCel = customPlainTextCel;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.Column#extraParams}
           * for the field documentation.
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
           * map. See {@link
           * InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.Column#extraParams}
           * for the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /**
           * A unique key within this template's columns. Generated when omitted. Maximum 100 ASCII
           * letters, digits, underscores, or hyphens.
           */
          public Builder setKey(String key) {
            this.key = key;
            return this;
          }

          /**
           * A unique key within this template's columns. Generated when omitted. Maximum 100 ASCII
           * letters, digits, underscores, or hyphens.
           */
          public Builder setKey(EmptyParam key) {
            this.key = key;
            return this;
          }

          /**
           * The column heading. Standard columns use the localized default heading when empty.
           * Omission preserves an existing column's label. Custom columns require a nonempty label.
           */
          public Builder setLabel(String label) {
            this.label = label;
            return this;
          }

          /**
           * The column heading. Standard columns use the localized default heading when empty.
           * Omission preserves an existing column's label. Custom columns require a nonempty label.
           */
          public Builder setLabel(EmptyParam label) {
            this.label = label;
            return this;
          }

          /**
           * The column type. Required for a new key; immutable for an existing key. Omit to retain
           * the existing type.
           */
          public Builder setType(
              InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.Column.Type type) {
            this.type = type;
            return this;
          }

          /**
           * Tax defaults to auto, following invoice tax-display rules, and can be overridden with
           * visible or hidden. Other columns default to visible and support visible or hidden.
           * Omission preserves an existing column's visibility.
           */
          public Builder setVisibility(
              InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.Column.Visibility
                  visibility) {
            this.visibility = visibility;
            return this;
          }
        }

        @Getter
        @EqualsAndHashCode(callSuper = false)
        public static class CustomPlainTextCel {
          /**
           * A CEL expression that takes an invoice line item and returns a string. Maximum 1,024
           * characters. Required for a new custom column; omission preserves an existing column's
           * expression.
           */
          @SerializedName("cel_expression")
          Object celExpression;

          /**
           * Map of extra parameters for custom features not available in this client library. The
           * content in this map is not serialized under this field's {@code @SerializedName} value.
           * Instead, each key/value pair is serialized as if the key is a root-level field
           * (serialized) name in this param object. Effectively, this map is flattened to its
           * parent instance.
           */
          @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
          Map<String, Object> extraParams;

          private CustomPlainTextCel(Object celExpression, Map<String, Object> extraParams) {
            this.celExpression = celExpression;
            this.extraParams = extraParams;
          }

          public static Builder builder() {
            return new Builder();
          }

          public static class Builder {
            private Object celExpression;

            private Map<String, Object> extraParams;

            /** Finalize and obtain parameter instance from this builder. */
            public InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.Column
                    .CustomPlainTextCel
                build() {
              return new InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.Column
                  .CustomPlainTextCel(this.celExpression, this.extraParams);
            }

            /**
             * A CEL expression that takes an invoice line item and returns a string. Maximum 1,024
             * characters. Required for a new custom column; omission preserves an existing column's
             * expression.
             */
            public Builder setCelExpression(String celExpression) {
              this.celExpression = celExpression;
              return this;
            }

            /**
             * A CEL expression that takes an invoice line item and returns a string. Maximum 1,024
             * characters. Required for a new custom column; omission preserves an existing column's
             * expression.
             */
            public Builder setCelExpression(EmptyParam celExpression) {
              this.celExpression = celExpression;
              return this;
            }

            /**
             * Add a key/value pair to `extraParams` map. A map is initialized for the first
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.Column.CustomPlainTextCel#extraParams}
             * for the field documentation.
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
             * `put/putAll` call, and subsequent calls add additional key/value pairs to the
             * original map. See {@link
             * InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.Column.CustomPlainTextCel#extraParams}
             * for the field documentation.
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

        public enum Type implements ApiRequestParams.EnumParam {
          @SerializedName("amount")
          AMOUNT("amount"),

          @SerializedName("custom_plain_text_cel")
          CUSTOM_PLAIN_TEXT_CEL("custom_plain_text_cel"),

          @SerializedName("description")
          DESCRIPTION("description"),

          @SerializedName("quantity")
          QUANTITY("quantity"),

          @SerializedName("tax")
          TAX("tax"),

          @SerializedName("unit_price")
          UNIT_PRICE("unit_price");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Type(String value) {
            this.value = value;
          }
        }

        public enum Visibility implements ApiRequestParams.EnumParam {
          @SerializedName("auto")
          AUTO("auto"),

          @SerializedName("hidden")
          HIDDEN("hidden"),

          @SerializedName("visible")
          VISIBLE("visible");

          @Getter(onMethod_ = {@Override})
          private final String value;

          Visibility(String value) {
            this.value = value;
          }
        }
      }

      @Getter
      @EqualsAndHashCode(callSuper = false)
      public static class SummaryItem {
        /**
         * Display underlying lines with all, or only the summary with none. Defaults to all. Send
         * an empty string to clear.
         */
        @SerializedName("display_items")
        ApiRequestParams.EnumParam displayItems;

        /**
         * Map of extra parameters for custom features not available in this client library. The
         * content in this map is not serialized under this field's {@code @SerializedName} value.
         * Instead, each key/value pair is serialized as if the key is a root-level field
         * (serialized) name in this param object. Effectively, this map is flattened to its parent
         * instance.
         */
        @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
        Map<String, Object> extraParams;

        /**
         * A boolean CEL expression selecting eligible lines. Send an empty string to clear. Maximum
         * 1,024 characters.
         */
        @SerializedName("filter")
        Object filter;

        /**
         * A string CEL expression defining group titles. Send an empty string to clear. Maximum
         * 1,024 characters.
         */
        @SerializedName("group_by")
        Object groupBy;

        private SummaryItem(
            ApiRequestParams.EnumParam displayItems,
            Map<String, Object> extraParams,
            Object filter,
            Object groupBy) {
          this.displayItems = displayItems;
          this.extraParams = extraParams;
          this.filter = filter;
          this.groupBy = groupBy;
        }

        public static Builder builder() {
          return new Builder();
        }

        public static class Builder {
          private ApiRequestParams.EnumParam displayItems;

          private Map<String, Object> extraParams;

          private Object filter;

          private Object groupBy;

          /** Finalize and obtain parameter instance from this builder. */
          public InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.SummaryItem
              build() {
            return new InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.SummaryItem(
                this.displayItems, this.extraParams, this.filter, this.groupBy);
          }

          /**
           * Display underlying lines with all, or only the summary with none. Defaults to all. Send
           * an empty string to clear.
           */
          public Builder setDisplayItems(
              InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.SummaryItem
                      .DisplayItems
                  displayItems) {
            this.displayItems = displayItems;
            return this;
          }

          /**
           * Display underlying lines with all, or only the summary with none. Defaults to all. Send
           * an empty string to clear.
           */
          public Builder setDisplayItems(EmptyParam displayItems) {
            this.displayItems = displayItems;
            return this;
          }

          /**
           * Add a key/value pair to `extraParams` map. A map is initialized for the first
           * `put/putAll` call, and subsequent calls add additional key/value pairs to the original
           * map. See {@link
           * InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.SummaryItem#extraParams}
           * for the field documentation.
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
           * map. See {@link
           * InvoiceRenderingTemplateUpdateParams.RenderingSettings.LineItems.SummaryItem#extraParams}
           * for the field documentation.
           */
          public Builder putAllExtraParam(Map<String, Object> map) {
            if (this.extraParams == null) {
              this.extraParams = new HashMap<>();
            }
            this.extraParams.putAll(map);
            return this;
          }

          /**
           * A boolean CEL expression selecting eligible lines. Send an empty string to clear.
           * Maximum 1,024 characters.
           */
          public Builder setFilter(String filter) {
            this.filter = filter;
            return this;
          }

          /**
           * A boolean CEL expression selecting eligible lines. Send an empty string to clear.
           * Maximum 1,024 characters.
           */
          public Builder setFilter(EmptyParam filter) {
            this.filter = filter;
            return this;
          }

          /**
           * A string CEL expression defining group titles. Send an empty string to clear. Maximum
           * 1,024 characters.
           */
          public Builder setGroupBy(String groupBy) {
            this.groupBy = groupBy;
            return this;
          }

          /**
           * A string CEL expression defining group titles. Send an empty string to clear. Maximum
           * 1,024 characters.
           */
          public Builder setGroupBy(EmptyParam groupBy) {
            this.groupBy = groupBy;
            return this;
          }
        }

        public enum DisplayItems implements ApiRequestParams.EnumParam {
          @SerializedName("all")
          ALL("all"),

          @SerializedName("none")
          NONE("none");

          @Getter(onMethod_ = {@Override})
          private final String value;

          DisplayItems(String value) {
            this.value = value;
          }
        }
      }
    }
  }

  @Getter
  @EqualsAndHashCode(callSuper = false)
  public static class SummaryItemPolicy {
    /**
     * Controls how each summary group is rendered on the invoice. {@code all} displays the summary
     * line item, its constituent line items, and a group subtotal. {@code none} displays only the
     * summary line item. Defaults to {@code all}.
     */
    @SerializedName("display_items")
    DisplayItems displayItems;

    /**
     * Map of extra parameters for custom features not available in this client library. The content
     * in this map is not serialized under this field's {@code @SerializedName} value. Instead, each
     * key/value pair is serialized as if the key is a root-level field (serialized) name in this
     * param object. Effectively, this map is flattened to its parent instance.
     */
    @SerializedName(ApiRequestParams.EXTRA_PARAMS_KEY)
    Map<String, Object> extraParams;

    /**
     * A CEL expression that takes a line item and returns a boolean indicating whether to include
     * it in this grouping policy. If omitted, includes all ungrouped line items.
     */
    @SerializedName("filter")
    Object filter;

    /**
     * A CEL expression that takes a line item and returns a string. Line items with the same result
     * are grouped into a summary item, using that result as its group title.
     */
    @SerializedName("group_by")
    Object groupBy;

    private SummaryItemPolicy(
        DisplayItems displayItems, Map<String, Object> extraParams, Object filter, Object groupBy) {
      this.displayItems = displayItems;
      this.extraParams = extraParams;
      this.filter = filter;
      this.groupBy = groupBy;
    }

    public static Builder builder() {
      return new Builder();
    }

    public static class Builder {
      private DisplayItems displayItems;

      private Map<String, Object> extraParams;

      private Object filter;

      private Object groupBy;

      /** Finalize and obtain parameter instance from this builder. */
      public InvoiceRenderingTemplateUpdateParams.SummaryItemPolicy build() {
        return new InvoiceRenderingTemplateUpdateParams.SummaryItemPolicy(
            this.displayItems, this.extraParams, this.filter, this.groupBy);
      }

      /**
       * Controls how each summary group is rendered on the invoice. {@code all} displays the
       * summary line item, its constituent line items, and a group subtotal. {@code none} displays
       * only the summary line item. Defaults to {@code all}.
       */
      public Builder setDisplayItems(
          InvoiceRenderingTemplateUpdateParams.SummaryItemPolicy.DisplayItems displayItems) {
        this.displayItems = displayItems;
        return this;
      }

      /**
       * Add a key/value pair to `extraParams` map. A map is initialized for the first `put/putAll`
       * call, and subsequent calls add additional key/value pairs to the original map. See {@link
       * InvoiceRenderingTemplateUpdateParams.SummaryItemPolicy#extraParams} for the field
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
       * See {@link InvoiceRenderingTemplateUpdateParams.SummaryItemPolicy#extraParams} for the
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
       * A CEL expression that takes a line item and returns a boolean indicating whether to include
       * it in this grouping policy. If omitted, includes all ungrouped line items.
       */
      public Builder setFilter(String filter) {
        this.filter = filter;
        return this;
      }

      /**
       * A CEL expression that takes a line item and returns a boolean indicating whether to include
       * it in this grouping policy. If omitted, includes all ungrouped line items.
       */
      public Builder setFilter(EmptyParam filter) {
        this.filter = filter;
        return this;
      }

      /**
       * A CEL expression that takes a line item and returns a string. Line items with the same
       * result are grouped into a summary item, using that result as its group title.
       */
      public Builder setGroupBy(String groupBy) {
        this.groupBy = groupBy;
        return this;
      }

      /**
       * A CEL expression that takes a line item and returns a string. Line items with the same
       * result are grouped into a summary item, using that result as its group title.
       */
      public Builder setGroupBy(EmptyParam groupBy) {
        this.groupBy = groupBy;
        return this;
      }
    }

    public enum DisplayItems implements ApiRequestParams.EnumParam {
      @SerializedName("all")
      ALL("all"),

      @SerializedName("none")
      NONE("none");

      @Getter(onMethod_ = {@Override})
      private final String value;

      DisplayItems(String value) {
        this.value = value;
      }
    }
  }
}
