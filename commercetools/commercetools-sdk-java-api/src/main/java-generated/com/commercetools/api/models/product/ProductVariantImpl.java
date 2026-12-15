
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
 *  <p>Represents a Product Variant embedded in a <a href="https://docs.commercetools.com/apis/ctp:api:type:Product" rel="nofollow">Product</a>.</p>
 *  <p>Only available for Projects with the <a href="https://docs.commercetools.com/apis/ctp:api:type:ProductCatalogModel" rel="nofollow">ProductCatalogModel</a> <code>Classic</code>. When the Project has the <code>Modular</code> catalog model, use the <span>Variants API</span> instead.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class ProductVariantImpl implements ProductVariant, ModelBase {

    private Long id;

    private String sku;

    private String key;

    private java.util.List<com.commercetools.api.models.common.Price> prices;

    private java.util.List<com.commercetools.api.models.product.Attribute> attributes;

    private com.commercetools.api.models.common.Price price;

    private String taxClass;

    private java.util.List<com.commercetools.api.models.common.Image> images;

    private java.util.List<com.commercetools.api.models.common.Asset> assets;

    private com.commercetools.api.models.product.ProductVariantAvailability availability;

    private Boolean isMatchingVariant;

    private com.commercetools.api.models.common.ScopedPrice scopedPrice;

    private Boolean scopedPriceDiscounted;

    private java.util.List<com.commercetools.api.models.common.Price> recurrencePrices;

    /**
     * create instance with all properties
     */
    @JsonCreator
    ProductVariantImpl(@JsonProperty("id") final Long id, @JsonProperty("sku") final String sku,
            @JsonProperty("key") final String key,
            @JsonProperty("prices") final java.util.List<com.commercetools.api.models.common.Price> prices,
            @JsonProperty("attributes") final java.util.List<com.commercetools.api.models.product.Attribute> attributes,
            @JsonProperty("price") final com.commercetools.api.models.common.Price price,
            @JsonProperty("taxClass") final String taxClass,
            @JsonProperty("images") final java.util.List<com.commercetools.api.models.common.Image> images,
            @JsonProperty("assets") final java.util.List<com.commercetools.api.models.common.Asset> assets,
            @JsonProperty("availability") final com.commercetools.api.models.product.ProductVariantAvailability availability,
            @JsonProperty("isMatchingVariant") final Boolean isMatchingVariant,
            @JsonProperty("scopedPrice") final com.commercetools.api.models.common.ScopedPrice scopedPrice,
            @JsonProperty("scopedPriceDiscounted") final Boolean scopedPriceDiscounted,
            @JsonProperty("recurrencePrices") final java.util.List<com.commercetools.api.models.common.Price> recurrencePrices) {
        this.id = id;
        this.sku = sku;
        this.key = key;
        this.prices = prices;
        this.attributes = attributes;
        this.price = price;
        this.taxClass = taxClass;
        this.images = images;
        this.assets = assets;
        this.availability = availability;
        this.isMatchingVariant = isMatchingVariant;
        this.scopedPrice = scopedPrice;
        this.scopedPriceDiscounted = scopedPriceDiscounted;
        this.recurrencePrices = recurrencePrices;
    }

    /**
     * create empty instance
     */
    public ProductVariantImpl() {
    }

    /**
     *  <p>A unique, sequential identifier of the Product Variant within the Product.</p>
     */

    public Long getId() {
        return this.id;
    }

    /**
     *  <p>User-defined SKU of the Product Variant. Unique across all ProductVariants in a Project.</p>
     */

    public String getSku() {
        return this.sku;
    }

    /**
     *  <p>User-defined identifier of the ProductVariant. Unique among ProductVariants in the same Product.</p>
     *  <p>This is different from <a href="https://docs.commercetools.com/apis/ctp:api:type:Product" rel="nofollow">Product</a> <code>key</code>.</p>
     */

    public String getKey() {
        return this.key;
    }

    /**
     *  <p>If the Product is <span>projected by Store</span>, this field only contains Embedded Prices that are valid for that Store.</p>
     *  <p>Cannot contain two Embedded Prices with the same scopes (currency, country, Customer Group, Channel, <code>validFrom</code> and <code>validUntil</code>).</p>
     */

    public java.util.List<com.commercetools.api.models.common.Price> getPrices() {
        return this.prices;
    }

    /**
     *  <p>Variant Attributes according to the respective <a href="https://docs.commercetools.com/apis/ctp:api:type:AttributeDefinition" rel="nofollow">AttributeDefinition</a>.</p>
     */

    public java.util.List<com.commercetools.api.models.product.Attribute> getAttributes() {
        return this.attributes;
    }

    /**
     *  <p>Only present when <span>price selection</span> is applied. Cannot be used in a <span>Query Predicate</span>.</p>
     */

    public com.commercetools.api.models.common.Price getPrice() {
        return this.price;
    }

    /**
     *  <p>Key of the tax class of the ProductVariant, as defined in the <code>classRates</code> of the <code>taxCategory</code> of the Product. Overrides the <code>taxClass</code> of the Product.</p>
     */

    public String getTaxClass() {
        return this.taxClass;
    }

    /**
     *  <p>Images of the Product Variant.</p>
     */

    public java.util.List<com.commercetools.api.models.common.Image> getImages() {
        return this.images;
    }

    /**
     *  <p>Media assets of the Product Variant.</p>
     */

    public java.util.List<com.commercetools.api.models.common.Asset> getAssets() {
        return this.assets;
    }

    /**
     *  <p>Set if the Product Variant is tracked by <a href="https://docs.commercetools.com/apis/ctp:api:type:InventoryEntry" rel="nofollow">Inventory</a>. Can be used as an optimization to reduce calls to the Inventory service. May not contain the latest Inventory State (it is <span>eventually consistent</span>).</p>
     */

    public com.commercetools.api.models.product.ProductVariantAvailability getAvailability() {
        return this.availability;
    }

    /**
     *  <p>Whether the Product Variant matches the search query. Only available in response to a <span>Product Projection Search</span> request.</p>
     */

    public Boolean getIsMatchingVariant() {
        return this.isMatchingVariant;
    }

    /**
     *  <p>Only available in response to a <span>Product Projection Search</span> request with <span>Product price selection</span>. Can be used to sort, <a href="https://docs.commercetools.com/apis/ctp:api:type:ProductProjectionSearchFilterScopedPrice" rel="nofollow">filter</a>, and facet.</p>
     */

    public com.commercetools.api.models.common.ScopedPrice getScopedPrice() {
        return this.scopedPrice;
    }

    /**
     *  <p>Only available in response to a <span>Product Projection Search</span> request with <span>Product price selection</span>.</p>
     */

    public Boolean getScopedPriceDiscounted() {
        return this.scopedPriceDiscounted;
    }

    /**
     *  <p>Only available when <span>Product price selection</span> is used. Cannot be used in a <span>Query Predicate</span>.</p>
     */

    public java.util.List<com.commercetools.api.models.common.Price> getRecurrencePrices() {
        return this.recurrencePrices;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public void setSku(final String sku) {
        this.sku = sku;
    }

    public void setKey(final String key) {
        this.key = key;
    }

    public void setPrices(final com.commercetools.api.models.common.Price... prices) {
        this.prices = new ArrayList<>(Arrays.asList(prices));
    }

    public void setPrices(final java.util.List<com.commercetools.api.models.common.Price> prices) {
        this.prices = prices;
    }

    public void setAttributes(final com.commercetools.api.models.product.Attribute... attributes) {
        this.attributes = new ArrayList<>(Arrays.asList(attributes));
    }

    public void setAttributes(final java.util.List<com.commercetools.api.models.product.Attribute> attributes) {
        this.attributes = attributes;
    }

    public void setPrice(final com.commercetools.api.models.common.Price price) {
        this.price = price;
    }

    public void setTaxClass(final String taxClass) {
        this.taxClass = taxClass;
    }

    public void setImages(final com.commercetools.api.models.common.Image... images) {
        this.images = new ArrayList<>(Arrays.asList(images));
    }

    public void setImages(final java.util.List<com.commercetools.api.models.common.Image> images) {
        this.images = images;
    }

    public void setAssets(final com.commercetools.api.models.common.Asset... assets) {
        this.assets = new ArrayList<>(Arrays.asList(assets));
    }

    public void setAssets(final java.util.List<com.commercetools.api.models.common.Asset> assets) {
        this.assets = assets;
    }

    public void setAvailability(final com.commercetools.api.models.product.ProductVariantAvailability availability) {
        this.availability = availability;
    }

    public void setIsMatchingVariant(final Boolean isMatchingVariant) {
        this.isMatchingVariant = isMatchingVariant;
    }

    public void setScopedPrice(final com.commercetools.api.models.common.ScopedPrice scopedPrice) {
        this.scopedPrice = scopedPrice;
    }

    public void setScopedPriceDiscounted(final Boolean scopedPriceDiscounted) {
        this.scopedPriceDiscounted = scopedPriceDiscounted;
    }

    public void setRecurrencePrices(final com.commercetools.api.models.common.Price... recurrencePrices) {
        this.recurrencePrices = new ArrayList<>(Arrays.asList(recurrencePrices));
    }

    public void setRecurrencePrices(final java.util.List<com.commercetools.api.models.common.Price> recurrencePrices) {
        this.recurrencePrices = recurrencePrices;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        ProductVariantImpl that = (ProductVariantImpl) o;

        return new EqualsBuilder().append(id, that.id)
                .append(sku, that.sku)
                .append(key, that.key)
                .append(prices, that.prices)
                .append(attributes, that.attributes)
                .append(price, that.price)
                .append(taxClass, that.taxClass)
                .append(images, that.images)
                .append(assets, that.assets)
                .append(availability, that.availability)
                .append(isMatchingVariant, that.isMatchingVariant)
                .append(scopedPrice, that.scopedPrice)
                .append(scopedPriceDiscounted, that.scopedPriceDiscounted)
                .append(recurrencePrices, that.recurrencePrices)
                .append(id, that.id)
                .append(sku, that.sku)
                .append(key, that.key)
                .append(prices, that.prices)
                .append(attributes, that.attributes)
                .append(price, that.price)
                .append(taxClass, that.taxClass)
                .append(images, that.images)
                .append(assets, that.assets)
                .append(availability, that.availability)
                .append(isMatchingVariant, that.isMatchingVariant)
                .append(scopedPrice, that.scopedPrice)
                .append(scopedPriceDiscounted, that.scopedPriceDiscounted)
                .append(recurrencePrices, that.recurrencePrices)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(id)
                .append(sku)
                .append(key)
                .append(prices)
                .append(attributes)
                .append(price)
                .append(taxClass)
                .append(images)
                .append(assets)
                .append(availability)
                .append(isMatchingVariant)
                .append(scopedPrice)
                .append(scopedPriceDiscounted)
                .append(recurrencePrices)
                .toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("id", id)
                .append("sku", sku)
                .append("key", key)
                .append("prices", prices)
                .append("attributes", attributes)
                .append("price", price)
                .append("taxClass", taxClass)
                .append("images", images)
                .append("assets", assets)
                .append("availability", availability)
                .append("isMatchingVariant", isMatchingVariant)
                .append("scopedPrice", scopedPrice)
                .append("scopedPriceDiscounted", scopedPriceDiscounted)
                .append("recurrencePrices", recurrencePrices)
                .build();
    }

    @Override
    public ProductVariant copyDeep() {
        return ProductVariant.deepCopy(this);
    }
}
