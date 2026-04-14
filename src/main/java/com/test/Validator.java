package com.test;

public class Validator {

    // Email validate kare
    public boolean isValidEmail(String email) {
        if(email == null) return false;
        return email.contains("@") && email.contains(".");
    }

    // Password validate kare (minimum 6 characters)
    public boolean isValidPassword(String password) {
        if(password == null) return false;
        return password.length() >= 6;
    }

    // Age validate kare (0 se 120 ke beech)
    public boolean isValidAge(int age) {
        return age >= 0 && age <= 120;
    }

    // Phone number validate kare (11 digits, starting with 03)
    public boolean isValidPhoneNumber(String phone) {
        if(phone == null) return false;
        return phone.matches("03[0-9]{9}");
    }
}