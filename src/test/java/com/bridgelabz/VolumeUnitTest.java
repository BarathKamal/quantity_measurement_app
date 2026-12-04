package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests volume unit conversion factors and lookup behavior.
 * Covers litre, millilitre, and gallon operations.
 */
class VolumeUnitTest {

    // Verifies that one thousand millilitres convert to one litre.
    @Test
    void millilitresConvertToLitres() {
        assertEquals(1.0, VolumeUnit.MILLILITRE.convertToBaseUnit(1000.0), 0.0);
    }

    // Verifies that one litre converts to one thousand millilitres.
    @Test
    void litresConvertToMillilitres() {
        assertEquals(1000.0, VolumeUnit.MILLILITRE.convertFromBaseUnit(1.0), 0.0);
    }

    // Verifies that one gallon converts to the configured litre value.
    @Test
    void gallonConvertsToLitres() {
        assertEquals(3.78541, VolumeUnit.GALLON.convertToBaseUnit(1.0), 0.0);
    }

    // Verifies that the volume enum name is available to DTOs.
    @Test
    void returnsUnitName() {
        assertEquals("GALLON", VolumeUnit.GALLON.getUnitName());
    }

    // Verifies that the volume unit factor is exposed.
    @Test
    void returnsConversionFactor() {
        assertEquals(0.001, VolumeUnit.MILLILITRE.getConversionFactor(), 0.0);
    }
}
