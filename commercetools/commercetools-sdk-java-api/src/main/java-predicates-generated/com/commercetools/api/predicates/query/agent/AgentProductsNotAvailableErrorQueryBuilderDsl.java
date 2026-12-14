
package com.commercetools.api.predicates.query.agent;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class AgentProductsNotAvailableErrorQueryBuilderDsl {
    public AgentProductsNotAvailableErrorQueryBuilderDsl() {
    }

    public static AgentProductsNotAvailableErrorQueryBuilderDsl of() {
        return new AgentProductsNotAvailableErrorQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<AgentProductsNotAvailableErrorQueryBuilderDsl> code() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("code")),
            p -> new CombinationQueryPredicate<>(p, AgentProductsNotAvailableErrorQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<AgentProductsNotAvailableErrorQueryBuilderDsl> message() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("message")),
            p -> new CombinationQueryPredicate<>(p, AgentProductsNotAvailableErrorQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<AgentProductsNotAvailableErrorQueryBuilderDsl> unavailableProducts(
            Function<com.commercetools.api.predicates.query.agent.AgentUnavailableProductQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.agent.AgentUnavailableProductQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(
            ContainerQueryPredicate.of()
                    .parent(ConstantQueryPredicate.of().constant("unavailableProducts"))
                    .inner(fn.apply(
                        com.commercetools.api.predicates.query.agent.AgentUnavailableProductQueryBuilderDsl.of())),
            AgentProductsNotAvailableErrorQueryBuilderDsl::of);
    }

    public CollectionPredicateBuilder<AgentProductsNotAvailableErrorQueryBuilderDsl> unavailableProducts() {
        return new CollectionPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("unavailableProducts")),
            p -> new CombinationQueryPredicate<>(p, AgentProductsNotAvailableErrorQueryBuilderDsl::of));
    }

}
