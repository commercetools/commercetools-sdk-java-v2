
package com.commercetools.api.models.error;

import java.util.*;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * LanguageNotConfiguredErrorBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     LanguageNotConfiguredError languageNotConfiguredError = LanguageNotConfiguredError.builder()
 *             .message("{message}")
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class LanguageNotConfiguredErrorBuilder implements Builder<LanguageNotConfiguredError> {

    private String message;

    private Map<String, java.lang.Object> values = new HashMap<>();

    /**
     *  <p><code>"Language '$language' is not configured in the project languages."</code></p>
     * @param message value to be set
     * @return Builder
     */

    public LanguageNotConfiguredErrorBuilder message(final String message) {
        this.message = message;
        return this;
    }

    /**
     *  <p>Error-specific additional fields.</p>
     * @param values properties to be set
     * @return Builder
     */

    public LanguageNotConfiguredErrorBuilder values(final Map<String, java.lang.Object> values) {
        this.values = values;
        return this;
    }

    /**
     *  <p>Error-specific additional fields.</p>
     * @param key property name
     * @param value property value
     * @return Builder
     */

    public LanguageNotConfiguredErrorBuilder addValue(final String key, final java.lang.Object value) {
        if (this.values == null) {
            values = new HashMap<>();
        }
        values.put(key, value);
        return this;
    }

    /**
     *  <p><code>"Language '$language' is not configured in the project languages."</code></p>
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
     * builds LanguageNotConfiguredError with checking for non-null required values
     * @return LanguageNotConfiguredError
     */
    public LanguageNotConfiguredError build() {
        Objects.requireNonNull(message, LanguageNotConfiguredError.class + ": message is missing");
        return new LanguageNotConfiguredErrorImpl(message, values);
    }

    /**
     * builds LanguageNotConfiguredError without checking for non-null required values
     * @return LanguageNotConfiguredError
     */
    public LanguageNotConfiguredError buildUnchecked() {
        return new LanguageNotConfiguredErrorImpl(message, values);
    }

    /**
     * factory method for an instance of LanguageNotConfiguredErrorBuilder
     * @return builder
     */
    public static LanguageNotConfiguredErrorBuilder of() {
        return new LanguageNotConfiguredErrorBuilder();
    }

    /**
     * create builder for LanguageNotConfiguredError instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static LanguageNotConfiguredErrorBuilder of(final LanguageNotConfiguredError template) {
        LanguageNotConfiguredErrorBuilder builder = new LanguageNotConfiguredErrorBuilder();
        builder.message = template.getMessage();
        builder.values = template.values();
        return builder;
    }

}
