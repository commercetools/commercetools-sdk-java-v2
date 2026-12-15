
package com.commercetools.api.models.cart_discount;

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
 * CartDiscountSetParticipateInBestDealSelectionAction
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class CartDiscountSetParticipateInBestDealSelectionActionImpl
        implements CartDiscountSetParticipateInBestDealSelectionAction, ModelBase {

    private String action;

    private Boolean participateInBestDealSelection;

    /**
     * create instance with all properties
     */
    @JsonCreator
    CartDiscountSetParticipateInBestDealSelectionActionImpl(
            @JsonProperty("participateInBestDealSelection") final Boolean participateInBestDealSelection) {
        this.participateInBestDealSelection = participateInBestDealSelection;
        this.action = SET_PARTICIPATE_IN_BEST_DEAL_SELECTION;
    }

    /**
     * create empty instance
     */
    public CartDiscountSetParticipateInBestDealSelectionActionImpl() {
        this.action = SET_PARTICIPATE_IN_BEST_DEAL_SELECTION;
    }

    /**
     *
     */

    public String getAction() {
        return this.action;
    }

    /**
     *  <p>Whether the Cart Discount competes against Product Discounts when selecting the <span>best deal</span>.</p>
     *  <p>If <code>false</code>, the Cart Discount is excluded from competing, and is applied on top of the discount type that offers the best deal.</p>
     *  <p>This is effective only if the <a href="https://docs.commercetools.com/apis/ctp:api:type:DiscountCombinationMode" rel="nofollow">DiscountCombinationMode</a> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:Project" rel="nofollow">Project</a> is <code>BestDeal</code> and the Cart Discount targets (Custom) Line Items.</p>
     */

    public Boolean getParticipateInBestDealSelection() {
        return this.participateInBestDealSelection;
    }

    public void setParticipateInBestDealSelection(final Boolean participateInBestDealSelection) {
        this.participateInBestDealSelection = participateInBestDealSelection;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        CartDiscountSetParticipateInBestDealSelectionActionImpl that = (CartDiscountSetParticipateInBestDealSelectionActionImpl) o;

        return new EqualsBuilder().append(action, that.action)
                .append(participateInBestDealSelection, that.participateInBestDealSelection)
                .append(action, that.action)
                .append(participateInBestDealSelection, that.participateInBestDealSelection)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(action).append(participateInBestDealSelection).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("action", action)
                .append("participateInBestDealSelection", participateInBestDealSelection)
                .build();
    }

    @Override
    public CartDiscountSetParticipateInBestDealSelectionAction copyDeep() {
        return CartDiscountSetParticipateInBestDealSelectionAction.deepCopy(this);
    }
}
