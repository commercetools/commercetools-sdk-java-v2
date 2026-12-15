
package com.commercetools.api.models.product;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import tools.jackson.databind.annotation.*;

/**
 *  <p>Either <code>variantId</code> or <code>sku</code> is required. The Product must have a <code>taxCategory</code> that defines the tax class in its <code>classRates</code>; otherwise, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     ProductSetProductVariantTaxClassAction productSetProductVariantTaxClassAction = ProductSetProductVariantTaxClassAction.builder()
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("setProductVariantTaxClass")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = ProductSetProductVariantTaxClassActionImpl.class)
public interface ProductSetProductVariantTaxClassAction extends ProductUpdateAction {

    /**
     * discriminator value for ProductSetProductVariantTaxClassAction
     */
    String SET_PRODUCT_VARIANT_TAX_CLASS = "setProductVariantTaxClass";

    /**
     *  <p>The <code>id</code> of the ProductVariant to update.</p>
     * @return variantId
     */

    @JsonProperty("variantId")
    public Long getVariantId();

    /**
     *  <p>The <code>sku</code> of the ProductVariant to update.</p>
     * @return sku
     */

    @JsonProperty("sku")
    public String getSku();

    /**
     *  <p>Key of the tax class to set. If omitted, any existing value is removed and the <code>taxClass</code> of the Product applies.</p>
     * @return taxClass
     */

    @JsonProperty("taxClass")
    public String getTaxClass();

    /**
     *  <p>Whether only the staged <code>taxClass</code> is set. If <code>false</code>, both the current and staged <code>taxClass</code> are set.</p>
     * @return staged
     */

    @JsonProperty("staged")
    public Boolean getStaged();

    /**
     *  <p>The <code>id</code> of the ProductVariant to update.</p>
     * @param variantId value to be set
     */

    public void setVariantId(final Long variantId);

    /**
     *  <p>The <code>sku</code> of the ProductVariant to update.</p>
     * @param sku value to be set
     */

    public void setSku(final String sku);

    /**
     *  <p>Key of the tax class to set. If omitted, any existing value is removed and the <code>taxClass</code> of the Product applies.</p>
     * @param taxClass value to be set
     */

    public void setTaxClass(final String taxClass);

    /**
     *  <p>Whether only the staged <code>taxClass</code> is set. If <code>false</code>, both the current and staged <code>taxClass</code> are set.</p>
     * @param staged value to be set
     */

    public void setStaged(final Boolean staged);

    /**
     * factory method
     * @return instance of ProductSetProductVariantTaxClassAction
     */
    public static ProductSetProductVariantTaxClassAction of() {
        return new ProductSetProductVariantTaxClassActionImpl();
    }

    /**
     * factory method to create a shallow copy ProductSetProductVariantTaxClassAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static ProductSetProductVariantTaxClassAction of(final ProductSetProductVariantTaxClassAction template) {
        ProductSetProductVariantTaxClassActionImpl instance = new ProductSetProductVariantTaxClassActionImpl();
        instance.setVariantId(template.getVariantId());
        instance.setSku(template.getSku());
        instance.setTaxClass(template.getTaxClass());
        instance.setStaged(template.getStaged());
        return instance;
    }

    public ProductSetProductVariantTaxClassAction copyDeep();

    /**
     * factory method to create a deep copy of ProductSetProductVariantTaxClassAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static ProductSetProductVariantTaxClassAction deepCopy(
            @Nullable final ProductSetProductVariantTaxClassAction template) {
        if (template == null) {
            return null;
        }
        ProductSetProductVariantTaxClassActionImpl instance = new ProductSetProductVariantTaxClassActionImpl();
        instance.setVariantId(template.getVariantId());
        instance.setSku(template.getSku());
        instance.setTaxClass(template.getTaxClass());
        instance.setStaged(template.getStaged());
        return instance;
    }

    /**
     * builder factory method for ProductSetProductVariantTaxClassAction
     * @return builder
     */
    public static ProductSetProductVariantTaxClassActionBuilder builder() {
        return ProductSetProductVariantTaxClassActionBuilder.of();
    }

    /**
     * create builder for ProductSetProductVariantTaxClassAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ProductSetProductVariantTaxClassActionBuilder builder(
            final ProductSetProductVariantTaxClassAction template) {
        return ProductSetProductVariantTaxClassActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withProductSetProductVariantTaxClassAction(
            Function<ProductSetProductVariantTaxClassAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<ProductSetProductVariantTaxClassAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<ProductSetProductVariantTaxClassAction>() {
            @Override
            public String toString() {
                return "TypeReference<ProductSetProductVariantTaxClassAction>";
            }
        };
    }
}
