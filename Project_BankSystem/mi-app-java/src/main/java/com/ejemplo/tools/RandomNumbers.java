package com.ejemplo.tools;

import java.security.SecureRandom; //For generating secure random numbers, SecureRandom is preferred over Random for better randomness and security.

//Generates random numbers for various purposes, such as account numbers or security codes.
public final class RandomNumbers {

    private static final SecureRandom RANDOM = new SecureRandom();

    private RandomNumbers() {
    }

    public static String digits(int length) {
        StringBuilder result = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            result.append(RANDOM.nextInt(10));
        }
        return result.toString();
    }
}
