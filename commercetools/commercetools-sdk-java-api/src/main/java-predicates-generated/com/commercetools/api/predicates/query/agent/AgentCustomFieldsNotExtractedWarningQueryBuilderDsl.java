
package com.commercetools.api.predicates.query.agent;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class AgentCustomFieldsNotExtractedWarningQueryBuilderDsl {
    public AgentCustomFieldsNotExtractedWarningQueryBuilderDsl() {
    }

    public static AgentCustomFieldsNotExtractedWarningQueryBuilderDsl of() {
        return new AgentCustomFieldsNotExtractedWarningQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<AgentCustomFieldsNotExtractedWarningQueryBuilderDsl> code() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("code")),
            p -> new CombinationQueryPredicate<>(p, AgentCustomFieldsNotExtractedWarningQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<AgentCustomFieldsNotExtractedWarningQueryBuilderDsl> message() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("message")),
            p -> new CombinationQueryPredicate<>(p, AgentCustomFieldsNotExtractedWarningQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<AgentCustomFieldsNotExtractedWarningQueryBuilderDsl> typeName() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("typeName")),
            p -> new CombinationQueryPredicate<>(p, AgentCustomFieldsNotExtractedWarningQueryBuilderDsl::of));
    }

    public StringCollectionPredicateBuilder<AgentCustomFieldsNotExtractedWarningQueryBuilderDsl> fields() {
        return new StringCollectionPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("fields")),
            p -> new CombinationQueryPredicate<>(p, AgentCustomFieldsNotExtractedWarningQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<AgentCustomFieldsNotExtractedWarningQueryBuilderDsl> labels(
            Function<com.commercetools.api.predicates.query.agent.AgentCustomFieldLabelsQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.agent.AgentCustomFieldLabelsQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(
            ContainerQueryPredicate.of()
                    .parent(ConstantQueryPredicate.of().constant("labels"))
                    .inner(fn.apply(
                        com.commercetools.api.predicates.query.agent.AgentCustomFieldLabelsQueryBuilderDsl.of())),
            AgentCustomFieldsNotExtractedWarningQueryBuilderDsl::of);
    }

}
