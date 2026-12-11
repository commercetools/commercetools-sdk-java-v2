
package com.commercetools.api.models.product_discount;

import java.time.*;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.vrap.rmf.base.client.ModelBase;
import io.vrap.rmf.base.client.utils.Generated;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import tools.jackson.databind.annotation.*;

/**
 *  <p>Sets the discounted value of an Embedded or Standalone Price in its <code>discounted</code> field. The original value of the Price remains unchanged.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class ProductDiscountValueFixedDraftImpl implements ProductDiscountValueFixedDraft, ModelBase {

    private String type;

    private java.util.List<com.commercetools.api.models.common.TypedMoneyDraft> money;

    /**
     * create instance with all properties
     */
    @JsonCreator
    ProductDiscountValueFixedDraftImpl(
            @JsonProperty("money") final java.util.List<com.commercetools.api.models.common.TypedMoneyDraft> money) {
        this.money = money;
        this.type = FIXED;
    }

    /**
     * create empty instance
     */
    public ProductDiscountValueFixedDraftImpl() {
        this.type = FIXED;
    }

    /**
     *
     */

    public String getType() {
        return this.type;
    }

    /**
     *  <p>Money values provided either in <a href="https://docs.commercetools.com/apis/ctp:api:type:Money" rel="nofollow">cent precision</a> or <a href="https://docs.commercetools.com/apis/ctp:api:type:HighPrecisionMoneyDraft" rel="nofollow">high precision</a> for different currencies.</p>
     *  <p>A Price is matched only if this array contains a value with the same currency. The Product Discount is applied only if that value is lower than the Price's value. For example, if the array contains 10&euro; and 15$, a matching 25&euro; Price is discounted to 10&euro;, but a matching 12$ Price is not discounted by this Product Discount.</p>
     *  <p>If the Product Discount is not applied, the next matching Product Discount according to the <code>sortOrder</code> applies, if any.</p>
     *  <p>A value of <code>0</code> sets the discounted price to <code>0</code>.</p>
     *  <p>If the array is empty, contains a negative value, or contains multiple values of the same currency, an <a href="https://docs.commercetools.com/apis/ctp:api:type:InvalidOperationError" rel="nofollow">InvalidOperation</a> error is returned.</p>
     */

    public java.util.List<com.commercetools.api.models.common.TypedMoneyDraft> getMoney() {
        return this.money;
    }

    public void setMoney(final com.commercetools.api.models.common.TypedMoneyDraft... money) {
        this.money = new ArrayList<>(Arrays.asList(money));
    }

    public void setMoney(final java.util.List<com.commercetools.api.models.common.TypedMoneyDraft> money) {
        this.money = money;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        ProductDiscountValueFixedDraftImpl that = (ProductDiscountValueFixedDraftImpl) o;

        return new EqualsBuilder().append(type, that.type)
                .append(money, that.money)
                .append(type, that.type)
                .append(money, that.money)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(type).append(money).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("type", type)
                .append("money", money)
                .build();
    }

    @Override
    public ProductDiscountValueFixedDraft copyDeep() {
        return ProductDiscountValueFixedDraft.deepCopy(this);
    }
}
