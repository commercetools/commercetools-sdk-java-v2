
package com.commercetools.api.models.tax_category;

import java.util.Collections;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class ManagedTaxRatesDraftTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, ManagedTaxRatesDraftBuilder builder) {
        ManagedTaxRatesDraft managedTaxRatesDraft = builder.buildUnchecked();
        Assertions.assertThat(managedTaxRatesDraft).isInstanceOf(ManagedTaxRatesDraft.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "key", ManagedTaxRatesDraft.builder().key("key") },
                new Object[] { "rates",
                        ManagedTaxRatesDraft.builder()
                                .rates(Collections.singletonList(
                                    new com.commercetools.api.models.tax_category.ManagedTaxRateDraftImpl())) } };
    }

    @Test
    public void key() {
        ManagedTaxRatesDraft value = ManagedTaxRatesDraft.of();
        value.setKey("key");
        Assertions.assertThat(value.getKey()).isEqualTo("key");
    }

    @Test
    public void rates() {
        ManagedTaxRatesDraft value = ManagedTaxRatesDraft.of();
        value.setRates(
            Collections.singletonList(new com.commercetools.api.models.tax_category.ManagedTaxRateDraftImpl()));
        Assertions.assertThat(value.getRates())
                .isEqualTo(
                    Collections.singletonList(new com.commercetools.api.models.tax_category.ManagedTaxRateDraftImpl()));
    }
}
