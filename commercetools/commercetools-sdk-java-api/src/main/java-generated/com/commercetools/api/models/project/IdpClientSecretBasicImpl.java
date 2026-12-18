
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
 *  <p>Client credentials that commercetools sends to the token endpoint of the IdP in the HTTP <code>Authorization</code> header, using the <code>client_secret_basic</code> method.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class IdpClientSecretBasicImpl implements IdpClientSecretBasic, ModelBase {

    private String tokenEndpointAuthMethod;

    private String clientId;

    private String clientSecret;

    /**
     * create instance with all properties
     */
    @JsonCreator
    IdpClientSecretBasicImpl(@JsonProperty("clientId") final String clientId,
            @JsonProperty("clientSecret") final String clientSecret) {
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.tokenEndpointAuthMethod = CLIENT_SECRET_BASIC;
    }

    /**
     * create empty instance
     */
    public IdpClientSecretBasicImpl() {
        this.tokenEndpointAuthMethod = CLIENT_SECRET_BASIC;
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

    /**
     *  <p>Client secret of the application in the IdP.</p>
     */

    public String getClientSecret() {
        return this.clientSecret;
    }

    public void setClientId(final String clientId) {
        this.clientId = clientId;
    }

    public void setClientSecret(final String clientSecret) {
        this.clientSecret = clientSecret;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        IdpClientSecretBasicImpl that = (IdpClientSecretBasicImpl) o;

        return new EqualsBuilder().append(tokenEndpointAuthMethod, that.tokenEndpointAuthMethod)
                .append(clientId, that.clientId)
                .append(clientSecret, that.clientSecret)
                .append(tokenEndpointAuthMethod, that.tokenEndpointAuthMethod)
                .append(clientId, that.clientId)
                .append(clientSecret, that.clientSecret)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(tokenEndpointAuthMethod)
                .append(clientId)
                .append(clientSecret)
                .toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE)
                .append("tokenEndpointAuthMethod", tokenEndpointAuthMethod)
                .append("clientId", clientId)
                .append("clientSecret", clientSecret)
                .build();
    }

    @Override
    public IdpClientSecretBasic copyDeep() {
        return IdpClientSecretBasic.deepCopy(this);
    }
}
