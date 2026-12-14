
package com.commercetools.api.models.agent;

import java.time.*;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.annotation.Nullable;

import com.commercetools.api.models.warning.WarningObject;
import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>Returned when one or more Products referenced in an Intake <span>API request</span> could not be matched to the catalog. The omitted Products are excluded from the created entity.</p>
 *  <p>Until the <code>products</code> field is removed, this warning is also returned when all Products resolve but some are not available in the bound Store. In this case, <code>unresolvedProducts</code> is empty. For details about the unavailable Products, see <a href="https://docs.commercetools.com/apis/ctp:api:type:AgentProductsNotAvailableWarning" rel="nofollow">AgentProductsNotAvailableWarning</a>.</p>
 *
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
@io.vrap.rmf.base.client.utils.json.SubType("ProductsNotFound")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = AgentProductsNotFoundWarningImpl.class)
public interface AgentProductsNotFoundWarning extends WarningObject {

    /**
     * discriminator value for AgentProductsNotFoundWarning
     */
    String PRODUCTS_NOT_FOUND = "ProductsNotFound";

    /**
     *
     * @return code
     */
    @NotNull
    @JsonProperty("code")
    public String getCode();

    /**
     *  <p>Plain text description of the omitted Products.</p>
     * @return message
     */
    @NotNull
    @JsonProperty("message")
    public String getMessage();

    /**
     *  <p>Products that Intake could not match or skipped, with their identifiers. Doesn't include Products that are not available in the bound Store. Empty if the warning is returned only for unavailable Products.</p>
     * @return unresolvedProducts
     */
    @NotNull
    @Valid
    @JsonProperty("unresolvedProducts")
    public List<AgentUnresolvedProduct> getUnresolvedProducts();

    /**
     *  <p>Plain text description of the omitted Products.</p>
     * @param message value to be set
     */

    public void setMessage(final String message);

    /**
     *  <p>Products that Intake could not match or skipped, with their identifiers. Doesn't include Products that are not available in the bound Store. Empty if the warning is returned only for unavailable Products.</p>
     * @param unresolvedProducts values to be set
     */

    @JsonIgnore
    public void setUnresolvedProducts(final AgentUnresolvedProduct... unresolvedProducts);

    /**
     *  <p>Products that Intake could not match or skipped, with their identifiers. Doesn't include Products that are not available in the bound Store. Empty if the warning is returned only for unavailable Products.</p>
     * @param unresolvedProducts values to be set
     */

    public void setUnresolvedProducts(final List<AgentUnresolvedProduct> unresolvedProducts);

    /**
     * factory method
     * @return instance of AgentProductsNotFoundWarning
     */
    public static AgentProductsNotFoundWarning of() {
        return new AgentProductsNotFoundWarningImpl();
    }

    /**
     * factory method to create a shallow copy AgentProductsNotFoundWarning
     * @param template instance to be copied
     * @return copy instance
     */
    public static AgentProductsNotFoundWarning of(final AgentProductsNotFoundWarning template) {
        AgentProductsNotFoundWarningImpl instance = new AgentProductsNotFoundWarningImpl();
        instance.setMessage(template.getMessage());
        instance.setUnresolvedProducts(template.getUnresolvedProducts());
        return instance;
    }

    public AgentProductsNotFoundWarning copyDeep();

    /**
     * factory method to create a deep copy of AgentProductsNotFoundWarning
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static AgentProductsNotFoundWarning deepCopy(@Nullable final AgentProductsNotFoundWarning template) {
        if (template == null) {
            return null;
        }
        AgentProductsNotFoundWarningImpl instance = new AgentProductsNotFoundWarningImpl();
        instance.setMessage(template.getMessage());
        instance.setUnresolvedProducts(Optional.ofNullable(template.getUnresolvedProducts())
                .map(t -> t.stream()
                        .map(com.commercetools.api.models.agent.AgentUnresolvedProduct::deepCopy)
                        .collect(Collectors.toList()))
                .orElse(null));
        return instance;
    }

    /**
     * builder factory method for AgentProductsNotFoundWarning
     * @return builder
     */
    public static AgentProductsNotFoundWarningBuilder builder() {
        return AgentProductsNotFoundWarningBuilder.of();
    }

    /**
     * create builder for AgentProductsNotFoundWarning instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static AgentProductsNotFoundWarningBuilder builder(final AgentProductsNotFoundWarning template) {
        return AgentProductsNotFoundWarningBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withAgentProductsNotFoundWarning(Function<AgentProductsNotFoundWarning, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<AgentProductsNotFoundWarning> typeReference() {
        return new tools.jackson.core.type.TypeReference<AgentProductsNotFoundWarning>() {
            @Override
            public String toString() {
                return "TypeReference<AgentProductsNotFoundWarning>";
            }
        };
    }
}
