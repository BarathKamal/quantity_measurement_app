package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

/** Tests the domain quantity model and its unit reference.
 * Covers accessors, generic unit types, and readable formatting.
 */
class QuantityModelTest {

    // Verifies that a model returns its value and unit.
    @Test
    void returnsValueAndUnit() {
        LengthUnit unit = LengthUnit.FEET;
        QuantityModel<LengthUnit> model = new QuantityModel<>(3.0, unit);
        assertEquals(3.0, model.getValue(), 0.0);
        assertSame(unit, model.getUnit());
    }

    // Verifies that the model formats its value with its unit name.
    @Test
    void formatsValueAndUnit() {
        assertEquals("3.0 FEET", new QuantityModel<>(3.0, LengthUnit.FEET).toString());
    }

    // Verifies that a model supports volume unit types.
    @Test
    void supportsVolumeMeasurements() {
        QuantityModel<VolumeUnit> model = new QuantityModel<>(2.0, VolumeUnit.LITRE);
        assertEquals("2.0 LITRE", model.toString());
    }

    // Verifies that a model supports temperature unit types.
    @Test
    void supportsTemperatureMeasurements() {
        QuantityModel<TemperatureUnit> model = new QuantityModel<>(100.0, TemperatureUnit.CELSIUS);
        assertEquals(TemperatureUnit.CELSIUS, model.getUnit());
        assertEquals(100.0, model.getValue(), 0.0);
    }

    // Verifies that weight models preserve the supplied unit instance.
    @Test
    void preservesWeightUnitInstance() {
        QuantityModel<WeightUnit> model = new QuantityModel<>(500.0, WeightUnit.GRAM);
        assertSame(WeightUnit.GRAM, model.getUnit());
    }
}
