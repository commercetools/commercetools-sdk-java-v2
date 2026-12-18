
package com.commercetools.api.models.mcp_server;

import java.util.*;
import java.util.function.Function;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * McpServerSetDistributionChannelActionBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     McpServerSetDistributionChannelAction mcpServerSetDistributionChannelAction = McpServerSetDistributionChannelAction.builder()
 *             .distributionChannel(distributionChannelBuilder -> distributionChannelBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class McpServerSetDistributionChannelActionBuilder implements Builder<McpServerSetDistributionChannelAction> {

    private com.commercetools.api.models.channel.ChannelReference distributionChannel;

    /**
     *  <p>New Channel to set. Must belong to the Store, or exist Project-wide with the <code>ProductDistribution</code> role.</p>
     * @param builder function to build the distributionChannel value
     * @return Builder
     */

    public McpServerSetDistributionChannelActionBuilder distributionChannel(
            Function<com.commercetools.api.models.channel.ChannelReferenceBuilder, com.commercetools.api.models.channel.ChannelReferenceBuilder> builder) {
        this.distributionChannel = builder.apply(com.commercetools.api.models.channel.ChannelReferenceBuilder.of())
                .build();
        return this;
    }

    /**
     *  <p>New Channel to set. Must belong to the Store, or exist Project-wide with the <code>ProductDistribution</code> role.</p>
     * @param builder function to build the distributionChannel value
     * @return Builder
     */

    public McpServerSetDistributionChannelActionBuilder withDistributionChannel(
            Function<com.commercetools.api.models.channel.ChannelReferenceBuilder, com.commercetools.api.models.channel.ChannelReference> builder) {
        this.distributionChannel = builder.apply(com.commercetools.api.models.channel.ChannelReferenceBuilder.of());
        return this;
    }

    /**
     *  <p>New Channel to set. Must belong to the Store, or exist Project-wide with the <code>ProductDistribution</code> role.</p>
     * @param distributionChannel value to be set
     * @return Builder
     */

    public McpServerSetDistributionChannelActionBuilder distributionChannel(
            final com.commercetools.api.models.channel.ChannelReference distributionChannel) {
        this.distributionChannel = distributionChannel;
        return this;
    }

    /**
     *  <p>New Channel to set. Must belong to the Store, or exist Project-wide with the <code>ProductDistribution</code> role.</p>
     * @return distributionChannel
     */

    public com.commercetools.api.models.channel.ChannelReference getDistributionChannel() {
        return this.distributionChannel;
    }

    /**
     * builds McpServerSetDistributionChannelAction with checking for non-null required values
     * @return McpServerSetDistributionChannelAction
     */
    public McpServerSetDistributionChannelAction build() {
        Objects.requireNonNull(distributionChannel,
            McpServerSetDistributionChannelAction.class + ": distributionChannel is missing");
        return new McpServerSetDistributionChannelActionImpl(distributionChannel);
    }

    /**
     * builds McpServerSetDistributionChannelAction without checking for non-null required values
     * @return McpServerSetDistributionChannelAction
     */
    public McpServerSetDistributionChannelAction buildUnchecked() {
        return new McpServerSetDistributionChannelActionImpl(distributionChannel);
    }

    /**
     * factory method for an instance of McpServerSetDistributionChannelActionBuilder
     * @return builder
     */
    public static McpServerSetDistributionChannelActionBuilder of() {
        return new McpServerSetDistributionChannelActionBuilder();
    }

    /**
     * create builder for McpServerSetDistributionChannelAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static McpServerSetDistributionChannelActionBuilder of(
            final McpServerSetDistributionChannelAction template) {
        McpServerSetDistributionChannelActionBuilder builder = new McpServerSetDistributionChannelActionBuilder();
        builder.distributionChannel = template.getDistributionChannel();
        return builder;
    }

}
