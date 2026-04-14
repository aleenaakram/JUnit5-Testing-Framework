package com.test;

public class StringUtils {

    public boolean isBlank(String str) {
        return str == null || str.trim().isEmpty();
    }

    public String reverse(String str) {
        if(str == null) return null;
        return new StringBuilder(str).reverse().toString();
    }

    public String capitalize(String str) {
        if(str == null || str.isEmpty()) return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }
}