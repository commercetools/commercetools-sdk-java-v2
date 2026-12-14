
package com.commercetools.api.models.agent;

import java.util.*;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * AgentCustomFieldLabelsBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     AgentCustomFieldLabels agentCustomFieldLabels = AgentCustomFieldLabels.builder()
 *             ./^[a-zA-Z0-9_-]{2,36}$/("{/^[a-zA-Z0-9_-]{2,36}$/}")
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class AgentCustomFieldLabelsBuilder implements Builder<AgentCustomFieldLabels> {

    private Map<String, String> values = new HashMap<>();

    /**
     *  <p>Label on the Type for this field name.</p>
     * @param values properties to be set
     * @return Builder
     */

    public AgentCustomFieldLabelsBuilder values(final Map<String, String> values) {
        this.values = values;
        return this;
    }

    /**
     *  <p>Label on the Type for this field name.</p>
     * @param key property name
     * @param value property value
     * @return Builder
     */

    public AgentCustomFieldLabelsBuilder addValue(final String key, final String value) {
        if (this.values == null) {
            values = new HashMap<>();
        }
        values.put(key, value);
        return this;
    }

    /**
     *  <p>Label on the Type for this field name.</p>
     * @return pattern properties
     */

    public Map<String, String> getValues() {
        return this.values;
    }

    /**
     * builds AgentCustomFieldLabels with checking for non-null required values
     * @return AgentCustomFieldLabels
     */
    public AgentCustomFieldLabels build() {
        return new AgentCustomFieldLabelsImpl(values);
    }

    /**
     * builds AgentCustomFieldLabels without checking for non-null required values
     * @return AgentCustomFieldLabels
     */
    public AgentCustomFieldLabels buildUnchecked() {
        return new AgentCustomFieldLabelsImpl(values);
    }

    /**
     * factory method for an instance of AgentCustomFieldLabelsBuilder
     * @return builder
     */
    public static AgentCustomFieldLabelsBuilder of() {
        return new AgentCustomFieldLabelsBuilder();
    }

    /**
     * create builder for AgentCustomFieldLabels instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static AgentCustomFieldLabelsBuilder of(final AgentCustomFieldLabels template) {
        AgentCustomFieldLabelsBuilder builder = new AgentCustomFieldLabelsBuilder();
        builder.values = template.values();
        return builder;
    }

}
