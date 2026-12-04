package com.app.quantitymeasurement.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/** Verifies the request quantity DTO behavior.
 * Covers construction, nullable values, fields, and display text.
 */
class QuantityDTOTest {
    // Builds a DTO from a measurable unit
    @Test void buildsFromLengthUnit() { QuantityDTO dto = new QuantityDTO(3, QuantityDTO.LengthUnit.FEET); assertEquals("FEET", dto.getUnit()); }
    // Builds a DTO from unit and category strings
    @Test void buildsFromStrings() { QuantityDTO dto = new QuantityDTO(2, "LITRE", "VolumeUnit"); assertEquals("VolumeUnit", dto.getMeasurementType()); }
    // Returns zero for a missing boxed value
    @Test void defaultsNullValueToZero() { QuantityDTO dto = new QuantityDTO(); assertEquals(0.0, dto.getValue()); }
    // Updates all DTO fields through setters
    @Test void updatesFields() { QuantityDTO dto = new QuantityDTO(); dto.setValue(5.0); dto.setUnit("GRAM"); dto.setMeasurementType("WeightUnit"); assertEquals(5.0, dto.getValue()); assertEquals("GRAM", dto.getUnit()); }
    // Formats the value and unit for display
    @Test void formatsAsText() { assertEquals("2.0 FEET", new QuantityDTO(2, "FEET", "LengthUnit").toString()); }
}
