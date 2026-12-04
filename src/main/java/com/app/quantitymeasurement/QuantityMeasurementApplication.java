package com.app.quantitymeasurement;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// uc17: Spring Boot entry point for the quantity measurement REST service
/** Starts the Spring Boot quantity measurement application.
 * Provides the implementation and public behavior for this source file.
 */
@SpringBootApplication
@OpenAPIDefinition(info = @Info(
        title = "Quantity Measurement API",
        version = "v1",
        description = "REST API for quantity comparison, conversion, arithmetic, and history"))
public class QuantityMeasurementApplication {

    public static void main(String[] args) {
        SpringApplication.run(QuantityMeasurementApplication.class, args);
    }
}
