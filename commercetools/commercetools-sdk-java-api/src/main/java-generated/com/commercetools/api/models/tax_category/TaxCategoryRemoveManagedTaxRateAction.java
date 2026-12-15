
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
 *  <p>Removes the TaxRate for a country and state from the <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> with the given <code>key</code>. Removing the last TaxRate also removes the ManagedTaxRates.</p>
 *  <p>If the TaxRate is referenced by a <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxClassRate" rel="nofollow">TaxClassRate</a>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned. Remove or change the referencing TaxClassRates first.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     TaxCategoryRemoveManagedTaxRateAction taxCategoryRemoveManagedTaxRateAction = TaxCategoryRemoveManagedTaxRateAction.builder()
 *             .key("{key}")
 *             .country("{country}")
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("removeManagedTaxRate")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = TaxCategoryRemoveManagedTaxRateActionImpl.class)
public interface TaxCategoryRemoveManagedTaxRateAction extends TaxCategoryUpdateAction {

    /**
     * discriminator value for TaxCategoryRemoveManagedTaxRateAction
     */
    String REMOVE_MANAGED_TAX_RATE = "removeManagedTaxRate";

    /**
     *  <p><code>key</code> of the ManagedTaxRates to update.</p>
     *  <p>If the ManagedTaxRates have no TaxRate for the <code>key</code>, <code>country</code>, and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @return key
     */
    @NotNull
    @JsonProperty("key")
    public String getKey();

    /**
     *  <p>Country of the TaxRate to remove.</p>
     * @return country
     */
    @NotNull
    @JsonProperty("country")
    public String getCountry();

    /**
     *  <p>State of the TaxRate to remove. Empty strings are treated as if <code>state</code> was omitted.</p>
     * @return state
     */

    @JsonProperty("state")
    public String getState();

    /**
     *  <p><code>key</code> of the ManagedTaxRates to update.</p>
     *  <p>If the ManagedTaxRates have no TaxRate for the <code>key</code>, <code>country</code>, and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param key value to be set
     */

    public void setKey(final String key);

    /**
     *  <p>Country of the TaxRate to remove.</p>
     * @param country value to be set
     */

    public void setCountry(final String country);

    /**
     *  <p>State of the TaxRate to remove. Empty strings are treated as if <code>state</code> was omitted.</p>
     * @param state value to be set
     */

    public void setState(final String state);

    /**
     * factory method
     * @return instance of TaxCategoryRemoveManagedTaxRateAction
     */
    public static TaxCategoryRemoveManagedTaxRateAction of() {
        return new TaxCategoryRemoveManagedTaxRateActionImpl();
    }

    /**
     * factory method to create a shallow copy TaxCategoryRemoveManagedTaxRateAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static TaxCategoryRemoveManagedTaxRateAction of(final TaxCategoryRemoveManagedTaxRateAction template) {
        TaxCategoryRemoveManagedTaxRateActionImpl instance = new TaxCategoryRemoveManagedTaxRateActionImpl();
        instance.setKey(template.getKey());
        instance.setCountry(template.getCountry());
        instance.setState(template.getState());
        return instance;
    }

    public TaxCategoryRemoveManagedTaxRateAction copyDeep();

    /**
     * factory method to create a deep copy of TaxCategoryRemoveManagedTaxRateAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static TaxCategoryRemoveManagedTaxRateAction deepCopy(
            @Nullable final TaxCategoryRemoveManagedTaxRateAction template) {
        if (template == null) {
            return null;
        }
        TaxCategoryRemoveManagedTaxRateActionImpl instance = new TaxCategoryRemoveManagedTaxRateActionImpl();
        instance.setKey(template.getKey());
        instance.setCountry(template.getCountry());
        instance.setState(template.getState());
        return instance;
    }

    /**
     * builder factory method for TaxCategoryRemoveManagedTaxRateAction
     * @return builder
     */
    public static TaxCategoryRemoveManagedTaxRateActionBuilder builder() {
        return TaxCategoryRemoveManagedTaxRateActionBuilder.of();
    }

    /**
     * create builder for TaxCategoryRemoveManagedTaxRateAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static TaxCategoryRemoveManagedTaxRateActionBuilder builder(
            final TaxCategoryRemoveManagedTaxRateAction template) {
        return TaxCategoryRemoveManagedTaxRateActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withTaxCategoryRemoveManagedTaxRateAction(Function<TaxCategoryRemoveManagedTaxRateAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<TaxCategoryRemoveManagedTaxRateAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<TaxCategoryRemoveManagedTaxRateAction>() {
            @Override
            public String toString() {
                return "TypeReference<TaxCategoryRemoveManagedTaxRateAction>";
            }
        };
    }
}
