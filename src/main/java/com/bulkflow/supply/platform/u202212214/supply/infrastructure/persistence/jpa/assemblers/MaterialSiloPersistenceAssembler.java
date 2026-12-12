package com.bulkflow.supply.platform.u202212214.supply.infrastructure.persistence.jpa.assemblers;

import com.bulkflow.supply.platform.u202212214.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u202212214.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u202212214.supply.infrastructure.persistence.jpa.entities.MaterialSiloPersistenceEntity;

/**
 * Maps silos between domain and persistence, keeping the version read.
 *
 * @author Oskar Sosa
 */
public final class MaterialSiloPersistenceAssembler {
    private MaterialSiloPersistenceAssembler() {
    }

    public static MaterialSilo toDomainFromPersistence(MaterialSiloPersistenceEntity entity) {
        return MaterialSilo.reconstitute(entity.getId(), entity.getSiloCode(), entity.getLocationCode(),
                new MaterialQuantity(entity.getAvailableQuantityAmount(), entity.getAvailableQuantityUnit()),
                entity.getActiveOrderId(), entity.getVersion());
    }

    public static MaterialSiloPersistenceEntity toPersistenceFromDomain(MaterialSilo silo) {
        var entity = new MaterialSiloPersistenceEntity();
        entity.setId(silo.getId());
        entity.setVersion(silo.getVersion());
        entity.setSiloCode(silo.getSiloCode());
        entity.setLocationCode(silo.getLocationCode());
        entity.setAvailableQuantityAmount(silo.getAvailableQuantity().amount());
        entity.setAvailableQuantityUnit(silo.getAvailableQuantity().unit());
        entity.setActiveOrderId(silo.getActiveOrderId());
        return entity;
    }
}
