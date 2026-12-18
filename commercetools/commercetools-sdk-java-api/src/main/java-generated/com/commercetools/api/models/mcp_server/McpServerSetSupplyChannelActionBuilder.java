
package com.commercetools.api.models.mcp_server;

import java.util.*;
import java.util.function.Function;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * McpServerSetSupplyChannelActionBuilder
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
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class McpServerSetSupplyChannelActionBuilder implements Builder<McpServerSetSupplyChannelAction> {

    private com.commercetools.api.models.channel.ChannelReference supplyChannel;

    /**
     *  <p>New Channel to set. Must belong to the Store, or exist Project-wide with the <code>InventorySupply</code> role.</p>
     * @param builder function to build the supplyChannel value
     * @return Builder
     */

    public McpServerSetSupplyChannelActionBuilder supplyChannel(
            Function<com.commercetools.api.models.channel.ChannelReferenceBuilder, com.commercetools.api.models.channel.ChannelReferenceBuilder> builder) {
        this.supplyChannel = builder.apply(com.commercetools.api.models.channel.ChannelReferenceBuilder.of()).build();
        return this;
    }

    /**
     *  <p>New Channel to set. Must belong to the Store, or exist Project-wide with the <code>InventorySupply</code> role.</p>
     * @param builder function to build the supplyChannel value
     * @return Builder
     */

    public McpServerSetSupplyChannelActionBuilder withSupplyChannel(
            Function<com.commercetools.api.models.channel.ChannelReferenceBuilder, com.commercetools.api.models.channel.ChannelReference> builder) {
        this.supplyChannel = builder.apply(com.commercetools.api.models.channel.ChannelReferenceBuilder.of());
        return this;
    }

    /**
     *  <p>New Channel to set. Must belong to the Store, or exist Project-wide with the <code>InventorySupply</code> role.</p>
     * @param supplyChannel value to be set
     * @return Builder
     */

    public McpServerSetSupplyChannelActionBuilder supplyChannel(
            final com.commercetools.api.models.channel.ChannelReference supplyChannel) {
        this.supplyChannel = supplyChannel;
        return this;
    }

    /**
     *  <p>New Channel to set. Must belong to the Store, or exist Project-wide with the <code>InventorySupply</code> role.</p>
     * @return supplyChannel
     */

    public com.commercetools.api.models.channel.ChannelReference getSupplyChannel() {
        return this.supplyChannel;
    }

    /**
     * builds McpServerSetSupplyChannelAction with checking for non-null required values
     * @return McpServerSetSupplyChannelAction
     */
    public McpServerSetSupplyChannelAction build() {
        Objects.requireNonNull(supplyChannel, McpServerSetSupplyChannelAction.class + ": supplyChannel is missing");
        return new McpServerSetSupplyChannelActionImpl(supplyChannel);
    }

    /**
     * builds McpServerSetSupplyChannelAction without checking for non-null required values
     * @return McpServerSetSupplyChannelAction
     */
    public McpServerSetSupplyChannelAction buildUnchecked() {
        return new McpServerSetSupplyChannelActionImpl(supplyChannel);
    }

    /**
     * factory method for an instance of McpServerSetSupplyChannelActionBuilder
     * @return builder
     */
    public static McpServerSetSupplyChannelActionBuilder of() {
        return new McpServerSetSupplyChannelActionBuilder();
    }

    /**
     * create builder for McpServerSetSupplyChannelAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static McpServerSetSupplyChannelActionBuilder of(final McpServerSetSupplyChannelAction template) {
        McpServerSetSupplyChannelActionBuilder builder = new McpServerSetSupplyChannelActionBuilder();
        builder.supplyChannel = template.getSupplyChannel();
        return builder;
    }

}
