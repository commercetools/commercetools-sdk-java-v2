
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
 *  <p>Returned when one or more Products referenced in an Intake <span>API request</span> could not be matched to the catalog. The omitted Products are excluded from the created entity.</p>
 *  <p>Until the <code>products</code> field is removed, this warning is also returned when all Products resolve but some are not available in the bound Store. In this case, <code>unresolvedProducts</code> is empty. For details about the unavailable Products, see <a href="https://docs.commercetools.com/apis/ctp:api:type:AgentProductsNotAvailableWarning" rel="nofollow">AgentProductsNotAvailableWarning</a>.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class AgentProductsNotFoundWarningImpl implements AgentProductsNotFoundWarning, ModelBase {

    private String code;

    private String message;

    private java.util.List<com.commercetools.api.models.agent.AgentUnresolvedProduct> unresolvedProducts;

    /**
     * create instance with all properties
     */
    @JsonCreator
    AgentProductsNotFoundWarningImpl(@JsonProperty("message") final String message,
            @JsonProperty("unresolvedProducts") final java.util.List<com.commercetools.api.models.agent.AgentUnresolvedProduct> unresolvedProducts) {
        this.message = message;
        this.unresolvedProducts = unresolvedProducts;
        this.code = PRODUCTS_NOT_FOUND;
    }

    /**
     * create empty instance
     */
    public AgentProductsNotFoundWarningImpl() {
        this.code = PRODUCTS_NOT_FOUND;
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
     *  <p>Products that Intake could not match or skipped, with their identifiers. Doesn't include Products that are not available in the bound Store. Empty if the warning is returned only for unavailable Products.</p>
     */

    public java.util.List<com.commercetools.api.models.agent.AgentUnresolvedProduct> getUnresolvedProducts() {
        return this.unresolvedProducts;
    }

    public void setMessage(final String message) {
        this.message = message;
    }

    public void setUnresolvedProducts(
            final com.commercetools.api.models.agent.AgentUnresolvedProduct... unresolvedProducts) {
        this.unresolvedProducts = new ArrayList<>(Arrays.asList(unresolvedProducts));
    }

    public void setUnresolvedProducts(
            final java.util.List<com.commercetools.api.models.agent.AgentUnresolvedProduct> unresolvedProducts) {
        this.unresolvedProducts = unresolvedProducts;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        AgentProductsNotFoundWarningImpl that = (AgentProductsNotFoundWarningImpl) o;

        return new EqualsBuilder().append(code, that.code)
                .append(message, that.message)
                .append(unresolvedProducts, that.unresolvedProducts)
                .append(code, that.code)
                .append(message, that.message)
                .append(unresolvedProducts, that.unresolvedProducts)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(code).append(message).append(unresolvedProducts).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("code", code)
                .append("message", message)
                .append("unresolvedProducts", unresolvedProducts)
                .build();
    }

    @Override
    public AgentProductsNotFoundWarning copyDeep() {
        return AgentProductsNotFoundWarning.deepCopy(this);
    }
}
