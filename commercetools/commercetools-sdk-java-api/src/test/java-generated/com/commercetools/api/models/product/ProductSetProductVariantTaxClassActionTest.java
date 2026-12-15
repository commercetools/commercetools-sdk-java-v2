
package com.commercetools.api.models.product;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class ProductSetProductVariantTaxClassActionTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, ProductSetProductVariantTaxClassActionBuilder builder) {
        ProductSetProductVariantTaxClassAction productSetProductVariantTaxClassAction = builder.buildUnchecked();
        Assertions.assertThat(productSetProductVariantTaxClassAction)
                .isInstanceOf(ProductSetProductVariantTaxClassAction.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] {
                new Object[] { "variantId", ProductSetProductVariantTaxClassAction.builder().variantId(5L) },
                new Object[] { "sku", ProductSetProductVariantTaxClassAction.builder().sku("sku") },
                new Object[] { "taxClass", ProductSetProductVariantTaxClassAction.builder().taxClass("taxClass") },
                new Object[] { "staged", ProductSetProductVariantTaxClassAction.builder().staged(true) } };
    }

    @Test
    public void variantId() {
        ProductSetProductVariantTaxClassAction value = ProductSetProductVariantTaxClassAction.of();
        value.setVariantId(5L);
        Assertions.assertThat(value.getVariantId()).isEqualTo(5L);
    }

    @Test
    public void sku() {
        ProductSetProductVariantTaxClassAction value = ProductSetProductVariantTaxClassAction.of();
        value.setSku("sku");
        Assertions.assertThat(value.getSku()).isEqualTo("sku");
    }

    @Test
    public void taxClass() {
        ProductSetProductVariantTaxClassAction value = ProductSetProductVariantTaxClassAction.of();
        value.setTaxClass("taxClass");
        Assertions.assertThat(value.getTaxClass()).isEqualTo("taxClass");
    }

    @Test
    public void staged() {
        ProductSetProductVariantTaxClassAction value = ProductSetProductVariantTaxClassAction.of();
        value.setStaged(true);
        Assertions.assertThat(value.getStaged()).isEqualTo(true);
    }
}
