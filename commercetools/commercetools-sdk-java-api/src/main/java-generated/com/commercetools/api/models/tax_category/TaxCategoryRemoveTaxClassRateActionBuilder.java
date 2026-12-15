
package com.commercetools.api.models.tax_category;

import java.util.*;

import javax.annotation.Nullable;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * TaxCategoryRemoveTaxClassRateActionBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     TaxCategoryRemoveTaxClassRateAction taxCategoryRemoveTaxClassRateAction = TaxCategoryRemoveTaxClassRateAction.builder()
 *             .taxClass("{taxClass}")
 *             .country("{country}")
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class TaxCategoryRemoveTaxClassRateActionBuilder implements Builder<TaxCategoryRemoveTaxClassRateAction> {

    private String taxClass;

    private String country;

    @Nullable
    private String state;

    /**
     *  <p>Key of the tax class to update.</p>
     *  <p>If the TaxCategory has no tax class with this key, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param taxClass value to be set
     * @return Builder
     */

    public TaxCategoryRemoveTaxClassRateActionBuilder taxClass(final String taxClass) {
        this.taxClass = taxClass;
        return this;
    }

    /**
     *  <p>Country of the TaxClassRate to remove.</p>
     *  <p>If the tax class has no TaxClassRate for the <code>country</code> and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param country value to be set
     * @return Builder
     */

    public TaxCategoryRemoveTaxClassRateActionBuilder country(final String country) {
        this.country = country;
        return this;
    }

    /**
     *  <p>State of the TaxClassRate to remove. Empty strings are treated as if <code>state</code> was omitted.</p>
     * @param state value to be set
     * @return Builder
     */

    public TaxCategoryRemoveTaxClassRateActionBuilder state(@Nullable final String state) {
        this.state = state;
        return this;
    }

    /**
     *  <p>Key of the tax class to update.</p>
     *  <p>If the TaxCategory has no tax class with this key, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @return taxClass
     */

    public String getTaxClass() {
        return this.taxClass;
    }

    /**
     *  <p>Country of the TaxClassRate to remove.</p>
     *  <p>If the tax class has no TaxClassRate for the <code>country</code> and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @return country
     */

    public String getCountry() {
        return this.country;
    }

    /**
     *  <p>State of the TaxClassRate to remove. Empty strings are treated as if <code>state</code> was omitted.</p>
     * @return state
     */

    @Nullable
    public String getState() {
        return this.state;
    }

    /**
     * builds TaxCategoryRemoveTaxClassRateAction with checking for non-null required values
     * @return TaxCategoryRemoveTaxClassRateAction
     */
    public TaxCategoryRemoveTaxClassRateAction build() {
        Objects.requireNonNull(taxClass, TaxCategoryRemoveTaxClassRateAction.class + ": taxClass is missing");
        Objects.requireNonNull(country, TaxCategoryRemoveTaxClassRateAction.class + ": country is missing");
        return new TaxCategoryRemoveTaxClassRateActionImpl(taxClass, country, state);
    }

    /**
     * builds TaxCategoryRemoveTaxClassRateAction without checking for non-null required values
     * @return TaxCategoryRemoveTaxClassRateAction
     */
    public TaxCategoryRemoveTaxClassRateAction buildUnchecked() {
        return new TaxCategoryRemoveTaxClassRateActionImpl(taxClass, country, state);
    }

    /**
     * factory method for an instance of TaxCategoryRemoveTaxClassRateActionBuilder
     * @return builder
     */
    public static TaxCategoryRemoveTaxClassRateActionBuilder of() {
        return new TaxCategoryRemoveTaxClassRateActionBuilder();
    }

    /**
     * create builder for TaxCategoryRemoveTaxClassRateAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static TaxCategoryRemoveTaxClassRateActionBuilder of(final TaxCategoryRemoveTaxClassRateAction template) {
        TaxCategoryRemoveTaxClassRateActionBuilder builder = new TaxCategoryRemoveTaxClassRateActionBuilder();
        builder.taxClass = template.getTaxClass();
        builder.country = template.getCountry();
        builder.state = template.getState();
        return builder;
    }

}
