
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
 *  <p>Turns a natural-language prompt, optionally with a supporting file, into a created <a href="https://docs.commercetools.com/apis/ctp:api:type:Cart" rel="nofollow">Cart</a>, <a href="https://docs.commercetools.com/apis/ctp:api:type:QuoteRequest" rel="nofollow">QuoteRequest</a>, or <a href="https://docs.commercetools.com/apis/ctp:api:type:ShoppingList" rel="nofollow">ShoppingList</a>, returned in commercetools REST representation. A Cart or QuoteRequest can also be created from an existing Shopping List referenced in <code>shoppingList</code>. The entity to create is set by <code>outputType</code> and is never inferred from the input.</p>
 *  <p>A <a href="https://docs.commercetools.com/apis/ctp:api:type:ShoppingList" rel="nofollow">ShoppingList</a> additionally requires a name for the list in the input. Intake never invents one. Unlike a Cart or Quote Request, a Shopping List does not require a country.</p>
 *  <p>Non-fatal issues, such as requested Products that could not be matched to the catalog, Custom Fields that could not be extracted, or a file that failed to parse, are reported as <code>warnings</code> alongside a successful <code>201</code> response rather than failing the request.</p>
 *  <p>Accepts either an <code>application/json</code> body or a <code>multipart/form-data</code> request. An <code>application/json</code> body requires <code>prompt</code> unless it sets <code>shoppingList</code>. A <code>multipart/form-data</code> request requires <code>prompt</code>, an uploaded file, or <code>shoppingList</code>. A request that sets <code>shoppingList</code> doesn't need <code>prompt</code> and can't include a file. See <span>Multipart form data</span> for the file upload format.</p>
 *  <p>If Intake is not enabled for the Project, a <a href="https://docs.commercetools.com/apis/ctp:api:type:AgentFeatureDisabledError" rel="nofollow">FeatureDisabled</a> error is returned.</p>
 *  <p>For a list of possible errors returned by Intake, see <span>Intake Errors</span> type.</p>
 *
 * <hr>
 * <div class=code-example>
 * <pre><code class='java'>{@code
 *   CompletableFuture<ApiHttpResponse<com.commercetools.api.models.agent.AgentResponsesSuccess>> result = apiRoot
 *            .withProjectKey("{projectKey}")
 *            .agents()
 *            .intake()
 *            .v1()
 *            .responses()
 *            .post(null)
 *            .execute()
 * }</code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class ByProjectKeyAgentsIntakeV1ResponsesPost extends
        TypeBodyApiMethod<ByProjectKeyAgentsIntakeV1ResponsesPost, com.commercetools.api.models.agent.AgentResponsesSuccess, com.commercetools.api.models.agent.AgentResponsesRequest> {

    @Override
    public TypeReference<com.commercetools.api.models.agent.AgentResponsesSuccess> resultType() {
        return new TypeReference<com.commercetools.api.models.agent.AgentResponsesSuccess>() {
        };
    }

    private String projectKey;

    private com.commercetools.api.models.agent.AgentResponsesRequest agentResponsesRequest;

    public ByProjectKeyAgentsIntakeV1ResponsesPost(final ApiHttpClient apiHttpClient, String projectKey,
            com.commercetools.api.models.agent.AgentResponsesRequest agentResponsesRequest) {
        super(apiHttpClient);
        this.projectKey = projectKey;
        this.agentResponsesRequest = agentResponsesRequest;
    }

    public ByProjectKeyAgentsIntakeV1ResponsesPost(ByProjectKeyAgentsIntakeV1ResponsesPost t) {
        super(t);
        this.projectKey = t.projectKey;
        this.agentResponsesRequest = t.agentResponsesRequest;
    }

    @Override
    protected ApiHttpRequest buildHttpRequest() {
        List<String> params = new ArrayList<>(getQueryParamUriStrings());
        String httpRequestPath = String.format("%s/agents/intake/v1/responses", encodePathParam(this.projectKey));
        if (!params.isEmpty()) {
            httpRequestPath += "?" + String.join("&", params);
        }
        return new ApiHttpRequest(ApiHttpMethod.POST, URI.create(httpRequestPath), getHeaders(),
            io.vrap.rmf.base.client.utils.json.JsonUtils
                    .executing(() -> apiHttpClient().getSerializerService().toJsonByteArray(agentResponsesRequest)));

    }

    @Override
    public ApiHttpResponse<com.commercetools.api.models.agent.AgentResponsesSuccess> executeBlocking(
            final ApiHttpClient client, final Duration timeout) {
        return executeBlocking(client, timeout, com.commercetools.api.models.agent.AgentResponsesSuccess.class);
    }

    @Override
    public CompletableFuture<ApiHttpResponse<com.commercetools.api.models.agent.AgentResponsesSuccess>> execute(
            final ApiHttpClient client) {
        return execute(client, com.commercetools.api.models.agent.AgentResponsesSuccess.class);
    }

    public String getProjectKey() {
        return this.projectKey;
    }

    public void setProjectKey(final String projectKey) {
        this.projectKey = projectKey;
    }

    public com.commercetools.api.models.agent.AgentResponsesRequest getBody() {
        return agentResponsesRequest;
    }

    public ByProjectKeyAgentsIntakeV1ResponsesPost withBody(
            com.commercetools.api.models.agent.AgentResponsesRequest agentResponsesRequest) {
        ByProjectKeyAgentsIntakeV1ResponsesPost t = copy();
        t.agentResponsesRequest = agentResponsesRequest;
        return t;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        ByProjectKeyAgentsIntakeV1ResponsesPost that = (ByProjectKeyAgentsIntakeV1ResponsesPost) o;

        return new EqualsBuilder().append(projectKey, that.projectKey)
                .append(agentResponsesRequest, that.agentResponsesRequest)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(projectKey).append(agentResponsesRequest).toHashCode();
    }

    @Override
    protected ByProjectKeyAgentsIntakeV1ResponsesPost copy() {
        return new ByProjectKeyAgentsIntakeV1ResponsesPost(this);
    }
}
