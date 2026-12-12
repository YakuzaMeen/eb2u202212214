package com.bulkflow.supply.platform.u202212214.supply.application.internal.queryservices;

import com.bulkflow.supply.platform.u202212214.supply.application.queries.GetAllMaterialSilosQuery;
import com.bulkflow.supply.platform.u202212214.supply.application.queryservices.MaterialSiloQueryService;
import com.bulkflow.supply.platform.u202212214.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u202212214.supply.domain.repositories.MaterialSiloRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Retrieves material silos.
 *
 * @author Oskar Sosa
 */
@Service
@RequiredArgsConstructor
public class MaterialSiloQueryServiceImpl implements MaterialSiloQueryService {
    private final MaterialSiloRepository materialSiloRepository;

    @Override
    public List<MaterialSilo> handle(GetAllMaterialSilosQuery query) {
        return materialSiloRepository.findAll();
    }
}
