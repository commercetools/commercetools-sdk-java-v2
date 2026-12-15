
package com.commercetools.api.models.tax_category;

import java.util.Collections;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class TaxClassRatesDraftTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, TaxClassRatesDraftBuilder builder) {
        TaxClassRatesDraft taxClassRatesDraft = builder.buildUnchecked();
        Assertions.assertThat(taxClassRatesDraft).isInstanceOf(TaxClassRatesDraft.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "taxClass", TaxClassRatesDraft.builder().taxClass("taxClass") },
                new Object[] { "rates",
                        TaxClassRatesDraft.builder()
                                .rates(Collections.singletonList(
                                    new com.commercetools.api.models.tax_category.TaxClassRateImpl())) } };
    }

    @Test
    public void taxClass() {
        TaxClassRatesDraft value = TaxClassRatesDraft.of();
        value.setTaxClass("taxClass");
        Assertions.assertThat(value.getTaxClass()).isEqualTo("taxClass");
    }

    @Test
    public void rates() {
        TaxClassRatesDraft value = TaxClassRatesDraft.of();
        value.setRates(Collections.singletonList(new com.commercetools.api.models.tax_category.TaxClassRateImpl()));
        Assertions.assertThat(value.getRates())
                .isEqualTo(Collections.singletonList(new com.commercetools.api.models.tax_category.TaxClassRateImpl()));
    }
}
