
package com.commercetools.api.models.product_search;

import java.util.*;

import javax.annotation.Nullable;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * ProductSearchUserQueryBuilder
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
public class ProductSearchUserQueryBuilder implements Builder<ProductSearchUserQuery> {

    private String value;

    private String language;

    @Nullable
    private com.commercetools.api.models.product_search.ProductSearchUserQueryMode mode;

    /**
     *  <p>Search text as entered by the shopper, for example, <code>warm parka for skiing</code>.</p>
     * @param value value to be set
     * @return Builder
     */

    public ProductSearchUserQueryBuilder value(final String value) {
        this.value = value;
        return this;
    }

    /**
     *  <p>Locale of the search text. The API uses it to select the localized Product fields to match against. Use a Locale that is configured on the Project and used in your localized Product data, for example, <code>en-US</code>. The field is mandatory and has no default. A Locale that isn't configured on the Project returns a <code>400</code> error with the code <a href="https://docs.commercetools.com/apis/ctp:api:type:LanguageNotConfiguredError" rel="nofollow"><code>LanguageNotConfigured</code></a>.</p>
     * @param language value to be set
     * @return Builder
     */

    public ProductSearchUserQueryBuilder language(final String language) {
        this.language = language;
        return this;
    }

    /**
     *  <p>Search mode that the API applies to <code>value</code>.</p>
     * @param mode value to be set
     * @return Builder
     */

    public ProductSearchUserQueryBuilder mode(
            @Nullable final com.commercetools.api.models.product_search.ProductSearchUserQueryMode mode) {
        this.mode = mode;
        return this;
    }

    /**
     *  <p>Search text as entered by the shopper, for example, <code>warm parka for skiing</code>.</p>
     * @return value
     */

    public String getValue() {
        return this.value;
    }

    /**
     *  <p>Locale of the search text. The API uses it to select the localized Product fields to match against. Use a Locale that is configured on the Project and used in your localized Product data, for example, <code>en-US</code>. The field is mandatory and has no default. A Locale that isn't configured on the Project returns a <code>400</code> error with the code <a href="https://docs.commercetools.com/apis/ctp:api:type:LanguageNotConfiguredError" rel="nofollow"><code>LanguageNotConfigured</code></a>.</p>
     * @return language
     */

    public String getLanguage() {
        return this.language;
    }

    /**
     *  <p>Search mode that the API applies to <code>value</code>.</p>
     * @return mode
     */

    @Nullable
    public com.commercetools.api.models.product_search.ProductSearchUserQueryMode getMode() {
        return this.mode;
    }

    /**
     * builds ProductSearchUserQuery with checking for non-null required values
     * @return ProductSearchUserQuery
     */
    public ProductSearchUserQuery build() {
        Objects.requireNonNull(value, ProductSearchUserQuery.class + ": value is missing");
        Objects.requireNonNull(language, ProductSearchUserQuery.class + ": language is missing");
        return new ProductSearchUserQueryImpl(value, language, mode);
    }

    /**
     * builds ProductSearchUserQuery without checking for non-null required values
     * @return ProductSearchUserQuery
     */
    public ProductSearchUserQuery buildUnchecked() {
        return new ProductSearchUserQueryImpl(value, language, mode);
    }

    /**
     * factory method for an instance of ProductSearchUserQueryBuilder
     * @return builder
     */
    public static ProductSearchUserQueryBuilder of() {
        return new ProductSearchUserQueryBuilder();
    }

    /**
     * create builder for ProductSearchUserQuery instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ProductSearchUserQueryBuilder of(final ProductSearchUserQuery template) {
        ProductSearchUserQueryBuilder builder = new ProductSearchUserQueryBuilder();
        builder.value = template.getValue();
        builder.language = template.getLanguage();
        builder.mode = template.getMode();
        return builder;
    }

}
