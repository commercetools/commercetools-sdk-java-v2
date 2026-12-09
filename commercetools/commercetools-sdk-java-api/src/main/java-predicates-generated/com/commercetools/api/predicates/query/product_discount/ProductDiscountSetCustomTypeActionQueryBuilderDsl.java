
package com.commercetools.api.predicates.query.product_discount;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class ProductDiscountSetCustomTypeActionQueryBuilderDsl {
    public ProductDiscountSetCustomTypeActionQueryBuilderDsl() {
    }

    public static ProductDiscountSetCustomTypeActionQueryBuilderDsl of() {
        return new ProductDiscountSetCustomTypeActionQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<ProductDiscountSetCustomTypeActionQueryBuilderDsl> action() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("action")),
            p -> new CombinationQueryPredicate<>(p, ProductDiscountSetCustomTypeActionQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<ProductDiscountSetCustomTypeActionQueryBuilderDsl> type(
            Function<com.commercetools.api.predicates.query.type.TypeResourceIdentifierQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.type.TypeResourceIdentifierQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(
            ContainerQueryPredicate.of()
                    .parent(ConstantQueryPredicate.of().constant("type"))
                    .inner(fn.apply(
                        com.commercetools.api.predicates.query.type.TypeResourceIdentifierQueryBuilderDsl.of())),
            ProductDiscountSetCustomTypeActionQueryBuilderDsl::of);
    }

    public CombinationQueryPredicate<ProductDiscountSetCustomTypeActionQueryBuilderDsl> fields(
            Function<com.commercetools.api.predicates.query.type.FieldContainerQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.type.FieldContainerQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(
            ContainerQueryPredicate.of()
                    .parent(ConstantQueryPredicate.of().constant("fields"))
                    .inner(fn.apply(com.commercetools.api.predicates.query.type.FieldContainerQueryBuilderDsl.of())),
            ProductDiscountSetCustomTypeActionQueryBuilderDsl::of);
    }

}
