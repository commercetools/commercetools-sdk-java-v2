
package com.commercetools.api.models.mcp_server;

import java.util.*;

import io.vrap.rmf.base.client.utils.Generated;

/**
 * McpServerConfigBuilder
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class McpServerConfigBuilder {

    public com.commercetools.api.models.mcp_server.CommerceMcpServerConfigBuilder commerceMcpBuilder() {
        return com.commercetools.api.models.mcp_server.CommerceMcpServerConfigBuilder.of();
    }

    public com.commercetools.api.models.mcp_server.UCPShopperMcpServerConfigBuilder ucpShopperMcpBuilder() {
        return com.commercetools.api.models.mcp_server.UCPShopperMcpServerConfigBuilder.of();
    }

    /**
     * factory method for an instance of McpServerConfigBuilder
     * @return builder
     */
    public static McpServerConfigBuilder of() {
        return new McpServerConfigBuilder();
    }

}
