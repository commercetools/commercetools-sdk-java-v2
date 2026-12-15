
package com.commercetools.api.predicates.query.tax_category;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class TaxCategoryAddManagedTaxRateActionQueryBuilderDsl {
    public TaxCategoryAddManagedTaxRateActionQueryBuilderDsl() {
    }

    public static TaxCategoryAddManagedTaxRateActionQueryBuilderDsl of() {
        return new TaxCategoryAddManagedTaxRateActionQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<TaxCategoryAddManagedTaxRateActionQueryBuilderDsl> action() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("action")),
            p -> new CombinationQueryPredicate<>(p, TaxCategoryAddManagedTaxRateActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<TaxCategoryAddManagedTaxRateActionQueryBuilderDsl> key() {
        return new StringComparisonPredicateBuilder<>(BinaryQueryPredicate.of().left(new ConstantQueryPredicate("key")),
            p -> new CombinationQueryPredicate<>(p, TaxCategoryAddManagedTaxRateActionQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<TaxCategoryAddManagedTaxRateActionQueryBuilderDsl> rate(
            Function<com.commercetools.api.predicates.query.tax_category.ManagedTaxRateDraftQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.tax_category.ManagedTaxRateDraftQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(
            ContainerQueryPredicate.of()
                    .parent(ConstantQueryPredicate.of().constant("rate"))
                    .inner(fn.apply(
                        com.commercetools.api.predicates.query.tax_category.ManagedTaxRateDraftQueryBuilderDsl.of())),
            TaxCategoryAddManagedTaxRateActionQueryBuilderDsl::of);
    }

}
