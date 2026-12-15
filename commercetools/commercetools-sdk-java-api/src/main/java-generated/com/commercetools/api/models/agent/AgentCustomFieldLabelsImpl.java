
package com.commercetools.api.models.agent;

import java.time.*;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonAnySetter;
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
 *  <p>Label of a Custom Field, keyed by the field name. Fields without a label are omitted.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class AgentCustomFieldLabelsImpl implements AgentCustomFieldLabels, ModelBase {

    private Map<String, String> values;

    /**
     * create instance with all properties
     */
    @JsonCreator
    AgentCustomFieldLabelsImpl(@JsonAnySetter @JsonProperty("values") final Map<String, String> values) {
        this.values = values;
    }

    /**
     * create empty instance
     */
    public AgentCustomFieldLabelsImpl() {
    }

    /**
     *  <p>Label on the Type for this field name.</p>
     */

    public Map<String, String> values() {
        return values;
    }

    public void setValue(String key, String value) {
        if (values == null) {
            values = new HashMap<>();
        }
        values.put(key, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        AgentCustomFieldLabelsImpl that = (AgentCustomFieldLabelsImpl) o;

        return new EqualsBuilder().append(values, that.values).append(values, that.values).isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(values).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("values", values).build();
    }

    @Override
    public AgentCustomFieldLabels copyDeep() {
        return AgentCustomFieldLabels.deepCopy(this);
    }
}
