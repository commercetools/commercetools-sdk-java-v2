
package com.commercetools.api.models.cart_discount;

import java.util.*;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * CartDiscountSetParticipateInBestDealSelectionActionBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     CartDiscountSetParticipateInBestDealSelectionAction cartDiscountSetParticipateInBestDealSelectionAction = CartDiscountSetParticipateInBestDealSelectionAction.builder()
 *             .participateInBestDealSelection(true)
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class CartDiscountSetParticipateInBestDealSelectionActionBuilder
        implements Builder<CartDiscountSetParticipateInBestDealSelectionAction> {

    private Boolean participateInBestDealSelection;

    /**
     *  <p>Whether the Cart Discount competes against Product Discounts when selecting the <span>best deal</span>.</p>
     *  <p>If <code>false</code>, the Cart Discount is excluded from competing, and is applied on top of the discount type that offers the best deal.</p>
     *  <p>This is effective only if the <a href="https://docs.commercetools.com/apis/ctp:api:type:DiscountCombinationMode" rel="nofollow">DiscountCombinationMode</a> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:Project" rel="nofollow">Project</a> is <code>BestDeal</code> and the Cart Discount targets (Custom) Line Items.</p>
     * @param participateInBestDealSelection value to be set
     * @return Builder
     */

    public CartDiscountSetParticipateInBestDealSelectionActionBuilder participateInBestDealSelection(
            final Boolean participateInBestDealSelection) {
        this.participateInBestDealSelection = participateInBestDealSelection;
        return this;
    }

    /**
     *  <p>Whether the Cart Discount competes against Product Discounts when selecting the <span>best deal</span>.</p>
     *  <p>If <code>false</code>, the Cart Discount is excluded from competing, and is applied on top of the discount type that offers the best deal.</p>
     *  <p>This is effective only if the <a href="https://docs.commercetools.com/apis/ctp:api:type:DiscountCombinationMode" rel="nofollow">DiscountCombinationMode</a> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:Project" rel="nofollow">Project</a> is <code>BestDeal</code> and the Cart Discount targets (Custom) Line Items.</p>
     * @return participateInBestDealSelection
     */

    public Boolean getParticipateInBestDealSelection() {
        return this.participateInBestDealSelection;
    }

    /**
     * builds CartDiscountSetParticipateInBestDealSelectionAction with checking for non-null required values
     * @return CartDiscountSetParticipateInBestDealSelectionAction
     */
    public CartDiscountSetParticipateInBestDealSelectionAction build() {
        Objects.requireNonNull(participateInBestDealSelection,
            CartDiscountSetParticipateInBestDealSelectionAction.class + ": participateInBestDealSelection is missing");
        return new CartDiscountSetParticipateInBestDealSelectionActionImpl(participateInBestDealSelection);
    }

    /**
     * builds CartDiscountSetParticipateInBestDealSelectionAction without checking for non-null required values
     * @return CartDiscountSetParticipateInBestDealSelectionAction
     */
    public CartDiscountSetParticipateInBestDealSelectionAction buildUnchecked() {
        return new CartDiscountSetParticipateInBestDealSelectionActionImpl(participateInBestDealSelection);
    }

    /**
     * factory method for an instance of CartDiscountSetParticipateInBestDealSelectionActionBuilder
     * @return builder
     */
    public static CartDiscountSetParticipateInBestDealSelectionActionBuilder of() {
        return new CartDiscountSetParticipateInBestDealSelectionActionBuilder();
    }

    /**
     * create builder for CartDiscountSetParticipateInBestDealSelectionAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static CartDiscountSetParticipateInBestDealSelectionActionBuilder of(
            final CartDiscountSetParticipateInBestDealSelectionAction template) {
        CartDiscountSetParticipateInBestDealSelectionActionBuilder builder = new CartDiscountSetParticipateInBestDealSelectionActionBuilder();
        builder.participateInBestDealSelection = template.getParticipateInBestDealSelection();
        return builder;
    }

}
