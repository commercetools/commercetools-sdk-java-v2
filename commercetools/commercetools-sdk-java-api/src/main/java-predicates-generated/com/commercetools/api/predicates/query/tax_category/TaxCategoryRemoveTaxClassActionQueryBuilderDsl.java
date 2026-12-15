
package com.commercetools.api.predicates.query.tax_category;

import com.commercetools.api.predicates.query.*;

public class TaxCategoryRemoveTaxClassActionQueryBuilderDsl {
    public TaxCategoryRemoveTaxClassActionQueryBuilderDsl() {
    }

    public static TaxCategoryRemoveTaxClassActionQueryBuilderDsl of() {
        return new TaxCategoryRemoveTaxClassActionQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<TaxCategoryRemoveTaxClassActionQueryBuilderDsl> action() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("action")),
            p -> new CombinationQueryPredicate<>(p, TaxCategoryRemoveTaxClassActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<TaxCategoryRemoveTaxClassActionQueryBuilderDsl> taxClass() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("taxClass")),
            p -> new CombinationQueryPredicate<>(p, TaxCategoryRemoveTaxClassActionQueryBuilderDsl::of));
    }

}
