package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class QuantityMeasurementTest {
    @Test
    void comparesEquivalentFeetAndInches() {
        assertEquals(new Length(1.0, Length.LengthUnit.FEET), new Length(12.0, Length.LengthUnit.INCHES));
    }

    @Test
    void distinguishesDifferentBaseMeasurements() {
        assertNotEquals(new Length(1.0, Length.LengthUnit.FEET), new Length(13.0, Length.LengthUnit.INCHES));
    }
}
