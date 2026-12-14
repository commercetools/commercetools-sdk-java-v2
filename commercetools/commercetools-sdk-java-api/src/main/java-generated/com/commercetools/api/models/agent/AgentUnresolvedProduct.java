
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
 *  <p>A requested Product that Intake omitted, with its identifiers. If <code>reason</code> is present, Intake skipped the line before searching, so the entry isn't a failed catalog search.</p>
 *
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
@JsonDeserialize(as = AgentUnresolvedProductImpl.class)
public interface AgentUnresolvedProduct {

    /**
     *  <p>The requested Product, as it appeared in the input.</p>
     * @return product
     */
    @NotNull
    @JsonProperty("product")
    public String getProduct();

    /**
     *  <p>Identifiers associated with the requested Product. The array can be empty.</p>
     *  <p>If <code>reason</code> is set, Intake skipped the line without searching, and the array contains the SKU of the line, if it has one. Otherwise, Intake sends each identifier to Product Search as free text without classifying it, or uses the search term if no identifier is available.</p>
     * @return identifiers
     */
    @NotNull
    @JsonProperty("identifiers")
    public List<String> getIdentifiers();

    /**
     *  <p>Reason why Intake skipped the line before searching. Omitted if Intake searched for the Product.</p>
     * @return reason
     */

    @JsonProperty("reason")
    public AgentUnresolvedProductReason getReason();

    /**
     *  <p>The requested Product, as it appeared in the input.</p>
     * @param product value to be set
     */

    public void setProduct(final String product);

    /**
     *  <p>Identifiers associated with the requested Product. The array can be empty.</p>
     *  <p>If <code>reason</code> is set, Intake skipped the line without searching, and the array contains the SKU of the line, if it has one. Otherwise, Intake sends each identifier to Product Search as free text without classifying it, or uses the search term if no identifier is available.</p>
     * @param identifiers values to be set
     */

    @JsonIgnore
    public void setIdentifiers(final String... identifiers);

    /**
     *  <p>Identifiers associated with the requested Product. The array can be empty.</p>
     *  <p>If <code>reason</code> is set, Intake skipped the line without searching, and the array contains the SKU of the line, if it has one. Otherwise, Intake sends each identifier to Product Search as free text without classifying it, or uses the search term if no identifier is available.</p>
     * @param identifiers values to be set
     */

    public void setIdentifiers(final List<String> identifiers);

    /**
     *  <p>Reason why Intake skipped the line before searching. Omitted if Intake searched for the Product.</p>
     * @param reason value to be set
     */

    public void setReason(final AgentUnresolvedProductReason reason);

    /**
     * factory method
     * @return instance of AgentUnresolvedProduct
     */
    public static AgentUnresolvedProduct of() {
        return new AgentUnresolvedProductImpl();
    }

    /**
     * factory method to create a shallow copy AgentUnresolvedProduct
     * @param template instance to be copied
     * @return copy instance
     */
    public static AgentUnresolvedProduct of(final AgentUnresolvedProduct template) {
        AgentUnresolvedProductImpl instance = new AgentUnresolvedProductImpl();
        instance.setProduct(template.getProduct());
        instance.setIdentifiers(template.getIdentifiers());
        instance.setReason(template.getReason());
        return instance;
    }

    public AgentUnresolvedProduct copyDeep();

    /**
     * factory method to create a deep copy of AgentUnresolvedProduct
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static AgentUnresolvedProduct deepCopy(@Nullable final AgentUnresolvedProduct template) {
        if (template == null) {
            return null;
        }
        AgentUnresolvedProductImpl instance = new AgentUnresolvedProductImpl();
        instance.setProduct(template.getProduct());
        instance.setIdentifiers(Optional.ofNullable(template.getIdentifiers()).map(ArrayList::new).orElse(null));
        instance.setReason(template.getReason());
        return instance;
    }

    /**
     * builder factory method for AgentUnresolvedProduct
     * @return builder
     */
    public static AgentUnresolvedProductBuilder builder() {
        return AgentUnresolvedProductBuilder.of();
    }

    /**
     * create builder for AgentUnresolvedProduct instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static AgentUnresolvedProductBuilder builder(final AgentUnresolvedProduct template) {
        return AgentUnresolvedProductBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withAgentUnresolvedProduct(Function<AgentUnresolvedProduct, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<AgentUnresolvedProduct> typeReference() {
        return new tools.jackson.core.type.TypeReference<AgentUnresolvedProduct>() {
            @Override
            public String toString() {
                return "TypeReference<AgentUnresolvedProduct>";
            }
        };
    }
}
