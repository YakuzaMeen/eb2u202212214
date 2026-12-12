package com.bulkflow.supply.platform.u202212214.supply.application.commands;

import com.bulkflow.supply.platform.u202212214.shared.domain.model.valueobjects.MaterialQuantity;

/**
 * Command to commit a quantity of a silo to a dispatch order.
 *
 * @author Oskar Sosa
 */
public record AssignDispatchOrderToSiloCommand(Long siloId, Long orderId, MaterialQuantity requestedQuantity) {
}
