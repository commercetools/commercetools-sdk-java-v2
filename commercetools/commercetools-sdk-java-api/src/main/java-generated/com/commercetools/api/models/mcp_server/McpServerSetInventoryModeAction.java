
package com.commercetools.api.models.mcp_server;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.commercetools.api.models.cart.InventoryMode;
import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>Sets the <a href="https://docs.commercetools.com/apis/ctp:api:type:InventoryMode" rel="nofollow">inventory mode</a> used for stock checks of the MCP Server.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     McpServerSetInventoryModeAction mcpServerSetInventoryModeAction = McpServerSetInventoryModeAction.builder()
 *             .inventoryMode(InventoryMode.NONE)
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("setInventoryMode")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = McpServerSetInventoryModeActionImpl.class)
public interface McpServerSetInventoryModeAction extends McpServerUpdateAction {

    /**
     * discriminator value for McpServerSetInventoryModeAction
     */
    String SET_INVENTORY_MODE = "setInventoryMode";

    /**
     *  <p>New inventory mode to set. <code>ReserveOnCart</code> is not supported for Shopper MCP and is rejected.</p>
     * @return inventoryMode
     */
    @NotNull
    @JsonProperty("inventoryMode")
    public InventoryMode getInventoryMode();

    /**
     *  <p>New inventory mode to set. <code>ReserveOnCart</code> is not supported for Shopper MCP and is rejected.</p>
     * @param inventoryMode value to be set
     */

    public void setInventoryMode(final InventoryMode inventoryMode);

    /**
     * factory method
     * @return instance of McpServerSetInventoryModeAction
     */
    public static McpServerSetInventoryModeAction of() {
        return new McpServerSetInventoryModeActionImpl();
    }

    /**
     * factory method to create a shallow copy McpServerSetInventoryModeAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static McpServerSetInventoryModeAction of(final McpServerSetInventoryModeAction template) {
        McpServerSetInventoryModeActionImpl instance = new McpServerSetInventoryModeActionImpl();
        instance.setInventoryMode(template.getInventoryMode());
        return instance;
    }

    public McpServerSetInventoryModeAction copyDeep();

    /**
     * factory method to create a deep copy of McpServerSetInventoryModeAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static McpServerSetInventoryModeAction deepCopy(@Nullable final McpServerSetInventoryModeAction template) {
        if (template == null) {
            return null;
        }
        McpServerSetInventoryModeActionImpl instance = new McpServerSetInventoryModeActionImpl();
        instance.setInventoryMode(template.getInventoryMode());
        return instance;
    }

    /**
     * builder factory method for McpServerSetInventoryModeAction
     * @return builder
     */
    public static McpServerSetInventoryModeActionBuilder builder() {
        return McpServerSetInventoryModeActionBuilder.of();
    }

    /**
     * create builder for McpServerSetInventoryModeAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static McpServerSetInventoryModeActionBuilder builder(final McpServerSetInventoryModeAction template) {
        return McpServerSetInventoryModeActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withMcpServerSetInventoryModeAction(Function<McpServerSetInventoryModeAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<McpServerSetInventoryModeAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<McpServerSetInventoryModeAction>() {
            @Override
            public String toString() {
                return "TypeReference<McpServerSetInventoryModeAction>";
            }
        };
    }
}
