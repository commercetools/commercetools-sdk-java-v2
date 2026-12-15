
package com.commercetools.api.models.tax_category;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>The tax treatment of a tax class for one country and state.</p>
 *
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
@JsonDeserialize(as = TaxClassRateImpl.class)
public interface TaxClassRate {

    /**
     *  <p>Country in which the TaxClassRate applies in <span>ISO 3166-1 alpha-2</span> format.</p>
     *  <p>If the provided combination of <code>country</code> and <code>state</code> exists more than once for the tax class, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     * @return country
     */
    @NotNull
    @JsonProperty("country")
    public String getCountry();

    /**
     *  <p>State within the country. The value is case-sensitive and must use the same casing as the <code>state</code> value in the Cart <code>shippingAddress</code>. Empty strings are treated as if <code>state</code> was omitted.</p>
     * @return state
     */

    @JsonProperty("state")
    public String getState();

    /**
     *  <p><code>key</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> whose TaxRate for the same <code>country</code> and <code>state</code> applies to the tax class.</p>
     *  <p>If the ManagedTaxRates with this <code>key</code> have no TaxRate for the <code>country</code> and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @return managedRate
     */
    @NotNull
    @JsonProperty("managedRate")
    public String getManagedRate();

    /**
     *  <p>Country in which the TaxClassRate applies in <span>ISO 3166-1 alpha-2</span> format.</p>
     *  <p>If the provided combination of <code>country</code> and <code>state</code> exists more than once for the tax class, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     * @param country value to be set
     */

    public void setCountry(final String country);

    /**
     *  <p>State within the country. The value is case-sensitive and must use the same casing as the <code>state</code> value in the Cart <code>shippingAddress</code>. Empty strings are treated as if <code>state</code> was omitted.</p>
     * @param state value to be set
     */

    public void setState(final String state);

    /**
     *  <p><code>key</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> whose TaxRate for the same <code>country</code> and <code>state</code> applies to the tax class.</p>
     *  <p>If the ManagedTaxRates with this <code>key</code> have no TaxRate for the <code>country</code> and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param managedRate value to be set
     */

    public void setManagedRate(final String managedRate);

    /**
     * factory method
     * @return instance of TaxClassRate
     */
    public static TaxClassRate of() {
        return new TaxClassRateImpl();
    }

    /**
     * factory method to create a shallow copy TaxClassRate
     * @param template instance to be copied
     * @return copy instance
     */
    public static TaxClassRate of(final TaxClassRate template) {
        TaxClassRateImpl instance = new TaxClassRateImpl();
        instance.setCountry(template.getCountry());
        instance.setState(template.getState());
        instance.setManagedRate(template.getManagedRate());
        return instance;
    }

    public TaxClassRate copyDeep();

    /**
     * factory method to create a deep copy of TaxClassRate
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static TaxClassRate deepCopy(@Nullable final TaxClassRate template) {
        if (template == null) {
            return null;
        }
        TaxClassRateImpl instance = new TaxClassRateImpl();
        instance.setCountry(template.getCountry());
        instance.setState(template.getState());
        instance.setManagedRate(template.getManagedRate());
        return instance;
    }

    /**
     * builder factory method for TaxClassRate
     * @return builder
     */
    public static TaxClassRateBuilder builder() {
        return TaxClassRateBuilder.of();
    }

    /**
     * create builder for TaxClassRate instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static TaxClassRateBuilder builder(final TaxClassRate template) {
        return TaxClassRateBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withTaxClassRate(Function<TaxClassRate, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<TaxClassRate> typeReference() {
        return new tools.jackson.core.type.TypeReference<TaxClassRate>() {
            @Override
            public String toString() {
                return "TypeReference<TaxClassRate>";
            }
        };
    }
}
