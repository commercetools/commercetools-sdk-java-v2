
package com.commercetools.api.predicates.query.product;

import com.commercetools.api.predicates.query.*;

public class ProductSetTaxClassActionQueryBuilderDsl {
    public ProductSetTaxClassActionQueryBuilderDsl() {
    }

    public static ProductSetTaxClassActionQueryBuilderDsl of() {
        return new ProductSetTaxClassActionQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<ProductSetTaxClassActionQueryBuilderDsl> action() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("action")),
            p -> new CombinationQueryPredicate<>(p, ProductSetTaxClassActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<ProductSetTaxClassActionQueryBuilderDsl> taxClass() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("taxClass")),
            p -> new CombinationQueryPredicate<>(p, ProductSetTaxClassActionQueryBuilderDsl::of));
    }

}
