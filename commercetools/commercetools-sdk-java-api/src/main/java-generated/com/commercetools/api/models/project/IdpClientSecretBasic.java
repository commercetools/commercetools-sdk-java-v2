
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
 *  <p>Client credentials that commercetools sends to the token endpoint of the IdP in the HTTP <code>Authorization</code> header, using the <code>client_secret_basic</code> method.</p>
 *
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
@io.vrap.rmf.base.client.utils.json.SubType("client_secret_basic")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = IdpClientSecretBasicImpl.class)
public interface IdpClientSecretBasic extends IdpClientCredentials {

    /**
     * discriminator value for IdpClientSecretBasic
     */
    String CLIENT_SECRET_BASIC = "client_secret_basic";

    /**
     *  <p>Client secret of the application in the IdP.</p>
     * @return clientSecret
     */
    @NotNull
    @JsonProperty("clientSecret")
    public String getClientSecret();

    /**
     *  <p>Client secret of the application in the IdP.</p>
     * @param clientSecret value to be set
     */

    public void setClientSecret(final String clientSecret);

    /**
     * factory method
     * @return instance of IdpClientSecretBasic
     */
    public static IdpClientSecretBasic of() {
        return new IdpClientSecretBasicImpl();
    }

    /**
     * factory method to create a shallow copy IdpClientSecretBasic
     * @param template instance to be copied
     * @return copy instance
     */
    public static IdpClientSecretBasic of(final IdpClientSecretBasic template) {
        IdpClientSecretBasicImpl instance = new IdpClientSecretBasicImpl();
        instance.setClientId(template.getClientId());
        instance.setClientSecret(template.getClientSecret());
        return instance;
    }

    public IdpClientSecretBasic copyDeep();

    /**
     * factory method to create a deep copy of IdpClientSecretBasic
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static IdpClientSecretBasic deepCopy(@Nullable final IdpClientSecretBasic template) {
        if (template == null) {
            return null;
        }
        IdpClientSecretBasicImpl instance = new IdpClientSecretBasicImpl();
        instance.setClientId(template.getClientId());
        instance.setClientSecret(template.getClientSecret());
        return instance;
    }

    /**
     * builder factory method for IdpClientSecretBasic
     * @return builder
     */
    public static IdpClientSecretBasicBuilder builder() {
        return IdpClientSecretBasicBuilder.of();
    }

    /**
     * create builder for IdpClientSecretBasic instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static IdpClientSecretBasicBuilder builder(final IdpClientSecretBasic template) {
        return IdpClientSecretBasicBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withIdpClientSecretBasic(Function<IdpClientSecretBasic, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<IdpClientSecretBasic> typeReference() {
        return new tools.jackson.core.type.TypeReference<IdpClientSecretBasic>() {
            @Override
            public String toString() {
                return "TypeReference<IdpClientSecretBasic>";
            }
        };
    }
}
