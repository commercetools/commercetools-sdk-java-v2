
package com.commercetools.api.models.project;

import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * ExternalIdpSettingsBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     ExternalIdpSettings externalIdpSettings = ExternalIdpSettings.builder()
 *             .discoveryUrl("{discoveryUrl}")
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class ExternalIdpSettingsBuilder implements Builder<ExternalIdpSettings> {

    private String discoveryUrl;

    @Nullable
    private java.util.List<String> allowedAudiences;

    @Nullable
    private com.commercetools.api.models.project.IdpClientCredentials clientAuthentication;

    /**
     *  <p>URL of the OpenID Connect discovery document of the IdP.</p>
     * @param discoveryUrl value to be set
     * @return Builder
     */

    public ExternalIdpSettingsBuilder discoveryUrl(final String discoveryUrl) {
        this.discoveryUrl = discoveryUrl;
        return this;
    }

    /**
     *  <p>Client IDs of the applications in the IdP that ID tokens are generated for. Used during ID token exchange.</p>
     * @param allowedAudiences value to be set
     * @return Builder
     */

    public ExternalIdpSettingsBuilder allowedAudiences(@Nullable final String... allowedAudiences) {
        this.allowedAudiences = new ArrayList<>(Arrays.asList(allowedAudiences));
        return this;
    }

    /**
     *  <p>Client IDs of the applications in the IdP that ID tokens are generated for. Used during ID token exchange.</p>
     * @param allowedAudiences value to be set
     * @return Builder
     */

    public ExternalIdpSettingsBuilder allowedAudiences(@Nullable final java.util.List<String> allowedAudiences) {
        this.allowedAudiences = allowedAudiences;
        return this;
    }

    /**
     *  <p>Client IDs of the applications in the IdP that ID tokens are generated for. Used during ID token exchange.</p>
     * @param allowedAudiences value to be set
     * @return Builder
     */

    public ExternalIdpSettingsBuilder plusAllowedAudiences(@Nullable final String... allowedAudiences) {
        if (this.allowedAudiences == null) {
            this.allowedAudiences = new ArrayList<>();
        }
        this.allowedAudiences.addAll(Arrays.asList(allowedAudiences));
        return this;
    }

    /**
     *  <p>Credentials that commercetools uses to connect to the IdP and fetch the identity of the Customer.</p>
     * @param clientAuthentication value to be set
     * @return Builder
     */

    public ExternalIdpSettingsBuilder clientAuthentication(
            @Nullable final com.commercetools.api.models.project.IdpClientCredentials clientAuthentication) {
        this.clientAuthentication = clientAuthentication;
        return this;
    }

    /**
     *  <p>Credentials that commercetools uses to connect to the IdP and fetch the identity of the Customer.</p>
     * @param builder function to build the clientAuthentication value
     * @return Builder
     */

    public ExternalIdpSettingsBuilder clientAuthentication(
            Function<com.commercetools.api.models.project.IdpClientCredentialsBuilder, Builder<? extends com.commercetools.api.models.project.IdpClientCredentials>> builder) {
        this.clientAuthentication = builder.apply(com.commercetools.api.models.project.IdpClientCredentialsBuilder.of())
                .build();
        return this;
    }

    /**
     *  <p>URL of the OpenID Connect discovery document of the IdP.</p>
     * @return discoveryUrl
     */

    public String getDiscoveryUrl() {
        return this.discoveryUrl;
    }

    /**
     *  <p>Client IDs of the applications in the IdP that ID tokens are generated for. Used during ID token exchange.</p>
     * @return allowedAudiences
     */

    @Nullable
    public java.util.List<String> getAllowedAudiences() {
        return this.allowedAudiences;
    }

    /**
     *  <p>Credentials that commercetools uses to connect to the IdP and fetch the identity of the Customer.</p>
     * @return clientAuthentication
     */

    @Nullable
    public com.commercetools.api.models.project.IdpClientCredentials getClientAuthentication() {
        return this.clientAuthentication;
    }

    /**
     * builds ExternalIdpSettings with checking for non-null required values
     * @return ExternalIdpSettings
     */
    public ExternalIdpSettings build() {
        Objects.requireNonNull(discoveryUrl, ExternalIdpSettings.class + ": discoveryUrl is missing");
        return new ExternalIdpSettingsImpl(discoveryUrl, allowedAudiences, clientAuthentication);
    }

    /**
     * builds ExternalIdpSettings without checking for non-null required values
     * @return ExternalIdpSettings
     */
    public ExternalIdpSettings buildUnchecked() {
        return new ExternalIdpSettingsImpl(discoveryUrl, allowedAudiences, clientAuthentication);
    }

    /**
     * factory method for an instance of ExternalIdpSettingsBuilder
     * @return builder
     */
    public static ExternalIdpSettingsBuilder of() {
        return new ExternalIdpSettingsBuilder();
    }

    /**
     * create builder for ExternalIdpSettings instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ExternalIdpSettingsBuilder of(final ExternalIdpSettings template) {
        ExternalIdpSettingsBuilder builder = new ExternalIdpSettingsBuilder();
        builder.discoveryUrl = template.getDiscoveryUrl();
        builder.allowedAudiences = template.getAllowedAudiences();
        builder.clientAuthentication = template.getClientAuthentication();
        return builder;
    }

}
