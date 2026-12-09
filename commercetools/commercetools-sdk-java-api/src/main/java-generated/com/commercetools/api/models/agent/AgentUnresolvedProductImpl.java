
package com.commercetools.api.models.agent;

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
 *  <p>A requested Product that Intake omitted, with its identifiers. If <code>reason</code> is present, Intake skipped the line before searching, so the entry isn't a failed catalog search.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class AgentUnresolvedProductImpl implements AgentUnresolvedProduct, ModelBase {

    private String product;

    private java.util.List<String> identifiers;

    private com.commercetools.api.models.agent.AgentUnresolvedProductReason reason;

    /**
     * create instance with all properties
     */
    @JsonCreator
    AgentUnresolvedProductImpl(@JsonProperty("product") final String product,
            @JsonProperty("identifiers") final java.util.List<String> identifiers,
            @JsonProperty("reason") final com.commercetools.api.models.agent.AgentUnresolvedProductReason reason) {
        this.product = product;
        this.identifiers = identifiers;
        this.reason = reason;
    }

    /**
     * create empty instance
     */
    public AgentUnresolvedProductImpl() {
    }

    /**
     *  <p>The requested Product, as it appeared in the input.</p>
     */

    public String getProduct() {
        return this.product;
    }

    /**
     *  <p>Identifiers associated with the requested Product. The array can be empty.</p>
     *  <p>If <code>reason</code> is set, Intake skipped the line without searching, and the array contains the SKU of the line, if it has one. Otherwise, Intake sends each identifier to Product Search as free text without classifying it, or uses the search term if no identifier is available.</p>
     */

    public java.util.List<String> getIdentifiers() {
        return this.identifiers;
    }

    /**
     *  <p>Reason why Intake skipped the line before searching. Omitted if Intake searched for the Product.</p>
     */

    public com.commercetools.api.models.agent.AgentUnresolvedProductReason getReason() {
        return this.reason;
    }

    public void setProduct(final String product) {
        this.product = product;
    }

    public void setIdentifiers(final String... identifiers) {
        this.identifiers = new ArrayList<>(Arrays.asList(identifiers));
    }

    public void setIdentifiers(final java.util.List<String> identifiers) {
        this.identifiers = identifiers;
    }

    public void setReason(final com.commercetools.api.models.agent.AgentUnresolvedProductReason reason) {
        this.reason = reason;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        AgentUnresolvedProductImpl that = (AgentUnresolvedProductImpl) o;

        return new EqualsBuilder().append(product, that.product)
                .append(identifiers, that.identifiers)
                .append(reason, that.reason)
                .append(product, that.product)
                .append(identifiers, that.identifiers)
                .append(reason, that.reason)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(product).append(identifiers).append(reason).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("product", product)
                .append("identifiers", identifiers)
                .append("reason", reason)
                .build();
    }

    @Override
    public AgentUnresolvedProduct copyDeep() {
        return AgentUnresolvedProduct.deepCopy(this);
    }
}
