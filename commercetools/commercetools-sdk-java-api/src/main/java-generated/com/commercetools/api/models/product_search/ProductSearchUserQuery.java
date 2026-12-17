
package com.commercetools.api.models.product_search;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>Search text entered by a shopper and the <a href="https://docs.commercetools.com/apis/ctp:api:type:ProductSearchUserQueryMode" rel="nofollow">search mode</a> that the API applies to it. For more information, see <span>AI Product Search Add-On</span>.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     ProductSearchUserQuery productSearchUserQuery = ProductSearchUserQuery.builder()
 *             .value("{value}")
 *             .language("{language}")
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = ProductSearchUserQueryImpl.class)
public interface ProductSearchUserQuery {

    /**
     *  <p>Search text as entered by the shopper, for example, <code>warm parka for skiing</code>.</p>
     * @return value
     */
    @NotNull
    @JsonProperty("value")
    public String getValue();

    /**
     *  <p>Locale of the search text. The API uses it to select the localized Product fields to match against. Use a Locale that is configured on the Project and used in your localized Product data, for example, <code>en-US</code>. The field is mandatory and has no default. A Locale that isn't configured on the Project returns a <code>400</code> error with the code <a href="https://docs.commercetools.com/apis/ctp:api:type:LanguageNotConfiguredError" rel="nofollow"><code>LanguageNotConfigured</code></a>.</p>
     * @return language
     */
    @NotNull
    @JsonProperty("language")
    public String getLanguage();

    /**
     *  <p>Search mode that the API applies to <code>value</code>.</p>
     * @return mode
     */

    @JsonProperty("mode")
    public ProductSearchUserQueryMode getMode();

    /**
     *  <p>Search text as entered by the shopper, for example, <code>warm parka for skiing</code>.</p>
     * @param value value to be set
     */

    public void setValue(final String value);

    /**
     *  <p>Locale of the search text. The API uses it to select the localized Product fields to match against. Use a Locale that is configured on the Project and used in your localized Product data, for example, <code>en-US</code>. The field is mandatory and has no default. A Locale that isn't configured on the Project returns a <code>400</code> error with the code <a href="https://docs.commercetools.com/apis/ctp:api:type:LanguageNotConfiguredError" rel="nofollow"><code>LanguageNotConfigured</code></a>.</p>
     * @param language value to be set
     */

    public void setLanguage(final String language);

    /**
     *  <p>Search mode that the API applies to <code>value</code>.</p>
     * @param mode value to be set
     */

    public void setMode(final ProductSearchUserQueryMode mode);

    /**
     * factory method
     * @return instance of ProductSearchUserQuery
     */
    public static ProductSearchUserQuery of() {
        return new ProductSearchUserQueryImpl();
    }

    /**
     * factory method to create a shallow copy ProductSearchUserQuery
     * @param template instance to be copied
     * @return copy instance
     */
    public static ProductSearchUserQuery of(final ProductSearchUserQuery template) {
        ProductSearchUserQueryImpl instance = new ProductSearchUserQueryImpl();
        instance.setValue(template.getValue());
        instance.setLanguage(template.getLanguage());
        instance.setMode(template.getMode());
        return instance;
    }

    public ProductSearchUserQuery copyDeep();

    /**
     * factory method to create a deep copy of ProductSearchUserQuery
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static ProductSearchUserQuery deepCopy(@Nullable final ProductSearchUserQuery template) {
        if (template == null) {
            return null;
        }
        ProductSearchUserQueryImpl instance = new ProductSearchUserQueryImpl();
        instance.setValue(template.getValue());
        instance.setLanguage(template.getLanguage());
        instance.setMode(template.getMode());
        return instance;
    }

    /**
     * builder factory method for ProductSearchUserQuery
     * @return builder
     */
    public static ProductSearchUserQueryBuilder builder() {
        return ProductSearchUserQueryBuilder.of();
    }

    /**
     * create builder for ProductSearchUserQuery instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ProductSearchUserQueryBuilder builder(final ProductSearchUserQuery template) {
        return ProductSearchUserQueryBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withProductSearchUserQuery(Function<ProductSearchUserQuery, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<ProductSearchUserQuery> typeReference() {
        return new tools.jackson.core.type.TypeReference<ProductSearchUserQuery>() {
            @Override
            public String toString() {
                return "TypeReference<ProductSearchUserQuery>";
            }
        };
    }
}
