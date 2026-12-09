
package com.commercetools.api.models.agent;

import java.util.*;

import javax.annotation.Nullable;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * AgentUnresolvedProductBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     AgentUnresolvedProduct agentUnresolvedProduct = AgentUnresolvedProduct.builder()
 *             .product("{product}")
 *             .plusIdentifiers(identifiersBuilder -> identifiersBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class AgentUnresolvedProductBuilder implements Builder<AgentUnresolvedProduct> {

    private String product;

    private java.util.List<String> identifiers;

    @Nullable
    private com.commercetools.api.models.agent.AgentUnresolvedProductReason reason;

    /**
     *  <p>The requested Product, as it appeared in the input.</p>
     * @param product value to be set
     * @return Builder
     */

    public AgentUnresolvedProductBuilder product(final String product) {
        this.product = product;
        return this;
    }

    /**
     *  <p>Identifiers associated with the requested Product. The array can be empty.</p>
     *  <p>If <code>reason</code> is set, Intake skipped the line without searching, and the array contains the SKU of the line, if it has one. Otherwise, Intake sends each identifier to Product Search as free text without classifying it, or uses the search term if no identifier is available.</p>
     * @param identifiers value to be set
     * @return Builder
     */

    public AgentUnresolvedProductBuilder identifiers(final String... identifiers) {
        this.identifiers = new ArrayList<>(Arrays.asList(identifiers));
        return this;
    }

    /**
     *  <p>Identifiers associated with the requested Product. The array can be empty.</p>
     *  <p>If <code>reason</code> is set, Intake skipped the line without searching, and the array contains the SKU of the line, if it has one. Otherwise, Intake sends each identifier to Product Search as free text without classifying it, or uses the search term if no identifier is available.</p>
     * @param identifiers value to be set
     * @return Builder
     */

    public AgentUnresolvedProductBuilder identifiers(final java.util.List<String> identifiers) {
        this.identifiers = identifiers;
        return this;
    }

    /**
     *  <p>Identifiers associated with the requested Product. The array can be empty.</p>
     *  <p>If <code>reason</code> is set, Intake skipped the line without searching, and the array contains the SKU of the line, if it has one. Otherwise, Intake sends each identifier to Product Search as free text without classifying it, or uses the search term if no identifier is available.</p>
     * @param identifiers value to be set
     * @return Builder
     */

    public AgentUnresolvedProductBuilder plusIdentifiers(final String... identifiers) {
        if (this.identifiers == null) {
            this.identifiers = new ArrayList<>();
        }
        this.identifiers.addAll(Arrays.asList(identifiers));
        return this;
    }

    /**
     *  <p>Reason why Intake skipped the line before searching. Omitted if Intake searched for the Product.</p>
     * @param reason value to be set
     * @return Builder
     */

    public AgentUnresolvedProductBuilder reason(
            @Nullable final com.commercetools.api.models.agent.AgentUnresolvedProductReason reason) {
        this.reason = reason;
        return this;
    }

    /**
     *  <p>The requested Product, as it appeared in the input.</p>
     * @return product
     */

    public String getProduct() {
        return this.product;
    }

    /**
     *  <p>Identifiers associated with the requested Product. The array can be empty.</p>
     *  <p>If <code>reason</code> is set, Intake skipped the line without searching, and the array contains the SKU of the line, if it has one. Otherwise, Intake sends each identifier to Product Search as free text without classifying it, or uses the search term if no identifier is available.</p>
     * @return identifiers
     */

    public java.util.List<String> getIdentifiers() {
        return this.identifiers;
    }

    /**
     *  <p>Reason why Intake skipped the line before searching. Omitted if Intake searched for the Product.</p>
     * @return reason
     */

    @Nullable
    public com.commercetools.api.models.agent.AgentUnresolvedProductReason getReason() {
        return this.reason;
    }

    /**
     * builds AgentUnresolvedProduct with checking for non-null required values
     * @return AgentUnresolvedProduct
     */
    public AgentUnresolvedProduct build() {
        Objects.requireNonNull(product, AgentUnresolvedProduct.class + ": product is missing");
        Objects.requireNonNull(identifiers, AgentUnresolvedProduct.class + ": identifiers is missing");
        return new AgentUnresolvedProductImpl(product, identifiers, reason);
    }

    /**
     * builds AgentUnresolvedProduct without checking for non-null required values
     * @return AgentUnresolvedProduct
     */
    public AgentUnresolvedProduct buildUnchecked() {
        return new AgentUnresolvedProductImpl(product, identifiers, reason);
    }

    /**
     * factory method for an instance of AgentUnresolvedProductBuilder
     * @return builder
     */
    public static AgentUnresolvedProductBuilder of() {
        return new AgentUnresolvedProductBuilder();
    }

    /**
     * create builder for AgentUnresolvedProduct instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static AgentUnresolvedProductBuilder of(final AgentUnresolvedProduct template) {
        AgentUnresolvedProductBuilder builder = new AgentUnresolvedProductBuilder();
        builder.product = template.getProduct();
        builder.identifiers = template.getIdentifiers();
        builder.reason = template.getReason();
        return builder;
    }

}
