
package com.commercetools.api.predicates.query.project;

import com.commercetools.api.predicates.query.*;

public class IdpClientSecretPostQueryBuilderDsl {
    public IdpClientSecretPostQueryBuilderDsl() {
    }

    public static IdpClientSecretPostQueryBuilderDsl of() {
        return new IdpClientSecretPostQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<IdpClientSecretPostQueryBuilderDsl> tokenEndpointAuthMethod() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("tokenEndpointAuthMethod")),
            p -> new CombinationQueryPredicate<>(p, IdpClientSecretPostQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<IdpClientSecretPostQueryBuilderDsl> clientId() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("clientId")),
            p -> new CombinationQueryPredicate<>(p, IdpClientSecretPostQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<IdpClientSecretPostQueryBuilderDsl> clientSecret() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("clientSecret")),
            p -> new CombinationQueryPredicate<>(p, IdpClientSecretPostQueryBuilderDsl::of));
    }

}
