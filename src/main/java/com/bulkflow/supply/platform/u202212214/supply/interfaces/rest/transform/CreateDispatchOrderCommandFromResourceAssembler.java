package com.bulkflow.supply.platform.u202212214.supply.interfaces.rest.transform;

import com.bulkflow.supply.platform.u202212214.shared.interfaces.rest.transform.MaterialQuantityFromResourceAssembler;
import com.bulkflow.supply.platform.u202212214.supply.application.commands.CreateDispatchOrderCommand;
import com.bulkflow.supply.platform.u202212214.supply.interfaces.rest.resources.CreateDispatchOrderResource;

/**
 * Converts a CreateDispatchOrderResource into a command.
 *
 * @author Oskar Sosa
 */
public final class CreateDispatchOrderCommandFromResourceAssembler {
    private CreateDispatchOrderCommandFromResourceAssembler() {
    }

    public static CreateDispatchOrderCommand toCommandFromResource(CreateDispatchOrderResource resource) {
        return new CreateDispatchOrderCommand(
                resource.siloId(),
                resource.productionLineCode(),
                MaterialQuantityFromResourceAssembler.toValueObjectFromResource(resource.requestedQuantity()),
                resource.requestedAt());
    }
}
