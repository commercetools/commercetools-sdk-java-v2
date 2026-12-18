
package com.commercetools.api.predicates.query.mcp_server;

import com.commercetools.api.predicates.query.*;

public class McpServerSetCountryActionQueryBuilderDsl {
    public McpServerSetCountryActionQueryBuilderDsl() {
    }

    public static McpServerSetCountryActionQueryBuilderDsl of() {
        return new McpServerSetCountryActionQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<McpServerSetCountryActionQueryBuilderDsl> action() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("action")),
            p -> new CombinationQueryPredicate<>(p, McpServerSetCountryActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<McpServerSetCountryActionQueryBuilderDsl> country() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("country")),
            p -> new CombinationQueryPredicate<>(p, McpServerSetCountryActionQueryBuilderDsl::of));
    }

}
