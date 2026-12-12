package com.bulkflow.supply.platform.u202212214.shared.interfaces.rest.transform;

import com.bulkflow.supply.platform.u202212214.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u202212214.shared.domain.model.valueobjects.MaterialUnit;
import com.bulkflow.supply.platform.u202212214.shared.interfaces.rest.resources.MaterialQuantityResource;

/**
 * Converts a MaterialQuantityResource into a MaterialQuantity.
 *
 * @author Oskar Sosa
 */
public final class MaterialQuantityFromResourceAssembler {
    private MaterialQuantityFromResourceAssembler() {
    }

    public static MaterialQuantity toValueObjectFromResource(MaterialQuantityResource resource) {
        if (resource == null) {
            return null;
        }
        var unit = resource.unit() == null ? null : MaterialUnit.valueOf(resource.unit());
        return new MaterialQuantity(resource.amount(), unit);
    }
}
