package com.bulkflow.supply.platform.u202212214.supply.application.queryservices;

import com.bulkflow.supply.platform.u202212214.supply.application.queries.GetAllMaterialSilosQuery;
import com.bulkflow.supply.platform.u202212214.supply.domain.model.aggregates.MaterialSilo;

import java.util.List;

/**
 * Query service contract for material silos.
 *
 * @author Oskar Sosa
 */
public interface MaterialSiloQueryService {
    List<MaterialSilo> handle(GetAllMaterialSilosQuery query);
}
