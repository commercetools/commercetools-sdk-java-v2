
package com.commercetools.api.models.mcp_server;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class McpServerSetSupplyChannelActionTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, McpServerSetSupplyChannelActionBuilder builder) {
        McpServerSetSupplyChannelAction mcpServerSetSupplyChannelAction = builder.buildUnchecked();
        Assertions.assertThat(mcpServerSetSupplyChannelAction).isInstanceOf(McpServerSetSupplyChannelAction.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "supplyChannel", McpServerSetSupplyChannelAction.builder()
                .supplyChannel(new com.commercetools.api.models.channel.ChannelReferenceImpl()) } };
    }

    @Test
    public void supplyChannel() {
        McpServerSetSupplyChannelAction value = McpServerSetSupplyChannelAction.of();
        value.setSupplyChannel(new com.commercetools.api.models.channel.ChannelReferenceImpl());
        Assertions.assertThat(value.getSupplyChannel())
                .isEqualTo(new com.commercetools.api.models.channel.ChannelReferenceImpl());
    }
}
