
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
 *  <p>Replaces the TaxRate of the <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> with the given <code>key</code> for the <code>country</code> and <code>state</code> of the <code>rate</code>. The ID of the TaxRate is kept, so all tax classes referencing the ManagedTaxRates apply the new values.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     TaxCategoryChangeManagedTaxRateAction taxCategoryChangeManagedTaxRateAction = TaxCategoryChangeManagedTaxRateAction.builder()
 *             .key("{key}")
 *             .rate(rateBuilder -> rateBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("changeManagedTaxRate")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = TaxCategoryChangeManagedTaxRateActionImpl.class)
public interface TaxCategoryChangeManagedTaxRateAction extends TaxCategoryUpdateAction {

    /**
     * discriminator value for TaxCategoryChangeManagedTaxRateAction
     */
    String CHANGE_MANAGED_TAX_RATE = "changeManagedTaxRate";

    /**
     *  <p><code>key</code> of the ManagedTaxRates to update.</p>
     * @return key
     */
    @NotNull
    @JsonProperty("key")
    public String getKey();

    /**
     *  <p>New values of the TaxRate. The <code>country</code> and <code>state</code> identify the TaxRate to change.</p>
     *  <p>If the ManagedTaxRates have no TaxRate for the <code>key</code>, <code>country</code>, and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @return rate
     */
    @NotNull
    @Valid
    @JsonProperty("rate")
    public ManagedTaxRateDraft getRate();

    /**
     *  <p><code>key</code> of the ManagedTaxRates to update.</p>
     * @param key value to be set
     */

    public void setKey(final String key);

    /**
     *  <p>New values of the TaxRate. The <code>country</code> and <code>state</code> identify the TaxRate to change.</p>
     *  <p>If the ManagedTaxRates have no TaxRate for the <code>key</code>, <code>country</code>, and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param rate value to be set
     */

    public void setRate(final ManagedTaxRateDraft rate);

    /**
     * factory method
     * @return instance of TaxCategoryChangeManagedTaxRateAction
     */
    public static TaxCategoryChangeManagedTaxRateAction of() {
        return new TaxCategoryChangeManagedTaxRateActionImpl();
    }

    /**
     * factory method to create a shallow copy TaxCategoryChangeManagedTaxRateAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static TaxCategoryChangeManagedTaxRateAction of(final TaxCategoryChangeManagedTaxRateAction template) {
        TaxCategoryChangeManagedTaxRateActionImpl instance = new TaxCategoryChangeManagedTaxRateActionImpl();
        instance.setKey(template.getKey());
        instance.setRate(template.getRate());
        return instance;
    }

    public TaxCategoryChangeManagedTaxRateAction copyDeep();

    /**
     * factory method to create a deep copy of TaxCategoryChangeManagedTaxRateAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static TaxCategoryChangeManagedTaxRateAction deepCopy(
            @Nullable final TaxCategoryChangeManagedTaxRateAction template) {
        if (template == null) {
            return null;
        }
        TaxCategoryChangeManagedTaxRateActionImpl instance = new TaxCategoryChangeManagedTaxRateActionImpl();
        instance.setKey(template.getKey());
        instance.setRate(com.commercetools.api.models.tax_category.ManagedTaxRateDraft.deepCopy(template.getRate()));
        return instance;
    }

    /**
     * builder factory method for TaxCategoryChangeManagedTaxRateAction
     * @return builder
     */
    public static TaxCategoryChangeManagedTaxRateActionBuilder builder() {
        return TaxCategoryChangeManagedTaxRateActionBuilder.of();
    }

    /**
     * create builder for TaxCategoryChangeManagedTaxRateAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static TaxCategoryChangeManagedTaxRateActionBuilder builder(
            final TaxCategoryChangeManagedTaxRateAction template) {
        return TaxCategoryChangeManagedTaxRateActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withTaxCategoryChangeManagedTaxRateAction(Function<TaxCategoryChangeManagedTaxRateAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<TaxCategoryChangeManagedTaxRateAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<TaxCategoryChangeManagedTaxRateAction>() {
            @Override
            public String toString() {
                return "TypeReference<TaxCategoryChangeManagedTaxRateAction>";
            }
        };
    }
}
