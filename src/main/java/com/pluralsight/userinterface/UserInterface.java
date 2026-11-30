package com.pluralsight.userinterface;

public class UserInterface {

    /** Displays home screen
     *
     */
    public static void displayHomeScreen() {
        int selectedOption;
        do {
            System.out.println("""
                    Would you like to start a new order?
                    [1] New order
                    [0] Exit""");
            selectedOption = Console.promptForInt(
                    "› Select: ", false);

            //todo NullPointerException?? 
            switch (selectedOption) { // Process selected menu option
                case 1 -> displayOrderScreen();
                case 0 -> {
                    System.out.println("\nThank you for stopping by! See you soon.");
//                    world.dispose(); // Closes the Turtle window //todo remove after
//                    System.exit(0); // Terminates the JVM process
                }
                default -> System.out.println("Invalid option, please try again.");
            }
        } while (selectedOption != 0);
    }

    /** Displays order screen
     */
    private static void displayOrderScreen() {
        int selectedOption;
        do {
            System.out.println("""
                    Explore our menu
                    [1] Tea drinks
                    [2] Bottled drinks
                    [3] Ice cream
                    [4] Checkout
                    [0] Cancel order""");
            selectedOption = Console.promptForInt(
                    "› Select: ", false);

            switch (selectedOption) { // Process selected menu option
                case 1 -> processAddTeaDrink();
                case 2 -> processAddBottledDrink();
                case 3 -> processAddIceCream();
                case 4 -> processCheckout();
                case 0 -> confirmCancelOrder();
                default -> System.out.println("Invalid option, please try again.");
            }
        } while (selectedOption != 0);
    }

    /** Select and customize tea drink
     *
     */
    private static void processAddTeaDrink() {
    }

    /** Select bottled drink flavor
     *
     */
    private static void processAddBottledDrink() {
    }

    private static void processAddIceCream() {
    }

    private static void processCheckout() {
    }

    private static void confirmCancelOrder() {
    }
}

