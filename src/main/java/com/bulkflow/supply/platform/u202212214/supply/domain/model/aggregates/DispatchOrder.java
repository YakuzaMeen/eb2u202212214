package com.bulkflow.supply.platform.u202212214.supply.domain.model.aggregates;

import com.bulkflow.supply.platform.u202212214.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.bulkflow.supply.platform.u202212214.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u202212214.supply.domain.model.events.DispatchOrderCreatedEvent;
import com.bulkflow.supply.platform.u202212214.supply.domain.model.valueobjects.DispatchStatus;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.regex.Pattern;

/**
 * Dispatch order aggregate root.
 *
 * @author Oskar Sosa
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class DispatchOrder extends AbstractDomainAggregateRoot<DispatchOrder> {
    private static final Pattern PRODUCTION_LINE_CODE = Pattern.compile("^[A-Z]{3}\\d{3}$");
    private static final ZoneId LIMA = ZoneId.of("America/Lima");

    private Long id;
    private Long siloId;
    private String productionLineCode;
    private MaterialQuantity requestedQuantity;
    private DispatchStatus dispatchStatus;
    private LocalDateTime requestedAt;

    /**
     * Creates a pending dispatch order.
     *
     * @param siloId             the target silo
     * @param productionLineCode the production line code
     * @param requestedQuantity  the quantity to commit
     * @param requestedAt        the request time in Lima
     */
    public DispatchOrder(Long siloId, String productionLineCode, MaterialQuantity requestedQuantity,
                         LocalDateTime requestedAt) {
        if (siloId == null || siloId <= 0) {
            throw new IllegalArgumentException("siloId must be positive");
        }
        if (productionLineCode == null || !PRODUCTION_LINE_CODE.matcher(productionLineCode).matches()) {
            throw new IllegalArgumentException("productionLineCode must be 3 uppercase letters and 3 digits");
        }
        if (requestedQuantity == null || !requestedQuantity.isPositive()) {
            throw new IllegalArgumentException("requestedQuantity must be greater than zero");
        }
        if (requestedAt == null || requestedAt.isAfter(LocalDateTime.now(LIMA))) {
            throw new IllegalArgumentException("requestedAt is required and cannot be in the future");
        }
        this.siloId = siloId;
        this.productionLineCode = productionLineCode;
        this.requestedQuantity = requestedQuantity;
        this.dispatchStatus = DispatchStatus.PENDING;
        this.requestedAt = requestedAt;
    }

    public static DispatchOrder reconstitute(Long id, Long siloId, String productionLineCode,
                                             MaterialQuantity requestedQuantity, DispatchStatus dispatchStatus,
                                             LocalDateTime requestedAt) {
        return new DispatchOrder(id, siloId, productionLineCode, requestedQuantity, dispatchStatus, requestedAt);
    }

    /**
     * Assigns the generated id and registers the creation event.
     *
     * @param generatedId the generated identifier
     */
    public void markAsPersisted(Long generatedId) {
        this.id = generatedId;
        registerDomainEvent(new DispatchOrderCreatedEvent(siloId, generatedId, requestedQuantity, requestedAt));
    }
}
