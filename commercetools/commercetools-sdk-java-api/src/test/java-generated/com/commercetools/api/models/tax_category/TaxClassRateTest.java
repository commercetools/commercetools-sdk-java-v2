
package com.commercetools.api.models.tax_category;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class TaxClassRateTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, TaxClassRateBuilder builder) {
        TaxClassRate taxClassRate = builder.buildUnchecked();
        Assertions.assertThat(taxClassRate).isInstanceOf(TaxClassRate.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "country", TaxClassRate.builder().country("country") },
                new Object[] { "state", TaxClassRate.builder().state("state") },
                new Object[] { "managedRate", TaxClassRate.builder().managedRate("managedRate") } };
    }

    @Test
    public void country() {
        TaxClassRate value = TaxClassRate.of();
        value.setCountry("country");
        Assertions.assertThat(value.getCountry()).isEqualTo("country");
    }

    @Test
    public void state() {
        TaxClassRate value = TaxClassRate.of();
        value.setState("state");
        Assertions.assertThat(value.getState()).isEqualTo("state");
    }

    @Test
    public void managedRate() {
        TaxClassRate value = TaxClassRate.of();
        value.setManagedRate("managedRate");
        Assertions.assertThat(value.getManagedRate()).isEqualTo("managedRate");
    }
}
