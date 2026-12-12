package com.bulkflow.supply.platform.u202212214.supply.interfaces.rest.resources;

import com.bulkflow.supply.platform.u202212214.shared.interfaces.rest.resources.MaterialQuantityResource;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Material silo response.
 *
 * @author Oskar Sosa
 */
@Schema(name = "MaterialSiloResponse", description = "Material silo information")
public record MaterialSiloResource(
        Long id,
        String siloCode,
        String locationCode,
        MaterialQuantityResource availableQuantity,
        Long activeOrderId,
        String siloStatus) {
}
