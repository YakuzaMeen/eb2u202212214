package com.bulkflow.supply.platform.u202212214.supply.application.commands;

import com.bulkflow.supply.platform.u202212214.shared.domain.model.valueobjects.MaterialQuantity;

import java.time.LocalDateTime;

/**
 * Command to register a dispatch order.
 *
 * @author Oskar Sosa
 */
public record CreateDispatchOrderCommand(
        Long siloId,
        String productionLineCode,
        MaterialQuantity requestedQuantity,
        LocalDateTime requestedAt) {
}
