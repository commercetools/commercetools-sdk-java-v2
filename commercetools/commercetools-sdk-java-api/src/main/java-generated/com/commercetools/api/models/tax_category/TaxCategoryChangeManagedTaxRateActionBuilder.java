
package com.commercetools.api.models.tax_category;

import java.util.*;
import java.util.function.Function;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * TaxCategoryChangeManagedTaxRateActionBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     TaxCategoryChangeManagedTaxRateAction taxCategoryChangeManagedTaxRateAction = TaxCategoryChangeManagedTaxRateAction.builder()
 *             .key("{key}")
 *             .rate(rateBuilder -> rateBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class TaxCategoryChangeManagedTaxRateActionBuilder implements Builder<TaxCategoryChangeManagedTaxRateAction> {

    private String key;

    private com.commercetools.api.models.tax_category.ManagedTaxRateDraft rate;

    /**
     *  <p><code>key</code> of the ManagedTaxRates to update.</p>
     * @param key value to be set
     * @return Builder
     */

    public TaxCategoryChangeManagedTaxRateActionBuilder key(final String key) {
        this.key = key;
        return this;
    }

    /**
     *  <p>New values of the TaxRate. The <code>country</code> and <code>state</code> identify the TaxRate to change.</p>
     *  <p>If the ManagedTaxRates have no TaxRate for the <code>key</code>, <code>country</code>, and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param builder function to build the rate value
     * @return Builder
     */

    public TaxCategoryChangeManagedTaxRateActionBuilder rate(
            Function<com.commercetools.api.models.tax_category.ManagedTaxRateDraftBuilder, com.commercetools.api.models.tax_category.ManagedTaxRateDraftBuilder> builder) {
        this.rate = builder.apply(com.commercetools.api.models.tax_category.ManagedTaxRateDraftBuilder.of()).build();
        return this;
    }

    /**
     *  <p>New values of the TaxRate. The <code>country</code> and <code>state</code> identify the TaxRate to change.</p>
     *  <p>If the ManagedTaxRates have no TaxRate for the <code>key</code>, <code>country</code>, and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param builder function to build the rate value
     * @return Builder
     */

    public TaxCategoryChangeManagedTaxRateActionBuilder withRate(
            Function<com.commercetools.api.models.tax_category.ManagedTaxRateDraftBuilder, com.commercetools.api.models.tax_category.ManagedTaxRateDraft> builder) {
        this.rate = builder.apply(com.commercetools.api.models.tax_category.ManagedTaxRateDraftBuilder.of());
        return this;
    }

    /**
     *  <p>New values of the TaxRate. The <code>country</code> and <code>state</code> identify the TaxRate to change.</p>
     *  <p>If the ManagedTaxRates have no TaxRate for the <code>key</code>, <code>country</code>, and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param rate value to be set
     * @return Builder
     */

    public TaxCategoryChangeManagedTaxRateActionBuilder rate(
            final com.commercetools.api.models.tax_category.ManagedTaxRateDraft rate) {
        this.rate = rate;
        return this;
    }

    /**
     *  <p><code>key</code> of the ManagedTaxRates to update.</p>
     * @return key
     */

    public String getKey() {
        return this.key;
    }

    /**
     *  <p>New values of the TaxRate. The <code>country</code> and <code>state</code> identify the TaxRate to change.</p>
     *  <p>If the ManagedTaxRates have no TaxRate for the <code>key</code>, <code>country</code>, and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @return rate
     */

    public com.commercetools.api.models.tax_category.ManagedTaxRateDraft getRate() {
        return this.rate;
    }

    /**
     * builds TaxCategoryChangeManagedTaxRateAction with checking for non-null required values
     * @return TaxCategoryChangeManagedTaxRateAction
     */
    public TaxCategoryChangeManagedTaxRateAction build() {
        Objects.requireNonNull(key, TaxCategoryChangeManagedTaxRateAction.class + ": key is missing");
        Objects.requireNonNull(rate, TaxCategoryChangeManagedTaxRateAction.class + ": rate is missing");
        return new TaxCategoryChangeManagedTaxRateActionImpl(key, rate);
    }

    /**
     * builds TaxCategoryChangeManagedTaxRateAction without checking for non-null required values
     * @return TaxCategoryChangeManagedTaxRateAction
     */
    public TaxCategoryChangeManagedTaxRateAction buildUnchecked() {
        return new TaxCategoryChangeManagedTaxRateActionImpl(key, rate);
    }

    /**
     * factory method for an instance of TaxCategoryChangeManagedTaxRateActionBuilder
     * @return builder
     */
    public static TaxCategoryChangeManagedTaxRateActionBuilder of() {
        return new TaxCategoryChangeManagedTaxRateActionBuilder();
    }

    /**
     * create builder for TaxCategoryChangeManagedTaxRateAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static TaxCategoryChangeManagedTaxRateActionBuilder of(
            final TaxCategoryChangeManagedTaxRateAction template) {
        TaxCategoryChangeManagedTaxRateActionBuilder builder = new TaxCategoryChangeManagedTaxRateActionBuilder();
        builder.key = template.getKey();
        builder.rate = template.getRate();
        return builder;
    }

}
