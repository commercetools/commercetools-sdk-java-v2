
package com.commercetools.api.models.mcp_server;

import java.util.*;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * McpServerSetInventoryModeActionBuilder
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
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class McpServerSetInventoryModeActionBuilder implements Builder<McpServerSetInventoryModeAction> {

    private com.commercetools.api.models.cart.InventoryMode inventoryMode;

    /**
     *  <p>New inventory mode to set. <code>ReserveOnCart</code> is not supported for Shopper MCP and is rejected.</p>
     * @param inventoryMode value to be set
     * @return Builder
     */

    public McpServerSetInventoryModeActionBuilder inventoryMode(
            final com.commercetools.api.models.cart.InventoryMode inventoryMode) {
        this.inventoryMode = inventoryMode;
        return this;
    }

    /**
     *  <p>New inventory mode to set. <code>ReserveOnCart</code> is not supported for Shopper MCP and is rejected.</p>
     * @return inventoryMode
     */

    public com.commercetools.api.models.cart.InventoryMode getInventoryMode() {
        return this.inventoryMode;
    }

    /**
     * builds McpServerSetInventoryModeAction with checking for non-null required values
     * @return McpServerSetInventoryModeAction
     */
    public McpServerSetInventoryModeAction build() {
        Objects.requireNonNull(inventoryMode, McpServerSetInventoryModeAction.class + ": inventoryMode is missing");
        return new McpServerSetInventoryModeActionImpl(inventoryMode);
    }

    /**
     * builds McpServerSetInventoryModeAction without checking for non-null required values
     * @return McpServerSetInventoryModeAction
     */
    public McpServerSetInventoryModeAction buildUnchecked() {
        return new McpServerSetInventoryModeActionImpl(inventoryMode);
    }

    /**
     * factory method for an instance of McpServerSetInventoryModeActionBuilder
     * @return builder
     */
    public static McpServerSetInventoryModeActionBuilder of() {
        return new McpServerSetInventoryModeActionBuilder();
    }

    /**
     * create builder for McpServerSetInventoryModeAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static McpServerSetInventoryModeActionBuilder of(final McpServerSetInventoryModeAction template) {
        McpServerSetInventoryModeActionBuilder builder = new McpServerSetInventoryModeActionBuilder();
        builder.inventoryMode = template.getInventoryMode();
        return builder;
    }

}
