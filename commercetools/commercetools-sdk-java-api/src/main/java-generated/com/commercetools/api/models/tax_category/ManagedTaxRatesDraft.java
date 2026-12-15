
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
 * ManagedTaxRatesDraft
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     ManagedTaxRatesDraft managedTaxRatesDraft = ManagedTaxRatesDraft.builder()
 *             .key("{key}")
 *             .plusRates(ratesBuilder -> ratesBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = ManagedTaxRatesDraftImpl.class)
public interface ManagedTaxRatesDraft extends io.vrap.rmf.base.client.Draft<ManagedTaxRatesDraft> {

    /**
     *  <p>User-defined identifier of the ManagedTaxRates.</p>
     *  <p>If the value is used by other ManagedTaxRates in the TaxCategory, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     * @return key
     */
    @NotNull
    @JsonProperty("key")
    public String getKey();

    /**
     *  <p>TaxRates of the ManagedTaxRates.</p>
     *  <p>If empty, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidInputError" rel="nofollow">InvalidInput</a> error is returned.</p>
     * @return rates
     */
    @NotNull
    @Valid
    @JsonProperty("rates")
    public List<ManagedTaxRateDraft> getRates();

    /**
     *  <p>User-defined identifier of the ManagedTaxRates.</p>
     *  <p>If the value is used by other ManagedTaxRates in the TaxCategory, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     * @param key value to be set
     */

    public void setKey(final String key);

    /**
     *  <p>TaxRates of the ManagedTaxRates.</p>
     *  <p>If empty, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidInputError" rel="nofollow">InvalidInput</a> error is returned.</p>
     * @param rates values to be set
     */

    @JsonIgnore
    public void setRates(final ManagedTaxRateDraft... rates);

    /**
     *  <p>TaxRates of the ManagedTaxRates.</p>
     *  <p>If empty, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidInputError" rel="nofollow">InvalidInput</a> error is returned.</p>
     * @param rates values to be set
     */

    public void setRates(final List<ManagedTaxRateDraft> rates);

    /**
     * factory method
     * @return instance of ManagedTaxRatesDraft
     */
    public static ManagedTaxRatesDraft of() {
        return new ManagedTaxRatesDraftImpl();
    }

    /**
     * factory method to create a shallow copy ManagedTaxRatesDraft
     * @param template instance to be copied
     * @return copy instance
     */
    public static ManagedTaxRatesDraft of(final ManagedTaxRatesDraft template) {
        ManagedTaxRatesDraftImpl instance = new ManagedTaxRatesDraftImpl();
        instance.setKey(template.getKey());
        instance.setRates(template.getRates());
        return instance;
    }

    public ManagedTaxRatesDraft copyDeep();

    /**
     * factory method to create a deep copy of ManagedTaxRatesDraft
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static ManagedTaxRatesDraft deepCopy(@Nullable final ManagedTaxRatesDraft template) {
        if (template == null) {
            return null;
        }
        ManagedTaxRatesDraftImpl instance = new ManagedTaxRatesDraftImpl();
        instance.setKey(template.getKey());
        instance.setRates(Optional.ofNullable(template.getRates())
                .map(t -> t.stream()
                        .map(com.commercetools.api.models.tax_category.ManagedTaxRateDraft::deepCopy)
                        .collect(Collectors.toList()))
                .orElse(null));
        return instance;
    }

    /**
     * builder factory method for ManagedTaxRatesDraft
     * @return builder
     */
    public static ManagedTaxRatesDraftBuilder builder() {
        return ManagedTaxRatesDraftBuilder.of();
    }

    /**
     * create builder for ManagedTaxRatesDraft instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ManagedTaxRatesDraftBuilder builder(final ManagedTaxRatesDraft template) {
        return ManagedTaxRatesDraftBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withManagedTaxRatesDraft(Function<ManagedTaxRatesDraft, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<ManagedTaxRatesDraft> typeReference() {
        return new tools.jackson.core.type.TypeReference<ManagedTaxRatesDraft>() {
            @Override
            public String toString() {
                return "TypeReference<ManagedTaxRatesDraft>";
            }
        };
    }
}
