
package com.commercetools.api.models.agent;

import java.time.*;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonAnySetter;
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
 *  <p>Returned by a <span>/responses</span> request when none of the requested products could be matched to the catalog.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class AgentProductsNotFoundErrorImpl implements AgentProductsNotFoundError, ModelBase {

    private String code;

    private String message;

    private Map<String, java.lang.Object> values;

    private java.util.List<com.commercetools.api.models.agent.AgentUnresolvedProduct> unresolvedProducts;

    /**
     * create instance with all properties
     */
    @JsonCreator
    AgentProductsNotFoundErrorImpl(@JsonProperty("message") final String message,
            @JsonAnySetter @JsonProperty("values") final Map<String, java.lang.Object> values,
            @JsonProperty("unresolvedProducts") final java.util.List<com.commercetools.api.models.agent.AgentUnresolvedProduct> unresolvedProducts) {
        this.message = message;
        this.values = values;
        this.unresolvedProducts = unresolvedProducts;
        this.code = PRODUCTS_NOT_FOUND;
    }

    /**
     * create empty instance
     */
    public AgentProductsNotFoundErrorImpl() {
        this.code = PRODUCTS_NOT_FOUND;
    }

    /**
     *
     */

    public String getCode() {
        return this.code;
    }

    /**
     *  <p>Plain text description of the error.</p>
     */

    public String getMessage() {
        return this.message;
    }

    /**
     *  <p>Error-specific additional fields.</p>
     */

    public Map<String, java.lang.Object> values() {
        return values;
    }

    /**
     *  <p>Products that Intake could not match or skipped, with their identifiers. Empty if the source list had no lines.</p>
     */

    public java.util.List<com.commercetools.api.models.agent.AgentUnresolvedProduct> getUnresolvedProducts() {
        return this.unresolvedProducts;
    }

    public void setMessage(final String message) {
        this.message = message;
    }

    public void setValue(String key, java.lang.Object value) {
        if (values == null) {
            values = new HashMap<>();
        }
        values.put(key, value);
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

        AgentProductsNotFoundErrorImpl that = (AgentProductsNotFoundErrorImpl) o;

        return new EqualsBuilder().append(code, that.code)
                .append(message, that.message)
                .append(values, that.values)
                .append(unresolvedProducts, that.unresolvedProducts)
                .append(code, that.code)
                .append(message, that.message)
                .append(values, that.values)
                .append(unresolvedProducts, that.unresolvedProducts)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(code)
                .append(message)
                .append(values)
                .append(unresolvedProducts)
                .toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("code", code)
                .append("message", message)
                .append("values", values)
                .append("unresolvedProducts", unresolvedProducts)
                .build();
    }

    @Override
    public AgentProductsNotFoundError copyDeep() {
        return AgentProductsNotFoundError.deepCopy(this);
    }
}
