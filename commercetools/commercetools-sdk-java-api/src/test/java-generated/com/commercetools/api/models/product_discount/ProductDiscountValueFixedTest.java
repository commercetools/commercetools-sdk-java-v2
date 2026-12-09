
package com.commercetools.api.models.product_discount;

import java.util.Collections;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class ProductDiscountValueFixedTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, ProductDiscountValueFixedBuilder builder) {
        ProductDiscountValueFixed productDiscountValueFixed = builder.buildUnchecked();
        Assertions.assertThat(productDiscountValueFixed).isInstanceOf(ProductDiscountValueFixed.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "money", ProductDiscountValueFixed.builder()
                .money(Collections.singletonList(new com.commercetools.api.models.common.TypedMoneyImpl())) } };
    }

    @Test
    public void money() {
        ProductDiscountValueFixed value = ProductDiscountValueFixed.of();
        value.setMoney(Collections.singletonList(new com.commercetools.api.models.common.TypedMoneyImpl()));
        Assertions.assertThat(value.getMoney())
                .isEqualTo(Collections.singletonList(new com.commercetools.api.models.common.TypedMoneyImpl()));
    }
}
