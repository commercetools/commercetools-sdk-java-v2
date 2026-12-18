
package com.commercetools.api.models.project;

import java.time.*;
import java.time.ZonedDateTime;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.commercetools.api.models.message.MessagesConfiguration;
import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 * Project
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     Project project = Project.builder()
 *             .version(0.3)
 *             .key("{key}")
 *             .name("{name}")
 *             .plusCountries(countriesBuilder -> countriesBuilder)
 *             .plusCurrencies(currenciesBuilder -> currenciesBuilder)
 *             .plusLanguages(languagesBuilder -> languagesBuilder)
 *             .createdAt(ZonedDateTime.parse("2022-01-01T12:00:00.301Z"))
 *             .messages(messagesBuilder -> messagesBuilder)
 *             .carts(cartsBuilder -> cartsBuilder)
 *             .inventory(inventoryBuilder -> inventoryBuilder)
 *             .discounts(discountsBuilder -> discountsBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = ProjectImpl.class)
public interface Project extends com.commercetools.api.models.WithKey {

    /**
     *  <p>Current version of the Project.</p>
     * @return version
     */
    @NotNull
    @JsonProperty("version")
    public Long getVersion();

    /**
     *  <p>User-defined unique identifier of the Project.</p>
     * @return key
     */
    @NotNull
    @JsonProperty("key")
    public String getKey();

    /**
     *  <p>Name of the Project.</p>
     * @return name
     */
    @NotNull
    @JsonProperty("name")
    public String getName();

    /**
     *  <p>Country code of the geographic location.</p>
     * @return countries
     */
    @NotNull
    @JsonProperty("countries")
    public List<String> getCountries();

    /**
     *  <p>Currency code of the country. A Project must have at least one currency.</p>
     * @return currencies
     */
    @NotNull
    @JsonProperty("currencies")
    public List<String> getCurrencies();

    /**
     *  <p>Language of the country. A Project must have at least one language.</p>
     * @return languages
     */
    @NotNull
    @JsonProperty("languages")
    public List<String> getLanguages();

    /**
     *  <p>Date and time (UTC) the Project was initially created.</p>
     * @return createdAt
     */
    @NotNull
    @JsonProperty("createdAt")
    public ZonedDateTime getCreatedAt();

    /**
     *  <p>Date in YYYY-MM format specifying when the trial period for the Project ends. Only present on Projects in trial period.</p>
     * @return trialUntil
     */

    @JsonProperty("trialUntil")
    public String getTrialUntil();

    /**
     *  <p>Holds the configuration for the <span>Messages Query</span> feature.</p>
     * @return messages
     */
    @NotNull
    @Valid
    @JsonProperty("messages")
    public MessagesConfiguration getMessages();

    /**
     *  <p>Holds the configuration for the <span>Carts</span> feature.</p>
     * @return carts
     */
    @NotNull
    @Valid
    @JsonProperty("carts")
    public CartsConfiguration getCarts();

    /**
     *  <p>Holds the configuration for the <span>Shopping Lists</span> feature.</p>
     * @return shoppingLists
     */
    @Valid
    @JsonProperty("shoppingLists")
    public ShoppingListsConfiguration getShoppingLists();

    /**
     *  <p>Holds the configuration for the <a href="https://docs.commercetools.com/apis/ctp:api:type:ShippingRatePriceTier" rel="nofollow">tiered shipping rates</a> feature.</p>
     * @return shippingRateInputType
     */
    @Valid
    @JsonProperty("shippingRateInputType")
    public ShippingRateInputType getShippingRateInputType();

    /**
     *  <p>Represents a RFC 7662 compliant <span>OAuth 2.0 Token Introspection</span> endpoint.</p>
     * @return externalOAuth
     */
    @Valid
    @JsonProperty("externalOAuth")
    public ExternalOAuth getExternalOAuth();

    /**
     *  <p>Settings of an external OpenID Connect identity provider.</p>
     * @return externalIdpSettings
     */
    @Valid
    @JsonProperty("externalIdpSettings")
    public ExternalIdpSettings getExternalIdpSettings();

    /**
     *  <p>Controls indexing of resources to be provided on high performance read-only search endpoints.</p>
     * @return searchIndexing
     */
    @Valid
    @JsonProperty("searchIndexing")
    public SearchIndexingConfiguration getSearchIndexing();

    /**
     *  <p>Holds configuration specific to <a href="https://docs.commercetools.com/apis/ctp:api:type:BusinessUnit" rel="nofollow">Business Units</a>.</p>
     * @return businessUnits
     */
    @Valid
    @JsonProperty("businessUnits")
    public BusinessUnitConfiguration getBusinessUnits();

    /**
     *  <p>Holds configuration specific to inventory.</p>
     * @return inventory
     */
    @NotNull
    @Valid
    @JsonProperty("inventory")
    public InventoryConfiguration getInventory();

