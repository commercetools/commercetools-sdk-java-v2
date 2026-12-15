
package com.commercetools.api.models.product;

import java.util.*;

import javax.annotation.Nullable;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * ProductSetProductVariantTaxClassActionBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     ProductSetProductVariantTaxClassAction productSetProductVariantTaxClassAction = ProductSetProductVariantTaxClassAction.builder()
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class ProductSetProductVariantTaxClassActionBuilder implements Builder<ProductSetProductVariantTaxClassAction> {

    @Nullable
    private Long variantId;

    @Nullable
    private String sku;

    @Nullable
    private String taxClass;

    @Nullable
    private Boolean staged;

    /**
     *  <p>The <code>id</code> of the ProductVariant to update.</p>
     * @param variantId value to be set
     * @return Builder
     */

    public ProductSetProductVariantTaxClassActionBuilder variantId(@Nullable final Long variantId) {
        this.variantId = variantId;
        return this;
    }

    /**
     *  <p>The <code>sku</code> of the ProductVariant to update.</p>
     * @param sku value to be set
     * @return Builder
     */

    public ProductSetProductVariantTaxClassActionBuilder sku(@Nullable final String sku) {
        this.sku = sku;
        return this;
    }

    /**
     *  <p>Key of the tax class to set. If omitted, any existing value is removed and the <code>taxClass</code> of the Product applies.</p>
     * @param taxClass value to be set
     * @return Builder
     */

    public ProductSetProductVariantTaxClassActionBuilder taxClass(@Nullable final String taxClass) {
        this.taxClass = taxClass;
        return this;
    }

    /**
     *  <p>Whether only the staged <code>taxClass</code> is set. If <code>false</code>, both the current and staged <code>taxClass</code> are set.</p>
     * @param staged value to be set
     * @return Builder
     */

    public ProductSetProductVariantTaxClassActionBuilder staged(@Nullable final Boolean staged) {
        this.staged = staged;
        return this;
    }

    /**
     *  <p>The <code>id</code> of the ProductVariant to update.</p>
     * @return variantId
     */

    @Nullable
    public Long getVariantId() {
        return this.variantId;
    }

    /**
     *  <p>The <code>sku</code> of the ProductVariant to update.</p>
     * @return sku
     */

    @Nullable
    public String getSku() {
        return this.sku;
    }

    /**
     *  <p>Key of the tax class to set. If omitted, any existing value is removed and the <code>taxClass</code> of the Product applies.</p>
     * @return taxClass
     */

    @Nullable
    public String getTaxClass() {
        return this.taxClass;
    }

    /**
     *  <p>Whether only the staged <code>taxClass</code> is set. If <code>false</code>, both the current and staged <code>taxClass</code> are set.</p>
     * @return staged
     */

    @Nullable
    public Boolean getStaged() {
        return this.staged;
    }

    /**
     * builds ProductSetProductVariantTaxClassAction with checking for non-null required values
     * @return ProductSetProductVariantTaxClassAction
     */
    public ProductSetProductVariantTaxClassAction build() {
        return new ProductSetProductVariantTaxClassActionImpl(variantId, sku, taxClass, staged);
    }

    /**
     * builds ProductSetProductVariantTaxClassAction without checking for non-null required values
     * @return ProductSetProductVariantTaxClassAction
     */
    public ProductSetProductVariantTaxClassAction buildUnchecked() {
        return new ProductSetProductVariantTaxClassActionImpl(variantId, sku, taxClass, staged);
    }

    /**
     * factory method for an instance of ProductSetProductVariantTaxClassActionBuilder
     * @return builder
     */
    public static ProductSetProductVariantTaxClassActionBuilder of() {
        return new ProductSetProductVariantTaxClassActionBuilder();
    }

    /**
     * create builder for ProductSetProductVariantTaxClassAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ProductSetProductVariantTaxClassActionBuilder of(
            final ProductSetProductVariantTaxClassAction template) {
        ProductSetProductVariantTaxClassActionBuilder builder = new ProductSetProductVariantTaxClassActionBuilder();
        builder.variantId = template.getVariantId();
        builder.sku = template.getSku();
        builder.taxClass = template.getTaxClass();
        builder.staged = template.getStaged();
        return builder;
    }

}
