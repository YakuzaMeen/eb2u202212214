package com.bulkflow.supply.platform.u202212214.supply.infrastructure.persistence.jpa.assemblers;

import com.bulkflow.supply.platform.u202212214.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u202212214.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u202212214.supply.infrastructure.persistence.jpa.entities.DispatchOrderPersistenceEntity;

/**
 * Maps dispatch orders between domain and persistence.
 *
 * @author Oskar Sosa
 */
public final class DispatchOrderPersistenceAssembler {
    private DispatchOrderPersistenceAssembler() {
    }

    public static DispatchOrder toDomainFromPersistence(DispatchOrderPersistenceEntity entity) {
        return DispatchOrder.reconstitute(entity.getId(), entity.getSiloId(), entity.getProductionLineCode(),
                new MaterialQuantity(entity.getRequestedQuantityAmount(), entity.getRequestedQuantityUnit()),
                entity.getDispatchStatus(), entity.getRequestedAt());
    }

    public static DispatchOrderPersistenceEntity toPersistenceFromDomain(DispatchOrder order) {
        var entity = new DispatchOrderPersistenceEntity();
        entity.setId(order.getId());
        entity.setSiloId(order.getSiloId());
        entity.setProductionLineCode(order.getProductionLineCode());
        entity.setRequestedQuantityAmount(order.getRequestedQuantity().amount());
        entity.setRequestedQuantityUnit(order.getRequestedQuantity().unit());
        entity.setDispatchStatus(order.getDispatchStatus());
        entity.setRequestedAt(order.getRequestedAt());
        return entity;
    }
}
