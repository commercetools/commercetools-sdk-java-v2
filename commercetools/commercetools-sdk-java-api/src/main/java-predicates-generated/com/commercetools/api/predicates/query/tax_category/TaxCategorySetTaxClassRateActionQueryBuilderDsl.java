
package com.commercetools.api.predicates.query.tax_category;

import com.commercetools.api.predicates.query.*;

public class TaxCategorySetTaxClassRateActionQueryBuilderDsl {
    public TaxCategorySetTaxClassRateActionQueryBuilderDsl() {
    }

    public static TaxCategorySetTaxClassRateActionQueryBuilderDsl of() {
        return new TaxCategorySetTaxClassRateActionQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<TaxCategorySetTaxClassRateActionQueryBuilderDsl> action() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("action")),
            p -> new CombinationQueryPredicate<>(p, TaxCategorySetTaxClassRateActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<TaxCategorySetTaxClassRateActionQueryBuilderDsl> taxClass() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("taxClass")),
            p -> new CombinationQueryPredicate<>(p, TaxCategorySetTaxClassRateActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<TaxCategorySetTaxClassRateActionQueryBuilderDsl> country() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("country")),
            p -> new CombinationQueryPredicate<>(p, TaxCategorySetTaxClassRateActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<TaxCategorySetTaxClassRateActionQueryBuilderDsl> state() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("state")),
            p -> new CombinationQueryPredicate<>(p, TaxCategorySetTaxClassRateActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<TaxCategorySetTaxClassRateActionQueryBuilderDsl> managedRate() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("managedRate")),
            p -> new CombinationQueryPredicate<>(p, TaxCategorySetTaxClassRateActionQueryBuilderDsl::of));
    }

}
