
package com.commercetools.api.models.standalone_price;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.commercetools.api.models.common.TaxBasis;
import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import tools.jackson.databind.annotation.*;

/**
 *  <p>Sets the tax basis of a Standalone Price. Produces the <a href="https://docs.commercetools.com/apis/ctp:api:type:StandalonePriceTaxBasisSetMessage" rel="nofollow">StandalonePriceTaxBasisSet</a> Message. If the value is unchanged, the Standalone Price is not updated and no Message is produced.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     StandalonePriceSetTaxBasisAction standalonePriceSetTaxBasisAction = StandalonePriceSetTaxBasisAction.builder()
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("setTaxBasis")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = StandalonePriceSetTaxBasisActionImpl.class)
public interface StandalonePriceSetTaxBasisAction extends StandalonePriceUpdateAction {

    /**
     * discriminator value for StandalonePriceSetTaxBasisAction
     */
    String SET_TAX_BASIS = "setTaxBasis";

    /**
     *  <p>Value to set. If omitted, any existing value is removed, and <code>includedInPrice</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxRate" rel="nofollow">TaxRate</a> determines whether the Price includes tax.</p>
     * @return taxBasis
     */

    @JsonProperty("taxBasis")
    public TaxBasis getTaxBasis();

    /**
     *  <p>Value to set. If omitted, any existing value is removed, and <code>includedInPrice</code> of the <a href="https://docs.commercetools.com/apis/ctp:api:type:TaxRate" rel="nofollow">TaxRate</a> determines whether the Price includes tax.</p>
     * @param taxBasis value to be set
     */

    public void setTaxBasis(final TaxBasis taxBasis);

    /**
     * factory method
     * @return instance of StandalonePriceSetTaxBasisAction
     */
    public static StandalonePriceSetTaxBasisAction of() {
        return new StandalonePriceSetTaxBasisActionImpl();
    }

    /**
     * factory method to create a shallow copy StandalonePriceSetTaxBasisAction
     * @param template instance to be copied
     * @return copy instance
     */
    public static StandalonePriceSetTaxBasisAction of(final StandalonePriceSetTaxBasisAction template) {
        StandalonePriceSetTaxBasisActionImpl instance = new StandalonePriceSetTaxBasisActionImpl();
        instance.setTaxBasis(template.getTaxBasis());
        return instance;
    }

    public StandalonePriceSetTaxBasisAction copyDeep();

    /**
     * factory method to create a deep copy of StandalonePriceSetTaxBasisAction
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static StandalonePriceSetTaxBasisAction deepCopy(@Nullable final StandalonePriceSetTaxBasisAction template) {
        if (template == null) {
            return null;
        }
        StandalonePriceSetTaxBasisActionImpl instance = new StandalonePriceSetTaxBasisActionImpl();
        instance.setTaxBasis(template.getTaxBasis());
        return instance;
    }

    /**
     * builder factory method for StandalonePriceSetTaxBasisAction
     * @return builder
     */
    public static StandalonePriceSetTaxBasisActionBuilder builder() {
        return StandalonePriceSetTaxBasisActionBuilder.of();
    }

    /**
     * create builder for StandalonePriceSetTaxBasisAction instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static StandalonePriceSetTaxBasisActionBuilder builder(final StandalonePriceSetTaxBasisAction template) {
        return StandalonePriceSetTaxBasisActionBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withStandalonePriceSetTaxBasisAction(Function<StandalonePriceSetTaxBasisAction, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<StandalonePriceSetTaxBasisAction> typeReference() {
        return new tools.jackson.core.type.TypeReference<StandalonePriceSetTaxBasisAction>() {
            @Override
            public String toString() {
                return "TypeReference<StandalonePriceSetTaxBasisAction>";
            }
        };
    }
}
