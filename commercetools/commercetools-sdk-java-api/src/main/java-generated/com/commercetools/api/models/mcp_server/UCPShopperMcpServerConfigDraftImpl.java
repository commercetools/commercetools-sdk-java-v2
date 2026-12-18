
package com.commercetools.api.models.mcp_server;

import java.time.*;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.vrap.rmf.base.client.ModelBase;
import io.vrap.rmf.base.client.utils.Generated;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import tools.jackson.databind.annotation.*;

/**
 *  <p>Connection configuration for creating or updating a Shopper MCP Server.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class UCPShopperMcpServerConfigDraftImpl implements UCPShopperMcpServerConfigDraft, ModelBase {

    private String type;

    private String majorVersion;

    private java.util.List<com.commercetools.api.models.mcp_server.McpServerTool> tools;

    private java.util.List<com.commercetools.api.models.mcp_server.ToolCustomization> toolCustomizations;

    private com.commercetools.api.models.mcp_server.McpServerJsonOutputFiltering jsonOutputFiltering;

    private com.commercetools.api.models.store.StoreKeyReference store;

    private String country;

    private String locale;

    private com.commercetools.api.models.channel.ChannelReference distributionChannel;

    private com.commercetools.api.models.channel.ChannelReference supplyChannel;

    private String currencyCode;

    private Boolean requireStockForChannel;

    private com.commercetools.api.models.cart.InventoryMode inventoryMode;

    /**
     * create instance with all properties
     */
    @JsonCreator
    UCPShopperMcpServerConfigDraftImpl(@JsonProperty("majorVersion") final String majorVersion,
            @JsonProperty("tools") final java.util.List<com.commercetools.api.models.mcp_server.McpServerTool> tools,
            @JsonProperty("toolCustomizations") final java.util.List<com.commercetools.api.models.mcp_server.ToolCustomization> toolCustomizations,
            @JsonProperty("jsonOutputFiltering") final com.commercetools.api.models.mcp_server.McpServerJsonOutputFiltering jsonOutputFiltering,
            @JsonProperty("store") final com.commercetools.api.models.store.StoreKeyReference store,
            @JsonProperty("country") final String country, @JsonProperty("locale") final String locale,
            @JsonProperty("distributionChannel") final com.commercetools.api.models.channel.ChannelReference distributionChannel,
            @JsonProperty("supplyChannel") final com.commercetools.api.models.channel.ChannelReference supplyChannel,
            @JsonProperty("currencyCode") final String currencyCode,
            @JsonProperty("requireStockForChannel") final Boolean requireStockForChannel,
            @JsonProperty("inventoryMode") final com.commercetools.api.models.cart.InventoryMode inventoryMode) {
        this.majorVersion = majorVersion;
        this.tools = tools;
        this.toolCustomizations = toolCustomizations;
        this.jsonOutputFiltering = jsonOutputFiltering;
        this.store = store;
        this.country = country;
        this.locale = locale;
        this.distributionChannel = distributionChannel;
        this.supplyChannel = supplyChannel;
        this.currencyCode = currencyCode;
        this.requireStockForChannel = requireStockForChannel;
        this.inventoryMode = inventoryMode;
        this.type = UCP_SHOPPER_MCP;
    }

    /**
     * create empty instance
     */
    public UCPShopperMcpServerConfigDraftImpl() {
        this.type = UCP_SHOPPER_MCP;
    }

    /**
     *  <p>MCP Server type. Determines the shape of the configuration and the set of tools available for this MCP Server.</p>
     */

    public String getType() {
        return this.type;
    }

    /**
     *  <p>Major version of this MCP Server type. The only supported version is <code>v1</code>.</p>
     */

    public String getMajorVersion() {
        return this.majorVersion;
    }

    /**
     *  <p>List of tools to enable for this MCP Server. See <span>Shopper MCP tools</span>.</p>
     */

    public java.util.List<com.commercetools.api.models.mcp_server.McpServerTool> getTools() {
        return this.tools;
    }

    /**
     *  <p>Per-tool customizations applied at <code>tools/list</code> and <code>tools/call</code> time, such as overriding a tool's description or constraining its parameters.</p>
     */

    public java.util.List<com.commercetools.api.models.mcp_server.ToolCustomization> getToolCustomizations() {
        return this.toolCustomizations;
    }

    /**
     *  <p>Response field-filtering rules applied to the catalog tool responses. Only <code>fieldPaths</code> are accepted, under <code>redact</code> and <code>drop</code>, and each path must start at <code>products</code> or <code>product</code>. A filter that matches nothing, or that would make a response invalid, is rejected. See <span>Trim catalog responses</span>.</p>
     */

    public com.commercetools.api.models.mcp_server.McpServerJsonOutputFiltering getJsonOutputFiltering() {
        return this.jsonOutputFiltering;
    }

    /**
     *  <p>The Store this MCP Server's shopper sessions are scoped to. Must reference an existing Store in the Project.</p>
     */

    public com.commercetools.api.models.store.StoreKeyReference getStore() {
        return this.store;
    }

    /**
     *  <p>Country shopper sessions run against.</p>
     */

    public String getCountry() {
        return this.country;
    }

    /**
     *  <p>Locale shopper sessions run against. Must be one of the Store's languages, or one of the Project's languages if the Store restricts none.</p>
     */

    public String getLocale() {
        return this.locale;
    }

    /**
     *  <p>Channel used to resolve Prices for shopper sessions. Must belong to the Store, or exist Project-wide with the <code>ProductDistribution</code> role.</p>
     */

    public com.commercetools.api.models.channel.ChannelReference getDistributionChannel() {
        return this.distributionChannel;
    }

    /**
     *  <p>Channel used to resolve inventory for shopper sessions. Must belong to the Store, or exist Project-wide with the <code>InventorySupply</code> role.</p>
     */

    public com.commercetools.api.models.channel.ChannelReference getSupplyChannel() {
        return this.supplyChannel;
    }

    /**
     *  <p>Currency shopper sessions run against. Must be one of the Project's configured currencies.</p>
     */

    public String getCurrencyCode() {
        return this.currencyCode;
    }

    /**
     *  <p>Whether <code>search_catalog</code> requires actual on-hand stock in the resolved supply Channel, instead of merely a carried inventory entry. <code>lookup_catalog</code> and <code>get_product</code> are unaffected either way. Defaults to <code>false</code>.</p>
     */

    public Boolean getRequireStockForChannel() {
        return this.requireStockForChannel;
    }

    /**
     *  <p>The <code>inventoryMode</code> that <code>create_cart</code> sets on the carts it creates. <code>update_cart</code> never changes it. Supported values are <code>None</code>, <code>TrackOnly</code>, and <code>ReserveOnOrder</code>. <code>ReserveOnCart</code> is not supported for Shopper MCP and is rejected. If omitted, commercetools applies its default, <code>None</code>.</p>
     */

    public com.commercetools.api.models.cart.InventoryMode getInventoryMode() {
        return this.inventoryMode;
    }

    public void setMajorVersion(final String majorVersion) {
        this.majorVersion = majorVersion;
    }

    public void setTools(final com.commercetools.api.models.mcp_server.McpServerTool... tools) {
        this.tools = new ArrayList<>(Arrays.asList(tools));
    }

    public void setTools(final java.util.List<com.commercetools.api.models.mcp_server.McpServerTool> tools) {
        this.tools = tools;
    }

    public void setToolCustomizations(
            final com.commercetools.api.models.mcp_server.ToolCustomization... toolCustomizations) {
        this.toolCustomizations = new ArrayList<>(Arrays.asList(toolCustomizations));
    }

    public void setToolCustomizations(
            final java.util.List<com.commercetools.api.models.mcp_server.ToolCustomization> toolCustomizations) {
        this.toolCustomizations = toolCustomizations;
    }

    public void setJsonOutputFiltering(
            final com.commercetools.api.models.mcp_server.McpServerJsonOutputFiltering jsonOutputFiltering) {
        this.jsonOutputFiltering = jsonOutputFiltering;
    }

    public void setStore(final com.commercetools.api.models.store.StoreKeyReference store) {
        this.store = store;
    }

    public void setCountry(final String country) {
        this.country = country;
    }

    public void setLocale(final String locale) {
        this.locale = locale;
    }

    public void setDistributionChannel(
            final com.commercetools.api.models.channel.ChannelReference distributionChannel) {
        this.distributionChannel = distributionChannel;
    }

    public void setSupplyChannel(final com.commercetools.api.models.channel.ChannelReference supplyChannel) {
        this.supplyChannel = supplyChannel;
    }

    public void setCurrencyCode(final String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public void setRequireStockForChannel(final Boolean requireStockForChannel) {
        this.requireStockForChannel = requireStockForChannel;
    }

    public void setInventoryMode(final com.commercetools.api.models.cart.InventoryMode inventoryMode) {
        this.inventoryMode = inventoryMode;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        UCPShopperMcpServerConfigDraftImpl that = (UCPShopperMcpServerConfigDraftImpl) o;

        return new EqualsBuilder().append(type, that.type)
                .append(majorVersion, that.majorVersion)
                .append(tools, that.tools)
                .append(toolCustomizations, that.toolCustomizations)
                .append(jsonOutputFiltering, that.jsonOutputFiltering)
                .append(store, that.store)
                .append(country, that.country)
                .append(locale, that.locale)
                .append(distributionChannel, that.distributionChannel)
                .append(supplyChannel, that.supplyChannel)
                .append(currencyCode, that.currencyCode)
                .append(requireStockForChannel, that.requireStockForChannel)
                .append(inventoryMode, that.inventoryMode)
                .append(type, that.type)
                .append(majorVersion, that.majorVersion)
                .append(tools, that.tools)
                .append(toolCustomizations, that.toolCustomizations)
                .append(jsonOutputFiltering, that.jsonOutputFiltering)
                .append(store, that.store)
                .append(country, that.country)
                .append(locale, that.locale)
                .append(distributionChannel, that.distributionChannel)
                .append(supplyChannel, that.supplyChannel)
                .append(currencyCode, that.currencyCode)
                .append(requireStockForChannel, that.requireStockForChannel)
                .append(inventoryMode, that.inventoryMode)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(type)
                .append(majorVersion)
                .append(tools)
                .append(toolCustomizations)
                .append(jsonOutputFiltering)
                .append(store)
                .append(country)
                .append(locale)
                .append(distributionChannel)
                .append(supplyChannel)
                .append(currencyCode)
                .append(requireStockForChannel)
                .append(inventoryMode)
                .toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("type", type)
                .append("majorVersion", majorVersion)
                .append("tools", tools)
                .append("toolCustomizations", toolCustomizations)
                .append("jsonOutputFiltering", jsonOutputFiltering)
                .append("store", store)
                .append("country", country)
                .append("locale", locale)
                .append("distributionChannel", distributionChannel)
                .append("supplyChannel", supplyChannel)
                .append("currencyCode", currencyCode)
                .append("requireStockForChannel", requireStockForChannel)
                .append("inventoryMode", inventoryMode)
                .build();
    }

    @Override
    public UCPShopperMcpServerConfigDraft copyDeep() {
        return UCPShopperMcpServerConfigDraft.deepCopy(this);
    }
}
