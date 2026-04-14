package com.test;

import org.junit.platform.suite.api.*;

@Suite
@SelectPackages("com.test")
@IncludeTags("fast")
@ExcludeTags("slow")
public class FastTests {
}