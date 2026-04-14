package com.test;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Tag("fast")
    @Test
    @DisplayName("Age 18+ ho to adult return kare")
    void should_returnTrue_when_ageIs18OrMore() {
        User user = new User("Ali", "ali@test.com", 20);
        assertTrue(user.isAdult());
    }

    @Tag("fast")
    @Test
    @DisplayName("Age 18 se kam ho to adult return nahi kare")
    void should_returnFalse_when_ageIsLessThan18() {
        User user = new User("Ali", "ali@test.com", 16);
        assertFalse(user.isAdult());
    }

    @Tag("fast")
    @Test
    @DisplayName("Email mein @ ho to valid email return kare")
    void should_returnTrue_when_emailContainsAt() {
        User user = new User("Ali", "ali@test.com", 20);
        assertTrue(user.isValidEmail());
    }

    @Tag("fast")
    @Test
    @DisplayName("Email mein @ na ho to invalid email return kare")
    void should_returnFalse_when_emailDoesNotContainAt() {
        User user = new User("Ali", "ali.test.com", 20);
        assertFalse(user.isValidEmail());
    }
    @Test
    @Tag("fast")
    @DisplayName("User ka name return kare")
    void should_returnName_when_getNameCalled() {
        User user = new User("Ali", "ali@test.com", 20);
        assertEquals("Ali", user.getName());
    }

    @Test
    @Tag("fast")
    @DisplayName("User ka email return kare")
    void should_returnEmail_when_getEmailCalled() {
        User user = new User("Ali", "ali@test.com", 20);
        assertEquals("ali@test.com", user.getEmail());
    }

    @Test
    @Tag("fast")
    @DisplayName("User ki age return kare")
    void should_returnAge_when_getAgeCalled() {
        User user = new User("Ali", "ali@test.com", 20);
        assertEquals(20, user.getAge());
    }

    @Tag("fast")
    @Test
    @DisplayName("Email null ho to invalid return kare")
    void should_returnFalse_when_emailIsNull() {
        User user = new User("Ali", null, 20);
        assertFalse(user.isValidEmail());
    }
}