
package com.commercetools.api.models.agent;

import java.util.*;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * AgentRequiredCustomFieldsMissingWarningBuilder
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
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class AgentRequiredCustomFieldsMissingWarningBuilder
        implements Builder<AgentRequiredCustomFieldsMissingWarning> {

    private String message;

    private String typeName;

    private java.util.List<String> fields;

    /**
     *  <p>Plain text description of the required Custom Fields that were not in the input.</p>
     * @param message value to be set
     * @return Builder
     */

    public AgentRequiredCustomFieldsMissingWarningBuilder message(final String message) {
        this.message = message;
        return this;
    }

    /**
     *  <p><code>key</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:Type" rel="nofollow">Type</a> that was not set.</p>
     * @param typeName value to be set
     * @return Builder
     */

    public AgentRequiredCustomFieldsMissingWarningBuilder typeName(final String typeName) {
        this.typeName = typeName;
        return this;
    }

    /**
     *  <p>Names of the required Custom Fields that were not in the input.</p>
     * @param fields value to be set
     * @return Builder
     */

    public AgentRequiredCustomFieldsMissingWarningBuilder fields(final String... fields) {
        this.fields = new ArrayList<>(Arrays.asList(fields));
        return this;
    }

    /**
     *  <p>Names of the required Custom Fields that were not in the input.</p>
     * @param fields value to be set
     * @return Builder
     */

    public AgentRequiredCustomFieldsMissingWarningBuilder fields(final java.util.List<String> fields) {
        this.fields = fields;
        return this;
    }

    /**
     *  <p>Names of the required Custom Fields that were not in the input.</p>
     * @param fields value to be set
     * @return Builder
     */

    public AgentRequiredCustomFieldsMissingWarningBuilder plusFields(final String... fields) {
        if (this.fields == null) {
            this.fields = new ArrayList<>();
        }
        this.fields.addAll(Arrays.asList(fields));
        return this;
    }

    /**
     *  <p>Plain text description of the required Custom Fields that were not in the input.</p>
     * @return message
     */

    public String getMessage() {
        return this.message;
    }

    /**
     *  <p><code>key</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:Type" rel="nofollow">Type</a> that was not set.</p>
     * @return typeName
     */

    public String getTypeName() {
        return this.typeName;
    }

    /**
     *  <p>Names of the required Custom Fields that were not in the input.</p>
     * @return fields
     */

    public java.util.List<String> getFields() {
        return this.fields;
    }

    /**
     * builds AgentRequiredCustomFieldsMissingWarning with checking for non-null required values
     * @return AgentRequiredCustomFieldsMissingWarning
     */
    public AgentRequiredCustomFieldsMissingWarning build() {
        Objects.requireNonNull(message, AgentRequiredCustomFieldsMissingWarning.class + ": message is missing");
        Objects.requireNonNull(typeName, AgentRequiredCustomFieldsMissingWarning.class + ": typeName is missing");
        Objects.requireNonNull(fields, AgentRequiredCustomFieldsMissingWarning.class + ": fields is missing");
        return new AgentRequiredCustomFieldsMissingWarningImpl(message, typeName, fields);
    }

    /**
     * builds AgentRequiredCustomFieldsMissingWarning without checking for non-null required values
     * @return AgentRequiredCustomFieldsMissingWarning
     */
    public AgentRequiredCustomFieldsMissingWarning buildUnchecked() {
        return new AgentRequiredCustomFieldsMissingWarningImpl(message, typeName, fields);
    }

    /**
     * factory method for an instance of AgentRequiredCustomFieldsMissingWarningBuilder
     * @return builder
     */
    public static AgentRequiredCustomFieldsMissingWarningBuilder of() {
        return new AgentRequiredCustomFieldsMissingWarningBuilder();
    }

    /**
     * create builder for AgentRequiredCustomFieldsMissingWarning instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static AgentRequiredCustomFieldsMissingWarningBuilder of(
            final AgentRequiredCustomFieldsMissingWarning template) {
        AgentRequiredCustomFieldsMissingWarningBuilder builder = new AgentRequiredCustomFieldsMissingWarningBuilder();
        builder.message = template.getMessage();
        builder.typeName = template.getTypeName();
        builder.fields = template.getFields();
        return builder;
    }

}
