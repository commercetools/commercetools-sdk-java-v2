
package com.commercetools.api.models.product;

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
 *  <p>Cannot be staged. Published Products are immediately updated. The Product must have a <code>taxCategory</code> that defines the tax class in its <code>classRates</code>; otherwise, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class ProductSetTaxClassActionImpl implements ProductSetTaxClassAction, ModelBase {

    private String action;

    private String taxClass;

    /**
     * create instance with all properties
     */
    @JsonCreator
    ProductSetTaxClassActionImpl(@JsonProperty("taxClass") final String taxClass) {
        this.taxClass = taxClass;
        this.action = SET_TAX_CLASS;
    }

    /**
     * create empty instance
     */
    public ProductSetTaxClassActionImpl() {
        this.action = SET_TAX_CLASS;
    }

    /**
     *
     */

    public String getAction() {
        return this.action;
    }

    /**
     *  <p>Key of the tax class to set. If omitted, any existing value is removed.</p>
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

        ProductSetTaxClassActionImpl that = (ProductSetTaxClassActionImpl) o;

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
    public ProductSetTaxClassAction copyDeep() {
        return ProductSetTaxClassAction.deepCopy(this);
    }
}
