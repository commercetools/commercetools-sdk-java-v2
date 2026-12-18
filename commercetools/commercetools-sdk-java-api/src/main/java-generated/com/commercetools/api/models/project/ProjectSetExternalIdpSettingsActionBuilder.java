
package com.commercetools.api.models.project;

import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * ProjectSetExternalIdpSettingsActionBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     ProjectSetExternalIdpSettingsAction projectSetExternalIdpSettingsAction = ProjectSetExternalIdpSettingsAction.builder()
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class ProjectSetExternalIdpSettingsActionBuilder implements Builder<ProjectSetExternalIdpSettingsAction> {

    @Nullable
    private com.commercetools.api.models.project.ExternalIdpSettings externalIdpSettings;

    /**
     *  <p>Value to set. If omitted, any existing value is removed.</p>
     * @param builder function to build the externalIdpSettings value
     * @return Builder
     */

    public ProjectSetExternalIdpSettingsActionBuilder externalIdpSettings(
            Function<com.commercetools.api.models.project.ExternalIdpSettingsBuilder, com.commercetools.api.models.project.ExternalIdpSettingsBuilder> builder) {
        this.externalIdpSettings = builder.apply(com.commercetools.api.models.project.ExternalIdpSettingsBuilder.of())
                .build();
        return this;
    }

    /**
     *  <p>Value to set. If omitted, any existing value is removed.</p>
     * @param builder function to build the externalIdpSettings value
     * @return Builder
     */

    public ProjectSetExternalIdpSettingsActionBuilder withExternalIdpSettings(
            Function<com.commercetools.api.models.project.ExternalIdpSettingsBuilder, com.commercetools.api.models.project.ExternalIdpSettings> builder) {
        this.externalIdpSettings = builder.apply(com.commercetools.api.models.project.ExternalIdpSettingsBuilder.of());
        return this;
    }

    /**
     *  <p>Value to set. If omitted, any existing value is removed.</p>
     * @param externalIdpSettings value to be set
     * @return Builder
     */

    public ProjectSetExternalIdpSettingsActionBuilder externalIdpSettings(
            @Nullable final com.commercetools.api.models.project.ExternalIdpSettings externalIdpSettings) {
        this.externalIdpSettings = externalIdpSettings;
        return this;
    }

    /**
     *  <p>Value to set. If omitted, any existing value is removed.</p>
     * @return externalIdpSettings
     */

    @Nullable
    public com.commercetools.api.models.project.ExternalIdpSettings getExternalIdpSettings() {
        return this.externalIdpSettings;
    }

    /**
     * builds ProjectSetExternalIdpSettingsAction with checking for non-null required values
     * @return ProjectSetExternalIdpSettingsAction
     */
    public ProjectSetExternalIdpSettingsAction build() {
        return new ProjectSetExternalIdpSettingsActionImpl(externalIdpSettings);
    }

    /**
     * builds ProjectSetExternalIdpSettingsAction without checking for non-null required values
     * @return ProjectSetExternalIdpSettingsAction
     */
    public ProjectSetExternalIdpSettingsAction buildUnchecked() {
        return new ProjectSetExternalIdpSettingsActionImpl(externalIdpSettings);
    }

    /**
     * factory method for an instance of ProjectSetExternalIdpSettingsActionBuilder
     * @return builder
     */
    public static ProjectSetExternalIdpSettingsActionBuilder of() {
        return new ProjectSetExternalIdpSettingsActionBuilder();
    }

    /**
     * create builder for ProjectSetExternalIdpSettingsAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ProjectSetExternalIdpSettingsActionBuilder of(final ProjectSetExternalIdpSettingsAction template) {
        ProjectSetExternalIdpSettingsActionBuilder builder = new ProjectSetExternalIdpSettingsActionBuilder();
        builder.externalIdpSettings = template.getExternalIdpSettings();
        return builder;
    }

}
