
package com.commercetools.api.models.project;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.Valid;
import tools.jackson.databind.annotation.*;

/**
 * ProjectSetExternalIdpSettingsAction
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     ProjectSetExternalIdpSettingsAction projectSetExternalIdpSettingsAction = ProjectSetExternalIdpSettingsAction.builder()
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("setExternalIdpSettings")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = ProjectSetExternalIdpSettingsActionImpl.class)
public interface ProjectSetExternalIdpSettingsAction extends ProjectUpdateAction {

    /**
     * discriminator value for ProjectSetExternalIdpSettingsAction
     */
    String SET_EXTERNAL_IDP_SETTINGS = "setExternalIdpSettings";

    /**
     *  <p>Value to set. If omitted, any existing value is removed.</p>
     * @return externalIdpSettings
     */
    @Valid
    @JsonProperty("externalIdpSettings")
    public ExternalIdpSettings getExternalIdpSettings();

    /**
     *  <p>Value to set. If omitted, any existing value is removed.</p>
     * @param externalIdpSettings value to be set
     */

    public void setExternalIdpSettings(final ExternalIdpSettings externalIdpSettings);

    /**
     * factory method
     * @return instance of ProjectSetExternalIdpSettingsAction
     */
    public static ProjectSetExternalIdpSettingsAction of() {
        return new ProjectSetExternalIdpSettingsActionImpl();
    }

    /**
     * factory method to create a shallow copy ProjectSetExternalIdpSettingsAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static ProjectSetExternalIdpSettingsAction of(final ProjectSetExternalIdpSettingsAction template) {
        ProjectSetExternalIdpSettingsActionImpl instance = new ProjectSetExternalIdpSettingsActionImpl();
        instance.setExternalIdpSettings(template.getExternalIdpSettings());
        return instance;
    }

    public ProjectSetExternalIdpSettingsAction copyDeep();

    /**
     * factory method to create a deep copy of ProjectSetExternalIdpSettingsAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static ProjectSetExternalIdpSettingsAction deepCopy(
            @Nullable final ProjectSetExternalIdpSettingsAction template) {
        if (template == null) {
            return null;
        }
        ProjectSetExternalIdpSettingsActionImpl instance = new ProjectSetExternalIdpSettingsActionImpl();
        instance.setExternalIdpSettings(
            com.commercetools.api.models.project.ExternalIdpSettings.deepCopy(template.getExternalIdpSettings()));
        return instance;
    }

    /**
     * builder factory method for ProjectSetExternalIdpSettingsAction
     * @return builder
     */
    public static ProjectSetExternalIdpSettingsActionBuilder builder() {
        return ProjectSetExternalIdpSettingsActionBuilder.of();
    }

    /**
     * create builder for ProjectSetExternalIdpSettingsAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ProjectSetExternalIdpSettingsActionBuilder builder(
            final ProjectSetExternalIdpSettingsAction template) {
        return ProjectSetExternalIdpSettingsActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withProjectSetExternalIdpSettingsAction(Function<ProjectSetExternalIdpSettingsAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<ProjectSetExternalIdpSettingsAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<ProjectSetExternalIdpSettingsAction>() {
            @Override
            public String toString() {
                return "TypeReference<ProjectSetExternalIdpSettingsAction>";
            }
        };
    }
}