    /**
     *  <p>Holds configuration specific to discounts, including how Product and Cart Discounts are combined in every Cart of the Project.</p>
     * @return discounts
     */
    @NotNull
    @Valid
    @JsonProperty("discounts")
    public DiscountsConfiguration getDiscounts();

    /**
     *  <p>Determines how Product Variants are managed in the Project.</p>
     *  <p>The <code>x-catalog-model</code> request header can override the effective Catalog model for a single request to resources that resolve Variant data, such as Carts, Orders, and Shopping Lists, independent of the Project's configured Catalog model. Use it during <span>migration</span> to test Modular Catalog behavior on selected requests before changing the Project's configured Catalog model. It is intended as a migration aid, not as a permanent substitute for the Project configuration. It has no effect on Product update actions.</p>
     * @return productCatalogModel
     */

    @JsonProperty("productCatalogModel")
    public ProductCatalogModel getProductCatalogModel();

    /**
     *  <p>Current version of the Project.</p>
     * @param version value to be set
     */

    public void setVersion(final Long version);

    /**
     *  <p>User-defined unique identifier of the Project.</p>
     * @param key value to be set
     */

    public void setKey(final String key);

    /**
     *  <p>Name of the Project.</p>
     * @param name value to be set
     */

    public void setName(final String name);

    /**
     *  <p>Country code of the geographic location.</p>
     * @param countries values to be set
     */

    @JsonIgnore
    public void setCountries(final String... countries);

    /**
     *  <p>Country code of the geographic location.</p>
     * @param countries values to be set
     */

    public void setCountries(final List<String> countries);

    /**
     *  <p>Currency code of the country. A Project must have at least one currency.</p>
     * @param currencies values to be set
     */

    @JsonIgnore
    public void setCurrencies(final String... currencies);

    /**
     *  <p>Currency code of the country. A Project must have at least one currency.</p>
     * @param currencies values to be set
     */

    public void setCurrencies(final List<String> currencies);

    /**
     *  <p>Language of the country. A Project must have at least one language.</p>
     * @param languages values to be set
     */

    @JsonIgnore
    public void setLanguages(final String... languages);

    /**
     *  <p>Language of the country. A Project must have at least one language.</p>
     * @param languages values to be set
     */

    public void setLanguages(final List<String> languages);

    /**
     *  <p>Date and time (UTC) the Project was initially created.</p>
     * @param createdAt value to be set
     */

    public void setCreatedAt(final ZonedDateTime createdAt);

    /**
     *  <p>Date in YYYY-MM format specifying when the trial period for the Project ends. Only present on Projects in trial period.</p>
     * @param trialUntil value to be set
     */

    public void setTrialUntil(final String trialUntil);

    /**
     *  <p>Holds the configuration for the <span>Messages Query</span> feature.</p>
     * @param messages value to be set
     */

    public void setMessages(final MessagesConfiguration messages);

    /**
     *  <p>Holds the configuration for the <span>Carts</span> feature.</p>
     * @param carts value to be set
     */

    public void setCarts(final CartsConfiguration carts);

    /**
     *  <p>Holds the configuration for the <span>Shopping Lists</span> feature.</p>
     * @param shoppingLists value to be set
     */

    public void setShoppingLists(final ShoppingListsConfiguration shoppingLists);

    /**
     *  <p>Holds the configuration for the <a href="https://docs.commercetools.com/apis/ctp:api:type:ShippingRatePriceTier" rel="nofollow">tiered shipping rates</a> feature.</p>
     * @param shippingRateInputType value to be set
     */

    public void setShippingRateInputType(final ShippingRateInputType shippingRateInputType);

    /**
     *  <p>Represents a RFC 7662 compliant <span>OAuth 2.0 Token Introspection</span> endpoint.</p>
     * @param externalOAuth value to be set
     */

    public void setExternalOAuth(final ExternalOAuth externalOAuth);

    /**
     *  <p>Settings of an external OpenID Connect identity provider.</p>
     * @param externalIdpSettings value to be set
     */

    public void setExternalIdpSettings(final ExternalIdpSettings externalIdpSettings);

    /**
     *  <p>Controls indexing of resources to be provided on high performance read-only search endpoints.</p>
     * @param searchIndexing value to be set
     */

    public void setSearchIndexing(final SearchIndexingConfiguration searchIndexing);

    /**
     *  <p>Holds configuration specific to <a href="https://docs.commercetools.com/apis/ctp:api:type:BusinessUnit" rel="nofollow">Business Units</a>.</p>
     * @param businessUnits value to be set
     */

    public void setBusinessUnits(final BusinessUnitConfiguration businessUnits);

    /**
     *  <p>Holds configuration specific to inventory.</p>
     * @param inventory value to be set
     */

    public void setInventory(final InventoryConfiguration inventory);

    /**
     *  <p>Holds configuration specific to discounts, including how Product and Cart Discounts are combined in every Cart of the Project.</p>
     * @param discounts value to be set
     */

