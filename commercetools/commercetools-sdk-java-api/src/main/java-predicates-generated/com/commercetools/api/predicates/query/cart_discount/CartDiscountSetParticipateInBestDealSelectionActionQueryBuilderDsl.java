
package com.commercetools.api.predicates.query.cart_discount;

import com.commercetools.api.predicates.query.*;

public class CartDiscountSetParticipateInBestDealSelectionActionQueryBuilderDsl {
    public CartDiscountSetParticipateInBestDealSelectionActionQueryBuilderDsl() {
    }

    public static CartDiscountSetParticipateInBestDealSelectionActionQueryBuilderDsl of() {
        return new CartDiscountSetParticipateInBestDealSelectionActionQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<CartDiscountSetParticipateInBestDealSelectionActionQueryBuilderDsl> action() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("action")),
            p -> new CombinationQueryPredicate<>(p,
                CartDiscountSetParticipateInBestDealSelectionActionQueryBuilderDsl::of));
    }

    public BooleanComparisonPredicateBuilder<CartDiscountSetParticipateInBestDealSelectionActionQueryBuilderDsl> participateInBestDealSelection() {
        return new BooleanComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("participateInBestDealSelection")),
            p -> new CombinationQueryPredicate<>(p,
                CartDiscountSetParticipateInBestDealSelectionActionQueryBuilderDsl::of));
    }

}
