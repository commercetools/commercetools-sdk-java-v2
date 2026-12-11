
package com.commercetools.api.models.error;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class LanguageNotConfiguredErrorTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, LanguageNotConfiguredErrorBuilder builder) {
        LanguageNotConfiguredError languageNotConfiguredError = builder.buildUnchecked();
        Assertions.assertThat(languageNotConfiguredError).isInstanceOf(LanguageNotConfiguredError.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "message", LanguageNotConfiguredError.builder().message("message") } };
    }

    @Test
    public void message() {
        LanguageNotConfiguredError value = LanguageNotConfiguredError.of();
        value.setMessage("message");
        Assertions.assertThat(value.getMessage()).isEqualTo("message");
    }
}
