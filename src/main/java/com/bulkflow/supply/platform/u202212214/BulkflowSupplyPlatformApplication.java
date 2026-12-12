package com.bulkflow.supply.platform.u202212214;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Bootstrap class of the BulkFlow Supply Platform.
 *
 * @author Oskar Sosa
 */
@EnableJpaAuditing
@SpringBootApplication
public class BulkflowSupplyPlatformApplication {
    public static void main(String[] args) {
        SpringApplication.run(BulkflowSupplyPlatformApplication.class, args);
    }
}
