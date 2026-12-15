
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
 *  <p>Removes a tax class from the TaxCategory. The <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> that the tax class references aren't removed, because other tax classes can reference them too. To remove unused ManagedTaxRates, use the <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxCategoryRemoveManagedTaxRateAction" rel="nofollow">Remove ManagedTaxRate</a> update action.</p>
 *  <p>If a <a href="https://docs.commercetools.com/apis/ctp:api:type:Product" rel="nofollow">Product</a> or a Product Variant of the TaxCategory uses the tax class, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned. Remove the <code>taxClass</code> from them first.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     TaxCategoryRemoveTaxClassAction taxCategoryRemoveTaxClassAction = TaxCategoryRemoveTaxClassAction.builder()
 *             .taxClass("{taxClass}")
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("removeTaxClass")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = TaxCategoryRemoveTaxClassActionImpl.class)
public interface TaxCategoryRemoveTaxClassAction extends TaxCategoryUpdateAction {

    /**
     * discriminator value for TaxCategoryRemoveTaxClassAction
     */
    String REMOVE_TAX_CLASS = "removeTaxClass";

    /**
     *  <p>Key of the tax class to remove.</p>
     *  <p>If the TaxCategory has no tax class with this key, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @return taxClass
     */
    @NotNull
    @JsonProperty("taxClass")
    public String getTaxClass();

    /**
     *  <p>Key of the tax class to remove.</p>
     *  <p>If the TaxCategory has no tax class with this key, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param taxClass value to be set
     */

    public void setTaxClass(final String taxClass);

    /**
     * factory method
     * @return instance of TaxCategoryRemoveTaxClassAction
     */
    public static TaxCategoryRemoveTaxClassAction of() {
        return new TaxCategoryRemoveTaxClassActionImpl();
    }

    /**
     * factory method to create a shallow copy TaxCategoryRemoveTaxClassAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static TaxCategoryRemoveTaxClassAction of(final TaxCategoryRemoveTaxClassAction template) {
        TaxCategoryRemoveTaxClassActionImpl instance = new TaxCategoryRemoveTaxClassActionImpl();
        instance.setTaxClass(template.getTaxClass());
        return instance;
    }

    public TaxCategoryRemoveTaxClassAction copyDeep();

    /**
     * factory method to create a deep copy of TaxCategoryRemoveTaxClassAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static TaxCategoryRemoveTaxClassAction deepCopy(@Nullable final TaxCategoryRemoveTaxClassAction template) {
        if (template == null) {
            return null;
        }
        TaxCategoryRemoveTaxClassActionImpl instance = new TaxCategoryRemoveTaxClassActionImpl();
        instance.setTaxClass(template.getTaxClass());
        return instance;
    }

    /**
     * builder factory method for TaxCategoryRemoveTaxClassAction
     * @return builder
     */
    public static TaxCategoryRemoveTaxClassActionBuilder builder() {
        return TaxCategoryRemoveTaxClassActionBuilder.of();
    }

    /**
     * create builder for TaxCategoryRemoveTaxClassAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static TaxCategoryRemoveTaxClassActionBuilder builder(final TaxCategoryRemoveTaxClassAction template) {
        return TaxCategoryRemoveTaxClassActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withTaxCategoryRemoveTaxClassAction(Function<TaxCategoryRemoveTaxClassAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<TaxCategoryRemoveTaxClassAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<TaxCategoryRemoveTaxClassAction>() {
            @Override
            public String toString() {
                return "TypeReference<TaxCategoryRemoveTaxClassAction>";
            }
        };
    }
}
