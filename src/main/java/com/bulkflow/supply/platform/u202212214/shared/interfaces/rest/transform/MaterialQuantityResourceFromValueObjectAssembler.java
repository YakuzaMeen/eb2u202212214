package com.bulkflow.supply.platform.u202212214.shared.interfaces.rest.transform;

import com.bulkflow.supply.platform.u202212214.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u202212214.shared.interfaces.rest.resources.MaterialQuantityResource;

/**
 * Converts a MaterialQuantity into a resource.
 *
 * @author Oskar Sosa
 */
public final class MaterialQuantityResourceFromValueObjectAssembler {
    private MaterialQuantityResourceFromValueObjectAssembler() {
    }

    public static MaterialQuantityResource toResourceFromValueObject(MaterialQuantity quantity) {
        return new MaterialQuantityResource(quantity.amount(), quantity.unit().name());
    }
}
