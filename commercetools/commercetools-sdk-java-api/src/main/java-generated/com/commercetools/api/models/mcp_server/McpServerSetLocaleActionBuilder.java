
package com.commercetools.api.models.mcp_server;

import java.util.*;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * McpServerSetLocaleActionBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     McpServerSetLocaleAction mcpServerSetLocaleAction = McpServerSetLocaleAction.builder()
 *             .locale("{locale}")
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class McpServerSetLocaleActionBuilder implements Builder<McpServerSetLocaleAction> {

    private String locale;

    /**
     *  <p>New locale to set. Must be one of the Store's languages, or one of the Project's languages if the Store restricts none.</p>
     * @param locale value to be set
     * @return Builder
     */

    public McpServerSetLocaleActionBuilder locale(final String locale) {
        this.locale = locale;
        return this;
    }

    /**
     *  <p>New locale to set. Must be one of the Store's languages, or one of the Project's languages if the Store restricts none.</p>
     * @return locale
     */

    public String getLocale() {
        return this.locale;
    }

    /**
     * builds McpServerSetLocaleAction with checking for non-null required values
     * @return McpServerSetLocaleAction
     */
    public McpServerSetLocaleAction build() {
        Objects.requireNonNull(locale, McpServerSetLocaleAction.class + ": locale is missing");
        return new McpServerSetLocaleActionImpl(locale);
    }

    /**
     * builds McpServerSetLocaleAction without checking for non-null required values
     * @return McpServerSetLocaleAction
     */
    public McpServerSetLocaleAction buildUnchecked() {
        return new McpServerSetLocaleActionImpl(locale);
    }

    /**
     * factory method for an instance of McpServerSetLocaleActionBuilder
     * @return builder
     */
    public static McpServerSetLocaleActionBuilder of() {
        return new McpServerSetLocaleActionBuilder();
    }

    /**
     * create builder for McpServerSetLocaleAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static McpServerSetLocaleActionBuilder of(final McpServerSetLocaleAction template) {
        McpServerSetLocaleActionBuilder builder = new McpServerSetLocaleActionBuilder();
        builder.locale = template.getLocale();
        return builder;
    }

}
