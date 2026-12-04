package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests volume unit factors and base-unit conversion behavior.
 * Verifies volume arithmetic remains supported with temperature units added.
 */
class VolumeUnitTest {

    // Verifies that litres use one as their conversion factor.
    @Test
    void litreConversionFactorIsOne() {
        assertEquals(1.0, VolumeUnit.LITRE.getConversionFactor(), 0.0);
    }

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

    // Verifies that gallons convert using the configured litre factor.
    @Test
    void gallonsConvertToLitres() {
        assertEquals(3.78541, VolumeUnit.GALLON.convertToBaseUnit(1.0), 0.0);
    }

    // Verifies that volume arithmetic remains enabled.
    @Test
    void volumeUnitsSupportArithmetic() {
        assertEquals(true, VolumeUnit.LITRE.supportsArithmetic());
    }
}
