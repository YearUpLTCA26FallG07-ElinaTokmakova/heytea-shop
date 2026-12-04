package com.pluralsight.user_interface;

public class Colors {

    // ANSI color codes
    public static final String RESET = "\u001B[0m";
    public static final String BOLD = "\u001B[1m";
    public static final String BLUE = "\u001B[38;5;153m";   // pastel blue
    public static final String GREEN = "\u001B[38;5;114m";  // soft green
    public static final String RED = "\u001B[38;5;217m";    // pastel red
    public static final String GRAY = "\u001B[38;5;245m";   // dim text

    private Colors() {
        // utility class, no objects needed
    }

    /**
     * Pastel blue bold header, e.g. "Explore our menu"
     */
    public static String header(String text) {
        return BOLD + BLUE + text + RESET;
    }

    /**
     * Green checkmark followed by normal text, e.g. "✓ Tea was added to your cart."
     */
    public static String success(String text) {
        return GREEN  + text + RESET;
    }

    /**
     * Red warning symbol and text, e.g. "△ Invalid option, please try again."
     */
    public static String error(String text) {
        return RED + text + RESET;
    }

    /**
     * Gray text for dividers and hints
     */
    public static String dim(String text) {
        return GRAY + text + RESET;
    }
}