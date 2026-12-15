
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
 *  <p>Adds a <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxClassRate" rel="nofollow">TaxClassRate</a> to a tax class, or replaces the existing one for the same <code>country</code> and <code>state</code>.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     TaxCategorySetTaxClassRateAction taxCategorySetTaxClassRateAction = TaxCategorySetTaxClassRateAction.builder()
 *             .taxClass("{taxClass}")
 *             .country("{country}")
 *             .managedRate("{managedRate}")
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("setTaxClassRate")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = TaxCategorySetTaxClassRateActionImpl.class)
public interface TaxCategorySetTaxClassRateAction extends TaxCategoryUpdateAction {

    /**
     * discriminator value for TaxCategorySetTaxClassRateAction
     */
    String SET_TAX_CLASS_RATE = "setTaxClassRate";

    /**
     *  <p>Key of the tax class to update.</p>
     *  <p>If the TaxCategory has no tax class with this key, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @return taxClass
     */
    @NotNull
    @JsonProperty("taxClass")
    public String getTaxClass();

    /**
     *  <p>Country in which the TaxClassRate applies.</p>
     * @return country
     */
    @NotNull
    @JsonProperty("country")
    public String getCountry();

    /**
     *  <p>State within the country. Empty strings are treated as if <code>state</code> was omitted.</p>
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
     *  <p>Key of the tax class to update.</p>
     *  <p>If the TaxCategory has no tax class with this key, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param taxClass value to be set
     */

    public void setTaxClass(final String taxClass);

    /**
     *  <p>Country in which the TaxClassRate applies.</p>
     * @param country value to be set
     */

    public void setCountry(final String country);

    /**
     *  <p>State within the country. Empty strings are treated as if <code>state</code> was omitted.</p>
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
     * @return instance of TaxCategorySetTaxClassRateAction
     */
    public static TaxCategorySetTaxClassRateAction of() {
        return new TaxCategorySetTaxClassRateActionImpl();
    }

    /**
     * factory method to create a shallow copy TaxCategorySetTaxClassRateAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static TaxCategorySetTaxClassRateAction of(final TaxCategorySetTaxClassRateAction template) {
        TaxCategorySetTaxClassRateActionImpl instance = new TaxCategorySetTaxClassRateActionImpl();
        instance.setTaxClass(template.getTaxClass());
        instance.setCountry(template.getCountry());
        instance.setState(template.getState());
        instance.setManagedRate(template.getManagedRate());
        return instance;
    }

    public TaxCategorySetTaxClassRateAction copyDeep();

    /**
     * factory method to create a deep copy of TaxCategorySetTaxClassRateAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static TaxCategorySetTaxClassRateAction deepCopy(@Nullable final TaxCategorySetTaxClassRateAction template) {
        if (template == null) {
            return null;
        }
        TaxCategorySetTaxClassRateActionImpl instance = new TaxCategorySetTaxClassRateActionImpl();
        instance.setTaxClass(template.getTaxClass());
        instance.setCountry(template.getCountry());
        instance.setState(template.getState());
        instance.setManagedRate(template.getManagedRate());
        return instance;
    }

    /**
     * builder factory method for TaxCategorySetTaxClassRateAction
     * @return builder
     */
    public static TaxCategorySetTaxClassRateActionBuilder builder() {
        return TaxCategorySetTaxClassRateActionBuilder.of();
    }

    /**
     * create builder for TaxCategorySetTaxClassRateAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static TaxCategorySetTaxClassRateActionBuilder builder(final TaxCategorySetTaxClassRateAction template) {
        return TaxCategorySetTaxClassRateActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withTaxCategorySetTaxClassRateAction(Function<TaxCategorySetTaxClassRateAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<TaxCategorySetTaxClassRateAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<TaxCategorySetTaxClassRateAction>() {
            @Override
            public String toString() {
                return "TypeReference<TaxCategorySetTaxClassRateAction>";
            }
        };
    }
}
