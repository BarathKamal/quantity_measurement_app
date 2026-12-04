package com.app.quantitymeasurement.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/** Verifies operation names used by the quantity API.
 * Covers supported constants and their text representation.
 */
class OperationTypeTest {
    // Confirms add is a supported operation
    @Test void includesAdd() { assertEquals(OperationType.ADD, OperationType.valueOf("ADD")); }
    // Confirms subtract is a supported operation
    @Test void includesSubtract() { assertEquals(OperationType.SUBTRACT, OperationType.valueOf("SUBTRACT")); }
    // Confirms divide is a supported operation
    @Test void includesDivide() { assertEquals(OperationType.DIVIDE, OperationType.valueOf("DIVIDE")); }
    // Confirms compare and convert are supported operations
    @Test void includesCompareAndConvert() { assertTrue(java.util.Arrays.asList(OperationType.values()).containsAll(java.util.List.of(OperationType.COMPARE, OperationType.CONVERT))); }
    // Confirms the enum exposes all API operation values
    @Test void exposesSixOperations() { assertEquals(6, OperationType.values().length); }
}
