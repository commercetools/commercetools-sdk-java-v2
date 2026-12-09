
package com.commercetools.api.predicates.query.product_discount;

import com.commercetools.api.predicates.query.*;

public class ProductDiscountSetCustomFieldActionQueryBuilderDsl {
    public ProductDiscountSetCustomFieldActionQueryBuilderDsl() {
    }

    public static ProductDiscountSetCustomFieldActionQueryBuilderDsl of() {
        return new ProductDiscountSetCustomFieldActionQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<ProductDiscountSetCustomFieldActionQueryBuilderDsl> action() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("action")),
            p -> new CombinationQueryPredicate<>(p, ProductDiscountSetCustomFieldActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<ProductDiscountSetCustomFieldActionQueryBuilderDsl> name() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("name")),
            p -> new CombinationQueryPredicate<>(p, ProductDiscountSetCustomFieldActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<ProductDiscountSetCustomFieldActionQueryBuilderDsl> value() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("value")),
            p -> new CombinationQueryPredicate<>(p, ProductDiscountSetCustomFieldActionQueryBuilderDsl::of));
    }

}
