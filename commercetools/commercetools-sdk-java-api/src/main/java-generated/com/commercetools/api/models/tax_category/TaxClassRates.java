
package com.commercetools.api.models.tax_category;

import java.time.*;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.annotation.Nullable;

import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>A tax class of a <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxCategory" rel="nofollow">TaxCategory</a> and the countries and states where it deviates from the base TaxRates.</p>
 *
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
@JsonDeserialize(as = TaxClassRatesImpl.class)
public interface TaxClassRates {

    /**
     *  <p>Key of the tax class. Set it as <code>taxClass</code> on a <a href="https://docs.commercetools.com/apis/ctp:api:type:Product" rel="nofollow">Product</a> or a Product Variant to apply the tax class. Unique within the TaxCategory.</p>
     * @return taxClass
     */
    @NotNull
    @JsonProperty("taxClass")
    public String getTaxClass();

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If empty, the tax class is declared without deviations and always uses the base TaxRates.</p>
     * @return rates
     */
    @NotNull
    @Valid
    @JsonProperty("rates")
    public List<TaxClassRate> getRates();

    /**
     *  <p>Key of the tax class. Set it as <code>taxClass</code> on a <a href="https://docs.commercetools.com/apis/ctp:api:type:Product" rel="nofollow">Product</a> or a Product Variant to apply the tax class. Unique within the TaxCategory.</p>
     * @param taxClass value to be set
     */

    public void setTaxClass(final String taxClass);

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If empty, the tax class is declared without deviations and always uses the base TaxRates.</p>
     * @param rates values to be set
     */

    @JsonIgnore
    public void setRates(final TaxClassRate... rates);

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If empty, the tax class is declared without deviations and always uses the base TaxRates.</p>
     * @param rates values to be set
     */

    public void setRates(final List<TaxClassRate> rates);

    /**
     * factory method
     * @return instance of TaxClassRates
     */
    public static TaxClassRates of() {
        return new TaxClassRatesImpl();
    }

    /**
     * factory method to create a shallow copy TaxClassRates
     * @param template instance to be copied
     * @return copy instance
     */
    public static TaxClassRates of(final TaxClassRates template) {
        TaxClassRatesImpl instance = new TaxClassRatesImpl();
        instance.setTaxClass(template.getTaxClass());
        instance.setRates(template.getRates());
        return instance;
    }

    public TaxClassRates copyDeep();

    /**
     * factory method to create a deep copy of TaxClassRates
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static TaxClassRates deepCopy(@Nullable final TaxClassRates template) {
        if (template == null) {
            return null;
        }
        TaxClassRatesImpl instance = new TaxClassRatesImpl();
        instance.setTaxClass(template.getTaxClass());
        instance.setRates(Optional.ofNullable(template.getRates())
                .map(t -> t.stream()
                        .map(com.commercetools.api.models.tax_category.TaxClassRate::deepCopy)
                        .collect(Collectors.toList()))
                .orElse(null));
        return instance;
    }

    /**
     * builder factory method for TaxClassRates
     * @return builder
     */
    public static TaxClassRatesBuilder builder() {
        return TaxClassRatesBuilder.of();
    }

    /**
     * create builder for TaxClassRates instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static TaxClassRatesBuilder builder(final TaxClassRates template) {
        return TaxClassRatesBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withTaxClassRates(Function<TaxClassRates, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<TaxClassRates> typeReference() {
        return new tools.jackson.core.type.TypeReference<TaxClassRates>() {
            @Override
            public String toString() {
                return "TypeReference<TaxClassRates>";
            }
        };
    }
}
