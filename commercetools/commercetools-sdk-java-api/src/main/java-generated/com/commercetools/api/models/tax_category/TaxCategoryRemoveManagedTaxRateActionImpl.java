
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
 *  <p>Removes the TaxRate for a country and state from the <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> with the given <code>key</code>. Removing the last TaxRate also removes the ManagedTaxRates.</p>
 *  <p>If the TaxRate is referenced by a <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxClassRate" rel="nofollow">TaxClassRate</a>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned. Remove or change the referencing TaxClassRates first.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class TaxCategoryRemoveManagedTaxRateActionImpl implements TaxCategoryRemoveManagedTaxRateAction, ModelBase {

    private String action;

    private String key;

    private String country;

    private String state;

    /**
     * create instance with all properties
     */
    @JsonCreator
    TaxCategoryRemoveManagedTaxRateActionImpl(@JsonProperty("key") final String key,
            @JsonProperty("country") final String country, @JsonProperty("state") final String state) {
        this.key = key;
        this.country = country;
        this.state = state;
        this.action = REMOVE_MANAGED_TAX_RATE;
    }

    /**
     * create empty instance
     */
    public TaxCategoryRemoveManagedTaxRateActionImpl() {
        this.action = REMOVE_MANAGED_TAX_RATE;
    }

    /**
     *
     */

    public String getAction() {
        return this.action;
    }

    /**
     *  <p><code>key</code> of the ManagedTaxRates to update.</p>
     *  <p>If the ManagedTaxRates have no TaxRate for the <code>key</code>, <code>country</code>, and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     */

    public String getKey() {
        return this.key;
    }

    /**
     *  <p>Country of the TaxRate to remove.</p>
     */

    public String getCountry() {
        return this.country;
    }

    /**
     *  <p>State of the TaxRate to remove. Empty strings are treated as if <code>state</code> was omitted.</p>
     */

    public String getState() {
        return this.state;
    }

    public void setKey(final String key) {
        this.key = key;
    }

    public void setCountry(final String country) {
        this.country = country;
    }

    public void setState(final String state) {
        this.state = state;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        TaxCategoryRemoveManagedTaxRateActionImpl that = (TaxCategoryRemoveManagedTaxRateActionImpl) o;

        return new EqualsBuilder().append(action, that.action)
                .append(key, that.key)
                .append(country, that.country)
                .append(state, that.state)
                .append(action, that.action)
                .append(key, that.key)
                .append(country, that.country)
                .append(state, that.state)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(action).append(key).append(country).append(state).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("action", action)
                .append("key", key)
                .append("country", country)
                .append("state", state)
                .build();
    }

    @Override
    public TaxCategoryRemoveManagedTaxRateAction copyDeep() {
        return TaxCategoryRemoveManagedTaxRateAction.deepCopy(this);
    }
}
