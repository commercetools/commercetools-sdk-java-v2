
package com.commercetools.api.models.tax_category;

import java.util.*;
import java.util.function.Function;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * TaxClassRatesBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     TaxClassRates taxClassRates = TaxClassRates.builder()
 *             .taxClass("{taxClass}")
 *             .plusRates(ratesBuilder -> ratesBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class TaxClassRatesBuilder implements Builder<TaxClassRates> {

    private String taxClass;

    private java.util.List<com.commercetools.api.models.tax_category.TaxClassRate> rates;

    /**
     *  <p>Key of the tax class. Set it as <code>taxClass</code> on a <a href="https://docs.commercetools.com/apis/ctp:api:type:Product" rel="nofollow">Product</a> or a Product Variant to apply the tax class. Unique within the TaxCategory.</p>
     * @param taxClass value to be set
     * @return Builder
     */

    public TaxClassRatesBuilder taxClass(final String taxClass) {
        this.taxClass = taxClass;
        return this;
    }

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If empty, the tax class is declared without deviations and always uses the base TaxRates.</p>
     * @param rates value to be set
     * @return Builder
     */

    public TaxClassRatesBuilder rates(final com.commercetools.api.models.tax_category.TaxClassRate... rates) {
        this.rates = new ArrayList<>(Arrays.asList(rates));
        return this;
    }

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If empty, the tax class is declared without deviations and always uses the base TaxRates.</p>
     * @param rates value to be set
     * @return Builder
     */

    public TaxClassRatesBuilder rates(
            final java.util.List<com.commercetools.api.models.tax_category.TaxClassRate> rates) {
        this.rates = rates;
        return this;
    }

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If empty, the tax class is declared without deviations and always uses the base TaxRates.</p>
     * @param rates value to be set
     * @return Builder
     */

    public TaxClassRatesBuilder plusRates(final com.commercetools.api.models.tax_category.TaxClassRate... rates) {
        if (this.rates == null) {
            this.rates = new ArrayList<>();
        }
        this.rates.addAll(Arrays.asList(rates));
        return this;
    }

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If empty, the tax class is declared without deviations and always uses the base TaxRates.</p>
     * @param builder function to build the rates value
     * @return Builder
     */

    public TaxClassRatesBuilder plusRates(
            Function<com.commercetools.api.models.tax_category.TaxClassRateBuilder, com.commercetools.api.models.tax_category.TaxClassRateBuilder> builder) {
        if (this.rates == null) {
            this.rates = new ArrayList<>();
        }
        this.rates.add(builder.apply(com.commercetools.api.models.tax_category.TaxClassRateBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If empty, the tax class is declared without deviations and always uses the base TaxRates.</p>
     * @param builder function to build the rates value
     * @return Builder
     */

    public TaxClassRatesBuilder withRates(
            Function<com.commercetools.api.models.tax_category.TaxClassRateBuilder, com.commercetools.api.models.tax_category.TaxClassRateBuilder> builder) {
        this.rates = new ArrayList<>();
        this.rates.add(builder.apply(com.commercetools.api.models.tax_category.TaxClassRateBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If empty, the tax class is declared without deviations and always uses the base TaxRates.</p>
     * @param builder function to build the rates value
     * @return Builder
     */

    public TaxClassRatesBuilder addRates(
            Function<com.commercetools.api.models.tax_category.TaxClassRateBuilder, com.commercetools.api.models.tax_category.TaxClassRate> builder) {
        return plusRates(builder.apply(com.commercetools.api.models.tax_category.TaxClassRateBuilder.of()));
    }

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If empty, the tax class is declared without deviations and always uses the base TaxRates.</p>
     * @param builder function to build the rates value
     * @return Builder
     */

    public TaxClassRatesBuilder setRates(
            Function<com.commercetools.api.models.tax_category.TaxClassRateBuilder, com.commercetools.api.models.tax_category.TaxClassRate> builder) {
        return rates(builder.apply(com.commercetools.api.models.tax_category.TaxClassRateBuilder.of()));
    }

    /**
     *  <p>Key of the tax class. Set it as <code>taxClass</code> on a <a href="https://docs.commercetools.com/apis/ctp:api:type:Product" rel="nofollow">Product</a> or a Product Variant to apply the tax class. Unique within the TaxCategory.</p>
     * @return taxClass
     */

    public String getTaxClass() {
        return this.taxClass;
    }

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If empty, the tax class is declared without deviations and always uses the base TaxRates.</p>
     * @return rates
     */

    public java.util.List<com.commercetools.api.models.tax_category.TaxClassRate> getRates() {
        return this.rates;
    }

    /**
     * builds TaxClassRates with checking for non-null required values
     * @return TaxClassRates
     */
    public TaxClassRates build() {
        Objects.requireNonNull(taxClass, TaxClassRates.class + ": taxClass is missing");
        Objects.requireNonNull(rates, TaxClassRates.class + ": rates is missing");
        return new TaxClassRatesImpl(taxClass, rates);
    }

    /**
     * builds TaxClassRates without checking for non-null required values
     * @return TaxClassRates
     */
    public TaxClassRates buildUnchecked() {
        return new TaxClassRatesImpl(taxClass, rates);
    }

    /**
     * factory method for an instance of TaxClassRatesBuilder
     * @return builder
     */
    public static TaxClassRatesBuilder of() {
        return new TaxClassRatesBuilder();
    }

    /**
     * create builder for TaxClassRates instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static TaxClassRatesBuilder of(final TaxClassRates template) {
        TaxClassRatesBuilder builder = new TaxClassRatesBuilder();
        builder.taxClass = template.getTaxClass();
        builder.rates = template.getRates();
        return builder;
    }

}
