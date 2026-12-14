
package com.commercetools.api.models.agent;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.commercetools.api.models.warning.WarningObject;
import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>Returned when Intake creates a Cart, Quote Request, or Shopping List and one or more configured Custom Fields on the Cart or Shopping List have no value.</p>
 *  <p><code>fields</code> lists those field names. Line Item fields are not included. When Intake did not set the Cart or Shopping List Type because a required field was missing, <code>fields</code> lists the configured fields for that Type.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     AgentCustomFieldsNotExtractedWarning agentCustomFieldsNotExtractedWarning = AgentCustomFieldsNotExtractedWarning.builder()
 *             .message("{message}")
 *             .typeName("{typeName}")
 *             .plusFields(fieldsBuilder -> fieldsBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("CustomFieldsNotExtracted")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = AgentCustomFieldsNotExtractedWarningImpl.class)
public interface AgentCustomFieldsNotExtractedWarning extends WarningObject {

    /**
     * discriminator value for AgentCustomFieldsNotExtractedWarning
     */
    String CUSTOM_FIELDS_NOT_EXTRACTED = "CustomFieldsNotExtracted";

    /**
     *
     * @return code
     */
    @NotNull
    @JsonProperty("code")
    public String getCode();

    /**
     *  <p>Plain text description of the Custom Fields that have no value.</p>
     * @return message
     */
    @NotNull
    @JsonProperty("message")
    public String getMessage();

    /**
     *  <p><code>key</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:Type" rel="nofollow">Type</a>.</p>
     * @return typeName
     */
    @NotNull
    @JsonProperty("typeName")
    public String getTypeName();

    /**
     *  <p>Names of the configured Custom Fields that have no value.</p>
     * @return fields
     */
    @NotNull
    @JsonProperty("fields")
    public List<String> getFields();

    /**
     *  <p>Label of a Custom Field, keyed by the field name. Fields without a label are omitted.</p>
     * @return labels
     */
    @Valid
    @JsonProperty("labels")
    public AgentCustomFieldLabels getLabels();

    /**
     *  <p>Plain text description of the Custom Fields that have no value.</p>
     * @param message value to be set
     */

    public void setMessage(final String message);

    /**
     *  <p><code>key</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:Type" rel="nofollow">Type</a>.</p>
     * @param typeName value to be set
     */

    public void setTypeName(final String typeName);

    /**
     *  <p>Names of the configured Custom Fields that have no value.</p>
     * @param fields values to be set
     */

    @JsonIgnore
    public void setFields(final String... fields);

    /**
     *  <p>Names of the configured Custom Fields that have no value.</p>
     * @param fields values to be set
     */

    public void setFields(final List<String> fields);

    /**
     *  <p>Label of a Custom Field, keyed by the field name. Fields without a label are omitted.</p>
     * @param labels value to be set
     */

    public void setLabels(final AgentCustomFieldLabels labels);

    /**
     * factory method
     * @return instance of AgentCustomFieldsNotExtractedWarning
     */
    public static AgentCustomFieldsNotExtractedWarning of() {
        return new AgentCustomFieldsNotExtractedWarningImpl();
    }

    /**
     * factory method to create a shallow copy AgentCustomFieldsNotExtractedWarning
     * @param template instance to be copied
     * @return copy instance
     */
    public static AgentCustomFieldsNotExtractedWarning of(final AgentCustomFieldsNotExtractedWarning template) {
        AgentCustomFieldsNotExtractedWarningImpl instance = new AgentCustomFieldsNotExtractedWarningImpl();
        instance.setMessage(template.getMessage());
        instance.setTypeName(template.getTypeName());
        instance.setFields(template.getFields());
        instance.setLabels(template.getLabels());
        return instance;
    }

    public AgentCustomFieldsNotExtractedWarning copyDeep();

    /**
     * factory method to create a deep copy of AgentCustomFieldsNotExtractedWarning
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static AgentCustomFieldsNotExtractedWarning deepCopy(
            @Nullable final AgentCustomFieldsNotExtractedWarning template) {
        if (template == null) {
            return null;
        }
        AgentCustomFieldsNotExtractedWarningImpl instance = new AgentCustomFieldsNotExtractedWarningImpl();
        instance.setMessage(template.getMessage());
        instance.setTypeName(template.getTypeName());
        instance.setFields(Optional.ofNullable(template.getFields()).map(ArrayList::new).orElse(null));
        instance.setLabels(com.commercetools.api.models.agent.AgentCustomFieldLabels.deepCopy(template.getLabels()));
        return instance;
    }

    /**
     * builder factory method for AgentCustomFieldsNotExtractedWarning
     * @return builder
     */
    public static AgentCustomFieldsNotExtractedWarningBuilder builder() {
        return AgentCustomFieldsNotExtractedWarningBuilder.of();
    }

    /**
     * create builder for AgentCustomFieldsNotExtractedWarning instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static AgentCustomFieldsNotExtractedWarningBuilder builder(
            final AgentCustomFieldsNotExtractedWarning template) {
        return AgentCustomFieldsNotExtractedWarningBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withAgentCustomFieldsNotExtractedWarning(Function<AgentCustomFieldsNotExtractedWarning, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<AgentCustomFieldsNotExtractedWarning> typeReference() {
        return new tools.jackson.core.type.TypeReference<AgentCustomFieldsNotExtractedWarning>() {
            @Override
            public String toString() {
                return "TypeReference<AgentCustomFieldsNotExtractedWarning>";
            }
        };
    }
}
