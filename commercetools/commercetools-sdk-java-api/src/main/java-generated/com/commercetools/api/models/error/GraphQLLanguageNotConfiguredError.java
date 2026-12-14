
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
 *  <p>Returned when a Search request uses a language which is not configured for the Project.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     GraphQLLanguageNotConfiguredError graphQLLanguageNotConfiguredError = GraphQLLanguageNotConfiguredError.builder()
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("LanguageNotConfigured")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = GraphQLLanguageNotConfiguredErrorImpl.class)
public interface GraphQLLanguageNotConfiguredError extends GraphQLErrorObject {

    /**
     * discriminator value for GraphQLLanguageNotConfiguredError
     */
    String LANGUAGE_NOT_CONFIGURED = "LanguageNotConfigured";

    /**
     *
     * @return code
     */
    @NotNull
    @JsonProperty("code")
    public String getCode();

    /**
     * factory method
     * @return instance of GraphQLLanguageNotConfiguredError
     */
    public static GraphQLLanguageNotConfiguredError of() {
        return new GraphQLLanguageNotConfiguredErrorImpl();
    }

    /**
     * factory method to create a shallow copy GraphQLLanguageNotConfiguredError
     * @param template instance to be copied
     * @return copy instance
     */
    public static GraphQLLanguageNotConfiguredError of(final GraphQLLanguageNotConfiguredError template) {
        GraphQLLanguageNotConfiguredErrorImpl instance = new GraphQLLanguageNotConfiguredErrorImpl();
        Optional.ofNullable(template.values()).ifPresent(t -> t.forEach(instance::setValue));
        return instance;
    }

    public GraphQLLanguageNotConfiguredError copyDeep();

    /**
     * factory method to create a deep copy of GraphQLLanguageNotConfiguredError
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static GraphQLLanguageNotConfiguredError deepCopy(
            @Nullable final GraphQLLanguageNotConfiguredError template) {
        if (template == null) {
            return null;
        }
        GraphQLLanguageNotConfiguredErrorImpl instance = new GraphQLLanguageNotConfiguredErrorImpl();
        Optional.ofNullable(template.values()).ifPresent(t -> t.forEach(instance::setValue));
        return instance;
    }

    /**
     * builder factory method for GraphQLLanguageNotConfiguredError
     * @return builder
     */
    public static GraphQLLanguageNotConfiguredErrorBuilder builder() {
        return GraphQLLanguageNotConfiguredErrorBuilder.of();
    }

    /**
     * create builder for GraphQLLanguageNotConfiguredError instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static GraphQLLanguageNotConfiguredErrorBuilder builder(final GraphQLLanguageNotConfiguredError template) {
        return GraphQLLanguageNotConfiguredErrorBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withGraphQLLanguageNotConfiguredError(Function<GraphQLLanguageNotConfiguredError, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<GraphQLLanguageNotConfiguredError> typeReference() {
        return new tools.jackson.core.type.TypeReference<GraphQLLanguageNotConfiguredError>() {
            @Override
            public String toString() {
                return "TypeReference<GraphQLLanguageNotConfiguredError>";
            }
        };
    }
}
