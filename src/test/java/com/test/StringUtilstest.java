package com.test;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class StringUtilsTest {

    private StringUtils stringUtils;

    @BeforeEach
    void setUp() {
        stringUtils = new StringUtils();
    }

    @Tag("fast")
    @Test
    @DisplayName("Null string ho to blank return kare")
    void should_returnTrue_when_stringIsNull() {
        assertTrue(stringUtils.isBlank(null));
    }

    @Tag("fast")
    @Test
    @DisplayName("Empty string ho to blank return kare")
    void should_returnTrue_when_stringIsEmpty() {
        assertTrue(stringUtils.isBlank(""));
    }

    @Tag("fast")
    @Test
    @DisplayName("Space wali string ho to blank return kare")
    void should_returnTrue_when_stringHasOnlySpaces() {
        assertTrue(stringUtils.isBlank("   "));
    }

    @Tag("fast")
    @Test
    @DisplayName("Text wali string ho to blank return nahi kare")
    void should_returnFalse_when_stringHasText() {
        assertFalse(stringUtils.isBlank("Hello"));
    }

    @Tag("fast")
    @Test
    @DisplayName("String reverse kare")
    void should_returnReversedString() {
        assertEquals("olleH", stringUtils.reverse("Hello"));
    }

    @Tag("fast")
    @Test
    @DisplayName("Null reverse kare to null return kare")
    void should_returnNull_when_reverseNull() {
        assertNull(stringUtils.reverse(null));
    }

    @Tag("fast")
    @Test
    @DisplayName("Capitalize first letter")
    void should_capitalizeFirstLetter() {
        assertEquals("Hello", stringUtils.capitalize("hello"));
    }

    @Tag("fast")
    @Test
    @DisplayName("Null capitalize kare to null return kare")
    void should_returnNull_when_capitalizeNull() {
        assertNull(stringUtils.capitalize(null));
    }
}