    public void setDiscounts(final DiscountsConfiguration discounts);

    /**
     *  <p>Determines how Product Variants are managed in the Project.</p>
     *  <p>The <code>x-catalog-model</code> request header can override the effective Catalog model for a single request to resources that resolve Variant data, such as Carts, Orders, and Shopping Lists, independent of the Project's configured Catalog model. Use it during <span>migration</span> to test Modular Catalog behavior on selected requests before changing the Project's configured Catalog model. It is intended as a migration aid, not as a permanent substitute for the Project configuration. It has no effect on Product update actions.</p>
     * @param productCatalogModel value to be set
     */

    public void setProductCatalogModel(final ProductCatalogModel productCatalogModel);

    /**
     * factory method
     * @return instance of Project
     */
    public static Project of() {
        return new ProjectImpl();
    }

    /**
     * factory method to create a shallow copy Project
     * @param template instance to be copied
     * @return copy instance
     */
    public static Project of(final Project template) {
        ProjectImpl instance = new ProjectImpl();
        instance.setVersion(template.getVersion());
        instance.setKey(template.getKey());
        instance.setName(template.getName());
        instance.setCountries(template.getCountries());
        instance.setCurrencies(template.getCurrencies());
        instance.setLanguages(template.getLanguages());
        instance.setCreatedAt(template.getCreatedAt());
        instance.setTrialUntil(template.getTrialUntil());
        instance.setMessages(template.getMessages());
        instance.setCarts(template.getCarts());
        instance.setShoppingLists(template.getShoppingLists());
        instance.setShippingRateInputType(template.getShippingRateInputType());
        instance.setExternalOAuth(template.getExternalOAuth());
        instance.setExternalIdpSettings(template.getExternalIdpSettings());
        instance.setSearchIndexing(template.getSearchIndexing());
        instance.setBusinessUnits(template.getBusinessUnits());
        instance.setInventory(template.getInventory());
        instance.setDiscounts(template.getDiscounts());
        instance.setProductCatalogModel(template.getProductCatalogModel());
        return instance;
    }

    public Project copyDeep();

    /**
     * factory method to create a deep copy of Project
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static Project deepCopy(@Nullable final Project template) {
        if (template == null) {
            return null;
        }
        ProjectImpl instance = new ProjectImpl();
        instance.setVersion(template.getVersion());
        instance.setKey(template.getKey());
        instance.setName(template.getName());
        instance.setCountries(Optional.ofNullable(template.getCountries()).map(ArrayList::new).orElse(null));
        instance.setCurrencies(Optional.ofNullable(template.getCurrencies()).map(ArrayList::new).orElse(null));
        instance.setLanguages(Optional.ofNullable(template.getLanguages()).map(ArrayList::new).orElse(null));
        instance.setCreatedAt(template.getCreatedAt());
        instance.setTrialUntil(template.getTrialUntil());
        instance.setMessages(
            com.commercetools.api.models.message.MessagesConfiguration.deepCopy(template.getMessages()));
        instance.setCarts(com.commercetools.api.models.project.CartsConfiguration.deepCopy(template.getCarts()));
        instance.setShoppingLists(
            com.commercetools.api.models.project.ShoppingListsConfiguration.deepCopy(template.getShoppingLists()));
        instance.setShippingRateInputType(
            com.commercetools.api.models.project.ShippingRateInputType.deepCopy(template.getShippingRateInputType()));
        instance.setExternalOAuth(
            com.commercetools.api.models.project.ExternalOAuth.deepCopy(template.getExternalOAuth()));
        instance.setExternalIdpSettings(
            com.commercetools.api.models.project.ExternalIdpSettings.deepCopy(template.getExternalIdpSettings()));
        instance.setSearchIndexing(
            com.commercetools.api.models.project.SearchIndexingConfiguration.deepCopy(template.getSearchIndexing()));
        instance.setBusinessUnits(
            com.commercetools.api.models.project.BusinessUnitConfiguration.deepCopy(template.getBusinessUnits()));
        instance.setInventory(
            com.commercetools.api.models.project.InventoryConfiguration.deepCopy(template.getInventory()));
        instance.setDiscounts(
            com.commercetools.api.models.project.DiscountsConfiguration.deepCopy(template.getDiscounts()));
        instance.setProductCatalogModel(template.getProductCatalogModel());
        return instance;
    }

    /**
     * builder factory method for Project
     * @return builder
     */
    public static ProjectBuilder builder() {
        return ProjectBuilder.of();
    }

    /**
     * create builder for Project instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ProjectBuilder builder(final Project template) {
        return ProjectBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withProject(Function<Project, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<Project> typeReference() {
        return new tools.jackson.core.type.TypeReference<Project>() {
            @Override
            public String toString() {
                return "TypeReference<Project>";
            }
        };
    }
}
