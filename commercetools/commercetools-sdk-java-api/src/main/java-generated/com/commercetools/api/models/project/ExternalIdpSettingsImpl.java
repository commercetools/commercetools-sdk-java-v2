
package com.commercetools.api.models.project;

import java.time.*;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.vrap.rmf.base.client.ModelBase;
import io.vrap.rmf.base.client.utils.Generated;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import tools.jackson.databind.annotation.*;

/**
 *  <p>Settings of an external OpenID Connect identity provider (IdP) that commercetools connects to on behalf of the Project. For example, Shopper MCP uses these settings for <span>identity linking</span>.</p>
 *  <p>You can only configure <strong>one</strong> external IdP per Project. At least one of <code>allowedAudiences</code> and <code>clientAuthentication</code> must be set. You can set both.</p>
 *  <p>Only the <code>client_secret_basic</code> and <code>client_secret_post</code> token endpoint authentication methods are supported. Configure the application in the IdP to use one of these two methods, rather than another method such as <code>client_secret_jwt</code> or <code>private_key_jwt</code>.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class ExternalIdpSettingsImpl implements ExternalIdpSettings, ModelBase {

    private String discoveryUrl;

    private java.util.List<String> allowedAudiences;

    private com.commercetools.api.models.project.IdpClientCredentials clientAuthentication;

    /**
     * create instance with all properties
     */
    @JsonCreator
    ExternalIdpSettingsImpl(@JsonProperty("discoveryUrl") final String discoveryUrl,
            @JsonProperty("allowedAudiences") final java.util.List<String> allowedAudiences,
            @JsonProperty("clientAuthentication") final com.commercetools.api.models.project.IdpClientCredentials clientAuthentication) {
        this.discoveryUrl = discoveryUrl;
        this.allowedAudiences = allowedAudiences;
        this.clientAuthentication = clientAuthentication;
    }

    /**
     * create empty instance
     */
    public ExternalIdpSettingsImpl() {
    }

    /**
     *  <p>URL of the OpenID Connect discovery document of the IdP.</p>
     */

    public String getDiscoveryUrl() {
        return this.discoveryUrl;
    }

    /**
     *  <p>Client IDs of the applications in the IdP that ID tokens are generated for. Used during ID token exchange.</p>
     */

    public java.util.List<String> getAllowedAudiences() {
        return this.allowedAudiences;
    }

    /**
     *  <p>Credentials that commercetools uses to connect to the IdP and fetch the identity of the Customer.</p>
     */

    public com.commercetools.api.models.project.IdpClientCredentials getClientAuthentication() {
        return this.clientAuthentication;
    }

    public void setDiscoveryUrl(final String discoveryUrl) {
        this.discoveryUrl = discoveryUrl;
    }

    public void setAllowedAudiences(final String... allowedAudiences) {
        this.allowedAudiences = new ArrayList<>(Arrays.asList(allowedAudiences));
    }

    public void setAllowedAudiences(final java.util.List<String> allowedAudiences) {
        this.allowedAudiences = allowedAudiences;
    }

    public void setClientAuthentication(
            final com.commercetools.api.models.project.IdpClientCredentials clientAuthentication) {
        this.clientAuthentication = clientAuthentication;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        ExternalIdpSettingsImpl that = (ExternalIdpSettingsImpl) o;

        return new EqualsBuilder().append(discoveryUrl, that.discoveryUrl)
                .append(allowedAudiences, that.allowedAudiences)
                .append(clientAuthentication, that.clientAuthentication)
                .append(discoveryUrl, that.discoveryUrl)
                .append(allowedAudiences, that.allowedAudiences)
                .append(clientAuthentication, that.clientAuthentication)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(discoveryUrl)
                .append(allowedAudiences)
                .append(clientAuthentication)
                .toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("discoveryUrl", discoveryUrl)
                .append("allowedAudiences", allowedAudiences)
                .append("clientAuthentication", clientAuthentication)
                .build();
    }

    @Override
    public ExternalIdpSettings copyDeep() {
        return ExternalIdpSettings.deepCopy(this);
    }
}
