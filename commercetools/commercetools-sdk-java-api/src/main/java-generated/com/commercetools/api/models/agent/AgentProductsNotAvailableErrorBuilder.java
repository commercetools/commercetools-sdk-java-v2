
package com.commercetools.api.models.agent;

import java.util.*;
import java.util.function.Function;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * AgentProductsNotAvailableErrorBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     AgentProductsNotAvailableError agentProductsNotAvailableError = AgentProductsNotAvailableError.builder()
 *             .message("{message}")
 *             .plusUnavailableProducts(unavailableProductsBuilder -> unavailableProductsBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class AgentProductsNotAvailableErrorBuilder implements Builder<AgentProductsNotAvailableError> {

    private String message;

    private Map<String, java.lang.Object> values = new HashMap<>();

    private java.util.List<com.commercetools.api.models.agent.AgentUnavailableProduct> unavailableProducts;

    /**
     *  <p>Plain text description of the error.</p>
     * @param message value to be set
     * @return Builder
     */

    public AgentProductsNotAvailableErrorBuilder message(final String message) {
        this.message = message;
        return this;
    }

    /**
     *  <p>Error-specific additional fields.</p>
     * @param values properties to be set
     * @return Builder
     */

    public AgentProductsNotAvailableErrorBuilder values(final Map<String, java.lang.Object> values) {
        this.values = values;
        return this;
    }

    /**
     *  <p>Error-specific additional fields.</p>
     * @param key property name
     * @param value property value
     * @return Builder
     */

    public AgentProductsNotAvailableErrorBuilder addValue(final String key, final java.lang.Object value) {
        if (this.values == null) {
            values = new HashMap<>();
        }
        values.put(key, value);
        return this;
    }

    /**
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU. Empty if commercetools does not name the SKU.</p>
     * @param unavailableProducts value to be set
     * @return Builder
     */

    public AgentProductsNotAvailableErrorBuilder unavailableProducts(
            final com.commercetools.api.models.agent.AgentUnavailableProduct... unavailableProducts) {
        this.unavailableProducts = new ArrayList<>(Arrays.asList(unavailableProducts));
        return this;
    }

    /**
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU. Empty if commercetools does not name the SKU.</p>
     * @param unavailableProducts value to be set
     * @return Builder
     */

    public AgentProductsNotAvailableErrorBuilder unavailableProducts(
            final java.util.List<com.commercetools.api.models.agent.AgentUnavailableProduct> unavailableProducts) {
        this.unavailableProducts = unavailableProducts;
        return this;
    }

    /**
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU. Empty if commercetools does not name the SKU.</p>
     * @param unavailableProducts value to be set
     * @return Builder
     */

    public AgentProductsNotAvailableErrorBuilder plusUnavailableProducts(
            final com.commercetools.api.models.agent.AgentUnavailableProduct... unavailableProducts) {
        if (this.unavailableProducts == null) {
            this.unavailableProducts = new ArrayList<>();
        }
        this.unavailableProducts.addAll(Arrays.asList(unavailableProducts));
        return this;
    }

    /**
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU. Empty if commercetools does not name the SKU.</p>
     * @param builder function to build the unavailableProducts value
     * @return Builder
     */

    public AgentProductsNotAvailableErrorBuilder plusUnavailableProducts(
            Function<com.commercetools.api.models.agent.AgentUnavailableProductBuilder, com.commercetools.api.models.agent.AgentUnavailableProductBuilder> builder) {
        if (this.unavailableProducts == null) {
            this.unavailableProducts = new ArrayList<>();
        }
        this.unavailableProducts
                .add(builder.apply(com.commercetools.api.models.agent.AgentUnavailableProductBuilder.of()).build());
        return this;
    }

    /**
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU. Empty if commercetools does not name the SKU.</p>
     * @param builder function to build the unavailableProducts value
     * @return Builder
     */

    public AgentProductsNotAvailableErrorBuilder withUnavailableProducts(
            Function<com.commercetools.api.models.agent.AgentUnavailableProductBuilder, com.commercetools.api.models.agent.AgentUnavailableProductBuilder> builder) {
        this.unavailableProducts = new ArrayList<>();
        this.unavailableProducts
                .add(builder.apply(com.commercetools.api.models.agent.AgentUnavailableProductBuilder.of()).build());
        return this;
    }

    /**
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU. Empty if commercetools does not name the SKU.</p>
     * @param builder function to build the unavailableProducts value
     * @return Builder
     */

    public AgentProductsNotAvailableErrorBuilder addUnavailableProducts(
            Function<com.commercetools.api.models.agent.AgentUnavailableProductBuilder, com.commercetools.api.models.agent.AgentUnavailableProduct> builder) {
        return plusUnavailableProducts(
            builder.apply(com.commercetools.api.models.agent.AgentUnavailableProductBuilder.of()));
    }

    /**
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU. Empty if commercetools does not name the SKU.</p>
     * @param builder function to build the unavailableProducts value
     * @return Builder
     */

    public AgentProductsNotAvailableErrorBuilder setUnavailableProducts(
            Function<com.commercetools.api.models.agent.AgentUnavailableProductBuilder, com.commercetools.api.models.agent.AgentUnavailableProduct> builder) {
        return unavailableProducts(
            builder.apply(com.commercetools.api.models.agent.AgentUnavailableProductBuilder.of()));
    }

    /**
     *  <p>Plain text description of the error.</p>
     * @return message
     */

    public String getMessage() {
        return this.message;
    }

    /**
     *  <p>Error-specific additional fields.</p>
     * @return pattern properties
     */

    public Map<String, java.lang.Object> getValues() {
        return this.values;
    }

    /**
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU. Empty if commercetools does not name the SKU.</p>
     * @return unavailableProducts
     */

    public java.util.List<com.commercetools.api.models.agent.AgentUnavailableProduct> getUnavailableProducts() {
        return this.unavailableProducts;
    }

    /**
     * builds AgentProductsNotAvailableError with checking for non-null required values
     * @return AgentProductsNotAvailableError
     */
    public AgentProductsNotAvailableError build() {
        Objects.requireNonNull(message, AgentProductsNotAvailableError.class + ": message is missing");
        Objects.requireNonNull(unavailableProducts,
            AgentProductsNotAvailableError.class + ": unavailableProducts is missing");
        return new AgentProductsNotAvailableErrorImpl(message, values, unavailableProducts);
    }

    /**
     * builds AgentProductsNotAvailableError without checking for non-null required values
     * @return AgentProductsNotAvailableError
     */
    public AgentProductsNotAvailableError buildUnchecked() {
        return new AgentProductsNotAvailableErrorImpl(message, values, unavailableProducts);
    }

    /**
     * factory method for an instance of AgentProductsNotAvailableErrorBuilder
     * @return builder
     */
    public static AgentProductsNotAvailableErrorBuilder of() {
        return new AgentProductsNotAvailableErrorBuilder();
    }

    /**
     * create builder for AgentProductsNotAvailableError instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static AgentProductsNotAvailableErrorBuilder of(final AgentProductsNotAvailableError template) {
        AgentProductsNotAvailableErrorBuilder builder = new AgentProductsNotAvailableErrorBuilder();
        builder.message = template.getMessage();
        builder.values = template.values();
        builder.unavailableProducts = template.getUnavailableProducts();
        return builder;
    }

}
