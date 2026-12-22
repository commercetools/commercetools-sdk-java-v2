
package com.commercetools.api.models.standalone_price;

import java.util.*;

import javax.annotation.Nullable;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * StandalonePriceSetTaxBasisActionBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     StandalonePriceSetTaxBasisAction standalonePriceSetTaxBasisAction = StandalonePriceSetTaxBasisAction.builder()
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class StandalonePriceSetTaxBasisActionBuilder implements Builder<StandalonePriceSetTaxBasisAction> {

    @Nullable
    private com.commercetools.api.models.common.TaxBasis taxBasis;

    /**
     *  <p>Value to set. If omitted, any existing value is removed, and <code>includedInPrice</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxRate" rel="nofollow">TaxRate</a> determines whether the Price includes tax.</p>
     * @param taxBasis value to be set
     * @return Builder
     */

    public StandalonePriceSetTaxBasisActionBuilder taxBasis(
            @Nullable final com.commercetools.api.models.common.TaxBasis taxBasis) {
        this.taxBasis = taxBasis;
        return this;
    }

    /**
     *  <p>Value to set. If omitted, any existing value is removed, and <code>includedInPrice</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxRate" rel="nofollow">TaxRate</a> determines whether the Price includes tax.</p>
     * @return taxBasis
     */

    @Nullable
    public com.commercetools.api.models.common.TaxBasis getTaxBasis() {
        return this.taxBasis;
    }

    /**
     * builds StandalonePriceSetTaxBasisAction with checking for non-null required values
     * @return StandalonePriceSetTaxBasisAction
     */
    public StandalonePriceSetTaxBasisAction build() {
        return new StandalonePriceSetTaxBasisActionImpl(taxBasis);
    }

    /**
     * builds StandalonePriceSetTaxBasisAction without checking for non-null required values
     * @return StandalonePriceSetTaxBasisAction
     */
    public StandalonePriceSetTaxBasisAction buildUnchecked() {
        return new StandalonePriceSetTaxBasisActionImpl(taxBasis);
    }

    /**
     * factory method for an instance of StandalonePriceSetTaxBasisActionBuilder
     * @return builder
     */
    public static StandalonePriceSetTaxBasisActionBuilder of() {
        return new StandalonePriceSetTaxBasisActionBuilder();
    }

    /**
     * create builder for StandalonePriceSetTaxBasisAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static StandalonePriceSetTaxBasisActionBuilder of(final StandalonePriceSetTaxBasisAction template) {
        StandalonePriceSetTaxBasisActionBuilder builder = new StandalonePriceSetTaxBasisActionBuilder();
        builder.taxBasis = template.getTaxBasis();
        return builder;
    }

}
