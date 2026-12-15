
package com.commercetools.api.models.tax_category;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class TaxCategoryRemoveTaxClassActionTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, TaxCategoryRemoveTaxClassActionBuilder builder) {
        TaxCategoryRemoveTaxClassAction taxCategoryRemoveTaxClassAction = builder.buildUnchecked();
        Assertions.assertThat(taxCategoryRemoveTaxClassAction).isInstanceOf(TaxCategoryRemoveTaxClassAction.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] {
                new Object[] { "taxClass", TaxCategoryRemoveTaxClassAction.builder().taxClass("taxClass") } };
    }

    @Test
    public void taxClass() {
        TaxCategoryRemoveTaxClassAction value = TaxCategoryRemoveTaxClassAction.of();
        value.setTaxClass("taxClass");
        Assertions.assertThat(value.getTaxClass()).isEqualTo("taxClass");
    }
}
