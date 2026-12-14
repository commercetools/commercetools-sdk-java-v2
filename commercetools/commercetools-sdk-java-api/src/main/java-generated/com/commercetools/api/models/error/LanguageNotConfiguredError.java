
package com.commercetools.api.models.error;

import java.time.*;
import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import com.fasterxml.jackson.annotation.*;

import io.vrap.rmf.base.client.utils.Generated;

import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.annotation.*;

/**
 *  <p>Returned when a Search request uses a language which is not configured for the Project.</p>
 *
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     LanguageNotConfiguredError languageNotConfiguredError = LanguageNotConfiguredError.builder()
 *             .message("{message}")
 *             .build()
 * </code></pre>
 * </div>
 */
@io.vrap.rmf.base.client.utils.json.SubType("LanguageNotConfigured")
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
@JsonDeserialize(as = LanguageNotConfiguredErrorImpl.class)
public interface LanguageNotConfiguredError extends ErrorObject {

    /**
     * discriminator value for LanguageNotConfiguredError
     */
    String LANGUAGE_NOT_CONFIGURED = "LanguageNotConfigured";

    /**
     *
     * @return code
     */
    @NotNull
    @JsonProperty("code")
    public String getCode();

    /**
     *  <p><code>"Language '$language' is not configured in the project languages."</code></p>
     * @return message
     */
    @NotNull
    @JsonProperty("message")
    public String getMessage();

    /**
     *  <p><code>"Language '$language' is not configured in the project languages."</code></p>
     * @param message value to be set
     */

    public void setMessage(final String message);

    /**
     * factory method
     * @return instance of LanguageNotConfiguredError
     */
    public static LanguageNotConfiguredError of() {
        return new LanguageNotConfiguredErrorImpl();
    }

    /**
     * factory method to create a shallow copy LanguageNotConfiguredError
     * @param template instance to be copied
     * @return copy instance
     */
    public static LanguageNotConfiguredError of(final LanguageNotConfiguredError template) {
        LanguageNotConfiguredErrorImpl instance = new LanguageNotConfiguredErrorImpl();
        instance.setMessage(template.getMessage());
        Optional.ofNullable(template.values()).ifPresent(t -> t.forEach(instance::setValue));
        return instance;
    }

    public LanguageNotConfiguredError copyDeep();

    /**
     * factory method to create a deep copy of LanguageNotConfiguredError
     * @param template instance to be copied
     * @return copy instance
     */
    @Nullable
    public static LanguageNotConfiguredError deepCopy(@Nullable final LanguageNotConfiguredError template) {
        if (template == null) {
            return null;
        }
        LanguageNotConfiguredErrorImpl instance = new LanguageNotConfiguredErrorImpl();
        instance.setMessage(template.getMessage());
        Optional.ofNullable(template.values()).ifPresent(t -> t.forEach(instance::setValue));
        return instance;
    }

    /**
     * builder factory method for LanguageNotConfiguredError
     * @return builder
     */
    public static LanguageNotConfiguredErrorBuilder builder() {
        return LanguageNotConfiguredErrorBuilder.of();
    }

    /**
     * create builder for LanguageNotConfiguredError instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static LanguageNotConfiguredErrorBuilder builder(final LanguageNotConfiguredError template) {
        return LanguageNotConfiguredErrorBuilder.of(template);
    }

    /**
     * accessor map function
     * @param <T> mapped type
     * @param helper function to map the object
     * @return mapped value
     */
    default <T> T withLanguageNotConfiguredError(Function<LanguageNotConfiguredError, T> helper) {
        return helper.apply(this);
    }

    /**
     * gives a TypeReference for usage with Jackson DataBind
     * @return TypeReference
     */
    public static tools.jackson.core.type.TypeReference<LanguageNotConfiguredError> typeReference() {
        return new tools.jackson.core.type.TypeReference<LanguageNotConfiguredError>() {
            @Override
            public String toString() {
                return "TypeReference<LanguageNotConfiguredError>";
            }
        };
    }
}
