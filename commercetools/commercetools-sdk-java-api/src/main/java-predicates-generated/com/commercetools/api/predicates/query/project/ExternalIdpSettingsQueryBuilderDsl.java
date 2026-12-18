
package com.commercetools.api.predicates.query.project;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class ExternalIdpSettingsQueryBuilderDsl {
    public ExternalIdpSettingsQueryBuilderDsl() {
    }

    public static ExternalIdpSettingsQueryBuilderDsl of() {
        return new ExternalIdpSettingsQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<ExternalIdpSettingsQueryBuilderDsl> discoveryUrl() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("discoveryUrl")),
            p -> new CombinationQueryPredicate<>(p, ExternalIdpSettingsQueryBuilderDsl::of));
    }

    public StringCollectionPredicateBuilder<ExternalIdpSettingsQueryBuilderDsl> allowedAudiences() {
        return new StringCollectionPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("allowedAudiences")),
            p -> new CombinationQueryPredicate<>(p, ExternalIdpSettingsQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<ExternalIdpSettingsQueryBuilderDsl> clientAuthentication(
            Function<com.commercetools.api.predicates.query.project.IdpClientCredentialsQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.project.IdpClientCredentialsQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(
            ContainerQueryPredicate.of()
                    .parent(ConstantQueryPredicate.of().constant("clientAuthentication"))
                    .inner(fn.apply(
                        com.commercetools.api.predicates.query.project.IdpClientCredentialsQueryBuilderDsl.of())),
            ExternalIdpSettingsQueryBuilderDsl::of);
    }

}
