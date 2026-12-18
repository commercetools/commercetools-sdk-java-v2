
package com.commercetools.api.predicates.query.mcp_server;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class McpServerSetStoreActionQueryBuilderDsl {
    public McpServerSetStoreActionQueryBuilderDsl() {
    }

    public static McpServerSetStoreActionQueryBuilderDsl of() {
        return new McpServerSetStoreActionQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<McpServerSetStoreActionQueryBuilderDsl> action() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("action")),
            p -> new CombinationQueryPredicate<>(p, McpServerSetStoreActionQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<McpServerSetStoreActionQueryBuilderDsl> store(
            Function<com.commercetools.api.predicates.query.store.StoreKeyReferenceQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.store.StoreKeyReferenceQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(ContainerQueryPredicate.of()
                .parent(ConstantQueryPredicate.of().constant("store"))
                .inner(fn.apply(com.commercetools.api.predicates.query.store.StoreKeyReferenceQueryBuilderDsl.of())),
            McpServerSetStoreActionQueryBuilderDsl::of);
    }

}
