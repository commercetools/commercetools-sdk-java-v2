
package com.commercetools.api.models.agent;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.commercetools.api.models.warning.WarningObject;
import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>Returned when a required Custom Field was not in the input, so Intake did not set that Type on the created Cart, Shopping List, or Line Item. The Cart or Shopping List is still created.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     AgentRequiredCustomFieldsMissingWarning agentRequiredCustomFieldsMissingWarning = AgentRequiredCustomFieldsMissingWarning.builder()
 *             .message("{message}")
 *             .typeName("{typeName}")
 *             .plusFields(fieldsBuilder -> fieldsBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("RequiredCustomFieldsMissing")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = AgentRequiredCustomFieldsMissingWarningImpl.class)
public interface AgentRequiredCustomFieldsMissingWarning extends WarningObject {

    /**
     * discriminator value for AgentRequiredCustomFieldsMissingWarning
     */
    String REQUIRED_CUSTOM_FIELDS_MISSING = "RequiredCustomFieldsMissing";

    /**
     *
     * @return code
     */
    @NotNull
    @JsonProperty("code")
    public String getCode();

    /**
     *  <p>Plain text description of the required Custom Fields that were not in the input.</p>
     * @return message
     */
    @NotNull
    @JsonProperty("message")
    public String getMessage();

    /**
     *  <p><code>key</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:Type" rel="nofollow">Type</a> that was not set.</p>
     * @return typeName
     */
    @NotNull
    @JsonProperty("typeName")
    public String getTypeName();

    /**
     *  <p>Names of the required Custom Fields that were not in the input.</p>
     * @return fields
     */
    @NotNull
    @JsonProperty("fields")
    public List<String> getFields();

    /**
     *  <p>Plain text description of the required Custom Fields that were not in the input.</p>
     * @param message value to be set
     */

    public void setMessage(final String message);

    /**
     *  <p><code>key</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:Type" rel="nofollow">Type</a> that was not set.</p>
     * @param typeName value to be set
     */

    public void setTypeName(final String typeName);

    /**
     *  <p>Names of the required Custom Fields that were not in the input.</p>
     * @param fields values to be set
     */

    @JsonIgnore
    public void setFields(final String... fields);

    /**
     *  <p>Names of the required Custom Fields that were not in the input.</p>
     * @param fields values to be set
     */

    public void setFields(final List<String> fields);

    /**
     * factory method
     * @return instance of AgentRequiredCustomFieldsMissingWarning
     */
    public static AgentRequiredCustomFieldsMissingWarning of() {
        return new AgentRequiredCustomFieldsMissingWarningImpl();
    }

    /**
     * factory method to create a shallow copy AgentRequiredCustomFieldsMissingWarning
     * @param template instance to be copied
     * @return copy instance
     */
    public static AgentRequiredCustomFieldsMissingWarning of(final AgentRequiredCustomFieldsMissingWarning template) {
        AgentRequiredCustomFieldsMissingWarningImpl instance = new AgentRequiredCustomFieldsMissingWarningImpl();
        instance.setMessage(template.getMessage());
        instance.setTypeName(template.getTypeName());
        instance.setFields(template.getFields());
        return instance;
    }

    public AgentRequiredCustomFieldsMissingWarning copyDeep();

    /**
     * factory method to create a deep copy of AgentRequiredCustomFieldsMissingWarning
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static AgentRequiredCustomFieldsMissingWarning deepCopy(
            @Nullable final AgentRequiredCustomFieldsMissingWarning template) {
        if (template == null) {
            return null;
        }
        AgentRequiredCustomFieldsMissingWarningImpl instance = new AgentRequiredCustomFieldsMissingWarningImpl();
        instance.setMessage(template.getMessage());
        instance.setTypeName(template.getTypeName());
        instance.setFields(Optional.ofNullable(template.getFields()).map(ArrayList::new).orElse(null));
        return instance;
    }

    /**
     * builder factory method for AgentRequiredCustomFieldsMissingWarning
     * @return builder
     */
    public static AgentRequiredCustomFieldsMissingWarningBuilder builder() {
        return AgentRequiredCustomFieldsMissingWarningBuilder.of();
    }

    /**
     * create builder for AgentRequiredCustomFieldsMissingWarning instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static AgentRequiredCustomFieldsMissingWarningBuilder builder(
            final AgentRequiredCustomFieldsMissingWarning template) {
        return AgentRequiredCustomFieldsMissingWarningBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withAgentRequiredCustomFieldsMissingWarning(
            Function<AgentRequiredCustomFieldsMissingWarning, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<AgentRequiredCustomFieldsMissingWarning> typeReference() {
        return new tools.jackson.core.type.TypeReference<AgentRequiredCustomFieldsMissingWarning>() {
            @Override
            public String toString() {
                return "TypeReference<AgentRequiredCustomFieldsMissingWarning>";
            }
        };
    }
}
