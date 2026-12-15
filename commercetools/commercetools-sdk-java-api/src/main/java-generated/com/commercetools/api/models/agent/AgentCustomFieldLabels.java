
package com.commercetools.api.models.agent;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>Label of a Custom Field, keyed by the field name. Fields without a label are omitted.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     AgentCustomFieldLabels agentCustomFieldLabels = AgentCustomFieldLabels.builder()
 *             ./^[a-zA-Z0-9_-]{2,36}$/("{/^[a-zA-Z0-9_-]{2,36}$/}")
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = AgentCustomFieldLabelsImpl.class)
public interface AgentCustomFieldLabels {

    /**
     *  <p>Label on the Type for this field name.</p>
     * @return map of the pattern property values
     */
    @NotNull
    @JsonAnyGetter
    public Map<String, String> values();

    /**
     *  <p>Label on the Type for this field name.</p>
     * @param key property name
     * @param value property value
     */

    @JsonAnySetter
    public void setValue(String key, String value);

    /**
     * factory method
     * @return instance of AgentCustomFieldLabels
     */
    public static AgentCustomFieldLabels of() {
        return new AgentCustomFieldLabelsImpl();
    }

    /**
     * factory method to create a shallow copy AgentCustomFieldLabels
     * @param template instance to be copied
     * @return copy instance
     */
    public static AgentCustomFieldLabels of(final AgentCustomFieldLabels template) {
        AgentCustomFieldLabelsImpl instance = new AgentCustomFieldLabelsImpl();
        Optional.ofNullable(template.values()).ifPresent(t -> t.forEach(instance::setValue));
        return instance;
    }

    public AgentCustomFieldLabels copyDeep();

    /**
     * factory method to create a deep copy of AgentCustomFieldLabels
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static AgentCustomFieldLabels deepCopy(@Nullable final AgentCustomFieldLabels template) {
        if (template == null) {
            return null;
        }
        AgentCustomFieldLabelsImpl instance = new AgentCustomFieldLabelsImpl();
        Optional.ofNullable(template.values()).ifPresent(t -> t.forEach(instance::setValue));
        return instance;
    }

    /**
     * builder factory method for AgentCustomFieldLabels
     * @return builder
     */
    public static AgentCustomFieldLabelsBuilder builder() {
        return AgentCustomFieldLabelsBuilder.of();
    }

    /**
     * create builder for AgentCustomFieldLabels instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static AgentCustomFieldLabelsBuilder builder(final AgentCustomFieldLabels template) {
        return AgentCustomFieldLabelsBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withAgentCustomFieldLabels(Function<AgentCustomFieldLabels, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<AgentCustomFieldLabels> typeReference() {
        return new tools.jackson.core.type.TypeReference<AgentCustomFieldLabels>() {
            @Override
            public String toString() {
                return "TypeReference<AgentCustomFieldLabels>";
            }
        };
    }
}
