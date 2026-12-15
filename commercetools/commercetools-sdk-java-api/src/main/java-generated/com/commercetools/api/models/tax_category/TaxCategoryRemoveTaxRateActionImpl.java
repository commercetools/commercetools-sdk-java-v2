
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
 *  <p>If <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> have a TaxRate for the <code>country</code> and <code>state</code> of the TaxRate, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned, because a managed TaxRate requires a base TaxRate. Remove the managed TaxRate first.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class TaxCategoryRemoveTaxRateActionImpl implements TaxCategoryRemoveTaxRateAction, ModelBase {

    private String action;

    private String taxRateId;

    private String taxRateKey;

    /**
     * create instance with all properties
     */
    @JsonCreator
    TaxCategoryRemoveTaxRateActionImpl(@JsonProperty("taxRateId") final String taxRateId,
            @JsonProperty("taxRateKey") final String taxRateKey) {
        this.taxRateId = taxRateId;
        this.taxRateKey = taxRateKey;
        this.action = REMOVE_TAX_RATE;
    }

    /**
     * create empty instance
     */
    public TaxCategoryRemoveTaxRateActionImpl() {
        this.action = REMOVE_TAX_RATE;
    }

    /**
     *
     */

    public String getAction() {
        return this.action;
    }

    /**
     *  <p>ID of the TaxRate to remove. Either <code>taxRateId</code> or <code>taxRateKey</code> must be provided.</p>
     *  <p>If the referenced TaxRate does not exist within the TaxCategory, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     */

    public String getTaxRateId() {
        return this.taxRateId;
    }

    /**
     *  <p>Key of the TaxRate to remove. Either <code>taxRateId</code> or <code>taxRateKey</code> must be provided.</p>
     *  <p>If the referenced TaxRate does not exist within the TaxCategory, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     */

    public String getTaxRateKey() {
        return this.taxRateKey;
    }

    public void setTaxRateId(final String taxRateId) {
        this.taxRateId = taxRateId;
    }

    public void setTaxRateKey(final String taxRateKey) {
        this.taxRateKey = taxRateKey;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        TaxCategoryRemoveTaxRateActionImpl that = (TaxCategoryRemoveTaxRateActionImpl) o;

        return new EqualsBuilder().append(action, that.action)
                .append(taxRateId, that.taxRateId)
                .append(taxRateKey, that.taxRateKey)
                .append(action, that.action)
                .append(taxRateId, that.taxRateId)
                .append(taxRateKey, that.taxRateKey)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(action).append(taxRateId).append(taxRateKey).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("action", action)
                .append("taxRateId", taxRateId)
                .append("taxRateKey", taxRateKey)
                .build();
    }

    @Override
    public TaxCategoryRemoveTaxRateAction copyDeep() {
        return TaxCategoryRemoveTaxRateAction.deepCopy(this);
    }
}
