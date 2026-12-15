
package com.commercetools.api.models.product;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import tools.jackson.databind.annotation.*;

/**
 *  <p>Cannot be staged. Published Products are immediately updated. The Product must have a <code>taxCategory</code> that defines the tax class in its <code>classRates</code>; otherwise, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     ProductSetTaxClassAction productSetTaxClassAction = ProductSetTaxClassAction.builder()
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("setTaxClass")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = ProductSetTaxClassActionImpl.class)
public interface ProductSetTaxClassAction extends ProductUpdateAction {

    /**
     * discriminator value for ProductSetTaxClassAction
     */
    String SET_TAX_CLASS = "setTaxClass";

    /**
     *  <p>Key of the tax class to set. If omitted, any existing value is removed.</p>
     * @return taxClass
     */

    @JsonProperty("taxClass")
    public String getTaxClass();

    /**
     *  <p>Key of the tax class to set. If omitted, any existing value is removed.</p>
     * @param taxClass value to be set
     */

    public void setTaxClass(final String taxClass);

    /**
     * factory method
     * @return instance of ProductSetTaxClassAction
     */
    public static ProductSetTaxClassAction of() {
        return new ProductSetTaxClassActionImpl();
    }

    /**
     * factory method to create a shallow copy ProductSetTaxClassAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static ProductSetTaxClassAction of(final ProductSetTaxClassAction template) {
        ProductSetTaxClassActionImpl instance = new ProductSetTaxClassActionImpl();
        instance.setTaxClass(template.getTaxClass());
        return instance;
    }

    public ProductSetTaxClassAction copyDeep();

    /**
     * factory method to create a deep copy of ProductSetTaxClassAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static ProductSetTaxClassAction deepCopy(@Nullable final ProductSetTaxClassAction template) {
        if (template == null) {
            return null;
        }
        ProductSetTaxClassActionImpl instance = new ProductSetTaxClassActionImpl();
        instance.setTaxClass(template.getTaxClass());
        return instance;
    }

    /**
     * builder factory method for ProductSetTaxClassAction
     * @return builder
     */
    public static ProductSetTaxClassActionBuilder builder() {
        return ProductSetTaxClassActionBuilder.of();
    }

    /**
     * create builder for ProductSetTaxClassAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ProductSetTaxClassActionBuilder builder(final ProductSetTaxClassAction template) {
        return ProductSetTaxClassActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withProductSetTaxClassAction(Function<ProductSetTaxClassAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<ProductSetTaxClassAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<ProductSetTaxClassAction>() {
            @Override
            public String toString() {
                return "TypeReference<ProductSetTaxClassAction>";
            }
        };
    }
}
