package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Tests weight equality, conversion, and addition behavior.
 * Covers unit equivalence, target units, and invalid operations.
 */
class QuantityWeightTest {

    // Verifies that one kilogram equals one thousand grams.
    @Test
    void kilogramEqualsOneThousandGrams() {
        assertEquals(new QuantityWeight(1.0, WeightUnit.KILOGRAM),
                new QuantityWeight(1000.0, WeightUnit.GRAM));
    }

    // Verifies that two pounds convert to kilograms.
    @Test
    void convertsPoundsToKilograms() {
        assertEquals(new QuantityWeight(0.907184, WeightUnit.KILOGRAM),
                new QuantityWeight(2.0, WeightUnit.POUND).convertTo(WeightUnit.KILOGRAM));
    }

    // Verifies that conversion into a target unit preserves the weight.
    @Test
    void convertsKilogramsToPounds() {
        QuantityWeight pounds = new QuantityWeight(1.0, WeightUnit.KILOGRAM).convertTo(WeightUnit.POUND);
        assertEquals(new QuantityWeight(1.0, WeightUnit.KILOGRAM), pounds);
    }

    // Verifies that addition without a target keeps the first operand's unit.
    @Test
    void additionWithoutTargetKeepsFirstUnit() {
        QuantityWeight total = new QuantityWeight(1.0, WeightUnit.KILOGRAM)
                .add(new QuantityWeight(500.0, WeightUnit.GRAM));
        assertEquals("1.5 KILOGRAM", total.toString());
    }

    // Verifies that addition can return a result in grams.
    @Test
    void additionCanReturnGrams() {
        QuantityWeight total = new QuantityWeight(1.0, WeightUnit.KILOGRAM)
                .add(new QuantityWeight(500.0, WeightUnit.GRAM), WeightUnit.GRAM);
        assertEquals("1500.0 GRAM", total.toString());
    }

    // Verifies that equal weights have matching hash codes.
    @Test
    void equivalentWeightsHaveTheSameHashCode() {
        assertEquals(new QuantityWeight(1.0, WeightUnit.KILOGRAM).hashCode(),
                new QuantityWeight(1000.0, WeightUnit.GRAM).hashCode());
    }

    // Verifies that invalid construction and addition inputs are rejected.
    @Test
    void rejectsInvalidWeightInputs() {
        assertThrows(IllegalArgumentException.class, () -> new QuantityWeight(Double.NaN, WeightUnit.KILOGRAM));
        assertThrows(IllegalArgumentException.class, () -> new QuantityWeight(1.0, null));
        assertThrows(IllegalArgumentException.class,
                () -> new QuantityWeight(1.0, WeightUnit.KILOGRAM).add(null));
        assertThrows(IllegalArgumentException.class,
                () -> new QuantityWeight(1.0, WeightUnit.KILOGRAM).convertTo(null));
    }
}
