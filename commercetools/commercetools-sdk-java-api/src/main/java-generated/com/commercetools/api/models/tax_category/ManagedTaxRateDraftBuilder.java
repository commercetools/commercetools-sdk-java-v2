
package com.commercetools.api.models.tax_category;

import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * ManagedTaxRateDraftBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     ManagedTaxRateDraft managedTaxRateDraft = ManagedTaxRateDraft.builder()
 *             .name("{name}")
 *             .country("{country}")
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class ManagedTaxRateDraftBuilder implements Builder<ManagedTaxRateDraft> {

    private String name;

    @Nullable
    private Double amount;

    private String country;

    @Nullable
    private String state;

    @Nullable
    private java.util.List<com.commercetools.api.models.tax_category.SubRate> subRates;

    @Nullable
    private com.commercetools.api.models.tax_category.TaxRoundingTarget taxRoundingTarget;

    /**
     *  <p>Name of the TaxRate.</p>
     * @param name value to be set
     * @return Builder
     */

    public ManagedTaxRateDraftBuilder name(final String name) {
        this.name = name;
        return this;
    }

    /**
     *  <p>Tax rate.</p>
     *  <p>Either <code>amount</code> or <code>subRates</code> must be defined. If both are defined, the value of this field must be equal to the sum of the <code>subRates</code> amounts; otherwise, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param amount value to be set
     * @return Builder
     */

    public ManagedTaxRateDraftBuilder amount(@Nullable final Double amount) {
        this.amount = amount;
        return this;
    }

    /**
     *  <p>Country in which the TaxRate is applied in <span>ISO 3166-1 alpha-2</span> format.</p>
     *  <p>If the TaxCategory has no base TaxRate for the same <code>country</code> and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     *  <p>When you create ManagedTaxRates or use <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxCategoryAddManagedTaxRateAction" rel="nofollow">Add ManagedTaxRate</a>, if the ManagedTaxRates already have a TaxRate for the same <code>country</code> and <code>state</code>, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     *  <p>With <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxCategoryChangeManagedTaxRateAction" rel="nofollow">Change ManagedTaxRate</a>, the <code>country</code> and <code>state</code> identify the existing TaxRate to replace.</p>
     * @param country value to be set
     * @return Builder
     */

    public ManagedTaxRateDraftBuilder country(final String country) {
        this.country = country;
        return this;
    }

    /**
     *  <p>State within the country, such as Texas in the United States. The value is case-sensitive and must use the same casing as the <code>state</code> value in the Cart <code>shippingAddress</code>. Empty strings are treated as if <code>state</code> was omitted.</p>
     * @param state value to be set
     * @return Builder
     */

    public ManagedTaxRateDraftBuilder state(@Nullable final String state) {
        this.state = state;
        return this;
    }

    /**
     *  <p>Used when the total tax is a combination of multiple taxes. If <code>amount</code> is defined, the total of all subrates must equal <code>amount</code>.</p>
     * @param subRates value to be set
     * @return Builder
     */

    public ManagedTaxRateDraftBuilder subRates(
            @Nullable final com.commercetools.api.models.tax_category.SubRate... subRates) {
        this.subRates = new ArrayList<>(Arrays.asList(subRates));
        return this;
    }

    /**
     *  <p>Used when the total tax is a combination of multiple taxes. If <code>amount</code> is defined, the total of all subrates must equal <code>amount</code>.</p>
     * @param subRates value to be set
     * @return Builder
     */

    public ManagedTaxRateDraftBuilder subRates(
            @Nullable final java.util.List<com.commercetools.api.models.tax_category.SubRate> subRates) {
        this.subRates = subRates;
        return this;
    }

    /**
     *  <p>Used when the total tax is a combination of multiple taxes. If <code>amount</code> is defined, the total of all subrates must equal <code>amount</code>.</p>
     * @param subRates value to be set
     * @return Builder
     */

    public ManagedTaxRateDraftBuilder plusSubRates(
            @Nullable final com.commercetools.api.models.tax_category.SubRate... subRates) {
        if (this.subRates == null) {
            this.subRates = new ArrayList<>();
        }
        this.subRates.addAll(Arrays.asList(subRates));
        return this;
    }

    /**
     *  <p>Used when the total tax is a combination of multiple taxes. If <code>amount</code> is defined, the total of all subrates must equal <code>amount</code>.</p>
     * @param builder function to build the subRates value
     * @return Builder
     */

    public ManagedTaxRateDraftBuilder plusSubRates(
            Function<com.commercetools.api.models.tax_category.SubRateBuilder, com.commercetools.api.models.tax_category.SubRateBuilder> builder) {
        if (this.subRates == null) {
            this.subRates = new ArrayList<>();
        }
        this.subRates.add(builder.apply(com.commercetools.api.models.tax_category.SubRateBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Used when the total tax is a combination of multiple taxes. If <code>amount</code> is defined, the total of all subrates must equal <code>amount</code>.</p>
     * @param builder function to build the subRates value
     * @return Builder
     */

    public ManagedTaxRateDraftBuilder withSubRates(
            Function<com.commercetools.api.models.tax_category.SubRateBuilder, com.commercetools.api.models.tax_category.SubRateBuilder> builder) {
        this.subRates = new ArrayList<>();
        this.subRates.add(builder.apply(com.commercetools.api.models.tax_category.SubRateBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Used when the total tax is a combination of multiple taxes. If <code>amount</code> is defined, the total of all subrates must equal <code>amount</code>.</p>
     * @param builder function to build the subRates value
     * @return Builder
     */

    public ManagedTaxRateDraftBuilder addSubRates(
            Function<com.commercetools.api.models.tax_category.SubRateBuilder, com.commercetools.api.models.tax_category.SubRate> builder) {
        return plusSubRates(builder.apply(com.commercetools.api.models.tax_category.SubRateBuilder.of()));
    }

    /**
     *  <p>Used when the total tax is a combination of multiple taxes. If <code>amount</code> is defined, the total of all subrates must equal <code>amount</code>.</p>
     * @param builder function to build the subRates value
     * @return Builder
     */

    public ManagedTaxRateDraftBuilder setSubRates(
            Function<com.commercetools.api.models.tax_category.SubRateBuilder, com.commercetools.api.models.tax_category.SubRate> builder) {
        return subRates(builder.apply(com.commercetools.api.models.tax_category.SubRateBuilder.of()));
    }

    /**
     *  <p>Determines whether the <code>taxRoundingMode</code> of the Cart or Order is applied to the net price or the tax amount when the resulting TaxRate is included in the price. The field is ignored if the base TaxRate has <code>includedInPrice</code> set to <code>false</code>.</p>
     * @param taxRoundingTarget value to be set
     * @return Builder
     */

    public ManagedTaxRateDraftBuilder taxRoundingTarget(
            @Nullable final com.commercetools.api.models.tax_category.TaxRoundingTarget taxRoundingTarget) {
        this.taxRoundingTarget = taxRoundingTarget;
        return this;
    }

    /**
     *  <p>Name of the TaxRate.</p>
     * @return name
     */

    public String getName() {
        return this.name;
    }

    /**
     *  <p>Tax rate.</p>
     *  <p>Either <code>amount</code> or <code>subRates</code> must be defined. If both are defined, the value of this field must be equal to the sum of the <code>subRates</code> amounts; otherwise, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @return amount
     */

    @Nullable
    public Double getAmount() {
        return this.amount;
    }

    /**
     *  <p>Country in which the TaxRate is applied in <span>ISO 3166-1 alpha-2</span> format.</p>
     *  <p>If the TaxCategory has no base TaxRate for the same <code>country</code> and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     *  <p>When you create ManagedTaxRates or use <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxCategoryAddManagedTaxRateAction" rel="nofollow">Add ManagedTaxRate</a>, if the ManagedTaxRates already have a TaxRate for the same <code>country</code> and <code>state</code>, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     *  <p>With <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxCategoryChangeManagedTaxRateAction" rel="nofollow">Change ManagedTaxRate</a>, the <code>country</code> and <code>state</code> identify the existing TaxRate to replace.</p>
     * @return country
     */

    public String getCountry() {
        return this.country;
    }

    /**
     *  <p>State within the country, such as Texas in the United States. The value is case-sensitive and must use the same casing as the <code>state</code> value in the Cart <code>shippingAddress</code>. Empty strings are treated as if <code>state</code> was omitted.</p>
     * @return state
     */

    @Nullable
    public String getState() {
        return this.state;
    }

    /**
     *  <p>Used when the total tax is a combination of multiple taxes. If <code>amount</code> is defined, the total of all subrates must equal <code>amount</code>.</p>
     * @return subRates
     */

    @Nullable
    public java.util.List<com.commercetools.api.models.tax_category.SubRate> getSubRates() {
        return this.subRates;
    }

    /**
     *  <p>Determines whether the <code>taxRoundingMode</code> of the Cart or Order is applied to the net price or the tax amount when the resulting TaxRate is included in the price. The field is ignored if the base TaxRate has <code>includedInPrice</code> set to <code>false</code>.</p>
     * @return taxRoundingTarget
     */

    @Nullable
    public com.commercetools.api.models.tax_category.TaxRoundingTarget getTaxRoundingTarget() {
        return this.taxRoundingTarget;
    }

    /**
     * builds ManagedTaxRateDraft with checking for non-null required values
     * @return ManagedTaxRateDraft
     */
    public ManagedTaxRateDraft build() {
        Objects.requireNonNull(name, ManagedTaxRateDraft.class + ": name is missing");
        Objects.requireNonNull(country, ManagedTaxRateDraft.class + ": country is missing");
        return new ManagedTaxRateDraftImpl(name, amount, country, state, subRates, taxRoundingTarget);
    }

    /**
     * builds ManagedTaxRateDraft without checking for non-null required values
     * @return ManagedTaxRateDraft
     */
    public ManagedTaxRateDraft buildUnchecked() {
        return new ManagedTaxRateDraftImpl(name, amount, country, state, subRates, taxRoundingTarget);
    }

    /**
     * factory method for an instance of ManagedTaxRateDraftBuilder
     * @return builder
     */
    public static ManagedTaxRateDraftBuilder of() {
        return new ManagedTaxRateDraftBuilder();
    }

    /**
     * create builder for ManagedTaxRateDraft instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ManagedTaxRateDraftBuilder of(final ManagedTaxRateDraft template) {
        ManagedTaxRateDraftBuilder builder = new ManagedTaxRateDraftBuilder();
        builder.name = template.getName();
        builder.amount = template.getAmount();
        builder.country = template.getCountry();
        builder.state = template.getState();
        builder.subRates = template.getSubRates();
        builder.taxRoundingTarget = template.getTaxRoundingTarget();
        return builder;
    }

}
