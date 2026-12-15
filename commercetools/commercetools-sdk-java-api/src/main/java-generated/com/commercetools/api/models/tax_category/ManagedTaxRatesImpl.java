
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
 *  <p>Named TaxRates, such as <code>reduced</code>, that a tax class of a <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxCategory" rel="nofollow">TaxCategory</a> can apply instead of the base TaxRate of a country and state. Contains one TaxRate for each country and state it covers. The ManagedTaxRates do not need to cover the same countries and states as the base <code>rates</code>, or as other ManagedTaxRates.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class ManagedTaxRatesImpl implements ManagedTaxRates, ModelBase {

    private String key;

    private java.util.List<com.commercetools.api.models.tax_category.TaxRate> rates;

    /**
     * create instance with all properties
     */
    @JsonCreator
    ManagedTaxRatesImpl(@JsonProperty("key") final String key,
            @JsonProperty("rates") final java.util.List<com.commercetools.api.models.tax_category.TaxRate> rates) {
        this.key = key;
        this.rates = rates;
    }

    /**
     * create empty instance
     */
    public ManagedTaxRatesImpl() {
    }

    /**
     *  <p>User-defined identifier of the ManagedTaxRates, unique within the TaxCategory. Referenced by the <code>managedRate</code> field of <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxClassRate" rel="nofollow">TaxClassRate</a>.</p>
     */

    public String getKey() {
        return this.key;
    }

    /**
     *  <p>TaxRates of the ManagedTaxRates, with at most one for each country and state. Each TaxRate has a unique ID across the base and managed TaxRates of the TaxCategory.</p>
     *  <p>The <code>includedInPrice</code> value of each TaxRate is inherited from the base TaxRate of the same <code>country</code> and <code>state</code>.</p>
     */

    public java.util.List<com.commercetools.api.models.tax_category.TaxRate> getRates() {
        return this.rates;
    }

    public void setKey(final String key) {
        this.key = key;
    }

    public void setRates(final com.commercetools.api.models.tax_category.TaxRate... rates) {
        this.rates = new ArrayList<>(Arrays.asList(rates));
    }

    public void setRates(final java.util.List<com.commercetools.api.models.tax_category.TaxRate> rates) {
        this.rates = rates;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        ManagedTaxRatesImpl that = (ManagedTaxRatesImpl) o;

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
    public ManagedTaxRates copyDeep() {
        return ManagedTaxRates.deepCopy(this);
    }
}
