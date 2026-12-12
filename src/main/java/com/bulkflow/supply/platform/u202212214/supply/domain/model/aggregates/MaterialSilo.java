package com.bulkflow.supply.platform.u202212214.supply.domain.model.aggregates;

import com.bulkflow.supply.platform.u202212214.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.bulkflow.supply.platform.u202212214.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u202212214.supply.domain.model.valueobjects.DispatchRejection;
import com.bulkflow.supply.platform.u202212214.supply.domain.model.valueobjects.SiloStatus;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Material silo aggregate root with a single discharge point.
 *
 * @author Oskar Sosa
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class MaterialSilo extends AbstractDomainAggregateRoot<MaterialSilo> {
    private static final Pattern SILO_CODE = Pattern.compile("^BF-\\d{6}$");

    private Long id;
    private String siloCode;
    private String locationCode;
    private MaterialQuantity availableQuantity;
    private Long activeOrderId;
    private Long version;

    public MaterialSilo(String siloCode, String locationCode, MaterialQuantity availableQuantity) {
        if (siloCode == null || !SILO_CODE.matcher(siloCode).matches()) {
            throw new IllegalArgumentException("siloCode must match BF-XXXXXX");
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("locationCode is required");
        }
        if (availableQuantity == null) {
            throw new IllegalArgumentException("availableQuantity is required");
        }
        this.siloCode = siloCode;
        this.locationCode = locationCode;
        this.availableQuantity = availableQuantity;
    }

    public static MaterialSilo reconstitute(Long id, String siloCode, String locationCode,
                                            MaterialQuantity availableQuantity, Long activeOrderId, Long version) {
        return new MaterialSilo(id, siloCode, locationCode, availableQuantity, activeOrderId, version);
    }

    public SiloStatus getSiloStatus() {
        return availableQuantity.isPositive() && activeOrderId == null ? SiloStatus.AVAILABLE : SiloStatus.UNAVAILABLE;
    }

    public boolean isEligibleForDispatch() {
        return getSiloStatus() == SiloStatus.AVAILABLE;
    }

    public boolean isAssignedTo(Long orderId) {
        return orderId.equals(activeOrderId);
    }

    /**
     * Checks whether the silo can serve a quantity.
     *
     * @param requested the requested quantity
     * @return the rejection reason, or empty when it can serve it
     */
    public Optional<DispatchRejection> checkDispatch(MaterialQuantity requested) {
        if (!isEligibleForDispatch()) {
            return Optional.of(DispatchRejection.SILO_UNAVAILABLE);
        }
        if (!requested.hasSameUnit(availableQuantity)) {
            return Optional.of(DispatchRejection.UNIT_MISMATCH);
        }
        if (requested.isGreaterThan(availableQuantity)) {
            return Optional.of(DispatchRejection.INSUFFICIENT_QUANTITY);
        }
        return Optional.empty();
    }

    /**
     * Commits a quantity to an order and occupies the discharge point.
     *
     * @param orderId   the order id
     * @param requested the quantity to commit
     */
    public void assignOrder(Long orderId, MaterialQuantity requested) {
        checkDispatch(requested).ifPresent(reason -> {
            throw new IllegalStateException("Dispatch rejected: " + reason);
        });
        this.availableQuantity = availableQuantity.subtract(requested);
        this.activeOrderId = orderId;
    }
}
