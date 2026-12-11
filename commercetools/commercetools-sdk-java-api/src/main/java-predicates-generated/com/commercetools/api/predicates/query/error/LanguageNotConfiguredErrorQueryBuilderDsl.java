
package com.commercetools.api.predicates.query.error;

import com.commercetools.api.predicates.query.*;

public class LanguageNotConfiguredErrorQueryBuilderDsl {
    public LanguageNotConfiguredErrorQueryBuilderDsl() {
    }

    public static LanguageNotConfiguredErrorQueryBuilderDsl of() {
        return new LanguageNotConfiguredErrorQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<LanguageNotConfiguredErrorQueryBuilderDsl> code() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("code")),
            p -> new CombinationQueryPredicate<>(p, LanguageNotConfiguredErrorQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<LanguageNotConfiguredErrorQueryBuilderDsl> message() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("message")),
            p -> new CombinationQueryPredicate<>(p, LanguageNotConfiguredErrorQueryBuilderDsl::of));
    }

}
