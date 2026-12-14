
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
 *  <p>Returned when the Intake configuration omits a required field of the Type, so Intake did not set that Type. The Cart, Quote Request, or Shopping List is still created.</p>
 *  <p>This happens when a required field was added to the Type after the Intake configuration was saved, or when a required field has a type Intake cannot extract.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class AgentCustomFieldsMisconfiguredWarningImpl implements AgentCustomFieldsMisconfiguredWarning, ModelBase {

    private String code;

    private String message;

    private String typeName;

    private java.util.List<String> fields;

    /**
     * create instance with all properties
     */
    @JsonCreator
    AgentCustomFieldsMisconfiguredWarningImpl(@JsonProperty("message") final String message,
            @JsonProperty("typeName") final String typeName,
            @JsonProperty("fields") final java.util.List<String> fields) {
        this.message = message;
        this.typeName = typeName;
        this.fields = fields;
        this.code = CUSTOM_FIELDS_MISCONFIGURED;
    }

    /**
     * create empty instance
     */
    public AgentCustomFieldsMisconfiguredWarningImpl() {
        this.code = CUSTOM_FIELDS_MISCONFIGURED;
    }

    /**
     *
     */

    public String getCode() {
        return this.code;
    }

    /**
     *  <p>Plain text description of the Type that was not set.</p>
     */

    public String getMessage() {
        return this.message;
    }

    /**
     *  <p><code>key</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:Type" rel="nofollow">Type</a> that was not set.</p>
     */

    public String getTypeName() {
        return this.typeName;
    }

    /**
     *  <p>Names of the required fields missing from the Intake configuration, or required fields Intake cannot extract.</p>
     */

    public java.util.List<String> getFields() {
        return this.fields;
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

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        AgentCustomFieldsMisconfiguredWarningImpl that = (AgentCustomFieldsMisconfiguredWarningImpl) o;

        return new EqualsBuilder().append(code, that.code)
                .append(message, that.message)
                .append(typeName, that.typeName)
                .append(fields, that.fields)
                .append(code, that.code)
                .append(message, that.message)
                .append(typeName, that.typeName)
                .append(fields, that.fields)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(code).append(message).append(typeName).append(fields).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("code", code)
                .append("message", message)
                .append("typeName", typeName)
                .append("fields", fields)
                .build();
    }

    @Override
    public AgentCustomFieldsMisconfiguredWarning copyDeep() {
        return AgentCustomFieldsMisconfiguredWarning.deepCopy(this);
    }
}
