
package com.commercetools.api.models.error;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class SearchFeatureNotEnabledErrorTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, SearchFeatureNotEnabledErrorBuilder builder) {
        SearchFeatureNotEnabledError searchFeatureNotEnabledError = builder.buildUnchecked();
        Assertions.assertThat(searchFeatureNotEnabledError).isInstanceOf(SearchFeatureNotEnabledError.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "message", SearchFeatureNotEnabledError.builder().message("message") } };
    }

    @Test
    public void message() {
        SearchFeatureNotEnabledError value = SearchFeatureNotEnabledError.of();
        value.setMessage("message");
        Assertions.assertThat(value.getMessage()).isEqualTo("message");
    }
}
