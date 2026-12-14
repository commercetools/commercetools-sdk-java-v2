
package com.commercetools.api.predicates.query.product_discount;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class ProductDiscountValueFixedDraftQueryBuilderDsl {
    public ProductDiscountValueFixedDraftQueryBuilderDsl() {
    }

    public static ProductDiscountValueFixedDraftQueryBuilderDsl of() {
        return new ProductDiscountValueFixedDraftQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<ProductDiscountValueFixedDraftQueryBuilderDsl> type() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("type")),
            p -> new CombinationQueryPredicate<>(p, ProductDiscountValueFixedDraftQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<ProductDiscountValueFixedDraftQueryBuilderDsl> money(
            Function<com.commercetools.api.predicates.query.common.TypedMoneyDraftQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.common.TypedMoneyDraftQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(
            ContainerQueryPredicate.of()
                    .parent(ConstantQueryPredicate.of().constant("money"))
                    .inner(fn.apply(com.commercetools.api.predicates.query.common.TypedMoneyDraftQueryBuilderDsl.of())),
            ProductDiscountValueFixedDraftQueryBuilderDsl::of);
    }

    public CollectionPredicateBuilder<ProductDiscountValueFixedDraftQueryBuilderDsl> money() {
        return new CollectionPredicateBuilder<>(BinaryQueryPredicate.of().left(new ConstantQueryPredicate("money")),
            p -> new CombinationQueryPredicate<>(p, ProductDiscountValueFixedDraftQueryBuilderDsl::of));
    }

}
