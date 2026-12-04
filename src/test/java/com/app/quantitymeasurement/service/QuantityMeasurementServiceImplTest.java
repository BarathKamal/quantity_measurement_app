package com.app.quantitymeasurement.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.*;
import com.app.quantitymeasurement.entity.QuantityDTO;
import com.app.quantitymeasurement.entity.QuantityInputDTO;
import com.app.quantitymeasurement.entity.QuantityMeasurementEntity;
import com.app.quantitymeasurement.repository.QuantityMeasurementJpaRepository;
import java.util.List;
import org.junit.jupiter.api.Test;

/** Verifies quantity business rules and persistence delegation.
 * Covers successful operations, failures, and history access.
 */
class QuantityMeasurementServiceImplTest {
    private final QuantityMeasurementJpaRepository repository = mock(QuantityMeasurementJpaRepository.class);
    private final QuantityMeasurementServiceImpl service = new QuantityMeasurementServiceImpl(repository);

    // Builds a pair of length operands for operation requests
    private QuantityInputDTO lengthInput(String firstUnit, double first, String secondUnit, double second) { QuantityInputDTO input = new QuantityInputDTO(); input.setThisQuantityDTO(new QuantityDTO(first, firstUnit, "LengthUnit")); input.setThatQuantityDTO(new QuantityDTO(second, secondUnit, "LengthUnit")); return input; }
    // Returns saved entities from the mocked repository
    private void returnSavedEntity() { when(repository.save(any(QuantityMeasurementEntity.class))).thenAnswer(call -> call.getArgument(0)); }

    // Adds quantities and stores the result
    @Test void addsAndPersistsResult() { returnSavedEntity(); var result = service.add(lengthInput("FEET", 1, "INCHES", 12)); assertEquals(2.0, result.getResultValue()); assertEquals("FEET", result.getResultUnit()); verify(repository).save(any(QuantityMeasurementEntity.class)); }
    // Compares equivalent quantities and stores a text result
    @Test void comparesEquivalentValues() { returnSavedEntity(); var result = service.compare(lengthInput("FEET", 1, "INCHES", 12)); assertEquals("true", result.getResultString()); }
    // Records invalid requests before propagating the failure
    @Test void recordsInvalidUnitOperation() { returnSavedEntity(); QuantityInputDTO input = lengthInput("BAD", 1, "FEET", 1); assertThrows(IllegalArgumentException.class, () -> service.add(input)); verify(repository).save(argThat(QuantityMeasurementEntity::isError)); }
    // Maps stored entities into API history responses
    @Test void mapsHistoryResults() { QuantityMeasurementEntity entity = new QuantityMeasurementEntity(); entity.setOperation("ADD"); when(repository.findAllByOrderByCreatedAtDesc()).thenReturn(List.of(entity)); assertEquals("add", service.getAllMeasurements().get(0).getOperation()); }
    // Delegates operation counts to the repository
    @Test void countsMeasurements() { when(repository.count()).thenReturn(4L); when(repository.countByOperationIgnoreCase("ADD")).thenReturn(2L); assertEquals(4L, service.getTotalCount()); assertEquals(2L, service.getCountByOperation("add")); }
    // Rejects a missing measurement type filter
    @Test void rejectsBlankTypeFilter() { assertThrows(IllegalArgumentException.class, () -> service.getMeasurementsByType(" ")); }
    // Rejects an unsupported operation filter
    @Test void rejectsUnknownOperationFilter() { assertThrows(IllegalArgumentException.class, () -> service.getMeasurementsByOperation("unknown")); }
}
