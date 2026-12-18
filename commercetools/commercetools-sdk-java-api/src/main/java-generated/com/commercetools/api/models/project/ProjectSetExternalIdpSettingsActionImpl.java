
package com.commercetools.api.models.project;

import java.time.*;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.vrap.rmf.base.client.ModelBase;
import io.vrap.rmf.base.client.utils.Generated;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import tools.jackson.databind.annotation.*;

/**
 * ProjectSetExternalIdpSettingsAction
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class ProjectSetExternalIdpSettingsActionImpl implements ProjectSetExternalIdpSettingsAction, ModelBase {

    private String action;

    private com.commercetools.api.models.project.ExternalIdpSettings externalIdpSettings;

    /**
     * create instance with all properties
     */
    @JsonCreator
    ProjectSetExternalIdpSettingsActionImpl(
            @JsonProperty("externalIdpSettings") final com.commercetools.api.models.project.ExternalIdpSettings externalIdpSettings) {
        this.externalIdpSettings = externalIdpSettings;
        this.action = SET_EXTERNAL_IDP_SETTINGS;
    }

    /**
     * create empty instance
     */
    public ProjectSetExternalIdpSettingsActionImpl() {
        this.action = SET_EXTERNAL_IDP_SETTINGS;
    }

    /**
     *
     */

    public String getAction() {
        return this.action;
    }

    /**
     *  <p>Value to set. If omitted, any existing value is removed.</p>
     */

    public com.commercetools.api.models.project.ExternalIdpSettings getExternalIdpSettings() {
        return this.externalIdpSettings;
    }

    public void setExternalIdpSettings(
            final com.commercetools.api.models.project.ExternalIdpSettings externalIdpSettings) {
        this.externalIdpSettings = externalIdpSettings;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        ProjectSetExternalIdpSettingsActionImpl that = (ProjectSetExternalIdpSettingsActionImpl) o;

        return new EqualsBuilder().append(action, that.action)
                .append(externalIdpSettings, that.externalIdpSettings)
                .append(action, that.action)
                .append(externalIdpSettings, that.externalIdpSettings)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(action).append(externalIdpSettings).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("action", action)
                .append("externalIdpSettings", externalIdpSettings)
                .build();
    }

    @Override
    public ProjectSetExternalIdpSettingsAction copyDeep() {
        return ProjectSetExternalIdpSettingsAction.deepCopy(this);
    }
}
