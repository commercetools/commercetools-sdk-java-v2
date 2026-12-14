
package com.commercetools.api.models.product_discount;

import java.util.Collections;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class ProductDiscountValueFixedDraftTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, ProductDiscountValueFixedDraftBuilder builder) {
        ProductDiscountValueFixedDraft productDiscountValueFixedDraft = builder.buildUnchecked();
        Assertions.assertThat(productDiscountValueFixedDraft).isInstanceOf(ProductDiscountValueFixedDraft.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "money", ProductDiscountValueFixedDraft.builder()
                .money(Collections.singletonList(new com.commercetools.api.models.common.TypedMoneyDraftImpl())) } };
    }

    @Test
    public void money() {
        ProductDiscountValueFixedDraft value = ProductDiscountValueFixedDraft.of();
        value.setMoney(Collections.singletonList(new com.commercetools.api.models.common.TypedMoneyDraftImpl()));
        Assertions.assertThat(value.getMoney())
                .isEqualTo(Collections.singletonList(new com.commercetools.api.models.common.TypedMoneyDraftImpl()));
    }
}
