
package com.commercetools.api.models.tax_category;

import java.util.*;
import java.util.function.Function;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * ManagedTaxRatesDraftBuilder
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
public class ManagedTaxRatesDraftBuilder implements Builder<ManagedTaxRatesDraft> {

    private String key;

    private java.util.List<com.commercetools.api.models.tax_category.ManagedTaxRateDraft> rates;

    /**
     *  <p>User-defined identifier of the ManagedTaxRates.</p>
     *  <p>If the value is used by other ManagedTaxRates in the TaxCategory, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     * @param key value to be set
     * @return Builder
     */

    public ManagedTaxRatesDraftBuilder key(final String key) {
        this.key = key;
        return this;
    }

    /**
     *  <p>TaxRates of the ManagedTaxRates.</p>
     *  <p>If empty, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidInputError" rel="nofollow">InvalidInput</a> error is returned.</p>
     * @param rates value to be set
     * @return Builder
     */

    public ManagedTaxRatesDraftBuilder rates(
            final com.commercetools.api.models.tax_category.ManagedTaxRateDraft... rates) {
        this.rates = new ArrayList<>(Arrays.asList(rates));
        return this;
    }

    /**
     *  <p>TaxRates of the ManagedTaxRates.</p>
     *  <p>If empty, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidInputError" rel="nofollow">InvalidInput</a> error is returned.</p>
     * @param rates value to be set
     * @return Builder
     */

    public ManagedTaxRatesDraftBuilder rates(
            final java.util.List<com.commercetools.api.models.tax_category.ManagedTaxRateDraft> rates) {
        this.rates = rates;
        return this;
    }

    /**
     *  <p>TaxRates of the ManagedTaxRates.</p>
     *  <p>If empty, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidInputError" rel="nofollow">InvalidInput</a> error is returned.</p>
     * @param rates value to be set
     * @return Builder
     */

    public ManagedTaxRatesDraftBuilder plusRates(
            final com.commercetools.api.models.tax_category.ManagedTaxRateDraft... rates) {
        if (this.rates == null) {
            this.rates = new ArrayList<>();
        }
        this.rates.addAll(Arrays.asList(rates));
        return this;
    }

    /**
     *  <p>TaxRates of the ManagedTaxRates.</p>
     *  <p>If empty, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidInputError" rel="nofollow">InvalidInput</a> error is returned.</p>
     * @param builder function to build the rates value
     * @return Builder
     */

    public ManagedTaxRatesDraftBuilder plusRates(
            Function<com.commercetools.api.models.tax_category.ManagedTaxRateDraftBuilder, com.commercetools.api.models.tax_category.ManagedTaxRateDraftBuilder> builder) {
        if (this.rates == null) {
            this.rates = new ArrayList<>();
        }
        this.rates
                .add(builder.apply(com.commercetools.api.models.tax_category.ManagedTaxRateDraftBuilder.of()).build());
        return this;
    }

    /**
     *  <p>TaxRates of the ManagedTaxRates.</p>
     *  <p>If empty, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidInputError" rel="nofollow">InvalidInput</a> error is returned.</p>
     * @param builder function to build the rates value
     * @return Builder
     */

    public ManagedTaxRatesDraftBuilder withRates(
            Function<com.commercetools.api.models.tax_category.ManagedTaxRateDraftBuilder, com.commercetools.api.models.tax_category.ManagedTaxRateDraftBuilder> builder) {
        this.rates = new ArrayList<>();
        this.rates
                .add(builder.apply(com.commercetools.api.models.tax_category.ManagedTaxRateDraftBuilder.of()).build());
        return this;
    }

    /**
     *  <p>TaxRates of the ManagedTaxRates.</p>
     *  <p>If empty, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidInputError" rel="nofollow">InvalidInput</a> error is returned.</p>
     * @param builder function to build the rates value
     * @return Builder
     */

    public ManagedTaxRatesDraftBuilder addRates(
            Function<com.commercetools.api.models.tax_category.ManagedTaxRateDraftBuilder, com.commercetools.api.models.tax_category.ManagedTaxRateDraft> builder) {
        return plusRates(builder.apply(com.commercetools.api.models.tax_category.ManagedTaxRateDraftBuilder.of()));
    }

    /**
     *  <p>TaxRates of the ManagedTaxRates.</p>
     *  <p>If empty, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidInputError" rel="nofollow">InvalidInput</a> error is returned.</p>
     * @param builder function to build the rates value
     * @return Builder
     */

    public ManagedTaxRatesDraftBuilder setRates(
            Function<com.commercetools.api.models.tax_category.ManagedTaxRateDraftBuilder, com.commercetools.api.models.tax_category.ManagedTaxRateDraft> builder) {
        return rates(builder.apply(com.commercetools.api.models.tax_category.ManagedTaxRateDraftBuilder.of()));
    }

    /**
     *  <p>User-defined identifier of the ManagedTaxRates.</p>
     *  <p>If the value is used by other ManagedTaxRates in the TaxCategory, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     * @return key
     */

    public String getKey() {
        return this.key;
    }

    /**
     *  <p>TaxRates of the ManagedTaxRates.</p>
     *  <p>If empty, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidInputError" rel="nofollow">InvalidInput</a> error is returned.</p>
     * @return rates
     */

    public java.util.List<com.commercetools.api.models.tax_category.ManagedTaxRateDraft> getRates() {
        return this.rates;
    }

    /**
     * builds ManagedTaxRatesDraft with checking for non-null required values
     * @return ManagedTaxRatesDraft
     */
    public ManagedTaxRatesDraft build() {
        Objects.requireNonNull(key, ManagedTaxRatesDraft.class + ": key is missing");
        Objects.requireNonNull(rates, ManagedTaxRatesDraft.class + ": rates is missing");
        return new ManagedTaxRatesDraftImpl(key, rates);
    }

    /**
     * builds ManagedTaxRatesDraft without checking for non-null required values
     * @return ManagedTaxRatesDraft
     */
    public ManagedTaxRatesDraft buildUnchecked() {
        return new ManagedTaxRatesDraftImpl(key, rates);
    }

    /**
     * factory method for an instance of ManagedTaxRatesDraftBuilder
     * @return builder
     */
    public static ManagedTaxRatesDraftBuilder of() {
        return new ManagedTaxRatesDraftBuilder();
    }

    /**
     * create builder for ManagedTaxRatesDraft instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ManagedTaxRatesDraftBuilder of(final ManagedTaxRatesDraft template) {
        ManagedTaxRatesDraftBuilder builder = new ManagedTaxRatesDraftBuilder();
        builder.key = template.getKey();
        builder.rates = template.getRates();
        return builder;
    }

}
