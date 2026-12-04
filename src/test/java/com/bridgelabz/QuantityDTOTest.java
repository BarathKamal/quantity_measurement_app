package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests quantity DTO construction and field access.
 * Covers enum-based and string-based measurement representations.
 */
class QuantityDTOTest {

    // Verifies that an enum-based length DTO records its unit and category.
    @Test
    void createsLengthDtoFromUnitEnum() {
        QuantityDTO dto = new QuantityDTO(2.0, QuantityDTO.LengthUnit.FEET);
        assertEquals(2.0, dto.getValue(), 0.0);
        assertEquals("FEET", dto.getUnit());
        assertEquals("LengthUnit", dto.getMeasurementType());
    }

    // Verifies that a weight enum provides its unit and category names.
    @Test
    void createsWeightDtoFromUnitEnum() {
        QuantityDTO dto = new QuantityDTO(1.0, QuantityDTO.WeightUnit.KILOGRAM);
        assertEquals("KILOGRAM", dto.getUnit());
        assertEquals("WeightUnit", dto.getMeasurementType());
    }

    // Verifies that volume and temperature enums provide their categories.
    @Test
    void createsVolumeAndTemperatureDtos() {
        assertEquals("VolumeUnit", new QuantityDTO(1.0, QuantityDTO.VolumeUnit.LITRE).getMeasurementType());
        assertEquals("TemperatureUnit",
                new QuantityDTO(0.0, QuantityDTO.TemperatureUnit.CELSIUS).getMeasurementType());
    }

    // Verifies that the string constructor stores the supplied values.
    @Test
    void createsDtoFromStrings() {
        QuantityDTO dto = new QuantityDTO(12.0, "INCHES", "LengthUnit");
        assertEquals(12.0, dto.getValue(), 0.0);
        assertEquals("INCHES", dto.getUnit());
        assertEquals("LengthUnit", dto.getMeasurementType());
    }

    // Verifies that a DTO has a readable value and unit representation.
    @Test
    void formatsDtoAsValueAndUnit() {
        assertEquals("5.0 METERS", new QuantityDTO(5.0, "METERS", "LengthUnit").toString());
    }
}
