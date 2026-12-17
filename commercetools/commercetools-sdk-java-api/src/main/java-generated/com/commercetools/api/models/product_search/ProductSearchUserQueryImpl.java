
package com.commercetools.api.models.product_search;

import java.time.*;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.vrap.rmf.base.client.ModelBase;
import io.vrap.rmf.base.client.utils.Generated;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import tools.jackson.databind.annotation.*;

/**
 *  <p>Search text entered by a shopper and the <a href="https://docs.commercetools.com/apis/ctp:api:type:ProductSearchUserQueryMode" rel="nofollow">search mode</a> that the API applies to it. For more information, see <span>AI Product Search Add-On</span>.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class ProductSearchUserQueryImpl implements ProductSearchUserQuery, ModelBase {

    private String value;

    private String language;

    private com.commercetools.api.models.product_search.ProductSearchUserQueryMode mode;

    /**
     * create instance with all properties
     */
    @JsonCreator
    ProductSearchUserQueryImpl(@JsonProperty("value") final String value,
            @JsonProperty("language") final String language,
            @JsonProperty("mode") final com.commercetools.api.models.product_search.ProductSearchUserQueryMode mode) {
        this.value = value;
        this.language = language;
        this.mode = mode;
    }

    /**
     * create empty instance
     */
    public ProductSearchUserQueryImpl() {
    }

    /**
     *  <p>Search text as entered by the shopper, for example, <code>warm parka for skiing</code>.</p>
     */

    public String getValue() {
        return this.value;
    }

    /**
     *  <p>Locale of the search text. The API uses it to select the localized Product fields to match against. Use a Locale that is configured on the Project and used in your localized Product data, for example, <code>en-US</code>. The field is mandatory and has no default. A Locale that isn't configured on the Project returns a <code>400</code> error with the code <a href="https://docs.commercetools.com/apis/ctp:api:type:LanguageNotConfiguredError" rel="nofollow"><code>LanguageNotConfigured</code></a>.</p>
     */

    public String getLanguage() {
        return this.language;
    }

    /**
     *  <p>Search mode that the API applies to <code>value</code>.</p>
     */

    public com.commercetools.api.models.product_search.ProductSearchUserQueryMode getMode() {
        return this.mode;
    }

    public void setValue(final String value) {
        this.value = value;
    }

    public void setLanguage(final String language) {
        this.language = language;
    }

    public void setMode(final com.commercetools.api.models.product_search.ProductSearchUserQueryMode mode) {
        this.mode = mode;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        ProductSearchUserQueryImpl that = (ProductSearchUserQueryImpl) o;

        return new EqualsBuilder().append(value, that.value)
                .append(language, that.language)
                .append(mode, that.mode)
                .append(value, that.value)
                .append(language, that.language)
                .append(mode, that.mode)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(value).append(language).append(mode).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("value", value)
                .append("language", language)
                .append("mode", mode)
                .build();
    }

    @Override
    public ProductSearchUserQuery copyDeep() {
        return ProductSearchUserQuery.deepCopy(this);
    }
}
