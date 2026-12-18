
package com.commercetools.api.models.mcp_server;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class McpServerSetLocaleActionTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, McpServerSetLocaleActionBuilder builder) {
        McpServerSetLocaleAction mcpServerSetLocaleAction = builder.buildUnchecked();
        Assertions.assertThat(mcpServerSetLocaleAction).isInstanceOf(McpServerSetLocaleAction.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "locale", McpServerSetLocaleAction.builder().locale("locale") } };
    }

    @Test
    public void locale() {
        McpServerSetLocaleAction value = McpServerSetLocaleAction.of();
        value.setLocale("locale");
        Assertions.assertThat(value.getLocale()).isEqualTo("locale");
    }
}
