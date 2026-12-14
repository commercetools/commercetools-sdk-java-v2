
package com.commercetools.api.models.product_discount;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 * ProductDiscountSetCustomFieldAction
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     ProductDiscountSetCustomFieldAction productDiscountSetCustomFieldAction = ProductDiscountSetCustomFieldAction.builder()
 *             .name("{name}")
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("setCustomField")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = ProductDiscountSetCustomFieldActionImpl.class)
public interface ProductDiscountSetCustomFieldAction extends ProductDiscountUpdateAction {

    /**
     * discriminator value for ProductDiscountSetCustomFieldAction
     */
    String SET_CUSTOM_FIELD = "setCustomField";

    /**
     *  <p>Name of the <span>Custom Field</span>.</p>
     * @return name
     */
    @NotNull
    @JsonProperty("name")
    public String getName();

    /**
     *  <p>If <code>value</code> is absent or <code>null</code>, this field will be removed if it exists. Removing a field that does not exist returns an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error.</p>
     *  <p>If <code>value</code> is provided, it is set for the field defined by <code>name</code>.</p>
     * @return value
     */

    @JsonProperty("value")
    public Object getValue();

    /**
     *  <p>Name of the <span>Custom Field</span>.</p>
     * @param name value to be set
     */

    public void setName(final String name);

    /**
     *  <p>If <code>value</code> is absent or <code>null</code>, this field will be removed if it exists. Removing a field that does not exist returns an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error.</p>
     *  <p>If <code>value</code> is provided, it is set for the field defined by <code>name</code>.</p>
     * @param value value to be set
     */

    public void setValue(final Object value);

    /**
     * factory method
     * @return instance of ProductDiscountSetCustomFieldAction
     */
    public static ProductDiscountSetCustomFieldAction of() {
        return new ProductDiscountSetCustomFieldActionImpl();
    }

    /**
     * factory method to create a shallow copy ProductDiscountSetCustomFieldAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static ProductDiscountSetCustomFieldAction of(final ProductDiscountSetCustomFieldAction template) {
        ProductDiscountSetCustomFieldActionImpl instance = new ProductDiscountSetCustomFieldActionImpl();
        instance.setName(template.getName());
        instance.setValue(template.getValue());
        return instance;
    }

    public ProductDiscountSetCustomFieldAction copyDeep();

    /**
     * factory method to create a deep copy of ProductDiscountSetCustomFieldAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static ProductDiscountSetCustomFieldAction deepCopy(
            @Nullable final ProductDiscountSetCustomFieldAction template) {
        if (template == null) {
            return null;
        }
        ProductDiscountSetCustomFieldActionImpl instance = new ProductDiscountSetCustomFieldActionImpl();
        instance.setName(template.getName());
        instance.setValue(template.getValue());
        return instance;
    }

    /**
     * builder factory method for ProductDiscountSetCustomFieldAction
     * @return builder
     */
    public static ProductDiscountSetCustomFieldActionBuilder builder() {
        return ProductDiscountSetCustomFieldActionBuilder.of();
    }

    /**
     * create builder for ProductDiscountSetCustomFieldAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ProductDiscountSetCustomFieldActionBuilder builder(
            final ProductDiscountSetCustomFieldAction template) {
        return ProductDiscountSetCustomFieldActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withProductDiscountSetCustomFieldAction(Function<ProductDiscountSetCustomFieldAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<ProductDiscountSetCustomFieldAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<ProductDiscountSetCustomFieldAction>() {
            @Override
            public String toString() {
                return "TypeReference<ProductDiscountSetCustomFieldAction>";
            }
        };
    }
}
