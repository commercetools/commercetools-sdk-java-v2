
package com.commercetools.api.predicates.query.project;

import com.commercetools.api.predicates.query.*;

public class IdpClientSecretBasicQueryBuilderDsl {
    public IdpClientSecretBasicQueryBuilderDsl() {
    }

    public static IdpClientSecretBasicQueryBuilderDsl of() {
        return new IdpClientSecretBasicQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<IdpClientSecretBasicQueryBuilderDsl> tokenEndpointAuthMethod() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("tokenEndpointAuthMethod")),
            p -> new CombinationQueryPredicate<>(p, IdpClientSecretBasicQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<IdpClientSecretBasicQueryBuilderDsl> clientId() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("clientId")),
            p -> new CombinationQueryPredicate<>(p, IdpClientSecretBasicQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<IdpClientSecretBasicQueryBuilderDsl> clientSecret() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("clientSecret")),
            p -> new CombinationQueryPredicate<>(p, IdpClientSecretBasicQueryBuilderDsl::of));
    }

}
