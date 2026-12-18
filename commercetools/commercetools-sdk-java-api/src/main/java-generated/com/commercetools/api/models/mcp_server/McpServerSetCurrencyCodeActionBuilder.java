
package com.commercetools.api.models.mcp_server;

import java.util.*;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * McpServerSetCurrencyCodeActionBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     McpServerSetCurrencyCodeAction mcpServerSetCurrencyCodeAction = McpServerSetCurrencyCodeAction.builder()
 *             .currencyCode("{currencyCode}")
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class McpServerSetCurrencyCodeActionBuilder implements Builder<McpServerSetCurrencyCodeAction> {

    private String currencyCode;

    /**
     *  <p>New currency to set. Must be one of the Project's configured currencies.</p>
     * @param currencyCode value to be set
     * @return Builder
     */

    public McpServerSetCurrencyCodeActionBuilder currencyCode(final String currencyCode) {
        this.currencyCode = currencyCode;
        return this;
    }

    /**
     *  <p>New currency to set. Must be one of the Project's configured currencies.</p>
     * @return currencyCode
     */

    public String getCurrencyCode() {
        return this.currencyCode;
    }

    /**
     * builds McpServerSetCurrencyCodeAction with checking for non-null required values
     * @return McpServerSetCurrencyCodeAction
     */
    public McpServerSetCurrencyCodeAction build() {
        Objects.requireNonNull(currencyCode, McpServerSetCurrencyCodeAction.class + ": currencyCode is missing");
        return new McpServerSetCurrencyCodeActionImpl(currencyCode);
    }

    /**
     * builds McpServerSetCurrencyCodeAction without checking for non-null required values
     * @return McpServerSetCurrencyCodeAction
     */
    public McpServerSetCurrencyCodeAction buildUnchecked() {
        return new McpServerSetCurrencyCodeActionImpl(currencyCode);
    }

    /**
     * factory method for an instance of McpServerSetCurrencyCodeActionBuilder
     * @return builder
     */
    public static McpServerSetCurrencyCodeActionBuilder of() {
        return new McpServerSetCurrencyCodeActionBuilder();
    }

    /**
     * create builder for McpServerSetCurrencyCodeAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static McpServerSetCurrencyCodeActionBuilder of(final McpServerSetCurrencyCodeAction template) {
        McpServerSetCurrencyCodeActionBuilder builder = new McpServerSetCurrencyCodeActionBuilder();
        builder.currencyCode = template.getCurrencyCode();
        return builder;
    }

}
