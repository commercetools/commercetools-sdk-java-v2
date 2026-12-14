
package com.commercetools.api.models.agent;

import java.util.Collections;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class AgentProductsNotAvailableErrorTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, AgentProductsNotAvailableErrorBuilder builder) {
        AgentProductsNotAvailableError agentProductsNotAvailableError = builder.buildUnchecked();
        Assertions.assertThat(agentProductsNotAvailableError).isInstanceOf(AgentProductsNotAvailableError.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "message", AgentProductsNotAvailableError.builder().message("message") },
                new Object[] { "unavailableProducts",
                        AgentProductsNotAvailableError.builder()
                                .unavailableProducts(Collections.singletonList(
                                    new com.commercetools.api.models.agent.AgentUnavailableProductImpl())) } };
    }

    @Test
    public void message() {
        AgentProductsNotAvailableError value = AgentProductsNotAvailableError.of();
        value.setMessage("message");
        Assertions.assertThat(value.getMessage()).isEqualTo("message");
    }

    @Test
    public void unavailableProducts() {
        AgentProductsNotAvailableError value = AgentProductsNotAvailableError.of();
        value.setUnavailableProducts(
            Collections.singletonList(new com.commercetools.api.models.agent.AgentUnavailableProductImpl()));
        Assertions.assertThat(value.getUnavailableProducts())
                .isEqualTo(
                    Collections.singletonList(new com.commercetools.api.models.agent.AgentUnavailableProductImpl()));
    }
}
