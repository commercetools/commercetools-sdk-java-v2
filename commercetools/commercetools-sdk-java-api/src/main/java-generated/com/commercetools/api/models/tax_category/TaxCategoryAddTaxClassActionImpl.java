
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
 *  <p>Adds a tax class to the TaxCategory.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class TaxCategoryAddTaxClassActionImpl implements TaxCategoryAddTaxClassAction, ModelBase {

    private String action;

    private String taxClass;

    private java.util.List<com.commercetools.api.models.tax_category.TaxClassRate> rates;

    /**
     * create instance with all properties
     */
    @JsonCreator
    TaxCategoryAddTaxClassActionImpl(@JsonProperty("taxClass") final String taxClass,
            @JsonProperty("rates") final java.util.List<com.commercetools.api.models.tax_category.TaxClassRate> rates) {
        this.taxClass = taxClass;
        this.rates = rates;
        this.action = ADD_TAX_CLASS;
    }

    /**
     * create empty instance
     */
    public TaxCategoryAddTaxClassActionImpl() {
        this.action = ADD_TAX_CLASS;
    }

    /**
     *
     */

    public String getAction() {
        return this.action;
    }

    /**
     *  <p>Key of the tax class to add.</p>
     *  <p>If the value is used by another tax class in the TaxCategory, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     */

    public String getTaxClass() {
        return this.taxClass;
    }

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If omitted, the tax class is declared without deviations.</p>
     */

    public java.util.List<com.commercetools.api.models.tax_category.TaxClassRate> getRates() {
        return this.rates;
    }

    public void setTaxClass(final String taxClass) {
        this.taxClass = taxClass;
    }

    public void setRates(final com.commercetools.api.models.tax_category.TaxClassRate... rates) {
        this.rates = new ArrayList<>(Arrays.asList(rates));
    }

    public void setRates(final java.util.List<com.commercetools.api.models.tax_category.TaxClassRate> rates) {
        this.rates = rates;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        TaxCategoryAddTaxClassActionImpl that = (TaxCategoryAddTaxClassActionImpl) o;

        return new EqualsBuilder().append(action, that.action)
                .append(taxClass, that.taxClass)
                .append(rates, that.rates)
                .append(action, that.action)
                .append(taxClass, that.taxClass)
                .append(rates, that.rates)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(action).append(taxClass).append(rates).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("action", action)
                .append("taxClass", taxClass)
                .append("rates", rates)
                .build();
    }

    @Override
    public TaxCategoryAddTaxClassAction copyDeep() {
        return TaxCategoryAddTaxClassAction.deepCopy(this);
    }
}
