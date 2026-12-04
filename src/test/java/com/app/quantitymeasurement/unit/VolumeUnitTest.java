package com.app.quantitymeasurement.unit;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/** Verifies volume unit conversion behavior.
 * Covers base conversions, labels, and unit lookup.
 */
class VolumeUnitTest {
    // Converts millilitres to litres
    @Test void convertsMillilitresToLitres() { assertEquals(1.0, VolumeUnit.MILLILITRE.convertToBaseUnit(1000)); }
    // Converts litres into millilitres
    @Test void convertsLitresToMillilitres() { assertEquals(1000.0, VolumeUnit.MILLILITRE.convertFromBaseUnit(1)); }
    // Converts gallons into litres
    @Test void convertsGallonsToLitres() { assertEquals(3.78541, VolumeUnit.GALLON.convertToBaseUnit(1)); }
    // Returns the canonical unit name
    @Test void returnsUnitName() { assertEquals("LITRE", VolumeUnit.LITRE.getUnitName()); }
    // Looks up a volume unit without case sensitivity
    @Test void looksUpUnitIgnoringCase() { assertSame(VolumeUnit.GALLON, VolumeUnit.LITRE.getUnitInstance("gallon")); }
}
