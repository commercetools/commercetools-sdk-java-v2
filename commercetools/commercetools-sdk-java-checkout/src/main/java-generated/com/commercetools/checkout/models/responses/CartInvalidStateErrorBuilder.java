
package com.commercetools.checkout.models.responses;

import java.util.*;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * CartInvalidStateErrorBuilder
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
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class CartInvalidStateErrorBuilder implements Builder<CartInvalidStateError> {

    private String severity;

    private String message;

    private String correlationId;

    private java.lang.Object payload;

    /**
     *  <p>`error`</p>
     * @param severity value to be set
     * @return Builder
     */

    public CartInvalidStateErrorBuilder severity(final String severity) {
        this.severity = severity;
        return this;
    }

    /**
     *  <p>Cart <code>{cartId}</code> is in invalid state.</p>
     * @param message value to be set
     * @return Builder
     */

    public CartInvalidStateErrorBuilder message(final String message) {
        this.message = message;
        return this;
    }

    /**
     *  <p>Unique identifier of the event.</p>
     * @param correlationId value to be set
     * @return Builder
     */

    public CartInvalidStateErrorBuilder correlationId(final String correlationId) {
        this.correlationId = correlationId;
        return this;
    }

    /**
     *  <p>Contains the <code>cart</code> object with the <code>id</code> and <code>state</code> properties. The <code>state</code> property contains the <a href="https://docs.commercetools.com/apis/ctp:api:type:CartState" rel="nofollow">CartState</a> of the Cart.</p>
     * @param payload value to be set
     * @return Builder
     */

    public CartInvalidStateErrorBuilder payload(final java.lang.Object payload) {
        this.payload = payload;
        return this;
    }

    /**
     *  <p>`error`</p>
     * @return severity
     */

    public String getSeverity() {
        return this.severity;
    }

    /**
     *  <p>Cart <code>{cartId}</code> is in invalid state.</p>
     * @return message
     */

    public String getMessage() {
        return this.message;
    }

    /**
     *  <p>Unique identifier of the event.</p>
     * @return correlationId
     */

    public String getCorrelationId() {
        return this.correlationId;
    }

    /**
     *  <p>Contains the <code>cart</code> object with the <code>id</code> and <code>state</code> properties. The <code>state</code> property contains the <a href="https://docs.commercetools.com/apis/ctp:api:type:CartState" rel="nofollow">CartState</a> of the Cart.</p>
     * @return payload
     */

    public java.lang.Object getPayload() {
        return this.payload;
    }

    /**
     * builds CartInvalidStateError with checking for non-null required values
     * @return CartInvalidStateError
     */
    public CartInvalidStateError build() {
        Objects.requireNonNull(severity, CartInvalidStateError.class + ": severity is missing");
        Objects.requireNonNull(message, CartInvalidStateError.class + ": message is missing");
        Objects.requireNonNull(correlationId, CartInvalidStateError.class + ": correlationId is missing");
        Objects.requireNonNull(payload, CartInvalidStateError.class + ": payload is missing");
        return new CartInvalidStateErrorImpl(severity, message, correlationId, payload);
    }

    /**
     * builds CartInvalidStateError without checking for non-null required values
     * @return CartInvalidStateError
     */
    public CartInvalidStateError buildUnchecked() {
        return new CartInvalidStateErrorImpl(severity, message, correlationId, payload);
    }

    /**
     * factory method for an instance of CartInvalidStateErrorBuilder
     * @return builder
     */
    public static CartInvalidStateErrorBuilder of() {
        return new CartInvalidStateErrorBuilder();
    }

    /**
     * create builder for CartInvalidStateError instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static CartInvalidStateErrorBuilder of(final CartInvalidStateError template) {
        CartInvalidStateErrorBuilder builder = new CartInvalidStateErrorBuilder();
        builder.severity = template.getSeverity();
        builder.message = template.getMessage();
        builder.correlationId = template.getCorrelationId();
        builder.payload = template.getPayload();
        return builder;
    }

}
