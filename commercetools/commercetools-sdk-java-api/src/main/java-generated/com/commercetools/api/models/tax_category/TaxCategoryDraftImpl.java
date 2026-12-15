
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
 * TaxCategoryDraft
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class TaxCategoryDraftImpl implements TaxCategoryDraft, ModelBase {

    private String name;

    private String description;

    private java.util.List<com.commercetools.api.models.tax_category.TaxRateDraft> rates;

    private java.util.List<com.commercetools.api.models.tax_category.ManagedTaxRatesDraft> managedRates;

    private java.util.List<com.commercetools.api.models.tax_category.TaxClassRatesDraft> classRates;

    private String key;

    /**
     * create instance with all properties
     */
    @JsonCreator
    TaxCategoryDraftImpl(@JsonProperty("name") final String name, @JsonProperty("description") final String description,
            @JsonProperty("rates") final java.util.List<com.commercetools.api.models.tax_category.TaxRateDraft> rates,
            @JsonProperty("managedRates") final java.util.List<com.commercetools.api.models.tax_category.ManagedTaxRatesDraft> managedRates,
            @JsonProperty("classRates") final java.util.List<com.commercetools.api.models.tax_category.TaxClassRatesDraft> classRates,
            @JsonProperty("key") final String key) {
        this.name = name;
        this.description = description;
        this.rates = rates;
        this.managedRates = managedRates;
        this.classRates = classRates;
        this.key = key;
    }

    /**
     * create empty instance
     */
    public TaxCategoryDraftImpl() {
    }

    /**
     *  <p>Name of the TaxCategory.</p>
     *  <p>If the provided name is used by another TaxCategory in the Project, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     */

    public String getName() {
        return this.name;
    }

    /**
     *  <p>Description of the TaxCategory.</p>
     */

    public String getDescription() {
        return this.description;
    }

    /**
     *  <p>Tax rates and subrates of states and countries.</p>
     */

    public java.util.List<com.commercetools.api.models.tax_category.TaxRateDraft> getRates() {
        return this.rates;
    }

    /**
     *  <p>Named TaxRates that the <code>classRates</code> can reference instead of the base <code>rates</code>. Each TaxRate of the ManagedTaxRates requires a base TaxRate in <code>rates</code> for the same <code>country</code> and <code>state</code>.</p>
     */

    public java.util.List<com.commercetools.api.models.tax_category.ManagedTaxRatesDraft> getManagedRates() {
        return this.managedRates;
    }

    /**
     *  <p>Tax classes of the TaxCategory and the countries and states where each deviates from the base <code>rates</code>. A tax class is applied to a <a href="https://docs.commercetools.com/apis/ctp:api:type:Product" rel="nofollow">Product</a> or a Product Variant by setting its <code>taxClass</code>.</p>
     */

    public java.util.List<com.commercetools.api.models.tax_category.TaxClassRatesDraft> getClassRates() {
        return this.classRates;
    }

    /**
     *  <p>User-defined unique identifier for the TaxCategory.</p>
     *  <p>If the value is used by another TaxCategory in the Project, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     */

    public String getKey() {
        return this.key;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public void setDescription(final String description) {
        this.description = description;
    }

    public void setRates(final com.commercetools.api.models.tax_category.TaxRateDraft... rates) {
        this.rates = new ArrayList<>(Arrays.asList(rates));
    }

    public void setRates(final java.util.List<com.commercetools.api.models.tax_category.TaxRateDraft> rates) {
        this.rates = rates;
    }

    public void setManagedRates(final com.commercetools.api.models.tax_category.ManagedTaxRatesDraft... managedRates) {
        this.managedRates = new ArrayList<>(Arrays.asList(managedRates));
    }

    public void setManagedRates(
            final java.util.List<com.commercetools.api.models.tax_category.ManagedTaxRatesDraft> managedRates) {
        this.managedRates = managedRates;
    }

    public void setClassRates(final com.commercetools.api.models.tax_category.TaxClassRatesDraft... classRates) {
        this.classRates = new ArrayList<>(Arrays.asList(classRates));
    }

    public void setClassRates(
            final java.util.List<com.commercetools.api.models.tax_category.TaxClassRatesDraft> classRates) {
        this.classRates = classRates;
    }

    public void setKey(final String key) {
        this.key = key;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        TaxCategoryDraftImpl that = (TaxCategoryDraftImpl) o;

        return new EqualsBuilder().append(name, that.name)
                .append(description, that.description)
                .append(rates, that.rates)
                .append(managedRates, that.managedRates)
                .append(classRates, that.classRates)
                .append(key, that.key)
                .append(name, that.name)
                .append(description, that.description)
                .append(rates, that.rates)
                .append(managedRates, that.managedRates)
                .append(classRates, that.classRates)
                .append(key, that.key)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(name)
                .append(description)
                .append(rates)
                .append(managedRates)
                .append(classRates)
                .append(key)
                .toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("name", name)
                .append("description", description)
                .append("rates", rates)
                .append("managedRates", managedRates)
                .append("classRates", classRates)
                .append("key", key)
                .build();
    }

    @Override
    public TaxCategoryDraft copyDeep() {
        return TaxCategoryDraft.deepCopy(this);
    }
}
