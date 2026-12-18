
package com.commercetools.api.models.mcp_server;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class McpServerSetInventoryModeActionTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, McpServerSetInventoryModeActionBuilder builder) {
        McpServerSetInventoryModeAction mcpServerSetInventoryModeAction = builder.buildUnchecked();
        Assertions.assertThat(mcpServerSetInventoryModeAction).isInstanceOf(McpServerSetInventoryModeAction.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "inventoryMode", McpServerSetInventoryModeAction.builder()
                .inventoryMode(com.commercetools.api.models.cart.InventoryMode.findEnum("None")) } };
    }

    @Test
    public void inventoryMode() {
        McpServerSetInventoryModeAction value = McpServerSetInventoryModeAction.of();
        value.setInventoryMode(com.commercetools.api.models.cart.InventoryMode.findEnum("None"));
        Assertions.assertThat(value.getInventoryMode())
                .isEqualTo(com.commercetools.api.models.cart.InventoryMode.findEnum("None"));
    }
}
