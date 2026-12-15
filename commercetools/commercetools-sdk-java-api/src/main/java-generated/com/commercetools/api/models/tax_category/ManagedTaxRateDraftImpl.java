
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
 *  <p>A TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> for one country and state. Unlike <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxRateDraft" rel="nofollow">TaxRateDraft</a>, it has no <code>includedInPrice</code> field, because the value is inherited from the base TaxRate of the same <code>country</code> and <code>state</code>.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class ManagedTaxRateDraftImpl implements ManagedTaxRateDraft, ModelBase {

    private String name;

    private Double amount;

    private String country;

    private String state;

    private java.util.List<com.commercetools.api.models.tax_category.SubRate> subRates;

    private com.commercetools.api.models.tax_category.TaxRoundingTarget taxRoundingTarget;

    /**
     * create instance with all properties
     */
    @JsonCreator
    ManagedTaxRateDraftImpl(@JsonProperty("name") final String name, @JsonProperty("amount") final Double amount,
            @JsonProperty("country") final String country, @JsonProperty("state") final String state,
            @JsonProperty("subRates") final java.util.List<com.commercetools.api.models.tax_category.SubRate> subRates,
            @JsonProperty("taxRoundingTarget") final com.commercetools.api.models.tax_category.TaxRoundingTarget taxRoundingTarget) {
        this.name = name;
        this.amount = amount;
        this.country = country;
        this.state = state;
        this.subRates = subRates;
        this.taxRoundingTarget = taxRoundingTarget;
    }

    /**
     * create empty instance
     */
    public ManagedTaxRateDraftImpl() {
    }

    /**
     *  <p>Name of the TaxRate.</p>
     */

    public String getName() {
        return this.name;
    }

    /**
     *  <p>Tax rate.</p>
     *  <p>Either <code>amount</code> or <code>subRates</code> must be defined. If both are defined, the value of this field must be equal to the sum of the <code>subRates</code> amounts; otherwise, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     */

    public Double getAmount() {
        return this.amount;
    }

    /**
     *  <p>Country in which the TaxRate is applied in <span>ISO 3166-1 alpha-2</span> format.</p>
     *  <p>If the TaxCategory has no base TaxRate for the same <code>country</code> and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     *  <p>When you create ManagedTaxRates or use <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxCategoryAddManagedTaxRateAction" rel="nofollow">Add ManagedTaxRate</a>, if the ManagedTaxRates already have a TaxRate for the same <code>country</code> and <code>state</code>, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     *  <p>With <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxCategoryChangeManagedTaxRateAction" rel="nofollow">Change ManagedTaxRate</a>, the <code>country</code> and <code>state</code> identify the existing TaxRate to replace.</p>
     */

    public String getCountry() {
        return this.country;
    }

    /**
     *  <p>State within the country, such as Texas in the United States. The value is case-sensitive and must use the same casing as the <code>state</code> value in the Cart <code>shippingAddress</code>. Empty strings are treated as if <code>state</code> was omitted.</p>
     */

    public String getState() {
        return this.state;
    }

    /**
     *  <p>Used when the total tax is a combination of multiple taxes. If <code>amount</code> is defined, the total of all subrates must equal <code>amount</code>.</p>
     */

    public java.util.List<com.commercetools.api.models.tax_category.SubRate> getSubRates() {
        return this.subRates;
    }

    /**
     *  <p>Determines whether the <code>taxRoundingMode</code> of the Cart or Order is applied to the net price or the tax amount when the resulting TaxRate is included in the price. The field is ignored if the base TaxRate has <code>includedInPrice</code> set to <code>false</code>.</p>
     */

    public com.commercetools.api.models.tax_category.TaxRoundingTarget getTaxRoundingTarget() {
        return this.taxRoundingTarget;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public void setAmount(final Double amount) {
        this.amount = amount;
    }

    public void setCountry(final String country) {
        this.country = country;
    }

    public void setState(final String state) {
        this.state = state;
    }

    public void setSubRates(final com.commercetools.api.models.tax_category.SubRate... subRates) {
        this.subRates = new ArrayList<>(Arrays.asList(subRates));
    }

    public void setSubRates(final java.util.List<com.commercetools.api.models.tax_category.SubRate> subRates) {
        this.subRates = subRates;
    }

    public void setTaxRoundingTarget(
            final com.commercetools.api.models.tax_category.TaxRoundingTarget taxRoundingTarget) {
        this.taxRoundingTarget = taxRoundingTarget;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        ManagedTaxRateDraftImpl that = (ManagedTaxRateDraftImpl) o;

        return new EqualsBuilder().append(name, that.name)
                .append(amount, that.amount)
                .append(country, that.country)
                .append(state, that.state)
                .append(subRates, that.subRates)
                .append(taxRoundingTarget, that.taxRoundingTarget)
                .append(name, that.name)
                .append(amount, that.amount)
                .append(country, that.country)
                .append(state, that.state)
                .append(subRates, that.subRates)
                .append(taxRoundingTarget, that.taxRoundingTarget)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(name)
                .append(amount)
                .append(country)
                .append(state)
                .append(subRates)
                .append(taxRoundingTarget)
                .toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("name", name)
                .append("amount", amount)
                .append("country", country)
                .append("state", state)
                .append("subRates", subRates)
                .append("taxRoundingTarget", taxRoundingTarget)
                .build();
    }

    @Override
    public ManagedTaxRateDraft copyDeep() {
        return ManagedTaxRateDraft.deepCopy(this);
    }
}
