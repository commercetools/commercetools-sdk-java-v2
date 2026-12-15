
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
 *  <p>Adds a tax class to the TaxCategory.</p>
 *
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
@io.vrap.rmf.base.client.utils.json.SubType("addTaxClass")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = TaxCategoryAddTaxClassActionImpl.class)
public interface TaxCategoryAddTaxClassAction extends TaxCategoryUpdateAction {

    /**
     * discriminator value for TaxCategoryAddTaxClassAction
     */
    String ADD_TAX_CLASS = "addTaxClass";

    /**
     *  <p>Key of the tax class to add.</p>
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
     *  <p>Key of the tax class to add.</p>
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
     * @return instance of TaxCategoryAddTaxClassAction
     */
    public static TaxCategoryAddTaxClassAction of() {
        return new TaxCategoryAddTaxClassActionImpl();
    }

    /**
     * factory method to create a shallow copy TaxCategoryAddTaxClassAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static TaxCategoryAddTaxClassAction of(final TaxCategoryAddTaxClassAction template) {
        TaxCategoryAddTaxClassActionImpl instance = new TaxCategoryAddTaxClassActionImpl();
        instance.setTaxClass(template.getTaxClass());
        instance.setRates(template.getRates());
        return instance;
    }

    public TaxCategoryAddTaxClassAction copyDeep();

    /**
     * factory method to create a deep copy of TaxCategoryAddTaxClassAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static TaxCategoryAddTaxClassAction deepCopy(@Nullable final TaxCategoryAddTaxClassAction template) {
        if (template == null) {
            return null;
        }
        TaxCategoryAddTaxClassActionImpl instance = new TaxCategoryAddTaxClassActionImpl();
        instance.setTaxClass(template.getTaxClass());
        instance.setRates(Optional.ofNullable(template.getRates())
                .map(t -> t.stream()
                        .map(com.commercetools.api.models.tax_category.TaxClassRate::deepCopy)
                        .collect(Collectors.toList()))
                .orElse(null));
        return instance;
    }

    /**
     * builder factory method for TaxCategoryAddTaxClassAction
     * @return builder
     */
    public static TaxCategoryAddTaxClassActionBuilder builder() {
        return TaxCategoryAddTaxClassActionBuilder.of();
    }

    /**
     * create builder for TaxCategoryAddTaxClassAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static TaxCategoryAddTaxClassActionBuilder builder(final TaxCategoryAddTaxClassAction template) {
        return TaxCategoryAddTaxClassActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withTaxCategoryAddTaxClassAction(Function<TaxCategoryAddTaxClassAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<TaxCategoryAddTaxClassAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<TaxCategoryAddTaxClassAction>() {
            @Override
            public String toString() {
                return "TypeReference<TaxCategoryAddTaxClassAction>";
            }
        };
    }
}
