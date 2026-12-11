
package com.commercetools.api.predicates.query.error;

import com.commercetools.api.predicates.query.*;

public class GraphQLSearchFeatureNotEnabledErrorQueryBuilderDsl {
    public GraphQLSearchFeatureNotEnabledErrorQueryBuilderDsl() {
    }

    public static GraphQLSearchFeatureNotEnabledErrorQueryBuilderDsl of() {
        return new GraphQLSearchFeatureNotEnabledErrorQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<GraphQLSearchFeatureNotEnabledErrorQueryBuilderDsl> code() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("code")),
            p -> new CombinationQueryPredicate<>(p, GraphQLSearchFeatureNotEnabledErrorQueryBuilderDsl::of));
    }

}
