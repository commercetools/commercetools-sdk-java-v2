
package com.commercetools.api.predicates.query.agent;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class AgentProductsNotFoundErrorQueryBuilderDsl {
    public AgentProductsNotFoundErrorQueryBuilderDsl() {
    }

    public static AgentProductsNotFoundErrorQueryBuilderDsl of() {
        return new AgentProductsNotFoundErrorQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<AgentProductsNotFoundErrorQueryBuilderDsl> code() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("code")),
            p -> new CombinationQueryPredicate<>(p, AgentProductsNotFoundErrorQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<AgentProductsNotFoundErrorQueryBuilderDsl> message() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("message")),
            p -> new CombinationQueryPredicate<>(p, AgentProductsNotFoundErrorQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<AgentProductsNotFoundErrorQueryBuilderDsl> unresolvedProducts(
            Function<com.commercetools.api.predicates.query.agent.AgentUnresolvedProductQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.agent.AgentUnresolvedProductQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(
            ContainerQueryPredicate.of()
                    .parent(ConstantQueryPredicate.of().constant("unresolvedProducts"))
                    .inner(fn.apply(
                        com.commercetools.api.predicates.query.agent.AgentUnresolvedProductQueryBuilderDsl.of())),
            AgentProductsNotFoundErrorQueryBuilderDsl::of);
    }

    public CollectionPredicateBuilder<AgentProductsNotFoundErrorQueryBuilderDsl> unresolvedProducts() {
        return new CollectionPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("unresolvedProducts")),
            p -> new CombinationQueryPredicate<>(p, AgentProductsNotFoundErrorQueryBuilderDsl::of));
    }

}
