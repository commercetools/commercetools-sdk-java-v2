
package com.commercetools.api.predicates.query.product_discount;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class ProductDiscountValueFixedQueryBuilderDsl {
    public ProductDiscountValueFixedQueryBuilderDsl() {
    }

    public static ProductDiscountValueFixedQueryBuilderDsl of() {
        return new ProductDiscountValueFixedQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<ProductDiscountValueFixedQueryBuilderDsl> type() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("type")),
            p -> new CombinationQueryPredicate<>(p, ProductDiscountValueFixedQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<ProductDiscountValueFixedQueryBuilderDsl> money(
            Function<com.commercetools.api.predicates.query.common.TypedMoneyQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.common.TypedMoneyQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(
            ContainerQueryPredicate.of()
                    .parent(ConstantQueryPredicate.of().constant("money"))
                    .inner(fn.apply(com.commercetools.api.predicates.query.common.TypedMoneyQueryBuilderDsl.of())),
            ProductDiscountValueFixedQueryBuilderDsl::of);
    }

    public CollectionPredicateBuilder<ProductDiscountValueFixedQueryBuilderDsl> money() {
        return new CollectionPredicateBuilder<>(BinaryQueryPredicate.of().left(new ConstantQueryPredicate("money")),
            p -> new CombinationQueryPredicate<>(p, ProductDiscountValueFixedQueryBuilderDsl::of));
    }

}
