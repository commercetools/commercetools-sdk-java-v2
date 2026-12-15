
package com.commercetools.api.models.agent;

import java.util.Collections;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class AgentCustomFieldsNotExtractedWarningTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, AgentCustomFieldsNotExtractedWarningBuilder builder) {
        AgentCustomFieldsNotExtractedWarning agentCustomFieldsNotExtractedWarning = builder.buildUnchecked();
        Assertions.assertThat(agentCustomFieldsNotExtractedWarning)
                .isInstanceOf(AgentCustomFieldsNotExtractedWarning.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] {
                new Object[] { "message", AgentCustomFieldsNotExtractedWarning.builder().message("message") },
                new Object[] { "typeName", AgentCustomFieldsNotExtractedWarning.builder().typeName("typeName") },
                new Object[] { "fields",
                        AgentCustomFieldsNotExtractedWarning.builder().fields(Collections.singletonList("fields")) },
                new Object[] { "labels", AgentCustomFieldsNotExtractedWarning.builder()
                        .labels(new com.commercetools.api.models.agent.AgentCustomFieldLabelsImpl()) } };
    }

    @Test
    public void message() {
        AgentCustomFieldsNotExtractedWarning value = AgentCustomFieldsNotExtractedWarning.of();
        value.setMessage("message");
        Assertions.assertThat(value.getMessage()).isEqualTo("message");
    }

    @Test
    public void typeName() {
        AgentCustomFieldsNotExtractedWarning value = AgentCustomFieldsNotExtractedWarning.of();
        value.setTypeName("typeName");
        Assertions.assertThat(value.getTypeName()).isEqualTo("typeName");
    }

    @Test
    public void fields() {
        AgentCustomFieldsNotExtractedWarning value = AgentCustomFieldsNotExtractedWarning.of();
        value.setFields(Collections.singletonList("fields"));
        Assertions.assertThat(value.getFields()).isEqualTo(Collections.singletonList("fields"));
    }

    @Test
    public void labels() {
        AgentCustomFieldsNotExtractedWarning value = AgentCustomFieldsNotExtractedWarning.of();
        value.setLabels(new com.commercetools.api.models.agent.AgentCustomFieldLabelsImpl());
        Assertions.assertThat(value.getLabels())
                .isEqualTo(new com.commercetools.api.models.agent.AgentCustomFieldLabelsImpl());
    }
}
