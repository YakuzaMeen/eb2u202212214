package com.bulkflow.supply.platform.u202212214.supply.application.commandservices;

import com.bulkflow.supply.platform.u202212214.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.u202212214.shared.application.result.Result;
import com.bulkflow.supply.platform.u202212214.supply.application.commands.CreateDispatchOrderCommand;
import com.bulkflow.supply.platform.u202212214.supply.domain.model.aggregates.DispatchOrder;

/**
 * Command service contract for dispatch orders.
 *
 * @author Oskar Sosa
 */
public interface DispatchOrderCommandService {
    /**
     * Registers a dispatch order.
     *
     * @param command the order data
     * @return the created order or an application error
     */
    Result<DispatchOrder, ApplicationError> handle(CreateDispatchOrderCommand command);
}
