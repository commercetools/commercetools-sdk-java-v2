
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
 *  <p>Removes the <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxClassRate" rel="nofollow">TaxClassRate</a> of a tax class for a <code>country</code> and <code>state</code>. The tax class then uses the base TaxRate there.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     TaxCategoryRemoveTaxClassRateAction taxCategoryRemoveTaxClassRateAction = TaxCategoryRemoveTaxClassRateAction.builder()
 *             .taxClass("{taxClass}")
 *             .country("{country}")
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("removeTaxClassRate")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = TaxCategoryRemoveTaxClassRateActionImpl.class)
public interface TaxCategoryRemoveTaxClassRateAction extends TaxCategoryUpdateAction {

    /**
     * discriminator value for TaxCategoryRemoveTaxClassRateAction
     */
    String REMOVE_TAX_CLASS_RATE = "removeTaxClassRate";

    /**
     *  <p>Key of the tax class to update.</p>
     *  <p>If the TaxCategory has no tax class with this key, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @return taxClass
     */
    @NotNull
    @JsonProperty("taxClass")
    public String getTaxClass();

    /**
     *  <p>Country of the TaxClassRate to remove.</p>
     *  <p>If the tax class has no TaxClassRate for the <code>country</code> and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @return country
     */
    @NotNull
    @JsonProperty("country")
    public String getCountry();

    /**
     *  <p>State of the TaxClassRate to remove. Empty strings are treated as if <code>state</code> was omitted.</p>
     * @return state
     */

    @JsonProperty("state")
    public String getState();

    /**
     *  <p>Key of the tax class to update.</p>
     *  <p>If the TaxCategory has no tax class with this key, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param taxClass value to be set
     */

    public void setTaxClass(final String taxClass);

    /**
     *  <p>Country of the TaxClassRate to remove.</p>
     *  <p>If the tax class has no TaxClassRate for the <code>country</code> and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param country value to be set
     */

    public void setCountry(final String country);

    /**
     *  <p>State of the TaxClassRate to remove. Empty strings are treated as if <code>state</code> was omitted.</p>
     * @param state value to be set
     */

    public void setState(final String state);

    /**
     * factory method
     * @return instance of TaxCategoryRemoveTaxClassRateAction
     */
    public static TaxCategoryRemoveTaxClassRateAction of() {
        return new TaxCategoryRemoveTaxClassRateActionImpl();
    }

    /**
     * factory method to create a shallow copy TaxCategoryRemoveTaxClassRateAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static TaxCategoryRemoveTaxClassRateAction of(final TaxCategoryRemoveTaxClassRateAction template) {
        TaxCategoryRemoveTaxClassRateActionImpl instance = new TaxCategoryRemoveTaxClassRateActionImpl();
        instance.setTaxClass(template.getTaxClass());
        instance.setCountry(template.getCountry());
        instance.setState(template.getState());
        return instance;
    }

    public TaxCategoryRemoveTaxClassRateAction copyDeep();

    /**
     * factory method to create a deep copy of TaxCategoryRemoveTaxClassRateAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static TaxCategoryRemoveTaxClassRateAction deepCopy(
            @Nullable final TaxCategoryRemoveTaxClassRateAction template) {
        if (template == null) {
            return null;
        }
        TaxCategoryRemoveTaxClassRateActionImpl instance = new TaxCategoryRemoveTaxClassRateActionImpl();
        instance.setTaxClass(template.getTaxClass());
        instance.setCountry(template.getCountry());
        instance.setState(template.getState());
        return instance;
    }

    /**
     * builder factory method for TaxCategoryRemoveTaxClassRateAction
     * @return builder
     */
    public static TaxCategoryRemoveTaxClassRateActionBuilder builder() {
        return TaxCategoryRemoveTaxClassRateActionBuilder.of();
    }

    /**
     * create builder for TaxCategoryRemoveTaxClassRateAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static TaxCategoryRemoveTaxClassRateActionBuilder builder(
            final TaxCategoryRemoveTaxClassRateAction template) {
        return TaxCategoryRemoveTaxClassRateActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withTaxCategoryRemoveTaxClassRateAction(Function<TaxCategoryRemoveTaxClassRateAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<TaxCategoryRemoveTaxClassRateAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<TaxCategoryRemoveTaxClassRateAction>() {
            @Override
            public String toString() {
                return "TypeReference<TaxCategoryRemoveTaxClassRateAction>";
            }
        };
    }
}
