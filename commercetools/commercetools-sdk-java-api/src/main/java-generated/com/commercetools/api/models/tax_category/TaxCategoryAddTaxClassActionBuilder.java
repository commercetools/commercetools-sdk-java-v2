
package com.commercetools.api.models.tax_category;

import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * TaxCategoryAddTaxClassActionBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     TaxCategoryAddTaxClassAction taxCategoryAddTaxClassAction = TaxCategoryAddTaxClassAction.builder()
 *             .taxClass("{taxClass}")
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class TaxCategoryAddTaxClassActionBuilder implements Builder<TaxCategoryAddTaxClassAction> {

    private String taxClass;

    @Nullable
    private java.util.List<com.commercetools.api.models.tax_category.TaxClassRate> rates;

    /**
     *  <p>Key of the tax class to add.</p>
     *  <p>If the value is used by another tax class in the TaxCategory, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     * @param taxClass value to be set
     * @return Builder
     */

    public TaxCategoryAddTaxClassActionBuilder taxClass(final String taxClass) {
        this.taxClass = taxClass;
        return this;
    }

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If omitted, the tax class is declared without deviations.</p>
     * @param rates value to be set
     * @return Builder
     */

    public TaxCategoryAddTaxClassActionBuilder rates(
            @Nullable final com.commercetools.api.models.tax_category.TaxClassRate... rates) {
        this.rates = new ArrayList<>(Arrays.asList(rates));
        return this;
    }

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If omitted, the tax class is declared without deviations.</p>
     * @param rates value to be set
     * @return Builder
     */

    public TaxCategoryAddTaxClassActionBuilder rates(
            @Nullable final java.util.List<com.commercetools.api.models.tax_category.TaxClassRate> rates) {
        this.rates = rates;
        return this;
    }

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If omitted, the tax class is declared without deviations.</p>
     * @param rates value to be set
     * @return Builder
     */

    public TaxCategoryAddTaxClassActionBuilder plusRates(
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

    public TaxCategoryAddTaxClassActionBuilder plusRates(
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

    public TaxCategoryAddTaxClassActionBuilder withRates(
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

    public TaxCategoryAddTaxClassActionBuilder addRates(
            Function<com.commercetools.api.models.tax_category.TaxClassRateBuilder, com.commercetools.api.models.tax_category.TaxClassRate> builder) {
        return plusRates(builder.apply(com.commercetools.api.models.tax_category.TaxClassRateBuilder.of()));
    }

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If omitted, the tax class is declared without deviations.</p>
     * @param builder function to build the rates value
     * @return Builder
     */

    public TaxCategoryAddTaxClassActionBuilder setRates(
            Function<com.commercetools.api.models.tax_category.TaxClassRateBuilder, com.commercetools.api.models.tax_category.TaxClassRate> builder) {
        return rates(builder.apply(com.commercetools.api.models.tax_category.TaxClassRateBuilder.of()));
    }

    /**
     *  <p>Key of the tax class to add.</p>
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
     * builds TaxCategoryAddTaxClassAction with checking for non-null required values
     * @return TaxCategoryAddTaxClassAction
     */
    public TaxCategoryAddTaxClassAction build() {
        Objects.requireNonNull(taxClass, TaxCategoryAddTaxClassAction.class + ": taxClass is missing");
        return new TaxCategoryAddTaxClassActionImpl(taxClass, rates);
    }

    /**
     * builds TaxCategoryAddTaxClassAction without checking for non-null required values
     * @return TaxCategoryAddTaxClassAction
     */
    public TaxCategoryAddTaxClassAction buildUnchecked() {
        return new TaxCategoryAddTaxClassActionImpl(taxClass, rates);
    }

    /**
     * factory method for an instance of TaxCategoryAddTaxClassActionBuilder
     * @return builder
     */
    public static TaxCategoryAddTaxClassActionBuilder of() {
        return new TaxCategoryAddTaxClassActionBuilder();
    }

    /**
     * create builder for TaxCategoryAddTaxClassAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static TaxCategoryAddTaxClassActionBuilder of(final TaxCategoryAddTaxClassAction template) {
        TaxCategoryAddTaxClassActionBuilder builder = new TaxCategoryAddTaxClassActionBuilder();
        builder.taxClass = template.getTaxClass();
        builder.rates = template.getRates();
        return builder;
    }

}
