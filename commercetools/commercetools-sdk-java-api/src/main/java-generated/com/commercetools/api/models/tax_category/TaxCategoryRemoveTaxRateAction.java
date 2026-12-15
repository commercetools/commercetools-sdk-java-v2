
package com.commercetools.api.models.tax_category;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import tools.jackson.databind.annotation.*;

/**
 *  <p>If <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> have a TaxRate for the <code>country</code> and <code>state</code> of the TaxRate, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned, because a managed TaxRate requires a base TaxRate. Remove the managed TaxRate first.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     TaxCategoryRemoveTaxRateAction taxCategoryRemoveTaxRateAction = TaxCategoryRemoveTaxRateAction.builder()
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("removeTaxRate")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = TaxCategoryRemoveTaxRateActionImpl.class)
public interface TaxCategoryRemoveTaxRateAction extends TaxCategoryUpdateAction {

    /**
     * discriminator value for TaxCategoryRemoveTaxRateAction
     */
    String REMOVE_TAX_RATE = "removeTaxRate";

    /**
     *  <p>ID of the TaxRate to remove. Either <code>taxRateId</code> or <code>taxRateKey</code> must be provided.</p>
     *  <p>If the referenced TaxRate does not exist within the TaxCategory, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @return taxRateId
     */

    @JsonProperty("taxRateId")
    public String getTaxRateId();

    /**
     *  <p>Key of the TaxRate to remove. Either <code>taxRateId</code> or <code>taxRateKey</code> must be provided.</p>
     *  <p>If the referenced TaxRate does not exist within the TaxCategory, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @return taxRateKey
     */

    @JsonProperty("taxRateKey")
    public String getTaxRateKey();

    /**
     *  <p>ID of the TaxRate to remove. Either <code>taxRateId</code> or <code>taxRateKey</code> must be provided.</p>
     *  <p>If the referenced TaxRate does not exist within the TaxCategory, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param taxRateId value to be set
     */

    public void setTaxRateId(final String taxRateId);

    /**
     *  <p>Key of the TaxRate to remove. Either <code>taxRateId</code> or <code>taxRateKey</code> must be provided.</p>
     *  <p>If the referenced TaxRate does not exist within the TaxCategory, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param taxRateKey value to be set
     */

    public void setTaxRateKey(final String taxRateKey);

    /**
     * factory method
     * @return instance of TaxCategoryRemoveTaxRateAction
     */
    public static TaxCategoryRemoveTaxRateAction of() {
        return new TaxCategoryRemoveTaxRateActionImpl();
    }

    /**
     * factory method to create a shallow copy TaxCategoryRemoveTaxRateAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static TaxCategoryRemoveTaxRateAction of(final TaxCategoryRemoveTaxRateAction template) {
        TaxCategoryRemoveTaxRateActionImpl instance = new TaxCategoryRemoveTaxRateActionImpl();
        instance.setTaxRateId(template.getTaxRateId());
        instance.setTaxRateKey(template.getTaxRateKey());
        return instance;
    }

    public TaxCategoryRemoveTaxRateAction copyDeep();

    /**
     * factory method to create a deep copy of TaxCategoryRemoveTaxRateAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static TaxCategoryRemoveTaxRateAction deepCopy(@Nullable final TaxCategoryRemoveTaxRateAction template) {
        if (template == null) {
            return null;
        }
        TaxCategoryRemoveTaxRateActionImpl instance = new TaxCategoryRemoveTaxRateActionImpl();
        instance.setTaxRateId(template.getTaxRateId());
        instance.setTaxRateKey(template.getTaxRateKey());
        return instance;
    }

    /**
     * builder factory method for TaxCategoryRemoveTaxRateAction
     * @return builder
     */
    public static TaxCategoryRemoveTaxRateActionBuilder builder() {
        return TaxCategoryRemoveTaxRateActionBuilder.of();
    }

    /**
     * create builder for TaxCategoryRemoveTaxRateAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static TaxCategoryRemoveTaxRateActionBuilder builder(final TaxCategoryRemoveTaxRateAction template) {
        return TaxCategoryRemoveTaxRateActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withTaxCategoryRemoveTaxRateAction(Function<TaxCategoryRemoveTaxRateAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<TaxCategoryRemoveTaxRateAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<TaxCategoryRemoveTaxRateAction>() {
            @Override
            public String toString() {
                return "TypeReference<TaxCategoryRemoveTaxRateAction>";
            }
        };
    }
}
