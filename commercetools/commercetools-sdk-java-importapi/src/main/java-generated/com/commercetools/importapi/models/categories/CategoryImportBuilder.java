
package com.commercetools.importapi.models.categories;

import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * CategoryImportBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     CategoryImport categoryImport = CategoryImport.builder()
 *             .key("{key}")
 *             .name(nameBuilder -> nameBuilder)
 *             .slug(slugBuilder -> slugBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class CategoryImportBuilder implements Builder<CategoryImport> {

    private String key;

    private com.commercetools.importapi.models.common.LocalizedString name;

    private com.commercetools.importapi.models.common.LocalizedString slug;

    @Nullable
    private com.commercetools.importapi.models.common.LocalizedString description;

    @Nullable
    private com.commercetools.importapi.models.common.CategoryKeyReference parent;

    @Nullable
    private String orderHint;

    @Nullable
    private String externalId;

    @Nullable
    private com.commercetools.importapi.models.common.LocalizedString metaTitle;

    @Nullable
    private com.commercetools.importapi.models.common.LocalizedString metaDescription;

    @Nullable
    private com.commercetools.importapi.models.common.LocalizedString metaKeywords;

    @Nullable
    private java.util.List<com.commercetools.importapi.models.common.Asset> assets;

    @Nullable
    private java.util.List<com.commercetools.importapi.models.common.StoreKeyReference> stores;

    @Nullable
    private com.commercetools.importapi.models.customfields.Custom custom;

    /**
     *  <p>User-defined unique identifier. If a <a href="https://docs.commercetools.com/apis/ctp:api:type:Category" rel="nofollow">Category</a> with this <code>key</code> exists, it is updated with the imported data.</p>
     * @param key value to be set
     * @return Builder
     */

    public CategoryImportBuilder key(final String key) {
        this.key = key;
        return this;
    }

    /**
     *  <p>Maps to <code>Category.name</code>.</p>
     * @param builder function to build the name value
     * @return Builder
     */

    public CategoryImportBuilder name(
            Function<com.commercetools.importapi.models.common.LocalizedStringBuilder, com.commercetools.importapi.models.common.LocalizedStringBuilder> builder) {
        this.name = builder.apply(com.commercetools.importapi.models.common.LocalizedStringBuilder.of()).build();
        return this;
    }

    /**
     *  <p>Maps to <code>Category.name</code>.</p>
     * @param builder function to build the name value
     * @return Builder
     */

    public CategoryImportBuilder withName(
            Function<com.commercetools.importapi.models.common.LocalizedStringBuilder, com.commercetools.importapi.models.common.LocalizedString> builder) {
        this.name = builder.apply(com.commercetools.importapi.models.common.LocalizedStringBuilder.of());
        return this;
    }

    /**
     *  <p>Maps to <code>Category.name</code>.</p>
     * @param name value to be set
     * @return Builder
     */

    public CategoryImportBuilder name(final com.commercetools.importapi.models.common.LocalizedString name) {
        this.name = name;
        return this;
    }

    /**
     *  <p>Maps to <code>Category.slug</code>. Must match the pattern <code>^[A-Za-z0-9_-]{2,256}+$</code>.</p>
     * @param builder function to build the slug value
     * @return Builder
     */

    public CategoryImportBuilder slug(
            Function<com.commercetools.importapi.models.common.LocalizedStringBuilder, com.commercetools.importapi.models.common.LocalizedStringBuilder> builder) {
        this.slug = builder.apply(com.commercetools.importapi.models.common.LocalizedStringBuilder.of()).build();
        return this;
    }

    /**
     *  <p>Maps to <code>Category.slug</code>. Must match the pattern <code>^[A-Za-z0-9_-]{2,256}+$</code>.</p>
     * @param builder function to build the slug value
     * @return Builder
     */

    public CategoryImportBuilder withSlug(
            Function<com.commercetools.importapi.models.common.LocalizedStringBuilder, com.commercetools.importapi.models.common.LocalizedString> builder) {
        this.slug = builder.apply(com.commercetools.importapi.models.common.LocalizedStringBuilder.of());
        return this;
    }

    /**
     *  <p>Maps to <code>Category.slug</code>. Must match the pattern <code>^[A-Za-z0-9_-]{2,256}+$</code>.</p>
     * @param slug value to be set
     * @return Builder
     */

    public CategoryImportBuilder slug(final com.commercetools.importapi.models.common.LocalizedString slug) {
        this.slug = slug;
        return this;
    }

    /**
     *  <p>Maps to <code>Category.description</code>.</p>
     * @param builder function to build the description value
     * @return Builder
     */

    public CategoryImportBuilder description(
            Function<com.commercetools.importapi.models.common.LocalizedStringBuilder, com.commercetools.importapi.models.common.LocalizedStringBuilder> builder) {
        this.description = builder.apply(com.commercetools.importapi.models.common.LocalizedStringBuilder.of()).build();
        return this;
    }

    /**
     *  <p>Maps to <code>Category.description</code>.</p>
     * @param builder function to build the description value
     * @return Builder
     */

    public CategoryImportBuilder withDescription(
            Function<com.commercetools.importapi.models.common.LocalizedStringBuilder, com.commercetools.importapi.models.common.LocalizedString> builder) {
        this.description = builder.apply(com.commercetools.importapi.models.common.LocalizedStringBuilder.of());
        return this;
    }

    /**
     *  <p>Maps to <code>Category.description</code>.</p>
     * @param description value to be set
     * @return Builder
     */

    public CategoryImportBuilder description(
            @Nullable final com.commercetools.importapi.models.common.LocalizedString description) {
        this.description = description;
        return this;
    }

    /**
     *  <p>Maps to <code>Category.parent</code>. If the referenced <a href="https://docs.commercetools.com/apis/ctp:api:type:Category" rel="nofollow">Category</a> does not exist, the <code>state</code> of the <a href="https://docs.commercetools.com/apis/ctp:import:type:ImportOperation" rel="nofollow">ImportOperation</a> will be set to <code>unresolved</code> until the referenced Category is created.</p>
     * @param builder function to build the parent value
     * @return Builder
     */

    public CategoryImportBuilder parent(
            Function<com.commercetools.importapi.models.common.CategoryKeyReferenceBuilder, com.commercetools.importapi.models.common.CategoryKeyReferenceBuilder> builder) {
        this.parent = builder.apply(com.commercetools.importapi.models.common.CategoryKeyReferenceBuilder.of()).build();
        return this;
    }

    /**
     *  <p>Maps to <code>Category.parent</code>. If the referenced <a href="https://docs.commercetools.com/apis/ctp:api:type:Category" rel="nofollow">Category</a> does not exist, the <code>state</code> of the <a href="https://docs.commercetools.com/apis/ctp:import:type:ImportOperation" rel="nofollow">ImportOperation</a> will be set to <code>unresolved</code> until the referenced Category is created.</p>
     * @param builder function to build the parent value
     * @return Builder
     */

    public CategoryImportBuilder withParent(
            Function<com.commercetools.importapi.models.common.CategoryKeyReferenceBuilder, com.commercetools.importapi.models.common.CategoryKeyReference> builder) {
        this.parent = builder.apply(com.commercetools.importapi.models.common.CategoryKeyReferenceBuilder.of());
        return this;
    }

    /**
     *  <p>Maps to <code>Category.parent</code>. If the referenced <a href="https://docs.commercetools.com/apis/ctp:api:type:Category" rel="nofollow">Category</a> does not exist, the <code>state</code> of the <a href="https://docs.commercetools.com/apis/ctp:import:type:ImportOperation" rel="nofollow">ImportOperation</a> will be set to <code>unresolved</code> until the referenced Category is created.</p>
     * @param parent value to be set
     * @return Builder
     */

    public CategoryImportBuilder parent(
            @Nullable final com.commercetools.importapi.models.common.CategoryKeyReference parent) {
        this.parent = parent;
        return this;
    }

    /**
     *  <p>Maps to <code>Category.orderHint</code>.</p>
     * @param orderHint value to be set
     * @return Builder
     */

    public CategoryImportBuilder orderHint(@Nullable final String orderHint) {
        this.orderHint = orderHint;
        return this;
    }

    /**
     *  <p>Maps to <code>Category.externalId</code>.</p>
     * @param externalId value to be set
     * @return Builder
     */

    public CategoryImportBuilder externalId(@Nullable final String externalId) {
        this.externalId = externalId;
        return this;
    }

    /**
     *  <p>Maps to <code>Category.metaTitle</code>.</p>
     * @param builder function to build the metaTitle value
     * @return Builder
     */

    public CategoryImportBuilder metaTitle(
            Function<com.commercetools.importapi.models.common.LocalizedStringBuilder, com.commercetools.importapi.models.common.LocalizedStringBuilder> builder) {
        this.metaTitle = builder.apply(com.commercetools.importapi.models.common.LocalizedStringBuilder.of()).build();
        return this;
    }

    /**
     *  <p>Maps to <code>Category.metaTitle</code>.</p>
     * @param builder function to build the metaTitle value
     * @return Builder
     */

    public CategoryImportBuilder withMetaTitle(
            Function<com.commercetools.importapi.models.common.LocalizedStringBuilder, com.commercetools.importapi.models.common.LocalizedString> builder) {
        this.metaTitle = builder.apply(com.commercetools.importapi.models.common.LocalizedStringBuilder.of());
        return this;
    }

    /**
     *  <p>Maps to <code>Category.metaTitle</code>.</p>
     * @param metaTitle value to be set
     * @return Builder
     */

    public CategoryImportBuilder metaTitle(
            @Nullable final com.commercetools.importapi.models.common.LocalizedString metaTitle) {
        this.metaTitle = metaTitle;
        return this;
    }

    /**
     *  <p>Maps to <code>Category.metaDescription</code>.</p>
     * @param builder function to build the metaDescription value
     * @return Builder
     */

    public CategoryImportBuilder metaDescription(
            Function<com.commercetools.importapi.models.common.LocalizedStringBuilder, com.commercetools.importapi.models.common.LocalizedStringBuilder> builder) {
        this.metaDescription = builder.apply(com.commercetools.importapi.models.common.LocalizedStringBuilder.of())
                .build();
        return this;
    }

    /**
     *  <p>Maps to <code>Category.metaDescription</code>.</p>
     * @param builder function to build the metaDescription value
     * @return Builder
     */

    public CategoryImportBuilder withMetaDescription(
            Function<com.commercetools.importapi.models.common.LocalizedStringBuilder, com.commercetools.importapi.models.common.LocalizedString> builder) {
        this.metaDescription = builder.apply(com.commercetools.importapi.models.common.LocalizedStringBuilder.of());
        return this;
    }

    /**
     *  <p>Maps to <code>Category.metaDescription</code>.</p>
     * @param metaDescription value to be set
     * @return Builder
     */

    public CategoryImportBuilder metaDescription(
            @Nullable final com.commercetools.importapi.models.common.LocalizedString metaDescription) {
        this.metaDescription = metaDescription;
        return this;
    }

    /**
     *  <p>Maps to <code>Category.metaKeywords</code>.</p>
     * @param builder function to build the metaKeywords value
     * @return Builder
     */

    public CategoryImportBuilder metaKeywords(
            Function<com.commercetools.importapi.models.common.LocalizedStringBuilder, com.commercetools.importapi.models.common.LocalizedStringBuilder> builder) {
        this.metaKeywords = builder.apply(com.commercetools.importapi.models.common.LocalizedStringBuilder.of())
                .build();
        return this;
    }

    /**
     *  <p>Maps to <code>Category.metaKeywords</code>.</p>
     * @param builder function to build the metaKeywords value
     * @return Builder
     */

    public CategoryImportBuilder withMetaKeywords(
            Function<com.commercetools.importapi.models.common.LocalizedStringBuilder, com.commercetools.importapi.models.common.LocalizedString> builder) {
        this.metaKeywords = builder.apply(com.commercetools.importapi.models.common.LocalizedStringBuilder.of());
        return this;
    }

    /**
     *  <p>Maps to <code>Category.metaKeywords</code>.</p>
     * @param metaKeywords value to be set
     * @return Builder
     */

    public CategoryImportBuilder metaKeywords(
            @Nullable final com.commercetools.importapi.models.common.LocalizedString metaKeywords) {
        this.metaKeywords = metaKeywords;
        return this;
    }

    /**
     *  <p>Maps to <code>Category.assets</code>.</p>
     *  <p>When updating an existing Category, Assets omitted from this array are removed.</p>
     * @param assets value to be set
     * @return Builder
     */

    public CategoryImportBuilder assets(@Nullable final com.commercetools.importapi.models.common.Asset... assets) {
        this.assets = new ArrayList<>(Arrays.asList(assets));
        return this;
    }

    /**
     *  <p>Maps to <code>Category.assets</code>.</p>
     *  <p>When updating an existing Category, Assets omitted from this array are removed.</p>
     * @param assets value to be set
     * @return Builder
     */

    public CategoryImportBuilder assets(
            @Nullable final java.util.List<com.commercetools.importapi.models.common.Asset> assets) {
        this.assets = assets;
        return this;
    }

    /**
     *  <p>Maps to <code>Category.assets</code>.</p>
     *  <p>When updating an existing Category, Assets omitted from this array are removed.</p>
     * @param assets value to be set
     * @return Builder
     */

    public CategoryImportBuilder plusAssets(@Nullable final com.commercetools.importapi.models.common.Asset... assets) {
        if (this.assets == null) {
            this.assets = new ArrayList<>();
        }
        this.assets.addAll(Arrays.asList(assets));
        return this;
    }

    /**
     *  <p>Maps to <code>Category.assets</code>.</p>
     *  <p>When updating an existing Category, Assets omitted from this array are removed.</p>
     * @param builder function to build the assets value
     * @return Builder
     */

    public CategoryImportBuilder plusAssets(
            Function<com.commercetools.importapi.models.common.AssetBuilder, com.commercetools.importapi.models.common.AssetBuilder> builder) {
        if (this.assets == null) {
            this.assets = new ArrayList<>();
        }
        this.assets.add(builder.apply(com.commercetools.importapi.models.common.AssetBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Maps to <code>Category.assets</code>.</p>
     *  <p>When updating an existing Category, Assets omitted from this array are removed.</p>
     * @param builder function to build the assets value
     * @return Builder
     */

    public CategoryImportBuilder withAssets(
            Function<com.commercetools.importapi.models.common.AssetBuilder, com.commercetools.importapi.models.common.AssetBuilder> builder) {
        this.assets = new ArrayList<>();
        this.assets.add(builder.apply(com.commercetools.importapi.models.common.AssetBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Maps to <code>Category.assets</code>.</p>
     *  <p>When updating an existing Category, Assets omitted from this array are removed.</p>
     * @param builder function to build the assets value
     * @return Builder
     */

    public CategoryImportBuilder addAssets(
            Function<com.commercetools.importapi.models.common.AssetBuilder, com.commercetools.importapi.models.common.Asset> builder) {
        return plusAssets(builder.apply(com.commercetools.importapi.models.common.AssetBuilder.of()));
    }

    /**
     *  <p>Maps to <code>Category.assets</code>.</p>
     *  <p>When updating an existing Category, Assets omitted from this array are removed.</p>
     * @param builder function to build the assets value
     * @return Builder
     */

    public CategoryImportBuilder setAssets(
            Function<com.commercetools.importapi.models.common.AssetBuilder, com.commercetools.importapi.models.common.Asset> builder) {
        return assets(builder.apply(com.commercetools.importapi.models.common.AssetBuilder.of()));
    }

    /**
     *  <p>Maps to <code>Category.stores</code>.</p>
     *  <p>References to the <a href="https://docs.commercetools.com/apis/ctp:api:type:Store" rel="nofollow">Stores</a> to which the Category is assigned. If referenced <a href="https://docs.commercetools.com/apis/ctp:api:type:Store" rel="nofollow">Stores</a> do not exist, the <code>state</code> of the <a href="https://docs.commercetools.com/apis/ctp:import:type:ImportOperation" rel="nofollow">ImportOperation</a> will be set to <code>unresolved</code> until the referenced Stores are created. If omitted, the Stores of an existing Category are left unchanged. An empty array removes all Store assignments.</p>
     * @param stores value to be set
     * @return Builder
     */

    public CategoryImportBuilder stores(
            @Nullable final com.commercetools.importapi.models.common.StoreKeyReference... stores) {
        this.stores = new ArrayList<>(Arrays.asList(stores));
        return this;
    }

    /**
     *  <p>Maps to <code>Category.stores</code>.</p>
     *  <p>References to the <a href="https://docs.commercetools.com/apis/ctp:api:type:Store" rel="nofollow">Stores</a> to which the Category is assigned. If referenced <a href="https://docs.commercetools.com/apis/ctp:api:type:Store" rel="nofollow">Stores</a> do not exist, the <code>state</code> of the <a href="https://docs.commercetools.com/apis/ctp:import:type:ImportOperation" rel="nofollow">ImportOperation</a> will be set to <code>unresolved</code> until the referenced Stores are created. If omitted, the Stores of an existing Category are left unchanged. An empty array removes all Store assignments.</p>
     * @param stores value to be set
     * @return Builder
     */

    public CategoryImportBuilder stores(
            @Nullable final java.util.List<com.commercetools.importapi.models.common.StoreKeyReference> stores) {
        this.stores = stores;
        return this;
    }

    /**
     *  <p>Maps to <code>Category.stores</code>.</p>
     *  <p>References to the <a href="https://docs.commercetools.com/apis/ctp:api:type:Store" rel="nofollow">Stores</a> to which the Category is assigned. If referenced <a href="https://docs.commercetools.com/apis/ctp:api:type:Store" rel="nofollow">Stores</a> do not exist, the <code>state</code> of the <a href="https://docs.commercetools.com/apis/ctp:import:type:ImportOperation" rel="nofollow">ImportOperation</a> will be set to <code>unresolved</code> until the referenced Stores are created. If omitted, the Stores of an existing Category are left unchanged. An empty array removes all Store assignments.</p>
     * @param stores value to be set
     * @return Builder
     */

    public CategoryImportBuilder plusStores(
            @Nullable final com.commercetools.importapi.models.common.StoreKeyReference... stores) {
        if (this.stores == null) {
            this.stores = new ArrayList<>();
        }
        this.stores.addAll(Arrays.asList(stores));
        return this;
    }

    /**
     *  <p>Maps to <code>Category.stores</code>.</p>
     *  <p>References to the <a href="https://docs.commercetools.com/apis/ctp:api:type:Store" rel="nofollow">Stores</a> to which the Category is assigned. If referenced <a href="https://docs.commercetools.com/apis/ctp:api:type:Store" rel="nofollow">Stores</a> do not exist, the <code>state</code> of the <a href="https://docs.commercetools.com/apis/ctp:import:type:ImportOperation" rel="nofollow">ImportOperation</a> will be set to <code>unresolved</code> until the referenced Stores are created. If omitted, the Stores of an existing Category are left unchanged. An empty array removes all Store assignments.</p>
     * @param builder function to build the stores value
     * @return Builder
     */

    public CategoryImportBuilder plusStores(
            Function<com.commercetools.importapi.models.common.StoreKeyReferenceBuilder, com.commercetools.importapi.models.common.StoreKeyReferenceBuilder> builder) {
        if (this.stores == null) {
            this.stores = new ArrayList<>();
        }
        this.stores.add(builder.apply(com.commercetools.importapi.models.common.StoreKeyReferenceBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Maps to <code>Category.stores</code>.</p>
     *  <p>References to the <a href="https://docs.commercetools.com/apis/ctp:api:type:Store" rel="nofollow">Stores</a> to which the Category is assigned. If referenced <a href="https://docs.commercetools.com/apis/ctp:api:type:Store" rel="nofollow">Stores</a> do not exist, the <code>state</code> of the <a href="https://docs.commercetools.com/apis/ctp:import:type:ImportOperation" rel="nofollow">ImportOperation</a> will be set to <code>unresolved</code> until the referenced Stores are created. If omitted, the Stores of an existing Category are left unchanged. An empty array removes all Store assignments.</p>
     * @param builder function to build the stores value
     * @return Builder
     */

    public CategoryImportBuilder withStores(
            Function<com.commercetools.importapi.models.common.StoreKeyReferenceBuilder, com.commercetools.importapi.models.common.StoreKeyReferenceBuilder> builder) {
        this.stores = new ArrayList<>();
        this.stores.add(builder.apply(com.commercetools.importapi.models.common.StoreKeyReferenceBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Maps to <code>Category.stores</code>.</p>
     *  <p>References to the <a href="https://docs.commercetools.com/apis/ctp:api:type:Store" rel="nofollow">Stores</a> to which the Category is assigned. If referenced <a href="https://docs.commercetools.com/apis/ctp:api:type:Store" rel="nofollow">Stores</a> do not exist, the <code>state</code> of the <a href="https://docs.commercetools.com/apis/ctp:import:type:ImportOperation" rel="nofollow">ImportOperation</a> will be set to <code>unresolved</code> until the referenced Stores are created. If omitted, the Stores of an existing Category are left unchanged. An empty array removes all Store assignments.</p>
     * @param builder function to build the stores value
     * @return Builder
     */

    public CategoryImportBuilder addStores(
            Function<com.commercetools.importapi.models.common.StoreKeyReferenceBuilder, com.commercetools.importapi.models.common.StoreKeyReference> builder) {
        return plusStores(builder.apply(com.commercetools.importapi.models.common.StoreKeyReferenceBuilder.of()));
    }

    /**
     *  <p>Maps to <code>Category.stores</code>.</p>
     *  <p>References to the <a href="https://docs.commercetools.com/apis/ctp:api:type:Store" rel="nofollow">Stores</a> to which the Category is assigned. If referenced <a href="https://docs.commercetools.com/apis/ctp:api:type:Store" rel="nofollow">Stores</a> do not exist, the <code>state</code> of the <a href="https://docs.commercetools.com/apis/ctp:import:type:ImportOperation" rel="nofollow">ImportOperation</a> will be set to <code>unresolved</code> until the referenced Stores are created. If omitted, the Stores of an existing Category are left unchanged. An empty array removes all Store assignments.</p>
     * @param builder function to build the stores value
     * @return Builder
     */

    public CategoryImportBuilder setStores(
            Function<com.commercetools.importapi.models.common.StoreKeyReferenceBuilder, com.commercetools.importapi.models.common.StoreKeyReference> builder) {
        return stores(builder.apply(com.commercetools.importapi.models.common.StoreKeyReferenceBuilder.of()));
    }

    /**
     *  <p>Maps to <code>Category.custom</code>.</p>
     *  <p>When updating an existing Category, omitting this field removes the Custom Fields.</p>
     * @param builder function to build the custom value
     * @return Builder
     */

    public CategoryImportBuilder custom(
            Function<com.commercetools.importapi.models.customfields.CustomBuilder, com.commercetools.importapi.models.customfields.CustomBuilder> builder) {
        this.custom = builder.apply(com.commercetools.importapi.models.customfields.CustomBuilder.of()).build();
        return this;
    }

    /**
     *  <p>Maps to <code>Category.custom</code>.</p>
     *  <p>When updating an existing Category, omitting this field removes the Custom Fields.</p>
     * @param builder function to build the custom value
     * @return Builder
     */

    public CategoryImportBuilder withCustom(
            Function<com.commercetools.importapi.models.customfields.CustomBuilder, com.commercetools.importapi.models.customfields.Custom> builder) {
        this.custom = builder.apply(com.commercetools.importapi.models.customfields.CustomBuilder.of());
        return this;
    }

    /**
     *  <p>Maps to <code>Category.custom</code>.</p>
     *  <p>When updating an existing Category, omitting this field removes the Custom Fields.</p>
     * @param custom value to be set
     * @return Builder
     */

    public CategoryImportBuilder custom(@Nullable final com.commercetools.importapi.models.customfields.Custom custom) {
        this.custom = custom;
        return this;
    }

    /**
     *  <p>User-defined unique identifier. If a <a href="https://docs.commercetools.com/apis/ctp:api:type:Category" rel="nofollow">Category</a> with this <code>key</code> exists, it is updated with the imported data.</p>
     * @return key
     */

    public String getKey() {
        return this.key;
    }

    /**
     *  <p>Maps to <code>Category.name</code>.</p>
     * @return name
     */

    public com.commercetools.importapi.models.common.LocalizedString getName() {
        return this.name;
    }

    /**
     *  <p>Maps to <code>Category.slug</code>. Must match the pattern <code>^[A-Za-z0-9_-]{2,256}+$</code>.</p>
     * @return slug
     */

    public com.commercetools.importapi.models.common.LocalizedString getSlug() {
        return this.slug;
    }

    /**
     *  <p>Maps to <code>Category.description</code>.</p>
     * @return description
     */

    @Nullable
    public com.commercetools.importapi.models.common.LocalizedString getDescription() {
        return this.description;
    }

    /**
     *  <p>Maps to <code>Category.parent</code>. If the referenced <a href="https://docs.commercetools.com/apis/ctp:api:type:Category" rel="nofollow">Category</a> does not exist, the <code>state</code> of the <a href="https://docs.commercetools.com/apis/ctp:import:type:ImportOperation" rel="nofollow">ImportOperation</a> will be set to <code>unresolved</code> until the referenced Category is created.</p>
     * @return parent
     */

    @Nullable
    public com.commercetools.importapi.models.common.CategoryKeyReference getParent() {
        return this.parent;
    }

    /**
     *  <p>Maps to <code>Category.orderHint</code>.</p>
     * @return orderHint
     */

    @Nullable
    public String getOrderHint() {
        return this.orderHint;
    }

    /**
     *  <p>Maps to <code>Category.externalId</code>.</p>
     * @return externalId
     */

    @Nullable
    public String getExternalId() {
        return this.externalId;
    }

    /**
     *  <p>Maps to <code>Category.metaTitle</code>.</p>
     * @return metaTitle
     */

    @Nullable
    public com.commercetools.importapi.models.common.LocalizedString getMetaTitle() {
        return this.metaTitle;
    }

    /**
     *  <p>Maps to <code>Category.metaDescription</code>.</p>
     * @return metaDescription
     */

    @Nullable
    public com.commercetools.importapi.models.common.LocalizedString getMetaDescription() {
        return this.metaDescription;
    }

    /**
     *  <p>Maps to <code>Category.metaKeywords</code>.</p>
     * @return metaKeywords
     */

    @Nullable
    public com.commercetools.importapi.models.common.LocalizedString getMetaKeywords() {
        return this.metaKeywords;
    }

    /**
     *  <p>Maps to <code>Category.assets</code>.</p>
     *  <p>When updating an existing Category, Assets omitted from this array are removed.</p>
     * @return assets
     */

    @Nullable
    public java.util.List<com.commercetools.importapi.models.common.Asset> getAssets() {
        return this.assets;
    }

    /**
     *  <p>Maps to <code>Category.stores</code>.</p>
     *  <p>References to the <a href="https://docs.commercetools.com/apis/ctp:api:type:Store" rel="nofollow">Stores</a> to which the Category is assigned. If referenced <a href="https://docs.commercetools.com/apis/ctp:api:type:Store" rel="nofollow">Stores</a> do not exist, the <code>state</code> of the <a href="https://docs.commercetools.com/apis/ctp:import:type:ImportOperation" rel="nofollow">ImportOperation</a> will be set to <code>unresolved</code> until the referenced Stores are created. If omitted, the Stores of an existing Category are left unchanged. An empty array removes all Store assignments.</p>
     * @return stores
     */

    @Nullable
    public java.util.List<com.commercetools.importapi.models.common.StoreKeyReference> getStores() {
        return this.stores;
    }

    /**
     *  <p>Maps to <code>Category.custom</code>.</p>
     *  <p>When updating an existing Category, omitting this field removes the Custom Fields.</p>
     * @return custom
     */

    @Nullable
    public com.commercetools.importapi.models.customfields.Custom getCustom() {
        return this.custom;
    }

    /**
     * builds CategoryImport with checking for non-null required values
     * @return CategoryImport
     */
    public CategoryImport build() {
        Objects.requireNonNull(key, CategoryImport.class + ": key is missing");
        Objects.requireNonNull(name, CategoryImport.class + ": name is missing");
        Objects.requireNonNull(slug, CategoryImport.class + ": slug is missing");
        return new CategoryImportImpl(key, name, slug, description, parent, orderHint, externalId, metaTitle,
            metaDescription, metaKeywords, assets, stores, custom);
    }

    /**
     * builds CategoryImport without checking for non-null required values
     * @return CategoryImport
     */
    public CategoryImport buildUnchecked() {
        return new CategoryImportImpl(key, name, slug, description, parent, orderHint, externalId, metaTitle,
            metaDescription, metaKeywords, assets, stores, custom);
    }

    /**
     * factory method for an instance of CategoryImportBuilder
     * @return builder
     */
    public static CategoryImportBuilder of() {
        return new CategoryImportBuilder();
    }

    /**
     * create builder for CategoryImport instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static CategoryImportBuilder of(final CategoryImport template) {
        CategoryImportBuilder builder = new CategoryImportBuilder();
        builder.key = template.getKey();
        builder.name = template.getName();
        builder.slug = template.getSlug();
        builder.description = template.getDescription();
        builder.parent = template.getParent();
        builder.orderHint = template.getOrderHint();
        builder.externalId = template.getExternalId();
        builder.metaTitle = template.getMetaTitle();
        builder.metaDescription = template.getMetaDescription();
        builder.metaKeywords = template.getMetaKeywords();
        builder.assets = template.getAssets();
        builder.stores = template.getStores();
        builder.custom = template.getCustom();
        return builder;
    }

}
