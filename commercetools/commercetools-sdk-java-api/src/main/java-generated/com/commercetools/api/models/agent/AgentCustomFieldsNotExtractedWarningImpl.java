
package com.commercetools.api.models.agent;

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
 *  <p>Returned when Intake creates a Cart, Quote Request, or Shopping List and one or more configured Custom Fields on the Cart or Shopping List have no value.</p>
 *  <p><code>fields</code> lists those field names. Line Item fields are not included. When Intake did not set the Cart or Shopping List Type because a required field was missing, <code>fields</code> lists the configured fields for that Type.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class AgentCustomFieldsNotExtractedWarningImpl implements AgentCustomFieldsNotExtractedWarning, ModelBase {

    private String code;

    private String message;

    private String typeName;

    private java.util.List<String> fields;

    private com.commercetools.api.models.agent.AgentCustomFieldLabels labels;

    /**
     * create instance with all properties
     */
    @JsonCreator
    AgentCustomFieldsNotExtractedWarningImpl(@JsonProperty("message") final String message,
            @JsonProperty("typeName") final String typeName,
            @JsonProperty("fields") final java.util.List<String> fields,
            @JsonProperty("labels") final com.commercetools.api.models.agent.AgentCustomFieldLabels labels) {
        this.message = message;
        this.typeName = typeName;
        this.fields = fields;
        this.labels = labels;
        this.code = CUSTOM_FIELDS_NOT_EXTRACTED;
    }

    /**
     * create empty instance
     */
    public AgentCustomFieldsNotExtractedWarningImpl() {
        this.code = CUSTOM_FIELDS_NOT_EXTRACTED;
    }

    /**
     *
     */

    public String getCode() {
        return this.code;
    }

    /**
     *  <p>Plain text description of the Custom Fields that have no value.</p>
     */

    public String getMessage() {
        return this.message;
    }

    /**
     *  <p><code>key</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:Type" rel="nofollow">Type</a>.</p>
     */

    public String getTypeName() {
        return this.typeName;
    }

    /**
     *  <p>Names of the configured Custom Fields that have no value.</p>
     */

    public java.util.List<String> getFields() {
        return this.fields;
    }

    /**
     *  <p>Label of a Custom Field, keyed by the field name. Fields without a label are omitted.</p>
     */

    public com.commercetools.api.models.agent.AgentCustomFieldLabels getLabels() {
        return this.labels;
    }

    public void setMessage(final String message) {
        this.message = message;
    }

    public void setTypeName(final String typeName) {
        this.typeName = typeName;
    }

    public void setFields(final String... fields) {
        this.fields = new ArrayList<>(Arrays.asList(fields));
    }

    public void setFields(final java.util.List<String> fields) {
        this.fields = fields;
    }

    public void setLabels(final com.commercetools.api.models.agent.AgentCustomFieldLabels labels) {
        this.labels = labels;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        AgentCustomFieldsNotExtractedWarningImpl that = (AgentCustomFieldsNotExtractedWarningImpl) o;

        return new EqualsBuilder().append(code, that.code)
                .append(message, that.message)
                .append(typeName, that.typeName)
                .append(fields, that.fields)
                .append(labels, that.labels)
                .append(code, that.code)
                .append(message, that.message)
                .append(typeName, that.typeName)
                .append(fields, that.fields)
                .append(labels, that.labels)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(code)
                .append(message)
                .append(typeName)
                .append(fields)
                .append(labels)
                .toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("code", code)
                .append("message", message)
                .append("typeName", typeName)
                .append("fields", fields)
                .append("labels", labels)
                .build();
    }

    @Override
    public AgentCustomFieldsNotExtractedWarning copyDeep() {
        return AgentCustomFieldsNotExtractedWarning.deepCopy(this);
    }
}
