
package com.commercetools.api.predicates.query.tax_category;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class TaxClassRatesDraftQueryBuilderDsl {
    public TaxClassRatesDraftQueryBuilderDsl() {
    }

    public static TaxClassRatesDraftQueryBuilderDsl of() {
        return new TaxClassRatesDraftQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<TaxClassRatesDraftQueryBuilderDsl> taxClass() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("taxClass")),
            p -> new CombinationQueryPredicate<>(p, TaxClassRatesDraftQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<TaxClassRatesDraftQueryBuilderDsl> rates(
            Function<com.commercetools.api.predicates.query.tax_category.TaxClassRateQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.tax_category.TaxClassRateQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(ContainerQueryPredicate.of()
                .parent(ConstantQueryPredicate.of().constant("rates"))
                .inner(fn.apply(com.commercetools.api.predicates.query.tax_category.TaxClassRateQueryBuilderDsl.of())),
            TaxClassRatesDraftQueryBuilderDsl::of);
    }

    public CollectionPredicateBuilder<TaxClassRatesDraftQueryBuilderDsl> rates() {
        return new CollectionPredicateBuilder<>(BinaryQueryPredicate.of().left(new ConstantQueryPredicate("rates")),
            p -> new CombinationQueryPredicate<>(p, TaxClassRatesDraftQueryBuilderDsl::of));
    }

}
