package com.bulkflow.supply.platform.u202212214.supply.infrastructure.persistence.jpa.entities;

import com.bulkflow.supply.platform.u202212214.shared.domain.model.valueobjects.MaterialUnit;
import com.bulkflow.supply.platform.u202212214.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.bulkflow.supply.platform.u202212214.supply.domain.model.valueobjects.DispatchStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * JPA entity for dispatch orders.
 *
 * @author Oskar Sosa
 */
@Entity
@Table(name = "dispatch_orders")
@Getter
@Setter
@NoArgsConstructor
public class DispatchOrderPersistenceEntity extends AuditableAbstractPersistenceEntity {
    @Column(nullable = false)
    private Long siloId;

    @Column(nullable = false)
    private String productionLineCode;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal requestedQuantityAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MaterialUnit requestedQuantityUnit;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DispatchStatus dispatchStatus;

    @Column(nullable = false)
    private LocalDateTime requestedAt;
}
