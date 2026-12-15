
package com.commercetools.api.models.variant;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class VariantSetTaxClassActionTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, VariantSetTaxClassActionBuilder builder) {
        VariantSetTaxClassAction variantSetTaxClassAction = builder.buildUnchecked();
        Assertions.assertThat(variantSetTaxClassAction).isInstanceOf(VariantSetTaxClassAction.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "taxClass", VariantSetTaxClassAction.builder().taxClass("taxClass") },
                new Object[] { "staged", VariantSetTaxClassAction.builder().staged(true) } };
    }

    @Test
    public void taxClass() {
        VariantSetTaxClassAction value = VariantSetTaxClassAction.of();
        value.setTaxClass("taxClass");
        Assertions.assertThat(value.getTaxClass()).isEqualTo("taxClass");
    }

    @Test
    public void staged() {
        VariantSetTaxClassAction value = VariantSetTaxClassAction.of();
        value.setStaged(true);
        Assertions.assertThat(value.getStaged()).isEqualTo(true);
    }
}
