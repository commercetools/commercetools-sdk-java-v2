
package com.commercetools.api.models.tax_category;

import java.util.*;

import javax.annotation.Nullable;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * TaxCategorySetTaxClassRateActionBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     TaxCategorySetTaxClassRateAction taxCategorySetTaxClassRateAction = TaxCategorySetTaxClassRateAction.builder()
 *             .taxClass("{taxClass}")
 *             .country("{country}")
 *             .managedRate("{managedRate}")
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class TaxCategorySetTaxClassRateActionBuilder implements Builder<TaxCategorySetTaxClassRateAction> {

    private String taxClass;

    private String country;

    @Nullable
    private String state;

    private String managedRate;

    /**
     *  <p>Key of the tax class to update.</p>
     *  <p>If the TaxCategory has no tax class with this key, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param taxClass value to be set
     * @return Builder
     */

    public TaxCategorySetTaxClassRateActionBuilder taxClass(final String taxClass) {
        this.taxClass = taxClass;
        return this;
    }

    /**
     *  <p>Country in which the TaxClassRate applies.</p>
     * @param country value to be set
     * @return Builder
     */

    public TaxCategorySetTaxClassRateActionBuilder country(final String country) {
        this.country = country;
        return this;
    }

    /**
     *  <p>State within the country. Empty strings are treated as if <code>state</code> was omitted.</p>
     * @param state value to be set
     * @return Builder
     */

    public TaxCategorySetTaxClassRateActionBuilder state(@Nullable final String state) {
        this.state = state;
        return this;
    }

    /**
     *  <p><code>key</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> whose TaxRate for the same <code>country</code> and <code>state</code> applies to the tax class.</p>
     *  <p>If the ManagedTaxRates with this <code>key</code> have no TaxRate for the <code>country</code> and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param managedRate value to be set
     * @return Builder
     */

    public TaxCategorySetTaxClassRateActionBuilder managedRate(final String managedRate) {
        this.managedRate = managedRate;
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
     *  <p>Country in which the TaxClassRate applies.</p>
     * @return country
     */

    public String getCountry() {
        return this.country;
    }

    /**
     *  <p>State within the country. Empty strings are treated as if <code>state</code> was omitted.</p>
     * @return state
     */

    @Nullable
    public String getState() {
        return this.state;
    }

    /**
     *  <p><code>key</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> whose TaxRate for the same <code>country</code> and <code>state</code> applies to the tax class.</p>
     *  <p>If the ManagedTaxRates with this <code>key</code> have no TaxRate for the <code>country</code> and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @return managedRate
     */

    public String getManagedRate() {
        return this.managedRate;
    }

    /**
     * builds TaxCategorySetTaxClassRateAction with checking for non-null required values
     * @return TaxCategorySetTaxClassRateAction
     */
    public TaxCategorySetTaxClassRateAction build() {
        Objects.requireNonNull(taxClass, TaxCategorySetTaxClassRateAction.class + ": taxClass is missing");
        Objects.requireNonNull(country, TaxCategorySetTaxClassRateAction.class + ": country is missing");
        Objects.requireNonNull(managedRate, TaxCategorySetTaxClassRateAction.class + ": managedRate is missing");
        return new TaxCategorySetTaxClassRateActionImpl(taxClass, country, state, managedRate);
    }

    /**
     * builds TaxCategorySetTaxClassRateAction without checking for non-null required values
     * @return TaxCategorySetTaxClassRateAction
     */
    public TaxCategorySetTaxClassRateAction buildUnchecked() {
        return new TaxCategorySetTaxClassRateActionImpl(taxClass, country, state, managedRate);
    }

    /**
     * factory method for an instance of TaxCategorySetTaxClassRateActionBuilder
     * @return builder
     */
    public static TaxCategorySetTaxClassRateActionBuilder of() {
        return new TaxCategorySetTaxClassRateActionBuilder();
    }

    /**
     * create builder for TaxCategorySetTaxClassRateAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static TaxCategorySetTaxClassRateActionBuilder of(final TaxCategorySetTaxClassRateAction template) {
        TaxCategorySetTaxClassRateActionBuilder builder = new TaxCategorySetTaxClassRateActionBuilder();
        builder.taxClass = template.getTaxClass();
        builder.country = template.getCountry();
        builder.state = template.getState();
        builder.managedRate = template.getManagedRate();
        return builder;
    }

}
