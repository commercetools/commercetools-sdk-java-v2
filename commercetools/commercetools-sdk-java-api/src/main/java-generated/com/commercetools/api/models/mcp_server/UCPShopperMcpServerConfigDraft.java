
package com.commercetools.api.models.mcp_server;

import java.time.*;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.annotation.Nullable;

import com.commercetools.api.models.cart.InventoryMode;
import com.commercetools.api.models.channel.ChannelReference;
import com.commercetools.api.models.store.StoreKeyReference;
import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>Connection configuration for creating or updating a Shopper MCP Server.</p>
 *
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
@io.vrap.rmf.base.client.utils.json.SubType("UCPShopperMCP")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = UCPShopperMcpServerConfigDraftImpl.class)
public interface UCPShopperMcpServerConfigDraft
        extends McpServerConfigDraft, io.vrap.rmf.base.client.Draft<UCPShopperMcpServerConfigDraft> {

    /**
     * discriminator value for UCPShopperMcpServerConfigDraft
     */
    String UCP_SHOPPER_MCP = "UCPShopperMCP";

    /**
     *  <p>Major version of this MCP Server type. The only supported version is <code>v1</code>.</p>
     * @return majorVersion
     */
    @NotNull
    @JsonProperty("majorVersion")
    public String getMajorVersion();

    /**
     *  <p>List of tools to enable for this MCP Server. See <span>Shopper MCP tools</span>.</p>
     * @return tools
     */
    @NotNull
    @JsonProperty("tools")
    public List<McpServerTool> getTools();

    /**
     *  <p>Per-tool customizations applied at <code>tools/list</code> and <code>tools/call</code> time, such as overriding a tool's description or constraining its parameters.</p>
     * @return toolCustomizations
     */
    @Valid
    @JsonProperty("toolCustomizations")
    public List<ToolCustomization> getToolCustomizations();

    /**
     *  <p>Response field-filtering rules applied to the catalog tool responses. Only <code>fieldPaths</code> are accepted, under <code>redact</code> and <code>drop</code>, and each path must start at <code>products</code> or <code>product</code>. A filter that matches nothing, or that would make a response invalid, is rejected. See <span>Trim catalog responses</span>.</p>
     * @return jsonOutputFiltering
     */
    @Valid
    @JsonProperty("jsonOutputFiltering")
    public McpServerJsonOutputFiltering getJsonOutputFiltering();

    /**
     *  <p>The Store this MCP Server's shopper sessions are scoped to. Must reference an existing Store in the Project.</p>
     * @return store
     */
    @NotNull
    @Valid
    @JsonProperty("store")
    public StoreKeyReference getStore();

    /**
     *  <p>Country shopper sessions run against.</p>
     * @return country
     */
    @NotNull
    @JsonProperty("country")
    public String getCountry();

    /**
     *  <p>Locale shopper sessions run against. Must be one of the Store's languages, or one of the Project's languages if the Store restricts none.</p>
     * @return locale
     */
    @NotNull
    @JsonProperty("locale")
    public String getLocale();

    /**
     *  <p>Channel used to resolve Prices for shopper sessions. Must belong to the Store, or exist Project-wide with the <code>ProductDistribution</code> role.</p>
     * @return distributionChannel
     */
    @NotNull
    @Valid
    @JsonProperty("distributionChannel")
    public ChannelReference getDistributionChannel();

    /**
     *  <p>Channel used to resolve inventory for shopper sessions. Must belong to the Store, or exist Project-wide with the <code>InventorySupply</code> role.</p>
     * @return supplyChannel
     */
    @NotNull
    @Valid
    @JsonProperty("supplyChannel")
    public ChannelReference getSupplyChannel();

    /**
     *  <p>Currency shopper sessions run against. Must be one of the Project's configured currencies.</p>
     * @return currencyCode
     */
    @NotNull
    @JsonProperty("currencyCode")
    public String getCurrencyCode();

    /**
     *  <p>Whether <code>search_catalog</code> requires actual on-hand stock in the resolved supply Channel, instead of merely a carried inventory entry. <code>lookup_catalog</code> and <code>get_product</code> are unaffected either way. Defaults to <code>false</code>.</p>
     * @return requireStockForChannel
     */

    @JsonProperty("requireStockForChannel")
    public Boolean getRequireStockForChannel();

    /**
     *  <p>The <code>inventoryMode</code> that <code>create_cart</code> sets on the carts it creates. <code>update_cart</code> never changes it. Supported values are <code>None</code>, <code>TrackOnly</code>, and <code>ReserveOnOrder</code>. <code>ReserveOnCart</code> is not supported for Shopper MCP and is rejected. If omitted, commercetools applies its default, <code>None</code>.</p>
     * @return inventoryMode
     */

    @JsonProperty("inventoryMode")
    public InventoryMode getInventoryMode();

    /**
     *  <p>Major version of this MCP Server type. The only supported version is <code>v1</code>.</p>
     * @param majorVersion value to be set
     */

    public void setMajorVersion(final String majorVersion);

    /**
     *  <p>List of tools to enable for this MCP Server. See <span>Shopper MCP tools</span>.</p>
     * @param tools values to be set
     */

    @JsonIgnore
    public void setTools(final McpServerTool... tools);

    /**
     *  <p>List of tools to enable for this MCP Server. See <span>Shopper MCP tools</span>.</p>
     * @param tools values to be set
     */

    public void setTools(final List<McpServerTool> tools);

    /**
     *  <p>Per-tool customizations applied at <code>tools/list</code> and <code>tools/call</code> time, such as overriding a tool's description or constraining its parameters.</p>
     * @param toolCustomizations values to be set
     */

    @JsonIgnore
    public void setToolCustomizations(final ToolCustomization... toolCustomizations);

    /**
     *  <p>Per-tool customizations applied at <code>tools/list</code> and <code>tools/call</code> time, such as overriding a tool's description or constraining its parameters.</p>
     * @param toolCustomizations values to be set
     */

    public void setToolCustomizations(final List<ToolCustomization> toolCustomizations);

    /**
     *  <p>Response field-filtering rules applied to the catalog tool responses. Only <code>fieldPaths</code> are accepted, under <code>redact</code> and <code>drop</code>, and each path must start at <code>products</code> or <code>product</code>. A filter that matches nothing, or that would make a response invalid, is rejected. See <span>Trim catalog responses</span>.</p>
     * @param jsonOutputFiltering value to be set
     */

    public void setJsonOutputFiltering(final McpServerJsonOutputFiltering jsonOutputFiltering);

    /**
     *  <p>The Store this MCP Server's shopper sessions are scoped to. Must reference an existing Store in the Project.</p>
     * @param store value to be set
     */

    public void setStore(final StoreKeyReference store);

    /**
     *  <p>Country shopper sessions run against.</p>
     * @param country value to be set
     */

    public void setCountry(final String country);

    /**
     *  <p>Locale shopper sessions run against. Must be one of the Store's languages, or one of the Project's languages if the Store restricts none.</p>
     * @param locale value to be set
     */

    public void setLocale(final String locale);

    /**
     *  <p>Channel used to resolve Prices for shopper sessions. Must belong to the Store, or exist Project-wide with the <code>ProductDistribution</code> role.</p>
     * @param distributionChannel value to be set
     */

    public void setDistributionChannel(final ChannelReference distributionChannel);

    /**
     *  <p>Channel used to resolve inventory for shopper sessions. Must belong to the Store, or exist Project-wide with the <code>InventorySupply</code> role.</p>
     * @param supplyChannel value to be set
     */

    public void setSupplyChannel(final ChannelReference supplyChannel);

    /**
     *  <p>Currency shopper sessions run against. Must be one of the Project's configured currencies.</p>
     * @param currencyCode value to be set
     */

    public void setCurrencyCode(final String currencyCode);

    /**
     *  <p>Whether <code>search_catalog</code> requires actual on-hand stock in the resolved supply Channel, instead of merely a carried inventory entry. <code>lookup_catalog</code> and <code>get_product</code> are unaffected either way. Defaults to <code>false</code>.</p>
     * @param requireStockForChannel value to be set
     */

    public void setRequireStockForChannel(final Boolean requireStockForChannel);

    /**
     *  <p>The <code>inventoryMode</code> that <code>create_cart</code> sets on the carts it creates. <code>update_cart</code> never changes it. Supported values are <code>None</code>, <code>TrackOnly</code>, and <code>ReserveOnOrder</code>. <code>ReserveOnCart</code> is not supported for Shopper MCP and is rejected. If omitted, commercetools applies its default, <code>None</code>.</p>
     * @param inventoryMode value to be set
     */

    public void setInventoryMode(final InventoryMode inventoryMode);

    /**
     * factory method
     * @return instance of UCPShopperMcpServerConfigDraft
     */
    public static UCPShopperMcpServerConfigDraft of() {
        return new UCPShopperMcpServerConfigDraftImpl();
    }

    /**
     * factory method to create a shallow copy UCPShopperMcpServerConfigDraft
     * @param template instance to be copied
     * @return copy instance
     */
    public static UCPShopperMcpServerConfigDraft of(final UCPShopperMcpServerConfigDraft template) {
        UCPShopperMcpServerConfigDraftImpl instance = new UCPShopperMcpServerConfigDraftImpl();
        instance.setMajorVersion(template.getMajorVersion());
        instance.setTools(template.getTools());
        instance.setToolCustomizations(template.getToolCustomizations());
        instance.setJsonOutputFiltering(template.getJsonOutputFiltering());
        instance.setStore(template.getStore());
        instance.setCountry(template.getCountry());
        instance.setLocale(template.getLocale());
        instance.setDistributionChannel(template.getDistributionChannel());
        instance.setSupplyChannel(template.getSupplyChannel());
        instance.setCurrencyCode(template.getCurrencyCode());
        instance.setRequireStockForChannel(template.getRequireStockForChannel());
        instance.setInventoryMode(template.getInventoryMode());
        return instance;
    }

    public UCPShopperMcpServerConfigDraft copyDeep();

    /**
     * factory method to create a deep copy of UCPShopperMcpServerConfigDraft
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static UCPShopperMcpServerConfigDraft deepCopy(@Nullable final UCPShopperMcpServerConfigDraft template) {
        if (template == null) {
            return null;
        }
        UCPShopperMcpServerConfigDraftImpl instance = new UCPShopperMcpServerConfigDraftImpl();
        instance.setMajorVersion(template.getMajorVersion());
        instance.setTools(Optional.ofNullable(template.getTools()).map(ArrayList::new).orElse(null));
        instance.setToolCustomizations(Optional.ofNullable(template.getToolCustomizations())
                .map(t -> t.stream()
                        .map(com.commercetools.api.models.mcp_server.ToolCustomization::deepCopy)
                        .collect(Collectors.toList()))
                .orElse(null));
        instance.setJsonOutputFiltering(com.commercetools.api.models.mcp_server.McpServerJsonOutputFiltering
                .deepCopy(template.getJsonOutputFiltering()));
        instance.setStore(com.commercetools.api.models.store.StoreKeyReference.deepCopy(template.getStore()));
        instance.setCountry(template.getCountry());
        instance.setLocale(template.getLocale());
        instance.setDistributionChannel(
            com.commercetools.api.models.channel.ChannelReference.deepCopy(template.getDistributionChannel()));
        instance.setSupplyChannel(
            com.commercetools.api.models.channel.ChannelReference.deepCopy(template.getSupplyChannel()));
        instance.setCurrencyCode(template.getCurrencyCode());
        instance.setRequireStockForChannel(template.getRequireStockForChannel());
        instance.setInventoryMode(template.getInventoryMode());
        return instance;
    }

    /**
     * builder factory method for UCPShopperMcpServerConfigDraft
     * @return builder
     */
    public static UCPShopperMcpServerConfigDraftBuilder builder() {
        return UCPShopperMcpServerConfigDraftBuilder.of();
    }

    /**
     * create builder for UCPShopperMcpServerConfigDraft instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static UCPShopperMcpServerConfigDraftBuilder builder(final UCPShopperMcpServerConfigDraft template) {
        return UCPShopperMcpServerConfigDraftBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withUCPShopperMcpServerConfigDraft(Function<UCPShopperMcpServerConfigDraft, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<UCPShopperMcpServerConfigDraft> typeReference() {
        return new tools.jackson.core.type.TypeReference<UCPShopperMcpServerConfigDraft>() {
            @Override
            public String toString() {
                return "TypeReference<UCPShopperMcpServerConfigDraft>";
            }
        };
    }
}
