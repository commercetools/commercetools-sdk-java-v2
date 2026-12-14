
package com.commercetools.api.models.agent;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>A SKU that is not available in the bound Store, with the requested Products that resolved to it.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     AgentUnavailableProduct agentUnavailableProduct = AgentUnavailableProduct.builder()
 *             .sku("{sku}")
 *             .plusProducts(productsBuilder -> productsBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = AgentUnavailableProductImpl.class)
public interface AgentUnavailableProduct {

    /**
     *  <p>SKU that is not available in the bound Store.</p>
     * @return sku
     */
    @NotNull
    @JsonProperty("sku")
    public String getSku();

    /**
     *  <p>Requested Products that resolved to the SKU, as they appeared in the input.</p>
     * @return products
     */
    @NotNull
    @JsonProperty("products")
    public List<String> getProducts();

    /**
     *  <p>SKU that is not available in the bound Store.</p>
     * @param sku value to be set
     */

    public void setSku(final String sku);

    /**
     *  <p>Requested Products that resolved to the SKU, as they appeared in the input.</p>
     * @param products values to be set
     */

    @JsonIgnore
    public void setProducts(final String... products);

    /**
     *  <p>Requested Products that resolved to the SKU, as they appeared in the input.</p>
     * @param products values to be set
     */

    public void setProducts(final List<String> products);

    /**
     * factory method
     * @return instance of AgentUnavailableProduct
     */
    public static AgentUnavailableProduct of() {
        return new AgentUnavailableProductImpl();
    }

    /**
     * factory method to create a shallow copy AgentUnavailableProduct
     * @param template instance to be copied
     * @return copy instance
     */
    public static AgentUnavailableProduct of(final AgentUnavailableProduct template) {
        AgentUnavailableProductImpl instance = new AgentUnavailableProductImpl();
        instance.setSku(template.getSku());
        instance.setProducts(template.getProducts());
        return instance;
    }

    public AgentUnavailableProduct copyDeep();

    /**
     * factory method to create a deep copy of AgentUnavailableProduct
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static AgentUnavailableProduct deepCopy(@Nullable final AgentUnavailableProduct template) {
        if (template == null) {
            return null;
        }
        AgentUnavailableProductImpl instance = new AgentUnavailableProductImpl();
        instance.setSku(template.getSku());
        instance.setProducts(Optional.ofNullable(template.getProducts()).map(ArrayList::new).orElse(null));
        return instance;
    }

    /**
     * builder factory method for AgentUnavailableProduct
     * @return builder
     */
    public static AgentUnavailableProductBuilder builder() {
        return AgentUnavailableProductBuilder.of();
    }

    /**
     * create builder for AgentUnavailableProduct instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static AgentUnavailableProductBuilder builder(final AgentUnavailableProduct template) {
        return AgentUnavailableProductBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withAgentUnavailableProduct(Function<AgentUnavailableProduct, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<AgentUnavailableProduct> typeReference() {
        return new tools.jackson.core.type.TypeReference<AgentUnavailableProduct>() {
            @Override
            public String toString() {
                return "TypeReference<AgentUnavailableProduct>";
            }
        };
    }
}
