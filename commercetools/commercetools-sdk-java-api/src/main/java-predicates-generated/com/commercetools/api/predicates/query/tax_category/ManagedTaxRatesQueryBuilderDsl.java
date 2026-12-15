
package com.commercetools.api.predicates.query.tax_category;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class ManagedTaxRatesQueryBuilderDsl {
    public ManagedTaxRatesQueryBuilderDsl() {
    }

    public static ManagedTaxRatesQueryBuilderDsl of() {
        return new ManagedTaxRatesQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<ManagedTaxRatesQueryBuilderDsl> key() {
        return new StringComparisonPredicateBuilder<>(BinaryQueryPredicate.of().left(new ConstantQueryPredicate("key")),
            p -> new CombinationQueryPredicate<>(p, ManagedTaxRatesQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<ManagedTaxRatesQueryBuilderDsl> rates(
            Function<com.commercetools.api.predicates.query.tax_category.TaxRateQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.tax_category.TaxRateQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(
            ContainerQueryPredicate.of()
                    .parent(ConstantQueryPredicate.of().constant("rates"))
                    .inner(fn.apply(com.commercetools.api.predicates.query.tax_category.TaxRateQueryBuilderDsl.of())),
            ManagedTaxRatesQueryBuilderDsl::of);
    }

    public CollectionPredicateBuilder<ManagedTaxRatesQueryBuilderDsl> rates() {
        return new CollectionPredicateBuilder<>(BinaryQueryPredicate.of().left(new ConstantQueryPredicate("rates")),
            p -> new CombinationQueryPredicate<>(p, ManagedTaxRatesQueryBuilderDsl::of));
    }

}
