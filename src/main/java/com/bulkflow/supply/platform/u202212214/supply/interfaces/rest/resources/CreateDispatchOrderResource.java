package com.bulkflow.supply.platform.u202212214.supply.interfaces.rest.resources;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.bulkflow.supply.platform.u202212214.shared.interfaces.rest.resources.MaterialQuantityResource;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * Request payload to register a dispatch order.
 *
 * @author Oskar Sosa
 */
@Schema(name = "CreateDispatchOrderRequest", description = "Request payload to register a dispatch order")
public record CreateDispatchOrderResource(
        @Schema(description = "Target silo identifier", example = "1") Long siloId,
        @Schema(description = "Production line code", example = "LIN583") String productionLineCode,
        MaterialQuantityResource requestedQuantity,
        @Schema(description = "Request date and time (America/Lima)", example = "2026-12-01 07:00:00")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime requestedAt) {
}
