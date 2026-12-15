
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
 *  <p>Adds a TaxRate for a country and state to the <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> with the given <code>key</code>. If the TaxCategory has no ManagedTaxRates with this <code>key</code>, they are created.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class TaxCategoryAddManagedTaxRateActionImpl implements TaxCategoryAddManagedTaxRateAction, ModelBase {

    private String action;

    private String key;

    private com.commercetools.api.models.tax_category.ManagedTaxRateDraft rate;

    /**
     * create instance with all properties
     */
    @JsonCreator
    TaxCategoryAddManagedTaxRateActionImpl(@JsonProperty("key") final String key,
            @JsonProperty("rate") final com.commercetools.api.models.tax_category.ManagedTaxRateDraft rate) {
        this.key = key;
        this.rate = rate;
        this.action = ADD_MANAGED_TAX_RATE;
    }

    /**
     * create empty instance
     */
    public TaxCategoryAddManagedTaxRateActionImpl() {
        this.action = ADD_MANAGED_TAX_RATE;
    }

    /**
     *
     */

    public String getAction() {
        return this.action;
    }

    /**
     *  <p><code>key</code> of the ManagedTaxRates to add the TaxRate to.</p>
     */

    public String getKey() {
        return this.key;
    }

    /**
     *  <p>Value to append to the <code>rates</code> array of the ManagedTaxRates.</p>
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

        TaxCategoryAddManagedTaxRateActionImpl that = (TaxCategoryAddManagedTaxRateActionImpl) o;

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
    public TaxCategoryAddManagedTaxRateAction copyDeep() {
        return TaxCategoryAddManagedTaxRateAction.deepCopy(this);
    }
}
