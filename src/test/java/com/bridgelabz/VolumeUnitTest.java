package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests volume unit factors and base-unit conversion methods.
 * Verifies litre, millilitre, and gallon conversion behavior.
 */
class VolumeUnitTest {

    // Verifies that litres use one as their conversion factor.
    @Test
    void litreConversionFactorIsOne() {
        assertEquals(1.0, VolumeUnit.LITRE.getConversionFactor(), 0.0);
    }

    // Verifies that one thousand millilitres convert to one litre.
    @Test
    void millilitresConvertToOneLitre() {
        assertEquals(1.0, VolumeUnit.MILLILITRE.convertToBaseUnit(1000.0), 0.0);
    }

    // Verifies that one litre converts to one thousand millilitres.
    @Test
    void oneLitreConvertsToMillilitres() {
        assertEquals(1000.0, VolumeUnit.MILLILITRE.convertFromBaseUnit(1.0), 0.0);
    }

    // Verifies that one gallon converts using the configured factor.
    @Test
    void gallonConvertsToLitres() {
        assertEquals(3.78541, VolumeUnit.GALLON.convertToBaseUnit(1.0), 0.0);
    }

    // Verifies that volume units return their readable names.
    @Test
    void returnsVolumeUnitName() {
        assertEquals("GALLON", VolumeUnit.GALLON.getUnitName());
    }
}
