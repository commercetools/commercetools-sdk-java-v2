
package com.commercetools.api.models.product_discount;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.commercetools.api.models.type.FieldContainer;
import com.commercetools.api.models.type.TypeResourceIdentifier;
import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.Valid;
import tools.jackson.databind.annotation.*;

/**
 * ProductDiscountSetCustomTypeAction
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     ProductDiscountSetCustomTypeAction productDiscountSetCustomTypeAction = ProductDiscountSetCustomTypeAction.builder()
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("setCustomType")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = ProductDiscountSetCustomTypeActionImpl.class)
public interface ProductDiscountSetCustomTypeAction extends ProductDiscountUpdateAction {

    /**
     * discriminator value for ProductDiscountSetCustomTypeAction
     */
    String SET_CUSTOM_TYPE = "setCustomType";

    /**
     *  <p>Defines the <a href="https://docs.commercetools.com/apis/ctp:api:type:Type" rel="nofollow">Type</a> that extends the ProductDiscount with <a href="https://docs.commercetools.com/apis/ctp:api:type:CustomFields" rel="nofollow">Custom Fields</a>. If absent, any existing Type and Custom Fields are removed from the ProductDiscount.</p>
     * @return type
     */
    @Valid
    @JsonProperty("type")
    public TypeResourceIdentifier getType();

    /**
     *  <p>Object containing the <a href="https://docs.commercetools.com/apis/ctp:api:type:CustomFields" rel="nofollow">Custom Fields</a> fields for the ProductDiscount.</p>
     *  <p>Required if at least one Custom Field is defined as required in the <code>fieldDefinitions</code> of the referenced <a href="https://docs.commercetools.com/apis/ctp:api:type:Type" rel="nofollow">Type</a>.</p>
     * @return fields
     */
    @Valid
    @JsonProperty("fields")
    public FieldContainer getFields();

    /**
     *  <p>Defines the <a href="https://docs.commercetools.com/apis/ctp:api:type:Type" rel="nofollow">Type</a> that extends the ProductDiscount with <a href="https://docs.commercetools.com/apis/ctp:api:type:CustomFields" rel="nofollow">Custom Fields</a>. If absent, any existing Type and Custom Fields are removed from the ProductDiscount.</p>
     * @param type value to be set
     */

    public void setType(final TypeResourceIdentifier type);

    /**
     *  <p>Object containing the <a href="https://docs.commercetools.com/apis/ctp:api:type:CustomFields" rel="nofollow">Custom Fields</a> fields for the ProductDiscount.</p>
     *  <p>Required if at least one Custom Field is defined as required in the <code>fieldDefinitions</code> of the referenced <a href="https://docs.commercetools.com/apis/ctp:api:type:Type" rel="nofollow">Type</a>.</p>
     * @param fields value to be set
     */

    public void setFields(final FieldContainer fields);

    /**
     * factory method
     * @return instance of ProductDiscountSetCustomTypeAction
     */
    public static ProductDiscountSetCustomTypeAction of() {
        return new ProductDiscountSetCustomTypeActionImpl();
    }

    /**
     * factory method to create a shallow copy ProductDiscountSetCustomTypeAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static ProductDiscountSetCustomTypeAction of(final ProductDiscountSetCustomTypeAction template) {
        ProductDiscountSetCustomTypeActionImpl instance = new ProductDiscountSetCustomTypeActionImpl();
        instance.setType(template.getType());
        instance.setFields(template.getFields());
        return instance;
    }

    public ProductDiscountSetCustomTypeAction copyDeep();

    /**
     * factory method to create a deep copy of ProductDiscountSetCustomTypeAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static ProductDiscountSetCustomTypeAction deepCopy(
            @Nullable final ProductDiscountSetCustomTypeAction template) {
        if (template == null) {
            return null;
        }
        ProductDiscountSetCustomTypeActionImpl instance = new ProductDiscountSetCustomTypeActionImpl();
        instance.setType(com.commercetools.api.models.type.TypeResourceIdentifier.deepCopy(template.getType()));
        instance.setFields(com.commercetools.api.models.type.FieldContainer.deepCopy(template.getFields()));
        return instance;
    }

    /**
     * builder factory method for ProductDiscountSetCustomTypeAction
     * @return builder
     */
    public static ProductDiscountSetCustomTypeActionBuilder builder() {
        return ProductDiscountSetCustomTypeActionBuilder.of();
    }

    /**
     * create builder for ProductDiscountSetCustomTypeAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ProductDiscountSetCustomTypeActionBuilder builder(final ProductDiscountSetCustomTypeAction template) {
        return ProductDiscountSetCustomTypeActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withProductDiscountSetCustomTypeAction(Function<ProductDiscountSetCustomTypeAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<ProductDiscountSetCustomTypeAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<ProductDiscountSetCustomTypeAction>() {
            @Override
            public String toString() {
                return "TypeReference<ProductDiscountSetCustomTypeAction>";
            }
        };
    }
}
