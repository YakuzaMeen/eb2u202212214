package com.bulkflow.supply.platform.u202212214.supply.application.internal.eventhandlers;

import com.bulkflow.supply.platform.u202212214.supply.application.commandservices.MaterialSiloCommandService;
import com.bulkflow.supply.platform.u202212214.supply.application.commands.SeedMaterialSilosCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * Seeds the initial data when the application is ready.
 *
 * @author Oskar Sosa
 */
@Service
@RequiredArgsConstructor
public class ApplicationReadyEventHandler {
    private final MaterialSiloCommandService materialSiloCommandService;

    @EventListener
    public void on(ApplicationReadyEvent event) {
        materialSiloCommandService.handle(new SeedMaterialSilosCommand());
    }
}
