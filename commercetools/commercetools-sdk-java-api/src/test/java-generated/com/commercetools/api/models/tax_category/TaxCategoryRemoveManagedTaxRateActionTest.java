
package com.commercetools.api.models.tax_category;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class TaxCategoryRemoveManagedTaxRateActionTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, TaxCategoryRemoveManagedTaxRateActionBuilder builder) {
        TaxCategoryRemoveManagedTaxRateAction taxCategoryRemoveManagedTaxRateAction = builder.buildUnchecked();
        Assertions.assertThat(taxCategoryRemoveManagedTaxRateAction)
                .isInstanceOf(TaxCategoryRemoveManagedTaxRateAction.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "key", TaxCategoryRemoveManagedTaxRateAction.builder().key("key") },
                new Object[] { "country", TaxCategoryRemoveManagedTaxRateAction.builder().country("country") },
                new Object[] { "state", TaxCategoryRemoveManagedTaxRateAction.builder().state("state") } };
    }

    @Test
    public void key() {
        TaxCategoryRemoveManagedTaxRateAction value = TaxCategoryRemoveManagedTaxRateAction.of();
        value.setKey("key");
        Assertions.assertThat(value.getKey()).isEqualTo("key");
    }

    @Test
    public void country() {
        TaxCategoryRemoveManagedTaxRateAction value = TaxCategoryRemoveManagedTaxRateAction.of();
        value.setCountry("country");
        Assertions.assertThat(value.getCountry()).isEqualTo("country");
    }

    @Test
    public void state() {
        TaxCategoryRemoveManagedTaxRateAction value = TaxCategoryRemoveManagedTaxRateAction.of();
        value.setState("state");
        Assertions.assertThat(value.getState()).isEqualTo("state");
    }
}
