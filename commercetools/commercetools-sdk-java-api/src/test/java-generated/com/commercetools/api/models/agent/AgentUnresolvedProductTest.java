
package com.commercetools.api.models.agent;

import java.util.Collections;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class AgentUnresolvedProductTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, AgentUnresolvedProductBuilder builder) {
        AgentUnresolvedProduct agentUnresolvedProduct = builder.buildUnchecked();
        Assertions.assertThat(agentUnresolvedProduct).isInstanceOf(AgentUnresolvedProduct.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "product", AgentUnresolvedProduct.builder().product("product") },
                new Object[] { "identifiers",
                        AgentUnresolvedProduct.builder().identifiers(Collections.singletonList("identifiers")) },
                new Object[] { "reason",
                        AgentUnresolvedProduct.builder()
                                .reason(com.commercetools.api.models.agent.AgentUnresolvedProductReason
                                        .findEnum("Deactivated")) } };
    }

    @Test
    public void product() {
        AgentUnresolvedProduct value = AgentUnresolvedProduct.of();
        value.setProduct("product");
        Assertions.assertThat(value.getProduct()).isEqualTo("product");
    }

    @Test
    public void identifiers() {
        AgentUnresolvedProduct value = AgentUnresolvedProduct.of();
        value.setIdentifiers(Collections.singletonList("identifiers"));
        Assertions.assertThat(value.getIdentifiers()).isEqualTo(Collections.singletonList("identifiers"));
    }

    @Test
    public void reason() {
        AgentUnresolvedProduct value = AgentUnresolvedProduct.of();
        value.setReason(com.commercetools.api.models.agent.AgentUnresolvedProductReason.findEnum("Deactivated"));
        Assertions.assertThat(value.getReason())
                .isEqualTo(com.commercetools.api.models.agent.AgentUnresolvedProductReason.findEnum("Deactivated"));
    }
}
