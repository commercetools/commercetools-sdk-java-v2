
package com.commercetools.api.client;

import java.util.function.UnaryOperator;

import io.vrap.rmf.base.client.ApiHttpClient;
import io.vrap.rmf.base.client.utils.Generated;

@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class ByProjectKeyExtensionsValidateRequestBuilder {

    private final ApiHttpClient apiHttpClient;
    private final String projectKey;

    public ByProjectKeyExtensionsValidateRequestBuilder(final ApiHttpClient apiHttpClient, final String projectKey) {
        this.apiHttpClient = apiHttpClient;
        this.projectKey = projectKey;
    }

    public ByProjectKeyExtensionsValidatePost post(
            com.commercetools.api.models.extension.ExtensionDraft extensionDraft) {
        return new ByProjectKeyExtensionsValidatePost(apiHttpClient, projectKey, extensionDraft);
    }

    public ByProjectKeyExtensionsValidatePostString post(final String extensionDraft) {
        return new ByProjectKeyExtensionsValidatePostString(apiHttpClient, projectKey, extensionDraft);
    }

    public ByProjectKeyExtensionsValidatePost post(
            UnaryOperator<com.commercetools.api.models.extension.ExtensionDraftBuilder> op) {
        return post(op.apply(com.commercetools.api.models.extension.ExtensionDraftBuilder.of()).build());
    }

}
