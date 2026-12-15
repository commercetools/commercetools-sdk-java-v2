
package com.commercetools.api.models.tax_category;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>Adds a TaxRate for a country and state to the <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> with the given <code>key</code>. If the TaxCategory has no ManagedTaxRates with this <code>key</code>, they are created.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     TaxCategoryAddManagedTaxRateAction taxCategoryAddManagedTaxRateAction = TaxCategoryAddManagedTaxRateAction.builder()
 *             .key("{key}")
 *             .rate(rateBuilder -> rateBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("addManagedTaxRate")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = TaxCategoryAddManagedTaxRateActionImpl.class)
public interface TaxCategoryAddManagedTaxRateAction extends TaxCategoryUpdateAction {

    /**
     * discriminator value for TaxCategoryAddManagedTaxRateAction
     */
    String ADD_MANAGED_TAX_RATE = "addManagedTaxRate";

    /**
     *  <p><code>key</code> of the ManagedTaxRates to add the TaxRate to.</p>
     * @return key
     */
    @NotNull
    @JsonProperty("key")
    public String getKey();

    /**
     *  <p>Value to append to the <code>rates</code> array of the ManagedTaxRates.</p>
     * @return rate
     */
    @NotNull
    @Valid
    @JsonProperty("rate")
    public ManagedTaxRateDraft getRate();

    /**
     *  <p><code>key</code> of the ManagedTaxRates to add the TaxRate to.</p>
     * @param key value to be set
     */

    public void setKey(final String key);

    /**
     *  <p>Value to append to the <code>rates</code> array of the ManagedTaxRates.</p>
     * @param rate value to be set
     */

    public void setRate(final ManagedTaxRateDraft rate);

    /**
     * factory method
     * @return instance of TaxCategoryAddManagedTaxRateAction
     */
    public static TaxCategoryAddManagedTaxRateAction of() {
        return new TaxCategoryAddManagedTaxRateActionImpl();
    }

    /**
     * factory method to create a shallow copy TaxCategoryAddManagedTaxRateAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static TaxCategoryAddManagedTaxRateAction of(final TaxCategoryAddManagedTaxRateAction template) {
        TaxCategoryAddManagedTaxRateActionImpl instance = new TaxCategoryAddManagedTaxRateActionImpl();
        instance.setKey(template.getKey());
        instance.setRate(template.getRate());
        return instance;
    }

    public TaxCategoryAddManagedTaxRateAction copyDeep();

    /**
     * factory method to create a deep copy of TaxCategoryAddManagedTaxRateAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static TaxCategoryAddManagedTaxRateAction deepCopy(
            @Nullable final TaxCategoryAddManagedTaxRateAction template) {
        if (template == null) {
            return null;
        }
        TaxCategoryAddManagedTaxRateActionImpl instance = new TaxCategoryAddManagedTaxRateActionImpl();
        instance.setKey(template.getKey());
        instance.setRate(com.commercetools.api.models.tax_category.ManagedTaxRateDraft.deepCopy(template.getRate()));
        return instance;
    }

    /**
     * builder factory method for TaxCategoryAddManagedTaxRateAction
     * @return builder
     */
    public static TaxCategoryAddManagedTaxRateActionBuilder builder() {
        return TaxCategoryAddManagedTaxRateActionBuilder.of();
    }

    /**
     * create builder for TaxCategoryAddManagedTaxRateAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static TaxCategoryAddManagedTaxRateActionBuilder builder(final TaxCategoryAddManagedTaxRateAction template) {
        return TaxCategoryAddManagedTaxRateActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withTaxCategoryAddManagedTaxRateAction(Function<TaxCategoryAddManagedTaxRateAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<TaxCategoryAddManagedTaxRateAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<TaxCategoryAddManagedTaxRateAction>() {
            @Override
            public String toString() {
                return "TypeReference<TaxCategoryAddManagedTaxRateAction>";
            }
        };
    }
}
