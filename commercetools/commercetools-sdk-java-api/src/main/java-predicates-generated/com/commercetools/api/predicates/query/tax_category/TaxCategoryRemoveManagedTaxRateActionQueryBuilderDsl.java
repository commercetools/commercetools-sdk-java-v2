
package com.commercetools.api.predicates.query.tax_category;

import com.commercetools.api.predicates.query.*;

public class TaxCategoryRemoveManagedTaxRateActionQueryBuilderDsl {
    public TaxCategoryRemoveManagedTaxRateActionQueryBuilderDsl() {
    }

    public static TaxCategoryRemoveManagedTaxRateActionQueryBuilderDsl of() {
        return new TaxCategoryRemoveManagedTaxRateActionQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<TaxCategoryRemoveManagedTaxRateActionQueryBuilderDsl> action() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("action")),
            p -> new CombinationQueryPredicate<>(p, TaxCategoryRemoveManagedTaxRateActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<TaxCategoryRemoveManagedTaxRateActionQueryBuilderDsl> key() {
        return new StringComparisonPredicateBuilder<>(BinaryQueryPredicate.of().left(new ConstantQueryPredicate("key")),
            p -> new CombinationQueryPredicate<>(p, TaxCategoryRemoveManagedTaxRateActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<TaxCategoryRemoveManagedTaxRateActionQueryBuilderDsl> country() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("country")),
            p -> new CombinationQueryPredicate<>(p, TaxCategoryRemoveManagedTaxRateActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<TaxCategoryRemoveManagedTaxRateActionQueryBuilderDsl> state() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("state")),
            p -> new CombinationQueryPredicate<>(p, TaxCategoryRemoveManagedTaxRateActionQueryBuilderDsl::of));
    }

}
