
package com.commercetools.api.models.mcp_server;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.commercetools.api.models.store.StoreKeyReference;
import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>Sets the Store that shopper sessions of the MCP Server are scoped to.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     McpServerSetStoreAction mcpServerSetStoreAction = McpServerSetStoreAction.builder()
 *             .store(storeBuilder -> storeBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("setStore")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = McpServerSetStoreActionImpl.class)
public interface McpServerSetStoreAction extends McpServerUpdateAction {

    /**
     * discriminator value for McpServerSetStoreAction
     */
    String SET_STORE = "setStore";

    /**
     *  <p>New Store to set. Must reference an existing Store in the Project.</p>
     * @return store
     */
    @NotNull
    @Valid
    @JsonProperty("store")
    public StoreKeyReference getStore();

    /**
     *  <p>New Store to set. Must reference an existing Store in the Project.</p>
     * @param store value to be set
     */

    public void setStore(final StoreKeyReference store);

    /**
     * factory method
     * @return instance of McpServerSetStoreAction
     */
    public static McpServerSetStoreAction of() {
        return new McpServerSetStoreActionImpl();
    }

    /**
     * factory method to create a shallow copy McpServerSetStoreAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static McpServerSetStoreAction of(final McpServerSetStoreAction template) {
        McpServerSetStoreActionImpl instance = new McpServerSetStoreActionImpl();
        instance.setStore(template.getStore());
        return instance;
    }

    public McpServerSetStoreAction copyDeep();

    /**
     * factory method to create a deep copy of McpServerSetStoreAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static McpServerSetStoreAction deepCopy(@Nullable final McpServerSetStoreAction template) {
        if (template == null) {
            return null;
        }
        McpServerSetStoreActionImpl instance = new McpServerSetStoreActionImpl();
        instance.setStore(com.commercetools.api.models.store.StoreKeyReference.deepCopy(template.getStore()));
        return instance;
    }

    /**
     * builder factory method for McpServerSetStoreAction
     * @return builder
     */
    public static McpServerSetStoreActionBuilder builder() {
        return McpServerSetStoreActionBuilder.of();
    }

    /**
     * create builder for McpServerSetStoreAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static McpServerSetStoreActionBuilder builder(final McpServerSetStoreAction template) {
        return McpServerSetStoreActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withMcpServerSetStoreAction(Function<McpServerSetStoreAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<McpServerSetStoreAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<McpServerSetStoreAction>() {
            @Override
            public String toString() {
                return "TypeReference<McpServerSetStoreAction>";
            }
        };
    }
}
