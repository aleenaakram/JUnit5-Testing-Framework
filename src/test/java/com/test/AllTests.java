package com.test;

import org.junit.platform.suite.api.*;

@Suite
@SelectClasses({
        calculatorTest.class,
        UserTest.class,
        StringUtilsTest.class,
        ValidatorTest.class
})
public class AllTests {
}