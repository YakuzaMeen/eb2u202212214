package com.bulkflow.supply.platform.u202212214.supply.interfaces.rest;

import com.bulkflow.supply.platform.u202212214.shared.interfaces.rest.transform.ResponseEntityAssembler;
import com.bulkflow.supply.platform.u202212214.supply.application.commandservices.DispatchOrderCommandService;
import com.bulkflow.supply.platform.u202212214.supply.interfaces.rest.resources.CreateDispatchOrderResource;
import com.bulkflow.supply.platform.u202212214.supply.interfaces.rest.resources.DispatchOrderResource;
import com.bulkflow.supply.platform.u202212214.supply.interfaces.rest.transform.CreateDispatchOrderCommandFromResourceAssembler;
import com.bulkflow.supply.platform.u202212214.supply.interfaces.rest.transform.DispatchOrderResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * REST controller for dispatch orders.
 *
 * @author Oskar Sosa
 */
@RestController
@RequestMapping(value = "/api/v1/dispatch-orders", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Dispatch Orders", description = "Dispatch order endpoints")
@RequiredArgsConstructor
public class DispatchOrdersController {
    private final DispatchOrderCommandService dispatchOrderCommandService;

    /**
     * Registers a dispatch order.
     *
     * @param resource the order data
     * @return the created order or a problem detail
     */
    @PostMapping
    @Operation(summary = "Register a dispatch order",
            description = "Commits the requested quantity of a silo and assigns its discharge point.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Dispatch order created",
                    content = @Content(schema = @Schema(implementation = DispatchOrderResource.class))),
            @ApiResponse(responseCode = "400", description = "Invalid data"),
            @ApiResponse(responseCode = "404", description = "Silo not found"),
            @ApiResponse(responseCode = "409", description = "Silo unavailable or concurrent update"),
            @ApiResponse(responseCode = "422", description = "Unit mismatch or insufficient quantity")
    })
    public ResponseEntity<?> createDispatchOrder(@RequestBody CreateDispatchOrderResource resource) {
        var command = CreateDispatchOrderCommandFromResourceAssembler.toCommandFromResource(resource);
        return ResponseEntityAssembler.toResponseEntityFromResult(
                dispatchOrderCommandService.handle(command),
                DispatchOrderResourceFromEntityAssembler::toResourceFromEntity,
                HttpStatus.CREATED);
    }
}
