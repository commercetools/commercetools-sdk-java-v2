
package com.commercetools.api.models.project;

import java.util.*;

import io.vrap.rmf.base.client.utils.Generated;

/**
 * IdpClientCredentialsBuilder
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class IdpClientCredentialsBuilder {

    public com.commercetools.api.models.project.IdpClientSecretBasicBuilder clientSecretBasicBuilder() {
        return com.commercetools.api.models.project.IdpClientSecretBasicBuilder.of();
    }

    public com.commercetools.api.models.project.IdpClientSecretPostBuilder clientSecretPostBuilder() {
        return com.commercetools.api.models.project.IdpClientSecretPostBuilder.of();
    }

    /**
     * factory method for an instance of IdpClientCredentialsBuilder
     * @return builder
     */
    public static IdpClientCredentialsBuilder of() {
        return new IdpClientCredentialsBuilder();
    }

}
