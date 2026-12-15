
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
 * TaxClassRatesDraft
 *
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
@JsonDeserialize(as = TaxClassRatesDraftImpl.class)
public interface TaxClassRatesDraft extends io.vrap.rmf.base.client.Draft<TaxClassRatesDraft> {

    /**
     *  <p>Key of the tax class.</p>
     *  <p>If the value is used by another tax class in the TaxCategory, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     * @return taxClass
     */
    @NotNull
    @JsonProperty("taxClass")
    public String getTaxClass();

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If omitted, the tax class is declared without deviations.</p>
     * @return rates
     */
    @Valid
    @JsonProperty("rates")
    public List<TaxClassRate> getRates();

    /**
     *  <p>Key of the tax class.</p>
     *  <p>If the value is used by another tax class in the TaxCategory, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     * @param taxClass value to be set
     */

    public void setTaxClass(final String taxClass);

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If omitted, the tax class is declared without deviations.</p>
     * @param rates values to be set
     */

    @JsonIgnore
    public void setRates(final TaxClassRate... rates);

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If omitted, the tax class is declared without deviations.</p>
     * @param rates values to be set
     */

    public void setRates(final List<TaxClassRate> rates);

    /**
     * factory method
     * @return instance of TaxClassRatesDraft
     */
    public static TaxClassRatesDraft of() {
        return new TaxClassRatesDraftImpl();
    }

    /**
     * factory method to create a shallow copy TaxClassRatesDraft
     * @param template instance to be copied
     * @return copy instance
     */
    public static TaxClassRatesDraft of(final TaxClassRatesDraft template) {
        TaxClassRatesDraftImpl instance = new TaxClassRatesDraftImpl();
        instance.setTaxClass(template.getTaxClass());
        instance.setRates(template.getRates());
        return instance;
    }

    public TaxClassRatesDraft copyDeep();

    /**
     * factory method to create a deep copy of TaxClassRatesDraft
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static TaxClassRatesDraft deepCopy(@Nullable final TaxClassRatesDraft template) {
        if (template == null) {
            return null;
        }
        TaxClassRatesDraftImpl instance = new TaxClassRatesDraftImpl();
        instance.setTaxClass(template.getTaxClass());
        instance.setRates(Optional.ofNullable(template.getRates())
                .map(t -> t.stream()
                        .map(com.commercetools.api.models.tax_category.TaxClassRate::deepCopy)
                        .collect(Collectors.toList()))
                .orElse(null));
        return instance;
    }

    /**
     * builder factory method for TaxClassRatesDraft
     * @return builder
     */
    public static TaxClassRatesDraftBuilder builder() {
        return TaxClassRatesDraftBuilder.of();
    }

    /**
     * create builder for TaxClassRatesDraft instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static TaxClassRatesDraftBuilder builder(final TaxClassRatesDraft template) {
        return TaxClassRatesDraftBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withTaxClassRatesDraft(Function<TaxClassRatesDraft, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<TaxClassRatesDraft> typeReference() {
        return new tools.jackson.core.type.TypeReference<TaxClassRatesDraft>() {
            @Override
            public String toString() {
                return "TypeReference<TaxClassRatesDraft>";
            }
        };
    }
}
