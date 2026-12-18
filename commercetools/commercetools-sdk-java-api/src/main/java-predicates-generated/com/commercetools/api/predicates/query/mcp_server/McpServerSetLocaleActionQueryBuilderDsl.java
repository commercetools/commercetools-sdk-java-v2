
package com.commercetools.api.predicates.query.mcp_server;

import com.commercetools.api.predicates.query.*;

public class McpServerSetLocaleActionQueryBuilderDsl {
    public McpServerSetLocaleActionQueryBuilderDsl() {
    }

    public static McpServerSetLocaleActionQueryBuilderDsl of() {
        return new McpServerSetLocaleActionQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<McpServerSetLocaleActionQueryBuilderDsl> action() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("action")),
            p -> new CombinationQueryPredicate<>(p, McpServerSetLocaleActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<McpServerSetLocaleActionQueryBuilderDsl> locale() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("locale")),
            p -> new CombinationQueryPredicate<>(p, McpServerSetLocaleActionQueryBuilderDsl::of));
    }

}
