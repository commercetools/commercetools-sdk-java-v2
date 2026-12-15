
package com.commercetools.api.models.warning;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>Represents a warning related to the returned response.</p>
 *
 * <hr>
 * Example to create a subtype instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     WarningObject warningObject = WarningObject.customFieldsMisconfiguredBuilder()
 *             message("{message}")
 *             typeName("{typeName}")
 *             plusFields(fieldsBuilder -> fieldsBuilder)
 *             .build()
 * </code></pre>
 * </div>
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "code", defaultImpl = WarningObjectImpl.class, visible = true)
@JsonDeserialize(as = WarningObjectImpl.class)
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public interface WarningObject {

    /**
     *  <p>Identifier for the type of warning.</p>
     * @return code
     */
    @NotNull
    @JsonProperty("code")
    public String getCode();

    /**
     *  <p>Contains information about the returned response.</p>
     * @return message
     */
    @NotNull
    @JsonProperty("message")
    public String getMessage();

    /**
     *  <p>Contains information about the returned response.</p>
     * @param message value to be set
     */

    public void setMessage(final String message);

    public WarningObject copyDeep();

    /**
     * factory method to create a deep copy of WarningObject
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static WarningObject deepCopy(@Nullable final WarningObject template) {
        if (template == null) {
            return null;
        }

        if (!(template instanceof WarningObjectImpl)) {
            return template.copyDeep();
        }
        WarningObjectImpl instance = new WarningObjectImpl();
        instance.setMessage(template.getMessage());
        return instance;
    }

    /**
     * builder for customFieldsMisconfigured subtype
     * @return builder
     */
    public static com.commercetools.api.models.agent.AgentCustomFieldsMisconfiguredWarningBuilder customFieldsMisconfiguredBuilder() {
        return com.commercetools.api.models.agent.AgentCustomFieldsMisconfiguredWarningBuilder.of();
    }

    /**
     * builder for customFieldsNotExtracted subtype
     * @return builder
     */
    public static com.commercetools.api.models.agent.AgentCustomFieldsNotExtractedWarningBuilder customFieldsNotExtractedBuilder() {
        return com.commercetools.api.models.agent.AgentCustomFieldsNotExtractedWarningBuilder.of();
    }

    /**
     * builder for fileNotProcessed subtype
     * @return builder
     */
    public static com.commercetools.api.models.agent.AgentFileNotProcessedWarningBuilder fileNotProcessedBuilder() {
        return com.commercetools.api.models.agent.AgentFileNotProcessedWarningBuilder.of();
    }

    /**
     * builder for productsNotAvailable subtype
     * @return builder
     */
    public static com.commercetools.api.models.agent.AgentProductsNotAvailableWarningBuilder productsNotAvailableBuilder() {
        return com.commercetools.api.models.agent.AgentProductsNotAvailableWarningBuilder.of();
    }

    /**
     * builder for productsNotFound subtype
     * @return builder
     */
    public static com.commercetools.api.models.agent.AgentProductsNotFoundWarningBuilder productsNotFoundBuilder() {
        return com.commercetools.api.models.agent.AgentProductsNotFoundWarningBuilder.of();
    }

    /**
     * builder for requiredCustomFieldsMissing subtype
     * @return builder
     */
    public static com.commercetools.api.models.agent.AgentRequiredCustomFieldsMissingWarningBuilder requiredCustomFieldsMissingBuilder() {
        return com.commercetools.api.models.agent.AgentRequiredCustomFieldsMissingWarningBuilder.of();
    }

    /**
     * builder for cannotChangeReservationExpiry subtype
     * @return builder
     */
    public static com.commercetools.api.models.warning.CannotChangeReservationExpiryWarningBuilder cannotChangeReservationExpiryBuilder() {
        return com.commercetools.api.models.warning.CannotChangeReservationExpiryWarningBuilder.of();
    }

    /**
     * builder for cannotCreateReservation subtype
     * @return builder
     */
    public static com.commercetools.api.models.warning.CannotCreateReservationWarningBuilder cannotCreateReservationBuilder() {
        return com.commercetools.api.models.warning.CannotCreateReservationWarningBuilder.of();
    }

    /**
     * builder for cannotUpdateReservation subtype
     * @return builder
     */
    public static com.commercetools.api.models.warning.CannotUpdateReservationWarningBuilder cannotUpdateReservationBuilder() {
        return com.commercetools.api.models.warning.CannotUpdateReservationWarningBuilder.of();
    }

    /**
     * builder for imageProcessingOngoing subtype
     * @return builder
     */
    public static com.commercetools.api.models.warning.ImageProcessingOngoingWarningBuilder imageProcessingOngoingBuilder() {
        return com.commercetools.api.models.warning.ImageProcessingOngoingWarningBuilder.of();
    }

    /**
     * builder for storeSettingOngoing subtype
     * @return builder
     */
    public static com.commercetools.api.models.warning.StoreSettingOngoingWarningBuilder storeSettingOngoingBuilder() {
        return com.commercetools.api.models.warning.StoreSettingOngoingWarningBuilder.of();
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withWarningObject(Function<WarningObject, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<WarningObject> typeReference() {
        return new tools.jackson.core.type.TypeReference<WarningObject>() {
            @Override
            public String toString() {
                return "TypeReference<WarningObject>";
            }
        };
    }
}
