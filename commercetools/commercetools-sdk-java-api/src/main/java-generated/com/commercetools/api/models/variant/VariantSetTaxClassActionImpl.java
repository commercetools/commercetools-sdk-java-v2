
package com.commercetools.api.models.variant;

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
 *  <p>Sets the tax class of the Variant. The Product of the Variant must have a <code>taxCategory</code> that defines the tax class in its <code>classRates</code>; otherwise, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class VariantSetTaxClassActionImpl implements VariantSetTaxClassAction, ModelBase {

    private String action;

    private String taxClass;

    private Boolean staged;

    /**
     * create instance with all properties
     */
    @JsonCreator
    VariantSetTaxClassActionImpl(@JsonProperty("taxClass") final String taxClass,
            @JsonProperty("staged") final Boolean staged) {
        this.taxClass = taxClass;
        this.staged = staged;
        this.action = SET_TAX_CLASS;
    }

    /**
     * create empty instance
     */
    public VariantSetTaxClassActionImpl() {
        this.action = SET_TAX_CLASS;
    }

    /**
     *
     */

    public String getAction() {
        return this.action;
    }

    /**
     *  <p>Key of the tax class to set. If omitted, any existing value is removed and the <code>taxClass</code> of the Product applies.</p>
     */

    public String getTaxClass() {
        return this.taxClass;
    }

    /**
     *  <p>Whether only the staged <code>taxClass</code> is set. If <code>false</code>, both the current and staged <code>taxClass</code> are set.</p>
     */

    public Boolean getStaged() {
        return this.staged;
    }

    public void setTaxClass(final String taxClass) {
        this.taxClass = taxClass;
    }

    public void setStaged(final Boolean staged) {
        this.staged = staged;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        VariantSetTaxClassActionImpl that = (VariantSetTaxClassActionImpl) o;

        return new EqualsBuilder().append(action, that.action)
                .append(taxClass, that.taxClass)
                .append(staged, that.staged)
                .append(action, that.action)
                .append(taxClass, that.taxClass)
                .append(staged, that.staged)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(action).append(taxClass).append(staged).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("action", action)
                .append("taxClass", taxClass)
                .append("staged", staged)
                .build();
    }

    @Override
    public VariantSetTaxClassAction copyDeep() {
        return VariantSetTaxClassAction.deepCopy(this);
    }
}
