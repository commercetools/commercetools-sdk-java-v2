
package com.commercetools.api.models.error;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>Returned when a Search request uses a feature that is not enabled for the Project.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     GraphQLSearchFeatureNotEnabledError graphQLSearchFeatureNotEnabledError = GraphQLSearchFeatureNotEnabledError.builder()
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("SearchFeatureNotEnabled")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = GraphQLSearchFeatureNotEnabledErrorImpl.class)
public interface GraphQLSearchFeatureNotEnabledError extends GraphQLErrorObject {

    /**
     * discriminator value for GraphQLSearchFeatureNotEnabledError
     */
    String SEARCH_FEATURE_NOT_ENABLED = "SearchFeatureNotEnabled";

    /**
     *
     * @return code
     */
    @NotNull
    @JsonProperty("code")
    public String getCode();

    /**
     * factory method
     * @return instance of GraphQLSearchFeatureNotEnabledError
     */
    public static GraphQLSearchFeatureNotEnabledError of() {
        return new GraphQLSearchFeatureNotEnabledErrorImpl();
    }

    /**
     * factory method to create a shallow copy GraphQLSearchFeatureNotEnabledError
     * @param template instance to be copied
     * @return copy instance
     */
    public static GraphQLSearchFeatureNotEnabledError of(final GraphQLSearchFeatureNotEnabledError template) {
        GraphQLSearchFeatureNotEnabledErrorImpl instance = new GraphQLSearchFeatureNotEnabledErrorImpl();
        Optional.ofNullable(template.values()).ifPresent(t -> t.forEach(instance::setValue));
        return instance;
    }

    public GraphQLSearchFeatureNotEnabledError copyDeep();

    /**
     * factory method to create a deep copy of GraphQLSearchFeatureNotEnabledError
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static GraphQLSearchFeatureNotEnabledError deepCopy(
            @Nullable final GraphQLSearchFeatureNotEnabledError template) {
        if (template == null) {
            return null;
        }
        GraphQLSearchFeatureNotEnabledErrorImpl instance = new GraphQLSearchFeatureNotEnabledErrorImpl();
        Optional.ofNullable(template.values()).ifPresent(t -> t.forEach(instance::setValue));
        return instance;
    }

    /**
     * builder factory method for GraphQLSearchFeatureNotEnabledError
     * @return builder
     */
    public static GraphQLSearchFeatureNotEnabledErrorBuilder builder() {
        return GraphQLSearchFeatureNotEnabledErrorBuilder.of();
    }

    /**
     * create builder for GraphQLSearchFeatureNotEnabledError instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static GraphQLSearchFeatureNotEnabledErrorBuilder builder(
            final GraphQLSearchFeatureNotEnabledError template) {
        return GraphQLSearchFeatureNotEnabledErrorBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withGraphQLSearchFeatureNotEnabledError(Function<GraphQLSearchFeatureNotEnabledError, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<GraphQLSearchFeatureNotEnabledError> typeReference() {
        return new tools.jackson.core.type.TypeReference<GraphQLSearchFeatureNotEnabledError>() {
            @Override
            public String toString() {
                return "TypeReference<GraphQLSearchFeatureNotEnabledError>";
            }
        };
    }
}
