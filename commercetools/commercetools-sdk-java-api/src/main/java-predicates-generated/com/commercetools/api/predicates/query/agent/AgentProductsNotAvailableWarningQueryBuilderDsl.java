
package com.commercetools.api.predicates.query.agent;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class AgentProductsNotAvailableWarningQueryBuilderDsl {
    public AgentProductsNotAvailableWarningQueryBuilderDsl() {
    }

    public static AgentProductsNotAvailableWarningQueryBuilderDsl of() {
        return new AgentProductsNotAvailableWarningQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<AgentProductsNotAvailableWarningQueryBuilderDsl> code() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("code")),
            p -> new CombinationQueryPredicate<>(p, AgentProductsNotAvailableWarningQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<AgentProductsNotAvailableWarningQueryBuilderDsl> message() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("message")),
            p -> new CombinationQueryPredicate<>(p, AgentProductsNotAvailableWarningQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<AgentProductsNotAvailableWarningQueryBuilderDsl> unavailableProducts(
            Function<com.commercetools.api.predicates.query.agent.AgentUnavailableProductQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.agent.AgentUnavailableProductQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(
            ContainerQueryPredicate.of()
                    .parent(ConstantQueryPredicate.of().constant("unavailableProducts"))
                    .inner(fn.apply(
                        com.commercetools.api.predicates.query.agent.AgentUnavailableProductQueryBuilderDsl.of())),
            AgentProductsNotAvailableWarningQueryBuilderDsl::of);
    }

    public CollectionPredicateBuilder<AgentProductsNotAvailableWarningQueryBuilderDsl> unavailableProducts() {
        return new CollectionPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("unavailableProducts")),
            p -> new CombinationQueryPredicate<>(p, AgentProductsNotAvailableWarningQueryBuilderDsl::of));
    }

}
