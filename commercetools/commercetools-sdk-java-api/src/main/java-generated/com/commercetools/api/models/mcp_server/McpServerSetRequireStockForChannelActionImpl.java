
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
 *  <p>Sets whether <code>search_catalog</code> requires actual on-hand stock in the resolved supply Channel of the MCP Server.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class McpServerSetRequireStockForChannelActionImpl
        implements McpServerSetRequireStockForChannelAction, ModelBase {

    private String action;

    private Boolean requireStockForChannel;

    /**
     * create instance with all properties
     */
    @JsonCreator
    McpServerSetRequireStockForChannelActionImpl(
            @JsonProperty("requireStockForChannel") final Boolean requireStockForChannel) {
        this.requireStockForChannel = requireStockForChannel;
        this.action = SET_REQUIRE_STOCK_FOR_CHANNEL;
    }

    /**
     * create empty instance
     */
    public McpServerSetRequireStockForChannelActionImpl() {
        this.action = SET_REQUIRE_STOCK_FOR_CHANNEL;
    }

    /**
     *  <p>Identifies the update action to perform, such as <code>addTool</code>, <code>removeTool</code>, or <code>setTools</code>.</p>
     */

    public String getAction() {
        return this.action;
    }

    /**
     *  <p>Whether to require stock. <code>lookup_catalog</code> and <code>get_product</code> are unaffected either way.</p>
     */

    public Boolean getRequireStockForChannel() {
        return this.requireStockForChannel;
    }

    public void setRequireStockForChannel(final Boolean requireStockForChannel) {
        this.requireStockForChannel = requireStockForChannel;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        McpServerSetRequireStockForChannelActionImpl that = (McpServerSetRequireStockForChannelActionImpl) o;

        return new EqualsBuilder().append(action, that.action)
                .append(requireStockForChannel, that.requireStockForChannel)
                .append(action, that.action)
                .append(requireStockForChannel, that.requireStockForChannel)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(action).append(requireStockForChannel).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("action", action)
                .append("requireStockForChannel", requireStockForChannel)
                .build();
    }

    @Override
    public McpServerSetRequireStockForChannelAction copyDeep() {
        return McpServerSetRequireStockForChannelAction.deepCopy(this);
    }
}
