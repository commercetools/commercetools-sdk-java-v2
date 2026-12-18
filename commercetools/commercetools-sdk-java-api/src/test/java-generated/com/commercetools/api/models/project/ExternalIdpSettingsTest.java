
package com.commercetools.api.models.project;

import java.util.Collections;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class ExternalIdpSettingsTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, ExternalIdpSettingsBuilder builder) {
        ExternalIdpSettings externalIdpSettings = builder.buildUnchecked();
        Assertions.assertThat(externalIdpSettings).isInstanceOf(ExternalIdpSettings.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] {
                new Object[] { "discoveryUrl", ExternalIdpSettings.builder().discoveryUrl("discoveryUrl") },
                new Object[] { "allowedAudiences",
                        ExternalIdpSettings.builder().allowedAudiences(Collections.singletonList("allowedAudiences")) },
                new Object[] { "clientAuthentication", ExternalIdpSettings.builder()
                        .clientAuthentication(new com.commercetools.api.models.project.IdpClientCredentialsImpl()) } };
    }

    @Test
    public void discoveryUrl() {
        ExternalIdpSettings value = ExternalIdpSettings.of();
        value.setDiscoveryUrl("discoveryUrl");
        Assertions.assertThat(value.getDiscoveryUrl()).isEqualTo("discoveryUrl");
    }

    @Test
    public void allowedAudiences() {
        ExternalIdpSettings value = ExternalIdpSettings.of();
        value.setAllowedAudiences(Collections.singletonList("allowedAudiences"));
        Assertions.assertThat(value.getAllowedAudiences()).isEqualTo(Collections.singletonList("allowedAudiences"));
    }

    @Test
    public void clientAuthentication() {
        ExternalIdpSettings value = ExternalIdpSettings.of();
        value.setClientAuthentication(new com.commercetools.api.models.project.IdpClientCredentialsImpl());
        Assertions.assertThat(value.getClientAuthentication())
                .isEqualTo(new com.commercetools.api.models.project.IdpClientCredentialsImpl());
    }
}
