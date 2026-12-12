package com.bulkflow.supply.platform.u202212214.supply.domain.model.events;

import com.bulkflow.supply.platform.u202212214.shared.domain.model.valueobjects.MaterialQuantity;

import java.time.LocalDateTime;

/**
 * Domain event published when a dispatch order is registered.
 *
 * @author Oskar Sosa
 */
public record DispatchOrderCreatedEvent(
        Long siloId,
        Long orderId,
        MaterialQuantity requestedQuantity,
        LocalDateTime requestedAt) {
}
