
package com.commercetools.api.models.product_discount;

import java.time.*;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.annotation.Nullable;

import com.commercetools.api.models.common.TypedMoneyDraft;
import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>Sets the discounted value of an Embedded or Standalone Price in its <code>discounted</code> field. The original value of the Price remains unchanged.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     ProductDiscountValueFixedDraft productDiscountValueFixedDraft = ProductDiscountValueFixedDraft.builder()
 *             .plusMoney(moneyBuilder -> moneyBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("fixed")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = ProductDiscountValueFixedDraftImpl.class)
public interface ProductDiscountValueFixedDraft
        extends ProductDiscountValueDraft, io.vrap.rmf.base.client.Draft<ProductDiscountValueFixedDraft> {

    /**
     * discriminator value for ProductDiscountValueFixedDraft
     */
    String FIXED = "fixed";

    /**
     *  <p>Money values provided either in <a href="https://docs.commercetools.com/apis/ctp:api:type:Money" rel="nofollow">cent precision</a> or <a href="https://docs.commercetools.com/apis/ctp:api:type:HighPrecisionMoneyDraft" rel="nofollow">high precision</a> for different currencies.</p>
     *  <p>A Price is matched only if this array contains a value with the same currency. The Product Discount is applied only if that value is lower than the Price's value. For example, if the array contains 10&euro; and 15$, a matching 25&euro; Price is discounted to 10&euro;, but a matching 12$ Price is not discounted by this Product Discount.</p>
     *  <p>If the Product Discount is not applied, the next matching Product Discount according to the <code>sortOrder</code> applies, if any.</p>
     *  <p>A value of <code>0</code> sets the discounted price to <code>0</code>.</p>
     *  <p>If the array is empty, contains a negative value, or contains multiple values of the same currency, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @return money
     */
    @NotNull
    @Valid
    @JsonProperty("money")
    public List<TypedMoneyDraft> getMoney();

    /**
     *  <p>Money values provided either in <a href="https://docs.commercetools.com/apis/ctp:api:type:Money" rel="nofollow">cent precision</a> or <a href="https://docs.commercetools.com/apis/ctp:api:type:HighPrecisionMoneyDraft" rel="nofollow">high precision</a> for different currencies.</p>
     *  <p>A Price is matched only if this array contains a value with the same currency. The Product Discount is applied only if that value is lower than the Price's value. For example, if the array contains 10&euro; and 15$, a matching 25&euro; Price is discounted to 10&euro;, but a matching 12$ Price is not discounted by this Product Discount.</p>
     *  <p>If the Product Discount is not applied, the next matching Product Discount according to the <code>sortOrder</code> applies, if any.</p>
     *  <p>A value of <code>0</code> sets the discounted price to <code>0</code>.</p>
     *  <p>If the array is empty, contains a negative value, or contains multiple values of the same currency, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param money values to be set
     */

    @JsonIgnore
    public void setMoney(final TypedMoneyDraft... money);

    /**
     *  <p>Money values provided either in <a href="https://docs.commercetools.com/apis/ctp:api:type:Money" rel="nofollow">cent precision</a> or <a href="https://docs.commercetools.com/apis/ctp:api:type:HighPrecisionMoneyDraft" rel="nofollow">high precision</a> for different currencies.</p>
     *  <p>A Price is matched only if this array contains a value with the same currency. The Product Discount is applied only if that value is lower than the Price's value. For example, if the array contains 10&euro; and 15$, a matching 25&euro; Price is discounted to 10&euro;, but a matching 12$ Price is not discounted by this Product Discount.</p>
     *  <p>If the Product Discount is not applied, the next matching Product Discount according to the <code>sortOrder</code> applies, if any.</p>
     *  <p>A value of <code>0</code> sets the discounted price to <code>0</code>.</p>
     *  <p>If the array is empty, contains a negative value, or contains multiple values of the same currency, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param money values to be set
     */

    public void setMoney(final List<TypedMoneyDraft> money);

    /**
     * factory method
     * @return instance of ProductDiscountValueFixedDraft
     */
    public static ProductDiscountValueFixedDraft of() {
        return new ProductDiscountValueFixedDraftImpl();
    }

    /**
     * factory method to create a shallow copy ProductDiscountValueFixedDraft
     * @param template instance to be copied
     * @return copy instance
     */
    public static ProductDiscountValueFixedDraft of(final ProductDiscountValueFixedDraft template) {
        ProductDiscountValueFixedDraftImpl instance = new ProductDiscountValueFixedDraftImpl();
        instance.setMoney(template.getMoney());
        return instance;
    }

    public ProductDiscountValueFixedDraft copyDeep();

    /**
     * factory method to create a deep copy of ProductDiscountValueFixedDraft
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static ProductDiscountValueFixedDraft deepCopy(@Nullable final ProductDiscountValueFixedDraft template) {
        if (template == null) {
            return null;
        }
        ProductDiscountValueFixedDraftImpl instance = new ProductDiscountValueFixedDraftImpl();
        instance.setMoney(Optional.ofNullable(template.getMoney())
                .map(t -> t.stream()
                        .map(com.commercetools.api.models.common.TypedMoneyDraft::deepCopy)
                        .collect(Collectors.toList()))
                .orElse(null));
        return instance;
    }

    /**
     * builder factory method for ProductDiscountValueFixedDraft
     * @return builder
     */
    public static ProductDiscountValueFixedDraftBuilder builder() {
        return ProductDiscountValueFixedDraftBuilder.of();
    }

    /**
     * create builder for ProductDiscountValueFixedDraft instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ProductDiscountValueFixedDraftBuilder builder(final ProductDiscountValueFixedDraft template) {
        return ProductDiscountValueFixedDraftBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withProductDiscountValueFixedDraft(Function<ProductDiscountValueFixedDraft, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<ProductDiscountValueFixedDraft> typeReference() {
        return new tools.jackson.core.type.TypeReference<ProductDiscountValueFixedDraft>() {
            @Override
            public String toString() {
                return "TypeReference<ProductDiscountValueFixedDraft>";
            }
        };
    }
}
