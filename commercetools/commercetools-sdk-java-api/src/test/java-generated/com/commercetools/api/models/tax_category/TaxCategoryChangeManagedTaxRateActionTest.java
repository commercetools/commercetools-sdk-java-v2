
package com.commercetools.api.models.tax_category;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class TaxCategoryChangeManagedTaxRateActionTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, TaxCategoryChangeManagedTaxRateActionBuilder builder) {
        TaxCategoryChangeManagedTaxRateAction taxCategoryChangeManagedTaxRateAction = builder.buildUnchecked();
        Assertions.assertThat(taxCategoryChangeManagedTaxRateAction)
                .isInstanceOf(TaxCategoryChangeManagedTaxRateAction.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "key", TaxCategoryChangeManagedTaxRateAction.builder().key("key") },
                new Object[] { "rate", TaxCategoryChangeManagedTaxRateAction.builder()
                        .rate(new com.commercetools.api.models.tax_category.ManagedTaxRateDraftImpl()) } };
    }

    @Test
    public void key() {
        TaxCategoryChangeManagedTaxRateAction value = TaxCategoryChangeManagedTaxRateAction.of();
        value.setKey("key");
        Assertions.assertThat(value.getKey()).isEqualTo("key");
    }

    @Test
    public void rate() {
        TaxCategoryChangeManagedTaxRateAction value = TaxCategoryChangeManagedTaxRateAction.of();
        value.setRate(new com.commercetools.api.models.tax_category.ManagedTaxRateDraftImpl());
        Assertions.assertThat(value.getRate())
                .isEqualTo(new com.commercetools.api.models.tax_category.ManagedTaxRateDraftImpl());
    }
}
