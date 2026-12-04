package com.app.quantitymeasurement.unit;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/** Verifies weight unit conversion behavior.
 * Covers base conversions, labels, and unit lookup.
 */
class WeightUnitTest {
    // Converts kilograms into grams
    @Test void convertsKilogramsToGrams() { assertEquals(2000.0, WeightUnit.KILOGRAM.convertToBaseUnit(2)); }
    // Converts grams into kilograms
    @Test void convertsGramsToKilograms() { assertEquals(2.0, WeightUnit.KILOGRAM.convertFromBaseUnit(2000)); }
    // Converts pounds into grams
    @Test void convertsPoundsToGrams() { assertEquals(453.592, WeightUnit.POUND.convertToBaseUnit(1)); }
    // Returns the canonical unit name
    @Test void returnsUnitName() { assertEquals("GRAM", WeightUnit.GRAM.getUnitName()); }
    // Looks up a weight unit without case sensitivity
    @Test void looksUpUnitIgnoringCase() { assertSame(WeightUnit.TONNE, WeightUnit.GRAM.getUnitInstance("tonne")); }
}
