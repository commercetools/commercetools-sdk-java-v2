
package com.commercetools.api.models.project;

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
 * Project
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class ProjectImpl implements Project, ModelBase {

    private Long version;

    private String key;

    private String name;

    private java.util.List<String> countries;

    private java.util.List<String> currencies;

    private java.util.List<String> languages;

    private java.time.ZonedDateTime createdAt;

    private String trialUntil;

    private com.commercetools.api.models.message.MessagesConfiguration messages;

    private com.commercetools.api.models.project.CartsConfiguration carts;

    private com.commercetools.api.models.project.ShoppingListsConfiguration shoppingLists;

    private com.commercetools.api.models.project.ShippingRateInputType shippingRateInputType;

    private com.commercetools.api.models.project.ExternalOAuth externalOAuth;

    private com.commercetools.api.models.project.ExternalIdpSettings externalIdpSettings;

    private com.commercetools.api.models.project.SearchIndexingConfiguration searchIndexing;

    private com.commercetools.api.models.project.BusinessUnitConfiguration businessUnits;

    private com.commercetools.api.models.project.InventoryConfiguration inventory;

    private com.commercetools.api.models.project.DiscountsConfiguration discounts;

    private com.commercetools.api.models.project.ProductCatalogModel productCatalogModel;

    /**
     * create instance with all properties
     */
    @JsonCreator
    ProjectImpl(@JsonProperty("version") final Long version, @JsonProperty("key") final String key,
            @JsonProperty("name") final String name, @JsonProperty("countries") final java.util.List<String> countries,
            @JsonProperty("currencies") final java.util.List<String> currencies,
            @JsonProperty("languages") final java.util.List<String> languages,
            @JsonProperty("createdAt") final java.time.ZonedDateTime createdAt,
            @JsonProperty("trialUntil") final String trialUntil,
            @JsonProperty("messages") final com.commercetools.api.models.message.MessagesConfiguration messages,
            @JsonProperty("carts") final com.commercetools.api.models.project.CartsConfiguration carts,
            @JsonProperty("shoppingLists") final com.commercetools.api.models.project.ShoppingListsConfiguration shoppingLists,
            @JsonProperty("shippingRateInputType") final com.commercetools.api.models.project.ShippingRateInputType shippingRateInputType,
            @JsonProperty("externalOAuth") final com.commercetools.api.models.project.ExternalOAuth externalOAuth,
            @JsonProperty("externalIdpSettings") final com.commercetools.api.models.project.ExternalIdpSettings externalIdpSettings,
            @JsonProperty("searchIndexing") final com.commercetools.api.models.project.SearchIndexingConfiguration searchIndexing,
            @JsonProperty("businessUnits") final com.commercetools.api.models.project.BusinessUnitConfiguration businessUnits,
            @JsonProperty("inventory") final com.commercetools.api.models.project.InventoryConfiguration inventory,
            @JsonProperty("discounts") final com.commercetools.api.models.project.DiscountsConfiguration discounts,
            @JsonProperty("productCatalogModel") final com.commercetools.api.models.project.ProductCatalogModel productCatalogModel) {
        this.version = version;
        this.key = key;
        this.name = name;
        this.countries = countries;
        this.currencies = currencies;
        this.languages = languages;
        this.createdAt = createdAt;
        this.trialUntil = trialUntil;
        this.messages = messages;
        this.carts = carts;
        this.shoppingLists = shoppingLists;
        this.shippingRateInputType = shippingRateInputType;
        this.externalOAuth = externalOAuth;
        this.externalIdpSettings = externalIdpSettings;
        this.searchIndexing = searchIndexing;
        this.businessUnits = businessUnits;
        this.inventory = inventory;
        this.discounts = discounts;
        this.productCatalogModel = productCatalogModel;
    }

    /**
     * create empty instance
     */
    public ProjectImpl() {
    }

    /**
     *  <p>Current version of the Project.</p>
     */

    public Long getVersion() {
        return this.version;
    }

    /**
     *  <p>User-defined unique identifier of the Project.</p>
     */

    public String getKey() {
        return this.key;
    }

    /**
     *  <p>Name of the Project.</p>
     */

    public String getName() {
        return this.name;
    }

    /**
     *  <p>Country code of the geographic location.</p>
     */

    public java.util.List<String> getCountries() {
        return this.countries;
    }

    /**
     *  <p>Currency code of the country. A Project must have at least one currency.</p>
     */

    public java.util.List<String> getCurrencies() {
        return this.currencies;
    }

    /**
     *  <p>Language of the country. A Project must have at least one language.</p>
     */

    public java.util.List<String> getLanguages() {
        return this.languages;
    }

    /**
     *  <p>Date and time (UTC) the Project was initially created.</p>
     */

    public java.time.ZonedDateTime getCreatedAt() {
        return this.createdAt;
    }

    /**
     *  <p>Date in YYYY-MM format specifying when the trial period for the Project ends. Only present on Projects in trial period.</p>
     */

    public String getTrialUntil() {
        return this.trialUntil;
    }

    /**
     *  <p>Holds the configuration for the <span>Messages Query</span> feature.</p>
     */

    public com.commercetools.api.models.message.MessagesConfiguration getMessages() {
        return this.messages;
    }

    /**
     *  <p>Holds the configuration for the <span>Carts</span> feature.</p>
     */

    public com.commercetools.api.models.project.CartsConfiguration getCarts() {
        return this.carts;
    }

    /**
     *  <p>Holds the configuration for the <span>Shopping Lists</span> feature.</p>
     */

    public com.commercetools.api.models.project.ShoppingListsConfiguration getShoppingLists() {
        return this.shoppingLists;
    }

    /**
     *  <p>Holds the configuration for the <a href="https://docs.commercetools.com/apis/ctp:api:type:ShippingRatePriceTier" rel="nofollow">tiered shipping rates</a> feature.</p>
     */

    public com.commercetools.api.models.project.ShippingRateInputType getShippingRateInputType() {
        return this.shippingRateInputType;
    }

    /**
     *  <p>Represents a RFC 7662 compliant <span>OAuth 2.0 Token Introspection</span> endpoint.</p>
     */

    public com.commercetools.api.models.project.ExternalOAuth getExternalOAuth() {
        return this.externalOAuth;
    }

    /**
     *  <p>Settings of an external OpenID Connect identity provider.</p>
     */

    public com.commercetools.api.models.project.ExternalIdpSettings getExternalIdpSettings() {
        return this.externalIdpSettings;
    }

    /**
     *  <p>Controls indexing of resources to be provided on high performance read-only search endpoints.</p>
     */

    public com.commercetools.api.models.project.SearchIndexingConfiguration getSearchIndexing() {
        return this.searchIndexing;
    }

    /**
     *  <p>Holds configuration specific to <a href="https://docs.commercetools.com/apis/ctp:api:type:BusinessUnit" rel="nofollow">Business Units</a>.</p>
     */

    public com.commercetools.api.models.project.BusinessUnitConfiguration getBusinessUnits() {
        return this.businessUnits;
    }

    /**
     *  <p>Holds configuration specific to inventory.</p>
     */

    public com.commercetools.api.models.project.InventoryConfiguration getInventory() {
        return this.inventory;
    }

    /**
     *  <p>Holds configuration specific to discounts, including how Product and Cart Discounts are combined in every Cart of the Project.</p>
     */

    public com.commercetools.api.models.project.DiscountsConfiguration getDiscounts() {
        return this.discounts;
    }

    /**
     *  <p>Determines how Product Variants are managed in the Project.</p>
     *  <p>The <code>x-catalog-model</code> request header can override the effective Catalog model for a single request to resources that resolve Variant data, such as Carts, Orders, and Shopping Lists, independent of the Project's configured Catalog model. Use it during <span>migration</span> to test Modular Catalog behavior on selected requests before changing the Project's configured Catalog model. It is intended as a migration aid, not as a permanent substitute for the Project configuration. It has no effect on Product update actions.</p>
     */

    public com.commercetools.api.models.project.ProductCatalogModel getProductCatalogModel() {
        return this.productCatalogModel;
    }

    public void setVersion(final Long version) {
        this.version = version;
    }

    public void setKey(final String key) {
        this.key = key;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public void setCountries(final String... countries) {
        this.countries = new ArrayList<>(Arrays.asList(countries));
    }

    public void setCountries(final java.util.List<String> countries) {
        this.countries = countries;
    }

    public void setCurrencies(final String... currencies) {
        this.currencies = new ArrayList<>(Arrays.asList(currencies));
    }

    public void setCurrencies(final java.util.List<String> currencies) {
        this.currencies = currencies;
    }

    public void setLanguages(final String... languages) {
        this.languages = new ArrayList<>(Arrays.asList(languages));
    }

    public void setLanguages(final java.util.List<String> languages) {
        this.languages = languages;
    }

    public void setCreatedAt(final java.time.ZonedDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setTrialUntil(final String trialUntil) {
        this.trialUntil = trialUntil;
    }

    public void setMessages(final com.commercetools.api.models.message.MessagesConfiguration messages) {
        this.messages = messages;
    }

    public void setCarts(final com.commercetools.api.models.project.CartsConfiguration carts) {
        this.carts = carts;
    }

    public void setShoppingLists(final com.commercetools.api.models.project.ShoppingListsConfiguration shoppingLists) {
        this.shoppingLists = shoppingLists;
    }

    public void setShippingRateInputType(
            final com.commercetools.api.models.project.ShippingRateInputType shippingRateInputType) {
        this.shippingRateInputType = shippingRateInputType;
    }

    public void setExternalOAuth(final com.commercetools.api.models.project.ExternalOAuth externalOAuth) {
        this.externalOAuth = externalOAuth;
    }

    public void setExternalIdpSettings(
            final com.commercetools.api.models.project.ExternalIdpSettings externalIdpSettings) {
        this.externalIdpSettings = externalIdpSettings;
    }

    public void setSearchIndexing(
            final com.commercetools.api.models.project.SearchIndexingConfiguration searchIndexing) {
        this.searchIndexing = searchIndexing;
    }

    public void setBusinessUnits(final com.commercetools.api.models.project.BusinessUnitConfiguration businessUnits) {
        this.businessUnits = businessUnits;
    }

    public void setInventory(final com.commercetools.api.models.project.InventoryConfiguration inventory) {
        this.inventory = inventory;
    }

    public void setDiscounts(final com.commercetools.api.models.project.DiscountsConfiguration discounts) {
        this.discounts = discounts;
    }

    public void setProductCatalogModel(
            final com.commercetools.api.models.project.ProductCatalogModel productCatalogModel) {
        this.productCatalogModel = productCatalogModel;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        ProjectImpl that = (ProjectImpl) o;

        return new EqualsBuilder().append(version, that.version)
                .append(key, that.key)
                .append(name, that.name)
                .append(countries, that.countries)
                .append(currencies, that.currencies)
                .append(languages, that.languages)
                .append(createdAt, that.createdAt)
                .append(trialUntil, that.trialUntil)
                .append(messages, that.messages)
                .append(carts, that.carts)
                .append(shoppingLists, that.shoppingLists)
                .append(shippingRateInputType, that.shippingRateInputType)
                .append(externalOAuth, that.externalOAuth)
                .append(externalIdpSettings, that.externalIdpSettings)
                .append(searchIndexing, that.searchIndexing)
                .append(businessUnits, that.businessUnits)
                .append(inventory, that.inventory)
                .append(discounts, that.discounts)
                .append(productCatalogModel, that.productCatalogModel)
                .append(version, that.version)
                .append(key, that.key)
                .append(name, that.name)
                .append(countries, that.countries)
                .append(currencies, that.currencies)
                .append(languages, that.languages)
                .append(createdAt, that.createdAt)
                .append(trialUntil, that.trialUntil)
                .append(messages, that.messages)
                .append(carts, that.carts)
                .append(shoppingLists, that.shoppingLists)
                .append(shippingRateInputType, that.shippingRateInputType)
                .append(externalOAuth, that.externalOAuth)
                .append(externalIdpSettings, that.externalIdpSettings)
                .append(searchIndexing, that.searchIndexing)
                .append(businessUnits, that.businessUnits)
                .append(inventory, that.inventory)
                .append(discounts, that.discounts)
                .append(productCatalogModel, that.productCatalogModel)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(version)
                .append(key)
                .append(name)
                .append(countries)
                .append(currencies)
                .append(languages)
                .append(createdAt)
                .append(trialUntil)
                .append(messages)
                .append(carts)
                .append(shoppingLists)
                .append(shippingRateInputType)
                .append(externalOAuth)
                .append(externalIdpSettings)
                .append(searchIndexing)
                .append(businessUnits)
                .append(inventory)
                .append(discounts)
                .append(productCatalogModel)
                .toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("version", version)
                .append("key", key)
                .append("name", name)
                .append("countries", countries)
                .append("currencies", currencies)
                .append("languages", languages)
                .append("createdAt", createdAt)
                .append("trialUntil", trialUntil)
                .append("messages", messages)
                .append("carts", carts)
                .append("shoppingLists", shoppingLists)
                .append("shippingRateInputType", shippingRateInputType)
                .append("externalOAuth", externalOAuth)
                .append("externalIdpSettings", externalIdpSettings)
                .append("searchIndexing", searchIndexing)
                .append("businessUnits", businessUnits)
                .append("inventory", inventory)
                .append("discounts", discounts)
                .append("productCatalogModel", productCatalogModel)
                .build();
    }

    @Override
    public Project copyDeep() {
        return Project.deepCopy(this);
    }
}
