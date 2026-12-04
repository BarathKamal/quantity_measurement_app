package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Tests the generic Quantity model for measurable unit types.
 * Covers accessors, equality, conversion, addition, and validation.
 */
class QuantityTest {

    // Verifies that a quantity returns its value and unit.
    @Test
    void returnsQuantityValueAndUnit() {
        Quantity<LengthUnit> quantity = new Quantity<>(1.0, LengthUnit.FEET);
        assertEquals(1.0, quantity.getValue(), 0.0);
        assertEquals(LengthUnit.FEET, quantity.getUnit());
    }

    // Verifies that equivalent length units compare as equal quantities.
    @Test
    void equivalentLengthUnitsCompareEqual() {
        assertEquals(new Quantity<>(1.0, LengthUnit.FEET), new Quantity<>(12.0, LengthUnit.INCHES));
    }

    // Verifies that quantities from different unit categories are not equal.
    @Test
    void differentCategoriesRemainUnequal() {
        assertNotEquals(new Quantity<>(1.0, LengthUnit.FEET), new Quantity<>(1.0, WeightUnit.KILOGRAM));
    }

    // Verifies that conversion returns a quantity in the requested unit.
    @Test
    void convertsLengthQuantityToInches() {
        Quantity<LengthUnit> converted = new Quantity<>(1.0, LengthUnit.FEET).convertTo(LengthUnit.INCHES);
        assertEquals(12.0, converted.getValue(), 0.0);
        assertEquals(LengthUnit.INCHES, converted.getUnit());
    }

    // Verifies that addition defaults to the first quantity's unit.
    @Test
    void addsQuantitiesInFirstUnit() {
        Quantity<LengthUnit> total = new Quantity<>(1.0, LengthUnit.FEET)
                .add(new Quantity<>(12.0, LengthUnit.INCHES));
        assertEquals(2.0, total.getValue(), 0.0);
        assertEquals(LengthUnit.FEET, total.getUnit());
    }

    // Verifies that addition can use a specified target unit.
    @Test
    void addsQuantitiesInRequestedUnit() {
        Quantity<WeightUnit> total = new Quantity<>(1.0, WeightUnit.KILOGRAM)
                .add(new Quantity<>(1000.0, WeightUnit.GRAM), WeightUnit.GRAM);
        assertEquals(2000.0, total.getValue(), 0.0);
        assertEquals(WeightUnit.GRAM, total.getUnit());
    }

    // Verifies that invalid quantities and incompatible operations are rejected.
    @Test
    void rejectsInvalidQuantityInputs() {
        assertThrows(IllegalArgumentException.class, () -> new Quantity<>(Double.NaN, LengthUnit.FEET));
        assertThrows(IllegalArgumentException.class, () -> new Quantity<>(1.0, null));
        assertThrows(IllegalArgumentException.class,
                () -> new Quantity<>(1.0, LengthUnit.FEET).convertTo(null));
        assertThrows(IllegalArgumentException.class,
                () -> new Quantity<>(1.0, LengthUnit.FEET).add(null));
    }
}
