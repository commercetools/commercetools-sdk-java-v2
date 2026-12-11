
package com.commercetools.api.models.product_discount;

import java.util.*;
import java.util.function.Function;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * ProductDiscountValueFixedDraftBuilder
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
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class ProductDiscountValueFixedDraftBuilder implements Builder<ProductDiscountValueFixedDraft> {

    private java.util.List<com.commercetools.api.models.common.TypedMoneyDraft> money;

    /**
     *  <p>Money values provided either in <a href="https://docs.commercetools.com/apis/ctp:api:type:Money" rel="nofollow">cent precision</a> or <a href="https://docs.commercetools.com/apis/ctp:api:type:HighPrecisionMoneyDraft" rel="nofollow">high precision</a> for different currencies.</p>
     *  <p>A Price is matched only if this array contains a value with the same currency. The Product Discount is applied only if that value is lower than the Price's value. For example, if the array contains 10&euro; and 15$, a matching 25&euro; Price is discounted to 10&euro;, but a matching 12$ Price is not discounted by this Product Discount.</p>
     *  <p>If the Product Discount is not applied, the next matching Product Discount according to the <code>sortOrder</code> applies, if any.</p>
     *  <p>A value of <code>0</code> sets the discounted price to <code>0</code>.</p>
     *  <p>If the array is empty, contains a negative value, or contains multiple values of the same currency, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param money value to be set
     * @return Builder
     */

    public ProductDiscountValueFixedDraftBuilder money(
            final com.commercetools.api.models.common.TypedMoneyDraft... money) {
        this.money = new ArrayList<>(Arrays.asList(money));
        return this;
    }

    /**
     *  <p>Money values provided either in <a href="https://docs.commercetools.com/apis/ctp:api:type:Money" rel="nofollow">cent precision</a> or <a href="https://docs.commercetools.com/apis/ctp:api:type:HighPrecisionMoneyDraft" rel="nofollow">high precision</a> for different currencies.</p>
     *  <p>A Price is matched only if this array contains a value with the same currency. The Product Discount is applied only if that value is lower than the Price's value. For example, if the array contains 10&euro; and 15$, a matching 25&euro; Price is discounted to 10&euro;, but a matching 12$ Price is not discounted by this Product Discount.</p>
     *  <p>If the Product Discount is not applied, the next matching Product Discount according to the <code>sortOrder</code> applies, if any.</p>
     *  <p>A value of <code>0</code> sets the discounted price to <code>0</code>.</p>
     *  <p>If the array is empty, contains a negative value, or contains multiple values of the same currency, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param money value to be set
     * @return Builder
     */

    public ProductDiscountValueFixedDraftBuilder money(
            final java.util.List<com.commercetools.api.models.common.TypedMoneyDraft> money) {
        this.money = money;
        return this;
    }

    /**
     *  <p>Money values provided either in <a href="https://docs.commercetools.com/apis/ctp:api:type:Money" rel="nofollow">cent precision</a> or <a href="https://docs.commercetools.com/apis/ctp:api:type:HighPrecisionMoneyDraft" rel="nofollow">high precision</a> for different currencies.</p>
     *  <p>A Price is matched only if this array contains a value with the same currency. The Product Discount is applied only if that value is lower than the Price's value. For example, if the array contains 10&euro; and 15$, a matching 25&euro; Price is discounted to 10&euro;, but a matching 12$ Price is not discounted by this Product Discount.</p>
     *  <p>If the Product Discount is not applied, the next matching Product Discount according to the <code>sortOrder</code> applies, if any.</p>
     *  <p>A value of <code>0</code> sets the discounted price to <code>0</code>.</p>
     *  <p>If the array is empty, contains a negative value, or contains multiple values of the same currency, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param money value to be set
     * @return Builder
     */

    public ProductDiscountValueFixedDraftBuilder plusMoney(
            final com.commercetools.api.models.common.TypedMoneyDraft... money) {
        if (this.money == null) {
            this.money = new ArrayList<>();
        }
        this.money.addAll(Arrays.asList(money));
        return this;
    }

    /**
     *  <p>Money values provided either in <a href="https://docs.commercetools.com/apis/ctp:api:type:Money" rel="nofollow">cent precision</a> or <a href="https://docs.commercetools.com/apis/ctp:api:type:HighPrecisionMoneyDraft" rel="nofollow">high precision</a> for different currencies.</p>
     *  <p>A Price is matched only if this array contains a value with the same currency. The Product Discount is applied only if that value is lower than the Price's value. For example, if the array contains 10&euro; and 15$, a matching 25&euro; Price is discounted to 10&euro;, but a matching 12$ Price is not discounted by this Product Discount.</p>
     *  <p>If the Product Discount is not applied, the next matching Product Discount according to the <code>sortOrder</code> applies, if any.</p>
     *  <p>A value of <code>0</code> sets the discounted price to <code>0</code>.</p>
     *  <p>If the array is empty, contains a negative value, or contains multiple values of the same currency, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param builder function to build the money value
     * @return Builder
     */

    public ProductDiscountValueFixedDraftBuilder plusMoney(
            Function<com.commercetools.api.models.common.TypedMoneyDraftBuilder, Builder<? extends com.commercetools.api.models.common.TypedMoneyDraft>> builder) {
        if (this.money == null) {
            this.money = new ArrayList<>();
        }
        this.money.add(builder.apply(com.commercetools.api.models.common.TypedMoneyDraftBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Money values provided either in <a href="https://docs.commercetools.com/apis/ctp:api:type:Money" rel="nofollow">cent precision</a> or <a href="https://docs.commercetools.com/apis/ctp:api:type:HighPrecisionMoneyDraft" rel="nofollow">high precision</a> for different currencies.</p>
     *  <p>A Price is matched only if this array contains a value with the same currency. The Product Discount is applied only if that value is lower than the Price's value. For example, if the array contains 10&euro; and 15$, a matching 25&euro; Price is discounted to 10&euro;, but a matching 12$ Price is not discounted by this Product Discount.</p>
     *  <p>If the Product Discount is not applied, the next matching Product Discount according to the <code>sortOrder</code> applies, if any.</p>
     *  <p>A value of <code>0</code> sets the discounted price to <code>0</code>.</p>
     *  <p>If the array is empty, contains a negative value, or contains multiple values of the same currency, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @param builder function to build the money value
     * @return Builder
     */

    public ProductDiscountValueFixedDraftBuilder withMoney(
            Function<com.commercetools.api.models.common.TypedMoneyDraftBuilder, Builder<? extends com.commercetools.api.models.common.TypedMoneyDraft>> builder) {
        this.money = new ArrayList<>();
        this.money.add(builder.apply(com.commercetools.api.models.common.TypedMoneyDraftBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Money values provided either in <a href="https://docs.commercetools.com/apis/ctp:api:type:Money" rel="nofollow">cent precision</a> or <a href="https://docs.commercetools.com/apis/ctp:api:type:HighPrecisionMoneyDraft" rel="nofollow">high precision</a> for different currencies.</p>
     *  <p>A Price is matched only if this array contains a value with the same currency. The Product Discount is applied only if that value is lower than the Price's value. For example, if the array contains 10&euro; and 15$, a matching 25&euro; Price is discounted to 10&euro;, but a matching 12$ Price is not discounted by this Product Discount.</p>
     *  <p>If the Product Discount is not applied, the next matching Product Discount according to the <code>sortOrder</code> applies, if any.</p>
     *  <p>A value of <code>0</code> sets the discounted price to <code>0</code>.</p>
     *  <p>If the array is empty, contains a negative value, or contains multiple values of the same currency, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     * @return money
     */

    public java.util.List<com.commercetools.api.models.common.TypedMoneyDraft> getMoney() {
        return this.money;
    }

    /**
     * builds ProductDiscountValueFixedDraft with checking for non-null required values
     * @return ProductDiscountValueFixedDraft
     */
    public ProductDiscountValueFixedDraft build() {
        Objects.requireNonNull(money, ProductDiscountValueFixedDraft.class + ": money is missing");
        return new ProductDiscountValueFixedDraftImpl(money);
    }

    /**
     * builds ProductDiscountValueFixedDraft without checking for non-null required values
     * @return ProductDiscountValueFixedDraft
     */
    public ProductDiscountValueFixedDraft buildUnchecked() {
        return new ProductDiscountValueFixedDraftImpl(money);
    }

    /**
     * factory method for an instance of ProductDiscountValueFixedDraftBuilder
     * @return builder
     */
    public static ProductDiscountValueFixedDraftBuilder of() {
        return new ProductDiscountValueFixedDraftBuilder();
    }

    /**
     * create builder for ProductDiscountValueFixedDraft instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ProductDiscountValueFixedDraftBuilder of(final ProductDiscountValueFixedDraft template) {
        ProductDiscountValueFixedDraftBuilder builder = new ProductDiscountValueFixedDraftBuilder();
        builder.money = template.getMoney();
        return builder;
    }

}
