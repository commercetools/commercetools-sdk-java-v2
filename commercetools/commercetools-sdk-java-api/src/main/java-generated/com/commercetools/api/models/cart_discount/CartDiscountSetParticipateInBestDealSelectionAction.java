
package com.commercetools.api.models.cart_discount;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 * CartDiscountSetParticipateInBestDealSelectionAction
 *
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
@io.vrap.rmf.base.client.utils.json.SubType("setParticipateInBestDealSelection")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = CartDiscountSetParticipateInBestDealSelectionActionImpl.class)
public interface CartDiscountSetParticipateInBestDealSelectionAction extends CartDiscountUpdateAction {

    /**
     * discriminator value for CartDiscountSetParticipateInBestDealSelectionAction
     */
    String SET_PARTICIPATE_IN_BEST_DEAL_SELECTION = "setParticipateInBestDealSelection";

    /**
     *  <p>Whether the Cart Discount competes against Product Discounts when selecting the <span>best deal</span>.</p>
     *  <p>If <code>false</code>, the Cart Discount is excluded from competing, and is applied on top of the discount type that offers the best deal.</p>
     *  <p>This is effective only if the <a href="https://docs.commercetools.com/apis/ctp:api:type:DiscountCombinationMode" rel="nofollow">DiscountCombinationMode</a> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:Project" rel="nofollow">Project</a> is <code>BestDeal</code> and the Cart Discount targets (Custom) Line Items.</p>
     * @return participateInBestDealSelection
     */
    @NotNull
    @JsonProperty("participateInBestDealSelection")
    public Boolean getParticipateInBestDealSelection();

    /**
     *  <p>Whether the Cart Discount competes against Product Discounts when selecting the <span>best deal</span>.</p>
     *  <p>If <code>false</code>, the Cart Discount is excluded from competing, and is applied on top of the discount type that offers the best deal.</p>
     *  <p>This is effective only if the <a href="https://docs.commercetools.com/apis/ctp:api:type:DiscountCombinationMode" rel="nofollow">DiscountCombinationMode</a> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:Project" rel="nofollow">Project</a> is <code>BestDeal</code> and the Cart Discount targets (Custom) Line Items.</p>
     * @param participateInBestDealSelection value to be set
     */

    public void setParticipateInBestDealSelection(final Boolean participateInBestDealSelection);

    /**
     * factory method
     * @return instance of CartDiscountSetParticipateInBestDealSelectionAction
     */
    public static CartDiscountSetParticipateInBestDealSelectionAction of() {
        return new CartDiscountSetParticipateInBestDealSelectionActionImpl();
    }

    /**
     * factory method to create a shallow copy CartDiscountSetParticipateInBestDealSelectionAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static CartDiscountSetParticipateInBestDealSelectionAction of(
            final CartDiscountSetParticipateInBestDealSelectionAction template) {
        CartDiscountSetParticipateInBestDealSelectionActionImpl instance = new CartDiscountSetParticipateInBestDealSelectionActionImpl();
        instance.setParticipateInBestDealSelection(template.getParticipateInBestDealSelection());
        return instance;
    }

    public CartDiscountSetParticipateInBestDealSelectionAction copyDeep();

    /**
     * factory method to create a deep copy of CartDiscountSetParticipateInBestDealSelectionAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static CartDiscountSetParticipateInBestDealSelectionAction deepCopy(
            @Nullable final CartDiscountSetParticipateInBestDealSelectionAction template) {
        if (template == null) {
            return null;
        }
        CartDiscountSetParticipateInBestDealSelectionActionImpl instance = new CartDiscountSetParticipateInBestDealSelectionActionImpl();
        instance.setParticipateInBestDealSelection(template.getParticipateInBestDealSelection());
        return instance;
    }

    /**
     * builder factory method for CartDiscountSetParticipateInBestDealSelectionAction
     * @return builder
     */
    public static CartDiscountSetParticipateInBestDealSelectionActionBuilder builder() {
        return CartDiscountSetParticipateInBestDealSelectionActionBuilder.of();
    }

    /**
     * create builder for CartDiscountSetParticipateInBestDealSelectionAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static CartDiscountSetParticipateInBestDealSelectionActionBuilder builder(
            final CartDiscountSetParticipateInBestDealSelectionAction template) {
        return CartDiscountSetParticipateInBestDealSelectionActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withCartDiscountSetParticipateInBestDealSelectionAction(
            Function<CartDiscountSetParticipateInBestDealSelectionAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<CartDiscountSetParticipateInBestDealSelectionAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<CartDiscountSetParticipateInBestDealSelectionAction>() {
            @Override
            public String toString() {
                return "TypeReference<CartDiscountSetParticipateInBestDealSelectionAction>";
            }
        };
    }
}
