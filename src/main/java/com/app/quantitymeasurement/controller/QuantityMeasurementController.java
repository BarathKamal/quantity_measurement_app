package com.app.quantitymeasurement.controller;

import com.app.quantitymeasurement.entity.QuantityInputDTO;
import com.app.quantitymeasurement.entity.QuantityMeasurementDTO;
import com.app.quantitymeasurement.service.IQuantityMeasurementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// uc17: versioned REST endpoints for quantity operations and operation history
/** Exposes quantity operations and history through REST endpoints.
 * Provides the implementation and public behavior for this source file.
 */
@RestController
@RequestMapping("/api/v1/quantities")
@Tag(name = "Quantity Measurements",
        description = "REST API for quantity measurement operations")
public class QuantityMeasurementController {

    private final IQuantityMeasurementService service;

    public QuantityMeasurementController(IQuantityMeasurementService service) {
        this.service = service;
    }

    @PostMapping("/compare")
    @Operation(summary = "Compare two quantities")
    public ResponseEntity<QuantityMeasurementDTO> compare(
            @Valid @RequestBody QuantityInputDTO input) {
        return ResponseEntity.ok(service.compare(input));
    }

    @PostMapping("/convert")
    @Operation(summary = "Convert a quantity to another unit")
    public ResponseEntity<QuantityMeasurementDTO> convert(
            @Valid @RequestBody QuantityInputDTO input,
            @RequestParam(required = false) String targetUnit) {
        applyTargetUnit(input, targetUnit);
        return ResponseEntity.ok(service.convert(input));
    }

    @PostMapping("/add")
    @Operation(summary = "Add two quantities")
    public ResponseEntity<QuantityMeasurementDTO> add(
            @Valid @RequestBody QuantityInputDTO input,
            @RequestParam(required = false) String targetUnit) {
        applyTargetUnit(input, targetUnit);
        return ResponseEntity.ok(service.add(input));
    }

    @PostMapping("/subtract")
    @Operation(summary = "Subtract two quantities")
    public ResponseEntity<QuantityMeasurementDTO> subtract(
            @Valid @RequestBody QuantityInputDTO input,
            @RequestParam(required = false) String targetUnit) {
        applyTargetUnit(input, targetUnit);
        return ResponseEntity.ok(service.subtract(input));
    }

    @PostMapping("/divide")
    @Operation(summary = "Divide two compatible quantities")
    public ResponseEntity<QuantityMeasurementDTO> divide(
            @Valid @RequestBody QuantityInputDTO input) {
        return ResponseEntity.ok(service.divide(input));
    }

    @GetMapping("/history")
    @Operation(summary = "Get all quantity operation history")
    public ResponseEntity<List<QuantityMeasurementDTO>> getHistory() {
        return ResponseEntity.ok(service.getAllMeasurements());
    }

    @GetMapping("/history/operation/{operation}")
    @Operation(summary = "Get history for one operation")
    public ResponseEntity<List<QuantityMeasurementDTO>> getOperationHistory(
            @PathVariable String operation) {
        return ResponseEntity.ok(service.getMeasurementsByOperation(operation));
    }

    @GetMapping("/history/type/{measurementType}")
    @Operation(summary = "Get history for one measurement type")
    public ResponseEntity<List<QuantityMeasurementDTO>> getTypeHistory(
            @PathVariable String measurementType) {
        return ResponseEntity.ok(service.getMeasurementsByType(measurementType));
    }

    @GetMapping("/history/errors")
    @Operation(summary = "Get failed quantity operation history")
    public ResponseEntity<List<QuantityMeasurementDTO>> getErrorHistory() {
        return ResponseEntity.ok(service.getErrorHistory());
    }

    @GetMapping("/count")
    @Operation(summary = "Get the total quantity operation count")
    public ResponseEntity<Long> getTotalCount() {
        return ResponseEntity.ok(service.getTotalCount());
    }

    @GetMapping("/count/{operation}")
    @Operation(summary = "Get operation count for one operation type")
    public ResponseEntity<Long> getOperationCount(
            @PathVariable String operation) {
        return ResponseEntity.ok(service.getCountByOperation(operation));
    }

    @DeleteMapping("/history")
    @Operation(summary = "Delete all operation history")
    public ResponseEntity<Void> deleteHistory() {
        service.deleteAllMeasurements();
        return ResponseEntity.noContent().build();
    }

    private static void applyTargetUnit(QuantityInputDTO input, String targetUnit) {
        if (targetUnit != null && !targetUnit.isBlank()) {
            if (input == null || input.getThisQuantityDTO() == null) {
                throw new IllegalArgumentException(
                        "thisQuantityDTO is required when targetUnit is specified");
            }
            input.setTargetUnitDTO(new com.app.quantitymeasurement.entity.QuantityDTO(
                    0.0, targetUnit,
                    input.getThisQuantityDTO().getMeasurementType()));
        }
    }
}
