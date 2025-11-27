package com.airtribe.studentmanagement.util;

import java.util.Scanner;

/**
 * Utility class for handling console input operations.
 * Provides common methods for reading different types of input from the user.
 */
public class InputUtil {
    // Static Scanner instance shared across all input operations
    private static Scanner scanner = new Scanner(System.in);
    
    /**
     * Set the Scanner instance (useful for testing or custom input sources)
     */
    public static void setScanner(Scanner scanner) {
        InputUtil.scanner = scanner;
    }
    
    /**
     * Get the current Scanner instance
     */
    public static Scanner getScanner() {
        return scanner;
    }
    
    /**
     * Read a string input from the console
     * @param prompt The prompt message to display
     * @return The trimmed string input from the user
     */
    public static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    
    /**
     * Read an integer input from the console with validation
     * @param prompt The prompt message to display
     * @return The integer value entered by the user
     */
    public static int getIntInput(String prompt) {
        System.out.print(prompt);
        try {
            int value = Integer.parseInt(scanner.nextLine().trim());
            return value;
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a number.");
            return getIntInput(prompt);
        }
    }
    
    /**
     * Read a double input from the console with validation
     * @param prompt The prompt message to display
     * @return The double value entered by the user
     */
    public static double getDoubleInput(String prompt) {
        System.out.print(prompt);
        try {
            double value = Double.parseDouble(scanner.nextLine().trim());
            return value;
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a number.");
            return getDoubleInput(prompt);
        }
    }
}


