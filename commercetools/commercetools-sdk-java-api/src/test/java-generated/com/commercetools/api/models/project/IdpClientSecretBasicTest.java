
package com.commercetools.api.models.project;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class IdpClientSecretBasicTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, IdpClientSecretBasicBuilder builder) {
        IdpClientSecretBasic idpClientSecretBasic = builder.buildUnchecked();
        Assertions.assertThat(idpClientSecretBasic).isInstanceOf(IdpClientSecretBasic.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] {
                new Object[] { "clientSecret", IdpClientSecretBasic.builder().clientSecret("clientSecret") } };
    }

    @Test
    public void clientSecret() {
        IdpClientSecretBasic value = IdpClientSecretBasic.of();
        value.setClientSecret("clientSecret");
        Assertions.assertThat(value.getClientSecret()).isEqualTo("clientSecret");
    }
}
