
package com.commercetools.api.predicates.query.agent;

import com.commercetools.api.predicates.query.*;

public class AgentCustomFieldsMisconfiguredWarningQueryBuilderDsl {
    public AgentCustomFieldsMisconfiguredWarningQueryBuilderDsl() {
    }

    public static AgentCustomFieldsMisconfiguredWarningQueryBuilderDsl of() {
        return new AgentCustomFieldsMisconfiguredWarningQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<AgentCustomFieldsMisconfiguredWarningQueryBuilderDsl> code() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("code")),
            p -> new CombinationQueryPredicate<>(p, AgentCustomFieldsMisconfiguredWarningQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<AgentCustomFieldsMisconfiguredWarningQueryBuilderDsl> message() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("message")),
            p -> new CombinationQueryPredicate<>(p, AgentCustomFieldsMisconfiguredWarningQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<AgentCustomFieldsMisconfiguredWarningQueryBuilderDsl> typeName() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("typeName")),
            p -> new CombinationQueryPredicate<>(p, AgentCustomFieldsMisconfiguredWarningQueryBuilderDsl::of));
    }

    public StringCollectionPredicateBuilder<AgentCustomFieldsMisconfiguredWarningQueryBuilderDsl> fields() {
        return new StringCollectionPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("fields")),
            p -> new CombinationQueryPredicate<>(p, AgentCustomFieldsMisconfiguredWarningQueryBuilderDsl::of));
    }

}
