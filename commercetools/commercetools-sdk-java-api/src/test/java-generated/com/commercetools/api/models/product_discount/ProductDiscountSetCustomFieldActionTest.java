
package com.commercetools.api.models.product_discount;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class ProductDiscountSetCustomFieldActionTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, ProductDiscountSetCustomFieldActionBuilder builder) {
        ProductDiscountSetCustomFieldAction productDiscountSetCustomFieldAction = builder.buildUnchecked();
        Assertions.assertThat(productDiscountSetCustomFieldAction)
                .isInstanceOf(ProductDiscountSetCustomFieldAction.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "name", ProductDiscountSetCustomFieldAction.builder().name("name") },
                new Object[] { "value", ProductDiscountSetCustomFieldAction.builder().value("value") } };
    }

    @Test
    public void name() {
        ProductDiscountSetCustomFieldAction value = ProductDiscountSetCustomFieldAction.of();
        value.setName("name");
        Assertions.assertThat(value.getName()).isEqualTo("name");
    }

    @Test
    public void value() {
        ProductDiscountSetCustomFieldAction value = ProductDiscountSetCustomFieldAction.of();
        value.setValue("value");
        Assertions.assertThat(value.getValue()).isEqualTo("value");
    }
}
