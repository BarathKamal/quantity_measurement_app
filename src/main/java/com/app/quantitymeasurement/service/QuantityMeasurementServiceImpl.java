package com.app.quantitymeasurement.service;

import com.app.quantitymeasurement.entity.OperationType;
import com.app.quantitymeasurement.entity.QuantityDTO;
import com.app.quantitymeasurement.entity.QuantityInputDTO;
import com.app.quantitymeasurement.entity.QuantityMeasurementDTO;
import com.app.quantitymeasurement.entity.QuantityMeasurementEntity;
import com.app.quantitymeasurement.entity.QuantityModel;
import com.app.quantitymeasurement.quantity.Quantity;
import com.app.quantitymeasurement.repository.QuantityMeasurementJpaRepository;
import com.app.quantitymeasurement.unit.IMeasurable;
import com.app.quantitymeasurement.unit.LengthUnit;
import com.app.quantitymeasurement.unit.TemperatureUnit;
import com.app.quantitymeasurement.unit.VolumeUnit;
import com.app.quantitymeasurement.unit.WeightUnit;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// uc17: quantity rules remain in the service while Spring Data handles storage
/** Applies quantity rules and records operation history.
 * Provides the implementation and public behavior for this source file.
 */
@Service
public class QuantityMeasurementServiceImpl
        implements IQuantityMeasurementService {

    private static final Logger LOGGER = LoggerFactory.getLogger(
            QuantityMeasurementServiceImpl.class);

    private final QuantityMeasurementJpaRepository repository;

    public QuantityMeasurementServiceImpl(
            QuantityMeasurementJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(noRollbackFor = {IllegalArgumentException.class,
            ArithmeticException.class})
    public QuantityMeasurementDTO compare(QuantityInputDTO input) {
        return execute(input, OperationType.COMPARE,
                (first, second, target) -> new OperationResult(
                        0.0, null, null,
                        Boolean.toString(first.equals(second))));
    }

    @Override
    @Transactional(noRollbackFor = {IllegalArgumentException.class,
            ArithmeticException.class})
    public QuantityMeasurementDTO convert(QuantityInputDTO input) {
        return execute(input, OperationType.CONVERT, (first, second, target) -> {
            Quantity converted = first.convertTo(target.getUnit());
            return result(converted);
        });
    }

    @Override
    @Transactional(noRollbackFor = {IllegalArgumentException.class,
            ArithmeticException.class})
    public QuantityMeasurementDTO add(QuantityInputDTO input) {
        return execute(input, OperationType.ADD, (first, second, target) ->
                result(target == null ? first.add(second)
                        : first.add(second, target.getUnit())));
    }

    @Override
    @Transactional(noRollbackFor = {IllegalArgumentException.class,
            ArithmeticException.class})
    public QuantityMeasurementDTO subtract(QuantityInputDTO input) {
        return execute(input, OperationType.SUBTRACT, (first, second, target) ->
                result(target == null ? first.subtract(second)
                        : first.subtract(second, target.getUnit())));
    }

    @Override
    @Transactional(noRollbackFor = {IllegalArgumentException.class,
            ArithmeticException.class})
    public QuantityMeasurementDTO divide(QuantityInputDTO input) {
        return execute(input, OperationType.DIVIDE, (first, second, target) ->
                new OperationResult(first.divide(second), null, null, null));
    }

    @Override
    @Transactional(readOnly = true)
    public List<QuantityMeasurementDTO> getAllMeasurements() {
        return repository.findAllByOrderByCreatedAtDesc().stream()
                .map(QuantityMeasurementDTO::fromEntity).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<QuantityMeasurementDTO> getMeasurementsByOperation(
            String operation) {
        String normalized = parseOperation(operation).name();
        return repository.findByOperationIgnoreCaseOrderByCreatedAtDesc(normalized)
                .stream().map(QuantityMeasurementDTO::fromEntity).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<QuantityMeasurementDTO> getMeasurementsByType(
            String measurementType) {
        if (measurementType == null || measurementType.isBlank()) {
            throw new IllegalArgumentException("measurementType is required");
        }
        return repository
                .findByThisMeasurementTypeIgnoreCaseOrThatMeasurementTypeIgnoreCaseOrderByCreatedAtDesc(
                        measurementType, measurementType)
                .stream().map(QuantityMeasurementDTO::fromEntity).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<QuantityMeasurementDTO> getErrorHistory() {
        return repository.findByErrorTrueOrderByCreatedAtDesc().stream()
                .map(QuantityMeasurementDTO::fromEntity).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public long getTotalCount() {
        return repository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public long getCountByOperation(String operation) {
        return repository.countByOperationIgnoreCase(parseOperation(operation).name());
    }

    @Override
    @Transactional
    public void deleteAllMeasurements() {
        repository.deleteAllInBatch();
    }

    private QuantityMeasurementDTO execute(QuantityInputDTO input,
                                           OperationType operation,
                                           OperationAction action) {
        QuantityMeasurementEntity entity = createEntity(input, operation);
        try {
            QuantityModel<?> firstModel = getQuantityModel(
                    input.getThisQuantityDTO());
            QuantityModel<?> secondModel = getQuantityModel(
                    input.getThatQuantityDTO());
            QuantityModel<?> targetModel = null;
            if (operation == OperationType.CONVERT) {
                targetModel = getQuantityModel(input.getTargetUnitDTO() == null
                        ? input.getThatQuantityDTO() : input.getTargetUnitDTO());
            } else if (input.getTargetUnitDTO() != null) {
                targetModel = getQuantityModel(input.getTargetUnitDTO());
            }

            OperationResult outcome = action.apply(
                    toQuantity(firstModel), toQuantity(secondModel), targetModel);
            entity.setResultValue(outcome.value());
            entity.setResultUnit(outcome.unit());
            entity.setResultMeasurementType(outcome.measurementType());
            entity.setResultString(outcome.text());
            return QuantityMeasurementDTO.fromEntity(repository.save(entity));
        } catch (IllegalArgumentException | ArithmeticException exception) {
            entity.setError(true);
            entity.setErrorMessage(limit(exception.getMessage(), 500));
            repository.save(entity);
            LOGGER.warn("Rejected quantity operation {}", operation, exception);
            throw exception;
        }
    }

    private static QuantityMeasurementEntity createEntity(
            QuantityInputDTO input, OperationType operation) {
        if (input == null || input.getThisQuantityDTO() == null
                || input.getThatQuantityDTO() == null) {
            throw new IllegalArgumentException("Both quantity operands are required");
        }
        QuantityDTO first = input.getThisQuantityDTO();
        QuantityDTO second = input.getThatQuantityDTO();
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity();
        entity.setThisValue(first.getValue());
        entity.setThisUnit(first.getUnit());
        entity.setThisMeasurementType(first.getMeasurementType());
        entity.setThatValue(second.getValue());
        entity.setThatUnit(second.getUnit());
        entity.setThatMeasurementType(second.getMeasurementType());
        entity.setOperation(operation.name());
        return entity;
    }

    private static QuantityModel<? extends IMeasurable> getQuantityModel(
            QuantityDTO quantity) {
        if (quantity == null || quantity.getUnit() == null
                || quantity.getMeasurementType() == null) {
            throw new IllegalArgumentException("Invalid quantity DTO");
        }
        IMeasurable unit = switch (quantity.getMeasurementType()) {
            case "LengthUnit" -> LengthUnit.FEET.getUnitInstance(quantity.getUnit());
            case "WeightUnit" -> WeightUnit.GRAM.getUnitInstance(quantity.getUnit());
            case "VolumeUnit" -> VolumeUnit.LITRE.getUnitInstance(quantity.getUnit());
            case "TemperatureUnit" -> TemperatureUnit.CELSIUS
                    .getUnitInstance(quantity.getUnit());
            default -> throw new IllegalArgumentException(
                    "Unsupported measurement type: " + quantity.getMeasurementType());
        };
        return new QuantityModel<>(quantity.getValue(), unit);
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static Quantity toQuantity(QuantityModel<?> model) {
        return new Quantity(model.getValue(), model.getUnit());
    }

    private static OperationResult result(Quantity<?> quantity) {
        return new OperationResult(quantity.getValue(),
                quantity.getUnit().getUnitName(),
                quantity.getUnit().getMeasurementType(), null);
    }

    private static OperationType parseOperation(String operation) {
        if (operation == null || operation.isBlank()) {
            throw new IllegalArgumentException("operation is required");
        }
        try {
            return OperationType.valueOf(operation.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException("Unsupported operation: " + operation);
        }
    }

    private static String limit(String message, int maximumLength) {
        if (message == null) {
            return "Quantity operation failed";
        }
        return message.length() <= maximumLength
                ? message : message.substring(0, maximumLength);
    }

    private record OperationResult(Double value, String unit,
                                   String measurementType, String text) {
    }

    @FunctionalInterface
    private interface OperationAction {
        OperationResult apply(Quantity first, Quantity second,
                              QuantityModel<?> target);
    }
}
