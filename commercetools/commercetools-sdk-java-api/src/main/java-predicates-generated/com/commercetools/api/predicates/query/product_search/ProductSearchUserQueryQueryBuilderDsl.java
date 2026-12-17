
package com.commercetools.api.predicates.query.product_search;

import com.commercetools.api.predicates.query.*;

public class ProductSearchUserQueryQueryBuilderDsl {
    public ProductSearchUserQueryQueryBuilderDsl() {
    }

    public static ProductSearchUserQueryQueryBuilderDsl of() {
        return new ProductSearchUserQueryQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<ProductSearchUserQueryQueryBuilderDsl> value() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("value")),
            p -> new CombinationQueryPredicate<>(p, ProductSearchUserQueryQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<ProductSearchUserQueryQueryBuilderDsl> language() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("language")),
            p -> new CombinationQueryPredicate<>(p, ProductSearchUserQueryQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<ProductSearchUserQueryQueryBuilderDsl> mode() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("mode")),
            p -> new CombinationQueryPredicate<>(p, ProductSearchUserQueryQueryBuilderDsl::of));
    }

}
