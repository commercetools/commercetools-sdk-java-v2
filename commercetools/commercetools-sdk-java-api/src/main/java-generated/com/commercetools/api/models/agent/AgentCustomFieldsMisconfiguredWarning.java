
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
 *  <p>Returned when the Intake configuration omits a required field of the Type, so Intake did not set that Type. The Cart, Quote Request, or Shopping List is still created.</p>
 *  <p>This happens when a required field was added to the Type after the Intake configuration was saved, or when a required field has a type Intake cannot extract.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     AgentCustomFieldsMisconfiguredWarning agentCustomFieldsMisconfiguredWarning = AgentCustomFieldsMisconfiguredWarning.builder()
 *             .message("{message}")
 *             .typeName("{typeName}")
 *             .plusFields(fieldsBuilder -> fieldsBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("CustomFieldsMisconfigured")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = AgentCustomFieldsMisconfiguredWarningImpl.class)
public interface AgentCustomFieldsMisconfiguredWarning extends WarningObject {

    /**
     * discriminator value for AgentCustomFieldsMisconfiguredWarning
     */
    String CUSTOM_FIELDS_MISCONFIGURED = "CustomFieldsMisconfigured";

    /**
     *
     * @return code
     */
    @NotNull
    @JsonProperty("code")
    public String getCode();

    /**
     *  <p>Plain text description of the Type that was not set.</p>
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
     *  <p>Names of the required fields missing from the Intake configuration, or required fields Intake cannot extract.</p>
     * @return fields
     */
    @NotNull
    @JsonProperty("fields")
    public List<String> getFields();

    /**
     *  <p>Plain text description of the Type that was not set.</p>
     * @param message value to be set
     */

    public void setMessage(final String message);

    /**
     *  <p><code>key</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:Type" rel="nofollow">Type</a> that was not set.</p>
     * @param typeName value to be set
     */

    public void setTypeName(final String typeName);

    /**
     *  <p>Names of the required fields missing from the Intake configuration, or required fields Intake cannot extract.</p>
     * @param fields values to be set
     */

    @JsonIgnore
    public void setFields(final String... fields);

    /**
     *  <p>Names of the required fields missing from the Intake configuration, or required fields Intake cannot extract.</p>
     * @param fields values to be set
     */

    public void setFields(final List<String> fields);

    /**
     * factory method
     * @return instance of AgentCustomFieldsMisconfiguredWarning
     */
    public static AgentCustomFieldsMisconfiguredWarning of() {
        return new AgentCustomFieldsMisconfiguredWarningImpl();
    }

    /**
     * factory method to create a shallow copy AgentCustomFieldsMisconfiguredWarning
     * @param template instance to be copied
     * @return copy instance
     */
    public static AgentCustomFieldsMisconfiguredWarning of(final AgentCustomFieldsMisconfiguredWarning template) {
        AgentCustomFieldsMisconfiguredWarningImpl instance = new AgentCustomFieldsMisconfiguredWarningImpl();
        instance.setMessage(template.getMessage());
        instance.setTypeName(template.getTypeName());
        instance.setFields(template.getFields());
        return instance;
    }

    public AgentCustomFieldsMisconfiguredWarning copyDeep();

    /**
     * factory method to create a deep copy of AgentCustomFieldsMisconfiguredWarning
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static AgentCustomFieldsMisconfiguredWarning deepCopy(
            @Nullable final AgentCustomFieldsMisconfiguredWarning template) {
        if (template == null) {
            return null;
        }
        AgentCustomFieldsMisconfiguredWarningImpl instance = new AgentCustomFieldsMisconfiguredWarningImpl();
        instance.setMessage(template.getMessage());
        instance.setTypeName(template.getTypeName());
        instance.setFields(Optional.ofNullable(template.getFields()).map(ArrayList::new).orElse(null));
        return instance;
    }

    /**
     * builder factory method for AgentCustomFieldsMisconfiguredWarning
     * @return builder
     */
    public static AgentCustomFieldsMisconfiguredWarningBuilder builder() {
        return AgentCustomFieldsMisconfiguredWarningBuilder.of();
    }

    /**
     * create builder for AgentCustomFieldsMisconfiguredWarning instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static AgentCustomFieldsMisconfiguredWarningBuilder builder(
            final AgentCustomFieldsMisconfiguredWarning template) {
        return AgentCustomFieldsMisconfiguredWarningBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withAgentCustomFieldsMisconfiguredWarning(Function<AgentCustomFieldsMisconfiguredWarning, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<AgentCustomFieldsMisconfiguredWarning> typeReference() {
        return new tools.jackson.core.type.TypeReference<AgentCustomFieldsMisconfiguredWarning>() {
            @Override
            public String toString() {
                return "TypeReference<AgentCustomFieldsMisconfiguredWarning>";
            }
        };
    }
}
