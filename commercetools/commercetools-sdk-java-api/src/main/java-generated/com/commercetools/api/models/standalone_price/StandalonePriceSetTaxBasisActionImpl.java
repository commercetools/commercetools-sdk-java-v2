
package com.commercetools.api.models.standalone_price;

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
 *  <p>Sets the tax basis of a Standalone Price. Produces the <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePriceTaxBasisSetMessage" rel="nofollow">StandalonePriceTaxBasisSet</a> Message. If the value is unchanged, the Standalone Price is not updated and no Message is produced.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class StandalonePriceSetTaxBasisActionImpl implements StandalonePriceSetTaxBasisAction, ModelBase {

    private String action;

    private com.commercetools.api.models.common.TaxBasis taxBasis;

    /**
     * create instance with all properties
     */
    @JsonCreator
    StandalonePriceSetTaxBasisActionImpl(
            @JsonProperty("taxBasis") final com.commercetools.api.models.common.TaxBasis taxBasis) {
        this.taxBasis = taxBasis;
        this.action = SET_TAX_BASIS;
    }

    /**
     * create empty instance
     */
    public StandalonePriceSetTaxBasisActionImpl() {
        this.action = SET_TAX_BASIS;
    }

    /**
     *
     */

    public String getAction() {
        return this.action;
    }

    /**
     *  <p>Value to set. If omitted, any existing value is removed, and <code>includedInPrice</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxRate" rel="nofollow">TaxRate</a> determines whether the Price includes tax.</p>
     */

    public com.commercetools.api.models.common.TaxBasis getTaxBasis() {
        return this.taxBasis;
    }

    public void setTaxBasis(final com.commercetools.api.models.common.TaxBasis taxBasis) {
        this.taxBasis = taxBasis;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        StandalonePriceSetTaxBasisActionImpl that = (StandalonePriceSetTaxBasisActionImpl) o;

        return new EqualsBuilder().append(action, that.action)
                .append(taxBasis, that.taxBasis)
                .append(action, that.action)
                .append(taxBasis, that.taxBasis)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(action).append(taxBasis).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("action", action)
                .append("taxBasis", taxBasis)
                .build();
    }

    @Override
    public StandalonePriceSetTaxBasisAction copyDeep() {
        return StandalonePriceSetTaxBasisAction.deepCopy(this);
    }
}
