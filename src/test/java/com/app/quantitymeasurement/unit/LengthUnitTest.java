package com.app.quantitymeasurement.unit;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/** Verifies length unit conversion behavior.
 * Covers supported units, factors, and name lookup.
 */
class LengthUnitTest {
    // Converts feet into inches
    @Test void convertsFeetToBaseUnit() { assertEquals(24.0, LengthUnit.FEET.convertToBaseUnit(2)); }
    // Converts a base value into yards
    @Test void convertsBaseValueToYards() { assertEquals(2.0, LengthUnit.YARDS.convertFromBaseUnit(72)); }
    // Converts inches into centimeters through the base unit
    @Test void convertsInchesToCentimeters() { assertEquals(2.54, LengthUnit.CENTIMETERS.convertFromBaseUnit(1), 0.01); }
    // Returns the canonical unit name
    @Test void returnsUnitName() { assertEquals("INCHES", LengthUnit.INCHES.getUnitName()); }
    // Looks up names without case sensitivity
    @Test void looksUpUnitIgnoringCase() { assertSame(LengthUnit.FEET, LengthUnit.FEET.getUnitInstance("feet")); }
}
