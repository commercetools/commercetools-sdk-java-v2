
package com.commercetools.api.models.standalone_price;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class StandalonePriceSetTaxBasisActionTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, StandalonePriceSetTaxBasisActionBuilder builder) {
        StandalonePriceSetTaxBasisAction standalonePriceSetTaxBasisAction = builder.buildUnchecked();
        Assertions.assertThat(standalonePriceSetTaxBasisAction).isInstanceOf(StandalonePriceSetTaxBasisAction.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "taxBasis", StandalonePriceSetTaxBasisAction.builder()
                .taxBasis(com.commercetools.api.models.common.TaxBasis.findEnum("Gross")) } };
    }

    @Test
    public void taxBasis() {
        StandalonePriceSetTaxBasisAction value = StandalonePriceSetTaxBasisAction.of();
        value.setTaxBasis(com.commercetools.api.models.common.TaxBasis.findEnum("Gross"));
        Assertions.assertThat(value.getTaxBasis())
                .isEqualTo(com.commercetools.api.models.common.TaxBasis.findEnum("Gross"));
    }
}
