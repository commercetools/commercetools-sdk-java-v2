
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
 *  <p>Client credentials that commercetools sends to the token endpoint of the IdP in the request body, using the <code>client_secret_post</code> method.</p>
 *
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
@io.vrap.rmf.base.client.utils.json.SubType("client_secret_post")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = IdpClientSecretPostImpl.class)
public interface IdpClientSecretPost extends IdpClientCredentials {

    /**
     * discriminator value for IdpClientSecretPost
     */
    String CLIENT_SECRET_POST = "client_secret_post";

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
     * @return instance of IdpClientSecretPost
     */
    public static IdpClientSecretPost of() {
        return new IdpClientSecretPostImpl();
    }

    /**
     * factory method to create a shallow copy IdpClientSecretPost
     * @param template instance to be copied
     * @return copy instance
     */
    public static IdpClientSecretPost of(final IdpClientSecretPost template) {
        IdpClientSecretPostImpl instance = new IdpClientSecretPostImpl();
        instance.setClientId(template.getClientId());
        instance.setClientSecret(template.getClientSecret());
        return instance;
    }

    public IdpClientSecretPost copyDeep();

    /**
     * factory method to create a deep copy of IdpClientSecretPost
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static IdpClientSecretPost deepCopy(@Nullable final IdpClientSecretPost template) {
        if (template == null) {
            return null;
        }
        IdpClientSecretPostImpl instance = new IdpClientSecretPostImpl();
        instance.setClientId(template.getClientId());
        instance.setClientSecret(template.getClientSecret());
        return instance;
    }

    /**
     * builder factory method for IdpClientSecretPost
     * @return builder
     */
    public static IdpClientSecretPostBuilder builder() {
        return IdpClientSecretPostBuilder.of();
    }

    /**
     * create builder for IdpClientSecretPost instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static IdpClientSecretPostBuilder builder(final IdpClientSecretPost template) {
        return IdpClientSecretPostBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withIdpClientSecretPost(Function<IdpClientSecretPost, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<IdpClientSecretPost> typeReference() {
        return new tools.jackson.core.type.TypeReference<IdpClientSecretPost>() {
            @Override
            public String toString() {
                return "TypeReference<IdpClientSecretPost>";
            }
        };
    }
}
