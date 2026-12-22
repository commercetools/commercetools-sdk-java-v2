
package com.commercetools.api.models.message;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class StandalonePriceTaxBasisSetMessageTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, StandalonePriceTaxBasisSetMessageBuilder builder) {
        StandalonePriceTaxBasisSetMessage standalonePriceTaxBasisSetMessage = builder.buildUnchecked();
        Assertions.assertThat(standalonePriceTaxBasisSetMessage).isInstanceOf(StandalonePriceTaxBasisSetMessage.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] {
                new Object[] { "taxBasis",
                        StandalonePriceTaxBasisSetMessage.builder()
                                .taxBasis(com.commercetools.api.models.common.TaxBasis.findEnum("Gross")) },
                new Object[] { "oldTaxBasis", StandalonePriceTaxBasisSetMessage.builder()
                        .oldTaxBasis(com.commercetools.api.models.common.TaxBasis.findEnum("Gross")) } };
    }

    @Test
    public void taxBasis() {
        StandalonePriceTaxBasisSetMessage value = StandalonePriceTaxBasisSetMessage.of();
        value.setTaxBasis(com.commercetools.api.models.common.TaxBasis.findEnum("Gross"));
        Assertions.assertThat(value.getTaxBasis())
                .isEqualTo(com.commercetools.api.models.common.TaxBasis.findEnum("Gross"));
    }

    @Test
    public void oldTaxBasis() {
        StandalonePriceTaxBasisSetMessage value = StandalonePriceTaxBasisSetMessage.of();
        value.setOldTaxBasis(com.commercetools.api.models.common.TaxBasis.findEnum("Gross"));
        Assertions.assertThat(value.getOldTaxBasis())
                .isEqualTo(com.commercetools.api.models.common.TaxBasis.findEnum("Gross"));
    }
}
