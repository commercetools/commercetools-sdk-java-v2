
package com.commercetools.api.models.product_discount;

import java.util.*;

import javax.annotation.Nullable;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * ProductDiscountSetCustomFieldActionBuilder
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
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class ProductDiscountSetCustomFieldActionBuilder implements Builder<ProductDiscountSetCustomFieldAction> {

    private String name;

    @Nullable
    private java.lang.Object value;

    /**
     *  <p>Name of the <span>Custom Field</span>.</p>
     * @param name value to be set
     * @return Builder
     */

    public ProductDiscountSetCustomFieldActionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    /**
     *  <p>If <code>value</code> is absent or <code>null</code>, this field will be removed if it exists. Removing a field that does not exist returns an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error.</p>
     *  <p>If <code>value</code> is provided, it is set for the field defined by <code>name</code>.</p>
     * @param value value to be set
     * @return Builder
     */

    public ProductDiscountSetCustomFieldActionBuilder value(@Nullable final java.lang.Object value) {
        this.value = value;
        return this;
    }

    /**
     *  <p>Name of the <span>Custom Field</span>.</p>
     * @return name
     */

    public String getName() {
        return this.name;
    }

    /**
     *  <p>If <code>value</code> is absent or <code>null</code>, this field will be removed if it exists. Removing a field that does not exist returns an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error.</p>
     *  <p>If <code>value</code> is provided, it is set for the field defined by <code>name</code>.</p>
     * @return value
     */

    @Nullable
    public java.lang.Object getValue() {
        return this.value;
    }

    /**
     * builds ProductDiscountSetCustomFieldAction with checking for non-null required values
     * @return ProductDiscountSetCustomFieldAction
     */
    public ProductDiscountSetCustomFieldAction build() {
        Objects.requireNonNull(name, ProductDiscountSetCustomFieldAction.class + ": name is missing");
        return new ProductDiscountSetCustomFieldActionImpl(name, value);
    }

    /**
     * builds ProductDiscountSetCustomFieldAction without checking for non-null required values
     * @return ProductDiscountSetCustomFieldAction
     */
    public ProductDiscountSetCustomFieldAction buildUnchecked() {
        return new ProductDiscountSetCustomFieldActionImpl(name, value);
    }

    /**
     * factory method for an instance of ProductDiscountSetCustomFieldActionBuilder
     * @return builder
     */
    public static ProductDiscountSetCustomFieldActionBuilder of() {
        return new ProductDiscountSetCustomFieldActionBuilder();
    }

    /**
     * create builder for ProductDiscountSetCustomFieldAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ProductDiscountSetCustomFieldActionBuilder of(final ProductDiscountSetCustomFieldAction template) {
        ProductDiscountSetCustomFieldActionBuilder builder = new ProductDiscountSetCustomFieldActionBuilder();
        builder.name = template.getName();
        builder.value = template.getValue();
        return builder;
    }

}
