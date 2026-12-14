
package com.commercetools.api.models.error;

import java.util.*;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * GraphQLSearchFeatureNotEnabledErrorBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     GraphQLSearchFeatureNotEnabledError graphQLSearchFeatureNotEnabledError = GraphQLSearchFeatureNotEnabledError.builder()
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class GraphQLSearchFeatureNotEnabledErrorBuilder implements Builder<GraphQLSearchFeatureNotEnabledError> {

    private Map<String, java.lang.Object> values = new HashMap<>();

    /**
     *  <p>Error-specific additional fields.</p>
     * @param values properties to be set
     * @return Builder
     */

    public GraphQLSearchFeatureNotEnabledErrorBuilder values(final Map<String, java.lang.Object> values) {
        this.values = values;
        return this;
    }

    /**
     *  <p>Error-specific additional fields.</p>
     * @param key property name
     * @param value property value
     * @return Builder
     */

    public GraphQLSearchFeatureNotEnabledErrorBuilder addValue(final String key, final java.lang.Object value) {
        if (this.values == null) {
            values = new HashMap<>();
        }
        values.put(key, value);
        return this;
    }

    /**
     *  <p>Error-specific additional fields.</p>
     * @return pattern properties
     */

    public Map<String, java.lang.Object> getValues() {
        return this.values;
    }

    /**
     * builds GraphQLSearchFeatureNotEnabledError with checking for non-null required values
     * @return GraphQLSearchFeatureNotEnabledError
     */
    public GraphQLSearchFeatureNotEnabledError build() {
        return new GraphQLSearchFeatureNotEnabledErrorImpl(values);
    }

    /**
     * builds GraphQLSearchFeatureNotEnabledError without checking for non-null required values
     * @return GraphQLSearchFeatureNotEnabledError
     */
    public GraphQLSearchFeatureNotEnabledError buildUnchecked() {
        return new GraphQLSearchFeatureNotEnabledErrorImpl(values);
    }

    /**
     * factory method for an instance of GraphQLSearchFeatureNotEnabledErrorBuilder
     * @return builder
     */
    public static GraphQLSearchFeatureNotEnabledErrorBuilder of() {
        return new GraphQLSearchFeatureNotEnabledErrorBuilder();
    }

    /**
     * create builder for GraphQLSearchFeatureNotEnabledError instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static GraphQLSearchFeatureNotEnabledErrorBuilder of(final GraphQLSearchFeatureNotEnabledError template) {
        GraphQLSearchFeatureNotEnabledErrorBuilder builder = new GraphQLSearchFeatureNotEnabledErrorBuilder();
        builder.values = template.values();
        return builder;
    }

}
