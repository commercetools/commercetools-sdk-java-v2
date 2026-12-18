
package com.commercetools.api.models.mcp_server;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class McpServerSetRequireStockForChannelActionTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, McpServerSetRequireStockForChannelActionBuilder builder) {
        McpServerSetRequireStockForChannelAction mcpServerSetRequireStockForChannelAction = builder.buildUnchecked();
        Assertions.assertThat(mcpServerSetRequireStockForChannelAction)
                .isInstanceOf(McpServerSetRequireStockForChannelAction.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "requireStockForChannel",
                McpServerSetRequireStockForChannelAction.builder().requireStockForChannel(true) } };
    }

    @Test
    public void requireStockForChannel() {
        McpServerSetRequireStockForChannelAction value = McpServerSetRequireStockForChannelAction.of();
        value.setRequireStockForChannel(true);
        Assertions.assertThat(value.getRequireStockForChannel()).isEqualTo(true);
    }
}
