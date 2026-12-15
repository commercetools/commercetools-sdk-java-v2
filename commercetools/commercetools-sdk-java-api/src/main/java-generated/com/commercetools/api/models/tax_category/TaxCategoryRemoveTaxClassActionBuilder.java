
package com.commercetools.api.models.tax_category;

import java.util.*;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * TaxCategoryRemoveTaxClassActionBuilder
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
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class TaxCategoryRemoveTaxClassActionBuilder implements Builder<TaxCategoryRemoveTaxClassAction> {

    private String taxClass;

    /**
     *  <p>Key of the tax class to remove.</p>
     *  <p>If the TaxCategory has no tax class with this key, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param taxClass value to be set
     * @return Builder
     */

    public TaxCategoryRemoveTaxClassActionBuilder taxClass(final String taxClass) {
        this.taxClass = taxClass;
        return this;
    }

    /**
     *  <p>Key of the tax class to remove.</p>
     *  <p>If the TaxCategory has no tax class with this key, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @return taxClass
     */

    public String getTaxClass() {
        return this.taxClass;
    }

    /**
     * builds TaxCategoryRemoveTaxClassAction with checking for non-null required values
     * @return TaxCategoryRemoveTaxClassAction
     */
    public TaxCategoryRemoveTaxClassAction build() {
        Objects.requireNonNull(taxClass, TaxCategoryRemoveTaxClassAction.class + ": taxClass is missing");
        return new TaxCategoryRemoveTaxClassActionImpl(taxClass);
    }

    /**
     * builds TaxCategoryRemoveTaxClassAction without checking for non-null required values
     * @return TaxCategoryRemoveTaxClassAction
     */
    public TaxCategoryRemoveTaxClassAction buildUnchecked() {
        return new TaxCategoryRemoveTaxClassActionImpl(taxClass);
    }

    /**
     * factory method for an instance of TaxCategoryRemoveTaxClassActionBuilder
     * @return builder
     */
    public static TaxCategoryRemoveTaxClassActionBuilder of() {
        return new TaxCategoryRemoveTaxClassActionBuilder();
    }

    /**
     * create builder for TaxCategoryRemoveTaxClassAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static TaxCategoryRemoveTaxClassActionBuilder of(final TaxCategoryRemoveTaxClassAction template) {
        TaxCategoryRemoveTaxClassActionBuilder builder = new TaxCategoryRemoveTaxClassActionBuilder();
        builder.taxClass = template.getTaxClass();
        return builder;
    }

}
