
package com.commercetools.api.models.agent;

import java.time.*;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.annotation.Nullable;

import com.commercetools.api.models.error.ErrorObject;
import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>Returned by a <span>/responses</span> request when requested Products are not available in the bound Store. No entity is created.</p>
 *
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
@io.vrap.rmf.base.client.utils.json.SubType("ProductsNotAvailable")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = AgentProductsNotAvailableErrorImpl.class)
public interface AgentProductsNotAvailableError extends ErrorObject {

    /**
     * discriminator value for AgentProductsNotAvailableError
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
     *  <p>Plain text description of the error.</p>
     * @return message
     */
    @NotNull
    @JsonProperty("message")
    public String getMessage();

    /**
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU. Empty if commercetools does not name the SKU.</p>
     * @return unavailableProducts
     */
    @NotNull
    @Valid
    @JsonProperty("unavailableProducts")
    public List<AgentUnavailableProduct> getUnavailableProducts();

    /**
     *  <p>Plain text description of the error.</p>
     * @param message value to be set
     */

    public void setMessage(final String message);

    /**
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU. Empty if commercetools does not name the SKU.</p>
     * @param unavailableProducts values to be set
     */

    @JsonIgnore
    public void setUnavailableProducts(final AgentUnavailableProduct... unavailableProducts);

    /**
     *  <p>SKUs that are not available in the bound Store, with the requested Products that resolved to each SKU. Empty if commercetools does not name the SKU.</p>
     * @param unavailableProducts values to be set
     */

    public void setUnavailableProducts(final List<AgentUnavailableProduct> unavailableProducts);

    /**
     * factory method
     * @return instance of AgentProductsNotAvailableError
     */
    public static AgentProductsNotAvailableError of() {
        return new AgentProductsNotAvailableErrorImpl();
    }

    /**
     * factory method to create a shallow copy AgentProductsNotAvailableError
     * @param template instance to be copied
     * @return copy instance
     */
    public static AgentProductsNotAvailableError of(final AgentProductsNotAvailableError template) {
        AgentProductsNotAvailableErrorImpl instance = new AgentProductsNotAvailableErrorImpl();
        instance.setMessage(template.getMessage());
        Optional.ofNullable(template.values()).ifPresent(t -> t.forEach(instance::setValue));
        instance.setUnavailableProducts(template.getUnavailableProducts());
        return instance;
    }

    public AgentProductsNotAvailableError copyDeep();

    /**
     * factory method to create a deep copy of AgentProductsNotAvailableError
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static AgentProductsNotAvailableError deepCopy(@Nullable final AgentProductsNotAvailableError template) {
        if (template == null) {
            return null;
        }
        AgentProductsNotAvailableErrorImpl instance = new AgentProductsNotAvailableErrorImpl();
        instance.setMessage(template.getMessage());
        Optional.ofNullable(template.values()).ifPresent(t -> t.forEach(instance::setValue));
        instance.setUnavailableProducts(Optional.ofNullable(template.getUnavailableProducts())
                .map(t -> t.stream()
                        .map(com.commercetools.api.models.agent.AgentUnavailableProduct::deepCopy)
                        .collect(Collectors.toList()))
                .orElse(null));
        return instance;
    }

    /**
     * builder factory method for AgentProductsNotAvailableError
     * @return builder
     */
    public static AgentProductsNotAvailableErrorBuilder builder() {
        return AgentProductsNotAvailableErrorBuilder.of();
    }

    /**
     * create builder for AgentProductsNotAvailableError instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static AgentProductsNotAvailableErrorBuilder builder(final AgentProductsNotAvailableError template) {
        return AgentProductsNotAvailableErrorBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withAgentProductsNotAvailableError(Function<AgentProductsNotAvailableError, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<AgentProductsNotAvailableError> typeReference() {
        return new tools.jackson.core.type.TypeReference<AgentProductsNotAvailableError>() {
            @Override
            public String toString() {
                return "TypeReference<AgentProductsNotAvailableError>";
            }
        };
    }
}
