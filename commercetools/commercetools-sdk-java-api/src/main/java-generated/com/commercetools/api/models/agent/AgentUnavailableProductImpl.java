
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
 *  <p>A SKU that is not available in the bound Store, with the requested Products that resolved to it.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class AgentUnavailableProductImpl implements AgentUnavailableProduct, ModelBase {

    private String sku;

    private java.util.List<String> products;

    /**
     * create instance with all properties
     */
    @JsonCreator
    AgentUnavailableProductImpl(@JsonProperty("sku") final String sku,
            @JsonProperty("products") final java.util.List<String> products) {
        this.sku = sku;
        this.products = products;
    }

    /**
     * create empty instance
     */
    public AgentUnavailableProductImpl() {
    }

    /**
     *  <p>SKU that is not available in the bound Store.</p>
     */

    public String getSku() {
        return this.sku;
    }

    /**
     *  <p>Requested Products that resolved to the SKU, as they appeared in the input.</p>
     */

    public java.util.List<String> getProducts() {
        return this.products;
    }

    public void setSku(final String sku) {
        this.sku = sku;
    }

    public void setProducts(final String... products) {
        this.products = new ArrayList<>(Arrays.asList(products));
    }

    public void setProducts(final java.util.List<String> products) {
        this.products = products;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        AgentUnavailableProductImpl that = (AgentUnavailableProductImpl) o;

        return new EqualsBuilder().append(sku, that.sku)
                .append(products, that.products)
                .append(sku, that.sku)
                .append(products, that.products)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(sku).append(products).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("sku", sku)
                .append("products", products)
                .build();
    }

    @Override
    public AgentUnavailableProduct copyDeep() {
        return AgentUnavailableProduct.deepCopy(this);
    }
}
