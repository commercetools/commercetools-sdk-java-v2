
package com.commercetools.api.predicates.query.agent;

import com.commercetools.api.predicates.query.*;

public class AgentRequiredCustomFieldsMissingWarningQueryBuilderDsl {
    public AgentRequiredCustomFieldsMissingWarningQueryBuilderDsl() {
    }

    public static AgentRequiredCustomFieldsMissingWarningQueryBuilderDsl of() {
        return new AgentRequiredCustomFieldsMissingWarningQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<AgentRequiredCustomFieldsMissingWarningQueryBuilderDsl> code() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("code")),
            p -> new CombinationQueryPredicate<>(p, AgentRequiredCustomFieldsMissingWarningQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<AgentRequiredCustomFieldsMissingWarningQueryBuilderDsl> message() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("message")),
            p -> new CombinationQueryPredicate<>(p, AgentRequiredCustomFieldsMissingWarningQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<AgentRequiredCustomFieldsMissingWarningQueryBuilderDsl> typeName() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("typeName")),
            p -> new CombinationQueryPredicate<>(p, AgentRequiredCustomFieldsMissingWarningQueryBuilderDsl::of));
    }

    public StringCollectionPredicateBuilder<AgentRequiredCustomFieldsMissingWarningQueryBuilderDsl> fields() {
        return new StringCollectionPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("fields")),
            p -> new CombinationQueryPredicate<>(p, AgentRequiredCustomFieldsMissingWarningQueryBuilderDsl::of));
    }

}
