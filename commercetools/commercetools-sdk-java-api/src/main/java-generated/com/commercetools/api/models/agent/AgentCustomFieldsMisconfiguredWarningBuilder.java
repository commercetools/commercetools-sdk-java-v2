
package com.commercetools.api.models.agent;

import java.util.*;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * AgentCustomFieldsMisconfiguredWarningBuilder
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
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class AgentCustomFieldsMisconfiguredWarningBuilder implements Builder<AgentCustomFieldsMisconfiguredWarning> {

    private String message;

    private String typeName;

    private java.util.List<String> fields;

    /**
     *  <p>Plain text description of the Type that was not set.</p>
     * @param message value to be set
     * @return Builder
     */

    public AgentCustomFieldsMisconfiguredWarningBuilder message(final String message) {
        this.message = message;
        return this;
    }

    /**
     *  <p><code>key</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:Type" rel="nofollow">Type</a> that was not set.</p>
     * @param typeName value to be set
     * @return Builder
     */

    public AgentCustomFieldsMisconfiguredWarningBuilder typeName(final String typeName) {
        this.typeName = typeName;
        return this;
    }

    /**
     *  <p>Names of the required fields missing from the Intake configuration, or required fields Intake cannot extract.</p>
     * @param fields value to be set
     * @return Builder
     */

    public AgentCustomFieldsMisconfiguredWarningBuilder fields(final String... fields) {
        this.fields = new ArrayList<>(Arrays.asList(fields));
        return this;
    }

    /**
     *  <p>Names of the required fields missing from the Intake configuration, or required fields Intake cannot extract.</p>
     * @param fields value to be set
     * @return Builder
     */

    public AgentCustomFieldsMisconfiguredWarningBuilder fields(final java.util.List<String> fields) {
        this.fields = fields;
        return this;
    }

    /**
     *  <p>Names of the required fields missing from the Intake configuration, or required fields Intake cannot extract.</p>
     * @param fields value to be set
     * @return Builder
     */

    public AgentCustomFieldsMisconfiguredWarningBuilder plusFields(final String... fields) {
        if (this.fields == null) {
            this.fields = new ArrayList<>();
        }
        this.fields.addAll(Arrays.asList(fields));
        return this;
    }

    /**
     *  <p>Plain text description of the Type that was not set.</p>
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
     *  <p>Names of the required fields missing from the Intake configuration, or required fields Intake cannot extract.</p>
     * @return fields
     */

    public java.util.List<String> getFields() {
        return this.fields;
    }

    /**
     * builds AgentCustomFieldsMisconfiguredWarning with checking for non-null required values
     * @return AgentCustomFieldsMisconfiguredWarning
     */
    public AgentCustomFieldsMisconfiguredWarning build() {
        Objects.requireNonNull(message, AgentCustomFieldsMisconfiguredWarning.class + ": message is missing");
        Objects.requireNonNull(typeName, AgentCustomFieldsMisconfiguredWarning.class + ": typeName is missing");
        Objects.requireNonNull(fields, AgentCustomFieldsMisconfiguredWarning.class + ": fields is missing");
        return new AgentCustomFieldsMisconfiguredWarningImpl(message, typeName, fields);
    }

    /**
     * builds AgentCustomFieldsMisconfiguredWarning without checking for non-null required values
     * @return AgentCustomFieldsMisconfiguredWarning
     */
    public AgentCustomFieldsMisconfiguredWarning buildUnchecked() {
        return new AgentCustomFieldsMisconfiguredWarningImpl(message, typeName, fields);
    }

    /**
     * factory method for an instance of AgentCustomFieldsMisconfiguredWarningBuilder
     * @return builder
     */
    public static AgentCustomFieldsMisconfiguredWarningBuilder of() {
        return new AgentCustomFieldsMisconfiguredWarningBuilder();
    }

    /**
     * create builder for AgentCustomFieldsMisconfiguredWarning instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static AgentCustomFieldsMisconfiguredWarningBuilder of(
            final AgentCustomFieldsMisconfiguredWarning template) {
        AgentCustomFieldsMisconfiguredWarningBuilder builder = new AgentCustomFieldsMisconfiguredWarningBuilder();
        builder.message = template.getMessage();
        builder.typeName = template.getTypeName();
        builder.fields = template.getFields();
        return builder;
    }

}
