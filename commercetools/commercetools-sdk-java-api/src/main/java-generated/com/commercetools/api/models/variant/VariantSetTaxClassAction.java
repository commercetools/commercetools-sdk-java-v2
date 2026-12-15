
package com.commercetools.api.models.variant;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import tools.jackson.databind.annotation.*;

/**
 *  <p>Sets the tax class of the Variant. The Product of the Variant must have a <code>taxCategory</code> that defines the tax class in its <code>classRates</code>; otherwise, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     VariantSetTaxClassAction variantSetTaxClassAction = VariantSetTaxClassAction.builder()
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("setTaxClass")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = VariantSetTaxClassActionImpl.class)
public interface VariantSetTaxClassAction extends VariantUpdateAction {

    /**
     * discriminator value for VariantSetTaxClassAction
     */
    String SET_TAX_CLASS = "setTaxClass";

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
     * @return instance of VariantSetTaxClassAction
     */
    public static VariantSetTaxClassAction of() {
        return new VariantSetTaxClassActionImpl();
    }

    /**
     * factory method to create a shallow copy VariantSetTaxClassAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static VariantSetTaxClassAction of(final VariantSetTaxClassAction template) {
        VariantSetTaxClassActionImpl instance = new VariantSetTaxClassActionImpl();
        instance.setTaxClass(template.getTaxClass());
        instance.setStaged(template.getStaged());
        return instance;
    }

    public VariantSetTaxClassAction copyDeep();

    /**
     * factory method to create a deep copy of VariantSetTaxClassAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static VariantSetTaxClassAction deepCopy(@Nullable final VariantSetTaxClassAction template) {
        if (template == null) {
            return null;
        }
        VariantSetTaxClassActionImpl instance = new VariantSetTaxClassActionImpl();
        instance.setTaxClass(template.getTaxClass());
        instance.setStaged(template.getStaged());
        return instance;
    }

    /**
     * builder factory method for VariantSetTaxClassAction
     * @return builder
     */
    public static VariantSetTaxClassActionBuilder builder() {
        return VariantSetTaxClassActionBuilder.of();
    }

    /**
     * create builder for VariantSetTaxClassAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static VariantSetTaxClassActionBuilder builder(final VariantSetTaxClassAction template) {
        return VariantSetTaxClassActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withVariantSetTaxClassAction(Function<VariantSetTaxClassAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<VariantSetTaxClassAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<VariantSetTaxClassAction>() {
            @Override
            public String toString() {
                return "TypeReference<VariantSetTaxClassAction>";
            }
        };
    }
}
