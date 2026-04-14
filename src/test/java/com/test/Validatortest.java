package com.test;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class ValidatorTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        validator = new Validator();
    }

    // ========== Email Validation Tests ==========

    @Tag("fast")
    @Test
    @DisplayName("Sahi email ho to true return kare")
    void should_returnTrue_when_emailIsValid() {
        assertTrue(validator.isValidEmail("test@example.com"));
    }

    @Tag("fast")
    @Test
    @DisplayName("Email mein @ na ho to false return kare")
    void should_returnFalse_when_emailMissingAt() {
        assertFalse(validator.isValidEmail("testexample.com"));
    }

    @Tag("fast")
    @Test
    @DisplayName("Email mein . na ho to false return kare")
    void should_returnFalse_when_emailMissingDot() {
        assertFalse(validator.isValidEmail("test@examplecom"));
    }

    @Tag("fast")
    @Test
    @DisplayName("Email null ho to false return kare")
    void should_returnFalse_when_emailIsNull() {
        assertFalse(validator.isValidEmail(null));
    }

    // ========== Password Validation Tests ==========

    @Tag("fast")
    @Test
    @DisplayName("Password 6+ characters ho to true return kare")
    void should_returnTrue_when_passwordHasMinLength() {
        assertTrue(validator.isValidPassword("123456"));
    }

    @Tag("fast")
    @Test
    @DisplayName("Password 6 se kam ho to false return kare")
    void should_returnFalse_when_passwordTooShort() {
        assertFalse(validator.isValidPassword("12345"));
    }

    @Tag("fast")
    @Test
    @DisplayName("Password null ho to false return kare")
    void should_returnFalse_when_passwordIsNull() {
        assertFalse(validator.isValidPassword(null));
    }

    // ========== Age Validation Tests ==========

    @Tag("fast")
    @Test
    @DisplayName("Age 0-120 ke beech ho to true return kare")
    void should_returnTrue_when_ageInValidRange() {
        assertTrue(validator.isValidAge(25));
    }

    @Tag("fast")
    @Test
    @DisplayName("Age 0 se kam ho to false return kare")
    void should_returnFalse_when_ageNegative() {
        assertFalse(validator.isValidAge(-1));
    }

    @Tag("fast")
    @Test
    @DisplayName("Age 120 se zyada ho to false return kare")
    void should_returnFalse_when_ageTooHigh() {
        assertFalse(validator.isValidAge(150));
    }

    @Tag("fast")
    @Test
    @DisplayName("Age 0 ho to true return kare (boundary)")
    void should_returnTrue_when_ageIsZero() {
        assertTrue(validator.isValidAge(0));
    }

    @Tag("fast")
    @Test
    @DisplayName("Age 120 ho to true return kare (boundary)")
    void should_returnTrue_when_ageIsOneHundredTwenty() {
        assertTrue(validator.isValidAge(120));
    }

    // ========== Phone Validation Tests ==========

    @Tag("fast")
    @Test
    @DisplayName("Sahi phone number ho to true return kare")
    void should_returnTrue_when_phoneNumberValid() {
        assertTrue(validator.isValidPhoneNumber("03001234567"));
    }

    @Tag("fast")
    @Test
    @DisplayName("Phone number 03 se start na ho to false return kare")
    void should_returnFalse_when_phoneNotStartWith03() {
        assertFalse(validator.isValidPhoneNumber("0312345678"));
    }

    @Tag("fast")
    @Test
    @DisplayName("Phone number 11 digits na ho to false return kare")
    void should_returnFalse_when_phoneWrongLength() {
        assertFalse(validator.isValidPhoneNumber("0300123456"));
    }

    @Tag("fast")
    @Test
    @DisplayName("Phone number null ho to false return kare")
    void should_returnFalse_when_phoneIsNull() {
        assertFalse(validator.isValidPhoneNumber(null));
    }
}