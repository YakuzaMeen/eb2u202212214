package com.bulkflow.supply.platform.u202212214.supply.application.internal.eventhandlers;

import com.bulkflow.supply.platform.u202212214.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.u202212214.shared.application.result.ApplicationErrorException;
import com.bulkflow.supply.platform.u202212214.shared.application.result.Result;
import com.bulkflow.supply.platform.u202212214.supply.application.commandservices.MaterialSiloCommandService;
import com.bulkflow.supply.platform.u202212214.supply.application.commands.AssignDispatchOrderToSiloCommand;
import com.bulkflow.supply.platform.u202212214.supply.domain.model.events.DispatchOrderCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * Synchronous handler that commits the silo quantity for a new order.
 *
 * @author Oskar Sosa
 */
@Service
@RequiredArgsConstructor
public class DispatchOrderCreatedEventHandler {
    private final MaterialSiloCommandService materialSiloCommandService;

    @EventListener
    public void on(DispatchOrderCreatedEvent event) {
        var command = new AssignDispatchOrderToSiloCommand(event.siloId(), event.orderId(), event.requestedQuantity());
        if (materialSiloCommandService.handle(command) instanceof Result.Failure<Long, ApplicationError>(var error)) {
            throw new ApplicationErrorException(error);
        }
    }
}
