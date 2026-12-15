
package com.commercetools.api.models.tax_category;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class TaxCategoryAddManagedTaxRateActionTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, TaxCategoryAddManagedTaxRateActionBuilder builder) {
        TaxCategoryAddManagedTaxRateAction taxCategoryAddManagedTaxRateAction = builder.buildUnchecked();
        Assertions.assertThat(taxCategoryAddManagedTaxRateAction)
                .isInstanceOf(TaxCategoryAddManagedTaxRateAction.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "key", TaxCategoryAddManagedTaxRateAction.builder().key("key") },
                new Object[] { "rate", TaxCategoryAddManagedTaxRateAction.builder()
                        .rate(new com.commercetools.api.models.tax_category.ManagedTaxRateDraftImpl()) } };
    }

    @Test
    public void key() {
        TaxCategoryAddManagedTaxRateAction value = TaxCategoryAddManagedTaxRateAction.of();
        value.setKey("key");
        Assertions.assertThat(value.getKey()).isEqualTo("key");
    }

    @Test
    public void rate() {
        TaxCategoryAddManagedTaxRateAction value = TaxCategoryAddManagedTaxRateAction.of();
        value.setRate(new com.commercetools.api.models.tax_category.ManagedTaxRateDraftImpl());
        Assertions.assertThat(value.getRate())
                .isEqualTo(new com.commercetools.api.models.tax_category.ManagedTaxRateDraftImpl());
    }
}
