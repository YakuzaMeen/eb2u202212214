package com.bulkflow.supply.platform.u202212214.supply.interfaces.rest;

import com.bulkflow.supply.platform.u202212214.supply.application.queries.GetAllMaterialSilosQuery;
import com.bulkflow.supply.platform.u202212214.supply.application.queryservices.MaterialSiloQueryService;
import com.bulkflow.supply.platform.u202212214.supply.interfaces.rest.resources.MaterialSiloResource;
import com.bulkflow.supply.platform.u202212214.supply.interfaces.rest.transform.MaterialSiloResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * REST controller for material silos.
 *
 * @author Oskar Sosa
 */
@RestController
@RequestMapping(value = "/api/v1/material-silos", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Material Silos", description = "Material silo endpoints")
@RequiredArgsConstructor
public class MaterialSilosController {
    private final MaterialSiloQueryService materialSiloQueryService;

    /**
     * Retrieves all material silos.
     *
     * @return the silos with their computed status
     */
    @GetMapping
    @Operation(summary = "Get all material silos", description = "Returns every silo with its computed status.")
    @ApiResponse(responseCode = "200", description = "Silos retrieved")
    public ResponseEntity<List<MaterialSiloResource>> getAllMaterialSilos() {
        var silos = materialSiloQueryService.handle(new GetAllMaterialSilosQuery());
        return ResponseEntity.ok(silos.stream()
                .map(MaterialSiloResourceFromEntityAssembler::toResourceFromEntity)
                .toList());
    }
}
