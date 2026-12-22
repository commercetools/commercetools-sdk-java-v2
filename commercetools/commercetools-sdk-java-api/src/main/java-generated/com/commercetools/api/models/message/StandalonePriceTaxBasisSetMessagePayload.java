
package com.commercetools.api.models.message;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.commercetools.api.models.common.TaxBasis;
import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import tools.jackson.databind.annotation.*;

/**
 *  <p>Generated after a successful <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePriceSetTaxBasisAction" rel="nofollow">Set Tax Basis</a> update action.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     StandalonePriceTaxBasisSetMessagePayload standalonePriceTaxBasisSetMessagePayload = StandalonePriceTaxBasisSetMessagePayload.builder()
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("StandalonePriceTaxBasisSet")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = StandalonePriceTaxBasisSetMessagePayloadImpl.class)
public interface StandalonePriceTaxBasisSetMessagePayload extends MessagePayload {

    /**
     * discriminator value for StandalonePriceTaxBasisSetMessagePayload
     */
    String STANDALONE_PRICE_TAX_BASIS_SET = "StandalonePriceTaxBasisSet";

    /**
     *  <p><code>taxBasis</code> value of the <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePrice" rel="nofollow">StandalonePrice</a> after the <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePriceSetTaxBasisAction" rel="nofollow">Set Tax Basis</a> update action.</p>
     * @return taxBasis
     */

    @JsonProperty("taxBasis")
    public TaxBasis getTaxBasis();

    /**
     *  <p><code>taxBasis</code> value of the <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePrice" rel="nofollow">StandalonePrice</a> before the <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePriceSetTaxBasisAction" rel="nofollow">Set Tax Basis</a> update action.</p>
     * @return oldTaxBasis
     */

    @JsonProperty("oldTaxBasis")
    public TaxBasis getOldTaxBasis();

    /**
     *  <p><code>taxBasis</code> value of the <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePrice" rel="nofollow">StandalonePrice</a> after the <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePriceSetTaxBasisAction" rel="nofollow">Set Tax Basis</a> update action.</p>
     * @param taxBasis value to be set
     */

    public void setTaxBasis(final TaxBasis taxBasis);

    /**
     *  <p><code>taxBasis</code> value of the <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePrice" rel="nofollow">StandalonePrice</a> before the <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePriceSetTaxBasisAction" rel="nofollow">Set Tax Basis</a> update action.</p>
     * @param oldTaxBasis value to be set
     */

    public void setOldTaxBasis(final TaxBasis oldTaxBasis);

    /**
     * factory method
     * @return instance of StandalonePriceTaxBasisSetMessagePayload
     */
    public static StandalonePriceTaxBasisSetMessagePayload of() {
        return new StandalonePriceTaxBasisSetMessagePayloadImpl();
    }

    /**
     * factory method to create a shallow copy StandalonePriceTaxBasisSetMessagePayload
     * @param template instance to be copied
     * @return copy instance
     */
    public static StandalonePriceTaxBasisSetMessagePayload of(final StandalonePriceTaxBasisSetMessagePayload template) {
        StandalonePriceTaxBasisSetMessagePayloadImpl instance = new StandalonePriceTaxBasisSetMessagePayloadImpl();
        instance.setTaxBasis(template.getTaxBasis());
        instance.setOldTaxBasis(template.getOldTaxBasis());
        return instance;
    }

    public StandalonePriceTaxBasisSetMessagePayload copyDeep();

    /**
     * factory method to create a deep copy of StandalonePriceTaxBasisSetMessagePayload
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static StandalonePriceTaxBasisSetMessagePayload deepCopy(
            @Nullable final StandalonePriceTaxBasisSetMessagePayload template) {
        if (template == null) {
            return null;
        }
        StandalonePriceTaxBasisSetMessagePayloadImpl instance = new StandalonePriceTaxBasisSetMessagePayloadImpl();
        instance.setTaxBasis(template.getTaxBasis());
        instance.setOldTaxBasis(template.getOldTaxBasis());
        return instance;
    }

    /**
     * builder factory method for StandalonePriceTaxBasisSetMessagePayload
     * @return builder
     */
    public static StandalonePriceTaxBasisSetMessagePayloadBuilder builder() {
        return StandalonePriceTaxBasisSetMessagePayloadBuilder.of();
    }

    /**
     * create builder for StandalonePriceTaxBasisSetMessagePayload instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static StandalonePriceTaxBasisSetMessagePayloadBuilder builder(
            final StandalonePriceTaxBasisSetMessagePayload template) {
        return StandalonePriceTaxBasisSetMessagePayloadBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withStandalonePriceTaxBasisSetMessagePayload(
            Function<StandalonePriceTaxBasisSetMessagePayload, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<StandalonePriceTaxBasisSetMessagePayload> typeReference() {
        return new tools.jackson.core.type.TypeReference<StandalonePriceTaxBasisSetMessagePayload>() {
            @Override
            public String toString() {
                return "TypeReference<StandalonePriceTaxBasisSetMessagePayload>";
            }
        };
    }
}
