
package com.commercetools.api.models.product;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class ProductSetTaxClassActionTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, ProductSetTaxClassActionBuilder builder) {
        ProductSetTaxClassAction productSetTaxClassAction = builder.buildUnchecked();
        Assertions.assertThat(productSetTaxClassAction).isInstanceOf(ProductSetTaxClassAction.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "taxClass", ProductSetTaxClassAction.builder().taxClass("taxClass") } };
    }

    @Test
    public void taxClass() {
        ProductSetTaxClassAction value = ProductSetTaxClassAction.of();
        value.setTaxClass("taxClass");
        Assertions.assertThat(value.getTaxClass()).isEqualTo("taxClass");
    }
}
