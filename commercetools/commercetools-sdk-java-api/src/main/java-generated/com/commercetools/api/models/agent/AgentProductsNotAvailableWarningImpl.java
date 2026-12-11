
package com.commercetools.api.models.agent;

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
 *  <p>Returned when Intake creates a <a href="https://docs.commercetools.com/apis/ctp:api:type:ShoppingList" rel="nofollow">ShoppingList</a> without some of the requested Products because they are not available in the bound Store. The omitted Products are excluded from the created ShoppingList.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class AgentProductsNotAvailableWarningImpl implements AgentProductsNotAvailableWarning, ModelBase {

    private String code;

    private String message;

    private java.util.List<com.commercetools.api.models.agent.AgentUnavailableProduct> unavailableProducts;

    /**
     * create instance with all properties
     */
    @JsonCreator
    AgentProductsNotAvailableWarningImpl(@JsonProperty("message") final String message,
            @JsonProperty("unavailableProducts") final java.util.List<com.commercetools.api.models.agent.AgentUnavailableProduct> unavailableProducts) {
        this.message = message;
        this.unavailableProducts = unavailableProducts;
        this.code = PRODUCTS_NOT_AVAILABLE;
    }

    /**
     * create empty instance
     */
    public AgentProductsNotAvailableWarningImpl() {
        this.code = PRODUCTS_NOT_AVAILABLE;
    }

    /**
     *
     */

    public String getCode() {
        return this.code;
    }

    /**
     *  <p>Plain text description of the omitted Products.</p>
     */

    public String getMessage() {
        return this.message;
    }

    /**
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU.</p>
     */

    public java.util.List<com.commercetools.api.models.agent.AgentUnavailableProduct> getUnavailableProducts() {
        return this.unavailableProducts;
    }

    public void setMessage(final String message) {
        this.message = message;
    }

    public void setUnavailableProducts(
            final com.commercetools.api.models.agent.AgentUnavailableProduct... unavailableProducts) {
        this.unavailableProducts = new ArrayList<>(Arrays.asList(unavailableProducts));
    }

    public void setUnavailableProducts(
            final java.util.List<com.commercetools.api.models.agent.AgentUnavailableProduct> unavailableProducts) {
        this.unavailableProducts = unavailableProducts;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        AgentProductsNotAvailableWarningImpl that = (AgentProductsNotAvailableWarningImpl) o;

        return new EqualsBuilder().append(code, that.code)
                .append(message, that.message)
                .append(unavailableProducts, that.unavailableProducts)
                .append(code, that.code)
                .append(message, that.message)
                .append(unavailableProducts, that.unavailableProducts)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(code).append(message).append(unavailableProducts).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("code", code)
                .append("message", message)
                .append("unavailableProducts", unavailableProducts)
                .build();
    }

    @Override
    public AgentProductsNotAvailableWarning copyDeep() {
        return AgentProductsNotAvailableWarning.deepCopy(this);
    }
}
