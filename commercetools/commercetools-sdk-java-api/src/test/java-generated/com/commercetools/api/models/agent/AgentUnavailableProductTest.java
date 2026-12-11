
package com.commercetools.api.models.agent;

import java.util.Collections;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class AgentUnavailableProductTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, AgentUnavailableProductBuilder builder) {
        AgentUnavailableProduct agentUnavailableProduct = builder.buildUnchecked();
        Assertions.assertThat(agentUnavailableProduct).isInstanceOf(AgentUnavailableProduct.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "sku", AgentUnavailableProduct.builder().sku("sku") }, new Object[] {
                "products", AgentUnavailableProduct.builder().products(Collections.singletonList("products")) } };
    }

    @Test
    public void sku() {
        AgentUnavailableProduct value = AgentUnavailableProduct.of();
        value.setSku("sku");
        Assertions.assertThat(value.getSku()).isEqualTo("sku");
    }

    @Test
    public void products() {
        AgentUnavailableProduct value = AgentUnavailableProduct.of();
        value.setProducts(Collections.singletonList("products"));
        Assertions.assertThat(value.getProducts()).isEqualTo(Collections.singletonList("products"));
    }
}
