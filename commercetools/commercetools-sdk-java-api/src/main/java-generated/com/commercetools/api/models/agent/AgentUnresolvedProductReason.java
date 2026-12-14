
package com.commercetools.api.models.agent;

import java.util.Arrays;
import java.util.Optional;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import io.vrap.rmf.base.client.JsonEnum;
import io.vrap.rmf.base.client.utils.Generated;

/**
 *  <p>Reason why Intake skipped a line before searching for its Product. Only applies to lines skipped when Intake creates a Cart or QuoteRequest from a ShoppingList.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public interface AgentUnresolvedProductReason extends JsonEnum {

    /**
    <p>The Product of the line is deactivated, so the line was skipped before any search.</p> */
    AgentUnresolvedProductReason DEACTIVATED = AgentUnresolvedProductReasonEnum.DEACTIVATED;
    /**
    <p>The line has no SKU, so it was skipped before any search.</p> */
    AgentUnresolvedProductReason NO_SKU = AgentUnresolvedProductReasonEnum.NO_SKU;
    /**
    <p>The line is a Text Line Item, not a Product, so it was skipped before any search.</p> */
    AgentUnresolvedProductReason TEXT_LINE_ITEM = AgentUnresolvedProductReasonEnum.TEXT_LINE_ITEM;
    /**
    <p>The line has no price, so it was skipped before any search.</p> */
    AgentUnresolvedProductReason UNPRICED = AgentUnresolvedProductReasonEnum.UNPRICED;

    /**
     * possible values of AgentUnresolvedProductReason
     */
    enum AgentUnresolvedProductReasonEnum implements AgentUnresolvedProductReason {
        /**
         * Deactivated
         */
        DEACTIVATED("Deactivated"),

        /**
         * NoSku
         */
        NO_SKU("NoSku"),

        /**
         * TextLineItem
         */
        TEXT_LINE_ITEM("TextLineItem"),

        /**
         * Unpriced
         */
        UNPRICED("Unpriced");
        private final String jsonName;

        private AgentUnresolvedProductReasonEnum(final String jsonName) {
            this.jsonName = jsonName;
        }

        public String getJsonName() {
            return jsonName;
        }

        public String toString() {
            return jsonName;
        }
    }

    /**
     * the JSON value
     * @return json value
     */
    @JsonValue
    String getJsonName();

    /**
     * the enum value
     * @return name
     */
    String name();

    /**
     * convert value to string
     * @return string representation
     */
    String toString();

    /**
     * factory method for a enum value of AgentUnresolvedProductReason
     * if no enum has been found an anonymous instance will be created
     * @param value the enum value to be wrapped
     * @return enum instance
     */
    @JsonCreator
    public static AgentUnresolvedProductReason findEnum(String value) {
        return findEnumViaJsonName(value).orElse(new AgentUnresolvedProductReason() {
            @Override
            public String getJsonName() {
                return value;
            }

            @Override
            public String name() {
                return value.toUpperCase();
            }

            public String toString() {
                return value;
            }
        });
    }

    /**
     * method to find enum using the JSON value
     * @param jsonName the json value to be wrapped
     * @return optional of enum instance
     */
    public static Optional<AgentUnresolvedProductReason> findEnumViaJsonName(String jsonName) {
        return Arrays.stream(values()).filter(t -> t.getJsonName().equals(jsonName)).findFirst();
    }

    /**
     * possible enum values
     * @return array of possible enum values
     */
    public static AgentUnresolvedProductReason[] values() {
        return AgentUnresolvedProductReasonEnum.values();
    }

}
