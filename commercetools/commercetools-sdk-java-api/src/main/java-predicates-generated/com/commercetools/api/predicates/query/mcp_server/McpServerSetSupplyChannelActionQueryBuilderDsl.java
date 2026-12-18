
package com.commercetools.api.predicates.query.mcp_server;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class McpServerSetSupplyChannelActionQueryBuilderDsl {
    public McpServerSetSupplyChannelActionQueryBuilderDsl() {
    }

    public static McpServerSetSupplyChannelActionQueryBuilderDsl of() {
        return new McpServerSetSupplyChannelActionQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<McpServerSetSupplyChannelActionQueryBuilderDsl> action() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("action")),
            p -> new CombinationQueryPredicate<>(p, McpServerSetSupplyChannelActionQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<McpServerSetSupplyChannelActionQueryBuilderDsl> supplyChannel(
            Function<com.commercetools.api.predicates.query.channel.ChannelReferenceQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.channel.ChannelReferenceQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(ContainerQueryPredicate.of()
                .parent(ConstantQueryPredicate.of().constant("supplyChannel"))
                .inner(fn.apply(com.commercetools.api.predicates.query.channel.ChannelReferenceQueryBuilderDsl.of())),
            McpServerSetSupplyChannelActionQueryBuilderDsl::of);
    }

}
