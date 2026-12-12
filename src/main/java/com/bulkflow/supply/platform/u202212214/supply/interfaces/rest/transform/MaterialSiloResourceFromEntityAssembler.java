package com.bulkflow.supply.platform.u202212214.supply.interfaces.rest.transform;

import com.bulkflow.supply.platform.u202212214.shared.interfaces.rest.transform.MaterialQuantityResourceFromValueObjectAssembler;
import com.bulkflow.supply.platform.u202212214.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u202212214.supply.interfaces.rest.resources.MaterialSiloResource;

/**
 * Converts a MaterialSilo into a resource.
 *
 * @author Oskar Sosa
 */
public final class MaterialSiloResourceFromEntityAssembler {
    private MaterialSiloResourceFromEntityAssembler() {
    }

    public static MaterialSiloResource toResourceFromEntity(MaterialSilo silo) {
        return new MaterialSiloResource(
                silo.getId(),
                silo.getSiloCode(),
                silo.getLocationCode(),
                MaterialQuantityResourceFromValueObjectAssembler.toResourceFromValueObject(silo.getAvailableQuantity()),
                silo.getActiveOrderId(),
                silo.getSiloStatus().name());
    }
}
