package com.bulkflow.supply.platform.u202212214.supply.infrastructure.persistence.jpa.repositories;

import com.bulkflow.supply.platform.u202212214.supply.infrastructure.persistence.jpa.entities.MaterialSiloPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data repository for silos.
 *
 * @author Oskar Sosa
 */
@Repository
public interface MaterialSiloPersistenceRepository extends JpaRepository<MaterialSiloPersistenceEntity, Long> {
}
