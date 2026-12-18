
package com.commercetools.api.models.project;

import java.util.*;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * IdpClientSecretBasicBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     IdpClientSecretBasic idpClientSecretBasic = IdpClientSecretBasic.builder()
 *             .clientId("{clientId}")
 *             .clientSecret("{clientSecret}")
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class IdpClientSecretBasicBuilder implements Builder<IdpClientSecretBasic> {

    private String clientId;

    private String clientSecret;

    /**
     *  <p>Client ID of the application in the IdP.</p>
     * @param clientId value to be set
     * @return Builder
     */

    public IdpClientSecretBasicBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    /**
     *  <p>Client secret of the application in the IdP.</p>
     * @param clientSecret value to be set
     * @return Builder
     */

    public IdpClientSecretBasicBuilder clientSecret(final String clientSecret) {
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
     * builds IdpClientSecretBasic with checking for non-null required values
     * @return IdpClientSecretBasic
     */
    public IdpClientSecretBasic build() {
        Objects.requireNonNull(clientId, IdpClientSecretBasic.class + ": clientId is missing");
        Objects.requireNonNull(clientSecret, IdpClientSecretBasic.class + ": clientSecret is missing");
        return new IdpClientSecretBasicImpl(clientId, clientSecret);
    }

    /**
     * builds IdpClientSecretBasic without checking for non-null required values
     * @return IdpClientSecretBasic
     */
    public IdpClientSecretBasic buildUnchecked() {
        return new IdpClientSecretBasicImpl(clientId, clientSecret);
    }

    /**
     * factory method for an instance of IdpClientSecretBasicBuilder
     * @return builder
     */
    public static IdpClientSecretBasicBuilder of() {
        return new IdpClientSecretBasicBuilder();
    }

    /**
     * create builder for IdpClientSecretBasic instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static IdpClientSecretBasicBuilder of(final IdpClientSecretBasic template) {
        IdpClientSecretBasicBuilder builder = new IdpClientSecretBasicBuilder();
        builder.clientId = template.getClientId();
        builder.clientSecret = template.getClientSecret();
        return builder;
    }

}
