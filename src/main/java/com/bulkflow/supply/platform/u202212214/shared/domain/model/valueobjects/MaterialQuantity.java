package com.bulkflow.supply.platform.u202212214.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Immutable quantity of raw material in KG or TON.
 *
 * @author Oskar Sosa
 */
public record MaterialQuantity(BigDecimal amount, MaterialUnit unit) {
    private static final int SCALE = 2;
    private static final int MAX_PRECISION = 15;

    public MaterialQuantity {
        if (amount == null || unit == null) {
            throw new IllegalArgumentException("amount and unit are required");
        }
        if (amount.signum() < 0) {
            throw new IllegalArgumentException("amount must not be negative");
        }
        if (amount.stripTrailingZeros().scale() > SCALE) {
            throw new IllegalArgumentException("amount supports at most %d decimals".formatted(SCALE));
        }
        amount = amount.setScale(SCALE, RoundingMode.UNNECESSARY);
        if (amount.precision() > MAX_PRECISION) {
            throw new IllegalArgumentException("amount exceeds DECIMAL(15,2)");
        }
    }

    public boolean isPositive() {
        return amount.signum() > 0;
    }

    public boolean hasSameUnit(MaterialQuantity other) {
        return unit == other.unit;
    }

    public boolean isGreaterThan(MaterialQuantity other) {
        return amount.compareTo(other.amount) > 0;
    }

    /**
     * Subtracts a quantity of the same unit.
     *
     * @param other the quantity to subtract
     * @return the resulting quantity
     */
    public MaterialQuantity subtract(MaterialQuantity other) {
        if (!hasSameUnit(other)) {
            throw new IllegalArgumentException("units must match");
        }
        return new MaterialQuantity(amount.subtract(other.amount), unit);
    }
}
