package com.bulkflow.supply.platform.u202212214.supply.interfaces.rest.resources;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.bulkflow.supply.platform.u202212214.shared.interfaces.rest.resources.MaterialQuantityResource;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * Dispatch order response.
 *
 * @author Oskar Sosa
 */
@Schema(name = "DispatchOrderResponse", description = "Dispatch order information")
public record DispatchOrderResource(
        Long id,
        Long siloId,
        String productionLineCode,
        MaterialQuantityResource requestedQuantity,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime requestedAt,
        String dispatchStatus) {
}
