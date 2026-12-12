package com.bulkflow.supply.platform.u202212214.shared.application.result;

import org.jspecify.annotations.Nullable;

/**
 * Error produced in the application layer.
 *
 * @author Oskar Sosa
 */
public record ApplicationError(String code, String message, @Nullable String details) {
    public ApplicationError(String code, String message) {
        this(code, message, null);
    }

    public static ApplicationError validationError(String fieldOrConcept, String reason) {
        return new ApplicationError("VALIDATION_ERROR", "Validation failed: %s".formatted(fieldOrConcept), reason);
    }

    public static ApplicationError unexpected(String context, String reason) {
        return new ApplicationError("UNEXPECTED_ERROR", "Unexpected error in %s".formatted(context), reason);
    }
}
