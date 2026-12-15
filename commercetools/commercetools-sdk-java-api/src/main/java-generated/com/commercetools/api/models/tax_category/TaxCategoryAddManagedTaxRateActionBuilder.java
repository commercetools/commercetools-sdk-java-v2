
package com.commercetools.api.models.tax_category;

import java.util.*;
import java.util.function.Function;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * TaxCategoryAddManagedTaxRateActionBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     TaxCategoryAddManagedTaxRateAction taxCategoryAddManagedTaxRateAction = TaxCategoryAddManagedTaxRateAction.builder()
 *             .key("{key}")
 *             .rate(rateBuilder -> rateBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class TaxCategoryAddManagedTaxRateActionBuilder implements Builder<TaxCategoryAddManagedTaxRateAction> {

    private String key;

    private com.commercetools.api.models.tax_category.ManagedTaxRateDraft rate;

    /**
     *  <p><code>key</code> of the ManagedTaxRates to add the TaxRate to.</p>
     * @param key value to be set
     * @return Builder
     */

    public TaxCategoryAddManagedTaxRateActionBuilder key(final String key) {
        this.key = key;
        return this;
    }

    /**
     *  <p>Value to append to the <code>rates</code> array of the ManagedTaxRates.</p>
     * @param builder function to build the rate value
     * @return Builder
     */

    public TaxCategoryAddManagedTaxRateActionBuilder rate(
            Function<com.commercetools.api.models.tax_category.ManagedTaxRateDraftBuilder, com.commercetools.api.models.tax_category.ManagedTaxRateDraftBuilder> builder) {
        this.rate = builder.apply(com.commercetools.api.models.tax_category.ManagedTaxRateDraftBuilder.of()).build();
        return this;
    }

    /**
     *  <p>Value to append to the <code>rates</code> array of the ManagedTaxRates.</p>
     * @param builder function to build the rate value
     * @return Builder
     */

    public TaxCategoryAddManagedTaxRateActionBuilder withRate(
            Function<com.commercetools.api.models.tax_category.ManagedTaxRateDraftBuilder, com.commercetools.api.models.tax_category.ManagedTaxRateDraft> builder) {
        this.rate = builder.apply(com.commercetools.api.models.tax_category.ManagedTaxRateDraftBuilder.of());
        return this;
    }

    /**
     *  <p>Value to append to the <code>rates</code> array of the ManagedTaxRates.</p>
     * @param rate value to be set
     * @return Builder
     */

    public TaxCategoryAddManagedTaxRateActionBuilder rate(
            final com.commercetools.api.models.tax_category.ManagedTaxRateDraft rate) {
        this.rate = rate;
        return this;
    }

    /**
     *  <p><code>key</code> of the ManagedTaxRates to add the TaxRate to.</p>
     * @return key
     */

    public String getKey() {
        return this.key;
    }

    /**
     *  <p>Value to append to the <code>rates</code> array of the ManagedTaxRates.</p>
     * @return rate
     */

    public com.commercetools.api.models.tax_category.ManagedTaxRateDraft getRate() {
        return this.rate;
    }

    /**
     * builds TaxCategoryAddManagedTaxRateAction with checking for non-null required values
     * @return TaxCategoryAddManagedTaxRateAction
     */
    public TaxCategoryAddManagedTaxRateAction build() {
        Objects.requireNonNull(key, TaxCategoryAddManagedTaxRateAction.class + ": key is missing");
        Objects.requireNonNull(rate, TaxCategoryAddManagedTaxRateAction.class + ": rate is missing");
        return new TaxCategoryAddManagedTaxRateActionImpl(key, rate);
    }

    /**
     * builds TaxCategoryAddManagedTaxRateAction without checking for non-null required values
     * @return TaxCategoryAddManagedTaxRateAction
     */
    public TaxCategoryAddManagedTaxRateAction buildUnchecked() {
        return new TaxCategoryAddManagedTaxRateActionImpl(key, rate);
    }

    /**
     * factory method for an instance of TaxCategoryAddManagedTaxRateActionBuilder
     * @return builder
     */
    public static TaxCategoryAddManagedTaxRateActionBuilder of() {
        return new TaxCategoryAddManagedTaxRateActionBuilder();
    }

    /**
     * create builder for TaxCategoryAddManagedTaxRateAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static TaxCategoryAddManagedTaxRateActionBuilder of(final TaxCategoryAddManagedTaxRateAction template) {
        TaxCategoryAddManagedTaxRateActionBuilder builder = new TaxCategoryAddManagedTaxRateActionBuilder();
        builder.key = template.getKey();
        builder.rate = template.getRate();
        return builder;
    }

}
