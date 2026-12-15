
package com.commercetools.api.models.tax_category;

import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * TaxClassRatesDraftBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     TaxClassRatesDraft taxClassRatesDraft = TaxClassRatesDraft.builder()
 *             .taxClass("{taxClass}")
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class TaxClassRatesDraftBuilder implements Builder<TaxClassRatesDraft> {

    private String taxClass;

    @Nullable
    private java.util.List<com.commercetools.api.models.tax_category.TaxClassRate> rates;

    /**
     *  <p>Key of the tax class.</p>
     *  <p>If the value is used by another tax class in the TaxCategory, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     * @param taxClass value to be set
     * @return Builder
     */

    public TaxClassRatesDraftBuilder taxClass(final String taxClass) {
        this.taxClass = taxClass;
        return this;
    }

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If omitted, the tax class is declared without deviations.</p>
     * @param rates value to be set
     * @return Builder
     */

    public TaxClassRatesDraftBuilder rates(
            @Nullable final com.commercetools.api.models.tax_category.TaxClassRate... rates) {
        this.rates = new ArrayList<>(Arrays.asList(rates));
        return this;
    }

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If omitted, the tax class is declared without deviations.</p>
     * @param rates value to be set
     * @return Builder
     */

    public TaxClassRatesDraftBuilder rates(
            @Nullable final java.util.List<com.commercetools.api.models.tax_category.TaxClassRate> rates) {
        this.rates = rates;
        return this;
    }

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If omitted, the tax class is declared without deviations.</p>
     * @param rates value to be set
     * @return Builder
     */

    public TaxClassRatesDraftBuilder plusRates(
            @Nullable final com.commercetools.api.models.tax_category.TaxClassRate... rates) {
        if (this.rates == null) {
            this.rates = new ArrayList<>();
        }
        this.rates.addAll(Arrays.asList(rates));
        return this;
    }

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If omitted, the tax class is declared without deviations.</p>
     * @param builder function to build the rates value
     * @return Builder
     */

    public TaxClassRatesDraftBuilder plusRates(
            Function<com.commercetools.api.models.tax_category.TaxClassRateBuilder, com.commercetools.api.models.tax_category.TaxClassRateBuilder> builder) {
        if (this.rates == null) {
            this.rates = new ArrayList<>();
        }
        this.rates.add(builder.apply(com.commercetools.api.models.tax_category.TaxClassRateBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If omitted, the tax class is declared without deviations.</p>
     * @param builder function to build the rates value
     * @return Builder
     */

    public TaxClassRatesDraftBuilder withRates(
            Function<com.commercetools.api.models.tax_category.TaxClassRateBuilder, com.commercetools.api.models.tax_category.TaxClassRateBuilder> builder) {
        this.rates = new ArrayList<>();
        this.rates.add(builder.apply(com.commercetools.api.models.tax_category.TaxClassRateBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If omitted, the tax class is declared without deviations.</p>
     * @param builder function to build the rates value
     * @return Builder
     */

    public TaxClassRatesDraftBuilder addRates(
            Function<com.commercetools.api.models.tax_category.TaxClassRateBuilder, com.commercetools.api.models.tax_category.TaxClassRate> builder) {
        return plusRates(builder.apply(com.commercetools.api.models.tax_category.TaxClassRateBuilder.of()));
    }

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If omitted, the tax class is declared without deviations.</p>
     * @param builder function to build the rates value
     * @return Builder
     */

    public TaxClassRatesDraftBuilder setRates(
            Function<com.commercetools.api.models.tax_category.TaxClassRateBuilder, com.commercetools.api.models.tax_category.TaxClassRate> builder) {
        return rates(builder.apply(com.commercetools.api.models.tax_category.TaxClassRateBuilder.of()));
    }

    /**
     *  <p>Key of the tax class.</p>
     *  <p>If the value is used by another tax class in the TaxCategory, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     * @return taxClass
     */

    public String getTaxClass() {
        return this.taxClass;
    }

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If omitted, the tax class is declared without deviations.</p>
     * @return rates
     */

    @Nullable
    public java.util.List<com.commercetools.api.models.tax_category.TaxClassRate> getRates() {
        return this.rates;
    }

    /**
     * builds TaxClassRatesDraft with checking for non-null required values
     * @return TaxClassRatesDraft
     */
    public TaxClassRatesDraft build() {
        Objects.requireNonNull(taxClass, TaxClassRatesDraft.class + ": taxClass is missing");
        return new TaxClassRatesDraftImpl(taxClass, rates);
    }

    /**
     * builds TaxClassRatesDraft without checking for non-null required values
     * @return TaxClassRatesDraft
     */
    public TaxClassRatesDraft buildUnchecked() {
        return new TaxClassRatesDraftImpl(taxClass, rates);
    }

    /**
     * factory method for an instance of TaxClassRatesDraftBuilder
     * @return builder
     */
    public static TaxClassRatesDraftBuilder of() {
        return new TaxClassRatesDraftBuilder();
    }

    /**
     * create builder for TaxClassRatesDraft instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static TaxClassRatesDraftBuilder of(final TaxClassRatesDraft template) {
        TaxClassRatesDraftBuilder builder = new TaxClassRatesDraftBuilder();
        builder.taxClass = template.getTaxClass();
        builder.rates = template.getRates();
        return builder;
    }

}
