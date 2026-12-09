
package com.commercetools.api.predicates.query.agent;

import com.commercetools.api.predicates.query.*;

public class AgentUnavailableProductQueryBuilderDsl {
    public AgentUnavailableProductQueryBuilderDsl() {
    }

    public static AgentUnavailableProductQueryBuilderDsl of() {
        return new AgentUnavailableProductQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<AgentUnavailableProductQueryBuilderDsl> sku() {
        return new StringComparisonPredicateBuilder<>(BinaryQueryPredicate.of().left(new ConstantQueryPredicate("sku")),
            p -> new CombinationQueryPredicate<>(p, AgentUnavailableProductQueryBuilderDsl::of));
    }

    public StringCollectionPredicateBuilder<AgentUnavailableProductQueryBuilderDsl> products() {
        return new StringCollectionPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("products")),
            p -> new CombinationQueryPredicate<>(p, AgentUnavailableProductQueryBuilderDsl::of));
    }

}
