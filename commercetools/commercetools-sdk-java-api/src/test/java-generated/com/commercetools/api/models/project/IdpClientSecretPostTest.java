
package com.commercetools.api.models.project;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class IdpClientSecretPostTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, IdpClientSecretPostBuilder builder) {
        IdpClientSecretPost idpClientSecretPost = builder.buildUnchecked();
        Assertions.assertThat(idpClientSecretPost).isInstanceOf(IdpClientSecretPost.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] {
                new Object[] { "clientSecret", IdpClientSecretPost.builder().clientSecret("clientSecret") } };
    }

    @Test
    public void clientSecret() {
        IdpClientSecretPost value = IdpClientSecretPost.of();
        value.setClientSecret("clientSecret");
        Assertions.assertThat(value.getClientSecret()).isEqualTo("clientSecret");
    }
}
