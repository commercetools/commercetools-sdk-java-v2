
package com.commercetools.api.models.agent;

import java.util.*;
import java.util.function.Function;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * AgentProductsNotAvailableWarningBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     AgentProductsNotAvailableWarning agentProductsNotAvailableWarning = AgentProductsNotAvailableWarning.builder()
 *             .message("{message}")
 *             .plusUnavailableProducts(unavailableProductsBuilder -> unavailableProductsBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class AgentProductsNotAvailableWarningBuilder implements Builder<AgentProductsNotAvailableWarning> {

    private String message;

    private java.util.List<com.commercetools.api.models.agent.AgentUnavailableProduct> unavailableProducts;

    /**
     *  <p>Plain text description of the omitted Products.</p>
     * @param message value to be set
     * @return Builder
     */

    public AgentProductsNotAvailableWarningBuilder message(final String message) {
        this.message = message;
        return this;
    }

    /**
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU.</p>
     * @param unavailableProducts value to be set
     * @return Builder
     */

    public AgentProductsNotAvailableWarningBuilder unavailableProducts(
            final com.commercetools.api.models.agent.AgentUnavailableProduct... unavailableProducts) {
        this.unavailableProducts = new ArrayList<>(Arrays.asList(unavailableProducts));
        return this;
    }

    /**
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU.</p>
     * @param unavailableProducts value to be set
     * @return Builder
     */

    public AgentProductsNotAvailableWarningBuilder unavailableProducts(
            final java.util.List<com.commercetools.api.models.agent.AgentUnavailableProduct> unavailableProducts) {
        this.unavailableProducts = unavailableProducts;
        return this;
    }

    /**
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU.</p>
     * @param unavailableProducts value to be set
     * @return Builder
     */

    public AgentProductsNotAvailableWarningBuilder plusUnavailableProducts(
            final com.commercetools.api.models.agent.AgentUnavailableProduct... unavailableProducts) {
        if (this.unavailableProducts == null) {
            this.unavailableProducts = new ArrayList<>();
        }
        this.unavailableProducts.addAll(Arrays.asList(unavailableProducts));
        return this;
    }

    /**
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU.</p>
     * @param builder function to build the unavailableProducts value
     * @return Builder
     */

    public AgentProductsNotAvailableWarningBuilder plusUnavailableProducts(
            Function<com.commercetools.api.models.agent.AgentUnavailableProductBuilder, com.commercetools.api.models.agent.AgentUnavailableProductBuilder> builder) {
        if (this.unavailableProducts == null) {
            this.unavailableProducts = new ArrayList<>();
        }
        this.unavailableProducts
                .add(builder.apply(com.commercetools.api.models.agent.AgentUnavailableProductBuilder.of()).build());
        return this;
    }

    /**
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU.</p>
     * @param builder function to build the unavailableProducts value
     * @return Builder
     */

    public AgentProductsNotAvailableWarningBuilder withUnavailableProducts(
            Function<com.commercetools.api.models.agent.AgentUnavailableProductBuilder, com.commercetools.api.models.agent.AgentUnavailableProductBuilder> builder) {
        this.unavailableProducts = new ArrayList<>();
        this.unavailableProducts
                .add(builder.apply(com.commercetools.api.models.agent.AgentUnavailableProductBuilder.of()).build());
        return this;
    }

    /**
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU.</p>
     * @param builder function to build the unavailableProducts value
     * @return Builder
     */

    public AgentProductsNotAvailableWarningBuilder addUnavailableProducts(
            Function<com.commercetools.api.models.agent.AgentUnavailableProductBuilder, com.commercetools.api.models.agent.AgentUnavailableProduct> builder) {
        return plusUnavailableProducts(
            builder.apply(com.commercetools.api.models.agent.AgentUnavailableProductBuilder.of()));
    }

    /**
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU.</p>
     * @param builder function to build the unavailableProducts value
     * @return Builder
     */

    public AgentProductsNotAvailableWarningBuilder setUnavailableProducts(
            Function<com.commercetools.api.models.agent.AgentUnavailableProductBuilder, com.commercetools.api.models.agent.AgentUnavailableProduct> builder) {
        return unavailableProducts(
            builder.apply(com.commercetools.api.models.agent.AgentUnavailableProductBuilder.of()));
    }

    /**
     *  <p>Plain text description of the omitted Products.</p>
     * @return message
     */

    public String getMessage() {
        return this.message;
    }

    /**
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU.</p>
     * @return unavailableProducts
     */

    public java.util.List<com.commercetools.api.models.agent.AgentUnavailableProduct> getUnavailableProducts() {
        return this.unavailableProducts;
    }

    /**
     * builds AgentProductsNotAvailableWarning with checking for non-null required values
     * @return AgentProductsNotAvailableWarning
     */
    public AgentProductsNotAvailableWarning build() {
        Objects.requireNonNull(message, AgentProductsNotAvailableWarning.class + ": message is missing");
        Objects.requireNonNull(unavailableProducts,
            AgentProductsNotAvailableWarning.class + ": unavailableProducts is missing");
        return new AgentProductsNotAvailableWarningImpl(message, unavailableProducts);
    }

    /**
     * builds AgentProductsNotAvailableWarning without checking for non-null required values
     * @return AgentProductsNotAvailableWarning
     */
    public AgentProductsNotAvailableWarning buildUnchecked() {
        return new AgentProductsNotAvailableWarningImpl(message, unavailableProducts);
    }

    /**
     * factory method for an instance of AgentProductsNotAvailableWarningBuilder
     * @return builder
     */
    public static AgentProductsNotAvailableWarningBuilder of() {
        return new AgentProductsNotAvailableWarningBuilder();
    }

    /**
     * create builder for AgentProductsNotAvailableWarning instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static AgentProductsNotAvailableWarningBuilder of(final AgentProductsNotAvailableWarning template) {
        AgentProductsNotAvailableWarningBuilder builder = new AgentProductsNotAvailableWarningBuilder();
        builder.message = template.getMessage();
        builder.unavailableProducts = template.getUnavailableProducts();
        return builder;
    }

}
