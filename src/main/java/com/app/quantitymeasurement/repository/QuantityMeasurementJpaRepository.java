package com.app.quantitymeasurement.repository;

import com.app.quantitymeasurement.entity.QuantityMeasurementEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// uc17: Spring Data JPA queries for measurement and operation history
/** Provides persistence queries for measurement history.
 * Provides the implementation and public behavior for this source file.
 */
@Repository
public interface QuantityMeasurementJpaRepository
        extends JpaRepository<QuantityMeasurementEntity, Long> {

    List<QuantityMeasurementEntity> findAllByOrderByCreatedAtDesc();

    List<QuantityMeasurementEntity> findByOperationIgnoreCaseOrderByCreatedAtDesc(
            String operation);

    List<QuantityMeasurementEntity>
    findByThisMeasurementTypeIgnoreCaseOrThatMeasurementTypeIgnoreCaseOrderByCreatedAtDesc(
            String thisMeasurementType, String thatMeasurementType);

    List<QuantityMeasurementEntity> findByErrorTrueOrderByCreatedAtDesc();

    long countByOperationIgnoreCase(String operation);
}
