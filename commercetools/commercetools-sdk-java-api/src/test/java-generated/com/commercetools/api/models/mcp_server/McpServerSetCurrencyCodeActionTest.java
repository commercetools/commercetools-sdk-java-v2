
package com.commercetools.api.models.mcp_server;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class McpServerSetCurrencyCodeActionTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, McpServerSetCurrencyCodeActionBuilder builder) {
        McpServerSetCurrencyCodeAction mcpServerSetCurrencyCodeAction = builder.buildUnchecked();
        Assertions.assertThat(mcpServerSetCurrencyCodeAction).isInstanceOf(McpServerSetCurrencyCodeAction.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "currencyCode",
                McpServerSetCurrencyCodeAction.builder().currencyCode("currencyCode") } };
    }

    @Test
    public void currencyCode() {
        McpServerSetCurrencyCodeAction value = McpServerSetCurrencyCodeAction.of();
        value.setCurrencyCode("currencyCode");
        Assertions.assertThat(value.getCurrencyCode()).isEqualTo("currencyCode");
    }
}
