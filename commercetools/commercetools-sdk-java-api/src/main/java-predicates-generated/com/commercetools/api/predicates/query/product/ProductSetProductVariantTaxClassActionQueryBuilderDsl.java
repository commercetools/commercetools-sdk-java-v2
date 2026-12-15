
package com.commercetools.api.predicates.query.product;

import com.commercetools.api.predicates.query.*;

public class ProductSetProductVariantTaxClassActionQueryBuilderDsl {
    public ProductSetProductVariantTaxClassActionQueryBuilderDsl() {
    }

    public static ProductSetProductVariantTaxClassActionQueryBuilderDsl of() {
        return new ProductSetProductVariantTaxClassActionQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<ProductSetProductVariantTaxClassActionQueryBuilderDsl> action() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("action")),
            p -> new CombinationQueryPredicate<>(p, ProductSetProductVariantTaxClassActionQueryBuilderDsl::of));
    }

    public LongComparisonPredicateBuilder<ProductSetProductVariantTaxClassActionQueryBuilderDsl> variantId() {
        return new LongComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("variantId")),
            p -> new CombinationQueryPredicate<>(p, ProductSetProductVariantTaxClassActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<ProductSetProductVariantTaxClassActionQueryBuilderDsl> sku() {
        return new StringComparisonPredicateBuilder<>(BinaryQueryPredicate.of().left(new ConstantQueryPredicate("sku")),
            p -> new CombinationQueryPredicate<>(p, ProductSetProductVariantTaxClassActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<ProductSetProductVariantTaxClassActionQueryBuilderDsl> taxClass() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("taxClass")),
            p -> new CombinationQueryPredicate<>(p, ProductSetProductVariantTaxClassActionQueryBuilderDsl::of));
    }

    public BooleanComparisonPredicateBuilder<ProductSetProductVariantTaxClassActionQueryBuilderDsl> staged() {
        return new BooleanComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("staged")),
            p -> new CombinationQueryPredicate<>(p, ProductSetProductVariantTaxClassActionQueryBuilderDsl::of));
    }

}
