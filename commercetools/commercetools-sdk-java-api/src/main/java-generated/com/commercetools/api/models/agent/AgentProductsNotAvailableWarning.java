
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
 *  <p>Returned when Intake creates a <a href="https://docs.commercetools.com/apis/ctp:api:type:ShoppingList" rel="nofollow">ShoppingList</a> without some of the requested Products because they are not available in the bound Store. The omitted Products are excluded from the created ShoppingList.</p>
 *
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
@io.vrap.rmf.base.client.utils.json.SubType("ProductsNotAvailable")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = AgentProductsNotAvailableWarningImpl.class)
public interface AgentProductsNotAvailableWarning extends WarningObject {

    /**
     * discriminator value for AgentProductsNotAvailableWarning
     */
    String PRODUCTS_NOT_AVAILABLE = "ProductsNotAvailable";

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
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU.</p>
     * @return unavailableProducts
     */
    @NotNull
    @Valid
    @JsonProperty("unavailableProducts")
    public List<AgentUnavailableProduct> getUnavailableProducts();

    /**
     *  <p>Plain text description of the omitted Products.</p>
     * @param message value to be set
     */

    public void setMessage(final String message);

    /**
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU.</p>
     * @param unavailableProducts values to be set
     */

    @JsonIgnore
    public void setUnavailableProducts(final AgentUnavailableProduct... unavailableProducts);

    /**
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU.</p>
     * @param unavailableProducts values to be set
     */

    public void setUnavailableProducts(final List<AgentUnavailableProduct> unavailableProducts);

    /**
     * factory method
     * @return instance of AgentProductsNotAvailableWarning
     */
    public static AgentProductsNotAvailableWarning of() {
        return new AgentProductsNotAvailableWarningImpl();
    }

    /**
     * factory method to create a shallow copy AgentProductsNotAvailableWarning
     * @param template instance to be copied
     * @return copy instance
     */
    public static AgentProductsNotAvailableWarning of(final AgentProductsNotAvailableWarning template) {
        AgentProductsNotAvailableWarningImpl instance = new AgentProductsNotAvailableWarningImpl();
        instance.setMessage(template.getMessage());
        instance.setUnavailableProducts(template.getUnavailableProducts());
        return instance;
    }

    public AgentProductsNotAvailableWarning copyDeep();

    /**
     * factory method to create a deep copy of AgentProductsNotAvailableWarning
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static AgentProductsNotAvailableWarning deepCopy(@Nullable final AgentProductsNotAvailableWarning template) {
        if (template == null) {
            return null;
        }
        AgentProductsNotAvailableWarningImpl instance = new AgentProductsNotAvailableWarningImpl();
        instance.setMessage(template.getMessage());
        instance.setUnavailableProducts(Optional.ofNullable(template.getUnavailableProducts())
                .map(t -> t.stream()
                        .map(com.commercetools.api.models.agent.AgentUnavailableProduct::deepCopy)
                        .collect(Collectors.toList()))
                .orElse(null));
        return instance;
    }

    /**
     * builder factory method for AgentProductsNotAvailableWarning
     * @return builder
     */
    public static AgentProductsNotAvailableWarningBuilder builder() {
        return AgentProductsNotAvailableWarningBuilder.of();
    }

    /**
     * create builder for AgentProductsNotAvailableWarning instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static AgentProductsNotAvailableWarningBuilder builder(final AgentProductsNotAvailableWarning template) {
        return AgentProductsNotAvailableWarningBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withAgentProductsNotAvailableWarning(Function<AgentProductsNotAvailableWarning, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<AgentProductsNotAvailableWarning> typeReference() {
        return new tools.jackson.core.type.TypeReference<AgentProductsNotAvailableWarning>() {
            @Override
            public String toString() {
                return "TypeReference<AgentProductsNotAvailableWarning>";
            }
        };
    }
}
