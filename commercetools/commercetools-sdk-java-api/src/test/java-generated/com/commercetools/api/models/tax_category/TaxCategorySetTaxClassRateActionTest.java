
package com.commercetools.api.models.tax_category;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class TaxCategorySetTaxClassRateActionTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, TaxCategorySetTaxClassRateActionBuilder builder) {
        TaxCategorySetTaxClassRateAction taxCategorySetTaxClassRateAction = builder.buildUnchecked();
        Assertions.assertThat(taxCategorySetTaxClassRateAction).isInstanceOf(TaxCategorySetTaxClassRateAction.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] {
                new Object[] { "taxClass", TaxCategorySetTaxClassRateAction.builder().taxClass("taxClass") },
                new Object[] { "country", TaxCategorySetTaxClassRateAction.builder().country("country") },
                new Object[] { "state", TaxCategorySetTaxClassRateAction.builder().state("state") },
                new Object[] { "managedRate", TaxCategorySetTaxClassRateAction.builder().managedRate("managedRate") } };
    }

    @Test
    public void taxClass() {
        TaxCategorySetTaxClassRateAction value = TaxCategorySetTaxClassRateAction.of();
        value.setTaxClass("taxClass");
        Assertions.assertThat(value.getTaxClass()).isEqualTo("taxClass");
    }

    @Test
    public void country() {
        TaxCategorySetTaxClassRateAction value = TaxCategorySetTaxClassRateAction.of();
        value.setCountry("country");
        Assertions.assertThat(value.getCountry()).isEqualTo("country");
    }

    @Test
    public void state() {
        TaxCategorySetTaxClassRateAction value = TaxCategorySetTaxClassRateAction.of();
        value.setState("state");
        Assertions.assertThat(value.getState()).isEqualTo("state");
    }

    @Test
    public void managedRate() {
        TaxCategorySetTaxClassRateAction value = TaxCategorySetTaxClassRateAction.of();
        value.setManagedRate("managedRate");
        Assertions.assertThat(value.getManagedRate()).isEqualTo("managedRate");
    }
}
