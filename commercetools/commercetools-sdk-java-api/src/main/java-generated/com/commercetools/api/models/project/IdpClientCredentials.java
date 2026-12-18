
package com.commercetools.api.models.project;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>Client credentials that commercetools uses to authenticate at the token endpoint of an external identity provider (IdP). Only the <code>client_secret_basic</code> and <code>client_secret_post</code> token endpoint authentication methods are supported.</p>
 *
 * <hr>
 * Example to create a subtype instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     IdpClientCredentials idpClientCredentials = IdpClientCredentials.clientSecretBasicBuilder()
 *             clientId("{clientId}")
 *             clientSecret("{clientSecret}")
 *             .build()
 * </code></pre>
 * </div>
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "tokenEndpointAuthMethod", defaultImpl = IdpClientCredentialsImpl.class, visible = true)
@JsonDeserialize(as = IdpClientCredentialsImpl.class)
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public interface IdpClientCredentials {

    /**
     *  <p>Token endpoint authentication method. Must match the method configured for the application in the IdP.</p>
     * @return tokenEndpointAuthMethod
     */
    @NotNull
    @JsonProperty("tokenEndpointAuthMethod")
    public String getTokenEndpointAuthMethod();

    /**
     *  <p>Client ID of the application in the IdP.</p>
     * @return clientId
     */
    @NotNull
    @JsonProperty("clientId")
    public String getClientId();

    /**
     *  <p>Client ID of the application in the IdP.</p>
     * @param clientId value to be set
     */

    public void setClientId(final String clientId);

    public IdpClientCredentials copyDeep();

    /**
     * factory method to create a deep copy of IdpClientCredentials
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static IdpClientCredentials deepCopy(@Nullable final IdpClientCredentials template) {
        if (template == null) {
            return null;
        }

        if (!(template instanceof IdpClientCredentialsImpl)) {
            return template.copyDeep();
        }
        IdpClientCredentialsImpl instance = new IdpClientCredentialsImpl();
        instance.setClientId(template.getClientId());
        return instance;
    }

    /**
     * builder for clientSecretBasic subtype
     * @return builder
     */
    public static com.commercetools.api.models.project.IdpClientSecretBasicBuilder clientSecretBasicBuilder() {
        return com.commercetools.api.models.project.IdpClientSecretBasicBuilder.of();
    }

    /**
     * builder for clientSecretPost subtype
     * @return builder
     */
    public static com.commercetools.api.models.project.IdpClientSecretPostBuilder clientSecretPostBuilder() {
        return com.commercetools.api.models.project.IdpClientSecretPostBuilder.of();
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withIdpClientCredentials(Function<IdpClientCredentials, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<IdpClientCredentials> typeReference() {
        return new tools.jackson.core.type.TypeReference<IdpClientCredentials>() {
            @Override
            public String toString() {
                return "TypeReference<IdpClientCredentials>";
            }
        };
    }
}
