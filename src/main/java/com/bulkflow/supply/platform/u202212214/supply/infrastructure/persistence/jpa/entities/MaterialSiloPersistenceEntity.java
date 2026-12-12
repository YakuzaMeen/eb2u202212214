package com.bulkflow.supply.platform.u202212214.supply.infrastructure.persistence.jpa.entities;

import com.bulkflow.supply.platform.u202212214.shared.domain.model.valueobjects.MaterialUnit;
import com.bulkflow.supply.platform.u202212214.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * JPA entity for silos, with optimistic locking.
 *
 * @author Oskar Sosa
 */
@Entity
@Table(name = "material_silos")
@Getter
@Setter
@NoArgsConstructor
public class MaterialSiloPersistenceEntity extends AuditableAbstractPersistenceEntity {
    @Column(nullable = false, unique = true)
    private String siloCode;

    @Column(nullable = false)
    private String locationCode;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal availableQuantityAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MaterialUnit availableQuantityUnit;

    private Long activeOrderId;

    @Version
    private Long version;
}
