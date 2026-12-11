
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
 *  <p>Returned by a <span>/responses</span> request when requested Products are not available in the bound Store. No entity is created.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class AgentProductsNotAvailableErrorImpl implements AgentProductsNotAvailableError, ModelBase {

    private String code;

    private String message;

    private Map<String, java.lang.Object> values;

    private java.util.List<com.commercetools.api.models.agent.AgentUnavailableProduct> unavailableProducts;

    /**
     * create instance with all properties
     */
    @JsonCreator
    AgentProductsNotAvailableErrorImpl(@JsonProperty("message") final String message,
            @JsonAnySetter @JsonProperty("values") final Map<String, java.lang.Object> values,
            @JsonProperty("unavailableProducts") final java.util.List<com.commercetools.api.models.agent.AgentUnavailableProduct> unavailableProducts) {
        this.message = message;
        this.values = values;
        this.unavailableProducts = unavailableProducts;
        this.code = PRODUCTS_NOT_AVAILABLE;
    }

    /**
     * create empty instance
     */
    public AgentProductsNotAvailableErrorImpl() {
        this.code = PRODUCTS_NOT_AVAILABLE;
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
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU. Empty if commercetools does not name the SKU.</p>
     */

    public java.util.List<com.commercetools.api.models.agent.AgentUnavailableProduct> getUnavailableProducts() {
        return this.unavailableProducts;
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

        AgentProductsNotAvailableErrorImpl that = (AgentProductsNotAvailableErrorImpl) o;

        return new EqualsBuilder().append(code, that.code)
                .append(message, that.message)
                .append(values, that.values)
                .append(unavailableProducts, that.unavailableProducts)
                .append(code, that.code)
                .append(message, that.message)
                .append(values, that.values)
                .append(unavailableProducts, that.unavailableProducts)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(code)
                .append(message)
                .append(values)
                .append(unavailableProducts)
                .toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("code", code)
                .append("message", message)
                .append("values", values)
                .append("unavailableProducts", unavailableProducts)
                .build();
    }

    @Override
    public AgentProductsNotAvailableError copyDeep() {
        return AgentProductsNotAvailableError.deepCopy(this);
    }
}
