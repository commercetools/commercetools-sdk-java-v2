
package com.commercetools.api.models.agent;

import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * AgentCustomFieldsNotExtractedWarningBuilder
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
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class AgentCustomFieldsNotExtractedWarningBuilder implements Builder<AgentCustomFieldsNotExtractedWarning> {

    private String message;

    private String typeName;

    private java.util.List<String> fields;

    @Nullable
    private com.commercetools.api.models.agent.AgentCustomFieldLabels labels;

    /**
     *  <p>Plain text description of the Custom Fields that have no value.</p>
     * @param message value to be set
     * @return Builder
     */

    public AgentCustomFieldsNotExtractedWarningBuilder message(final String message) {
        this.message = message;
        return this;
    }

    /**
     *  <p><code>key</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:Type" rel="nofollow">Type</a>.</p>
     * @param typeName value to be set
     * @return Builder
     */

    public AgentCustomFieldsNotExtractedWarningBuilder typeName(final String typeName) {
        this.typeName = typeName;
        return this;
    }

    /**
     *  <p>Names of the configured Custom Fields that have no value.</p>
     * @param fields value to be set
     * @return Builder
     */

    public AgentCustomFieldsNotExtractedWarningBuilder fields(final String... fields) {
        this.fields = new ArrayList<>(Arrays.asList(fields));
        return this;
    }

    /**
     *  <p>Names of the configured Custom Fields that have no value.</p>
     * @param fields value to be set
     * @return Builder
     */

    public AgentCustomFieldsNotExtractedWarningBuilder fields(final java.util.List<String> fields) {
        this.fields = fields;
        return this;
    }

    /**
     *  <p>Names of the configured Custom Fields that have no value.</p>
     * @param fields value to be set
     * @return Builder
     */

    public AgentCustomFieldsNotExtractedWarningBuilder plusFields(final String... fields) {
        if (this.fields == null) {
            this.fields = new ArrayList<>();
        }
        this.fields.addAll(Arrays.asList(fields));
        return this;
    }

    /**
     *  <p>Label of a Custom Field, keyed by the field name. Fields without a label are omitted.</p>
     * @param builder function to build the labels value
     * @return Builder
     */

    public AgentCustomFieldsNotExtractedWarningBuilder labels(
            Function<com.commercetools.api.models.agent.AgentCustomFieldLabelsBuilder, com.commercetools.api.models.agent.AgentCustomFieldLabelsBuilder> builder) {
        this.labels = builder.apply(com.commercetools.api.models.agent.AgentCustomFieldLabelsBuilder.of()).build();
        return this;
    }

    /**
     *  <p>Label of a Custom Field, keyed by the field name. Fields without a label are omitted.</p>
     * @param builder function to build the labels value
     * @return Builder
     */

    public AgentCustomFieldsNotExtractedWarningBuilder withLabels(
            Function<com.commercetools.api.models.agent.AgentCustomFieldLabelsBuilder, com.commercetools.api.models.agent.AgentCustomFieldLabels> builder) {
        this.labels = builder.apply(com.commercetools.api.models.agent.AgentCustomFieldLabelsBuilder.of());
        return this;
    }

    /**
     *  <p>Label of a Custom Field, keyed by the field name. Fields without a label are omitted.</p>
     * @param labels value to be set
     * @return Builder
     */

    public AgentCustomFieldsNotExtractedWarningBuilder labels(
            @Nullable final com.commercetools.api.models.agent.AgentCustomFieldLabels labels) {
        this.labels = labels;
        return this;
    }

    /**
     *  <p>Plain text description of the Custom Fields that have no value.</p>
     * @return message
     */

    public String getMessage() {
        return this.message;
    }

    /**
     *  <p><code>key</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:Type" rel="nofollow">Type</a>.</p>
     * @return typeName
     */

    public String getTypeName() {
        return this.typeName;
    }

    /**
     *  <p>Names of the configured Custom Fields that have no value.</p>
     * @return fields
     */

    public java.util.List<String> getFields() {
        return this.fields;
    }

    /**
     *  <p>Label of a Custom Field, keyed by the field name. Fields without a label are omitted.</p>
     * @return labels
     */

    @Nullable
    public com.commercetools.api.models.agent.AgentCustomFieldLabels getLabels() {
        return this.labels;
    }

    /**
     * builds AgentCustomFieldsNotExtractedWarning with checking for non-null required values
     * @return AgentCustomFieldsNotExtractedWarning
     */
    public AgentCustomFieldsNotExtractedWarning build() {
        Objects.requireNonNull(message, AgentCustomFieldsNotExtractedWarning.class + ": message is missing");
        Objects.requireNonNull(typeName, AgentCustomFieldsNotExtractedWarning.class + ": typeName is missing");
        Objects.requireNonNull(fields, AgentCustomFieldsNotExtractedWarning.class + ": fields is missing");
        return new AgentCustomFieldsNotExtractedWarningImpl(message, typeName, fields, labels);
    }

    /**
     * builds AgentCustomFieldsNotExtractedWarning without checking for non-null required values
     * @return AgentCustomFieldsNotExtractedWarning
     */
    public AgentCustomFieldsNotExtractedWarning buildUnchecked() {
        return new AgentCustomFieldsNotExtractedWarningImpl(message, typeName, fields, labels);
    }

    /**
     * factory method for an instance of AgentCustomFieldsNotExtractedWarningBuilder
     * @return builder
     */
    public static AgentCustomFieldsNotExtractedWarningBuilder of() {
        return new AgentCustomFieldsNotExtractedWarningBuilder();
    }

    /**
     * create builder for AgentCustomFieldsNotExtractedWarning instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static AgentCustomFieldsNotExtractedWarningBuilder of(final AgentCustomFieldsNotExtractedWarning template) {
        AgentCustomFieldsNotExtractedWarningBuilder builder = new AgentCustomFieldsNotExtractedWarningBuilder();
        builder.message = template.getMessage();
        builder.typeName = template.getTypeName();
        builder.fields = template.getFields();
        builder.labels = template.getLabels();
        return builder;
    }

}
