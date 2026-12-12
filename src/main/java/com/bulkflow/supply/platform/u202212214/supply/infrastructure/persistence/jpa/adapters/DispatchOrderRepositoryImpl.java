package com.bulkflow.supply.platform.u202212214.supply.infrastructure.persistence.jpa.adapters;

import com.bulkflow.supply.platform.u202212214.shared.infrastructure.events.DomainEventPublisher;
import com.bulkflow.supply.platform.u202212214.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u202212214.supply.domain.repositories.DispatchOrderRepository;
import com.bulkflow.supply.platform.u202212214.supply.infrastructure.persistence.jpa.assemblers.DispatchOrderPersistenceAssembler;
import com.bulkflow.supply.platform.u202212214.supply.infrastructure.persistence.jpa.repositories.DispatchOrderPersistenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

/**
 * Repository adapter that persists dispatch orders and publishes their events.
 *
 * @author Oskar Sosa
 */
@Repository
@RequiredArgsConstructor
public class DispatchOrderRepositoryImpl implements DispatchOrderRepository {
    private final DispatchOrderPersistenceRepository persistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    @Override
    public DispatchOrder save(DispatchOrder order) {
        var saved = persistenceRepository.save(DispatchOrderPersistenceAssembler.toPersistenceFromDomain(order));
        order.markAsPersisted(saved.getId());
        domainEventPublisher.publishAndClearEvents(order);
        return DispatchOrderPersistenceAssembler.toDomainFromPersistence(saved);
    }
}
