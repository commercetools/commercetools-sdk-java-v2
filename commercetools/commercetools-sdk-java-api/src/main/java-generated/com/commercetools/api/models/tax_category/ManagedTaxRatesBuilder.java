
package com.commercetools.api.models.tax_category;

import java.util.*;
import java.util.function.Function;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * ManagedTaxRatesBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     ManagedTaxRates managedTaxRates = ManagedTaxRates.builder()
 *             .key("{key}")
 *             .plusRates(ratesBuilder -> ratesBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class ManagedTaxRatesBuilder implements Builder<ManagedTaxRates> {

    private String key;

    private java.util.List<com.commercetools.api.models.tax_category.TaxRate> rates;

    /**
     *  <p>User-defined identifier of the ManagedTaxRates, unique within the TaxCategory. Referenced by the <code>managedRate</code> field of <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxClassRate" rel="nofollow">TaxClassRate</a>.</p>
     * @param key value to be set
     * @return Builder
     */

    public ManagedTaxRatesBuilder key(final String key) {
        this.key = key;
        return this;
    }

    /**
     *  <p>TaxRates of the ManagedTaxRates, with at most one for each country and state. Each TaxRate has a unique ID across the base and managed TaxRates of the TaxCategory.</p>
     *  <p>The <code>includedInPrice</code> value of each TaxRate is inherited from the base TaxRate of the same <code>country</code> and <code>state</code>.</p>
     * @param rates value to be set
     * @return Builder
     */

    public ManagedTaxRatesBuilder rates(final com.commercetools.api.models.tax_category.TaxRate... rates) {
        this.rates = new ArrayList<>(Arrays.asList(rates));
        return this;
    }

    /**
     *  <p>TaxRates of the ManagedTaxRates, with at most one for each country and state. Each TaxRate has a unique ID across the base and managed TaxRates of the TaxCategory.</p>
     *  <p>The <code>includedInPrice</code> value of each TaxRate is inherited from the base TaxRate of the same <code>country</code> and <code>state</code>.</p>
     * @param rates value to be set
     * @return Builder
     */

    public ManagedTaxRatesBuilder rates(final java.util.List<com.commercetools.api.models.tax_category.TaxRate> rates) {
        this.rates = rates;
        return this;
    }

    /**
     *  <p>TaxRates of the ManagedTaxRates, with at most one for each country and state. Each TaxRate has a unique ID across the base and managed TaxRates of the TaxCategory.</p>
     *  <p>The <code>includedInPrice</code> value of each TaxRate is inherited from the base TaxRate of the same <code>country</code> and <code>state</code>.</p>
     * @param rates value to be set
     * @return Builder
     */

    public ManagedTaxRatesBuilder plusRates(final com.commercetools.api.models.tax_category.TaxRate... rates) {
        if (this.rates == null) {
            this.rates = new ArrayList<>();
        }
        this.rates.addAll(Arrays.asList(rates));
        return this;
    }

    /**
     *  <p>TaxRates of the ManagedTaxRates, with at most one for each country and state. Each TaxRate has a unique ID across the base and managed TaxRates of the TaxCategory.</p>
     *  <p>The <code>includedInPrice</code> value of each TaxRate is inherited from the base TaxRate of the same <code>country</code> and <code>state</code>.</p>
     * @param builder function to build the rates value
     * @return Builder
     */

    public ManagedTaxRatesBuilder plusRates(
            Function<com.commercetools.api.models.tax_category.TaxRateBuilder, com.commercetools.api.models.tax_category.TaxRateBuilder> builder) {
        if (this.rates == null) {
            this.rates = new ArrayList<>();
        }
        this.rates.add(builder.apply(com.commercetools.api.models.tax_category.TaxRateBuilder.of()).build());
        return this;
    }

    /**
     *  <p>TaxRates of the ManagedTaxRates, with at most one for each country and state. Each TaxRate has a unique ID across the base and managed TaxRates of the TaxCategory.</p>
     *  <p>The <code>includedInPrice</code> value of each TaxRate is inherited from the base TaxRate of the same <code>country</code> and <code>state</code>.</p>
     * @param builder function to build the rates value
     * @return Builder
     */

    public ManagedTaxRatesBuilder withRates(
            Function<com.commercetools.api.models.tax_category.TaxRateBuilder, com.commercetools.api.models.tax_category.TaxRateBuilder> builder) {
        this.rates = new ArrayList<>();
        this.rates.add(builder.apply(com.commercetools.api.models.tax_category.TaxRateBuilder.of()).build());
        return this;
    }

    /**
     *  <p>TaxRates of the ManagedTaxRates, with at most one for each country and state. Each TaxRate has a unique ID across the base and managed TaxRates of the TaxCategory.</p>
     *  <p>The <code>includedInPrice</code> value of each TaxRate is inherited from the base TaxRate of the same <code>country</code> and <code>state</code>.</p>
     * @param builder function to build the rates value
     * @return Builder
     */

    public ManagedTaxRatesBuilder addRates(
            Function<com.commercetools.api.models.tax_category.TaxRateBuilder, com.commercetools.api.models.tax_category.TaxRate> builder) {
        return plusRates(builder.apply(com.commercetools.api.models.tax_category.TaxRateBuilder.of()));
    }

    /**
     *  <p>TaxRates of the ManagedTaxRates, with at most one for each country and state. Each TaxRate has a unique ID across the base and managed TaxRates of the TaxCategory.</p>
     *  <p>The <code>includedInPrice</code> value of each TaxRate is inherited from the base TaxRate of the same <code>country</code> and <code>state</code>.</p>
     * @param builder function to build the rates value
     * @return Builder
     */

    public ManagedTaxRatesBuilder setRates(
            Function<com.commercetools.api.models.tax_category.TaxRateBuilder, com.commercetools.api.models.tax_category.TaxRate> builder) {
        return rates(builder.apply(com.commercetools.api.models.tax_category.TaxRateBuilder.of()));
    }

    /**
     *  <p>User-defined identifier of the ManagedTaxRates, unique within the TaxCategory. Referenced by the <code>managedRate</code> field of <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxClassRate" rel="nofollow">TaxClassRate</a>.</p>
     * @return key
     */

    public String getKey() {
        return this.key;
    }

    /**
     *  <p>TaxRates of the ManagedTaxRates, with at most one for each country and state. Each TaxRate has a unique ID across the base and managed TaxRates of the TaxCategory.</p>
     *  <p>The <code>includedInPrice</code> value of each TaxRate is inherited from the base TaxRate of the same <code>country</code> and <code>state</code>.</p>
     * @return rates
     */

    public java.util.List<com.commercetools.api.models.tax_category.TaxRate> getRates() {
        return this.rates;
    }

    /**
     * builds ManagedTaxRates with checking for non-null required values
     * @return ManagedTaxRates
     */
    public ManagedTaxRates build() {
        Objects.requireNonNull(key, ManagedTaxRates.class + ": key is missing");
        Objects.requireNonNull(rates, ManagedTaxRates.class + ": rates is missing");
        return new ManagedTaxRatesImpl(key, rates);
    }

    /**
     * builds ManagedTaxRates without checking for non-null required values
     * @return ManagedTaxRates
     */
    public ManagedTaxRates buildUnchecked() {
        return new ManagedTaxRatesImpl(key, rates);
    }

    /**
     * factory method for an instance of ManagedTaxRatesBuilder
     * @return builder
     */
    public static ManagedTaxRatesBuilder of() {
        return new ManagedTaxRatesBuilder();
    }

    /**
     * create builder for ManagedTaxRates instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ManagedTaxRatesBuilder of(final ManagedTaxRates template) {
        ManagedTaxRatesBuilder builder = new ManagedTaxRatesBuilder();
        builder.key = template.getKey();
        builder.rates = template.getRates();
        return builder;
    }

}
