package com.app.quantitymeasurement.service;


import com.app.quantitymeasurement.entity.QuantityDTO;
import com.app.quantitymeasurement.entity.QuantityMeasurementEntity;
import java.util.List;
// uc15: n-tier architecture refactoring

/** Defines measurement operations used by the application service layer.
 * Includes comparison, conversion, arithmetic, and history queries.
 */
public interface IQuantityMeasurementService {

    // Compares two quantities
    boolean compare(QuantityDTO thisQuantityDTO,
                    QuantityDTO thatQuantityDTO);

    // Converts a quantity into another unit
    QuantityDTO convert(QuantityDTO thisQuantityDTO,
                        QuantityDTO thatQuantityDTO);

    // Adds two quantities using the first quantity's unit
    QuantityDTO add(QuantityDTO thisQuantityDTO,
                    QuantityDTO thatQuantityDTO);

    // Adds two quantities using the specified target unit
    QuantityDTO add(QuantityDTO thisQuantityDTO,
                    QuantityDTO thatQuantityDTO,
                    QuantityDTO targetUnitDTO);

    // Subtracts two quantities using the first quantity's unit
    QuantityDTO subtract(QuantityDTO thisQuantityDTO,
                         QuantityDTO thatQuantityDTO);

    // Subtracts two quantities using the specified target unit
    QuantityDTO subtract(QuantityDTO thisQuantityDTO,
                         QuantityDTO thatQuantityDTO,
                         QuantityDTO targetUnitDTO);

    // Divides two quantities and returns a dimensionless result
    double divide(QuantityDTO thisQuantityDTO,
                  QuantityDTO thatQuantityDTO);

    // Returns persisted operation history
    List<QuantityMeasurementEntity> getAllMeasurements();

    // Returns history filtered by operation or measurement category
    List<QuantityMeasurementEntity> getMeasurementsByOperation(String operation);
    List<QuantityMeasurementEntity> getMeasurementsByType(String measurementType);

    // Returns history count and supports repository cleanup
    long getTotalCount();
    void deleteAllMeasurements();
    String getPoolStatistics();
}
