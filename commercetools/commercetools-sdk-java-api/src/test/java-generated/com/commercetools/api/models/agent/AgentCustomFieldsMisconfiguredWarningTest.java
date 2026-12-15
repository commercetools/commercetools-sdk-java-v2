
package com.commercetools.api.models.agent;

import java.util.Collections;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class AgentCustomFieldsMisconfiguredWarningTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, AgentCustomFieldsMisconfiguredWarningBuilder builder) {
        AgentCustomFieldsMisconfiguredWarning agentCustomFieldsMisconfiguredWarning = builder.buildUnchecked();
        Assertions.assertThat(agentCustomFieldsMisconfiguredWarning)
                .isInstanceOf(AgentCustomFieldsMisconfiguredWarning.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] {
                new Object[] { "message", AgentCustomFieldsMisconfiguredWarning.builder().message("message") },
                new Object[] { "typeName", AgentCustomFieldsMisconfiguredWarning.builder().typeName("typeName") },
                new Object[] { "fields",
                        AgentCustomFieldsMisconfiguredWarning.builder().fields(Collections.singletonList("fields")) } };
    }

    @Test
    public void message() {
        AgentCustomFieldsMisconfiguredWarning value = AgentCustomFieldsMisconfiguredWarning.of();
        value.setMessage("message");
        Assertions.assertThat(value.getMessage()).isEqualTo("message");
    }

    @Test
    public void typeName() {
        AgentCustomFieldsMisconfiguredWarning value = AgentCustomFieldsMisconfiguredWarning.of();
        value.setTypeName("typeName");
        Assertions.assertThat(value.getTypeName()).isEqualTo("typeName");
    }

    @Test
    public void fields() {
        AgentCustomFieldsMisconfiguredWarning value = AgentCustomFieldsMisconfiguredWarning.of();
        value.setFields(Collections.singletonList("fields"));
        Assertions.assertThat(value.getFields()).isEqualTo(Collections.singletonList("fields"));
    }
}
