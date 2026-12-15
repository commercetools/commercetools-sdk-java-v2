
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
 *  <p>The tax treatment of a tax class for one country and state.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class TaxClassRateImpl implements TaxClassRate, ModelBase {

    private String country;

    private String state;

    private String managedRate;

    /**
     * create instance with all properties
     */
    @JsonCreator
    TaxClassRateImpl(@JsonProperty("country") final String country, @JsonProperty("state") final String state,
            @JsonProperty("managedRate") final String managedRate) {
        this.country = country;
        this.state = state;
        this.managedRate = managedRate;
    }

    /**
     * create empty instance
     */
    public TaxClassRateImpl() {
    }

    /**
     *  <p>Country in which the TaxClassRate applies in <span>ISO 3166-1 alpha-2</span> format.</p>
     *  <p>If the provided combination of <code>country</code> and <code>state</code> exists more than once for the tax class, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     */

    public String getCountry() {
        return this.country;
    }

    /**
     *  <p>State within the country. The value is case-sensitive and must use the same casing as the <code>state</code> value in the Cart <code>shippingAddress</code>. Empty strings are treated as if <code>state</code> was omitted.</p>
     */

    public String getState() {
        return this.state;
    }

    /**
     *  <p><code>key</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> whose TaxRate for the same <code>country</code> and <code>state</code> applies to the tax class.</p>
     *  <p>If the ManagedTaxRates with this <code>key</code> have no TaxRate for the <code>country</code> and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     */

    public String getManagedRate() {
        return this.managedRate;
    }

    public void setCountry(final String country) {
        this.country = country;
    }

    public void setState(final String state) {
        this.state = state;
    }

    public void setManagedRate(final String managedRate) {
        this.managedRate = managedRate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        TaxClassRateImpl that = (TaxClassRateImpl) o;

        return new EqualsBuilder().append(country, that.country)
                .append(state, that.state)
                .append(managedRate, that.managedRate)
                .append(country, that.country)
                .append(state, that.state)
                .append(managedRate, that.managedRate)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(country).append(state).append(managedRate).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("country", country)
                .append("state", state)
                .append("managedRate", managedRate)
                .build();
    }

    @Override
    public TaxClassRate copyDeep() {
        return TaxClassRate.deepCopy(this);
    }
}
