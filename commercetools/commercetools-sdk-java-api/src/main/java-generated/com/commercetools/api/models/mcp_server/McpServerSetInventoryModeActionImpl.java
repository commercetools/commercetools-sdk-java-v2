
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
 *  <p>Sets the <a href="https://docs.commercetools.com/apis/ctp:api:type:InventoryMode" rel="nofollow">inventory mode</a> used for stock checks of the MCP Server.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class McpServerSetInventoryModeActionImpl implements McpServerSetInventoryModeAction, ModelBase {

    private String action;

    private com.commercetools.api.models.cart.InventoryMode inventoryMode;

    /**
     * create instance with all properties
     */
    @JsonCreator
    McpServerSetInventoryModeActionImpl(
            @JsonProperty("inventoryMode") final com.commercetools.api.models.cart.InventoryMode inventoryMode) {
        this.inventoryMode = inventoryMode;
        this.action = SET_INVENTORY_MODE;
    }

    /**
     * create empty instance
     */
    public McpServerSetInventoryModeActionImpl() {
        this.action = SET_INVENTORY_MODE;
    }

    /**
     *  <p>Identifies the update action to perform, such as <code>addTool</code>, <code>removeTool</code>, or <code>setTools</code>.</p>
     */

    public String getAction() {
        return this.action;
    }

    /**
     *  <p>New inventory mode to set. <code>ReserveOnCart</code> is not supported for Shopper MCP and is rejected.</p>
     */

    public com.commercetools.api.models.cart.InventoryMode getInventoryMode() {
        return this.inventoryMode;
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

        McpServerSetInventoryModeActionImpl that = (McpServerSetInventoryModeActionImpl) o;

        return new EqualsBuilder().append(action, that.action)
                .append(inventoryMode, that.inventoryMode)
                .append(action, that.action)
                .append(inventoryMode, that.inventoryMode)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(action).append(inventoryMode).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("action", action)
                .append("inventoryMode", inventoryMode)
                .build();
    }

    @Override
    public McpServerSetInventoryModeAction copyDeep() {
        return McpServerSetInventoryModeAction.deepCopy(this);
    }
}
