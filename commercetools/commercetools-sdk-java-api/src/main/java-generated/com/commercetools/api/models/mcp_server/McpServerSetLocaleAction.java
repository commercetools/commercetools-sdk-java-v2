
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
 *  <p>Sets the locale that shopper sessions of the MCP Server run against.</p>
 *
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
@io.vrap.rmf.base.client.utils.json.SubType("setLocale")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = McpServerSetLocaleActionImpl.class)
public interface McpServerSetLocaleAction extends McpServerUpdateAction {

    /**
     * discriminator value for McpServerSetLocaleAction
     */
    String SET_LOCALE = "setLocale";

    /**
     *  <p>New locale to set. Must be one of the Store's languages, or one of the Project's languages if the Store restricts none.</p>
     * @return locale
     */
    @NotNull
    @JsonProperty("locale")
    public String getLocale();

    /**
     *  <p>New locale to set. Must be one of the Store's languages, or one of the Project's languages if the Store restricts none.</p>
     * @param locale value to be set
     */

    public void setLocale(final String locale);

    /**
     * factory method
     * @return instance of McpServerSetLocaleAction
     */
    public static McpServerSetLocaleAction of() {
        return new McpServerSetLocaleActionImpl();
    }

    /**
     * factory method to create a shallow copy McpServerSetLocaleAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static McpServerSetLocaleAction of(final McpServerSetLocaleAction template) {
        McpServerSetLocaleActionImpl instance = new McpServerSetLocaleActionImpl();
        instance.setLocale(template.getLocale());
        return instance;
    }

    public McpServerSetLocaleAction copyDeep();

    /**
     * factory method to create a deep copy of McpServerSetLocaleAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static McpServerSetLocaleAction deepCopy(@Nullable final McpServerSetLocaleAction template) {
        if (template == null) {
            return null;
        }
        McpServerSetLocaleActionImpl instance = new McpServerSetLocaleActionImpl();
        instance.setLocale(template.getLocale());
        return instance;
    }

    /**
     * builder factory method for McpServerSetLocaleAction
     * @return builder
     */
    public static McpServerSetLocaleActionBuilder builder() {
        return McpServerSetLocaleActionBuilder.of();
    }

    /**
     * create builder for McpServerSetLocaleAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static McpServerSetLocaleActionBuilder builder(final McpServerSetLocaleAction template) {
        return McpServerSetLocaleActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withMcpServerSetLocaleAction(Function<McpServerSetLocaleAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<McpServerSetLocaleAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<McpServerSetLocaleAction>() {
            @Override
            public String toString() {
                return "TypeReference<McpServerSetLocaleAction>";
            }
        };
    }
}
