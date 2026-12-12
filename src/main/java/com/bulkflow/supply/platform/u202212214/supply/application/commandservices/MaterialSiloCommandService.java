package com.bulkflow.supply.platform.u202212214.supply.application.commandservices;

import com.bulkflow.supply.platform.u202212214.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.u202212214.shared.application.result.Result;
import com.bulkflow.supply.platform.u202212214.supply.application.commands.AssignDispatchOrderToSiloCommand;
import com.bulkflow.supply.platform.u202212214.supply.application.commands.SeedMaterialSilosCommand;
import com.bulkflow.supply.platform.u202212214.supply.domain.model.aggregates.MaterialSilo;

/**
 * Command service contract for material silos.
 *
 * @author Oskar Sosa
 */
public interface MaterialSiloCommandService {
    /**
     * Commits a quantity of a silo to an order.
     *
     * @param command the silo, order and quantity
     * @return the silo id or an application error
     */
    Result<Long, ApplicationError> handle(AssignDispatchOrderToSiloCommand command);

    void handle(SeedMaterialSilosCommand command);
}
