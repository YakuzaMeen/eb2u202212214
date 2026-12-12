package com.bulkflow.supply.platform.u202212214.shared.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * Material quantity resource.
 *
 * @author Oskar Sosa
 */
@Schema(name = "MaterialQuantity", description = "Quantity of raw material")
public record MaterialQuantityResource(
        @Schema(description = "Amount of material", example = "3250.75") BigDecimal amount,
        @Schema(description = "Unit of mass", example = "KG", allowableValues = {"KG", "TON"}) String unit) {
}
