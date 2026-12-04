package com.app.quantitymeasurement.repository;


import com.app.quantitymeasurement.entity.QuantityMeasurementEntity;
import java.util.List;

// uc15: n-tier architecture refactoring

/** Defines storage and query operations for measurement history.
 * Implementations may use memory, serialization, or a database.
 */
public interface IQuantityMeasurementRepository {

    // Saves a measurement entity
    void save(QuantityMeasurementEntity entity);

    // Retrieves all measurement entities
    List<QuantityMeasurementEntity> getAllMeasurements();

    // Retrieves measurements for one arithmetic operation
    List<QuantityMeasurementEntity> findByOperation(String operation);

    // Retrieves measurements that contain the requested measurement category
    List<QuantityMeasurementEntity> findByMeasurementType(String measurementType);

    // Returns the number of saved measurements
    long getTotalCount();

    // Deletes all measurement records
    void deleteAll();

    // Returns connection-pool details when the implementation has a pool
    default String getPoolStatistics() {
        return "Connection pool is not used by this repository";
    }

    // Releases resources held by the implementation
    default void releaseResources() {
    }
}
