
package com.commercetools.api.models.tax_category;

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
 * ManagedTaxRatesDraft
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class ManagedTaxRatesDraftImpl implements ManagedTaxRatesDraft, ModelBase {

    private String key;

    private java.util.List<com.commercetools.api.models.tax_category.ManagedTaxRateDraft> rates;

    /**
     * create instance with all properties
     */
    @JsonCreator
    ManagedTaxRatesDraftImpl(@JsonProperty("key") final String key,
            @JsonProperty("rates") final java.util.List<com.commercetools.api.models.tax_category.ManagedTaxRateDraft> rates) {
        this.key = key;
        this.rates = rates;
    }

    /**
     * create empty instance
     */
    public ManagedTaxRatesDraftImpl() {
    }

    /**
     *  <p>User-defined identifier of the ManagedTaxRates.</p>
     *  <p>If the value is used by other ManagedTaxRates in the TaxCategory, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     */

    public String getKey() {
        return this.key;
    }

    /**
     *  <p>TaxRates of the ManagedTaxRates.</p>
     *  <p>If empty, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidInputError" rel="nofollow">InvalidInput</a> error is returned.</p>
     */

    public java.util.List<com.commercetools.api.models.tax_category.ManagedTaxRateDraft> getRates() {
        return this.rates;
    }

    public void setKey(final String key) {
        this.key = key;
    }

    public void setRates(final com.commercetools.api.models.tax_category.ManagedTaxRateDraft... rates) {
        this.rates = new ArrayList<>(Arrays.asList(rates));
    }

    public void setRates(final java.util.List<com.commercetools.api.models.tax_category.ManagedTaxRateDraft> rates) {
        this.rates = rates;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        ManagedTaxRatesDraftImpl that = (ManagedTaxRatesDraftImpl) o;

        return new EqualsBuilder().append(key, that.key)
                .append(rates, that.rates)
                .append(key, that.key)
                .append(rates, that.rates)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(key).append(rates).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("key", key)
                .append("rates", rates)
                .build();
    }

    @Override
    public ManagedTaxRatesDraft copyDeep() {
        return ManagedTaxRatesDraft.deepCopy(this);
    }
}
