
package com.commercetools.api.models.message;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class StandalonePriceTaxBasisSetMessagePayloadTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, StandalonePriceTaxBasisSetMessagePayloadBuilder builder) {
        StandalonePriceTaxBasisSetMessagePayload standalonePriceTaxBasisSetMessagePayload = builder.buildUnchecked();
        Assertions.assertThat(standalonePriceTaxBasisSetMessagePayload)
                .isInstanceOf(StandalonePriceTaxBasisSetMessagePayload.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] {
                new Object[] { "taxBasis",
                        StandalonePriceTaxBasisSetMessagePayload.builder()
                                .taxBasis(com.commercetools.api.models.common.TaxBasis.findEnum("Gross")) },
                new Object[] { "oldTaxBasis", StandalonePriceTaxBasisSetMessagePayload.builder()
                        .oldTaxBasis(com.commercetools.api.models.common.TaxBasis.findEnum("Gross")) } };
    }

    @Test
    public void taxBasis() {
        StandalonePriceTaxBasisSetMessagePayload value = StandalonePriceTaxBasisSetMessagePayload.of();
        value.setTaxBasis(com.commercetools.api.models.common.TaxBasis.findEnum("Gross"));
        Assertions.assertThat(value.getTaxBasis())
                .isEqualTo(com.commercetools.api.models.common.TaxBasis.findEnum("Gross"));
    }

    @Test
    public void oldTaxBasis() {
        StandalonePriceTaxBasisSetMessagePayload value = StandalonePriceTaxBasisSetMessagePayload.of();
        value.setOldTaxBasis(com.commercetools.api.models.common.TaxBasis.findEnum("Gross"));
        Assertions.assertThat(value.getOldTaxBasis())
                .isEqualTo(com.commercetools.api.models.common.TaxBasis.findEnum("Gross"));
    }
}
