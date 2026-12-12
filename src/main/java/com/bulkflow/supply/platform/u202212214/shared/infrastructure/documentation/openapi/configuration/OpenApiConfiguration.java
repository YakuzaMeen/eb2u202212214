package com.bulkflow.supply.platform.u202212214.shared.infrastructure.documentation.openapi.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI specification of the platform.
 *
 * @author Oskar Sosa
 */
@Configuration
public class OpenApiConfiguration {
    @Value("${spring.application.name}")
    private String applicationName;

    @Value("${documentation.application.description}")
    private String applicationDescription;

    @Value("${documentation.application.version}")
    private String applicationVersion;

    @Bean
    public OpenAPI bulkflowSupplyOpenApi() {
        return new OpenAPI().info(new Info()
                .title(applicationName)
                .description(applicationDescription)
                .version(applicationVersion));
    }
}
