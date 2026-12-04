package com.bridgelabz;

import java.util.List;

// uc15: n-tier architecture refactoring

/** Defines storage operations for quantity measurement entities.
 * Implementations save operations and return the saved measurements.
 */
public interface IQuantityMeasurementRepository {

    // Saves a measurement entity
    void save(QuantityMeasurementEntity entity);

    // Retrieves all measurement entities
    List<QuantityMeasurementEntity> getAllMeasurements();
}
