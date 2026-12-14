
package com.commercetools.api.models.product_discount;

import java.util.*;
import java.util.function.Function;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * ProductDiscountValueFixedBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     ProductDiscountValueFixed productDiscountValueFixed = ProductDiscountValueFixed.builder()
 *             .plusMoney(moneyBuilder -> moneyBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class ProductDiscountValueFixedBuilder implements Builder<ProductDiscountValueFixed> {

    private java.util.List<com.commercetools.api.models.common.TypedMoney> money;

    /**
     *  <p>Money values in <a href="https://docs.commercetools.com/apis/ctp:api:type:CentPrecisionMoney" rel="nofollow">cent precision</a> or <a href="https://docs.commercetools.com/apis/ctp:api:type:HighPrecisionMoney" rel="nofollow">high precision</a> of different currencies.</p>
     *  <p>A Price is matched only if this array contains a value with the same currency.</p>
     *  <p>The Product Discount is applied only if the value is lower than the Price's value. If the discount is not applied, the next matching Product Discount according to the <code>sortOrder</code> applies, if any.</p>
     * @param money value to be set
     * @return Builder
     */

    public ProductDiscountValueFixedBuilder money(final com.commercetools.api.models.common.TypedMoney... money) {
        this.money = new ArrayList<>(Arrays.asList(money));
        return this;
    }

    /**
     *  <p>Money values in <a href="https://docs.commercetools.com/apis/ctp:api:type:CentPrecisionMoney" rel="nofollow">cent precision</a> or <a href="https://docs.commercetools.com/apis/ctp:api:type:HighPrecisionMoney" rel="nofollow">high precision</a> of different currencies.</p>
     *  <p>A Price is matched only if this array contains a value with the same currency.</p>
     *  <p>The Product Discount is applied only if the value is lower than the Price's value. If the discount is not applied, the next matching Product Discount according to the <code>sortOrder</code> applies, if any.</p>
     * @param money value to be set
     * @return Builder
     */

    public ProductDiscountValueFixedBuilder money(
            final java.util.List<com.commercetools.api.models.common.TypedMoney> money) {
        this.money = money;
        return this;
    }

    /**
     *  <p>Money values in <a href="https://docs.commercetools.com/apis/ctp:api:type:CentPrecisionMoney" rel="nofollow">cent precision</a> or <a href="https://docs.commercetools.com/apis/ctp:api:type:HighPrecisionMoney" rel="nofollow">high precision</a> of different currencies.</p>
     *  <p>A Price is matched only if this array contains a value with the same currency.</p>
     *  <p>The Product Discount is applied only if the value is lower than the Price's value. If the discount is not applied, the next matching Product Discount according to the <code>sortOrder</code> applies, if any.</p>
     * @param money value to be set
     * @return Builder
     */

    public ProductDiscountValueFixedBuilder plusMoney(final com.commercetools.api.models.common.TypedMoney... money) {
        if (this.money == null) {
            this.money = new ArrayList<>();
        }
        this.money.addAll(Arrays.asList(money));
        return this;
    }

    /**
     *  <p>Money values in <a href="https://docs.commercetools.com/apis/ctp:api:type:CentPrecisionMoney" rel="nofollow">cent precision</a> or <a href="https://docs.commercetools.com/apis/ctp:api:type:HighPrecisionMoney" rel="nofollow">high precision</a> of different currencies.</p>
     *  <p>A Price is matched only if this array contains a value with the same currency.</p>
     *  <p>The Product Discount is applied only if the value is lower than the Price's value. If the discount is not applied, the next matching Product Discount according to the <code>sortOrder</code> applies, if any.</p>
     * @param builder function to build the money value
     * @return Builder
     */

    public ProductDiscountValueFixedBuilder plusMoney(
            Function<com.commercetools.api.models.common.TypedMoneyBuilder, Builder<? extends com.commercetools.api.models.common.TypedMoney>> builder) {
        if (this.money == null) {
            this.money = new ArrayList<>();
        }
        this.money.add(builder.apply(com.commercetools.api.models.common.TypedMoneyBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Money values in <a href="https://docs.commercetools.com/apis/ctp:api:type:CentPrecisionMoney" rel="nofollow">cent precision</a> or <a href="https://docs.commercetools.com/apis/ctp:api:type:HighPrecisionMoney" rel="nofollow">high precision</a> of different currencies.</p>
     *  <p>A Price is matched only if this array contains a value with the same currency.</p>
     *  <p>The Product Discount is applied only if the value is lower than the Price's value. If the discount is not applied, the next matching Product Discount according to the <code>sortOrder</code> applies, if any.</p>
     * @param builder function to build the money value
     * @return Builder
     */

    public ProductDiscountValueFixedBuilder withMoney(
            Function<com.commercetools.api.models.common.TypedMoneyBuilder, Builder<? extends com.commercetools.api.models.common.TypedMoney>> builder) {
        this.money = new ArrayList<>();
        this.money.add(builder.apply(com.commercetools.api.models.common.TypedMoneyBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Money values in <a href="https://docs.commercetools.com/apis/ctp:api:type:CentPrecisionMoney" rel="nofollow">cent precision</a> or <a href="https://docs.commercetools.com/apis/ctp:api:type:HighPrecisionMoney" rel="nofollow">high precision</a> of different currencies.</p>
     *  <p>A Price is matched only if this array contains a value with the same currency.</p>
     *  <p>The Product Discount is applied only if the value is lower than the Price's value. If the discount is not applied, the next matching Product Discount according to the <code>sortOrder</code> applies, if any.</p>
     * @return money
     */

    public java.util.List<com.commercetools.api.models.common.TypedMoney> getMoney() {
        return this.money;
    }

    /**
     * builds ProductDiscountValueFixed with checking for non-null required values
     * @return ProductDiscountValueFixed
     */
    public ProductDiscountValueFixed build() {
        Objects.requireNonNull(money, ProductDiscountValueFixed.class + ": money is missing");
        return new ProductDiscountValueFixedImpl(money);
    }

    /**
     * builds ProductDiscountValueFixed without checking for non-null required values
     * @return ProductDiscountValueFixed
     */
    public ProductDiscountValueFixed buildUnchecked() {
        return new ProductDiscountValueFixedImpl(money);
    }

    /**
     * factory method for an instance of ProductDiscountValueFixedBuilder
     * @return builder
     */
    public static ProductDiscountValueFixedBuilder of() {
        return new ProductDiscountValueFixedBuilder();
    }

    /**
     * create builder for ProductDiscountValueFixed instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ProductDiscountValueFixedBuilder of(final ProductDiscountValueFixed template) {
        ProductDiscountValueFixedBuilder builder = new ProductDiscountValueFixedBuilder();
        builder.money = template.getMoney();
        return builder;
    }

}
