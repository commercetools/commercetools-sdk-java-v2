
package com.commercetools.api.models.tax_category;

import java.time.*;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.annotation.Nullable;

import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>A TaxRate of <a href="https://docs.commercetools.com/apis/ctp:api:type:ManagedTaxRates" rel="nofollow">ManagedTaxRates</a> for one country and state. Unlike <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxRateDraft" rel="nofollow">TaxRateDraft</a>, it has no <code>includedInPrice</code> field, because the value is inherited from the base TaxRate of the same <code>country</code> and <code>state</code>.</p>
 *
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
@JsonDeserialize(as = ManagedTaxRateDraftImpl.class)
public interface ManagedTaxRateDraft extends io.vrap.rmf.base.client.Draft<ManagedTaxRateDraft> {

    /**
     *  <p>Name of the TaxRate.</p>
     * @return name
     */
    @NotNull
    @JsonProperty("name")
    public String getName();

    /**
     *  <p>Tax rate.</p>
     *  <p>Either <code>amount</code> or <code>subRates</code> must be defined. If both are defined, the value of this field must be equal to the sum of the <code>subRates</code> amounts; otherwise, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @return amount
     */

    @JsonProperty("amount")
    public Double getAmount();

    /**
     *  <p>Country in which the TaxRate is applied in <span>ISO 3166-1 alpha-2</span> format.</p>
     *  <p>If the TaxCategory has no base TaxRate for the same <code>country</code> and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     *  <p>When you create ManagedTaxRates or use <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxCategoryAddManagedTaxRateAction" rel="nofollow">Add ManagedTaxRate</a>, if the ManagedTaxRates already have a TaxRate for the same <code>country</code> and <code>state</code>, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     *  <p>With <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxCategoryChangeManagedTaxRateAction" rel="nofollow">Change ManagedTaxRate</a>, the <code>country</code> and <code>state</code> identify the existing TaxRate to replace.</p>
     * @return country
     */
    @NotNull
    @JsonProperty("country")
    public String getCountry();

    /**
     *  <p>State within the country, such as Texas in the United States. The value is case-sensitive and must use the same casing as the <code>state</code> value in the Cart <code>shippingAddress</code>. Empty strings are treated as if <code>state</code> was omitted.</p>
     * @return state
     */

    @JsonProperty("state")
    public String getState();

    /**
     *  <p>Used when the total tax is a combination of multiple taxes. If <code>amount</code> is defined, the total of all subrates must equal <code>amount</code>.</p>
     * @return subRates
     */
    @Valid
    @JsonProperty("subRates")
    public List<SubRate> getSubRates();

    /**
     *  <p>Determines whether the <code>taxRoundingMode</code> of the Cart or Order is applied to the net price or the tax amount when the resulting TaxRate is included in the price. The field is ignored if the base TaxRate has <code>includedInPrice</code> set to <code>false</code>.</p>
     * @return taxRoundingTarget
     */

    @JsonProperty("taxRoundingTarget")
    public TaxRoundingTarget getTaxRoundingTarget();

    /**
     *  <p>Name of the TaxRate.</p>
     * @param name value to be set
     */

    public void setName(final String name);

    /**
     *  <p>Tax rate.</p>
     *  <p>Either <code>amount</code> or <code>subRates</code> must be defined. If both are defined, the value of this field must be equal to the sum of the <code>subRates</code> amounts; otherwise, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param amount value to be set
     */

    public void setAmount(final Double amount);

    /**
     *  <p>Country in which the TaxRate is applied in <span>ISO 3166-1 alpha-2</span> format.</p>
     *  <p>If the TaxCategory has no base TaxRate for the same <code>country</code> and <code>state</code>, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     *  <p>When you create ManagedTaxRates or use <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxCategoryAddManagedTaxRateAction" rel="nofollow">Add ManagedTaxRate</a>, if the ManagedTaxRates already have a TaxRate for the same <code>country</code> and <code>state</code>, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     *  <p>With <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxCategoryChangeManagedTaxRateAction" rel="nofollow">Change ManagedTaxRate</a>, the <code>country</code> and <code>state</code> identify the existing TaxRate to replace.</p>
     * @param country value to be set
     */

