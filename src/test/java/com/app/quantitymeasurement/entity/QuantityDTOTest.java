package com.app.quantitymeasurement.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests DTO construction from units and request strings.
 * Covers values, unit names, measurement categories, and formatting.
 */
class QuantityDTOTest {

    // Verifies that an enum-based length DTO records its values and category.
    @Test
    void createsLengthDtoFromEnum() {
        QuantityDTO dto = new QuantityDTO(2.0, QuantityDTO.LengthUnit.FEET);
        assertEquals(2.0, dto.getValue(), 0.0);
        assertEquals("FEET", dto.getUnit());
        assertEquals("LengthUnit", dto.getMeasurementType());
    }

    // Verifies that weight and volume enums report their categories.
    @Test
    void createsWeightAndVolumeDtos() {
        assertEquals("WeightUnit", new QuantityDTO(1.0, QuantityDTO.WeightUnit.KILOGRAM).getMeasurementType());
        assertEquals("VolumeUnit", new QuantityDTO(1.0, QuantityDTO.VolumeUnit.LITRE).getMeasurementType());
    }

    // Verifies that a temperature enum reports its category.
    @Test
    void createsTemperatureDto() {
        QuantityDTO dto = new QuantityDTO(0.0, QuantityDTO.TemperatureUnit.CELSIUS);
        assertEquals("CELSIUS", dto.getUnit());
        assertEquals("TemperatureUnit", dto.getMeasurementType());
    }

    // Verifies that the string constructor retains supplied fields.
    @Test
    void createsDtoFromStrings() {
        QuantityDTO dto = new QuantityDTO(12.0, "INCHES", "LengthUnit");
        assertEquals(12.0, dto.getValue(), 0.0);
        assertEquals("INCHES", dto.getUnit());
    }

    // Verifies that a DTO formats its value with its unit.
    @Test
    void formatsValueAndUnit() {
        assertEquals("5.0 METERS", new QuantityDTO(5.0, "METERS", "LengthUnit").toString());
    }
}
