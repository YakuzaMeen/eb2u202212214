package com.bulkflow.supply.platform.u202212214.supply.application.internal.commandservices;

import com.bulkflow.supply.platform.u202212214.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.u202212214.shared.application.result.Result;
import com.bulkflow.supply.platform.u202212214.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u202212214.shared.domain.model.valueobjects.MaterialUnit;
import com.bulkflow.supply.platform.u202212214.supply.application.commandservices.MaterialSiloCommandService;
import com.bulkflow.supply.platform.u202212214.supply.application.commands.AssignDispatchOrderToSiloCommand;
import com.bulkflow.supply.platform.u202212214.supply.application.commands.SeedMaterialSilosCommand;
import com.bulkflow.supply.platform.u202212214.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u202212214.supply.domain.repositories.MaterialSiloRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Commits quantities to orders and seeds the initial silos.
 *
 * @author Oskar Sosa
 */
@Service
@RequiredArgsConstructor
public class MaterialSiloCommandServiceImpl implements MaterialSiloCommandService {
    private final MaterialSiloRepository materialSiloRepository;

    @Override
    @Transactional
    public Result<Long, ApplicationError> handle(AssignDispatchOrderToSiloCommand command) {
        var found = materialSiloRepository.findById(command.siloId());
        if (found.isEmpty()) {
            return Result.failure(SupplyApplicationErrors.siloNotFound(command.siloId()));
        }
        var silo = found.get();
        if (silo.isAssignedTo(command.orderId())) {
            return Result.success(silo.getId());
        }
        var rejection = silo.checkDispatch(command.requestedQuantity());
        if (rejection.isPresent()) {
            return Result.failure(SupplyApplicationErrors.fromRejection(rejection.get()));
        }
        silo.assignOrder(command.orderId(), command.requestedQuantity());
        return Result.success(materialSiloRepository.save(silo).getId());
    }

    @Override
    @Transactional
    public void handle(SeedMaterialSilosCommand command) {
        if (materialSiloRepository.count() > 0) {
            return;
        }
        List.of(
                new MaterialSilo("BF-530001", "PLT01", quantity("18000", MaterialUnit.KG)),
                new MaterialSilo("BF-530002", "PLT02", quantity("62.5", MaterialUnit.TON)),
                new MaterialSilo("BF-530003", "PLT03", quantity("0", MaterialUnit.KG)),
                new MaterialSilo("BF-530004", "PLT04", quantity("8750.25", MaterialUnit.KG))
        ).forEach(materialSiloRepository::save);
    }

    private static MaterialQuantity quantity(String amount, MaterialUnit unit) {
        return new MaterialQuantity(new BigDecimal(amount), unit);
    }
}
