
package com.commercetools.checkout.models.responses;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class CartInvalidStateErrorTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, CartInvalidStateErrorBuilder builder) {
        CartInvalidStateError cartInvalidStateError = builder.buildUnchecked();
        Assertions.assertThat(cartInvalidStateError).isInstanceOf(CartInvalidStateError.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "severity", CartInvalidStateError.builder().severity("severity") },
                new Object[] { "message", CartInvalidStateError.builder().message("message") },
                new Object[] { "correlationId", CartInvalidStateError.builder().correlationId("correlationId") },
                new Object[] { "payload", CartInvalidStateError.builder().payload("payload") } };
    }

    @Test
    public void severity() {
        CartInvalidStateError value = CartInvalidStateError.of();
        value.setSeverity("severity");
        Assertions.assertThat(value.getSeverity()).isEqualTo("severity");
    }

    @Test
    public void message() {
        CartInvalidStateError value = CartInvalidStateError.of();
        value.setMessage("message");
        Assertions.assertThat(value.getMessage()).isEqualTo("message");
    }

    @Test
    public void correlationId() {
        CartInvalidStateError value = CartInvalidStateError.of();
        value.setCorrelationId("correlationId");
        Assertions.assertThat(value.getCorrelationId()).isEqualTo("correlationId");
    }

    @Test
    public void payload() {
        CartInvalidStateError value = CartInvalidStateError.of();
        value.setPayload("payload");
        Assertions.assertThat(value.getPayload()).isEqualTo("payload");
    }
}
