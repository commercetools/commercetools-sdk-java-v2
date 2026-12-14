
package com.commercetools.api.predicates.query.error;

import com.commercetools.api.predicates.query.*;

public class SearchFeatureNotEnabledErrorQueryBuilderDsl {
    public SearchFeatureNotEnabledErrorQueryBuilderDsl() {
    }

    public static SearchFeatureNotEnabledErrorQueryBuilderDsl of() {
        return new SearchFeatureNotEnabledErrorQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<SearchFeatureNotEnabledErrorQueryBuilderDsl> code() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("code")),
            p -> new CombinationQueryPredicate<>(p, SearchFeatureNotEnabledErrorQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<SearchFeatureNotEnabledErrorQueryBuilderDsl> message() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("message")),
            p -> new CombinationQueryPredicate<>(p, SearchFeatureNotEnabledErrorQueryBuilderDsl::of));
    }

}
