
package com.commercetools.api.predicates.query.tax_category;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class ManagedTaxRatesDraftQueryBuilderDsl {
    public ManagedTaxRatesDraftQueryBuilderDsl() {
    }

    public static ManagedTaxRatesDraftQueryBuilderDsl of() {
        return new ManagedTaxRatesDraftQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<ManagedTaxRatesDraftQueryBuilderDsl> key() {
        return new StringComparisonPredicateBuilder<>(BinaryQueryPredicate.of().left(new ConstantQueryPredicate("key")),
            p -> new CombinationQueryPredicate<>(p, ManagedTaxRatesDraftQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<ManagedTaxRatesDraftQueryBuilderDsl> rates(
            Function<com.commercetools.api.predicates.query.tax_category.ManagedTaxRateDraftQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.tax_category.ManagedTaxRateDraftQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(
            ContainerQueryPredicate.of()
                    .parent(ConstantQueryPredicate.of().constant("rates"))
                    .inner(fn.apply(
                        com.commercetools.api.predicates.query.tax_category.ManagedTaxRateDraftQueryBuilderDsl.of())),
            ManagedTaxRatesDraftQueryBuilderDsl::of);
    }

    public CollectionPredicateBuilder<ManagedTaxRatesDraftQueryBuilderDsl> rates() {
        return new CollectionPredicateBuilder<>(BinaryQueryPredicate.of().left(new ConstantQueryPredicate("rates")),
            p -> new CombinationQueryPredicate<>(p, ManagedTaxRatesDraftQueryBuilderDsl::of));
    }

}
