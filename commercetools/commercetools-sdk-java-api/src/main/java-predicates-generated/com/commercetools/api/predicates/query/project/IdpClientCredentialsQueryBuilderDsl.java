
package com.commercetools.api.predicates.query.project;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class IdpClientCredentialsQueryBuilderDsl {
    public IdpClientCredentialsQueryBuilderDsl() {
    }

    public static IdpClientCredentialsQueryBuilderDsl of() {
        return new IdpClientCredentialsQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<IdpClientCredentialsQueryBuilderDsl> tokenEndpointAuthMethod() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("tokenEndpointAuthMethod")),
            p -> new CombinationQueryPredicate<>(p, IdpClientCredentialsQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<IdpClientCredentialsQueryBuilderDsl> clientId() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("clientId")),
            p -> new CombinationQueryPredicate<>(p, IdpClientCredentialsQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<IdpClientCredentialsQueryBuilderDsl> asClientSecretBasic(
            Function<com.commercetools.api.predicates.query.project.IdpClientSecretBasicQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.project.IdpClientSecretBasicQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(
            fn.apply(com.commercetools.api.predicates.query.project.IdpClientSecretBasicQueryBuilderDsl.of()),
            IdpClientCredentialsQueryBuilderDsl::of);
    }

    public CombinationQueryPredicate<IdpClientCredentialsQueryBuilderDsl> asClientSecretPost(
            Function<com.commercetools.api.predicates.query.project.IdpClientSecretPostQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.project.IdpClientSecretPostQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(
            fn.apply(com.commercetools.api.predicates.query.project.IdpClientSecretPostQueryBuilderDsl.of()),
            IdpClientCredentialsQueryBuilderDsl::of);
    }
}
