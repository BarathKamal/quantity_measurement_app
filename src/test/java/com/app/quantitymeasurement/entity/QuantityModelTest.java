package com.app.quantitymeasurement.entity;

import com.app.quantitymeasurement.unit.LengthUnit;
import com.app.quantitymeasurement.unit.TemperatureUnit;
import com.app.quantitymeasurement.unit.VolumeUnit;
import com.app.quantitymeasurement.unit.WeightUnit;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

/** Tests domain model construction and unit access.
 * Covers values and unit types used by service conversion.
 */
class QuantityModelTest {

    // Verifies that the model returns its value and unit.
    @Test
    void returnsValueAndUnit() {
        QuantityModel<LengthUnit> model = new QuantityModel<>(2.0, LengthUnit.FEET);
        assertEquals(2.0, model.getValue(), 0.0);
        assertSame(LengthUnit.FEET, model.getUnit());
    }

    // Verifies that the model formats its value with the unit name.
    @Test
    void formatsValueAndUnit() {
        assertEquals("2.0 FEET", new QuantityModel<>(2.0, LengthUnit.FEET).toString());
    }

    // Verifies that the model supports weight categories.
    @Test
    void supportsWeightUnit() {
        QuantityModel<WeightUnit> model = new QuantityModel<>(1.0, WeightUnit.KILOGRAM);
        assertEquals("KILOGRAM", model.getUnit().getUnitName());
    }

    // Verifies that the model supports volume categories.
    @Test
    void supportsVolumeUnit() {
        QuantityModel<VolumeUnit> model = new QuantityModel<>(1.0, VolumeUnit.LITRE);
        assertEquals("LITRE", model.getUnit().getUnitName());
    }

    // Verifies that the model supports temperature categories.
    @Test
    void supportsTemperatureUnit() {
        QuantityModel<TemperatureUnit> model = new QuantityModel<>(0.0, TemperatureUnit.CELSIUS);
        assertSame(TemperatureUnit.CELSIUS, model.getUnit());
    }
}
