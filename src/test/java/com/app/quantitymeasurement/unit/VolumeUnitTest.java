package com.app.quantitymeasurement.unit;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

/** Tests volume unit conversions, names, and category lookup.
 * Covers litres, millilitres, and gallons.
 */
class VolumeUnitTest {

    // Verifies that one thousand millilitres convert to one litre.
    @Test
    void convertsMillilitresToLitres() {
        assertEquals(1.0, VolumeUnit.MILLILITRE.convertToBaseUnit(1000.0), 0.0);
    }

    // Verifies that one litre converts to one thousand millilitres.
    @Test
    void convertsLitresToMillilitres() {
        assertEquals(1000.0, VolumeUnit.MILLILITRE.convertFromBaseUnit(1.0), 0.0);
    }

    // Verifies that one gallon converts using the configured litre factor.
    @Test
    void convertsGallonsToLitres() {
        assertEquals(3.78541, VolumeUnit.GALLON.convertToBaseUnit(1.0), 0.0);
    }

    // Verifies that volume units resolve names without case sensitivity.
    @Test
    void resolvesVolumeUnitName() {
        assertSame(VolumeUnit.LITRE, VolumeUnit.LITRE.getUnitInstance("litre"));
    }

    // Verifies that volume units report their measurement category.
    @Test
    void reportsVolumeMeasurementType() {
        assertEquals("VolumeUnit", VolumeUnit.GALLON.getMeasurementType());
    }
}
