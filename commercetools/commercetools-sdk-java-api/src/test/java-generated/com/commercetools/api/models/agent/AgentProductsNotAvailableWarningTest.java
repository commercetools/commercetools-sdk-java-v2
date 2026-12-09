
package com.commercetools.api.models.agent;

import java.util.Collections;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class AgentProductsNotAvailableWarningTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, AgentProductsNotAvailableWarningBuilder builder) {
        AgentProductsNotAvailableWarning agentProductsNotAvailableWarning = builder.buildUnchecked();
        Assertions.assertThat(agentProductsNotAvailableWarning).isInstanceOf(AgentProductsNotAvailableWarning.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] {
                new Object[] { "message", AgentProductsNotAvailableWarning.builder().message("message") },
                new Object[] { "unavailableProducts",
                        AgentProductsNotAvailableWarning.builder()
                                .unavailableProducts(Collections.singletonList(
                                    new com.commercetools.api.models.agent.AgentUnavailableProductImpl())) } };
    }

    @Test
    public void message() {
        AgentProductsNotAvailableWarning value = AgentProductsNotAvailableWarning.of();
        value.setMessage("message");
        Assertions.assertThat(value.getMessage()).isEqualTo("message");
    }

    @Test
    public void unavailableProducts() {
        AgentProductsNotAvailableWarning value = AgentProductsNotAvailableWarning.of();
        value.setUnavailableProducts(
            Collections.singletonList(new com.commercetools.api.models.agent.AgentUnavailableProductImpl()));
        Assertions.assertThat(value.getUnavailableProducts())
                .isEqualTo(
                    Collections.singletonList(new com.commercetools.api.models.agent.AgentUnavailableProductImpl()));
    }
}
