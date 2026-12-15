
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
 *  <p>Replaces the TaxRate of the <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> with the given <code>key</code> for the <code>country</code> and <code>state</code> of the <code>rate</code>. The ID of the TaxRate is kept, so all tax classes referencing the ManagedTaxRates apply the new values.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class TaxCategoryChangeManagedTaxRateActionImpl implements TaxCategoryChangeManagedTaxRateAction, ModelBase {

    private String action;

    private String key;

    private com.commercetools.api.models.tax_category.ManagedTaxRateDraft rate;

    /**
     * create instance with all properties
     */
    @JsonCreator
    TaxCategoryChangeManagedTaxRateActionImpl(@JsonProperty("key") final String key,
            @JsonProperty("rate") final com.commercetools.api.models.tax_category.ManagedTaxRateDraft rate) {
        this.key = key;
        this.rate = rate;
        this.action = CHANGE_MANAGED_TAX_RATE;
    }

    /**
     * create empty instance
     */
    public TaxCategoryChangeManagedTaxRateActionImpl() {
        this.action = CHANGE_MANAGED_TAX_RATE;
    }

    /**
     *
     */

    public String getAction() {
        return this.action;
    }

    /**
     *  <p><code>key</code> of the ManagedTaxRates to update.</p>
     */

    public String getKey() {
        return this.key;
    }

    /**
     *  <p>New values of the TaxRate. The <code>country</code> and <code>state</code> identify the TaxRate to change.</p>
     *  <p>If the ManagedTaxRates have no TaxRate for the <code>key</code>, <code>country</code>, and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     */

    public com.commercetools.api.models.tax_category.ManagedTaxRateDraft getRate() {
        return this.rate;
    }

    public void setKey(final String key) {
        this.key = key;
    }

    public void setRate(final com.commercetools.api.models.tax_category.ManagedTaxRateDraft rate) {
        this.rate = rate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        TaxCategoryChangeManagedTaxRateActionImpl that = (TaxCategoryChangeManagedTaxRateActionImpl) o;

        return new EqualsBuilder().append(action, that.action)
                .append(key, that.key)
                .append(rate, that.rate)
                .append(action, that.action)
                .append(key, that.key)
                .append(rate, that.rate)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(action).append(key).append(rate).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("action", action)
                .append("key", key)
                .append("rate", rate)
                .build();
    }

    @Override
    public TaxCategoryChangeManagedTaxRateAction copyDeep() {
        return TaxCategoryChangeManagedTaxRateAction.deepCopy(this);
    }
}
