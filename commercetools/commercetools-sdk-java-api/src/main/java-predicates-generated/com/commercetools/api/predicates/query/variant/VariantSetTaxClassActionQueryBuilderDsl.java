
package com.commercetools.api.predicates.query.variant;

import com.commercetools.api.predicates.query.*;

public class VariantSetTaxClassActionQueryBuilderDsl {
    public VariantSetTaxClassActionQueryBuilderDsl() {
    }

    public static VariantSetTaxClassActionQueryBuilderDsl of() {
        return new VariantSetTaxClassActionQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<VariantSetTaxClassActionQueryBuilderDsl> action() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("action")),
            p -> new CombinationQueryPredicate<>(p, VariantSetTaxClassActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<VariantSetTaxClassActionQueryBuilderDsl> taxClass() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("taxClass")),
            p -> new CombinationQueryPredicate<>(p, VariantSetTaxClassActionQueryBuilderDsl::of));
    }

    public BooleanComparisonPredicateBuilder<VariantSetTaxClassActionQueryBuilderDsl> staged() {
        return new BooleanComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("staged")),
            p -> new CombinationQueryPredicate<>(p, VariantSetTaxClassActionQueryBuilderDsl::of));
    }

}
