
package com.commercetools.api.predicates.query.tax_category;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class TaxClassRatesQueryBuilderDsl {
    public TaxClassRatesQueryBuilderDsl() {
    }

    public static TaxClassRatesQueryBuilderDsl of() {
        return new TaxClassRatesQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<TaxClassRatesQueryBuilderDsl> taxClass() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("taxClass")),
            p -> new CombinationQueryPredicate<>(p, TaxClassRatesQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<TaxClassRatesQueryBuilderDsl> rates(
            Function<com.commercetools.api.predicates.query.tax_category.TaxClassRateQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.tax_category.TaxClassRateQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(ContainerQueryPredicate.of()
                .parent(ConstantQueryPredicate.of().constant("rates"))
                .inner(fn.apply(com.commercetools.api.predicates.query.tax_category.TaxClassRateQueryBuilderDsl.of())),
            TaxClassRatesQueryBuilderDsl::of);
    }

    public CollectionPredicateBuilder<TaxClassRatesQueryBuilderDsl> rates() {
        return new CollectionPredicateBuilder<>(BinaryQueryPredicate.of().left(new ConstantQueryPredicate("rates")),
            p -> new CombinationQueryPredicate<>(p, TaxClassRatesQueryBuilderDsl::of));
    }

}
