
package com.commercetools.api.models.message;

import java.util.*;

import javax.annotation.Nullable;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * StandalonePriceTaxBasisSetMessagePayloadBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     StandalonePriceTaxBasisSetMessagePayload standalonePriceTaxBasisSetMessagePayload = StandalonePriceTaxBasisSetMessagePayload.builder()
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class StandalonePriceTaxBasisSetMessagePayloadBuilder
        implements Builder<StandalonePriceTaxBasisSetMessagePayload> {

    @Nullable
    private com.commercetools.api.models.common.TaxBasis taxBasis;

    @Nullable
    private com.commercetools.api.models.common.TaxBasis oldTaxBasis;

    /**
     *  <p><code>taxBasis</code> value of the <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePrice" rel="nofollow">StandalonePrice</a> after the <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePriceSetTaxBasisAction" rel="nofollow">Set Tax Basis</a> update action.</p>
     * @param taxBasis value to be set
     * @return Builder
     */

    public StandalonePriceTaxBasisSetMessagePayloadBuilder taxBasis(
            @Nullable final com.commercetools.api.models.common.TaxBasis taxBasis) {
        this.taxBasis = taxBasis;
        return this;
    }

    /**
     *  <p><code>taxBasis</code> value of the <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePrice" rel="nofollow">StandalonePrice</a> before the <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePriceSetTaxBasisAction" rel="nofollow">Set Tax Basis</a> update action.</p>
     * @param oldTaxBasis value to be set
     * @return Builder
     */

    public StandalonePriceTaxBasisSetMessagePayloadBuilder oldTaxBasis(
            @Nullable final com.commercetools.api.models.common.TaxBasis oldTaxBasis) {
        this.oldTaxBasis = oldTaxBasis;
        return this;
    }

    /**
     *  <p><code>taxBasis</code> value of the <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePrice" rel="nofollow">StandalonePrice</a> after the <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePriceSetTaxBasisAction" rel="nofollow">Set Tax Basis</a> update action.</p>
     * @return taxBasis
     */

    @Nullable
    public com.commercetools.api.models.common.TaxBasis getTaxBasis() {
        return this.taxBasis;
    }

    /**
     *  <p><code>taxBasis</code> value of the <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePrice" rel="nofollow">StandalonePrice</a> before the <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePriceSetTaxBasisAction" rel="nofollow">Set Tax Basis</a> update action.</p>
     * @return oldTaxBasis
     */

    @Nullable
    public com.commercetools.api.models.common.TaxBasis getOldTaxBasis() {
        return this.oldTaxBasis;
    }

    /**
     * builds StandalonePriceTaxBasisSetMessagePayload with checking for non-null required values
     * @return StandalonePriceTaxBasisSetMessagePayload
     */
    public StandalonePriceTaxBasisSetMessagePayload build() {
        return new StandalonePriceTaxBasisSetMessagePayloadImpl(taxBasis, oldTaxBasis);
    }

    /**
     * builds StandalonePriceTaxBasisSetMessagePayload without checking for non-null required values
     * @return StandalonePriceTaxBasisSetMessagePayload
     */
    public StandalonePriceTaxBasisSetMessagePayload buildUnchecked() {
        return new StandalonePriceTaxBasisSetMessagePayloadImpl(taxBasis, oldTaxBasis);
    }

    /**
     * factory method for an instance of StandalonePriceTaxBasisSetMessagePayloadBuilder
     * @return builder
     */
    public static StandalonePriceTaxBasisSetMessagePayloadBuilder of() {
        return new StandalonePriceTaxBasisSetMessagePayloadBuilder();
    }

    /**
     * create builder for StandalonePriceTaxBasisSetMessagePayload instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static StandalonePriceTaxBasisSetMessagePayloadBuilder of(
            final StandalonePriceTaxBasisSetMessagePayload template) {
        StandalonePriceTaxBasisSetMessagePayloadBuilder builder = new StandalonePriceTaxBasisSetMessagePayloadBuilder();
        builder.taxBasis = template.getTaxBasis();
        builder.oldTaxBasis = template.getOldTaxBasis();
        return builder;
    }

}
