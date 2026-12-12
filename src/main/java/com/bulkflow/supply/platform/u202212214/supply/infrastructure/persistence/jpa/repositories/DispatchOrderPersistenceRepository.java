package com.bulkflow.supply.platform.u202212214.supply.infrastructure.persistence.jpa.repositories;

import com.bulkflow.supply.platform.u202212214.supply.infrastructure.persistence.jpa.entities.DispatchOrderPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data repository for dispatch orders.
 *
 * @author Oskar Sosa
 */
@Repository
public interface DispatchOrderPersistenceRepository extends JpaRepository<DispatchOrderPersistenceEntity, Long> {
}
