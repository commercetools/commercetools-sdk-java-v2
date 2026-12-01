
package com.commercetools.checkout.models.responses;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>Generated when the <a href="https://docs.commercetools.com/apis/ctp:api:type:Cart" rel="nofollow">Cart</a> for the current checkout isn't in the <code>Active</code> state, for example, when the Cart is already ordered or merged.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     CartInvalidStateError cartInvalidStateError = CartInvalidStateError.builder()
 *             .severity("{severity}")
 *             .message("{message}")
 *             .correlationId("{correlationId}")
 *             .payload(payloadBuilder -> payloadBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("cart_invalid_state")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = CartInvalidStateErrorImpl.class)
public interface CartInvalidStateError extends ResponseMessage {

    /**
     * discriminator value for CartInvalidStateError
     */
    String CART_INVALID_STATE = "cart_invalid_state";

    /**
     *
     * @return code
     */
    @NotNull
    @JsonProperty("code")
    public String getCode();

    /**
     *  <p>`error`</p>
     * @return severity
     */
    @NotNull
    @JsonProperty("severity")
    public String getSeverity();

    /**
     *  <p>Cart <code>{cartId}</code> is in invalid state.</p>
     * @return message
     */
    @NotNull
    @JsonProperty("message")
    public String getMessage();

    /**
     *  <p>Unique identifier of the event.</p>
     * @return correlationId
     */
    @NotNull
    @JsonProperty("correlationId")
    public String getCorrelationId();

    /**
     *  <p>Contains the <code>cart</code> object with the <code>id</code> and <code>state</code> properties. The <code>state</code> property contains the <a href="https://docs.commercetools.com/apis/ctp:api:type:CartState" rel="nofollow">CartState</a> of the Cart.</p>
     * @return payload
     */
    @NotNull
    @Valid
    @JsonProperty("payload")
    public Object getPayload();

    /**
     *  <p>`error`</p>
     * @param severity value to be set
     */

    public void setSeverity(final String severity);

    /**
     *  <p>Cart <code>{cartId}</code> is in invalid state.</p>
     * @param message value to be set
     */

    public void setMessage(final String message);

    /**
     *  <p>Unique identifier of the event.</p>
     * @param correlationId value to be set
     */

    public void setCorrelationId(final String correlationId);

    /**
     *  <p>Contains the <code>cart</code> object with the <code>id</code> and <code>state</code> properties. The <code>state</code> property contains the <a href="https://docs.commercetools.com/apis/ctp:api:type:CartState" rel="nofollow">CartState</a> of the Cart.</p>
     * @param payload value to be set
     */

    public void setPayload(final Object payload);

    /**
     * factory method
     * @return instance of CartInvalidStateError
     */
    public static CartInvalidStateError of() {
        return new CartInvalidStateErrorImpl();
    }

    /**
     * factory method to create a shallow copy CartInvalidStateError
     * @param template instance to be copied
     * @return copy instance
     */
    public static CartInvalidStateError of(final CartInvalidStateError template) {
        CartInvalidStateErrorImpl instance = new CartInvalidStateErrorImpl();
        instance.setSeverity(template.getSeverity());
        instance.setMessage(template.getMessage());
        instance.setCorrelationId(template.getCorrelationId());
        instance.setPayload(template.getPayload());
        return instance;
    }

    public CartInvalidStateError copyDeep();

    /**
     * factory method to create a deep copy of CartInvalidStateError
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static CartInvalidStateError deepCopy(@Nullable final CartInvalidStateError template) {
        if (template == null) {
            return null;
        }
        CartInvalidStateErrorImpl instance = new CartInvalidStateErrorImpl();
        instance.setSeverity(template.getSeverity());
        instance.setMessage(template.getMessage());
        instance.setCorrelationId(template.getCorrelationId());
        instance.setPayload(template.getPayload());
        return instance;
    }

    /**
     * builder factory method for CartInvalidStateError
     * @return builder
     */
    public static CartInvalidStateErrorBuilder builder() {
        return CartInvalidStateErrorBuilder.of();
    }

    /**
     * create builder for CartInvalidStateError instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static CartInvalidStateErrorBuilder builder(final CartInvalidStateError template) {
        return CartInvalidStateErrorBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withCartInvalidStateError(Function<CartInvalidStateError, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<CartInvalidStateError> typeReference() {
        return new tools.jackson.core.type.TypeReference<CartInvalidStateError>() {
            @Override
            public String toString() {
                return "TypeReference<CartInvalidStateError>";
            }
        };
    }
}
