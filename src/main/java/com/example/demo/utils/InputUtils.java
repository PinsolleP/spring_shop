package com.example.demo.utils;

import java.math.BigDecimal;
import java.util.Scanner;

/**
 * Provides utility methods to read and validate user input.
 *
 * All methods are static and can be used without creating an instance
 * of this class.
 */
public class InputUtils {
    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    private InputUtils() {
        /* This utility class should not be instantiated */
    }

    /**
     * Reads a boolean value from the user.
     *
     * Accepts "yes" or "y" for true and "no" or "n" for false.
     *
     * @param scanner the scanner used to read user input
     * @return true if the user enters yes or y, false if the user enters no or n
     */
    public static boolean readBoolean(Scanner scanner) {
        boolean result = false;
        boolean isInputValid = false;
        while (!isInputValid) {
            String input = scanner.next();
            if (input.equalsIgnoreCase("y") || input.equalsIgnoreCase("yes")) {
                isInputValid = true;
                result = true;
            } else if (input.equalsIgnoreCase("n") || input.equalsIgnoreCase("no")) {
                isInputValid = true;
            } else {
                System.out.println("Saisie incorrecte (y/n) attendus");
            }
        }
        return result;
    }

    /**
     * Reads an integer within the specified range.
     *
     * @param scan the scanner used to read user input
     * @param min the minimum allowed value
     * @param max the maximum allowed value
     * @return the validated integer
     */
    public static Integer readInteger(Scanner scan, int min, int max) {
        Integer number = null;
        boolean isInputValid = false;
        do {
            String numberString = scan.next();
            try {
                number = Integer.parseInt(numberString.trim());
                if (number >= min && number <= max) {
                    isInputValid = true;
                } else System.out.println("Veuillez saisir un nombre entre " + min + " et " + max);
            } catch (NumberFormatException e) {
                // Gérer l'erreur si le string n'est pas un nombre
                System.out.println("Ce n'est pas un nombre valide !");
            }
        } while (!isInputValid);
        return number;
    }

    /**
     * Reads a string matching the specified regular expression.
     *
     * @param scanner the scanner used to read user input
     * @param regex the regular expression used for validation
     * @param errorMessage the message displayed when the input is invalid
     * @return the validated string
     */
    public static String readMatchingRegex(Scanner scanner, String regex, String errorMessage) {
        boolean isInputValid = false;
        String res = "";
        while (!isInputValid) {
            res = scanner.next();
            if (res.matches(regex)) {
                isInputValid = true;
            } else {
                System.out.println(errorMessage);
            }
        }
        return res;
    }

    /**
     * Reads a non-empty line of text.
     *
     * @param scanner the scanner used to read user input
     * @return the validated non-empty string
     */
    public static String readNonEmptyLine(Scanner scanner) {
        String res = scanner.nextLine(); // empty previous scanner.next that leave a \n
        while (res.isEmpty()) {
            res = scanner.nextLine();
            if (res.isEmpty()) {
                System.out.println("La chaine ne peux pas etre vide");
            }
        }
        return res;
    }

    /**
     * Reads a long integer within the specified range.
     *
     * @param scanner the scanner used to read user input
     * @param min the minimum allowed value
     * @param max the maximum allowed value
     * @return the validated long integer
     */
    public static Long readLong(Scanner scanner, long min, long max) {
        Long number = null;
        boolean isInputValid = false;

        do {
            String numberString = scanner.next();

            try {
                number = Long.parseLong(numberString.trim());

                if (number >= min && number <= max) {
                    isInputValid = true;
                } else {
                    System.out.println("Veuillez saisir un nombre entre " + min + " et " + max);
                }

            } catch (NumberFormatException e) {
                System.out.println("Ce n'est pas un nombre valide !");
            }

        } while (!isInputValid);

        return number;
    }
}