    public void setCountry(final String country);

    /**
     *  <p>State within the country, such as Texas in the United States. The value is case-sensitive and must use the same casing as the <code>state</code> value in the Cart <code>shippingAddress</code>. Empty strings are treated as if <code>state</code> was omitted.</p>
     * @param state value to be set
     */

    public void setState(final String state);

    /**
     *  <p>Used when the total tax is a combination of multiple taxes. If <code>amount</code> is defined, the total of all subrates must equal <code>amount</code>.</p>
     * @param subRates values to be set
     */

    @JsonIgnore
    public void setSubRates(final SubRate... subRates);

    /**
     *  <p>Used when the total tax is a combination of multiple taxes. If <code>amount</code> is defined, the total of all subrates must equal <code>amount</code>.</p>
     * @param subRates values to be set
     */

    public void setSubRates(final List<SubRate> subRates);

    /**
     *  <p>Determines whether the <code>taxRoundingMode</code> of the Cart or Order is applied to the net price or the tax amount when the resulting TaxRate is included in the price. The field is ignored if the base TaxRate has <code>includedInPrice</code> set to <code>false</code>.</p>
     * @param taxRoundingTarget value to be set
     */

    public void setTaxRoundingTarget(final TaxRoundingTarget taxRoundingTarget);

    /**
     * factory method
     * @return instance of ManagedTaxRateDraft
     */
    public static ManagedTaxRateDraft of() {
        return new ManagedTaxRateDraftImpl();
    }

    /**
     * factory method to create a shallow copy ManagedTaxRateDraft
     * @param template instance to be copied
     * @return copy instance
     */
    public static ManagedTaxRateDraft of(final ManagedTaxRateDraft template) {
        ManagedTaxRateDraftImpl instance = new ManagedTaxRateDraftImpl();
        instance.setName(template.getName());
        instance.setAmount(template.getAmount());
        instance.setCountry(template.getCountry());
        instance.setState(template.getState());
        instance.setSubRates(template.getSubRates());
        instance.setTaxRoundingTarget(template.getTaxRoundingTarget());
        return instance;
    }

    public ManagedTaxRateDraft copyDeep();

    /**
     * factory method to create a deep copy of ManagedTaxRateDraft
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static ManagedTaxRateDraft deepCopy(@Nullable final ManagedTaxRateDraft template) {
        if (template == null) {
            return null;
        }
        ManagedTaxRateDraftImpl instance = new ManagedTaxRateDraftImpl();
        instance.setName(template.getName());
        instance.setAmount(template.getAmount());
        instance.setCountry(template.getCountry());
        instance.setState(template.getState());
        instance.setSubRates(Optional.ofNullable(template.getSubRates())
                .map(t -> t.stream()
                        .map(com.commercetools.api.models.tax_category.SubRate::deepCopy)
                        .collect(Collectors.toList()))
                .orElse(null));
        instance.setTaxRoundingTarget(template.getTaxRoundingTarget());
        return instance;
    }

    /**
     * builder factory method for ManagedTaxRateDraft
     * @return builder
     */
    public static ManagedTaxRateDraftBuilder builder() {
        return ManagedTaxRateDraftBuilder.of();
    }

    /**
     * create builder for ManagedTaxRateDraft instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ManagedTaxRateDraftBuilder builder(final ManagedTaxRateDraft template) {
        return ManagedTaxRateDraftBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withManagedTaxRateDraft(Function<ManagedTaxRateDraft, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<ManagedTaxRateDraft> typeReference() {
        return new tools.jackson.core.type.TypeReference<ManagedTaxRateDraft>() {
            @Override
            public String toString() {
                return "TypeReference<ManagedTaxRateDraft>";
            }
        };
    }
}
