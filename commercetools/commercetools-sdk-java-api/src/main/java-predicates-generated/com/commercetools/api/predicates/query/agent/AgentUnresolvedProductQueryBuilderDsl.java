
package com.commercetools.api.predicates.query.agent;

import com.commercetools.api.predicates.query.*;

public class AgentUnresolvedProductQueryBuilderDsl {
    public AgentUnresolvedProductQueryBuilderDsl() {
    }

    public static AgentUnresolvedProductQueryBuilderDsl of() {
        return new AgentUnresolvedProductQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<AgentUnresolvedProductQueryBuilderDsl> product() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("product")),
            p -> new CombinationQueryPredicate<>(p, AgentUnresolvedProductQueryBuilderDsl::of));
    }

    public StringCollectionPredicateBuilder<AgentUnresolvedProductQueryBuilderDsl> identifiers() {
        return new StringCollectionPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("identifiers")),
            p -> new CombinationQueryPredicate<>(p, AgentUnresolvedProductQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<AgentUnresolvedProductQueryBuilderDsl> reason() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("reason")),
            p -> new CombinationQueryPredicate<>(p, AgentUnresolvedProductQueryBuilderDsl::of));
    }

}
