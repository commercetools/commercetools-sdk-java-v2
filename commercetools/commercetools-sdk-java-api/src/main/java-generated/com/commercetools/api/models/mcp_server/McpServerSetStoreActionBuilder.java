
package com.commercetools.api.models.mcp_server;

import java.util.*;
import java.util.function.Function;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * McpServerSetStoreActionBuilder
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
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class McpServerSetStoreActionBuilder implements Builder<McpServerSetStoreAction> {

    private com.commercetools.api.models.store.StoreKeyReference store;

    /**
     *  <p>New Store to set. Must reference an existing Store in the Project.</p>
     * @param builder function to build the store value
     * @return Builder
     */

    public McpServerSetStoreActionBuilder store(
            Function<com.commercetools.api.models.store.StoreKeyReferenceBuilder, com.commercetools.api.models.store.StoreKeyReferenceBuilder> builder) {
        this.store = builder.apply(com.commercetools.api.models.store.StoreKeyReferenceBuilder.of()).build();
        return this;
    }

    /**
     *  <p>New Store to set. Must reference an existing Store in the Project.</p>
     * @param builder function to build the store value
     * @return Builder
     */

    public McpServerSetStoreActionBuilder withStore(
            Function<com.commercetools.api.models.store.StoreKeyReferenceBuilder, com.commercetools.api.models.store.StoreKeyReference> builder) {
        this.store = builder.apply(com.commercetools.api.models.store.StoreKeyReferenceBuilder.of());
        return this;
    }

    /**
     *  <p>New Store to set. Must reference an existing Store in the Project.</p>
     * @param store value to be set
     * @return Builder
     */

    public McpServerSetStoreActionBuilder store(final com.commercetools.api.models.store.StoreKeyReference store) {
        this.store = store;
        return this;
    }

    /**
     *  <p>New Store to set. Must reference an existing Store in the Project.</p>
     * @return store
     */

    public com.commercetools.api.models.store.StoreKeyReference getStore() {
        return this.store;
    }

    /**
     * builds McpServerSetStoreAction with checking for non-null required values
     * @return McpServerSetStoreAction
     */
    public McpServerSetStoreAction build() {
        Objects.requireNonNull(store, McpServerSetStoreAction.class + ": store is missing");
        return new McpServerSetStoreActionImpl(store);
    }

    /**
     * builds McpServerSetStoreAction without checking for non-null required values
     * @return McpServerSetStoreAction
     */
    public McpServerSetStoreAction buildUnchecked() {
        return new McpServerSetStoreActionImpl(store);
    }

    /**
     * factory method for an instance of McpServerSetStoreActionBuilder
     * @return builder
     */
    public static McpServerSetStoreActionBuilder of() {
        return new McpServerSetStoreActionBuilder();
    }

    /**
     * create builder for McpServerSetStoreAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static McpServerSetStoreActionBuilder of(final McpServerSetStoreAction template) {
        McpServerSetStoreActionBuilder builder = new McpServerSetStoreActionBuilder();
        builder.store = template.getStore();
        return builder;
    }

}
