
package com.commercetools.api.models.tax_category;

import java.util.*;

import javax.annotation.Nullable;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * TaxCategoryRemoveManagedTaxRateActionBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     TaxCategoryRemoveManagedTaxRateAction taxCategoryRemoveManagedTaxRateAction = TaxCategoryRemoveManagedTaxRateAction.builder()
 *             .key("{key}")
 *             .country("{country}")
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class TaxCategoryRemoveManagedTaxRateActionBuilder implements Builder<TaxCategoryRemoveManagedTaxRateAction> {

    private String key;

    private String country;

    @Nullable
    private String state;

    /**
     *  <p><code>key</code> of the ManagedTaxRates to update.</p>
     *  <p>If the ManagedTaxRates have no TaxRate for the <code>key</code>, <code>country</code>, and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param key value to be set
     * @return Builder
     */

    public TaxCategoryRemoveManagedTaxRateActionBuilder key(final String key) {
        this.key = key;
        return this;
    }

    /**
     *  <p>Country of the TaxRate to remove.</p>
     * @param country value to be set
     * @return Builder
     */

    public TaxCategoryRemoveManagedTaxRateActionBuilder country(final String country) {
        this.country = country;
        return this;
    }

    /**
     *  <p>State of the TaxRate to remove. Empty strings are treated as if <code>state</code> was omitted.</p>
     * @param state value to be set
     * @return Builder
     */

    public TaxCategoryRemoveManagedTaxRateActionBuilder state(@Nullable final String state) {
        this.state = state;
        return this;
    }

    /**
     *  <p><code>key</code> of the ManagedTaxRates to update.</p>
     *  <p>If the ManagedTaxRates have no TaxRate for the <code>key</code>, <code>country</code>, and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @return key
     */

    public String getKey() {
        return this.key;
    }

    /**
     *  <p>Country of the TaxRate to remove.</p>
     * @return country
     */

    public String getCountry() {
        return this.country;
    }

    /**
     *  <p>State of the TaxRate to remove. Empty strings are treated as if <code>state</code> was omitted.</p>
     * @return state
     */

    @Nullable
    public String getState() {
        return this.state;
    }

    /**
     * builds TaxCategoryRemoveManagedTaxRateAction with checking for non-null required values
     * @return TaxCategoryRemoveManagedTaxRateAction
     */
    public TaxCategoryRemoveManagedTaxRateAction build() {
        Objects.requireNonNull(key, TaxCategoryRemoveManagedTaxRateAction.class + ": key is missing");
        Objects.requireNonNull(country, TaxCategoryRemoveManagedTaxRateAction.class + ": country is missing");
        return new TaxCategoryRemoveManagedTaxRateActionImpl(key, country, state);
    }

    /**
     * builds TaxCategoryRemoveManagedTaxRateAction without checking for non-null required values
     * @return TaxCategoryRemoveManagedTaxRateAction
     */
    public TaxCategoryRemoveManagedTaxRateAction buildUnchecked() {
        return new TaxCategoryRemoveManagedTaxRateActionImpl(key, country, state);
    }

    /**
     * factory method for an instance of TaxCategoryRemoveManagedTaxRateActionBuilder
     * @return builder
     */
    public static TaxCategoryRemoveManagedTaxRateActionBuilder of() {
        return new TaxCategoryRemoveManagedTaxRateActionBuilder();
    }

    /**
     * create builder for TaxCategoryRemoveManagedTaxRateAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static TaxCategoryRemoveManagedTaxRateActionBuilder of(
            final TaxCategoryRemoveManagedTaxRateAction template) {
        TaxCategoryRemoveManagedTaxRateActionBuilder builder = new TaxCategoryRemoveManagedTaxRateActionBuilder();
        builder.key = template.getKey();
        builder.country = template.getCountry();
        builder.state = template.getState();
        return builder;
    }

}
