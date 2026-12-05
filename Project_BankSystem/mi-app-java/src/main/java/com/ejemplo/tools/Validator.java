package com.ejemplo.tools;

import java.math.BigDecimal; //For monetary values, BigDecimal is preferred over float or double to avoid precision issues.

//Rules of validation for user input. The maximum lengths match the database columns.
public final class Validator {

    private static final int EMAIL_LENGTH = 50;     // usuarios.correo VARCHAR(50)
    private static final int PASSWORD_LENGTH = 255; // usuarios.contraseña VARCHAR(255)

    private static final String NAME = "(?=.{3,30}$)\\p{L}+( \\p{L}+)*";
    private static final String EMAIL = "[\\w.+-]+@([\\w-]+\\.)+(com|mx|edu)";
    private static final String PHONE = "\\d{10}";
    private static final String PASSWORD =
            "(?=.*\\p{Ll})(?=.*\\p{Lu})(?=.*\\d)(?=.*[^\\p{L}\\d\\s]).{8,}";
    private static final String ACCOUNT = "\\d{16}";
    private static final String AMOUNT = "\\d{1,9}(\\.\\d{1,2})?";

    private Validator() {
    }

    public static boolean isName(String text) {
        return text.matches(NAME);
    }

    public static boolean isEmail(String text) {
        return text.length() <= EMAIL_LENGTH && text.matches(EMAIL);
    }

    public static boolean isPhone(String text) {
        return text.matches(PHONE);
    }

    public static boolean isPassword(String text) {
        return text.length() <= PASSWORD_LENGTH && text.matches(PASSWORD);
    }

    public static boolean isAccountNumber(String text) {
        return text.matches(ACCOUNT);
    }

    //Checks if the amount is a valid positive number with up to 2 decimal places.
    public static BigDecimal parseAmount(String text) {
        if (!text.matches(AMOUNT)) {
            return null;
        }
        BigDecimal amount = new BigDecimal(text);
        return amount.signum() > 0 ? amount : null;
    }
}
