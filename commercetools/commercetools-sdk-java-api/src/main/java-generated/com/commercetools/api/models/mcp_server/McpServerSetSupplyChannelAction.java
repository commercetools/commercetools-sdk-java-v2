
package com.commercetools.api.models.mcp_server;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.commercetools.api.models.channel.ChannelReference;
import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>Sets the Channel used to resolve inventory for shopper sessions of the MCP Server.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     McpServerSetSupplyChannelAction mcpServerSetSupplyChannelAction = McpServerSetSupplyChannelAction.builder()
 *             .supplyChannel(supplyChannelBuilder -> supplyChannelBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("setSupplyChannel")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = McpServerSetSupplyChannelActionImpl.class)
public interface McpServerSetSupplyChannelAction extends McpServerUpdateAction {

    /**
     * discriminator value for McpServerSetSupplyChannelAction
     */
    String SET_SUPPLY_CHANNEL = "setSupplyChannel";

    /**
     *  <p>New Channel to set. Must belong to the Store, or exist Project-wide with the <code>InventorySupply</code> role.</p>
     * @return supplyChannel
     */
    @NotNull
    @Valid
    @JsonProperty("supplyChannel")
    public ChannelReference getSupplyChannel();

    /**
     *  <p>New Channel to set. Must belong to the Store, or exist Project-wide with the <code>InventorySupply</code> role.</p>
     * @param supplyChannel value to be set
     */

    public void setSupplyChannel(final ChannelReference supplyChannel);

    /**
     * factory method
     * @return instance of McpServerSetSupplyChannelAction
     */
    public static McpServerSetSupplyChannelAction of() {
        return new McpServerSetSupplyChannelActionImpl();
    }

    /**
     * factory method to create a shallow copy McpServerSetSupplyChannelAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static McpServerSetSupplyChannelAction of(final McpServerSetSupplyChannelAction template) {
        McpServerSetSupplyChannelActionImpl instance = new McpServerSetSupplyChannelActionImpl();
        instance.setSupplyChannel(template.getSupplyChannel());
        return instance;
    }

    public McpServerSetSupplyChannelAction copyDeep();

    /**
     * factory method to create a deep copy of McpServerSetSupplyChannelAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static McpServerSetSupplyChannelAction deepCopy(@Nullable final McpServerSetSupplyChannelAction template) {
        if (template == null) {
            return null;
        }
        McpServerSetSupplyChannelActionImpl instance = new McpServerSetSupplyChannelActionImpl();
        instance.setSupplyChannel(
            com.commercetools.api.models.channel.ChannelReference.deepCopy(template.getSupplyChannel()));
        return instance;
    }

    /**
     * builder factory method for McpServerSetSupplyChannelAction
     * @return builder
     */
    public static McpServerSetSupplyChannelActionBuilder builder() {
        return McpServerSetSupplyChannelActionBuilder.of();
    }

    /**
     * create builder for McpServerSetSupplyChannelAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static McpServerSetSupplyChannelActionBuilder builder(final McpServerSetSupplyChannelAction template) {
        return McpServerSetSupplyChannelActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withMcpServerSetSupplyChannelAction(Function<McpServerSetSupplyChannelAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<McpServerSetSupplyChannelAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<McpServerSetSupplyChannelAction>() {
            @Override
            public String toString() {
                return "TypeReference<McpServerSetSupplyChannelAction>";
            }
        };
    }
}
