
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
 *  <p>A tax class of a <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxCategory" rel="nofollow">TaxCategory</a> and the countries and states where it deviates from the base TaxRates.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class TaxClassRatesImpl implements TaxClassRates, ModelBase {

    private String taxClass;

    private java.util.List<com.commercetools.api.models.tax_category.TaxClassRate> rates;

    /**
     * create instance with all properties
     */
    @JsonCreator
    TaxClassRatesImpl(@JsonProperty("taxClass") final String taxClass,
            @JsonProperty("rates") final java.util.List<com.commercetools.api.models.tax_category.TaxClassRate> rates) {
        this.taxClass = taxClass;
        this.rates = rates;
    }

    /**
     * create empty instance
     */
    public TaxClassRatesImpl() {
    }

    /**
     *  <p>Key of the tax class. Set it as <code>taxClass</code> on a <a href="https://docs.commercetools.com/apis/ctp:api:type:Product" rel="nofollow">Product</a> or a Product Variant to apply the tax class. Unique within the TaxCategory.</p>
     */

    public String getTaxClass() {
        return this.taxClass;
    }

    /**
     *  <p>Countries and states where the tax class uses a TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> instead of the base TaxRate. If empty, the tax class is declared without deviations and always uses the base TaxRates.</p>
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

        TaxClassRatesImpl that = (TaxClassRatesImpl) o;

        return new EqualsBuilder().append(taxClass, that.taxClass)
                .append(rates, that.rates)
                .append(taxClass, that.taxClass)
                .append(rates, that.rates)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(taxClass).append(rates).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("taxClass", taxClass)
                .append("rates", rates)
                .build();
    }

    @Override
    public TaxClassRates copyDeep() {
        return TaxClassRates.deepCopy(this);
    }
}
