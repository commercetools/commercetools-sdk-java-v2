
package com.commercetools.api.models.standalone_price;

import java.time.*;
import java.time.ZonedDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.annotation.Nullable;

import com.commercetools.api.models.channel.ChannelResourceIdentifier;
import com.commercetools.api.models.common.DiscountedPriceDraft;
import com.commercetools.api.models.common.Money;
import com.commercetools.api.models.common.PriceTierDraft;
import com.commercetools.api.models.common.TaxBasis;
import com.commercetools.api.models.customer_group.CustomerGroupResourceIdentifier;
import com.commercetools.api.models.recurrence_policy.RecurrencePolicyResourceIdentifier;
import com.commercetools.api.models.type.CustomFieldsDraft;
import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 * StandalonePriceDraft
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     StandalonePriceDraft standalonePriceDraft = StandalonePriceDraft.builder()
 *             .sku("{sku}")
 *             .value(valueBuilder -> valueBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = StandalonePriceDraftImpl.class)
public interface StandalonePriceDraft extends com.commercetools.api.models.CustomizableDraft<StandalonePriceDraft>,
        com.commercetools.api.models.WithKey, io.vrap.rmf.base.client.Draft<StandalonePriceDraft> {

    /**
     *  <p>User-defined unique identifier for the StandalonePrice.</p>
     *  <p>If the value is used by another Standalone Price, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     * @return key
     */

    @JsonProperty("key")
    public String getKey();

    /**
     *  <p>Specifies to which <a href="https://docs.commercetools.com/apis/ctp:api:type:ProductVariant" rel="nofollow">ProductVariant</a> the API associates this Price. It is not validated to exist in product variants.</p>
     * @return sku
     */
    @NotNull
    @JsonProperty("sku")
    public String getSku();

    /**
     *  <p>Sets the money value of this Price.</p>
     *  <p>To set the money value in high precision, use <a href="https://docs.commercetools.com/apis/ctp:api:type:HighPrecisionMoneyDraft" rel="nofollow">HighPrecisionMoneyDraft</a>.</p>
     * @return value
     */
    @NotNull
    @Valid
    @JsonProperty("value")
    public Money getValue();

    /**
     *  <p>Sets whether the money values of this Price include tax, independently of <code>includedInPrice</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxRate" rel="nofollow">TaxRate</a>. If not set, <code>includedInPrice</code> of the TaxRate applies.</p>
     *  <p>For more information, see <span>Tax basis of Prices</span>.</p>
     * @return taxBasis
     */

    @JsonProperty("taxBasis")
    public TaxBasis getTaxBasis();

    /**
     *  <p>Sets the country for which this Price is valid.</p>
     * @return country
     */

    @JsonProperty("country")
    public String getCountry();

    /**
     *  <p>Sets the <a href="https://docs.commercetools.com/apis/ctp:api:type:CustomerGroup" rel="nofollow">CustomerGroup</a> for which this Price is valid.</p>
     * @return customerGroup
     */
    @Valid
    @JsonProperty("customerGroup")
    public CustomerGroupResourceIdentifier getCustomerGroup();

    /**
     *  <p>Sets the product distribution <a href="https://docs.commercetools.com/apis/ctp:api:type:Channel" rel="nofollow">Channel</a> for which this Price is valid.</p>
     *  <p>If the referenced Channel does not contain the <code>ProductDistribution</code> role, a <a href="https://docs.commercetools.com/apis/ctp:api:type:MissingRoleOnChannelError" rel="nofollow">MissingRoleOnChannel</a> error is returned.</p>
     * @return channel
     */
    @Valid
    @JsonProperty("channel")
    public ChannelResourceIdentifier getChannel();

    /**
     *  <p>Sets the date from which the Price is valid. Must be at least 1 ms earlier than <code>validUntil</code>.</p>
     * @return validFrom
     */

    @JsonProperty("validFrom")
    public ZonedDateTime getValidFrom();

    /**
     *  <p>Sets the date until the Price is valid. Must be at least 1 ms later than <code>validFrom</code>. Standalone Prices that are no longer valid are not automatically deleted, but they can be <span>deleted</span> if necessary.</p>
     * @return validUntil
     */

    @JsonProperty("validUntil")
    public ZonedDateTime getValidUntil();

    /**
     *  <p>Sets price tiers.</p>
     *  <p>If <code>discounted</code> is set, the tiered Price is ignored for a Product Variant.</p>
     * @return tiers
     */
    @Valid
    @JsonProperty("tiers")
    public List<PriceTierDraft> getTiers();

    /**
     *  <p>Sets a discounted price for this Price that is different from the base price with <code>value</code>.</p>
     * @return discounted
     */
    @Valid
    @JsonProperty("discounted")
    public DiscountedPriceDraft getDiscounted();

    /**
     *  <p>Custom Fields for the StandalonePrice.</p>
     * @return custom
     */
    @Valid
    @JsonProperty("custom")
    public CustomFieldsDraft getCustom();

    /**
     *  <p><a href="https://docs.commercetools.com/apis/ctp:api:type:RecurrencePolicy" rel="nofollow">RecurrencePolicy</a> for which this Price is valid.</p>
     * @return recurrencePolicy
     */
    @Valid
    @JsonProperty("recurrencePolicy")
    public RecurrencePolicyResourceIdentifier getRecurrencePolicy();

    /**
     *  <p>Staged changes for the StandalonePrice.</p>
     * @return staged
     */
    @Valid
    @JsonProperty("staged")
    public StagedPriceDraft getStaged();

    /**
     *  <p>Set to <code>false</code>, if the StandalonePrice should not be considered during <span>Product price selection</span>.</p>
     * @return active
     */

    @JsonProperty("active")
    public Boolean getActive();

    /**
     *  <p>User-defined unique identifier for the StandalonePrice.</p>
     *  <p>If the value is used by another Standalone Price, a <a href="https://docs.commercetools.com/apis/ctp:api:type:DuplicateFieldError" rel="nofollow">DuplicateField</a> error is returned.</p>
     * @param key value to be set
     */

    public void setKey(final String key);

    /**
     *  <p>Specifies to which <a href="https://docs.commercetools.com/apis/ctp:api:type:ProductVariant" rel="nofollow">ProductVariant</a> the API associates this Price. It is not validated to exist in product variants.</p>
     * @param sku value to be set
     */

    public void setSku(final String sku);

    /**
     *  <p>Sets the money value of this Price.</p>
     *  <p>To set the money value in high precision, use <a href="https://docs.commercetools.com/apis/ctp:api:type:HighPrecisionMoneyDraft" rel="nofollow">HighPrecisionMoneyDraft</a>.</p>
     * @param value value to be set
     */

    public void setValue(final Money value);

    /**
     *  <p>Sets whether the money values of this Price include tax, independently of <code>includedInPrice</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxRate" rel="nofollow">TaxRate</a>. If not set, <code>includedInPrice</code> of the TaxRate applies.</p>
     *  <p>For more information, see <span>Tax basis of Prices</span>.</p>
     * @param taxBasis value to be set
     */

    public void setTaxBasis(final TaxBasis taxBasis);

    /**
     *  <p>Sets the country for which this Price is valid.</p>
     * @param country value to be set
     */

    public void setCountry(final String country);

    /**
     *  <p>Sets the <a href="https://docs.commercetools.com/apis/ctp:api:type:CustomerGroup" rel="nofollow">CustomerGroup</a> for which this Price is valid.</p>
     * @param customerGroup value to be set
     */

    public void setCustomerGroup(final CustomerGroupResourceIdentifier customerGroup);

    /**
     *  <p>Sets the product distribution <a href="https://docs.commercetools.com/apis/ctp:api:type:Channel" rel="nofollow">Channel</a> for which this Price is valid.</p>
     *  <p>If the referenced Channel does not contain the <code>ProductDistribution</code> role, a <a href="https://docs.commercetools.com/apis/ctp:api:type:MissingRoleOnChannelError" rel="nofollow">MissingRoleOnChannel</a> error is returned.</p>
     * @param channel value to be set
     */

    public void setChannel(final ChannelResourceIdentifier channel);

    /**
     *  <p>Sets the date from which the Price is valid. Must be at least 1 ms earlier than <code>validUntil</code>.</p>
     * @param validFrom value to be set
     */

    public void setValidFrom(final ZonedDateTime validFrom);

    /**
     *  <p>Sets the date until the Price is valid. Must be at least 1 ms later than <code>validFrom</code>. Standalone Prices that are no longer valid are not automatically deleted, but they can be <span>deleted</span> if necessary.</p>
     * @param validUntil value to be set
     */

    public void setValidUntil(final ZonedDateTime validUntil);

    /**
     *  <p>Sets price tiers.</p>
     *  <p>If <code>discounted</code> is set, the tiered Price is ignored for a Product Variant.</p>
     * @param tiers values to be set
     */

    @JsonIgnore
    public void setTiers(final PriceTierDraft... tiers);

    /**
     *  <p>Sets price tiers.</p>
     *  <p>If <code>discounted</code> is set, the tiered Price is ignored for a Product Variant.</p>
     * @param tiers values to be set
     */

    public void setTiers(final List<PriceTierDraft> tiers);

    /**
     *  <p>Sets a discounted price for this Price that is different from the base price with <code>value</code>.</p>
     * @param discounted value to be set
     */

    public void setDiscounted(final DiscountedPriceDraft discounted);

    /**
     *  <p>Custom Fields for the StandalonePrice.</p>
     * @param custom value to be set
     */

    public void setCustom(final CustomFieldsDraft custom);

    /**
     *  <p><a href="https://docs.commercetools.com/apis/ctp:api:type:RecurrencePolicy" rel="nofollow">RecurrencePolicy</a> for which this Price is valid.</p>
     * @param recurrencePolicy value to be set
     */

    public void setRecurrencePolicy(final RecurrencePolicyResourceIdentifier recurrencePolicy);

    /**
     *  <p>Staged changes for the StandalonePrice.</p>
     * @param staged value to be set
     */

    public void setStaged(final StagedPriceDraft staged);

    /**
     *  <p>Set to <code>false</code>, if the StandalonePrice should not be considered during <span>Product price selection</span>.</p>
     * @param active value to be set
     */

    public void setActive(final Boolean active);

    /**
     * factory method
     * @return instance of StandalonePriceDraft
     */
    public static StandalonePriceDraft of() {
        return new StandalonePriceDraftImpl();
    }

    /**
     * factory method to create a shallow copy StandalonePriceDraft
     * @param template instance to be copied
     * @return copy instance
     */
    public static StandalonePriceDraft of(final StandalonePriceDraft template) {
        StandalonePriceDraftImpl instance = new StandalonePriceDraftImpl();
        instance.setKey(template.getKey());
        instance.setSku(template.getSku());
        instance.setValue(template.getValue());
        instance.setTaxBasis(template.getTaxBasis());
        instance.setCountry(template.getCountry());
        instance.setCustomerGroup(template.getCustomerGroup());
        instance.setChannel(template.getChannel());
        instance.setValidFrom(template.getValidFrom());
        instance.setValidUntil(template.getValidUntil());
        instance.setTiers(template.getTiers());
        instance.setDiscounted(template.getDiscounted());
        instance.setCustom(template.getCustom());
        instance.setRecurrencePolicy(template.getRecurrencePolicy());
        instance.setStaged(template.getStaged());
        instance.setActive(template.getActive());
        return instance;
    }

    public StandalonePriceDraft copyDeep();

    /**
     * factory method to create a deep copy of StandalonePriceDraft
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static StandalonePriceDraft deepCopy(@Nullable final StandalonePriceDraft template) {
        if (template == null) {
            return null;
        }
        StandalonePriceDraftImpl instance = new StandalonePriceDraftImpl();
        instance.setKey(template.getKey());
        instance.setSku(template.getSku());
        instance.setValue(com.commercetools.api.models.common.Money.deepCopy(template.getValue()));
        instance.setTaxBasis(template.getTaxBasis());
        instance.setCountry(template.getCountry());
        instance.setCustomerGroup(com.commercetools.api.models.customer_group.CustomerGroupResourceIdentifier
                .deepCopy(template.getCustomerGroup()));
        instance.setChannel(
            com.commercetools.api.models.channel.ChannelResourceIdentifier.deepCopy(template.getChannel()));
        instance.setValidFrom(template.getValidFrom());
        instance.setValidUntil(template.getValidUntil());
        instance.setTiers(Optional.ofNullable(template.getTiers())
                .map(t -> t.stream()
                        .map(com.commercetools.api.models.common.PriceTierDraft::deepCopy)
                        .collect(Collectors.toList()))
                .orElse(null));
        instance.setDiscounted(
            com.commercetools.api.models.common.DiscountedPriceDraft.deepCopy(template.getDiscounted()));
        instance.setCustom(com.commercetools.api.models.type.CustomFieldsDraft.deepCopy(template.getCustom()));
        instance.setRecurrencePolicy(com.commercetools.api.models.recurrence_policy.RecurrencePolicyResourceIdentifier
                .deepCopy(template.getRecurrencePolicy()));
        instance.setStaged(
            com.commercetools.api.models.standalone_price.StagedPriceDraft.deepCopy(template.getStaged()));
        instance.setActive(template.getActive());
        return instance;
    }

    /**
     * builder factory method for StandalonePriceDraft
     * @return builder
     */
    public static StandalonePriceDraftBuilder builder() {
        return StandalonePriceDraftBuilder.of();
    }

    /**
     * create builder for StandalonePriceDraft instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static StandalonePriceDraftBuilder builder(final StandalonePriceDraft template) {
        return StandalonePriceDraftBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withStandalonePriceDraft(Function<StandalonePriceDraft, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<StandalonePriceDraft> typeReference() {
        return new tools.jackson.core.type.TypeReference<StandalonePriceDraft>() {
            @Override
            public String toString() {
                return "TypeReference<StandalonePriceDraft>";
            }
        };
    }
}
