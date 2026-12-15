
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
 *  <p>Named TaxRates, such as <code>reduced</code>, that a tax class of a <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxCategory" rel="nofollow">TaxCategory</a> can apply instead of the base TaxRate of a country and state. Contains one TaxRate for each country and state it covers. The ManagedTaxRates do not need to cover the same countries and states as the base <code>rates</code>, or as other ManagedTaxRates.</p>
 *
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
@JsonDeserialize(as = ManagedTaxRatesImpl.class)
public interface ManagedTaxRates {

    /**
     *  <p>User-defined identifier of the ManagedTaxRates, unique within the TaxCategory. Referenced by the <code>managedRate</code> field of <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxClassRate" rel="nofollow">TaxClassRate</a>.</p>
     * @return key
     */
    @NotNull
    @JsonProperty("key")
    public String getKey();

    /**
     *  <p>TaxRates of the ManagedTaxRates, with at most one for each country and state. Each TaxRate has a unique ID across the base and managed TaxRates of the TaxCategory.</p>
     *  <p>The <code>includedInPrice</code> value of each TaxRate is inherited from the base TaxRate of the same <code>country</code> and <code>state</code>.</p>
     * @return rates
     */
    @NotNull
    @Valid
    @JsonProperty("rates")
    public List<TaxRate> getRates();

    /**
     *  <p>User-defined identifier of the ManagedTaxRates, unique within the TaxCategory. Referenced by the <code>managedRate</code> field of <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxClassRate" rel="nofollow">TaxClassRate</a>.</p>
     * @param key value to be set
     */

    public void setKey(final String key);

    /**
     *  <p>TaxRates of the ManagedTaxRates, with at most one for each country and state. Each TaxRate has a unique ID across the base and managed TaxRates of the TaxCategory.</p>
     *  <p>The <code>includedInPrice</code> value of each TaxRate is inherited from the base TaxRate of the same <code>country</code> and <code>state</code>.</p>
     * @param rates values to be set
     */

    @JsonIgnore
    public void setRates(final TaxRate... rates);

    /**
     *  <p>TaxRates of the ManagedTaxRates, with at most one for each country and state. Each TaxRate has a unique ID across the base and managed TaxRates of the TaxCategory.</p>
     *  <p>The <code>includedInPrice</code> value of each TaxRate is inherited from the base TaxRate of the same <code>country</code> and <code>state</code>.</p>
     * @param rates values to be set
     */

    public void setRates(final List<TaxRate> rates);

    /**
     * factory method
     * @return instance of ManagedTaxRates
     */
    public static ManagedTaxRates of() {
        return new ManagedTaxRatesImpl();
    }

    /**
     * factory method to create a shallow copy ManagedTaxRates
     * @param template instance to be copied
     * @return copy instance
     */
    public static ManagedTaxRates of(final ManagedTaxRates template) {
        ManagedTaxRatesImpl instance = new ManagedTaxRatesImpl();
        instance.setKey(template.getKey());
        instance.setRates(template.getRates());
        return instance;
    }

    public ManagedTaxRates copyDeep();

    /**
     * factory method to create a deep copy of ManagedTaxRates
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static ManagedTaxRates deepCopy(@Nullable final ManagedTaxRates template) {
        if (template == null) {
            return null;
        }
        ManagedTaxRatesImpl instance = new ManagedTaxRatesImpl();
        instance.setKey(template.getKey());
        instance.setRates(Optional.ofNullable(template.getRates())
                .map(t -> t.stream()
                        .map(com.commercetools.api.models.tax_category.TaxRate::deepCopy)
                        .collect(Collectors.toList()))
                .orElse(null));
        return instance;
    }

    /**
     * builder factory method for ManagedTaxRates
     * @return builder
     */
    public static ManagedTaxRatesBuilder builder() {
        return ManagedTaxRatesBuilder.of();
    }

    /**
     * create builder for ManagedTaxRates instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ManagedTaxRatesBuilder builder(final ManagedTaxRates template) {
        return ManagedTaxRatesBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withManagedTaxRates(Function<ManagedTaxRates, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<ManagedTaxRates> typeReference() {
        return new tools.jackson.core.type.TypeReference<ManagedTaxRates>() {
            @Override
            public String toString() {
                return "TypeReference<ManagedTaxRates>";
            }
        };
    }
}
