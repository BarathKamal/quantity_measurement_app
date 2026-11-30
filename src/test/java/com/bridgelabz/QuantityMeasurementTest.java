package com.bridgelabz;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class QuantityMeasurementTest {
    @Test void volumeSupportsCrossUnitConversionAndAddition() {
        Quantity<VolumeUnit> litre = new Quantity<>(1.0, VolumeUnit.LITRE);
        assertEquals(1000.0, litre.convertTo(VolumeUnit.MILLILITRE).getValue(), 0.01);
        assertEquals(2.0, litre.add(new Quantity<>(1000.0, VolumeUnit.MILLILITRE)).getValue(), 0.001);
    }
    @Test void volumeDoesNotCompareEqualToLength() {
        assertNotEquals(new Quantity<>(1.0, VolumeUnit.LITRE), new Quantity<>(1.0, LengthUnit.FEET));
    }
}
