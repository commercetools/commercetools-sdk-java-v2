
package com.commercetools.api.models.common;

import java.util.Arrays;
import java.util.Optional;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import io.vrap.rmf.base.client.JsonEnum;
import io.vrap.rmf.base.client.utils.Generated;

/**
 *  <p>Indicates whether the money values of a <a href="https://docs.commercetools.com/apis/ctp:api:type:Price" rel="nofollow">Price</a> or <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePrice" rel="nofollow">StandalonePrice</a> include tax.</p>
 *  <p>When set on a Price, this value overrides <code>includedInPrice</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxRate" rel="nofollow">TaxRate</a> that applies to a <a href="https://docs.commercetools.com/apis/ctp:api:type:LineItem" rel="nofollow">LineItem</a> using that Price. For more information, see <span>Tax basis of Prices</span>.</p>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public interface TaxBasis extends JsonEnum {

    /**
    <p>The money values of the Price include tax. The Tax Rate of a Line Item using the Price is applied with <code>includedInPrice</code> set to <code>true</code>.</p> */
    TaxBasis GROSS = TaxBasisEnum.GROSS;
    /**
    <p>The money values of the Price exclude tax. The Tax Rate of a Line Item using the Price is applied with <code>includedInPrice</code> set to <code>false</code>.</p> */
    TaxBasis NET = TaxBasisEnum.NET;

    /**
     * possible values of TaxBasis
     */
    enum TaxBasisEnum implements TaxBasis {
        /**
         * Gross
         */
        GROSS("Gross"),

        /**
         * Net
         */
        NET("Net");
        private final String jsonName;

        private TaxBasisEnum(final String jsonName) {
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
     * factory method for a enum value of TaxBasis
     * if no enum has been found an anonymous instance will be created
     * @param value the enum value to be wrapped
     * @return enum instance
     */
    @JsonCreator
    public static TaxBasis findEnum(String value) {
        return findEnumViaJsonName(value).orElse(new TaxBasis() {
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
    public static Optional<TaxBasis> findEnumViaJsonName(String jsonName) {
        return Arrays.stream(values()).filter(t -> t.getJsonName().equals(jsonName)).findFirst();
    }

    /**
     * possible enum values
     * @return array of possible enum values
     */
    public static TaxBasis[] values() {
        return TaxBasisEnum.values();
    }

}
