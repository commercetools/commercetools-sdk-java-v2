
package com.commercetools.api.predicates.query.message;

import com.commercetools.api.predicates.query.*;

public class StandalonePriceTaxBasisSetMessagePayloadQueryBuilderDsl {
    public StandalonePriceTaxBasisSetMessagePayloadQueryBuilderDsl() {
    }

    public static StandalonePriceTaxBasisSetMessagePayloadQueryBuilderDsl of() {
        return new StandalonePriceTaxBasisSetMessagePayloadQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<StandalonePriceTaxBasisSetMessagePayloadQueryBuilderDsl> type() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("type")),
            p -> new CombinationQueryPredicate<>(p, StandalonePriceTaxBasisSetMessagePayloadQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<StandalonePriceTaxBasisSetMessagePayloadQueryBuilderDsl> taxBasis() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("taxBasis")),
            p -> new CombinationQueryPredicate<>(p, StandalonePriceTaxBasisSetMessagePayloadQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<StandalonePriceTaxBasisSetMessagePayloadQueryBuilderDsl> oldTaxBasis() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("oldTaxBasis")),
            p -> new CombinationQueryPredicate<>(p, StandalonePriceTaxBasisSetMessagePayloadQueryBuilderDsl::of));
    }

}
