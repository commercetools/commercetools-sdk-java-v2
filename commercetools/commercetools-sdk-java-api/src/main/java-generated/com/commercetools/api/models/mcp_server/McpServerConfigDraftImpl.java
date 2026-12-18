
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
 *  <p>Connection configuration for creating or updating an MCP Server. The <code>type</code> discriminator determines the concrete configuration shape and the set of tools available for this MCP Server. Supported values are <a href="https://docs.commercetools.com/apis/ctp:api:type:CommerceMcpServerConfigDraft" rel="nofollow">CommerceMcpServerConfigDraft</a> and <a href="https://docs.commercetools.com/apis/ctp:api:type:UCPShopperMcpServerConfigDraft" rel="nofollow">UCPShopperMcpServerConfigDraft</a>.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class McpServerConfigDraftImpl implements McpServerConfigDraft, ModelBase {

    private String type;

    /**
     * create instance with all properties
     */
    @JsonCreator
    McpServerConfigDraftImpl(@JsonProperty("type") final String type) {
        this.type = type;
    }

    /**
     * create empty instance
     */
    public McpServerConfigDraftImpl() {
    }

    /**
     *  <p>MCP Server type. Determines the shape of the configuration and the set of tools available for this MCP Server.</p>
     */

    public String getType() {
        return this.type;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        McpServerConfigDraftImpl that = (McpServerConfigDraftImpl) o;

        return new EqualsBuilder().append(type, that.type).append(type, that.type).isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(type).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("type", type).build();
    }

    @Override
    public McpServerConfigDraft copyDeep() {
        return McpServerConfigDraft.deepCopy(this);
    }
}
