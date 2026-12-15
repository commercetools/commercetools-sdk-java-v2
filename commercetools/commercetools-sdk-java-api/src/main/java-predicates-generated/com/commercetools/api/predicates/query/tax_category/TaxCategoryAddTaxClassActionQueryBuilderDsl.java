
package com.commercetools.api.predicates.query.tax_category;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class TaxCategoryAddTaxClassActionQueryBuilderDsl {
    public TaxCategoryAddTaxClassActionQueryBuilderDsl() {
    }

    public static TaxCategoryAddTaxClassActionQueryBuilderDsl of() {
        return new TaxCategoryAddTaxClassActionQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<TaxCategoryAddTaxClassActionQueryBuilderDsl> action() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("action")),
            p -> new CombinationQueryPredicate<>(p, TaxCategoryAddTaxClassActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<TaxCategoryAddTaxClassActionQueryBuilderDsl> taxClass() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("taxClass")),
            p -> new CombinationQueryPredicate<>(p, TaxCategoryAddTaxClassActionQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<TaxCategoryAddTaxClassActionQueryBuilderDsl> rates(
            Function<com.commercetools.api.predicates.query.tax_category.TaxClassRateQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.tax_category.TaxClassRateQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(ContainerQueryPredicate.of()
                .parent(ConstantQueryPredicate.of().constant("rates"))
                .inner(fn.apply(com.commercetools.api.predicates.query.tax_category.TaxClassRateQueryBuilderDsl.of())),
            TaxCategoryAddTaxClassActionQueryBuilderDsl::of);
    }

    public CollectionPredicateBuilder<TaxCategoryAddTaxClassActionQueryBuilderDsl> rates() {
        return new CollectionPredicateBuilder<>(BinaryQueryPredicate.of().left(new ConstantQueryPredicate("rates")),
            p -> new CombinationQueryPredicate<>(p, TaxCategoryAddTaxClassActionQueryBuilderDsl::of));
    }

}
