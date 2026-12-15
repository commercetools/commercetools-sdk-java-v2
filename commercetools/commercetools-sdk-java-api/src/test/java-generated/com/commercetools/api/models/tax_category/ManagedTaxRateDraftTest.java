
package com.commercetools.api.models.tax_category;

import java.util.Collections;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class ManagedTaxRateDraftTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, ManagedTaxRateDraftBuilder builder) {
        ManagedTaxRateDraft managedTaxRateDraft = builder.buildUnchecked();
        Assertions.assertThat(managedTaxRateDraft).isInstanceOf(ManagedTaxRateDraft.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "name", ManagedTaxRateDraft.builder().name("name") },
                new Object[] { "amount", ManagedTaxRateDraft.builder().amount(0.43789625) },
                new Object[] { "country", ManagedTaxRateDraft.builder().country("country") },
                new Object[] { "state", ManagedTaxRateDraft.builder().state("state") },
                new Object[] { "subRates",
                        ManagedTaxRateDraft.builder()
                                .subRates(Collections
                                        .singletonList(new com.commercetools.api.models.tax_category.SubRateImpl())) },
                new Object[] { "taxRoundingTarget",
                        ManagedTaxRateDraft.builder()
                                .taxRoundingTarget(
                                    com.commercetools.api.models.tax_category.TaxRoundingTarget.findEnum("Net")) } };
    }

    @Test
    public void name() {
        ManagedTaxRateDraft value = ManagedTaxRateDraft.of();
        value.setName("name");
        Assertions.assertThat(value.getName()).isEqualTo("name");
    }

    @Test
    public void amount() {
        ManagedTaxRateDraft value = ManagedTaxRateDraft.of();
        value.setAmount(0.43789625);
        Assertions.assertThat(value.getAmount()).isEqualTo(0.43789625);
    }

    @Test
    public void country() {
        ManagedTaxRateDraft value = ManagedTaxRateDraft.of();
        value.setCountry("country");
        Assertions.assertThat(value.getCountry()).isEqualTo("country");
    }

    @Test
    public void state() {
        ManagedTaxRateDraft value = ManagedTaxRateDraft.of();
        value.setState("state");
        Assertions.assertThat(value.getState()).isEqualTo("state");
    }

    @Test
    public void subRates() {
        ManagedTaxRateDraft value = ManagedTaxRateDraft.of();
        value.setSubRates(Collections.singletonList(new com.commercetools.api.models.tax_category.SubRateImpl()));
        Assertions.assertThat(value.getSubRates())
                .isEqualTo(Collections.singletonList(new com.commercetools.api.models.tax_category.SubRateImpl()));
    }

    @Test
    public void taxRoundingTarget() {
        ManagedTaxRateDraft value = ManagedTaxRateDraft.of();
        value.setTaxRoundingTarget(com.commercetools.api.models.tax_category.TaxRoundingTarget.findEnum("Net"));
        Assertions.assertThat(value.getTaxRoundingTarget())
                .isEqualTo(com.commercetools.api.models.tax_category.TaxRoundingTarget.findEnum("Net"));
    }
}
