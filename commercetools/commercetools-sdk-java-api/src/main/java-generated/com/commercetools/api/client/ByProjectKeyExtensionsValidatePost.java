
package com.commercetools.api.client;

import java.net.URI;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import io.vrap.rmf.base.client.*;
import io.vrap.rmf.base.client.utils.Generated;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

import tools.jackson.core.type.TypeReference;

/**
 *  <p>Checks an <a href="https://docs.commercetools.com/apis/ctp:api:type:ExtensionDraft" rel="nofollow">ExtensionDraft</a> without creating an <a href="https://docs.commercetools.com/apis/ctp:api:type:Extension" rel="nofollow">Extension</a>. Returns a <code>200</code> status if the draft is valid, or the same <code>400</code> errors as <a href="https://docs.commercetools.com/apis/ctp:api:endpoint:/{projectKey}/extensions:POST" rel="nofollow">Create Extension</a> otherwise.</p>
 *  <p>Checks that depend on the Extensions already in the Project are skipped, so a draft that passes can still be rejected by Create Extension:</p>
 *  <ul>
 *   <li>the maximum number of Extensions in a Project</li>
 *   <li>uniqueness of the <code>key</code></li>
 *   <li>that the Extensions in <code>dependencies</code> exist and are triggered by the same resource types and actions, and the depth and cycles of the resulting chain</li>
 *  </ul>
 *
 * <hr>
 * <div class=code-example>
 * <pre><code class='java'>{@code
 *   CompletableFuture<ApiHttpResponse<tools.jackson.databind.JsonNode>> result = apiRoot
 *            .withProjectKey("{projectKey}")
 *            .extensions()
 *            .validate()
 *            .post(null)
 *            .execute()
 * }</code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class ByProjectKeyExtensionsValidatePost extends
        TypeBodyApiMethod<ByProjectKeyExtensionsValidatePost, tools.jackson.databind.JsonNode, com.commercetools.api.models.extension.ExtensionDraft>
        implements com.commercetools.api.client.ErrorableTrait<ByProjectKeyExtensionsValidatePost> {

    @Override
    public TypeReference<tools.jackson.databind.JsonNode> resultType() {
        return new TypeReference<tools.jackson.databind.JsonNode>() {
        };
    }

    private String projectKey;

    private com.commercetools.api.models.extension.ExtensionDraft extensionDraft;

    public ByProjectKeyExtensionsValidatePost(final ApiHttpClient apiHttpClient, String projectKey,
            com.commercetools.api.models.extension.ExtensionDraft extensionDraft) {
        super(apiHttpClient);
        this.projectKey = projectKey;
        this.extensionDraft = extensionDraft;
    }

    public ByProjectKeyExtensionsValidatePost(ByProjectKeyExtensionsValidatePost t) {
        super(t);
        this.projectKey = t.projectKey;
        this.extensionDraft = t.extensionDraft;
    }

    @Override
    protected ApiHttpRequest buildHttpRequest() {
        List<String> params = new ArrayList<>(getQueryParamUriStrings());
        String httpRequestPath = String.format("%s/extensions/validate", encodePathParam(this.projectKey));
        if (!params.isEmpty()) {
            httpRequestPath += "?" + String.join("&", params);
        }
        return new ApiHttpRequest(ApiHttpMethod.POST, URI.create(httpRequestPath), getHeaders(),
            io.vrap.rmf.base.client.utils.json.JsonUtils
                    .executing(() -> apiHttpClient().getSerializerService().toJsonByteArray(extensionDraft)));

    }

    @Override
    public ApiHttpResponse<tools.jackson.databind.JsonNode> executeBlocking(final ApiHttpClient client,
            final Duration timeout) {
        return executeBlocking(client, timeout, tools.jackson.databind.JsonNode.class);
    }

    @Override
    public CompletableFuture<ApiHttpResponse<tools.jackson.databind.JsonNode>> execute(final ApiHttpClient client) {
        return execute(client, tools.jackson.databind.JsonNode.class);
    }

    public String getProjectKey() {
        return this.projectKey;
    }

    public void setProjectKey(final String projectKey) {
        this.projectKey = projectKey;
    }

    public com.commercetools.api.models.extension.ExtensionDraft getBody() {
        return extensionDraft;
    }

    public ByProjectKeyExtensionsValidatePost withBody(
            com.commercetools.api.models.extension.ExtensionDraft extensionDraft) {
        ByProjectKeyExtensionsValidatePost t = copy();
        t.extensionDraft = extensionDraft;
        return t;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        ByProjectKeyExtensionsValidatePost that = (ByProjectKeyExtensionsValidatePost) o;

        return new EqualsBuilder().append(projectKey, that.projectKey)
                .append(extensionDraft, that.extensionDraft)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(projectKey).append(extensionDraft).toHashCode();
    }

    @Override
    protected ByProjectKeyExtensionsValidatePost copy() {
        return new ByProjectKeyExtensionsValidatePost(this);
    }
}
