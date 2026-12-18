
package com.commercetools.api.models.mcp_server;

import java.util.*;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * McpServerSetCountryActionBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     McpServerSetCountryAction mcpServerSetCountryAction = McpServerSetCountryAction.builder()
 *             .country("{country}")
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class McpServerSetCountryActionBuilder implements Builder<McpServerSetCountryAction> {

    private String country;

    /**
     *  <p>New country to set.</p>
     * @param country value to be set
     * @return Builder
     */

    public McpServerSetCountryActionBuilder country(final String country) {
        this.country = country;
        return this;
    }

    /**
     *  <p>New country to set.</p>
     * @return country
     */

    public String getCountry() {
        return this.country;
    }

    /**
     * builds McpServerSetCountryAction with checking for non-null required values
     * @return McpServerSetCountryAction
     */
    public McpServerSetCountryAction build() {
        Objects.requireNonNull(country, McpServerSetCountryAction.class + ": country is missing");
        return new McpServerSetCountryActionImpl(country);
    }

    /**
     * builds McpServerSetCountryAction without checking for non-null required values
     * @return McpServerSetCountryAction
     */
    public McpServerSetCountryAction buildUnchecked() {
        return new McpServerSetCountryActionImpl(country);
    }

    /**
     * factory method for an instance of McpServerSetCountryActionBuilder
     * @return builder
     */
    public static McpServerSetCountryActionBuilder of() {
        return new McpServerSetCountryActionBuilder();
    }

    /**
     * create builder for McpServerSetCountryAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static McpServerSetCountryActionBuilder of(final McpServerSetCountryAction template) {
        McpServerSetCountryActionBuilder builder = new McpServerSetCountryActionBuilder();
        builder.country = template.getCountry();
        return builder;
    }

}
