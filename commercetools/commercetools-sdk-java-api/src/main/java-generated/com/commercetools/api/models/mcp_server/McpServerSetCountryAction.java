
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
 *  <p>Sets the country that shopper sessions of the MCP Server run against.</p>
 *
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
@io.vrap.rmf.base.client.utils.json.SubType("setCountry")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = McpServerSetCountryActionImpl.class)
public interface McpServerSetCountryAction extends McpServerUpdateAction {

    /**
     * discriminator value for McpServerSetCountryAction
     */
    String SET_COUNTRY = "setCountry";

    /**
     *  <p>New country to set.</p>
     * @return country
     */
    @NotNull
    @JsonProperty("country")
    public String getCountry();

    /**
     *  <p>New country to set.</p>
     * @param country value to be set
     */

    public void setCountry(final String country);

    /**
     * factory method
     * @return instance of McpServerSetCountryAction
     */
    public static McpServerSetCountryAction of() {
        return new McpServerSetCountryActionImpl();
    }

    /**
     * factory method to create a shallow copy McpServerSetCountryAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static McpServerSetCountryAction of(final McpServerSetCountryAction template) {
        McpServerSetCountryActionImpl instance = new McpServerSetCountryActionImpl();
        instance.setCountry(template.getCountry());
        return instance;
    }

    public McpServerSetCountryAction copyDeep();

    /**
     * factory method to create a deep copy of McpServerSetCountryAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static McpServerSetCountryAction deepCopy(@Nullable final McpServerSetCountryAction template) {
        if (template == null) {
            return null;
        }
        McpServerSetCountryActionImpl instance = new McpServerSetCountryActionImpl();
        instance.setCountry(template.getCountry());
        return instance;
    }

    /**
     * builder factory method for McpServerSetCountryAction
     * @return builder
     */
    public static McpServerSetCountryActionBuilder builder() {
        return McpServerSetCountryActionBuilder.of();
    }

    /**
     * create builder for McpServerSetCountryAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static McpServerSetCountryActionBuilder builder(final McpServerSetCountryAction template) {
        return McpServerSetCountryActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withMcpServerSetCountryAction(Function<McpServerSetCountryAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<McpServerSetCountryAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<McpServerSetCountryAction>() {
            @Override
            public String toString() {
                return "TypeReference<McpServerSetCountryAction>";
            }
        };
    }
}
