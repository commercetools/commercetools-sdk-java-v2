
package com.commercetools.api.models.tax_category;

import java.util.Collections;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class TaxCategoryAddTaxClassActionTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, TaxCategoryAddTaxClassActionBuilder builder) {
        TaxCategoryAddTaxClassAction taxCategoryAddTaxClassAction = builder.buildUnchecked();
        Assertions.assertThat(taxCategoryAddTaxClassAction).isInstanceOf(TaxCategoryAddTaxClassAction.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] {
                new Object[] { "taxClass", TaxCategoryAddTaxClassAction.builder().taxClass("taxClass") },
                new Object[] { "rates",
                        TaxCategoryAddTaxClassAction.builder()
                                .rates(Collections.singletonList(
                                    new com.commercetools.api.models.tax_category.TaxClassRateImpl())) } };
    }

    @Test
    public void taxClass() {
        TaxCategoryAddTaxClassAction value = TaxCategoryAddTaxClassAction.of();
        value.setTaxClass("taxClass");
        Assertions.assertThat(value.getTaxClass()).isEqualTo("taxClass");
    }

    @Test
    public void rates() {
        TaxCategoryAddTaxClassAction value = TaxCategoryAddTaxClassAction.of();
        value.setRates(Collections.singletonList(new com.commercetools.api.models.tax_category.TaxClassRateImpl()));
        Assertions.assertThat(value.getRates())
                .isEqualTo(Collections.singletonList(new com.commercetools.api.models.tax_category.TaxClassRateImpl()));
    }
}
