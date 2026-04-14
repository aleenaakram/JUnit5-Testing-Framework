package com.test;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class calculatorTest {

    private calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new calculator();
    }
    @Tag("fast")
    @Test
    @DisplayName("return sum of positive numbers")
    void should_ReturnSum_when_AddPositiveNumbers() {
        int result = calculator.add(5, 3);
        assertEquals(8, result);
    }

    @Tag("fast")
    @Test
    @DisplayName("throw exception if divide by zero")
    void should_ThrowException_when_DivideByZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.divide(10, 0);
        });
    }

    @Tag("fast")
    @Test
    @DisplayName("return product of positive numbers")
    void should_ReturnProduct_when_MultiplyPositiveNumbers() {
        int result = calculator.multiply(4, 6);
        assertEquals(24, result);
    }

    @Tag("fast")
    @Test
    @DisplayName("return difference of positive numbers ")
    void should_ReturnDifference_when_SubtractPositiveNumbers() {
        int result = calculator.subtract(10, 3);
        assertEquals(7, result);
    }
}