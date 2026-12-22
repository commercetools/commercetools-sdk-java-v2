
package com.commercetools.api.predicates.query.standalone_price;

import com.commercetools.api.predicates.query.*;

public class StandalonePriceSetTaxBasisActionQueryBuilderDsl {
    public StandalonePriceSetTaxBasisActionQueryBuilderDsl() {
    }

    public static StandalonePriceSetTaxBasisActionQueryBuilderDsl of() {
        return new StandalonePriceSetTaxBasisActionQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<StandalonePriceSetTaxBasisActionQueryBuilderDsl> action() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("action")),
            p -> new CombinationQueryPredicate<>(p, StandalonePriceSetTaxBasisActionQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<StandalonePriceSetTaxBasisActionQueryBuilderDsl> taxBasis() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("taxBasis")),
            p -> new CombinationQueryPredicate<>(p, StandalonePriceSetTaxBasisActionQueryBuilderDsl::of));
    }

}
