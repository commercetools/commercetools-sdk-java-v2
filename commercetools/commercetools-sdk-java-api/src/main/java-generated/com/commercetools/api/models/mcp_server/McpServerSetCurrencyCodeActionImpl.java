
package com.commercetools.api.models.mcp_server;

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
 *  <p>Sets the currency that shopper sessions of the MCP Server run against.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class McpServerSetCurrencyCodeActionImpl implements McpServerSetCurrencyCodeAction, ModelBase {

    private String action;

    private String currencyCode;

    /**
     * create instance with all properties
     */
    @JsonCreator
    McpServerSetCurrencyCodeActionImpl(@JsonProperty("currencyCode") final String currencyCode) {
        this.currencyCode = currencyCode;
        this.action = SET_CURRENCY_CODE;
    }

    /**
     * create empty instance
     */
    public McpServerSetCurrencyCodeActionImpl() {
        this.action = SET_CURRENCY_CODE;
    }

    /**
     *  <p>Identifies the update action to perform, such as <code>addTool</code>, <code>removeTool</code>, or <code>setTools</code>.</p>
     */

    public String getAction() {
        return this.action;
    }

    /**
     *  <p>New currency to set. Must be one of the Project's configured currencies.</p>
     */

    public String getCurrencyCode() {
        return this.currencyCode;
    }

    public void setCurrencyCode(final String currencyCode) {
        this.currencyCode = currencyCode;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        McpServerSetCurrencyCodeActionImpl that = (McpServerSetCurrencyCodeActionImpl) o;

        return new EqualsBuilder().append(action, that.action)
                .append(currencyCode, that.currencyCode)
                .append(action, that.action)
                .append(currencyCode, that.currencyCode)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(action).append(currencyCode).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE).append("action", action)
                .append("currencyCode", currencyCode)
                .build();
    }

    @Override
    public McpServerSetCurrencyCodeAction copyDeep() {
        return McpServerSetCurrencyCodeAction.deepCopy(this);
    }
}
