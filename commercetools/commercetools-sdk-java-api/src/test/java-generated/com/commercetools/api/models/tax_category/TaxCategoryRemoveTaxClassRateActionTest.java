
package com.commercetools.api.models.tax_category;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class TaxCategoryRemoveTaxClassRateActionTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, TaxCategoryRemoveTaxClassRateActionBuilder builder) {
        TaxCategoryRemoveTaxClassRateAction taxCategoryRemoveTaxClassRateAction = builder.buildUnchecked();
        Assertions.assertThat(taxCategoryRemoveTaxClassRateAction)
                .isInstanceOf(TaxCategoryRemoveTaxClassRateAction.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] {
                new Object[] { "taxClass", TaxCategoryRemoveTaxClassRateAction.builder().taxClass("taxClass") },
                new Object[] { "country", TaxCategoryRemoveTaxClassRateAction.builder().country("country") },
                new Object[] { "state", TaxCategoryRemoveTaxClassRateAction.builder().state("state") } };
    }

    @Test
    public void taxClass() {
        TaxCategoryRemoveTaxClassRateAction value = TaxCategoryRemoveTaxClassRateAction.of();
        value.setTaxClass("taxClass");
        Assertions.assertThat(value.getTaxClass()).isEqualTo("taxClass");
    }

    @Test
    public void country() {
        TaxCategoryRemoveTaxClassRateAction value = TaxCategoryRemoveTaxClassRateAction.of();
        value.setCountry("country");
        Assertions.assertThat(value.getCountry()).isEqualTo("country");
    }

    @Test
    public void state() {
        TaxCategoryRemoveTaxClassRateAction value = TaxCategoryRemoveTaxClassRateAction.of();
        value.setState("state");
        Assertions.assertThat(value.getState()).isEqualTo("state");
    }
}
