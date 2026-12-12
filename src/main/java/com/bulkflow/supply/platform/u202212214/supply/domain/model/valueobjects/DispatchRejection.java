package com.bulkflow.supply.platform.u202212214.supply.domain.model.valueobjects;

/**
 * Reasons why a silo cannot serve a requested quantity.
 *
 * @author Oskar Sosa
 */
public enum DispatchRejection {
    SILO_UNAVAILABLE,
    UNIT_MISMATCH,
    INSUFFICIENT_QUANTITY
}
