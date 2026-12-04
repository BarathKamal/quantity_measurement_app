package com.app.quantitymeasurement.entity;

import static org.junit.jupiter.api.Assertions.*;
import com.app.quantitymeasurement.unit.LengthUnit;
import org.junit.jupiter.api.Test;

/** Verifies the internal quantity model.
 * Covers stored values, units, and readable formatting.
 */
class QuantityModelTest {
    // Retains the supplied measurement value
    @Test void returnsValue() { assertEquals(2.5, new QuantityModel<>(2.5, LengthUnit.FEET).getValue()); }
    // Retains the supplied measurement unit
    @Test void returnsUnit() { assertSame(LengthUnit.FEET, new QuantityModel<>(2, LengthUnit.FEET).getUnit()); }
    // Formats the model using its unit label
    @Test void formatsAsText() { assertEquals("2.0 FEET", new QuantityModel<>(2, LengthUnit.FEET).toString()); }
    // Exposes the model value field consistently
    @Test void exposesValueField() { assertEquals(4.0, new QuantityModel<>(4, LengthUnit.INCHES).value); }
    // Exposes the model unit field consistently
    @Test void exposesUnitField() { assertSame(LengthUnit.INCHES, new QuantityModel<>(4, LengthUnit.INCHES).unit); }
}
