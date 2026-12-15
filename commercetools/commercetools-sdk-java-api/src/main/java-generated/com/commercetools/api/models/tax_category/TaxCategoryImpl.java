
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
 * TaxCategory
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class TaxCategoryImpl implements TaxCategory, ModelBase {

    private String id;

    private Long version;

    private java.time.ZonedDateTime createdAt;

    private java.time.ZonedDateTime lastModifiedAt;

    private com.commercetools.api.models.common.LastModifiedBy lastModifiedBy;

    private com.commercetools.api.models.common.CreatedBy createdBy;

    private String name;

    private String description;

    private java.util.List<com.commercetools.api.models.tax_category.TaxRate> rates;

    private java.util.List<com.commercetools.api.models.tax_category.TaxClassRates> classRates;

    private java.util.List<com.commercetools.api.models.tax_category.ManagedTaxRates> managedRates;

    private String key;

    /**
     * create instance with all properties
     */
    @JsonCreator
    TaxCategoryImpl(@JsonProperty("id") final String id, @JsonProperty("version") final Long version,
            @JsonProperty("createdAt") final java.time.ZonedDateTime createdAt,
            @JsonProperty("lastModifiedAt") final java.time.ZonedDateTime lastModifiedAt,
            @JsonProperty("lastModifiedBy") final com.commercetools.api.models.common.LastModifiedBy lastModifiedBy,
            @JsonProperty("createdBy") final com.commercetools.api.models.common.CreatedBy createdBy,
            @JsonProperty("name") final String name, @JsonProperty("description") final String description,
            @JsonProperty("rates") final java.util.List<com.commercetools.api.models.tax_category.TaxRate> rates,
            @JsonProperty("classRates") final java.util.List<com.commercetools.api.models.tax_category.TaxClassRates> classRates,
            @JsonProperty("managedRates") final java.util.List<com.commercetools.api.models.tax_category.ManagedTaxRates> managedRates,
            @JsonProperty("key") final String key) {
        this.id = id;
        this.version = version;
        this.createdAt = createdAt;
        this.lastModifiedAt = lastModifiedAt;
        this.lastModifiedBy = lastModifiedBy;
        this.createdBy = createdBy;
        this.name = name;
        this.description = description;
        this.rates = rates;
        this.classRates = classRates;
        this.managedRates = managedRates;
        this.key = key;
    }

    /**
     * create empty instance
     */
    public TaxCategoryImpl() {
    }

    /**
     *  <p>Unique identifier of the TaxCategory.</p>
     */

    public String getId() {
        return this.id;
    }

    /**
     *  <p>Current version of the TaxCategory.</p>
     */

    public Long getVersion() {
        return this.version;
    }

    /**
     *  <p>Date and time (UTC) the TaxCategory was initially created.</p>
     */

    public java.time.ZonedDateTime getCreatedAt() {
        return this.createdAt;
    }

    /**
     *  <p>Date and time (UTC) the TaxCategory was last updated.</p>
     */

    public java.time.ZonedDateTime getLastModifiedAt() {
        return this.lastModifiedAt;
    }

    /**
     *  <p>IDs and references that last modified the TaxCategory.</p>
     */

    public com.commercetools.api.models.common.LastModifiedBy getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    /**
     *  <p>IDs and references that created the TaxCategory.</p>
     */

    public com.commercetools.api.models.common.CreatedBy getCreatedBy() {
        return this.createdBy;
    }

    /**
     *  <p>Name of the TaxCategory.</p>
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
     *  <p>Tax rates and subrates of states and countries. Each TaxRate in the array has a unique ID.</p>
     */

    public java.util.List<com.commercetools.api.models.tax_category.TaxRate> getRates() {
        return this.rates;
    }

    /**
     *  <p>Tax classes of the TaxCategory and the countries and states where each deviates from the base <code>rates</code>. A tax class is applied to a <a href="https://docs.commercetools.com/apis/ctp:api:type:Product" rel="nofollow">Product</a> or a Product Variant by setting its <code>taxClass</code>.</p>
     */

    public java.util.List<com.commercetools.api.models.tax_category.TaxClassRates> getClassRates() {
        return this.classRates;
    }

    /**
     *  <p>Named TaxRates that the <code>classRates</code> can reference instead of the base <code>rates</code>.</p>
     */

    public java.util.List<com.commercetools.api.models.tax_category.ManagedTaxRates> getManagedRates() {
        return this.managedRates;
    }

    /**
     *  <p>User-defined unique identifier of the TaxCategory.</p>
     */

    public String getKey() {
        return this.key;
    }

    public void setId(final String id) {
        this.id = id;
    }

    public void setVersion(final Long version) {
        this.version = version;
    }

    public void setCreatedAt(final java.time.ZonedDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setLastModifiedAt(final java.time.ZonedDateTime lastModifiedAt) {
        this.lastModifiedAt = lastModifiedAt;
    }

    public void setLastModifiedBy(final com.commercetools.api.models.common.LastModifiedBy lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public void setCreatedBy(final com.commercetools.api.models.common.CreatedBy createdBy) {
        this.createdBy = createdBy;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public void setDescription(final String description) {
        this.description = description;
    }

    public void setRates(final com.commercetools.api.models.tax_category.TaxRate... rates) {
        this.rates = new ArrayList<>(Arrays.asList(rates));
    }

    public void setRates(final java.util.List<com.commercetools.api.models.tax_category.TaxRate> rates) {
        this.rates = rates;
    }

    public void setClassRates(final com.commercetools.api.models.tax_category.TaxClassRates... classRates) {
        this.classRates = new ArrayList<>(Arrays.asList(classRates));
    }

    public void setClassRates(
            final java.util.List<com.commercetools.api.models.tax_category.TaxClassRates> classRates) {
        this.classRates = classRates;
    }

    public void setManagedRates(final com.commercetools.api.models.tax_category.ManagedTaxRates... managedRates) {
        this.managedRates = new ArrayList<>(Arrays.asList(managedRates));
    }

    public void setManagedRates(
            final java.util.List<com.commercetools.api.models.tax_category.ManagedTaxRates> managedRates) {
        this.managedRates = managedRates;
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

        TaxCategoryImpl that = (TaxCategoryImpl) o;

        return new EqualsBuilder().append(id, that.id)
                .append(version, that.version)
                .append(createdAt, that.createdAt)
                .append(lastModifiedAt, that.lastModifiedAt)
                .append(lastModifiedBy, that.lastModifiedBy)
                .append(createdBy, that.createdBy)
                .append(name, that.name)
                .append(description, that.description)
                .append(rates, that.rates)
                .append(classRates, that.classRates)
                .append(managedRates, that.managedRates)
                .append(key, that.key)
                .append(id, that.id)
                .append(version, that.version)
                .append(createdAt, that.createdAt)
                .append(lastModifiedAt, that.lastModifiedAt)
                .append(lastModifiedBy, that.lastModifiedBy)
                .append(createdBy, that.createdBy)
                .append(name, that.name)
                .append(description, that.description)
                .append(rates, that.rates)
                .append(classRates, that.classRates)
                .append(managedRates, that.managedRates)
                .append(key, that.key)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(id)
                .append(version)
                .append(createdAt)
                .append(lastModifiedAt)
                .append(lastModifiedBy)
                .append(createdBy)
                .append(name)
                .append(description)
                .append(rates)
                .append(classRates)
                .append(managedRates)
                .append(key)
                .toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("id", id)
                .append("version", version)
                .append("createdAt", createdAt)
                .append("lastModifiedAt", lastModifiedAt)
                .append("lastModifiedBy", lastModifiedBy)
                .append("createdBy", createdBy)
                .append("name", name)
                .append("description", description)
                .append("rates", rates)
                .append("classRates", classRates)
                .append("managedRates", managedRates)
                .append("key", key)
                .build();
    }

    @Override
    public TaxCategory copyDeep() {
        return TaxCategory.deepCopy(this);
    }
}
