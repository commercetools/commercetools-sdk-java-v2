
package com.commercetools.api.predicates.query.mcp_server;

import com.commercetools.api.predicates.query.*;

public class McpServerSetInventoryModeActionQueryBuilderDsl {
    public McpServerSetInventoryModeActionQueryBuilderDsl() {
    }

    public static McpServerSetInventoryModeActionQueryBuilderDsl of() {
        return new McpServerSetInventoryModeActionQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<McpServerSetInventoryModeActionQueryBuilderDsl> action() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("action")),
            p -> new CombinationQueryPredicate<>(p, McpServerSetInventoryModeActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<McpServerSetInventoryModeActionQueryBuilderDsl> inventoryMode() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("inventoryMode")),
            p -> new CombinationQueryPredicate<>(p, McpServerSetInventoryModeActionQueryBuilderDsl::of));
    }

}
