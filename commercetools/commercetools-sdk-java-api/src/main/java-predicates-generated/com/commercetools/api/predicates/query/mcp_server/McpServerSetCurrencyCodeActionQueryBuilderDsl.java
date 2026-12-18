
package com.commercetools.api.predicates.query.mcp_server;

import com.commercetools.api.predicates.query.*;

public class McpServerSetCurrencyCodeActionQueryBuilderDsl {
    public McpServerSetCurrencyCodeActionQueryBuilderDsl() {
    }

    public static McpServerSetCurrencyCodeActionQueryBuilderDsl of() {
        return new McpServerSetCurrencyCodeActionQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<McpServerSetCurrencyCodeActionQueryBuilderDsl> action() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("action")),
            p -> new CombinationQueryPredicate<>(p, McpServerSetCurrencyCodeActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<McpServerSetCurrencyCodeActionQueryBuilderDsl> currencyCode() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("currencyCode")),
            p -> new CombinationQueryPredicate<>(p, McpServerSetCurrencyCodeActionQueryBuilderDsl::of));
    }

}
