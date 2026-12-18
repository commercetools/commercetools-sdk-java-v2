
package com.commercetools.api.predicates.query.mcp_server;

import com.commercetools.api.predicates.query.*;

public class McpServerSetRequireStockForChannelActionQueryBuilderDsl {
    public McpServerSetRequireStockForChannelActionQueryBuilderDsl() {
    }

    public static McpServerSetRequireStockForChannelActionQueryBuilderDsl of() {
        return new McpServerSetRequireStockForChannelActionQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<McpServerSetRequireStockForChannelActionQueryBuilderDsl> action() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("action")),
            p -> new CombinationQueryPredicate<>(p, McpServerSetRequireStockForChannelActionQueryBuilderDsl::of));
    }

    public BooleanComparisonPredicateBuilder<McpServerSetRequireStockForChannelActionQueryBuilderDsl> requireStockForChannel() {
        return new BooleanComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("requireStockForChannel")),
            p -> new CombinationQueryPredicate<>(p, McpServerSetRequireStockForChannelActionQueryBuilderDsl::of));
    }

}
