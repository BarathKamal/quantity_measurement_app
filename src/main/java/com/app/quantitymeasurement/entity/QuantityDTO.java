package com.app.quantitymeasurement.entity;


import com.app.quantitymeasurement.unit.LengthUnit;
import com.app.quantitymeasurement.unit.TemperatureUnit;
import com.app.quantitymeasurement.unit.VolumeUnit;
import com.app.quantitymeasurement.unit.WeightUnit;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
// uc15: n-tier architecture refactoring
// uc17: validates unit and value fields received through REST requests

/** Defines the QuantityDTO quantity measurement component.
 * Provides the implementation and public behavior for this source file.
 */
public class QuantityDTO {

    // Represents measurable units in the DTO layer
    public interface IMeasurableUnit {
        String getUnitName();
        String getMeasurementType();
    }

    // Represents length units
    public enum LengthUnit implements IMeasurableUnit {
        FEET, INCHES, YARDS, CENTIMETERS, METERS;

        // Returns the unit name
        @Override
        public String getUnitName() {
            return name();
        }

        // Returns the measurement category
        @Override
        public String getMeasurementType() {
            return getClass().getSimpleName();
        }
    }

    // Represents weight units
    public enum WeightUnit implements IMeasurableUnit {
        GRAM, KILOGRAM, POUND, OUNCE;

        // Returns the unit name
        @Override
        public String getUnitName() {
            return name();
        }

        // Returns the measurement category
        @Override
        public String getMeasurementType() {
            return getClass().getSimpleName();
        }
    }

    // Represents volume units
    public enum VolumeUnit implements IMeasurableUnit {
        LITRE, MILLILITRE, GALLON;

        // Returns the unit name
        @Override
        public String getUnitName() {
            return name();
        }

        // Returns the measurement category
        @Override
        public String getMeasurementType() {
            return getClass().getSimpleName();
        }
    }

    // Represents temperature units
    public enum TemperatureUnit implements IMeasurableUnit {
        CELSIUS, FAHRENHEIT, KELVIN;

        // Returns the unit name
        @Override
        public String getUnitName() {
            return name();
        }

        // Returns the measurement category
        @Override
        public String getMeasurementType() {
            return getClass().getSimpleName();
        }
    }

    @NotNull(message = "value is required")
    public Double value;
    @NotBlank(message = "unit is required")
    public String unit;
    @NotBlank(message = "measurementType is required")
    public String measurementType;

    public QuantityDTO() {
    }

    // Initializes DTO using a measurable unit
    public QuantityDTO(double value, IMeasurableUnit unit) {
        this.value = value;
        this.unit = unit.getUnitName();
        this.measurementType = unit.getMeasurementType();
    }

    // Initializes DTO using unit and measurement type strings
    public QuantityDTO(double value, String unit, String measurementType) {
        this.value = value;
        this.unit = unit;
        this.measurementType = measurementType;
    }

    // Returns the measurement value
    public double getValue() {
        return value == null ? 0.0 : value;
    }

    public void setValue(Double value) { this.value = value; }

    // Returns the unit name
    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) { this.unit = unit; }

    // Returns the measurement type
    public String getMeasurementType() {
        return measurementType;
    }

    public void setMeasurementType(String measurementType) {
        this.measurementType = measurementType;
    }

    // Returns the DTO details
    @Override
    public String toString() {
        return value + " " + unit;
    }
}
