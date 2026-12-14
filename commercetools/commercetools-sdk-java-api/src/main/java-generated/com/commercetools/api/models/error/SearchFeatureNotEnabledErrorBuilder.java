
package com.commercetools.api.models.error;

import java.util.*;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * SearchFeatureNotEnabledErrorBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     SearchFeatureNotEnabledError searchFeatureNotEnabledError = SearchFeatureNotEnabledError.builder()
 *             .message("{message}")
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class SearchFeatureNotEnabledErrorBuilder implements Builder<SearchFeatureNotEnabledError> {

    private String message;

    private Map<String, java.lang.Object> values = new HashMap<>();

    /**
     *  <p>Details on which search feature is required.</p>
     * @param message value to be set
     * @return Builder
     */

    public SearchFeatureNotEnabledErrorBuilder message(final String message) {
        this.message = message;
        return this;
    }

    /**
     *  <p>Error-specific additional fields.</p>
     * @param values properties to be set
     * @return Builder
     */

    public SearchFeatureNotEnabledErrorBuilder values(final Map<String, java.lang.Object> values) {
        this.values = values;
        return this;
    }

    /**
     *  <p>Error-specific additional fields.</p>
     * @param key property name
     * @param value property value
     * @return Builder
     */

    public SearchFeatureNotEnabledErrorBuilder addValue(final String key, final java.lang.Object value) {
        if (this.values == null) {
            values = new HashMap<>();
        }
        values.put(key, value);
        return this;
    }

    /**
     *  <p>Details on which search feature is required.</p>
     * @return message
     */

    public String getMessage() {
        return this.message;
    }

    /**
     *  <p>Error-specific additional fields.</p>
     * @return pattern properties
     */

    public Map<String, java.lang.Object> getValues() {
        return this.values;
    }

    /**
     * builds SearchFeatureNotEnabledError with checking for non-null required values
     * @return SearchFeatureNotEnabledError
     */
    public SearchFeatureNotEnabledError build() {
        Objects.requireNonNull(message, SearchFeatureNotEnabledError.class + ": message is missing");
        return new SearchFeatureNotEnabledErrorImpl(message, values);
    }

    /**
     * builds SearchFeatureNotEnabledError without checking for non-null required values
     * @return SearchFeatureNotEnabledError
     */
    public SearchFeatureNotEnabledError buildUnchecked() {
        return new SearchFeatureNotEnabledErrorImpl(message, values);
    }

    /**
     * factory method for an instance of SearchFeatureNotEnabledErrorBuilder
     * @return builder
     */
    public static SearchFeatureNotEnabledErrorBuilder of() {
        return new SearchFeatureNotEnabledErrorBuilder();
    }

    /**
     * create builder for SearchFeatureNotEnabledError instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static SearchFeatureNotEnabledErrorBuilder of(final SearchFeatureNotEnabledError template) {
        SearchFeatureNotEnabledErrorBuilder builder = new SearchFeatureNotEnabledErrorBuilder();
        builder.message = template.getMessage();
        builder.values = template.values();
        return builder;
    }

}
