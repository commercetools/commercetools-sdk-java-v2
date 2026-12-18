
package com.commercetools.api.models.mcp_server;

import java.util.*;

import io.vrap.rmf.base.client.utils.Generated;

/**
 * McpServerConfigDraftBuilder
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class McpServerConfigDraftBuilder {

    public com.commercetools.api.models.mcp_server.CommerceMcpServerConfigDraftBuilder commerceMcpBuilder() {
        return com.commercetools.api.models.mcp_server.CommerceMcpServerConfigDraftBuilder.of();
    }

    public com.commercetools.api.models.mcp_server.UCPShopperMcpServerConfigDraftBuilder ucpShopperMcpBuilder() {
        return com.commercetools.api.models.mcp_server.UCPShopperMcpServerConfigDraftBuilder.of();
    }

    /**
     * factory method for an instance of McpServerConfigDraftBuilder
     * @return builder
     */
    public static McpServerConfigDraftBuilder of() {
        return new McpServerConfigDraftBuilder();
    }

}
