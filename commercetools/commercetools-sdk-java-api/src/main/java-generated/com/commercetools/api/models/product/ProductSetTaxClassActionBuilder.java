
package com.commercetools.api.models.product;

import java.util.*;

import javax.annotation.Nullable;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * ProductSetTaxClassActionBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     ProductSetTaxClassAction productSetTaxClassAction = ProductSetTaxClassAction.builder()
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class ProductSetTaxClassActionBuilder implements Builder<ProductSetTaxClassAction> {

    @Nullable
    private String taxClass;

    /**
     *  <p>Key of the tax class to set. If omitted, any existing value is removed.</p>
     * @param taxClass value to be set
     * @return Builder
     */

    public ProductSetTaxClassActionBuilder taxClass(@Nullable final String taxClass) {
        this.taxClass = taxClass;
        return this;
    }

    /**
     *  <p>Key of the tax class to set. If omitted, any existing value is removed.</p>
     * @return taxClass
     */

    @Nullable
    public String getTaxClass() {
        return this.taxClass;
    }

    /**
     * builds ProductSetTaxClassAction with checking for non-null required values
     * @return ProductSetTaxClassAction
     */
    public ProductSetTaxClassAction build() {
        return new ProductSetTaxClassActionImpl(taxClass);
    }

    /**
     * builds ProductSetTaxClassAction without checking for non-null required values
     * @return ProductSetTaxClassAction
     */
    public ProductSetTaxClassAction buildUnchecked() {
        return new ProductSetTaxClassActionImpl(taxClass);
    }

    /**
     * factory method for an instance of ProductSetTaxClassActionBuilder
     * @return builder
     */
    public static ProductSetTaxClassActionBuilder of() {
        return new ProductSetTaxClassActionBuilder();
    }

    /**
     * create builder for ProductSetTaxClassAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ProductSetTaxClassActionBuilder of(final ProductSetTaxClassAction template) {
        ProductSetTaxClassActionBuilder builder = new ProductSetTaxClassActionBuilder();
        builder.taxClass = template.getTaxClass();
        return builder;
    }

}
