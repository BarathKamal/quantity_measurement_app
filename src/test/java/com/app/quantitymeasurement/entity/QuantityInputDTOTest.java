package com.app.quantitymeasurement.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/** Verifies the quantity operation request container.
 * Covers operand and optional target accessors.
 */
class QuantityInputDTOTest {
    // Stores the first operand
    @Test void storesFirstOperand() { QuantityInputDTO input = new QuantityInputDTO(); QuantityDTO dto = new QuantityDTO(1, "FEET", "LengthUnit"); input.setThisQuantityDTO(dto); assertSame(dto, input.getThisQuantityDTO()); }
    // Stores the second operand
    @Test void storesSecondOperand() { QuantityInputDTO input = new QuantityInputDTO(); QuantityDTO dto = new QuantityDTO(2, "FEET", "LengthUnit"); input.setThatQuantityDTO(dto); assertSame(dto, input.getThatQuantityDTO()); }
    // Stores an optional target unit
    @Test void storesTargetUnit() { QuantityInputDTO input = new QuantityInputDTO(); QuantityDTO dto = new QuantityDTO(0, "INCHES", "LengthUnit"); input.setTargetUnitDTO(dto); assertSame(dto, input.getTargetUnitDTO()); }
    // Leaves operands unset in a new request
    @Test void startsWithNullOperands() { QuantityInputDTO input = new QuantityInputDTO(); assertNull(input.getThisQuantityDTO()); assertNull(input.getThatQuantityDTO()); }
    // Replaces a previously supplied operand
    @Test void replacesFirstOperand() { QuantityInputDTO input = new QuantityInputDTO(); QuantityDTO dto = new QuantityDTO(3, "GRAM", "WeightUnit"); input.setThisQuantityDTO(dto); assertEquals(3.0, input.getThisQuantityDTO().getValue()); }
}
