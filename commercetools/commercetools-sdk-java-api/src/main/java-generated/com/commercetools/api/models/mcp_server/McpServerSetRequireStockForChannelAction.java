
package com.commercetools.api.models.mcp_server;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>Sets whether <code>search_catalog</code> requires actual on-hand stock in the resolved supply Channel of the MCP Server.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     McpServerSetRequireStockForChannelAction mcpServerSetRequireStockForChannelAction = McpServerSetRequireStockForChannelAction.builder()
 *             .requireStockForChannel(true)
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("setRequireStockForChannel")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = McpServerSetRequireStockForChannelActionImpl.class)
public interface McpServerSetRequireStockForChannelAction extends McpServerUpdateAction {

    /**
     * discriminator value for McpServerSetRequireStockForChannelAction
     */
    String SET_REQUIRE_STOCK_FOR_CHANNEL = "setRequireStockForChannel";

    /**
     *  <p>Whether to require stock. <code>lookup_catalog</code> and <code>get_product</code> are unaffected either way.</p>
     * @return requireStockForChannel
     */
    @NotNull
    @JsonProperty("requireStockForChannel")
    public Boolean getRequireStockForChannel();

    /**
     *  <p>Whether to require stock. <code>lookup_catalog</code> and <code>get_product</code> are unaffected either way.</p>
     * @param requireStockForChannel value to be set
     */

    public void setRequireStockForChannel(final Boolean requireStockForChannel);

    /**
     * factory method
     * @return instance of McpServerSetRequireStockForChannelAction
     */
    public static McpServerSetRequireStockForChannelAction of() {
        return new McpServerSetRequireStockForChannelActionImpl();
    }

    /**
     * factory method to create a shallow copy McpServerSetRequireStockForChannelAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static McpServerSetRequireStockForChannelAction of(final McpServerSetRequireStockForChannelAction template) {
        McpServerSetRequireStockForChannelActionImpl instance = new McpServerSetRequireStockForChannelActionImpl();
        instance.setRequireStockForChannel(template.getRequireStockForChannel());
        return instance;
    }

    public McpServerSetRequireStockForChannelAction copyDeep();

    /**
     * factory method to create a deep copy of McpServerSetRequireStockForChannelAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static McpServerSetRequireStockForChannelAction deepCopy(
            @Nullable final McpServerSetRequireStockForChannelAction template) {
        if (template == null) {
            return null;
        }
        McpServerSetRequireStockForChannelActionImpl instance = new McpServerSetRequireStockForChannelActionImpl();
        instance.setRequireStockForChannel(template.getRequireStockForChannel());
        return instance;
    }

    /**
     * builder factory method for McpServerSetRequireStockForChannelAction
     * @return builder
     */
    public static McpServerSetRequireStockForChannelActionBuilder builder() {
        return McpServerSetRequireStockForChannelActionBuilder.of();
    }

    /**
     * create builder for McpServerSetRequireStockForChannelAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static McpServerSetRequireStockForChannelActionBuilder builder(
            final McpServerSetRequireStockForChannelAction template) {
        return McpServerSetRequireStockForChannelActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withMcpServerSetRequireStockForChannelAction(
            Function<McpServerSetRequireStockForChannelAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<McpServerSetRequireStockForChannelAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<McpServerSetRequireStockForChannelAction>() {
            @Override
            public String toString() {
                return "TypeReference<McpServerSetRequireStockForChannelAction>";
            }
        };
    }
}
