package com.pluralsight.user_interface;

import java.util.Scanner;

public class Console {
    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Required user input for string
     * @param prompt message displayed to customer
     * @return non-empty trimmed string
     */
    public static String promptForString(String prompt) {
        return promptForString(prompt, false);
    }

    /**
     * Skippable user input for string
     * @param prompt message displayed to customer
     * @param skippable true if empty input should return null
     * @return trimmed string or null if skipped
     */
    public static String promptForString(String prompt, boolean skippable) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                if (skippable) { // If a field is skippable
                    return null;
                } else {
                    System.out.println(Colors.error("This field is required.")); // If a field is unskippable
                    continue;
                }
            }
            return input;
        }
    }

    /**
     * Required user input for whole number
     * @param prompt message displayed to customer
     * @return parsed Integer
     */
    public static Integer promptForInteger(String prompt) {
        return promptForInteger(prompt, false);
    }

    /**
     * Skippable user input for whole number
     * @param prompt message displayed to customer
     * @return parsed Integer or null if skipped
     */
    public static Integer promptForInteger(String prompt, boolean skippable) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                if (skippable) { // If a field is skippable
                    return null;
                } else {
                    System.out.println(Colors.error("This field is required.")); // If a field is unskippable
                    continue;
                }
            }

            try { // Convert string to integer
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(Colors.error("Invalid input, please enter a valid whole number."));
            } catch (Exception e) {
                System.out.println(Colors.error("Something went wrong, please try again."));
            }
        }
    }

    /**
     * Required user input for primitive int
     * @param prompt message displayed to customer
     * @return parsed int
     */
    public static int promptForInt(String prompt) {
        return promptForInt(prompt, false, 0);
    }

    /**
     * Skippable user input for primitive int
     * @param prompt message displayed to customer
     * @param skippable true if empty input should return defaultValue
     * @param defaultValue int returned when skipped
     * @return parsed int or defaultValue if skipped
     */
    public static int promptForInt(String prompt, boolean skippable, int defaultValue) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                if (skippable) {
                    return defaultValue;
                } else {
                    System.out.println(Colors.error("This field is required."));
                    continue;
                }
            }

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(Colors.error("Invalid input, please enter a valid whole number."));
            } catch (Exception e) {
                System.out.println(Colors.error("Something went wrong, please try again."));
            }
        }
    }
}

