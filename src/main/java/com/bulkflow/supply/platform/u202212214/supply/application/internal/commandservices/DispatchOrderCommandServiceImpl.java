package com.bulkflow.supply.platform.u202212214.supply.application.internal.commandservices;

import com.bulkflow.supply.platform.u202212214.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.u202212214.shared.application.result.ApplicationErrorException;
import com.bulkflow.supply.platform.u202212214.shared.application.result.Result;
import com.bulkflow.supply.platform.u202212214.supply.application.commandservices.DispatchOrderCommandService;
import com.bulkflow.supply.platform.u202212214.supply.application.commands.CreateDispatchOrderCommand;
import com.bulkflow.supply.platform.u202212214.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u202212214.supply.domain.repositories.DispatchOrderRepository;
import com.bulkflow.supply.platform.u202212214.supply.domain.repositories.MaterialSiloRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

/**
 * Registers dispatch orders and commits the silo quantity in one transaction.
 *
 * @author Oskar Sosa
 */
@Service
@RequiredArgsConstructor
public class DispatchOrderCommandServiceImpl implements DispatchOrderCommandService {
    private final DispatchOrderRepository dispatchOrderRepository;
    private final MaterialSiloRepository materialSiloRepository;

    @Override
    @Transactional
    public Result<DispatchOrder, ApplicationError> handle(CreateDispatchOrderCommand command) {
        var order = new DispatchOrder(command.siloId(), command.productionLineCode(),
                command.requestedQuantity(), command.requestedAt());
        var silo = materialSiloRepository.findById(command.siloId());
        if (silo.isEmpty()) {
            return Result.failure(SupplyApplicationErrors.siloNotFound(command.siloId()));
        }
        var rejection = silo.get().checkDispatch(command.requestedQuantity());
        if (rejection.isPresent()) {
            return Result.failure(SupplyApplicationErrors.fromRejection(rejection.get()));
        }
        try {
            return Result.success(dispatchOrderRepository.save(order));
        } catch (ApplicationErrorException e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return Result.failure(e.getError());
        }
    }
}
