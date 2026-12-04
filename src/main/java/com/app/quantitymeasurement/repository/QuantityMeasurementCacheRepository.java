package com.app.quantitymeasurement.repository;

import com.app.quantitymeasurement.entity.QuantityMeasurementEntity;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

// uc16: in-memory repository retained as a selectable storage implementation
/** Stores measurement history in a thread-safe in-memory repository.
 * Implements the common history queries without database access.
 */
public class QuantityMeasurementCacheRepository
        implements IQuantityMeasurementRepository {

    private static final QuantityMeasurementCacheRepository INSTANCE =
            new QuantityMeasurementCacheRepository();

    private final List<QuantityMeasurementEntity> measurements =
            new CopyOnWriteArrayList<>();

    private QuantityMeasurementCacheRepository() {
    }

    public static QuantityMeasurementCacheRepository getInstance() {
        return INSTANCE;
    }

    @Override
    public void save(QuantityMeasurementEntity entity) {
        measurements.add(entity);
    }

    @Override
    public List<QuantityMeasurementEntity> getAllMeasurements() {
        return List.copyOf(measurements);
    }

    @Override
    public List<QuantityMeasurementEntity> findByOperation(String operation) {
        return measurements.stream()
                .filter(entity -> operation.equalsIgnoreCase(entity.operation))
                .collect(Collectors.toUnmodifiableList());
    }

    @Override
    public List<QuantityMeasurementEntity> findByMeasurementType(
            String measurementType) {
        return measurements.stream()
                .filter(entity -> measurementType.equalsIgnoreCase(
                        entity.thisMeasurementType)
                        || measurementType.equalsIgnoreCase(
                        entity.thatMeasurementType))
                .collect(Collectors.toUnmodifiableList());
    }

    @Override
    public long getTotalCount() {
        return measurements.size();
    }

    @Override
    public void deleteAll() {
        measurements.clear();
    }
}
