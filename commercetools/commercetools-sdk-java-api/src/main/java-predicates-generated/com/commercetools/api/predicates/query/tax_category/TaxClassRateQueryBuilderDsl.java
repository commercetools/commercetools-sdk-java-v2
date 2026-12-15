
package com.commercetools.api.predicates.query.tax_category;

import com.commercetools.api.predicates.query.*;

public class TaxClassRateQueryBuilderDsl {
    public TaxClassRateQueryBuilderDsl() {
    }

    public static TaxClassRateQueryBuilderDsl of() {
        return new TaxClassRateQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<TaxClassRateQueryBuilderDsl> country() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("country")),
            p -> new CombinationQueryPredicate<>(p, TaxClassRateQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<TaxClassRateQueryBuilderDsl> state() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("state")),
            p -> new CombinationQueryPredicate<>(p, TaxClassRateQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<TaxClassRateQueryBuilderDsl> managedRate() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("managedRate")),
            p -> new CombinationQueryPredicate<>(p, TaxClassRateQueryBuilderDsl::of));
    }

}
