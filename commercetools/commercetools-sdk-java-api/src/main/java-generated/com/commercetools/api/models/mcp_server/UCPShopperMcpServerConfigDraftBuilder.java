
package com.commercetools.api.models.mcp_server;

import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * UCPShopperMcpServerConfigDraftBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     UCPShopperMcpServerConfigDraft uCPShopperMcpServerConfigDraft = UCPShopperMcpServerConfigDraft.builder()
 *             .majorVersion("{majorVersion}")
 *             .plusTools(toolsBuilder -> toolsBuilder)
 *             .store(storeBuilder -> storeBuilder)
 *             .country("{country}")
 *             .locale("{locale}")
 *             .distributionChannel(distributionChannelBuilder -> distributionChannelBuilder)
 *             .supplyChannel(supplyChannelBuilder -> supplyChannelBuilder)
 *             .currencyCode("{currencyCode}")
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class UCPShopperMcpServerConfigDraftBuilder implements Builder<UCPShopperMcpServerConfigDraft> {

    private String majorVersion;

    private java.util.List<com.commercetools.api.models.mcp_server.McpServerTool> tools;

    @Nullable
    private java.util.List<com.commercetools.api.models.mcp_server.ToolCustomization> toolCustomizations;

    @Nullable
    private com.commercetools.api.models.mcp_server.McpServerJsonOutputFiltering jsonOutputFiltering;

    private com.commercetools.api.models.store.StoreKeyReference store;

    private String country;

    private String locale;

    private com.commercetools.api.models.channel.ChannelReference distributionChannel;

    private com.commercetools.api.models.channel.ChannelReference supplyChannel;

    private String currencyCode;

    @Nullable
    private Boolean requireStockForChannel;

    @Nullable
    private com.commercetools.api.models.cart.InventoryMode inventoryMode;

    /**
     *  <p>Major version of this MCP Server type. The only supported version is <code>v1</code>.</p>
     * @param majorVersion value to be set
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder majorVersion(final String majorVersion) {
        this.majorVersion = majorVersion;
        return this;
    }

    /**
     *  <p>List of tools to enable for this MCP Server. See <span>Shopper MCP tools</span>.</p>
     * @param tools value to be set
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder tools(
            final com.commercetools.api.models.mcp_server.McpServerTool... tools) {
        this.tools = new ArrayList<>(Arrays.asList(tools));
        return this;
    }

    /**
     *  <p>List of tools to enable for this MCP Server. See <span>Shopper MCP tools</span>.</p>
     * @param tools value to be set
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder tools(
            final java.util.List<com.commercetools.api.models.mcp_server.McpServerTool> tools) {
        this.tools = tools;
        return this;
    }

    /**
     *  <p>List of tools to enable for this MCP Server. See <span>Shopper MCP tools</span>.</p>
     * @param tools value to be set
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder plusTools(
            final com.commercetools.api.models.mcp_server.McpServerTool... tools) {
        if (this.tools == null) {
            this.tools = new ArrayList<>();
        }
        this.tools.addAll(Arrays.asList(tools));
        return this;
    }

    /**
     *  <p>Per-tool customizations applied at <code>tools/list</code> and <code>tools/call</code> time, such as overriding a tool's description or constraining its parameters.</p>
     * @param toolCustomizations value to be set
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder toolCustomizations(
            @Nullable final com.commercetools.api.models.mcp_server.ToolCustomization... toolCustomizations) {
        this.toolCustomizations = new ArrayList<>(Arrays.asList(toolCustomizations));
        return this;
    }

    /**
     *  <p>Per-tool customizations applied at <code>tools/list</code> and <code>tools/call</code> time, such as overriding a tool's description or constraining its parameters.</p>
     * @param toolCustomizations value to be set
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder toolCustomizations(
            @Nullable final java.util.List<com.commercetools.api.models.mcp_server.ToolCustomization> toolCustomizations) {
        this.toolCustomizations = toolCustomizations;
        return this;
    }

    /**
     *  <p>Per-tool customizations applied at <code>tools/list</code> and <code>tools/call</code> time, such as overriding a tool's description or constraining its parameters.</p>
     * @param toolCustomizations value to be set
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder plusToolCustomizations(
            @Nullable final com.commercetools.api.models.mcp_server.ToolCustomization... toolCustomizations) {
        if (this.toolCustomizations == null) {
            this.toolCustomizations = new ArrayList<>();
        }
        this.toolCustomizations.addAll(Arrays.asList(toolCustomizations));
        return this;
    }

    /**
     *  <p>Per-tool customizations applied at <code>tools/list</code> and <code>tools/call</code> time, such as overriding a tool's description or constraining its parameters.</p>
     * @param builder function to build the toolCustomizations value
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder plusToolCustomizations(
            Function<com.commercetools.api.models.mcp_server.ToolCustomizationBuilder, com.commercetools.api.models.mcp_server.ToolCustomizationBuilder> builder) {
        if (this.toolCustomizations == null) {
            this.toolCustomizations = new ArrayList<>();
        }
        this.toolCustomizations
                .add(builder.apply(com.commercetools.api.models.mcp_server.ToolCustomizationBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Per-tool customizations applied at <code>tools/list</code> and <code>tools/call</code> time, such as overriding a tool's description or constraining its parameters.</p>
     * @param builder function to build the toolCustomizations value
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder withToolCustomizations(
            Function<com.commercetools.api.models.mcp_server.ToolCustomizationBuilder, com.commercetools.api.models.mcp_server.ToolCustomizationBuilder> builder) {
        this.toolCustomizations = new ArrayList<>();
        this.toolCustomizations
                .add(builder.apply(com.commercetools.api.models.mcp_server.ToolCustomizationBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Per-tool customizations applied at <code>tools/list</code> and <code>tools/call</code> time, such as overriding a tool's description or constraining its parameters.</p>
     * @param builder function to build the toolCustomizations value
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder addToolCustomizations(
            Function<com.commercetools.api.models.mcp_server.ToolCustomizationBuilder, com.commercetools.api.models.mcp_server.ToolCustomization> builder) {
        return plusToolCustomizations(
            builder.apply(com.commercetools.api.models.mcp_server.ToolCustomizationBuilder.of()));
    }

    /**
     *  <p>Per-tool customizations applied at <code>tools/list</code> and <code>tools/call</code> time, such as overriding a tool's description or constraining its parameters.</p>
     * @param builder function to build the toolCustomizations value
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder setToolCustomizations(
            Function<com.commercetools.api.models.mcp_server.ToolCustomizationBuilder, com.commercetools.api.models.mcp_server.ToolCustomization> builder) {
        return toolCustomizations(builder.apply(com.commercetools.api.models.mcp_server.ToolCustomizationBuilder.of()));
    }

    /**
     *  <p>Response field-filtering rules applied to the catalog tool responses. Only <code>fieldPaths</code> are accepted, under <code>redact</code> and <code>drop</code>, and each path must start at <code>products</code> or <code>product</code>. A filter that matches nothing, or that would make a response invalid, is rejected. See <span>Trim catalog responses</span>.</p>
     * @param builder function to build the jsonOutputFiltering value
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder jsonOutputFiltering(
            Function<com.commercetools.api.models.mcp_server.McpServerJsonOutputFilteringBuilder, com.commercetools.api.models.mcp_server.McpServerJsonOutputFilteringBuilder> builder) {
        this.jsonOutputFiltering = builder
                .apply(com.commercetools.api.models.mcp_server.McpServerJsonOutputFilteringBuilder.of())
                .build();
        return this;
    }

    /**
     *  <p>Response field-filtering rules applied to the catalog tool responses. Only <code>fieldPaths</code> are accepted, under <code>redact</code> and <code>drop</code>, and each path must start at <code>products</code> or <code>product</code>. A filter that matches nothing, or that would make a response invalid, is rejected. See <span>Trim catalog responses</span>.</p>
     * @param builder function to build the jsonOutputFiltering value
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder withJsonOutputFiltering(
            Function<com.commercetools.api.models.mcp_server.McpServerJsonOutputFilteringBuilder, com.commercetools.api.models.mcp_server.McpServerJsonOutputFiltering> builder) {
        this.jsonOutputFiltering = builder
                .apply(com.commercetools.api.models.mcp_server.McpServerJsonOutputFilteringBuilder.of());
        return this;
    }

    /**
     *  <p>Response field-filtering rules applied to the catalog tool responses. Only <code>fieldPaths</code> are accepted, under <code>redact</code> and <code>drop</code>, and each path must start at <code>products</code> or <code>product</code>. A filter that matches nothing, or that would make a response invalid, is rejected. See <span>Trim catalog responses</span>.</p>
     * @param jsonOutputFiltering value to be set
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder jsonOutputFiltering(
            @Nullable final com.commercetools.api.models.mcp_server.McpServerJsonOutputFiltering jsonOutputFiltering) {
        this.jsonOutputFiltering = jsonOutputFiltering;
        return this;
    }

    /**
     *  <p>The Store this MCP Server's shopper sessions are scoped to. Must reference an existing Store in the Project.</p>
     * @param builder function to build the store value
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder store(
            Function<com.commercetools.api.models.store.StoreKeyReferenceBuilder, com.commercetools.api.models.store.StoreKeyReferenceBuilder> builder) {
        this.store = builder.apply(com.commercetools.api.models.store.StoreKeyReferenceBuilder.of()).build();
        return this;
    }

    /**
     *  <p>The Store this MCP Server's shopper sessions are scoped to. Must reference an existing Store in the Project.</p>
     * @param builder function to build the store value
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder withStore(
            Function<com.commercetools.api.models.store.StoreKeyReferenceBuilder, com.commercetools.api.models.store.StoreKeyReference> builder) {
        this.store = builder.apply(com.commercetools.api.models.store.StoreKeyReferenceBuilder.of());
        return this;
    }

    /**
     *  <p>The Store this MCP Server's shopper sessions are scoped to. Must reference an existing Store in the Project.</p>
     * @param store value to be set
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder store(
            final com.commercetools.api.models.store.StoreKeyReference store) {
        this.store = store;
        return this;
    }

    /**
     *  <p>Country shopper sessions run against.</p>
     * @param country value to be set
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder country(final String country) {
        this.country = country;
        return this;
    }

    /**
     *  <p>Locale shopper sessions run against. Must be one of the Store's languages, or one of the Project's languages if the Store restricts none.</p>
     * @param locale value to be set
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder locale(final String locale) {
        this.locale = locale;
        return this;
    }

    /**
     *  <p>Channel used to resolve Prices for shopper sessions. Must belong to the Store, or exist Project-wide with the <code>ProductDistribution</code> role.</p>
     * @param builder function to build the distributionChannel value
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder distributionChannel(
            Function<com.commercetools.api.models.channel.ChannelReferenceBuilder, com.commercetools.api.models.channel.ChannelReferenceBuilder> builder) {
        this.distributionChannel = builder.apply(com.commercetools.api.models.channel.ChannelReferenceBuilder.of())
                .build();
        return this;
    }

    /**
     *  <p>Channel used to resolve Prices for shopper sessions. Must belong to the Store, or exist Project-wide with the <code>ProductDistribution</code> role.</p>
     * @param builder function to build the distributionChannel value
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder withDistributionChannel(
            Function<com.commercetools.api.models.channel.ChannelReferenceBuilder, com.commercetools.api.models.channel.ChannelReference> builder) {
        this.distributionChannel = builder.apply(com.commercetools.api.models.channel.ChannelReferenceBuilder.of());
        return this;
    }

    /**
     *  <p>Channel used to resolve Prices for shopper sessions. Must belong to the Store, or exist Project-wide with the <code>ProductDistribution</code> role.</p>
     * @param distributionChannel value to be set
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder distributionChannel(
            final com.commercetools.api.models.channel.ChannelReference distributionChannel) {
        this.distributionChannel = distributionChannel;
        return this;
    }

    /**
     *  <p>Channel used to resolve inventory for shopper sessions. Must belong to the Store, or exist Project-wide with the <code>InventorySupply</code> role.</p>
     * @param builder function to build the supplyChannel value
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder supplyChannel(
            Function<com.commercetools.api.models.channel.ChannelReferenceBuilder, com.commercetools.api.models.channel.ChannelReferenceBuilder> builder) {
        this.supplyChannel = builder.apply(com.commercetools.api.models.channel.ChannelReferenceBuilder.of()).build();
        return this;
    }

    /**
     *  <p>Channel used to resolve inventory for shopper sessions. Must belong to the Store, or exist Project-wide with the <code>InventorySupply</code> role.</p>
     * @param builder function to build the supplyChannel value
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder withSupplyChannel(
            Function<com.commercetools.api.models.channel.ChannelReferenceBuilder, com.commercetools.api.models.channel.ChannelReference> builder) {
        this.supplyChannel = builder.apply(com.commercetools.api.models.channel.ChannelReferenceBuilder.of());
        return this;
    }

    /**
     *  <p>Channel used to resolve inventory for shopper sessions. Must belong to the Store, or exist Project-wide with the <code>InventorySupply</code> role.</p>
     * @param supplyChannel value to be set
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder supplyChannel(
            final com.commercetools.api.models.channel.ChannelReference supplyChannel) {
        this.supplyChannel = supplyChannel;
        return this;
    }

    /**
     *  <p>Currency shopper sessions run against. Must be one of the Project's configured currencies.</p>
     * @param currencyCode value to be set
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder currencyCode(final String currencyCode) {
        this.currencyCode = currencyCode;
        return this;
    }

    /**
     *  <p>Whether <code>search_catalog</code> requires actual on-hand stock in the resolved supply Channel, instead of merely a carried inventory entry. <code>lookup_catalog</code> and <code>get_product</code> are unaffected either way. Defaults to <code>false</code>.</p>
     * @param requireStockForChannel value to be set
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder requireStockForChannel(
            @Nullable final Boolean requireStockForChannel) {
        this.requireStockForChannel = requireStockForChannel;
        return this;
    }

    /**
     *  <p>The <code>inventoryMode</code> that <code>create_cart</code> sets on the carts it creates. <code>update_cart</code> never changes it. Supported values are <code>None</code>, <code>TrackOnly</code>, and <code>ReserveOnOrder</code>. <code>ReserveOnCart</code> is not supported for Shopper MCP and is rejected. If omitted, commercetools applies its default, <code>None</code>.</p>
     * @param inventoryMode value to be set
     * @return Builder
     */

    public UCPShopperMcpServerConfigDraftBuilder inventoryMode(
            @Nullable final com.commercetools.api.models.cart.InventoryMode inventoryMode) {
        this.inventoryMode = inventoryMode;
        return this;
    }

    /**
     *  <p>Major version of this MCP Server type. The only supported version is <code>v1</code>.</p>
     * @return majorVersion
     */

    public String getMajorVersion() {
        return this.majorVersion;
    }

    /**
     *  <p>List of tools to enable for this MCP Server. See <span>Shopper MCP tools</span>.</p>
     * @return tools
     */

    public java.util.List<com.commercetools.api.models.mcp_server.McpServerTool> getTools() {
        return this.tools;
    }

    /**
     *  <p>Per-tool customizations applied at <code>tools/list</code> and <code>tools/call</code> time, such as overriding a tool's description or constraining its parameters.</p>
     * @return toolCustomizations
     */

    @Nullable
    public java.util.List<com.commercetools.api.models.mcp_server.ToolCustomization> getToolCustomizations() {
        return this.toolCustomizations;
    }

    /**
     *  <p>Response field-filtering rules applied to the catalog tool responses. Only <code>fieldPaths</code> are accepted, under <code>redact</code> and <code>drop</code>, and each path must start at <code>products</code> or <code>product</code>. A filter that matches nothing, or that would make a response invalid, is rejected. See <span>Trim catalog responses</span>.</p>
     * @return jsonOutputFiltering
     */

    @Nullable
    public com.commercetools.api.models.mcp_server.McpServerJsonOutputFiltering getJsonOutputFiltering() {
        return this.jsonOutputFiltering;
    }

    /**
     *  <p>The Store this MCP Server's shopper sessions are scoped to. Must reference an existing Store in the Project.</p>
     * @return store
     */

    public com.commercetools.api.models.store.StoreKeyReference getStore() {
        return this.store;
    }

    /**
     *  <p>Country shopper sessions run against.</p>
     * @return country
     */

    public String getCountry() {
        return this.country;
    }

    /**
     *  <p>Locale shopper sessions run against. Must be one of the Store's languages, or one of the Project's languages if the Store restricts none.</p>
     * @return locale
     */

    public String getLocale() {
        return this.locale;
    }

    /**
     *  <p>Channel used to resolve Prices for shopper sessions. Must belong to the Store, or exist Project-wide with the <code>ProductDistribution</code> role.</p>
     * @return distributionChannel
     */

    public com.commercetools.api.models.channel.ChannelReference getDistributionChannel() {
        return this.distributionChannel;
    }

    /**
     *  <p>Channel used to resolve inventory for shopper sessions. Must belong to the Store, or exist Project-wide with the <code>InventorySupply</code> role.</p>
     * @return supplyChannel
     */

    public com.commercetools.api.models.channel.ChannelReference getSupplyChannel() {
        return this.supplyChannel;
    }

    /**
     *  <p>Currency shopper sessions run against. Must be one of the Project's configured currencies.</p>
     * @return currencyCode
     */

    public String getCurrencyCode() {
        return this.currencyCode;
    }

    /**
     *  <p>Whether <code>search_catalog</code> requires actual on-hand stock in the resolved supply Channel, instead of merely a carried inventory entry. <code>lookup_catalog</code> and <code>get_product</code> are unaffected either way. Defaults to <code>false</code>.</p>
     * @return requireStockForChannel
     */

    @Nullable
    public Boolean getRequireStockForChannel() {
        return this.requireStockForChannel;
    }

    /**
     *  <p>The <code>inventoryMode</code> that <code>create_cart</code> sets on the carts it creates. <code>update_cart</code> never changes it. Supported values are <code>None</code>, <code>TrackOnly</code>, and <code>ReserveOnOrder</code>. <code>ReserveOnCart</code> is not supported for Shopper MCP and is rejected. If omitted, commercetools applies its default, <code>None</code>.</p>
     * @return inventoryMode
     */

    @Nullable
    public com.commercetools.api.models.cart.InventoryMode getInventoryMode() {
        return this.inventoryMode;
    }

    /**
     * builds UCPShopperMcpServerConfigDraft with checking for non-null required values
     * @return UCPShopperMcpServerConfigDraft
     */
    public UCPShopperMcpServerConfigDraft build() {
        Objects.requireNonNull(majorVersion, UCPShopperMcpServerConfigDraft.class + ": majorVersion is missing");
        Objects.requireNonNull(tools, UCPShopperMcpServerConfigDraft.class + ": tools is missing");
        Objects.requireNonNull(store, UCPShopperMcpServerConfigDraft.class + ": store is missing");
        Objects.requireNonNull(country, UCPShopperMcpServerConfigDraft.class + ": country is missing");
        Objects.requireNonNull(locale, UCPShopperMcpServerConfigDraft.class + ": locale is missing");
        Objects.requireNonNull(distributionChannel,
            UCPShopperMcpServerConfigDraft.class + ": distributionChannel is missing");
        Objects.requireNonNull(supplyChannel, UCPShopperMcpServerConfigDraft.class + ": supplyChannel is missing");
        Objects.requireNonNull(currencyCode, UCPShopperMcpServerConfigDraft.class + ": currencyCode is missing");
        return new UCPShopperMcpServerConfigDraftImpl(majorVersion, tools, toolCustomizations, jsonOutputFiltering,
            store, country, locale, distributionChannel, supplyChannel, currencyCode, requireStockForChannel,
            inventoryMode);
    }

    /**
     * builds UCPShopperMcpServerConfigDraft without checking for non-null required values
     * @return UCPShopperMcpServerConfigDraft
     */
    public UCPShopperMcpServerConfigDraft buildUnchecked() {
        return new UCPShopperMcpServerConfigDraftImpl(majorVersion, tools, toolCustomizations, jsonOutputFiltering,
            store, country, locale, distributionChannel, supplyChannel, currencyCode, requireStockForChannel,
            inventoryMode);
    }

    /**
     * factory method for an instance of UCPShopperMcpServerConfigDraftBuilder
     * @return builder
     */
    public static UCPShopperMcpServerConfigDraftBuilder of() {
        return new UCPShopperMcpServerConfigDraftBuilder();
    }

    /**
     * create builder for UCPShopperMcpServerConfigDraft instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static UCPShopperMcpServerConfigDraftBuilder of(final UCPShopperMcpServerConfigDraft template) {
        UCPShopperMcpServerConfigDraftBuilder builder = new UCPShopperMcpServerConfigDraftBuilder();
        builder.majorVersion = template.getMajorVersion();
        builder.tools = template.getTools();
        builder.toolCustomizations = template.getToolCustomizations();
        builder.jsonOutputFiltering = template.getJsonOutputFiltering();
        builder.store = template.getStore();
        builder.country = template.getCountry();
        builder.locale = template.getLocale();
        builder.distributionChannel = template.getDistributionChannel();
        builder.supplyChannel = template.getSupplyChannel();
        builder.currencyCode = template.getCurrencyCode();
        builder.requireStockForChannel = template.getRequireStockForChannel();
        builder.inventoryMode = template.getInventoryMode();
        return builder;
    }

}
