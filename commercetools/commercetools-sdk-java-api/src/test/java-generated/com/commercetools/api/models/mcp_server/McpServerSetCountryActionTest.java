
package com.commercetools.api.models.mcp_server;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class McpServerSetCountryActionTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, McpServerSetCountryActionBuilder builder) {
        McpServerSetCountryAction mcpServerSetCountryAction = builder.buildUnchecked();
        Assertions.assertThat(mcpServerSetCountryAction).isInstanceOf(McpServerSetCountryAction.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "country", McpServerSetCountryAction.builder().country("country") } };
    }

    @Test
    public void country() {
        McpServerSetCountryAction value = McpServerSetCountryAction.of();
        value.setCountry("country");
        Assertions.assertThat(value.getCountry()).isEqualTo("country");
    }
}
