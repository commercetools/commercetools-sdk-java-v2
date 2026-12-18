
package com.commercetools.api.models.mcp_server;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>Sets the currency that shopper sessions of the MCP Server run against.</p>
 *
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
@io.vrap.rmf.base.client.utils.json.SubType("setCurrencyCode")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = McpServerSetCurrencyCodeActionImpl.class)
public interface McpServerSetCurrencyCodeAction extends McpServerUpdateAction {

    /**
     * discriminator value for McpServerSetCurrencyCodeAction
     */
    String SET_CURRENCY_CODE = "setCurrencyCode";

    /**
     *  <p>New currency to set. Must be one of the Project's configured currencies.</p>
     * @return currencyCode
     */
    @NotNull
    @JsonProperty("currencyCode")
    public String getCurrencyCode();

    /**
     *  <p>New currency to set. Must be one of the Project's configured currencies.</p>
     * @param currencyCode value to be set
     */

    public void setCurrencyCode(final String currencyCode);

    /**
     * factory method
     * @return instance of McpServerSetCurrencyCodeAction
     */
    public static McpServerSetCurrencyCodeAction of() {
        return new McpServerSetCurrencyCodeActionImpl();
    }

    /**
     * factory method to create a shallow copy McpServerSetCurrencyCodeAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static McpServerSetCurrencyCodeAction of(final McpServerSetCurrencyCodeAction template) {
        McpServerSetCurrencyCodeActionImpl instance = new McpServerSetCurrencyCodeActionImpl();
        instance.setCurrencyCode(template.getCurrencyCode());
        return instance;
    }

    public McpServerSetCurrencyCodeAction copyDeep();

    /**
     * factory method to create a deep copy of McpServerSetCurrencyCodeAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static McpServerSetCurrencyCodeAction deepCopy(@Nullable final McpServerSetCurrencyCodeAction template) {
        if (template == null) {
            return null;
        }
        McpServerSetCurrencyCodeActionImpl instance = new McpServerSetCurrencyCodeActionImpl();
        instance.setCurrencyCode(template.getCurrencyCode());
        return instance;
    }

    /**
     * builder factory method for McpServerSetCurrencyCodeAction
     * @return builder
     */
    public static McpServerSetCurrencyCodeActionBuilder builder() {
        return McpServerSetCurrencyCodeActionBuilder.of();
    }

    /**
     * create builder for McpServerSetCurrencyCodeAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static McpServerSetCurrencyCodeActionBuilder builder(final McpServerSetCurrencyCodeAction template) {
        return McpServerSetCurrencyCodeActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withMcpServerSetCurrencyCodeAction(Function<McpServerSetCurrencyCodeAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<McpServerSetCurrencyCodeAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<McpServerSetCurrencyCodeAction>() {
            @Override
            public String toString() {
                return "TypeReference<McpServerSetCurrencyCodeAction>";
            }
        };
    }
}
