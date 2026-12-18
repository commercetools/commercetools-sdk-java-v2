
package com.commercetools.api.models.project;

import java.util.*;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * IdpClientSecretPostBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     IdpClientSecretPost idpClientSecretPost = IdpClientSecretPost.builder()
 *             .clientId("{clientId}")
 *             .clientSecret("{clientSecret}")
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class IdpClientSecretPostBuilder implements Builder<IdpClientSecretPost> {

    private String clientId;

    private String clientSecret;

    /**
     *  <p>Client ID of the application in the IdP.</p>
     * @param clientId value to be set
     * @return Builder
     */

    public IdpClientSecretPostBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    /**
     *  <p>Client secret of the application in the IdP.</p>
     * @param clientSecret value to be set
     * @return Builder
     */

    public IdpClientSecretPostBuilder clientSecret(final String clientSecret) {
        this.clientSecret = clientSecret;
        return this;
    }

    /**
     *  <p>Client ID of the application in the IdP.</p>
     * @return clientId
     */

    public String getClientId() {
        return this.clientId;
    }

    /**
     *  <p>Client secret of the application in the IdP.</p>
     * @return clientSecret
     */

    public String getClientSecret() {
        return this.clientSecret;
    }

    /**
     * builds IdpClientSecretPost with checking for non-null required values
     * @return IdpClientSecretPost
     */
    public IdpClientSecretPost build() {
        Objects.requireNonNull(clientId, IdpClientSecretPost.class + ": clientId is missing");
        Objects.requireNonNull(clientSecret, IdpClientSecretPost.class + ": clientSecret is missing");
        return new IdpClientSecretPostImpl(clientId, clientSecret);
    }

    /**
     * builds IdpClientSecretPost without checking for non-null required values
     * @return IdpClientSecretPost
     */
    public IdpClientSecretPost buildUnchecked() {
        return new IdpClientSecretPostImpl(clientId, clientSecret);
    }

    /**
     * factory method for an instance of IdpClientSecretPostBuilder
     * @return builder
     */
    public static IdpClientSecretPostBuilder of() {
        return new IdpClientSecretPostBuilder();
    }

    /**
     * create builder for IdpClientSecretPost instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static IdpClientSecretPostBuilder of(final IdpClientSecretPost template) {
        IdpClientSecretPostBuilder builder = new IdpClientSecretPostBuilder();
        builder.clientId = template.getClientId();
        builder.clientSecret = template.getClientSecret();
        return builder;
    }

}
