
package com.commercetools.api.models.tax_category;

import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * TaxCategoryDraftBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     TaxCategoryDraft taxCategoryDraft = TaxCategoryDraft.builder()
 *             .name("{name}")
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class TaxCategoryDraftBuilder implements Builder<TaxCategoryDraft> {

    private String name;

    @Nullable
    private String description;

    @Nullable
    private java.util.List<com.commercetools.api.models.tax_category.TaxRateDraft> rates;

    @Nullable
    private java.util.List<com.commercetools.api.models.tax_category.ManagedTaxRatesDraft> managedRates;

    @Nullable
    private java.util.List<com.commercetools.api.models.tax_category.TaxClassRatesDraft> classRates;

    @Nullable
    private String key;

    /**
     *  <p>Name of the TaxCategory.</p>
     *  <p>If the provided name is used by another TaxCategory in the Project, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param name value to be set
     * @return Builder
     */

    public TaxCategoryDraftBuilder name(final String name) {
        this.name = name;
        return this;
    }

    /**
     *  <p>Description of the TaxCategory.</p>
     * @param description value to be set
     * @return Builder
     */

    public TaxCategoryDraftBuilder description(@Nullable final String description) {
        this.description = description;
        return this;
    }

    /**
     *  <p>Tax rates and subrates of states and countries.</p>
     * @param rates value to be set
     * @return Builder
     */

    public TaxCategoryDraftBuilder rates(
            @Nullable final com.commercetools.api.models.tax_category.TaxRateDraft... rates) {
        this.rates = new ArrayList<>(Arrays.asList(rates));
        return this;
    }

    /**
     *  <p>Tax rates and subrates of states and countries.</p>
     * @param rates value to be set
     * @return Builder
     */

    public TaxCategoryDraftBuilder rates(
            @Nullable final java.util.List<com.commercetools.api.models.tax_category.TaxRateDraft> rates) {
        this.rates = rates;
        return this;
    }

    /**
     *  <p>Tax rates and subrates of states and countries.</p>
     * @param rates value to be set
     * @return Builder
     */

    public TaxCategoryDraftBuilder plusRates(
            @Nullable final com.commercetools.api.models.tax_category.TaxRateDraft... rates) {
        if (this.rates == null) {
            this.rates = new ArrayList<>();
        }
        this.rates.addAll(Arrays.asList(rates));
        return this;
    }

    /**
     *  <p>Tax rates and subrates of states and countries.</p>
     * @param builder function to build the rates value
     * @return Builder
     */

    public TaxCategoryDraftBuilder plusRates(
            Function<com.commercetools.api.models.tax_category.TaxRateDraftBuilder, com.commercetools.api.models.tax_category.TaxRateDraftBuilder> builder) {
        if (this.rates == null) {
            this.rates = new ArrayList<>();
        }
        this.rates.add(builder.apply(com.commercetools.api.models.tax_category.TaxRateDraftBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Tax rates and subrates of states and countries.</p>
     * @param builder function to build the rates value
     * @return Builder
     */

    public TaxCategoryDraftBuilder withRates(
            Function<com.commercetools.api.models.tax_category.TaxRateDraftBuilder, com.commercetools.api.models.tax_category.TaxRateDraftBuilder> builder) {
        this.rates = new ArrayList<>();
        this.rates.add(builder.apply(com.commercetools.api.models.tax_category.TaxRateDraftBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Tax rates and subrates of states and countries.</p>
     * @param builder function to build the rates value
     * @return Builder
     */

    public TaxCategoryDraftBuilder addRates(
            Function<com.commercetools.api.models.tax_category.TaxRateDraftBuilder, com.commercetools.api.models.tax_category.TaxRateDraft> builder) {
        return plusRates(builder.apply(com.commercetools.api.models.tax_category.TaxRateDraftBuilder.of()));
    }

    /**
     *  <p>Tax rates and subrates of states and countries.</p>
     * @param builder function to build the rates value
     * @return Builder
     */

    public TaxCategoryDraftBuilder setRates(
            Function<com.commercetools.api.models.tax_category.TaxRateDraftBuilder, com.commercetools.api.models.tax_category.TaxRateDraft> builder) {
        return rates(builder.apply(com.commercetools.api.models.tax_category.TaxRateDraftBuilder.of()));
    }

    /**
     *  <p>Named TaxRates that the <code>classRates</code> can reference instead of the base <code>rates</code>. Each TaxRate of the ManagedTaxRates requires a base TaxRate in <code>rates</code> for the same <code>country</code> and <code>state</code>.</p>
     * @param managedRates value to be set
     * @return Builder
     */

    public TaxCategoryDraftBuilder managedRates(
            @Nullable final com.commercetools.api.models.tax_category.ManagedTaxRatesDraft... managedRates) {
        this.managedRates = new ArrayList<>(Arrays.asList(managedRates));
        return this;
    }

    /**
     *  <p>Named TaxRates that the <code>classRates</code> can reference instead of the base <code>rates</code>. Each TaxRate of the ManagedTaxRates requires a base TaxRate in <code>rates</code> for the same <code>country</code> and <code>state</code>.</p>
     * @param managedRates value to be set
     * @return Builder
     */

    public TaxCategoryDraftBuilder managedRates(
            @Nullable final java.util.List<com.commercetools.api.models.tax_category.ManagedTaxRatesDraft> managedRates) {
        this.managedRates = managedRates;
        return this;
    }

    /**
     *  <p>Named TaxRates that the <code>classRates</code> can reference instead of the base <code>rates</code>. Each TaxRate of the ManagedTaxRates requires a base TaxRate in <code>rates</code> for the same <code>country</code> and <code>state</code>.</p>
     * @param managedRates value to be set
     * @return Builder
     */

    public TaxCategoryDraftBuilder plusManagedRates(
            @Nullable final com.commercetools.api.models.tax_category.ManagedTaxRatesDraft... managedRates) {
        if (this.managedRates == null) {
            this.managedRates = new ArrayList<>();
        }
        this.managedRates.addAll(Arrays.asList(managedRates));
        return this;
    }

    /**
     *  <p>Named TaxRates that the <code>classRates</code> can reference instead of the base <code>rates</code>. Each TaxRate of the ManagedTaxRates requires a base TaxRate in <code>rates</code> for the same <code>country</code> and <code>state</code>.</p>
     * @param builder function to build the managedRates value
     * @return Builder
     */

    public TaxCategoryDraftBuilder plusManagedRates(
            Function<com.commercetools.api.models.tax_category.ManagedTaxRatesDraftBuilder, com.commercetools.api.models.tax_category.ManagedTaxRatesDraftBuilder> builder) {
        if (this.managedRates == null) {
            this.managedRates = new ArrayList<>();
        }
        this.managedRates
                .add(builder.apply(com.commercetools.api.models.tax_category.ManagedTaxRatesDraftBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Named TaxRates that the <code>classRates</code> can reference instead of the base <code>rates</code>. Each TaxRate of the ManagedTaxRates requires a base TaxRate in <code>rates</code> for the same <code>country</code> and <code>state</code>.</p>
     * @param builder function to build the managedRates value
     * @return Builder
     */

    public TaxCategoryDraftBuilder withManagedRates(
            Function<com.commercetools.api.models.tax_category.ManagedTaxRatesDraftBuilder, com.commercetools.api.models.tax_category.ManagedTaxRatesDraftBuilder> builder) {
        this.managedRates = new ArrayList<>();
        this.managedRates
                .add(builder.apply(com.commercetools.api.models.tax_category.ManagedTaxRatesDraftBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Named TaxRates that the <code>classRates</code> can reference instead of the base <code>rates</code>. Each TaxRate of the ManagedTaxRates requires a base TaxRate in <code>rates</code> for the same <code>country</code> and <code>state</code>.</p>
     * @param builder function to build the managedRates value
     * @return Builder
     */

    public TaxCategoryDraftBuilder addManagedRates(
            Function<com.commercetools.api.models.tax_category.ManagedTaxRatesDraftBuilder, com.commercetools.api.models.tax_category.ManagedTaxRatesDraft> builder) {
        return plusManagedRates(
            builder.apply(com.commercetools.api.models.tax_category.ManagedTaxRatesDraftBuilder.of()));
    }

    /**
     *  <p>Named TaxRates that the <code>classRates</code> can reference instead of the base <code>rates</code>. Each TaxRate of the ManagedTaxRates requires a base TaxRate in <code>rates</code> for the same <code>country</code> and <code>state</code>.</p>
     * @param builder function to build the managedRates value
     * @return Builder
     */

    public TaxCategoryDraftBuilder setManagedRates(
            Function<com.commercetools.api.models.tax_category.ManagedTaxRatesDraftBuilder, com.commercetools.api.models.tax_category.ManagedTaxRatesDraft> builder) {
        return managedRates(builder.apply(com.commercetools.api.models.tax_category.ManagedTaxRatesDraftBuilder.of()));
    }

    /**
     *  <p>Tax classes of the TaxCategory and the countries and states where each deviates from the base <code>rates</code>. A tax class is applied to a <a href="https://docs.commercetools.com/apis/ctp:api:type:Product" rel="nofollow">Product</a> or a Product Variant by setting its <code>taxClass</code>.</p>
     * @param classRates value to be set
     * @return Builder
     */

    public TaxCategoryDraftBuilder classRates(
            @Nullable final com.commercetools.api.models.tax_category.TaxClassRatesDraft... classRates) {
        this.classRates = new ArrayList<>(Arrays.asList(classRates));
        return this;
    }

    /**
     *  <p>Tax classes of the TaxCategory and the countries and states where each deviates from the base <code>rates</code>. A tax class is applied to a <a href="https://docs.commercetools.com/apis/ctp:api:type:Product" rel="nofollow">Product</a> or a Product Variant by setting its <code>taxClass</code>.</p>
     * @param classRates value to be set
     * @return Builder
     */

    public TaxCategoryDraftBuilder classRates(
            @Nullable final java.util.List<com.commercetools.api.models.tax_category.TaxClassRatesDraft> classRates) {
        this.classRates = classRates;
        return this;
    }

    /**
     *  <p>Tax classes of the TaxCategory and the countries and states where each deviates from the base <code>rates</code>. A tax class is applied to a <a href="https://docs.commercetools.com/apis/ctp:api:type:Product" rel="nofollow">Product</a> or a Product Variant by setting its <code>taxClass</code>.</p>
     * @param classRates value to be set
     * @return Builder
     */

    public TaxCategoryDraftBuilder plusClassRates(
            @Nullable final com.commercetools.api.models.tax_category.TaxClassRatesDraft... classRates) {
        if (this.classRates == null) {
            this.classRates = new ArrayList<>();
        }
        this.classRates.addAll(Arrays.asList(classRates));
        return this;
    }

    /**
     *  <p>Tax classes of the TaxCategory and the countries and states where each deviates from the base <code>rates</code>. A tax class is applied to a <a href="https://docs.commercetools.com/apis/ctp:api:type:Product" rel="nofollow">Product</a> or a Product Variant by setting its <code>taxClass</code>.</p>
     * @param builder function to build the classRates value
     * @return Builder
     */

    public TaxCategoryDraftBuilder plusClassRates(
            Function<com.commercetools.api.models.tax_category.TaxClassRatesDraftBuilder, com.commercetools.api.models.tax_category.TaxClassRatesDraftBuilder> builder) {
        if (this.classRates == null) {
            this.classRates = new ArrayList<>();
        }
        this.classRates
                .add(builder.apply(com.commercetools.api.models.tax_category.TaxClassRatesDraftBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Tax classes of the TaxCategory and the countries and states where each deviates from the base <code>rates</code>. A tax class is applied to a <a href="https://docs.commercetools.com/apis/ctp:api:type:Product" rel="nofollow">Product</a> or a Product Variant by setting its <code>taxClass</code>.</p>
     * @param builder function to build the classRates value
     * @return Builder
     */

    public TaxCategoryDraftBuilder withClassRates(
            Function<com.commercetools.api.models.tax_category.TaxClassRatesDraftBuilder, com.commercetools.api.models.tax_category.TaxClassRatesDraftBuilder> builder) {
        this.classRates = new ArrayList<>();
        this.classRates
                .add(builder.apply(com.commercetools.api.models.tax_category.TaxClassRatesDraftBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Tax classes of the TaxCategory and the countries and states where each deviates from the base <code>rates</code>. A tax class is applied to a <a href="https://docs.commercetools.com/apis/ctp:api:type:Product" rel="nofollow">Product</a> or a Product Variant by setting its <code>taxClass</code>.</p>
     * @param builder function to build the classRates value
     * @return Builder
     */

    public TaxCategoryDraftBuilder addClassRates(
            Function<com.commercetools.api.models.tax_category.TaxClassRatesDraftBuilder, com.commercetools.api.models.tax_category.TaxClassRatesDraft> builder) {
        return plusClassRates(builder.apply(com.commercetools.api.models.tax_category.TaxClassRatesDraftBuilder.of()));
    }

    /**
     *  <p>Tax classes of the TaxCategory and the countries and states where each deviates from the base <code>rates</code>. A tax class is applied to a <a href="https://docs.commercetools.com/apis/ctp:api:type:Product" rel="nofollow">Product</a> or a Product Variant by setting its <code>taxClass</code>.</p>
     * @param builder function to build the classRates value
     * @return Builder
     */

    public TaxCategoryDraftBuilder setClassRates(
            Function<com.commercetools.api.models.tax_category.TaxClassRatesDraftBuilder, com.commercetools.api.models.tax_category.TaxClassRatesDraft> builder) {
        return classRates(builder.apply(com.commercetools.api.models.tax_category.TaxClassRatesDraftBuilder.of()));
    }

    /**
     *  <p>User-defined unique identifier for the TaxCategory.</p>
     *  <p>If the value is used by another TaxCategory in the Project, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     * @param key value to be set
     * @return Builder
     */

    public TaxCategoryDraftBuilder key(@Nullable final String key) {
        this.key = key;
        return this;
    }

    /**
     *  <p>Name of the TaxCategory.</p>
     *  <p>If the provided name is used by another TaxCategory in the Project, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @return name
     */

    public String getName() {
        return this.name;
    }

    /**
     *  <p>Description of the TaxCategory.</p>
     * @return description
     */

    @Nullable
    public String getDescription() {
        return this.description;
    }

    /**
     *  <p>Tax rates and subrates of states and countries.</p>
     * @return rates
     */

    @Nullable
    public java.util.List<com.commercetools.api.models.tax_category.TaxRateDraft> getRates() {
        return this.rates;
    }

    /**
     *  <p>Named TaxRates that the <code>classRates</code> can reference instead of the base <code>rates</code>. Each TaxRate of the ManagedTaxRates requires a base TaxRate in <code>rates</code> for the same <code>country</code> and <code>state</code>.</p>
     * @return managedRates
     */

    @Nullable
    public java.util.List<com.commercetools.api.models.tax_category.ManagedTaxRatesDraft> getManagedRates() {
        return this.managedRates;
    }

    /**
     *  <p>Tax classes of the TaxCategory and the countries and states where each deviates from the base <code>rates</code>. A tax class is applied to a <a href="https://docs.commercetools.com/apis/ctp:api:type:Product" rel="nofollow">Product</a> or a Product Variant by setting its <code>taxClass</code>.</p>
     * @return classRates
     */

    @Nullable
    public java.util.List<com.commercetools.api.models.tax_category.TaxClassRatesDraft> getClassRates() {
        return this.classRates;
    }

    /**
     *  <p>User-defined unique identifier for the TaxCategory.</p>
     *  <p>If the value is used by another TaxCategory in the Project, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     * @return key
     */

    @Nullable
    public String getKey() {
        return this.key;
    }

    /**
     * builds TaxCategoryDraft with checking for non-null required values
     * @return TaxCategoryDraft
     */
    public TaxCategoryDraft build() {
        Objects.requireNonNull(name, TaxCategoryDraft.class + ": name is missing");
        return new TaxCategoryDraftImpl(name, description, rates, managedRates, classRates, key);
    }

    /**
     * builds TaxCategoryDraft without checking for non-null required values
     * @return TaxCategoryDraft
     */
    public TaxCategoryDraft buildUnchecked() {
        return new TaxCategoryDraftImpl(name, description, rates, managedRates, classRates, key);
    }

    /**
     * factory method for an instance of TaxCategoryDraftBuilder
     * @return builder
     */
    public static TaxCategoryDraftBuilder of() {
        return new TaxCategoryDraftBuilder();
    }

    /**
     * create builder for TaxCategoryDraft instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static TaxCategoryDraftBuilder of(final TaxCategoryDraft template) {
        TaxCategoryDraftBuilder builder = new TaxCategoryDraftBuilder();
        builder.name = template.getName();
        builder.description = template.getDescription();
        builder.rates = template.getRates();
        builder.managedRates = template.getManagedRates();
        builder.classRates = template.getClassRates();
        builder.key = template.getKey();
        return builder;
    }

}
