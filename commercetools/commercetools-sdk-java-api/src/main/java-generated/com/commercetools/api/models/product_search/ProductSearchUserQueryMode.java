
package com.commercetools.api.models.product_search;

import java.util.Arrays;
import java.util.Optional;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import io.vrap.rmf.base.client.JsonEnum;
import io.vrap.rmf.base.client.utils.Generated;

/**
 *  <p>Determines how the API matches the search text in <a href="https://docs.commercetools.com/apis/ctp:api:type:ProductSearchUserQuery" rel="nofollow">ProductSearchUserQuery</a> against Products.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public interface ProductSearchUserQueryMode extends JsonEnum {

    /**
    <p>Keyword search across the Product fields configured for the Project. By default, these are the Product <code>key</code>, <code>name</code>, <code>description</code>, <code>searchKeywords</code>, and <code>slug</code>, and the SKU and key of each Product Variant. A SKU or key matches exactly, and the match ignores case. The more words the search text contains, the higher the chance that the request returns no Products.</p> */
    ProductSearchUserQueryMode LEXICAL = ProductSearchUserQueryModeEnum.LEXICAL;
    /**
    <p>Matches the meaning of the search text against a representation of each Product. Returns Products whose text does not contain the search terms if their meaning is similar. Only available if the <span>AI Product Search Add-On</span> is enabled.</p> */
    ProductSearchUserQueryMode SEMANTIC = ProductSearchUserQueryModeEnum.SEMANTIC;
    /**
    <p>Combines <code>lexical</code> and <code>semantic</code> matching into one ranking. Recommended for a storefront search bar or a chatbot. To look up a Product by a SKU alone, <code>lexical</code> is more precise. Only available if the <span>AI Product Search Add-On</span> is enabled. If <code>sort</code> is set, the API retrieves Products based on the specified query criteria and then orders the result by the provided sort criteria.</p> */
    ProductSearchUserQueryMode HYBRID = ProductSearchUserQueryModeEnum.HYBRID;

    /**
     * possible values of ProductSearchUserQueryMode
     */
    enum ProductSearchUserQueryModeEnum implements ProductSearchUserQueryMode {
        /**
         * lexical
         */
        LEXICAL("lexical"),

        /**
         * semantic
         */
        SEMANTIC("semantic"),

        /**
         * hybrid
         */
        HYBRID("hybrid");
        private final String jsonName;

        private ProductSearchUserQueryModeEnum(final String jsonName) {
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
     * factory method for a enum value of ProductSearchUserQueryMode
     * if no enum has been found an anonymous instance will be created
     * @param value the enum value to be wrapped
     * @return enum instance
     */
    @JsonCreator
    public static ProductSearchUserQueryMode findEnum(String value) {
        return findEnumViaJsonName(value).orElse(new ProductSearchUserQueryMode() {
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
    public static Optional<ProductSearchUserQueryMode> findEnumViaJsonName(String jsonName) {
        return Arrays.stream(values()).filter(t -> t.getJsonName().equals(jsonName)).findFirst();
    }

    /**
     * possible enum values
     * @return array of possible enum values
     */
    public static ProductSearchUserQueryMode[] values() {
        return ProductSearchUserQueryModeEnum.values();
    }

}
