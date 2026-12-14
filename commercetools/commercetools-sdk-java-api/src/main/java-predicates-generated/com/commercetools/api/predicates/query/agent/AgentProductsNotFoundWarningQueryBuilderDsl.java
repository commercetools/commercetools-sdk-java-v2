
package com.commercetools.api.predicates.query.agent;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class AgentProductsNotFoundWarningQueryBuilderDsl {
    public AgentProductsNotFoundWarningQueryBuilderDsl() {
    }

    public static AgentProductsNotFoundWarningQueryBuilderDsl of() {
        return new AgentProductsNotFoundWarningQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<AgentProductsNotFoundWarningQueryBuilderDsl> code() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("code")),
            p -> new CombinationQueryPredicate<>(p, AgentProductsNotFoundWarningQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<AgentProductsNotFoundWarningQueryBuilderDsl> message() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("message")),
            p -> new CombinationQueryPredicate<>(p, AgentProductsNotFoundWarningQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<AgentProductsNotFoundWarningQueryBuilderDsl> unresolvedProducts(
            Function<com.commercetools.api.predicates.query.agent.AgentUnresolvedProductQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.agent.AgentUnresolvedProductQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(
            ContainerQueryPredicate.of()
                    .parent(ConstantQueryPredicate.of().constant("unresolvedProducts"))
                    .inner(fn.apply(
                        com.commercetools.api.predicates.query.agent.AgentUnresolvedProductQueryBuilderDsl.of())),
            AgentProductsNotFoundWarningQueryBuilderDsl::of);
    }

    public CollectionPredicateBuilder<AgentProductsNotFoundWarningQueryBuilderDsl> unresolvedProducts() {
        return new CollectionPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("unresolvedProducts")),
            p -> new CombinationQueryPredicate<>(p, AgentProductsNotFoundWarningQueryBuilderDsl::of));
    }

}
