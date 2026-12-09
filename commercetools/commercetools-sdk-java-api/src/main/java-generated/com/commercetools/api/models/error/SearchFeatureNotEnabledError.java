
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
 *     SearchFeatureNotEnabledError searchFeatureNotEnabledError = SearchFeatureNotEnabledError.builder()
 *             .message("{message}")
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("SearchFeatureNotEnabled")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = SearchFeatureNotEnabledErrorImpl.class)
public interface SearchFeatureNotEnabledError extends ErrorObject {

    /**
     * discriminator value for SearchFeatureNotEnabledError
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
     *  <p>Details on which search feature is required.</p>
     * @return message
     */
    @NotNull
    @JsonProperty("message")
    public String getMessage();

    /**
     *  <p>Details on which search feature is required.</p>
     * @param message value to be set
     */

    public void setMessage(final String message);

    /**
     * factory method
     * @return instance of SearchFeatureNotEnabledError
     */
    public static SearchFeatureNotEnabledError of() {
        return new SearchFeatureNotEnabledErrorImpl();
    }

    /**
     * factory method to create a shallow copy SearchFeatureNotEnabledError
     * @param template instance to be copied
     * @return copy instance
     */
    public static SearchFeatureNotEnabledError of(final SearchFeatureNotEnabledError template) {
        SearchFeatureNotEnabledErrorImpl instance = new SearchFeatureNotEnabledErrorImpl();
        instance.setMessage(template.getMessage());
        Optional.ofNullable(template.values()).ifPresent(t -> t.forEach(instance::setValue));
        return instance;
    }

    public SearchFeatureNotEnabledError copyDeep();

    /**
     * factory method to create a deep copy of SearchFeatureNotEnabledError
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static SearchFeatureNotEnabledError deepCopy(@Nullable final SearchFeatureNotEnabledError template) {
        if (template == null) {
            return null;
        }
        SearchFeatureNotEnabledErrorImpl instance = new SearchFeatureNotEnabledErrorImpl();
        instance.setMessage(template.getMessage());
        Optional.ofNullable(template.values()).ifPresent(t -> t.forEach(instance::setValue));
        return instance;
    }

    /**
     * builder factory method for SearchFeatureNotEnabledError
     * @return builder
     */
    public static SearchFeatureNotEnabledErrorBuilder builder() {
        return SearchFeatureNotEnabledErrorBuilder.of();
    }

    /**
     * create builder for SearchFeatureNotEnabledError instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static SearchFeatureNotEnabledErrorBuilder builder(final SearchFeatureNotEnabledError template) {
        return SearchFeatureNotEnabledErrorBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withSearchFeatureNotEnabledError(Function<SearchFeatureNotEnabledError, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<SearchFeatureNotEnabledError> typeReference() {
        return new tools.jackson.core.type.TypeReference<SearchFeatureNotEnabledError>() {
            @Override
            public String toString() {
                return "TypeReference<SearchFeatureNotEnabledError>";
            }
        };
    }
}
