
package com.commercetools.api.models.mcp_server;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class McpServerSetDistributionChannelActionTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, McpServerSetDistributionChannelActionBuilder builder) {
        McpServerSetDistributionChannelAction mcpServerSetDistributionChannelAction = builder.buildUnchecked();
        Assertions.assertThat(mcpServerSetDistributionChannelAction)
                .isInstanceOf(McpServerSetDistributionChannelAction.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "distributionChannel", McpServerSetDistributionChannelAction.builder()
                .distributionChannel(new com.commercetools.api.models.channel.ChannelReferenceImpl()) } };
    }

    @Test
    public void distributionChannel() {
        McpServerSetDistributionChannelAction value = McpServerSetDistributionChannelAction.of();
        value.setDistributionChannel(new com.commercetools.api.models.channel.ChannelReferenceImpl());
        Assertions.assertThat(value.getDistributionChannel())
                .isEqualTo(new com.commercetools.api.models.channel.ChannelReferenceImpl());
    }
}
