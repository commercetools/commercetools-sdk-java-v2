
package com.commercetools.api.models.tax_category;

import java.util.Collections;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class ManagedTaxRatesTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, ManagedTaxRatesBuilder builder) {
        ManagedTaxRates managedTaxRates = builder.buildUnchecked();
        Assertions.assertThat(managedTaxRates).isInstanceOf(ManagedTaxRates.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "key", ManagedTaxRates.builder().key("key") },
                new Object[] { "rates", ManagedTaxRates.builder()
                        .rates(
                            Collections.singletonList(new com.commercetools.api.models.tax_category.TaxRateImpl())) } };
    }

    @Test
    public void key() {
        ManagedTaxRates value = ManagedTaxRates.of();
        value.setKey("key");
        Assertions.assertThat(value.getKey()).isEqualTo("key");
    }

    @Test
    public void rates() {
        ManagedTaxRates value = ManagedTaxRates.of();
        value.setRates(Collections.singletonList(new com.commercetools.api.models.tax_category.TaxRateImpl()));
        Assertions.assertThat(value.getRates())
                .isEqualTo(Collections.singletonList(new com.commercetools.api.models.tax_category.TaxRateImpl()));
    }
}
