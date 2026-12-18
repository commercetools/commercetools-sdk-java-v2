
package com.commercetools.api.models.project;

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
 *  <p>Settings of an external OpenID Connect identity provider (IdP) that commercetools connects to on behalf of the Project. For example, Shopper MCP uses these settings for <span>identity linking</span>.</p>
 *  <p>You can only configure <strong>one</strong> external IdP per Project. At least one of <code>allowedAudiences</code> and <code>clientAuthentication</code> must be set. You can set both.</p>
 *  <p>Only the <code>client_secret_basic</code> and <code>client_secret_post</code> token endpoint authentication methods are supported. Configure the application in the IdP to use one of these two methods, rather than another method such as <code>client_secret_jwt</code> or <code>private_key_jwt</code>.</p>
 *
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
@JsonDeserialize(as = ExternalIdpSettingsImpl.class)
public interface ExternalIdpSettings {

    /**
     *  <p>URL of the OpenID Connect discovery document of the IdP.</p>
     * @return discoveryUrl
     */
    @NotNull
    @JsonProperty("discoveryUrl")
    public String getDiscoveryUrl();

    /**
     *  <p>Client IDs of the applications in the IdP that ID tokens are generated for. Used during ID token exchange.</p>
     * @return allowedAudiences
     */

    @JsonProperty("allowedAudiences")
    public List<String> getAllowedAudiences();

    /**
     *  <p>Credentials that commercetools uses to connect to the IdP and fetch the identity of the Customer.</p>
     * @return clientAuthentication
     */
    @Valid
    @JsonProperty("clientAuthentication")
    public IdpClientCredentials getClientAuthentication();

    /**
     *  <p>URL of the OpenID Connect discovery document of the IdP.</p>
     * @param discoveryUrl value to be set
     */

    public void setDiscoveryUrl(final String discoveryUrl);

    /**
     *  <p>Client IDs of the applications in the IdP that ID tokens are generated for. Used during ID token exchange.</p>
     * @param allowedAudiences values to be set
     */

    @JsonIgnore
    public void setAllowedAudiences(final String... allowedAudiences);

    /**
     *  <p>Client IDs of the applications in the IdP that ID tokens are generated for. Used during ID token exchange.</p>
     * @param allowedAudiences values to be set
     */

    public void setAllowedAudiences(final List<String> allowedAudiences);

    /**
     *  <p>Credentials that commercetools uses to connect to the IdP and fetch the identity of the Customer.</p>
     * @param clientAuthentication value to be set
     */

    public void setClientAuthentication(final IdpClientCredentials clientAuthentication);

    /**
     * factory method
     * @return instance of ExternalIdpSettings
     */
    public static ExternalIdpSettings of() {
        return new ExternalIdpSettingsImpl();
    }

    /**
     * factory method to create a shallow copy ExternalIdpSettings
     * @param template instance to be copied
     * @return copy instance
     */
    public static ExternalIdpSettings of(final ExternalIdpSettings template) {
        ExternalIdpSettingsImpl instance = new ExternalIdpSettingsImpl();
        instance.setDiscoveryUrl(template.getDiscoveryUrl());
        instance.setAllowedAudiences(template.getAllowedAudiences());
        instance.setClientAuthentication(template.getClientAuthentication());
        return instance;
    }

    public ExternalIdpSettings copyDeep();

    /**
     * factory method to create a deep copy of ExternalIdpSettings
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static ExternalIdpSettings deepCopy(@Nullable final ExternalIdpSettings template) {
        if (template == null) {
            return null;
        }
        ExternalIdpSettingsImpl instance = new ExternalIdpSettingsImpl();
        instance.setDiscoveryUrl(template.getDiscoveryUrl());
        instance.setAllowedAudiences(
            Optional.ofNullable(template.getAllowedAudiences()).map(ArrayList::new).orElse(null));
        instance.setClientAuthentication(
            com.commercetools.api.models.project.IdpClientCredentials.deepCopy(template.getClientAuthentication()));
        return instance;
    }

    /**
     * builder factory method for ExternalIdpSettings
     * @return builder
     */
    public static ExternalIdpSettingsBuilder builder() {
        return ExternalIdpSettingsBuilder.of();
    }

    /**
     * create builder for ExternalIdpSettings instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ExternalIdpSettingsBuilder builder(final ExternalIdpSettings template) {
        return ExternalIdpSettingsBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withExternalIdpSettings(Function<ExternalIdpSettings, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<ExternalIdpSettings> typeReference() {
        return new tools.jackson.core.type.TypeReference<ExternalIdpSettings>() {
            @Override
            public String toString() {
                return "TypeReference<ExternalIdpSettings>";
            }
        };
    }
}
