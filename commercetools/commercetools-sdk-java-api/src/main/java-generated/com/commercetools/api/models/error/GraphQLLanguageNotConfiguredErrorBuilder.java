
package com.commercetools.api.models.error;

import java.util.*;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * GraphQLLanguageNotConfiguredErrorBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     GraphQLLanguageNotConfiguredError graphQLLanguageNotConfiguredError = GraphQLLanguageNotConfiguredError.builder()
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class GraphQLLanguageNotConfiguredErrorBuilder implements Builder<GraphQLLanguageNotConfiguredError> {

    private Map<String, java.lang.Object> values = new HashMap<>();

    /**
     *  <p>Error-specific additional fields.</p>
     * @param values properties to be set
     * @return Builder
     */

    public GraphQLLanguageNotConfiguredErrorBuilder values(final Map<String, java.lang.Object> values) {
        this.values = values;
        return this;
    }

    /**
     *  <p>Error-specific additional fields.</p>
     * @param key property name
     * @param value property value
     * @return Builder
     */

    public GraphQLLanguageNotConfiguredErrorBuilder addValue(final String key, final java.lang.Object value) {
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
     * builds GraphQLLanguageNotConfiguredError with checking for non-null required values
     * @return GraphQLLanguageNotConfiguredError
     */
    public GraphQLLanguageNotConfiguredError build() {
        return new GraphQLLanguageNotConfiguredErrorImpl(values);
    }

    /**
     * builds GraphQLLanguageNotConfiguredError without checking for non-null required values
     * @return GraphQLLanguageNotConfiguredError
     */
    public GraphQLLanguageNotConfiguredError buildUnchecked() {
        return new GraphQLLanguageNotConfiguredErrorImpl(values);
    }

    /**
     * factory method for an instance of GraphQLLanguageNotConfiguredErrorBuilder
     * @return builder
     */
    public static GraphQLLanguageNotConfiguredErrorBuilder of() {
        return new GraphQLLanguageNotConfiguredErrorBuilder();
    }

    /**
     * create builder for GraphQLLanguageNotConfiguredError instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static GraphQLLanguageNotConfiguredErrorBuilder of(final GraphQLLanguageNotConfiguredError template) {
        GraphQLLanguageNotConfiguredErrorBuilder builder = new GraphQLLanguageNotConfiguredErrorBuilder();
        builder.values = template.values();
        return builder;
    }

}
