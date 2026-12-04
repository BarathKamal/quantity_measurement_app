package com.app.quantitymeasurement.exception;

import static org.junit.jupiter.api.Assertions.*;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;

/** Verifies REST exception mapping and error response details.
 * Covers client errors and unexpected server failures.
 */
class GlobalExceptionHandlerTest {
    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();
    // Creates a request with the supplied URI
    private HttpServletRequest request(String uri) { MockHttpServletRequest request = new MockHttpServletRequest(); request.setRequestURI(uri); return request; }

    // Maps invalid arguments to a bad request response
    @Test void mapsIllegalArgument() { ResponseEntity<ApiError> response = handler.handleBadRequest(new IllegalArgumentException("bad unit"), request("/convert")); assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode()); assertEquals("bad unit", response.getBody().message()); }
    // Maps domain exceptions to a bad request response
    @Test void mapsDomainException() { ResponseEntity<ApiError> response = handler.handleBadRequest(new QuantityMeasurementException("invalid"), request("/add")); assertEquals("Bad Request", response.getBody().error()); assertEquals("/add", response.getBody().path()); }
    // Uses the error label when the exception message is null
    @Test void defaultsMissingMessage() { ResponseEntity<ApiError> response = handler.handleBadRequest(new IllegalArgumentException(), request("/api")); assertEquals("Bad Request", response.getBody().message()); }
    // Hides internal exception details for unexpected failures
    @Test void hidesUnexpectedFailureDetails() { ResponseEntity<ApiError> response = handler.handleUnexpected(new Exception("secret"), request("/internal")); assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode()); assertEquals("The request could not be completed", response.getBody().message()); }
    // Includes the request URI in unexpected error responses
    @Test void includesUnexpectedRequestPath() { assertEquals("/internal", handler.handleUnexpected(new Exception("secret"), request("/internal")).getBody().path()); }
}
