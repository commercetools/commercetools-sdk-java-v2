
package com.commercetools.api.models.agent;

import java.util.Collections;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class AgentProductsNotFoundWarningTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, AgentProductsNotFoundWarningBuilder builder) {
        AgentProductsNotFoundWarning agentProductsNotFoundWarning = builder.buildUnchecked();
        Assertions.assertThat(agentProductsNotFoundWarning).isInstanceOf(AgentProductsNotFoundWarning.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "message", AgentProductsNotFoundWarning.builder().message("message") },
                new Object[] { "unresolvedProducts",
                        AgentProductsNotFoundWarning.builder()
                                .unresolvedProducts(Collections.singletonList(
                                    new com.commercetools.api.models.agent.AgentUnresolvedProductImpl())) } };
    }

    @Test
    public void message() {
        AgentProductsNotFoundWarning value = AgentProductsNotFoundWarning.of();
        value.setMessage("message");
        Assertions.assertThat(value.getMessage()).isEqualTo("message");
    }

    @Test
    public void unresolvedProducts() {
        AgentProductsNotFoundWarning value = AgentProductsNotFoundWarning.of();
        value.setUnresolvedProducts(
            Collections.singletonList(new com.commercetools.api.models.agent.AgentUnresolvedProductImpl()));
        Assertions.assertThat(value.getUnresolvedProducts())
                .isEqualTo(
                    Collections.singletonList(new com.commercetools.api.models.agent.AgentUnresolvedProductImpl()));
    }
}
