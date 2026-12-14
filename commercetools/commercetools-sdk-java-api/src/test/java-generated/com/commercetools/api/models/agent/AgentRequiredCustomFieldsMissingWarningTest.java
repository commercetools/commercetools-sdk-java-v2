
package com.commercetools.api.models.agent;

import java.util.Collections;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class AgentRequiredCustomFieldsMissingWarningTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, AgentRequiredCustomFieldsMissingWarningBuilder builder) {
        AgentRequiredCustomFieldsMissingWarning agentRequiredCustomFieldsMissingWarning = builder.buildUnchecked();
        Assertions.assertThat(agentRequiredCustomFieldsMissingWarning)
                .isInstanceOf(AgentRequiredCustomFieldsMissingWarning.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] {
                new Object[] { "message", AgentRequiredCustomFieldsMissingWarning.builder().message("message") },
                new Object[] { "typeName", AgentRequiredCustomFieldsMissingWarning.builder().typeName("typeName") },
                new Object[] { "fields", AgentRequiredCustomFieldsMissingWarning.builder()
                        .fields(Collections.singletonList("fields")) } };
    }

    @Test
    public void message() {
        AgentRequiredCustomFieldsMissingWarning value = AgentRequiredCustomFieldsMissingWarning.of();
        value.setMessage("message");
        Assertions.assertThat(value.getMessage()).isEqualTo("message");
    }

    @Test
    public void typeName() {
        AgentRequiredCustomFieldsMissingWarning value = AgentRequiredCustomFieldsMissingWarning.of();
        value.setTypeName("typeName");
        Assertions.assertThat(value.getTypeName()).isEqualTo("typeName");
    }

    @Test
    public void fields() {
        AgentRequiredCustomFieldsMissingWarning value = AgentRequiredCustomFieldsMissingWarning.of();
        value.setFields(Collections.singletonList("fields"));
        Assertions.assertThat(value.getFields()).isEqualTo(Collections.singletonList("fields"));
    }
}
