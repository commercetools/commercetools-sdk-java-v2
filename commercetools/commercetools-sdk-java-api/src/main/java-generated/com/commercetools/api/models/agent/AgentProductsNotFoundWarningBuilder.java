
package com.commercetools.api.models.agent;

import java.util.*;
import java.util.function.Function;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * AgentProductsNotFoundWarningBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     AgentProductsNotFoundWarning agentProductsNotFoundWarning = AgentProductsNotFoundWarning.builder()
 *             .message("{message}")
 *             .plusProducts(productsBuilder -> productsBuilder)
 *             .plusUnresolvedProducts(unresolvedProductsBuilder -> unresolvedProductsBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class AgentProductsNotFoundWarningBuilder implements Builder<AgentProductsNotFoundWarning> {

    private String message;

    private java.util.List<com.commercetools.api.models.agent.AgentUnresolvedProduct> unresolvedProducts;

    /**
     *  <p>Plain text description of the omitted Products.</p>
     * @param message value to be set
     * @return Builder
     */

    public AgentProductsNotFoundWarningBuilder message(final String message) {
        this.message = message;
        return this;
    }

    /**
     *  <p>Products that Intake could not match or skipped, with their identifiers. Doesn't include Products that are not available in the bound Store. Empty if the warning is returned only for unavailable Products.</p>
     * @param unresolvedProducts value to be set
     * @return Builder
     */

    public AgentProductsNotFoundWarningBuilder unresolvedProducts(
            final com.commercetools.api.models.agent.AgentUnresolvedProduct... unresolvedProducts) {
        this.unresolvedProducts = new ArrayList<>(Arrays.asList(unresolvedProducts));
        return this;
    }

    /**
     *  <p>Products that Intake could not match or skipped, with their identifiers. Doesn't include Products that are not available in the bound Store. Empty if the warning is returned only for unavailable Products.</p>
     * @param unresolvedProducts value to be set
     * @return Builder
     */

    public AgentProductsNotFoundWarningBuilder unresolvedProducts(
            final java.util.List<com.commercetools.api.models.agent.AgentUnresolvedProduct> unresolvedProducts) {
        this.unresolvedProducts = unresolvedProducts;
        return this;
    }

    /**
     *  <p>Products that Intake could not match or skipped, with their identifiers. Doesn't include Products that are not available in the bound Store. Empty if the warning is returned only for unavailable Products.</p>
     * @param unresolvedProducts value to be set
     * @return Builder
     */

    public AgentProductsNotFoundWarningBuilder plusUnresolvedProducts(
            final com.commercetools.api.models.agent.AgentUnresolvedProduct... unresolvedProducts) {
        if (this.unresolvedProducts == null) {
            this.unresolvedProducts = new ArrayList<>();
        }
        this.unresolvedProducts.addAll(Arrays.asList(unresolvedProducts));
        return this;
    }

    /**
     *  <p>Products that Intake could not match or skipped, with their identifiers. Doesn't include Products that are not available in the bound Store. Empty if the warning is returned only for unavailable Products.</p>
     * @param builder function to build the unresolvedProducts value
     * @return Builder
     */

    public AgentProductsNotFoundWarningBuilder plusUnresolvedProducts(
            Function<com.commercetools.api.models.agent.AgentUnresolvedProductBuilder, com.commercetools.api.models.agent.AgentUnresolvedProductBuilder> builder) {
        if (this.unresolvedProducts == null) {
            this.unresolvedProducts = new ArrayList<>();
        }
        this.unresolvedProducts
                .add(builder.apply(com.commercetools.api.models.agent.AgentUnresolvedProductBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Products that Intake could not match or skipped, with their identifiers. Doesn't include Products that are not available in the bound Store. Empty if the warning is returned only for unavailable Products.</p>
     * @param builder function to build the unresolvedProducts value
     * @return Builder
     */

    public AgentProductsNotFoundWarningBuilder withUnresolvedProducts(
            Function<com.commercetools.api.models.agent.AgentUnresolvedProductBuilder, com.commercetools.api.models.agent.AgentUnresolvedProductBuilder> builder) {
        this.unresolvedProducts = new ArrayList<>();
        this.unresolvedProducts
                .add(builder.apply(com.commercetools.api.models.agent.AgentUnresolvedProductBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Products that Intake could not match or skipped, with their identifiers. Doesn't include Products that are not available in the bound Store. Empty if the warning is returned only for unavailable Products.</p>
     * @param builder function to build the unresolvedProducts value
     * @return Builder
     */

    public AgentProductsNotFoundWarningBuilder addUnresolvedProducts(
            Function<com.commercetools.api.models.agent.AgentUnresolvedProductBuilder, com.commercetools.api.models.agent.AgentUnresolvedProduct> builder) {
        return plusUnresolvedProducts(
            builder.apply(com.commercetools.api.models.agent.AgentUnresolvedProductBuilder.of()));
    }

    /**
     *  <p>Products that Intake could not match or skipped, with their identifiers. Doesn't include Products that are not available in the bound Store. Empty if the warning is returned only for unavailable Products.</p>
     * @param builder function to build the unresolvedProducts value
     * @return Builder
     */

    public AgentProductsNotFoundWarningBuilder setUnresolvedProducts(
            Function<com.commercetools.api.models.agent.AgentUnresolvedProductBuilder, com.commercetools.api.models.agent.AgentUnresolvedProduct> builder) {
        return unresolvedProducts(builder.apply(com.commercetools.api.models.agent.AgentUnresolvedProductBuilder.of()));
    }

    /**
     *  <p>Plain text description of the omitted Products.</p>
     * @return message
     */

    public String getMessage() {
        return this.message;
    }

    /**
     *  <p>Products that Intake could not match or skipped, with their identifiers. Doesn't include Products that are not available in the bound Store. Empty if the warning is returned only for unavailable Products.</p>
     * @return unresolvedProducts
     */

    public java.util.List<com.commercetools.api.models.agent.AgentUnresolvedProduct> getUnresolvedProducts() {
        return this.unresolvedProducts;
    }

    /**
     * builds AgentProductsNotFoundWarning with checking for non-null required values
     * @return AgentProductsNotFoundWarning
     */
    public AgentProductsNotFoundWarning build() {
        Objects.requireNonNull(message, AgentProductsNotFoundWarning.class + ": message is missing");
        Objects.requireNonNull(unresolvedProducts,
            AgentProductsNotFoundWarning.class + ": unresolvedProducts is missing");
        return new AgentProductsNotFoundWarningImpl(message, unresolvedProducts);
    }

    /**
     * builds AgentProductsNotFoundWarning without checking for non-null required values
     * @return AgentProductsNotFoundWarning
     */
    public AgentProductsNotFoundWarning buildUnchecked() {
        return new AgentProductsNotFoundWarningImpl(message, unresolvedProducts);
    }

    /**
     * factory method for an instance of AgentProductsNotFoundWarningBuilder
     * @return builder
     */
    public static AgentProductsNotFoundWarningBuilder of() {
        return new AgentProductsNotFoundWarningBuilder();
    }

    /**
     * create builder for AgentProductsNotFoundWarning instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static AgentProductsNotFoundWarningBuilder of(final AgentProductsNotFoundWarning template) {
        AgentProductsNotFoundWarningBuilder builder = new AgentProductsNotFoundWarningBuilder();
        builder.message = template.getMessage();
        builder.unresolvedProducts = template.getUnresolvedProducts();
        return builder;
    }

}
