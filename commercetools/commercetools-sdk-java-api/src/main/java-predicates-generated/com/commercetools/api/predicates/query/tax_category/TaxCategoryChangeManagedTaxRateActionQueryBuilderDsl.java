
package com.commercetools.api.predicates.query.tax_category;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class TaxCategoryChangeManagedTaxRateActionQueryBuilderDsl {
    public TaxCategoryChangeManagedTaxRateActionQueryBuilderDsl() {
    }

    public static TaxCategoryChangeManagedTaxRateActionQueryBuilderDsl of() {
        return new TaxCategoryChangeManagedTaxRateActionQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<TaxCategoryChangeManagedTaxRateActionQueryBuilderDsl> action() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("action")),
            p -> new CombinationQueryPredicate<>(p, TaxCategoryChangeManagedTaxRateActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<TaxCategoryChangeManagedTaxRateActionQueryBuilderDsl> key() {
        return new StringComparisonPredicateBuilder<>(BinaryQueryPredicate.of().left(new ConstantQueryPredicate("key")),
            p -> new CombinationQueryPredicate<>(p, TaxCategoryChangeManagedTaxRateActionQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<TaxCategoryChangeManagedTaxRateActionQueryBuilderDsl> rate(
            Function<com.commercetools.api.predicates.query.tax_category.ManagedTaxRateDraftQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.tax_category.ManagedTaxRateDraftQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(
            ContainerQueryPredicate.of()
                    .parent(ConstantQueryPredicate.of().constant("rate"))
                    .inner(fn.apply(
                        com.commercetools.api.predicates.query.tax_category.ManagedTaxRateDraftQueryBuilderDsl.of())),
            TaxCategoryChangeManagedTaxRateActionQueryBuilderDsl::of);
    }

}
