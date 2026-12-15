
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
 *  <p>Adds a <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxClassRate" rel="nofollow">TaxClassRate</a> to a tax class, or replaces the existing one for the same <code>country</code> and <code>state</code>.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class TaxCategorySetTaxClassRateActionImpl implements TaxCategorySetTaxClassRateAction, ModelBase {

    private String action;

    private String taxClass;

    private String country;

    private String state;

    private String managedRate;

    /**
     * create instance with all properties
     */
    @JsonCreator
    TaxCategorySetTaxClassRateActionImpl(@JsonProperty("taxClass") final String taxClass,
            @JsonProperty("country") final String country, @JsonProperty("state") final String state,
            @JsonProperty("managedRate") final String managedRate) {
        this.taxClass = taxClass;
        this.country = country;
        this.state = state;
        this.managedRate = managedRate;
        this.action = SET_TAX_CLASS_RATE;
    }

    /**
     * create empty instance
     */
    public TaxCategorySetTaxClassRateActionImpl() {
        this.action = SET_TAX_CLASS_RATE;
    }

    /**
     *
     */

    public String getAction() {
        return this.action;
    }

    /**
     *  <p>Key of the tax class to update.</p>
     *  <p>If the TaxCategory has no tax class with this key, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     */

    public String getTaxClass() {
        return this.taxClass;
    }

    /**
     *  <p>Country in which the TaxClassRate applies.</p>
     */

    public String getCountry() {
        return this.country;
    }

    /**
     *  <p>State within the country. Empty strings are treated as if <code>state</code> was omitted.</p>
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

    public void setTaxClass(final String taxClass) {
        this.taxClass = taxClass;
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

        TaxCategorySetTaxClassRateActionImpl that = (TaxCategorySetTaxClassRateActionImpl) o;

        return new EqualsBuilder().append(action, that.action)
                .append(taxClass, that.taxClass)
                .append(country, that.country)
                .append(state, that.state)
                .append(managedRate, that.managedRate)
                .append(action, that.action)
                .append(taxClass, that.taxClass)
                .append(country, that.country)
                .append(state, that.state)
                .append(managedRate, that.managedRate)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(action)
                .append(taxClass)
                .append(country)
                .append(state)
                .append(managedRate)
                .toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("action", action)
                .append("taxClass", taxClass)
                .append("country", country)
                .append("state", state)
                .append("managedRate", managedRate)
                .build();
    }

    @Override
    public TaxCategorySetTaxClassRateAction copyDeep() {
        return TaxCategorySetTaxClassRateAction.deepCopy(this);
    }
}
