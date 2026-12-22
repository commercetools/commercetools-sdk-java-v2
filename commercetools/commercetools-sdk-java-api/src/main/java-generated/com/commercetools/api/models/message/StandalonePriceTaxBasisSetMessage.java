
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
 *     StandalonePriceTaxBasisSetMessage standalonePriceTaxBasisSetMessage = StandalonePriceTaxBasisSetMessage.builder()
 *             .id("{id}")
 *             .version(0.3)
 *             .createdAt(ZonedDateTime.parse("2022-01-01T12:00:00.301Z"))
 *             .lastModifiedAt(ZonedDateTime.parse("2022-01-01T12:00:00.301Z"))
 *             .sequenceNumber(0.3)
 *             .resource(resourceBuilder -> resourceBuilder)
 *             .resourceVersion(0.3)
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("StandalonePriceTaxBasisSet")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = StandalonePriceTaxBasisSetMessageImpl.class)
public interface StandalonePriceTaxBasisSetMessage extends Message {

    /**
     * discriminator value for StandalonePriceTaxBasisSetMessage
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
     * @return instance of StandalonePriceTaxBasisSetMessage
     */
    public static StandalonePriceTaxBasisSetMessage of() {
        return new StandalonePriceTaxBasisSetMessageImpl();
    }

    /**
     * factory method to create a shallow copy StandalonePriceTaxBasisSetMessage
     * @param template instance to be copied
     * @return copy instance
     */
    public static StandalonePriceTaxBasisSetMessage of(final StandalonePriceTaxBasisSetMessage template) {
        StandalonePriceTaxBasisSetMessageImpl instance = new StandalonePriceTaxBasisSetMessageImpl();
        instance.setId(template.getId());
        instance.setVersion(template.getVersion());
        instance.setCreatedAt(template.getCreatedAt());
        instance.setLastModifiedAt(template.getLastModifiedAt());
        instance.setLastModifiedBy(template.getLastModifiedBy());
        instance.setCreatedBy(template.getCreatedBy());
        instance.setSequenceNumber(template.getSequenceNumber());
        instance.setResource(template.getResource());
        instance.setResourceVersion(template.getResourceVersion());
        instance.setResourceUserProvidedIdentifiers(template.getResourceUserProvidedIdentifiers());
        instance.setTaxBasis(template.getTaxBasis());
        instance.setOldTaxBasis(template.getOldTaxBasis());
        return instance;
    }

    public StandalonePriceTaxBasisSetMessage copyDeep();

    /**
     * factory method to create a deep copy of StandalonePriceTaxBasisSetMessage
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static StandalonePriceTaxBasisSetMessage deepCopy(
            @Nullable final StandalonePriceTaxBasisSetMessage template) {
        if (template == null) {
            return null;
        }
        StandalonePriceTaxBasisSetMessageImpl instance = new StandalonePriceTaxBasisSetMessageImpl();
        instance.setId(template.getId());
        instance.setVersion(template.getVersion());
        instance.setCreatedAt(template.getCreatedAt());
        instance.setLastModifiedAt(template.getLastModifiedAt());
        instance.setLastModifiedBy(
            com.commercetools.api.models.common.LastModifiedBy.deepCopy(template.getLastModifiedBy()));
        instance.setCreatedBy(com.commercetools.api.models.common.CreatedBy.deepCopy(template.getCreatedBy()));
        instance.setSequenceNumber(template.getSequenceNumber());
        instance.setResource(com.commercetools.api.models.common.Reference.deepCopy(template.getResource()));
        instance.setResourceVersion(template.getResourceVersion());
        instance.setResourceUserProvidedIdentifiers(com.commercetools.api.models.message.UserProvidedIdentifiers
                .deepCopy(template.getResourceUserProvidedIdentifiers()));
        instance.setTaxBasis(template.getTaxBasis());
        instance.setOldTaxBasis(template.getOldTaxBasis());
        return instance;
    }

    /**
     * builder factory method for StandalonePriceTaxBasisSetMessage
     * @return builder
     */
    public static StandalonePriceTaxBasisSetMessageBuilder builder() {
        return StandalonePriceTaxBasisSetMessageBuilder.of();
    }

    /**
     * create builder for StandalonePriceTaxBasisSetMessage instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static StandalonePriceTaxBasisSetMessageBuilder builder(final StandalonePriceTaxBasisSetMessage template) {
        return StandalonePriceTaxBasisSetMessageBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withStandalonePriceTaxBasisSetMessage(Function<StandalonePriceTaxBasisSetMessage, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<StandalonePriceTaxBasisSetMessage> typeReference() {
        return new tools.jackson.core.type.TypeReference<StandalonePriceTaxBasisSetMessage>() {
            @Override
            public String toString() {
                return "TypeReference<StandalonePriceTaxBasisSetMessage>";
            }
        };
    }
}
