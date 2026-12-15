
package com.commercetools.api.models.tax_category;

import java.util.*;

import javax.annotation.Nullable;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * TaxClassRateBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     TaxClassRate taxClassRate = TaxClassRate.builder()
 *             .country("{country}")
 *             .managedRate("{managedRate}")
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class TaxClassRateBuilder implements Builder<TaxClassRate> {

    private String country;

    @Nullable
    private String state;

    private String managedRate;

    /**
     *  <p>Country in which the TaxClassRate applies in <span>ISO 3166-1 alpha-2</span> format.</p>
     *  <p>If the provided combination of <code>country</code> and <code>state</code> exists more than once for the tax class, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     * @param country value to be set
     * @return Builder
     */

    public TaxClassRateBuilder country(final String country) {
        this.country = country;
        return this;
    }

    /**
     *  <p>State within the country. The value is case-sensitive and must use the same casing as the <code>state</code> value in the Cart <code>shippingAddress</code>. Empty strings are treated as if <code>state</code> was omitted.</p>
     * @param state value to be set
     * @return Builder
     */

    public TaxClassRateBuilder state(@Nullable final String state) {
        this.state = state;
        return this;
    }

    /**
     *  <p><code>key</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> whose TaxRate for the same <code>country</code> and <code>state</code> applies to the tax class.</p>
     *  <p>If the ManagedTaxRates with this <code>key</code> have no TaxRate for the <code>country</code> and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param managedRate value to be set
     * @return Builder
     */

    public TaxClassRateBuilder managedRate(final String managedRate) {
        this.managedRate = managedRate;
        return this;
    }

    /**
     *  <p>Country in which the TaxClassRate applies in <span>ISO 3166-1 alpha-2</span> format.</p>
     *  <p>If the provided combination of <code>country</code> and <code>state</code> exists more than once for the tax class, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     * @return country
     */

    public String getCountry() {
        return this.country;
    }

    /**
     *  <p>State within the country. The value is case-sensitive and must use the same casing as the <code>state</code> value in the Cart <code>shippingAddress</code>. Empty strings are treated as if <code>state</code> was omitted.</p>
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
     * builds TaxClassRate with checking for non-null required values
     * @return TaxClassRate
     */
    public TaxClassRate build() {
        Objects.requireNonNull(country, TaxClassRate.class + ": country is missing");
        Objects.requireNonNull(managedRate, TaxClassRate.class + ": managedRate is missing");
        return new TaxClassRateImpl(country, state, managedRate);
    }

    /**
     * builds TaxClassRate without checking for non-null required values
     * @return TaxClassRate
     */
    public TaxClassRate buildUnchecked() {
        return new TaxClassRateImpl(country, state, managedRate);
    }

    /**
     * factory method for an instance of TaxClassRateBuilder
     * @return builder
     */
    public static TaxClassRateBuilder of() {
        return new TaxClassRateBuilder();
    }

    /**
     * create builder for TaxClassRate instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static TaxClassRateBuilder of(final TaxClassRate template) {
        TaxClassRateBuilder builder = new TaxClassRateBuilder();
        builder.country = template.getCountry();
        builder.state = template.getState();
        builder.managedRate = template.getManagedRate();
        return builder;
    }

}
