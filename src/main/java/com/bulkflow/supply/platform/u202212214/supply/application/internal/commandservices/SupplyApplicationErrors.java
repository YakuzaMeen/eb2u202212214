package com.bulkflow.supply.platform.u202212214.supply.application.internal.commandservices;

import com.bulkflow.supply.platform.u202212214.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.u202212214.supply.domain.model.valueobjects.DispatchRejection;

/**
 * Factory of the supply application errors.
 *
 * @author Oskar Sosa
 */
final class SupplyApplicationErrors {
    private SupplyApplicationErrors() {
    }

    static ApplicationError siloNotFound(Long siloId) {
        return new ApplicationError("MATERIAL_SILO_NOT_FOUND", "Material silo not found.", String.valueOf(siloId));
    }

    static ApplicationError fromRejection(DispatchRejection rejection) {
        return switch (rejection) {
            case SILO_UNAVAILABLE ->
                    new ApplicationError("MATERIAL_SILO_UNAVAILABLE_CONFLICT", "Material silo is unavailable.");
            case UNIT_MISMATCH ->
                    new ApplicationError("UNIT_MISMATCH", "Requested unit does not match the silo unit.");
            case INSUFFICIENT_QUANTITY ->
                    new ApplicationError("INSUFFICIENT_QUANTITY", "Insufficient available material quantity.");
        };
    }
}
