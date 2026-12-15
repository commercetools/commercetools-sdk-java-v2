
package com.commercetools.api.models.cart_discount;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class CartDiscountSetParticipateInBestDealSelectionActionTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, CartDiscountSetParticipateInBestDealSelectionActionBuilder builder) {
        CartDiscountSetParticipateInBestDealSelectionAction cartDiscountSetParticipateInBestDealSelectionAction = builder
                .buildUnchecked();
        Assertions.assertThat(cartDiscountSetParticipateInBestDealSelectionAction)
                .isInstanceOf(CartDiscountSetParticipateInBestDealSelectionAction.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "participateInBestDealSelection",
                CartDiscountSetParticipateInBestDealSelectionAction.builder().participateInBestDealSelection(true) } };
    }

    @Test
    public void participateInBestDealSelection() {
        CartDiscountSetParticipateInBestDealSelectionAction value = CartDiscountSetParticipateInBestDealSelectionAction
                .of();
        value.setParticipateInBestDealSelection(true);
        Assertions.assertThat(value.getParticipateInBestDealSelection()).isEqualTo(true);
    }
}
