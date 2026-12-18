
package com.commercetools.api.models.mcp_server;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.commercetools.api.models.channel.ChannelReference;
import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>Sets the Channel used to resolve Prices for shopper sessions of the MCP Server.</p>
 *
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
@io.vrap.rmf.base.client.utils.json.SubType("setDistributionChannel")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = McpServerSetDistributionChannelActionImpl.class)
public interface McpServerSetDistributionChannelAction extends McpServerUpdateAction {

    /**
     * discriminator value for McpServerSetDistributionChannelAction
     */
    String SET_DISTRIBUTION_CHANNEL = "setDistributionChannel";

    /**
     *  <p>New Channel to set. Must belong to the Store, or exist Project-wide with the <code>ProductDistribution</code> role.</p>
     * @return distributionChannel
     */
    @NotNull
    @Valid
    @JsonProperty("distributionChannel")
    public ChannelReference getDistributionChannel();

    /**
     *  <p>New Channel to set. Must belong to the Store, or exist Project-wide with the <code>ProductDistribution</code> role.</p>
     * @param distributionChannel value to be set
     */

    public void setDistributionChannel(final ChannelReference distributionChannel);

    /**
     * factory method
     * @return instance of McpServerSetDistributionChannelAction
     */
    public static McpServerSetDistributionChannelAction of() {
        return new McpServerSetDistributionChannelActionImpl();
    }

    /**
     * factory method to create a shallow copy McpServerSetDistributionChannelAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static McpServerSetDistributionChannelAction of(final McpServerSetDistributionChannelAction template) {
        McpServerSetDistributionChannelActionImpl instance = new McpServerSetDistributionChannelActionImpl();
        instance.setDistributionChannel(template.getDistributionChannel());
        return instance;
    }

    public McpServerSetDistributionChannelAction copyDeep();

    /**
     * factory method to create a deep copy of McpServerSetDistributionChannelAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static McpServerSetDistributionChannelAction deepCopy(
            @Nullable final McpServerSetDistributionChannelAction template) {
        if (template == null) {
            return null;
        }
        McpServerSetDistributionChannelActionImpl instance = new McpServerSetDistributionChannelActionImpl();
        instance.setDistributionChannel(
            com.commercetools.api.models.channel.ChannelReference.deepCopy(template.getDistributionChannel()));
        return instance;
    }

    /**
     * builder factory method for McpServerSetDistributionChannelAction
     * @return builder
     */
    public static McpServerSetDistributionChannelActionBuilder builder() {
        return McpServerSetDistributionChannelActionBuilder.of();
    }

    /**
     * create builder for McpServerSetDistributionChannelAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static McpServerSetDistributionChannelActionBuilder builder(
            final McpServerSetDistributionChannelAction template) {
        return McpServerSetDistributionChannelActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withMcpServerSetDistributionChannelAction(Function<McpServerSetDistributionChannelAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<McpServerSetDistributionChannelAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<McpServerSetDistributionChannelAction>() {
            @Override
            public String toString() {
                return "TypeReference<McpServerSetDistributionChannelAction>";
            }
        };
    }
}
