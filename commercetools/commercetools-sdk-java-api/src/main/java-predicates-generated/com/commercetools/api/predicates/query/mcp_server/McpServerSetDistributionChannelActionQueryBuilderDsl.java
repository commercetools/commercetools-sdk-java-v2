
package com.commercetools.api.predicates.query.mcp_server;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class McpServerSetDistributionChannelActionQueryBuilderDsl {
    public McpServerSetDistributionChannelActionQueryBuilderDsl() {
    }

    public static McpServerSetDistributionChannelActionQueryBuilderDsl of() {
        return new McpServerSetDistributionChannelActionQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<McpServerSetDistributionChannelActionQueryBuilderDsl> action() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("action")),
            p -> new CombinationQueryPredicate<>(p, McpServerSetDistributionChannelActionQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<McpServerSetDistributionChannelActionQueryBuilderDsl> distributionChannel(
            Function<com.commercetools.api.predicates.query.channel.ChannelReferenceQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.channel.ChannelReferenceQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(ContainerQueryPredicate.of()
                .parent(ConstantQueryPredicate.of().constant("distributionChannel"))
                .inner(fn.apply(com.commercetools.api.predicates.query.channel.ChannelReferenceQueryBuilderDsl.of())),
            McpServerSetDistributionChannelActionQueryBuilderDsl::of);
    }

}
