
package com.commercetools.api.models.project;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class ProjectSetExternalIdpSettingsActionTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, ProjectSetExternalIdpSettingsActionBuilder builder) {
        ProjectSetExternalIdpSettingsAction projectSetExternalIdpSettingsAction = builder.buildUnchecked();
        Assertions.assertThat(projectSetExternalIdpSettingsAction)
                .isInstanceOf(ProjectSetExternalIdpSettingsAction.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] { new Object[] { "externalIdpSettings", ProjectSetExternalIdpSettingsAction.builder()
                .externalIdpSettings(new com.commercetools.api.models.project.ExternalIdpSettingsImpl()) } };
    }

    @Test
    public void externalIdpSettings() {
        ProjectSetExternalIdpSettingsAction value = ProjectSetExternalIdpSettingsAction.of();
        value.setExternalIdpSettings(new com.commercetools.api.models.project.ExternalIdpSettingsImpl());
        Assertions.assertThat(value.getExternalIdpSettings())
                .isEqualTo(new com.commercetools.api.models.project.ExternalIdpSettingsImpl());
    }
}
