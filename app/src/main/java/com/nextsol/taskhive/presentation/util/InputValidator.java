package com.nextsol.taskhive.presentation.util;


import android.util.Patterns;

import java.util.regex.Pattern;

public class InputValidator {

    private static final int MIN_PASSWORD_LENGTH = 6;

    // Allows formats like: 21-ARID-1735 or 21-ARID-9999

    private static final Pattern STUDENT_REG_NO_PATTERN = Pattern.compile("^\\d{2}-ARID-\\d{3,4}$", Pattern.CASE_INSENSITIVE);

    private static final Pattern TEACHER_REG_NO_PATTERN = Pattern.compile("^uiit\\d{3,4}$", Pattern.CASE_INSENSITIVE);

    private static final Pattern NAME_PATTERN = Pattern.compile("^[a-zA-Z ]{2,30}$");

    public static boolean isValidEmail(String email) {
        return email != null && Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }


     // Checks if a password is valid (non-null, minimum 6 characters, no whitespace).

    public static boolean isValidPassword(String password) {
        return password != null && password.trim().length() >= MIN_PASSWORD_LENGTH && !password.contains(" ");
    }

    public static boolean doPasswordsMatch(String password, String confirmPassword) {
        return password != null && password.equals(confirmPassword);
    }

    public static boolean isValidName(String name) {
        return name != null && NAME_PATTERN.matcher(name.trim()).matches();
    }


    public static boolean isStudentValidRegistrationNumber(String regNo) {
        return regNo != null && STUDENT_REG_NO_PATTERN.matcher(regNo.trim().toUpperCase()).matches();
    }

    public static boolean isTeacherValidRegistrationNumber(String regNo) {
        return regNo != null && TEACHER_REG_NO_PATTERN.matcher(regNo.trim().toUpperCase()).matches();
    }
    public static String getRegNoFromEmail(String email) {
        if (email != null && email.endsWith("@gmail.com")) {
            return email.replace("@gmail.com", "");
        }
        return email; // fallback if it's not in expected format
    }
}
