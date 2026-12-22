
package com.commercetools.api.models.message;

import java.time.*;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.vrap.rmf.base.client.ModelBase;
import io.vrap.rmf.base.client.utils.Generated;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import tools.jackson.databind.annotation.*;

/**
 *  <p>Generated after a successful <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePriceSetTaxBasisAction" rel="nofollow">Set Tax Basis</a> update action.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class StandalonePriceTaxBasisSetMessagePayloadImpl
        implements StandalonePriceTaxBasisSetMessagePayload, ModelBase {

    private String type;

    private com.commercetools.api.models.common.TaxBasis taxBasis;

    private com.commercetools.api.models.common.TaxBasis oldTaxBasis;

    /**
     * create instance with all properties
     */
    @JsonCreator
    StandalonePriceTaxBasisSetMessagePayloadImpl(
            @JsonProperty("taxBasis") final com.commercetools.api.models.common.TaxBasis taxBasis,
            @JsonProperty("oldTaxBasis") final com.commercetools.api.models.common.TaxBasis oldTaxBasis) {
        this.taxBasis = taxBasis;
        this.oldTaxBasis = oldTaxBasis;
        this.type = STANDALONE_PRICE_TAX_BASIS_SET;
    }

    /**
     * create empty instance
     */
    public StandalonePriceTaxBasisSetMessagePayloadImpl() {
        this.type = STANDALONE_PRICE_TAX_BASIS_SET;
    }

    /**
     *
     */

    public String getType() {
        return this.type;
    }

    /**
     *  <p><code>taxBasis</code> value of the <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePrice" rel="nofollow">StandalonePrice</a> after the <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePriceSetTaxBasisAction" rel="nofollow">Set Tax Basis</a> update action.</p>
     */

    public com.commercetools.api.models.common.TaxBasis getTaxBasis() {
        return this.taxBasis;
    }

    /**
     *  <p><code>taxBasis</code> value of the <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePrice" rel="nofollow">StandalonePrice</a> before the <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePriceSetTaxBasisAction" rel="nofollow">Set Tax Basis</a> update action.</p>
     */

    public com.commercetools.api.models.common.TaxBasis getOldTaxBasis() {
        return this.oldTaxBasis;
    }

    public void setTaxBasis(final com.commercetools.api.models.common.TaxBasis taxBasis) {
        this.taxBasis = taxBasis;
    }

    public void setOldTaxBasis(final com.commercetools.api.models.common.TaxBasis oldTaxBasis) {
        this.oldTaxBasis = oldTaxBasis;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        StandalonePriceTaxBasisSetMessagePayloadImpl that = (StandalonePriceTaxBasisSetMessagePayloadImpl) o;

        return new EqualsBuilder().append(type, that.type)
                .append(taxBasis, that.taxBasis)
                .append(oldTaxBasis, that.oldTaxBasis)
                .append(type, that.type)
                .append(taxBasis, that.taxBasis)
                .append(oldTaxBasis, that.oldTaxBasis)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(type).append(taxBasis).append(oldTaxBasis).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("type", type)
                .append("taxBasis", taxBasis)
                .append("oldTaxBasis", oldTaxBasis)
                .build();
    }

    @Override
    public StandalonePriceTaxBasisSetMessagePayload copyDeep() {
        return StandalonePriceTaxBasisSetMessagePayload.deepCopy(this);
    }
}
