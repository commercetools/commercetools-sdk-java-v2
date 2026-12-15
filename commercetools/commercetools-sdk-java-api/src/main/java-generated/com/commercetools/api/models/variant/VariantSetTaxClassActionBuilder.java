
package com.commercetools.api.models.variant;

import java.util.*;

import javax.annotation.Nullable;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * VariantSetTaxClassActionBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     VariantSetTaxClassAction variantSetTaxClassAction = VariantSetTaxClassAction.builder()
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class VariantSetTaxClassActionBuilder implements Builder<VariantSetTaxClassAction> {

    @Nullable
    private String taxClass;

    @Nullable
    private Boolean staged;

    /**
     *  <p>Key of the tax class to set. If omitted, any existing value is removed and the <code>taxClass</code> of the Product applies.</p>
     * @param taxClass value to be set
     * @return Builder
     */

    public VariantSetTaxClassActionBuilder taxClass(@Nullable final String taxClass) {
        this.taxClass = taxClass;
        return this;
    }

    /**
     *  <p>Whether only the staged <code>taxClass</code> is set. If <code>false</code>, both the current and staged <code>taxClass</code> are set.</p>
     * @param staged value to be set
     * @return Builder
     */

    public VariantSetTaxClassActionBuilder staged(@Nullable final Boolean staged) {
        this.staged = staged;
        return this;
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
     * builds VariantSetTaxClassAction with checking for non-null required values
     * @return VariantSetTaxClassAction
     */
    public VariantSetTaxClassAction build() {
        return new VariantSetTaxClassActionImpl(taxClass, staged);
    }

    /**
     * builds VariantSetTaxClassAction without checking for non-null required values
     * @return VariantSetTaxClassAction
     */
    public VariantSetTaxClassAction buildUnchecked() {
        return new VariantSetTaxClassActionImpl(taxClass, staged);
    }

    /**
     * factory method for an instance of VariantSetTaxClassActionBuilder
     * @return builder
     */
    public static VariantSetTaxClassActionBuilder of() {
        return new VariantSetTaxClassActionBuilder();
    }

    /**
     * create builder for VariantSetTaxClassAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static VariantSetTaxClassActionBuilder of(final VariantSetTaxClassAction template) {
        VariantSetTaxClassActionBuilder builder = new VariantSetTaxClassActionBuilder();
        builder.taxClass = template.getTaxClass();
        builder.staged = template.getStaged();
        return builder;
    }

}
