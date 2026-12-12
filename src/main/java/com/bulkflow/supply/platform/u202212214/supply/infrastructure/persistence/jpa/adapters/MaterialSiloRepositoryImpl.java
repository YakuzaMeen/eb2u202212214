package com.bulkflow.supply.platform.u202212214.supply.infrastructure.persistence.jpa.adapters;

import com.bulkflow.supply.platform.u202212214.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u202212214.supply.domain.repositories.MaterialSiloRepository;
import com.bulkflow.supply.platform.u202212214.supply.infrastructure.persistence.jpa.assemblers.MaterialSiloPersistenceAssembler;
import com.bulkflow.supply.platform.u202212214.supply.infrastructure.persistence.jpa.repositories.MaterialSiloPersistenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository adapter that persists silos with Spring Data JPA.
 *
 * @author Oskar Sosa
 */
@Repository
@RequiredArgsConstructor
public class MaterialSiloRepositoryImpl implements MaterialSiloRepository {
    private final MaterialSiloPersistenceRepository persistenceRepository;

    @Override
    public Optional<MaterialSilo> findById(Long id) {
        return persistenceRepository.findById(id).map(MaterialSiloPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<MaterialSilo> findAll() {
        return persistenceRepository.findAll().stream()
                .map(MaterialSiloPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    public long count() {
        return persistenceRepository.count();
    }

    @Override
    public MaterialSilo save(MaterialSilo silo) {
        var saved = persistenceRepository.saveAndFlush(MaterialSiloPersistenceAssembler.toPersistenceFromDomain(silo));
        return MaterialSiloPersistenceAssembler.toDomainFromPersistence(saved);
    }
}
