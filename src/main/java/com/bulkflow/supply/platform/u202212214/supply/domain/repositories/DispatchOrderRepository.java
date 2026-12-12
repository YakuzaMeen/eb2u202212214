package com.bulkflow.supply.platform.u202212214.supply.domain.repositories;

import com.bulkflow.supply.platform.u202212214.supply.domain.model.aggregates.DispatchOrder;

/**
 * Domain repository port for dispatch orders.
 *
 * @author Oskar Sosa
 */
public interface DispatchOrderRepository {
    DispatchOrder save(DispatchOrder order);
}
