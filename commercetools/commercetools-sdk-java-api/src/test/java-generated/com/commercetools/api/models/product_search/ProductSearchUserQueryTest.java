
package com.commercetools.api.models.product_search;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class ProductSearchUserQueryTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, ProductSearchUserQueryBuilder builder) {
        ProductSearchUserQuery productSearchUserQuery = builder.buildUnchecked();
        Assertions.assertThat(productSearchUserQuery).isInstanceOf(ProductSearchUserQuery.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "value", ProductSearchUserQuery.builder().value("value") },
                new Object[] { "language", ProductSearchUserQuery.builder().language("language") },
                new Object[] { "mode",
                        ProductSearchUserQuery.builder()
                                .mode(com.commercetools.api.models.product_search.ProductSearchUserQueryMode
                                        .findEnum("lexical")) } };
    }

    @Test
    public void value() {
        ProductSearchUserQuery value = ProductSearchUserQuery.of();
        value.setValue("value");
        Assertions.assertThat(value.getValue()).isEqualTo("value");
    }

    @Test
    public void language() {
        ProductSearchUserQuery value = ProductSearchUserQuery.of();
        value.setLanguage("language");
        Assertions.assertThat(value.getLanguage()).isEqualTo("language");
    }

    @Test
    public void mode() {
        ProductSearchUserQuery value = ProductSearchUserQuery.of();
        value.setMode(com.commercetools.api.models.product_search.ProductSearchUserQueryMode.findEnum("lexical"));
        Assertions.assertThat(value.getMode())
                .isEqualTo(com.commercetools.api.models.product_search.ProductSearchUserQueryMode.findEnum("lexical"));
    }
}
