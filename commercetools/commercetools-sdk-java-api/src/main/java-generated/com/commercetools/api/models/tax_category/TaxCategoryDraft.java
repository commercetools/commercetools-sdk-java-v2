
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
 * TaxCategoryDraft
 *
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
@JsonDeserialize(as = TaxCategoryDraftImpl.class)
public interface TaxCategoryDraft
        extends com.commercetools.api.models.WithKey, io.vrap.rmf.base.client.Draft<TaxCategoryDraft> {

    /**
     *  <p>Name of the TaxCategory.</p>
     *  <p>If the provided name is used by another TaxCategory in the Project, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @return name
     */
    @NotNull
    @JsonProperty("name")
    public String getName();

    /**
     *  <p>Description of the TaxCategory.</p>
     * @return description
     */

    @JsonProperty("description")
    public String getDescription();

    /**
     *  <p>Tax rates and subrates of states and countries.</p>
     * @return rates
     */
    @Valid
    @JsonProperty("rates")
    public List<TaxRateDraft> getRates();

    /**
     *  <p>Named TaxRates that the <code>classRates</code> can reference instead of the base <code>rates</code>. Each TaxRate of the ManagedTaxRates requires a base TaxRate in <code>rates</code> for the same <code>country</code> and <code>state</code>.</p>
     * @return managedRates
     */
    @Valid
    @JsonProperty("managedRates")
    public List<ManagedTaxRatesDraft> getManagedRates();

    /**
     *  <p>Tax classes of the TaxCategory and the countries and states where each deviates from the base <code>rates</code>. A tax class is applied to a <a href="https://docs.commercetools.com/apis/ctp:api:type:Product" rel="nofollow">Product</a> or a Product Variant by setting its <code>taxClass</code>.</p>
     * @return classRates
     */
    @Valid
    @JsonProperty("classRates")
    public List<TaxClassRatesDraft> getClassRates();

    /**
     *  <p>User-defined unique identifier for the TaxCategory.</p>
     *  <p>If the value is used by another TaxCategory in the Project, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     * @return key
     */

    @JsonProperty("key")
    public String getKey();

    /**
     *  <p>Name of the TaxCategory.</p>
     *  <p>If the provided name is used by another TaxCategory in the Project, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param name value to be set
     */

    public void setName(final String name);

    /**
     *  <p>Description of the TaxCategory.</p>
     * @param description value to be set
     */

    public void setDescription(final String description);

    /**
     *  <p>Tax rates and subrates of states and countries.</p>
     * @param rates values to be set
     */

    @JsonIgnore
    public void setRates(final TaxRateDraft... rates);

    /**
     *  <p>Tax rates and subrates of states and countries.</p>
     * @param rates values to be set
     */

    public void setRates(final List<TaxRateDraft> rates);

    /**
     *  <p>Named TaxRates that the <code>classRates</code> can reference instead of the base <code>rates</code>. Each TaxRate of the ManagedTaxRates requires a base TaxRate in <code>rates</code> for the same <code>country</code> and <code>state</code>.</p>
     * @param managedRates values to be set
     */

    @JsonIgnore
    public void setManagedRates(final ManagedTaxRatesDraft... managedRates);

    /**
     *  <p>Named TaxRates that the <code>classRates</code> can reference instead of the base <code>rates</code>. Each TaxRate of the ManagedTaxRates requires a base TaxRate in <code>rates</code> for the same <code>country</code> and <code>state</code>.</p>
     * @param managedRates values to be set
     */

    public void setManagedRates(final List<ManagedTaxRatesDraft> managedRates);

    /**
     *  <p>Tax classes of the TaxCategory and the countries and states where each deviates from the base <code>rates</code>. A tax class is applied to a <a href="https://docs.commercetools.com/apis/ctp:api:type:Product" rel="nofollow">Product</a> or a Product Variant by setting its <code>taxClass</code>.</p>
     * @param classRates values to be set
     */

    @JsonIgnore
    public void setClassRates(final TaxClassRatesDraft... classRates);

    /**
     *  <p>Tax classes of the TaxCategory and the countries and states where each deviates from the base <code>rates</code>. A tax class is applied to a <a href="https://docs.commercetools.com/apis/ctp:api:type:Product" rel="nofollow">Product</a> or a Product Variant by setting its <code>taxClass</code>.</p>
     * @param classRates values to be set
     */

    public void setClassRates(final List<TaxClassRatesDraft> classRates);

    /**
     *  <p>User-defined unique identifier for the TaxCategory.</p>
     *  <p>If the value is used by another TaxCategory in the Project, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     * @param key value to be set
     */

    public void setKey(final String key);

    /**
     * factory method
     * @return instance of TaxCategoryDraft
     */
    public static TaxCategoryDraft of() {
        return new TaxCategoryDraftImpl();
    }

    /**
     * factory method to create a shallow copy TaxCategoryDraft
     * @param template instance to be copied
     * @return copy instance
     */
    public static TaxCategoryDraft of(final TaxCategoryDraft template) {
        TaxCategoryDraftImpl instance = new TaxCategoryDraftImpl();
        instance.setName(template.getName());
        instance.setDescription(template.getDescription());
        instance.setRates(template.getRates());
        instance.setManagedRates(template.getManagedRates());
        instance.setClassRates(template.getClassRates());
        instance.setKey(template.getKey());
        return instance;
    }

    public TaxCategoryDraft copyDeep();

    /**
     * factory method to create a deep copy of TaxCategoryDraft
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static TaxCategoryDraft deepCopy(@Nullable final TaxCategoryDraft template) {
        if (template == null) {
            return null;
        }
        TaxCategoryDraftImpl instance = new TaxCategoryDraftImpl();
        instance.setName(template.getName());
        instance.setDescription(template.getDescription());
        instance.setRates(Optional.ofNullable(template.getRates())
                .map(t -> t.stream()
                        .map(com.commercetools.api.models.tax_category.TaxRateDraft::deepCopy)
                        .collect(Collectors.toList()))
                .orElse(null));
        instance.setManagedRates(Optional.ofNullable(template.getManagedRates())
                .map(t -> t.stream()
                        .map(com.commercetools.api.models.tax_category.ManagedTaxRatesDraft::deepCopy)
                        .collect(Collectors.toList()))
                .orElse(null));
        instance.setClassRates(Optional.ofNullable(template.getClassRates())
                .map(t -> t.stream()
                        .map(com.commercetools.api.models.tax_category.TaxClassRatesDraft::deepCopy)
                        .collect(Collectors.toList()))
                .orElse(null));
        instance.setKey(template.getKey());
        return instance;
    }

    /**
     * builder factory method for TaxCategoryDraft
     * @return builder
     */
    public static TaxCategoryDraftBuilder builder() {
        return TaxCategoryDraftBuilder.of();
    }

    /**
     * create builder for TaxCategoryDraft instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static TaxCategoryDraftBuilder builder(final TaxCategoryDraft template) {
        return TaxCategoryDraftBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withTaxCategoryDraft(Function<TaxCategoryDraft, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<TaxCategoryDraft> typeReference() {
        return new tools.jackson.core.type.TypeReference<TaxCategoryDraft>() {
            @Override
            public String toString() {
                return "TypeReference<TaxCategoryDraft>";
            }
        };
    }
}
