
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
 *  <p>Removes a tax class from the TaxCategory. The <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> that the tax class references aren't removed, because other tax classes can reference them too. To remove unused ManagedTaxRates, use the <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxCategoryRemoveManagedTaxRateAction" rel="nofollow">Remove ManagedTaxRate</a> update action.</p>
 *  <p>If a <a href="https://docs.commercetools.com/apis/ctp:api:type:Product" rel="nofollow">Product</a> or a Product Variant of the TaxCategory uses the tax class, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned. Remove the <code>taxClass</code> from them first.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class TaxCategoryRemoveTaxClassActionImpl implements TaxCategoryRemoveTaxClassAction, ModelBase {

    private String action;

    private String taxClass;

    /**
     * create instance with all properties
     */
    @JsonCreator
    TaxCategoryRemoveTaxClassActionImpl(@JsonProperty("taxClass") final String taxClass) {
        this.taxClass = taxClass;
        this.action = REMOVE_TAX_CLASS;
    }

    /**
     * create empty instance
     */
    public TaxCategoryRemoveTaxClassActionImpl() {
        this.action = REMOVE_TAX_CLASS;
    }

    /**
     *
     */

    public String getAction() {
        return this.action;
    }

    /**
     *  <p>Key of the tax class to remove.</p>
     *  <p>If the TaxCategory has no tax class with this key, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     */

    public String getTaxClass() {
        return this.taxClass;
    }

    public void setTaxClass(final String taxClass) {
        this.taxClass = taxClass;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        TaxCategoryRemoveTaxClassActionImpl that = (TaxCategoryRemoveTaxClassActionImpl) o;

        return new EqualsBuilder().append(action, that.action)
                .append(taxClass, that.taxClass)
                .append(action, that.action)
                .append(taxClass, that.taxClass)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(action).append(taxClass).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("action", action)
                .append("taxClass", taxClass)
                .build();
    }

    @Override
    public TaxCategoryRemoveTaxClassAction copyDeep() {
        return TaxCategoryRemoveTaxClassAction.deepCopy(this);
    }
}
