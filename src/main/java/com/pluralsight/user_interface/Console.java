package com.pluralsight.user_interface;

import java.util.Scanner;

public class Console {
    private static final Scanner scanner = new Scanner(System.in);

    // Required user input for string
    public static String promptForString(String prompt) {
        return promptForString(prompt, false);
    }

    // Skippable user input for string
    public static String promptForString(String prompt, boolean skippable) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                if (skippable) { // If a field is skippable
                    return null;
                } else {
                    System.out.println("This field is required."); // If a field is unskippable
                    continue;
                }
            }
            return input;
        }
    }

    // Required user input for integer
    public static Integer promptForInteger(String prompt) {
        return promptForInteger(prompt, false);
    }

    // Skippable user input for integer
    public static Integer promptForInteger(String prompt, boolean skippable) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                if (skippable) { // If a field is skippable
                    return null;
                } else {
                    System.out.println("This field is required."); // If a field is unskippable
                    continue;
                }
            }

            try { // Convert string to integer
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid whole number.");
            } catch (Exception e) {
                System.out.println("Something went wrong. Please try again.");
            }
        }
    }

    public static int promptForInt(String prompt, boolean skippable, int defaultValue) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                if (skippable) { // If a field is skippable
                    return defaultValue;
                } else {
                    System.out.println("This field is required."); // If a field is unskippable
                    continue;
                }
            }

            try { // Convert string to integer
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid whole number.");
            } catch (Exception e) {
                System.out.println("Something went wrong. Please try again.");
            }
        }
    }

    // Required user input for double
    public static Double promptForDouble(String prompt) {
        return promptForDouble(prompt, false);
    }

    // Skippable field for double
    public static Double promptForDouble(String prompt, boolean skippable) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                if (skippable) { // If a field is skippable
                    return null;
                } else {
                    System.out.println("This field is required."); // If a field is unskippable
                    continue;
                }
            }

            try { // Convert string to double
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            } catch (Exception e) {
                System.out.println("Something went wrong. Please try again.");
            }
        }
    }
}

