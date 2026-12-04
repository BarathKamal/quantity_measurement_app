package com.app.quantitymeasurement.config;

import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Method;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/** Verifies the Spring Security configuration contract.
 * Covers configuration metadata and the filter chain bean signature.
 */
class SecurityConfigTest {
    // Marks the class as Spring configuration
    @Test void declaresConfiguration() { assertNotNull(SecurityConfig.class.getAnnotation(Configuration.class)); }
    // Provides a filter chain factory method
    @Test void declaresFilterChainMethod() throws Exception { assertNotNull(SecurityConfig.class.getMethod("securityFilterChain", HttpSecurity.class)); }
    // Marks the filter chain factory as a Spring bean
    @Test void marksFilterChainAsBean() throws Exception { Method method = SecurityConfig.class.getMethod("securityFilterChain", HttpSecurity.class); assertNotNull(method.getAnnotation(Bean.class)); }
    // Returns Spring Security's filter chain type
    @Test void returnsFilterChainType() throws Exception { assertEquals(SecurityFilterChain.class, SecurityConfig.class.getMethod("securityFilterChain", HttpSecurity.class).getReturnType()); }
    // Declares checked setup failures from Spring Security
    @Test void declaresCheckedException() throws Exception { Method method = SecurityConfig.class.getMethod("securityFilterChain", HttpSecurity.class); assertTrue(java.util.Arrays.asList(method.getExceptionTypes()).contains(Exception.class)); }
}
