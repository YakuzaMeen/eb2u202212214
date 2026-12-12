package com.bulkflow.supply.platform.u202212214.supply.interfaces.rest.transform;

import com.bulkflow.supply.platform.u202212214.shared.interfaces.rest.transform.MaterialQuantityResourceFromValueObjectAssembler;
import com.bulkflow.supply.platform.u202212214.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u202212214.supply.interfaces.rest.resources.DispatchOrderResource;

/**
 * Converts a DispatchOrder into a resource.
 *
 * @author Oskar Sosa
 */
public final class DispatchOrderResourceFromEntityAssembler {
    private DispatchOrderResourceFromEntityAssembler() {
    }

    public static DispatchOrderResource toResourceFromEntity(DispatchOrder order) {
        return new DispatchOrderResource(
                order.getId(),
                order.getSiloId(),
                order.getProductionLineCode(),
                MaterialQuantityResourceFromValueObjectAssembler.toResourceFromValueObject(order.getRequestedQuantity()),
                order.getRequestedAt(),
                order.getDispatchStatus().name());
    }
}
