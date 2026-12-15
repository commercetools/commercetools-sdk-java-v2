
package com.commercetools.api.predicates.query.tax_category;

import com.commercetools.api.predicates.query.*;

public class TaxCategoryRemoveTaxClassRateActionQueryBuilderDsl {
    public TaxCategoryRemoveTaxClassRateActionQueryBuilderDsl() {
    }

    public static TaxCategoryRemoveTaxClassRateActionQueryBuilderDsl of() {
        return new TaxCategoryRemoveTaxClassRateActionQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<TaxCategoryRemoveTaxClassRateActionQueryBuilderDsl> action() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("action")),
            p -> new CombinationQueryPredicate<>(p, TaxCategoryRemoveTaxClassRateActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<TaxCategoryRemoveTaxClassRateActionQueryBuilderDsl> taxClass() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("taxClass")),
            p -> new CombinationQueryPredicate<>(p, TaxCategoryRemoveTaxClassRateActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<TaxCategoryRemoveTaxClassRateActionQueryBuilderDsl> country() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("country")),
            p -> new CombinationQueryPredicate<>(p, TaxCategoryRemoveTaxClassRateActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<TaxCategoryRemoveTaxClassRateActionQueryBuilderDsl> state() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("state")),
            p -> new CombinationQueryPredicate<>(p, TaxCategoryRemoveTaxClassRateActionQueryBuilderDsl::of));
    }

}
