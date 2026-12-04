package com.app.quantitymeasurement.service;

import com.app.quantitymeasurement.entity.QuantityInputDTO;
import com.app.quantitymeasurement.entity.QuantityMeasurementDTO;
import java.util.List;

// uc17: Spring service contract for quantity operations and REST history
/** Defines the IQuantityMeasurementService quantity measurement component.
 * Provides the implementation and public behavior for this source file.
 */
public interface IQuantityMeasurementService {

    QuantityMeasurementDTO compare(QuantityInputDTO input);
    QuantityMeasurementDTO convert(QuantityInputDTO input);
    QuantityMeasurementDTO add(QuantityInputDTO input);
    QuantityMeasurementDTO subtract(QuantityInputDTO input);
    QuantityMeasurementDTO divide(QuantityInputDTO input);

    List<QuantityMeasurementDTO> getAllMeasurements();
    List<QuantityMeasurementDTO> getMeasurementsByOperation(String operation);
    List<QuantityMeasurementDTO> getMeasurementsByType(String measurementType);
    List<QuantityMeasurementDTO> getErrorHistory();
    long getTotalCount();
    long getCountByOperation(String operation);
    void deleteAllMeasurements();
}
