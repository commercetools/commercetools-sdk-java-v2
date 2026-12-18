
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
 *  <p>Client credentials that commercetools uses to authenticate at the token endpoint of an external identity provider (IdP). Only the <code>client_secret_basic</code> and <code>client_secret_post</code> token endpoint authentication methods are supported.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class IdpClientCredentialsImpl implements IdpClientCredentials, ModelBase {

    private String tokenEndpointAuthMethod;

    private String clientId;

    /**
     * create instance with all properties
     */
    @JsonCreator
    IdpClientCredentialsImpl(@JsonProperty("tokenEndpointAuthMethod") final String tokenEndpointAuthMethod,
            @JsonProperty("clientId") final String clientId) {
        this.tokenEndpointAuthMethod = tokenEndpointAuthMethod;
        this.clientId = clientId;
    }

    /**
     * create empty instance
     */
    public IdpClientCredentialsImpl() {
    }

    /**
     *  <p>Token endpoint authentication method. Must match the method configured for the application in the IdP.</p>
     */

    public String getTokenEndpointAuthMethod() {
        return this.tokenEndpointAuthMethod;
    }

    /**
     *  <p>Client ID of the application in the IdP.</p>
     */

    public String getClientId() {
        return this.clientId;
    }

    public void setClientId(final String clientId) {
        this.clientId = clientId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        IdpClientCredentialsImpl that = (IdpClientCredentialsImpl) o;

        return new EqualsBuilder().append(tokenEndpointAuthMethod, that.tokenEndpointAuthMethod)
                .append(clientId, that.clientId)
                .append(tokenEndpointAuthMethod, that.tokenEndpointAuthMethod)
                .append(clientId, that.clientId)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(tokenEndpointAuthMethod).append(clientId).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE)
                .append("tokenEndpointAuthMethod", tokenEndpointAuthMethod)
                .append("clientId", clientId)
                .build();
    }

    @Override
    public IdpClientCredentials copyDeep() {
        return IdpClientCredentials.deepCopy(this);
    }
}
