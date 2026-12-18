
package com.commercetools.api.predicates.query.project;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class ProjectSetExternalIdpSettingsActionQueryBuilderDsl {
    public ProjectSetExternalIdpSettingsActionQueryBuilderDsl() {
    }

    public static ProjectSetExternalIdpSettingsActionQueryBuilderDsl of() {
        return new ProjectSetExternalIdpSettingsActionQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<ProjectSetExternalIdpSettingsActionQueryBuilderDsl> action() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("action")),
            p -> new CombinationQueryPredicate<>(p, ProjectSetExternalIdpSettingsActionQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<ProjectSetExternalIdpSettingsActionQueryBuilderDsl> externalIdpSettings(
            Function<com.commercetools.api.predicates.query.project.ExternalIdpSettingsQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.project.ExternalIdpSettingsQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(
            ContainerQueryPredicate.of()
                    .parent(ConstantQueryPredicate.of().constant("externalIdpSettings"))
                    .inner(fn.apply(
                        com.commercetools.api.predicates.query.project.ExternalIdpSettingsQueryBuilderDsl.of())),
            ProjectSetExternalIdpSettingsActionQueryBuilderDsl::of);
    }

}
