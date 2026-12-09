
package com.commercetools.api.predicates.query.error;

import com.commercetools.api.predicates.query.*;

public class GraphQLLanguageNotConfiguredErrorQueryBuilderDsl {
    public GraphQLLanguageNotConfiguredErrorQueryBuilderDsl() {
    }

    public static GraphQLLanguageNotConfiguredErrorQueryBuilderDsl of() {
        return new GraphQLLanguageNotConfiguredErrorQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<GraphQLLanguageNotConfiguredErrorQueryBuilderDsl> code() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("code")),
            p -> new CombinationQueryPredicate<>(p, GraphQLLanguageNotConfiguredErrorQueryBuilderDsl::of));
    }

}
