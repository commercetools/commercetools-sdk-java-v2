
package com.commercetools.api.models.tax_category;

import java.util.Collections;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class TaxClassRatesTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, TaxClassRatesBuilder builder) {
        TaxClassRates taxClassRates = builder.buildUnchecked();
        Assertions.assertThat(taxClassRates).isInstanceOf(TaxClassRates.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "taxClass", TaxClassRates.builder().taxClass("taxClass") },
                new Object[] { "rates",
                        TaxClassRates.builder()
                                .rates(Collections.singletonList(
                                    new com.commercetools.api.models.tax_category.TaxClassRateImpl())) } };
    }

    @Test
    public void taxClass() {
        TaxClassRates value = TaxClassRates.of();
        value.setTaxClass("taxClass");
        Assertions.assertThat(value.getTaxClass()).isEqualTo("taxClass");
    }

    @Test
    public void rates() {
        TaxClassRates value = TaxClassRates.of();
        value.setRates(Collections.singletonList(new com.commercetools.api.models.tax_category.TaxClassRateImpl()));
        Assertions.assertThat(value.getRates())
                .isEqualTo(Collections.singletonList(new com.commercetools.api.models.tax_category.TaxClassRateImpl()));
    }
}
