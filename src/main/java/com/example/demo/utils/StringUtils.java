package com.example.demo.utils;

/**
 * Provides utility methods for string manipulation.
 * All methods are static and can be used without creating an instance
 * of this class.
 */
public class StringUtils {

    /**
     * Prevents instantiation of this utility class.
     */
    private StringUtils() {

        /* This utility class should not be instantiated */
    }

    /**
     * Adjusts the string to the specified length by truncating it
     * or padding it with spaces.
     *
     * @param string the string to adjust
     * @param size the required string length
     * @return the adjusted string with the specified length
     */
    public static String padOrTrunc(String string, int size) {
        if (string.length() > size) {
            return string.substring(0, size);
        }
        StringBuilder res = new StringBuilder();
        res.append(string);
        while (res.length() != size) {
            res.append(" ");
        }
        return res.toString();
    }

    /**
     * Repeats the specified string a given number of times.
     *
     * @param string the string to repeat
     * @param number the number of repetitions
     * @return the resulting string containing the repeated value
     */
    public static String repeat(String string, int number) {
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < number; i++) {
            res.append(string);
        }
        return res.toString();
    }
}
