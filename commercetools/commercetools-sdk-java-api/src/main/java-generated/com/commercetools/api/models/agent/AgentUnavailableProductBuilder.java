
package com.commercetools.api.models.agent;

import java.util.*;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * AgentUnavailableProductBuilder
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
public class AgentUnavailableProductBuilder implements Builder<AgentUnavailableProduct> {

    private String sku;

    private java.util.List<String> products;

    /**
     *  <p>SKU that is not available in the bound Store.</p>
     * @param sku value to be set
     * @return Builder
     */

    public AgentUnavailableProductBuilder sku(final String sku) {
        this.sku = sku;
        return this;
    }

    /**
     *  <p>Requested Products that resolved to the SKU, as they appeared in the input.</p>
     * @param products value to be set
     * @return Builder
     */

    public AgentUnavailableProductBuilder products(final String... products) {
        this.products = new ArrayList<>(Arrays.asList(products));
        return this;
    }

    /**
     *  <p>Requested Products that resolved to the SKU, as they appeared in the input.</p>
     * @param products value to be set
     * @return Builder
     */

    public AgentUnavailableProductBuilder products(final java.util.List<String> products) {
        this.products = products;
        return this;
    }

    /**
     *  <p>Requested Products that resolved to the SKU, as they appeared in the input.</p>
     * @param products value to be set
     * @return Builder
     */

    public AgentUnavailableProductBuilder plusProducts(final String... products) {
        if (this.products == null) {
            this.products = new ArrayList<>();
        }
        this.products.addAll(Arrays.asList(products));
        return this;
    }

    /**
     *  <p>SKU that is not available in the bound Store.</p>
     * @return sku
     */

    public String getSku() {
        return this.sku;
    }

    /**
     *  <p>Requested Products that resolved to the SKU, as they appeared in the input.</p>
     * @return products
     */

    public java.util.List<String> getProducts() {
        return this.products;
    }

    /**
     * builds AgentUnavailableProduct with checking for non-null required values
     * @return AgentUnavailableProduct
     */
    public AgentUnavailableProduct build() {
        Objects.requireNonNull(sku, AgentUnavailableProduct.class + ": sku is missing");
        Objects.requireNonNull(products, AgentUnavailableProduct.class + ": products is missing");
        return new AgentUnavailableProductImpl(sku, products);
    }

    /**
     * builds AgentUnavailableProduct without checking for non-null required values
     * @return AgentUnavailableProduct
     */
    public AgentUnavailableProduct buildUnchecked() {
        return new AgentUnavailableProductImpl(sku, products);
    }

    /**
     * factory method for an instance of AgentUnavailableProductBuilder
     * @return builder
     */
    public static AgentUnavailableProductBuilder of() {
        return new AgentUnavailableProductBuilder();
    }

    /**
     * create builder for AgentUnavailableProduct instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static AgentUnavailableProductBuilder of(final AgentUnavailableProduct template) {
        AgentUnavailableProductBuilder builder = new AgentUnavailableProductBuilder();
        builder.sku = template.getSku();
        builder.products = template.getProducts();
        return builder;
    }

}
