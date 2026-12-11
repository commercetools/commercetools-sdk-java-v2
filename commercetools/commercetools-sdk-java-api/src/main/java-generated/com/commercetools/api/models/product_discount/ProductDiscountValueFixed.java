
package com.commercetools.api.models.product_discount;

import java.time.*;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.annotation.Nullable;

import com.commercetools.api.models.common.TypedMoney;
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
 *     ProductDiscountValueFixed productDiscountValueFixed = ProductDiscountValueFixed.builder()
 *             .plusMoney(moneyBuilder -> moneyBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("fixed")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = ProductDiscountValueFixedImpl.class)
public interface ProductDiscountValueFixed extends ProductDiscountValue {

    /**
     * discriminator value for ProductDiscountValueFixed
     */
    String FIXED = "fixed";

    /**
     *  <p>Money values in <a href="https://docs.commercetools.com/apis/ctp:api:type:CentPrecisionMoney" rel="nofollow">cent precision</a> or <a href="https://docs.commercetools.com/apis/ctp:api:type:HighPrecisionMoney" rel="nofollow">high precision</a> of different currencies.</p>
     *  <p>A Price is matched only if this array contains a value with the same currency.</p>
     *  <p>The Product Discount is applied only if the value is lower than the Price's value. If the discount is not applied, the next matching Product Discount according to the <code>sortOrder</code> applies, if any.</p>
     * @return money
     */
    @NotNull
    @Valid
    @JsonProperty("money")
    public List<TypedMoney> getMoney();

    /**
     *  <p>Money values in <a href="https://docs.commercetools.com/apis/ctp:api:type:CentPrecisionMoney" rel="nofollow">cent precision</a> or <a href="https://docs.commercetools.com/apis/ctp:api:type:HighPrecisionMoney" rel="nofollow">high precision</a> of different currencies.</p>
     *  <p>A Price is matched only if this array contains a value with the same currency.</p>
     *  <p>The Product Discount is applied only if the value is lower than the Price's value. If the discount is not applied, the next matching Product Discount according to the <code>sortOrder</code> applies, if any.</p>
     * @param money values to be set
     */

    @JsonIgnore
    public void setMoney(final TypedMoney... money);

    /**
     *  <p>Money values in <a href="https://docs.commercetools.com/apis/ctp:api:type:CentPrecisionMoney" rel="nofollow">cent precision</a> or <a href="https://docs.commercetools.com/apis/ctp:api:type:HighPrecisionMoney" rel="nofollow">high precision</a> of different currencies.</p>
     *  <p>A Price is matched only if this array contains a value with the same currency.</p>
     *  <p>The Product Discount is applied only if the value is lower than the Price's value. If the discount is not applied, the next matching Product Discount according to the <code>sortOrder</code> applies, if any.</p>
     * @param money values to be set
     */

    public void setMoney(final List<TypedMoney> money);

    /**
     * factory method
     * @return instance of ProductDiscountValueFixed
     */
    public static ProductDiscountValueFixed of() {
        return new ProductDiscountValueFixedImpl();
    }

    /**
     * factory method to create a shallow copy ProductDiscountValueFixed
     * @param template instance to be copied
     * @return copy instance
     */
    public static ProductDiscountValueFixed of(final ProductDiscountValueFixed template) {
        ProductDiscountValueFixedImpl instance = new ProductDiscountValueFixedImpl();
        instance.setMoney(template.getMoney());
        return instance;
    }

    public ProductDiscountValueFixed copyDeep();

    /**
     * factory method to create a deep copy of ProductDiscountValueFixed
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static ProductDiscountValueFixed deepCopy(@Nullable final ProductDiscountValueFixed template) {
        if (template == null) {
            return null;
        }
        ProductDiscountValueFixedImpl instance = new ProductDiscountValueFixedImpl();
        instance.setMoney(Optional.ofNullable(template.getMoney())
                .map(t -> t.stream()
                        .map(com.commercetools.api.models.common.TypedMoney::deepCopy)
                        .collect(Collectors.toList()))
                .orElse(null));
        return instance;
    }

    /**
     * builder factory method for ProductDiscountValueFixed
     * @return builder
     */
    public static ProductDiscountValueFixedBuilder builder() {
        return ProductDiscountValueFixedBuilder.of();
    }

    /**
     * create builder for ProductDiscountValueFixed instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ProductDiscountValueFixedBuilder builder(final ProductDiscountValueFixed template) {
        return ProductDiscountValueFixedBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withProductDiscountValueFixed(Function<ProductDiscountValueFixed, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<ProductDiscountValueFixed> typeReference() {
        return new tools.jackson.core.type.TypeReference<ProductDiscountValueFixed>() {
            @Override
            public String toString() {
                return "TypeReference<ProductDiscountValueFixed>";
            }
        };
    }
}
