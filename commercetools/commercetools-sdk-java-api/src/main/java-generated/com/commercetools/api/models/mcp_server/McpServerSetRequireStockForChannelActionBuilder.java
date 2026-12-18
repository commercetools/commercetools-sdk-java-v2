
package com.commercetools.api.models.mcp_server;

import java.util.*;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * McpServerSetRequireStockForChannelActionBuilder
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
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class McpServerSetRequireStockForChannelActionBuilder
        implements Builder<McpServerSetRequireStockForChannelAction> {

    private Boolean requireStockForChannel;

    /**
     *  <p>Whether to require stock. <code>lookup_catalog</code> and <code>get_product</code> are unaffected either way.</p>
     * @param requireStockForChannel value to be set
     * @return Builder
     */

    public McpServerSetRequireStockForChannelActionBuilder requireStockForChannel(
            final Boolean requireStockForChannel) {
        this.requireStockForChannel = requireStockForChannel;
        return this;
    }

    /**
     *  <p>Whether to require stock. <code>lookup_catalog</code> and <code>get_product</code> are unaffected either way.</p>
     * @return requireStockForChannel
     */

    public Boolean getRequireStockForChannel() {
        return this.requireStockForChannel;
    }

    /**
     * builds McpServerSetRequireStockForChannelAction with checking for non-null required values
     * @return McpServerSetRequireStockForChannelAction
     */
    public McpServerSetRequireStockForChannelAction build() {
        Objects.requireNonNull(requireStockForChannel,
            McpServerSetRequireStockForChannelAction.class + ": requireStockForChannel is missing");
        return new McpServerSetRequireStockForChannelActionImpl(requireStockForChannel);
    }

    /**
     * builds McpServerSetRequireStockForChannelAction without checking for non-null required values
     * @return McpServerSetRequireStockForChannelAction
     */
    public McpServerSetRequireStockForChannelAction buildUnchecked() {
        return new McpServerSetRequireStockForChannelActionImpl(requireStockForChannel);
    }

    /**
     * factory method for an instance of McpServerSetRequireStockForChannelActionBuilder
     * @return builder
     */
    public static McpServerSetRequireStockForChannelActionBuilder of() {
        return new McpServerSetRequireStockForChannelActionBuilder();
    }

    /**
     * create builder for McpServerSetRequireStockForChannelAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static McpServerSetRequireStockForChannelActionBuilder of(
            final McpServerSetRequireStockForChannelAction template) {
        McpServerSetRequireStockForChannelActionBuilder builder = new McpServerSetRequireStockForChannelActionBuilder();
        builder.requireStockForChannel = template.getRequireStockForChannel();
        return builder;
    }

}
