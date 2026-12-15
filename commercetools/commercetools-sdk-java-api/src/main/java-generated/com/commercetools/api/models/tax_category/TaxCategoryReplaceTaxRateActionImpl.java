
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
 *  <p>The <code>includedInPrice</code> value of the new TaxRate also applies to all TaxRates of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> with the same <code>country</code> and <code>state</code>. If the new TaxRate has a different <code>country</code> or <code>state</code>, and ManagedTaxRates have a TaxRate for the previous ones, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class TaxCategoryReplaceTaxRateActionImpl implements TaxCategoryReplaceTaxRateAction, ModelBase {

    private String action;

    private String taxRateId;

    private String taxRateKey;

    private com.commercetools.api.models.tax_category.TaxRateDraft taxRate;

    /**
     * create instance with all properties
     */
    @JsonCreator
    TaxCategoryReplaceTaxRateActionImpl(@JsonProperty("taxRateId") final String taxRateId,
            @JsonProperty("taxRateKey") final String taxRateKey,
            @JsonProperty("taxRate") final com.commercetools.api.models.tax_category.TaxRateDraft taxRate) {
        this.taxRateId = taxRateId;
        this.taxRateKey = taxRateKey;
        this.taxRate = taxRate;
        this.action = REPLACE_TAX_RATE;
    }

    /**
     * create empty instance
     */
    public TaxCategoryReplaceTaxRateActionImpl() {
        this.action = REPLACE_TAX_RATE;
    }

    /**
     *
     */

    public String getAction() {
        return this.action;
    }

    /**
     *  <p>ID of the TaxRate to replace. Either <code>taxRateId</code> or <code>taxRateKey</code> must be provided.</p>
     *  <p>If the referenced TaxRate does not exist within the TaxCategory, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     */

    public String getTaxRateId() {
        return this.taxRateId;
    }

    /**
     *  <p>Key of the TaxRate to replace. Either <code>taxRateId</code> or <code>taxRateKey</code> must be provided.</p>
     *  <p>If the referenced TaxRate does not exist within the TaxCategory, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     */

    public String getTaxRateKey() {
        return this.taxRateKey;
    }

    /**
     *  <p>New TaxRate to replace with.</p>
     */

    public com.commercetools.api.models.tax_category.TaxRateDraft getTaxRate() {
        return this.taxRate;
    }

    public void setTaxRateId(final String taxRateId) {
        this.taxRateId = taxRateId;
    }

    public void setTaxRateKey(final String taxRateKey) {
        this.taxRateKey = taxRateKey;
    }

    public void setTaxRate(final com.commercetools.api.models.tax_category.TaxRateDraft taxRate) {
        this.taxRate = taxRate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        TaxCategoryReplaceTaxRateActionImpl that = (TaxCategoryReplaceTaxRateActionImpl) o;

        return new EqualsBuilder().append(action, that.action)
                .append(taxRateId, that.taxRateId)
                .append(taxRateKey, that.taxRateKey)
                .append(taxRate, that.taxRate)
                .append(action, that.action)
                .append(taxRateId, that.taxRateId)
                .append(taxRateKey, that.taxRateKey)
                .append(taxRate, that.taxRate)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(action)
                .append(taxRateId)
                .append(taxRateKey)
                .append(taxRate)
                .toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("action", action)
                .append("taxRateId", taxRateId)
                .append("taxRateKey", taxRateKey)
                .append("taxRate", taxRate)
                .build();
    }

    @Override
    public TaxCategoryReplaceTaxRateAction copyDeep() {
        return TaxCategoryReplaceTaxRateAction.deepCopy(this);
    }
}
