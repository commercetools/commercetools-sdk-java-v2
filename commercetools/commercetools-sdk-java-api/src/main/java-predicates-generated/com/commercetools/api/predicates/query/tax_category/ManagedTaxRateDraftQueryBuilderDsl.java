
package com.commercetools.api.predicates.query.tax_category;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class ManagedTaxRateDraftQueryBuilderDsl {
    public ManagedTaxRateDraftQueryBuilderDsl() {
    }

    public static ManagedTaxRateDraftQueryBuilderDsl of() {
        return new ManagedTaxRateDraftQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<ManagedTaxRateDraftQueryBuilderDsl> name() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("name")),
            p -> new CombinationQueryPredicate<>(p, ManagedTaxRateDraftQueryBuilderDsl::of));
    }

    public DoubleComparisonPredicateBuilder<ManagedTaxRateDraftQueryBuilderDsl> amount() {
        return new DoubleComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("amount")),
            p -> new CombinationQueryPredicate<>(p, ManagedTaxRateDraftQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<ManagedTaxRateDraftQueryBuilderDsl> country() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("country")),
            p -> new CombinationQueryPredicate<>(p, ManagedTaxRateDraftQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<ManagedTaxRateDraftQueryBuilderDsl> state() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("state")),
            p -> new CombinationQueryPredicate<>(p, ManagedTaxRateDraftQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<ManagedTaxRateDraftQueryBuilderDsl> subRates(
            Function<com.commercetools.api.predicates.query.tax_category.SubRateQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.tax_category.SubRateQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(
            ContainerQueryPredicate.of()
                    .parent(ConstantQueryPredicate.of().constant("subRates"))
                    .inner(fn.apply(com.commercetools.api.predicates.query.tax_category.SubRateQueryBuilderDsl.of())),
            ManagedTaxRateDraftQueryBuilderDsl::of);
    }

    public CollectionPredicateBuilder<ManagedTaxRateDraftQueryBuilderDsl> subRates() {
        return new CollectionPredicateBuilder<>(BinaryQueryPredicate.of().left(new ConstantQueryPredicate("subRates")),
            p -> new CombinationQueryPredicate<>(p, ManagedTaxRateDraftQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<ManagedTaxRateDraftQueryBuilderDsl> taxRoundingTarget() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("taxRoundingTarget")),
            p -> new CombinationQueryPredicate<>(p, ManagedTaxRateDraftQueryBuilderDsl::of));
    }

}
