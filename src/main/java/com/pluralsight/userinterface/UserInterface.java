package com.pluralsight.userinterface;

import com.pluralsight.models.Drink;
import com.pluralsight.models.options.BaseTea;
import com.pluralsight.models.options.DrinkSize;
import com.pluralsight.models.options.Milk;

public class UserInterface {

    /**
     * Displays home screen
     *
     */
    public static void displayHomeScreen() {
        int selectedOption;
        do {
            System.out.println("""
                    \nWould you like to start a new order?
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

    /**
     * Displays order screen
     */
    private static void displayOrderScreen() {
        int selectedOption;
        System.out.println("""
                \nExplore our menu
                [1] Tea drinks
                [2] Bottled drinks
                [3] Ice cream
                [4] Checkout
                [0] Cancel order""");
        do {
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

    /**
     * Select and customize tea drink
     *
     */
    private static void processAddTeaDrink() {
        int selectedOption;
        DrinkSize size;
        BaseTea base;

        // Prompt user for base tea flavor
        System.out.println("\nWhat base tea flavor would you prefer?:" +
                        "\n[1] " + BaseTea.OOLONG +
                        "\n[2] " + BaseTea.JASMINE_GREEN +
                        "\n[3] " + BaseTea.WHITE +
                        "\n[4] " + BaseTea.BLACK +
                "\n[0] Cancel order");
        do {
            selectedOption = Console.promptForInt(
                    "› Select: ", false);
            switch (selectedOption) { // Process selected menu option
                case 1 -> base = BaseTea.OOLONG;
                case 2 -> base = BaseTea.JASMINE_GREEN;
                case 3 -> base = BaseTea.WHITE;
                case 4 -> base = BaseTea.BLACK;
                case 0 -> confirmCancelOrder();
                default -> System.out.println("Invalid option, please try again.");
            }
        } while (selectedOption != 0);

        // Prompt user for drink size
        System.out.println("\nWhat drink size would you like? " +
                        "\n[1] " + DrinkSize.SMALL +
                        "\n[2] " + DrinkSize.MEDIUM +
                        "\n[3] " + DrinkSize.LARGE +
                "\n[0] Cancel order");
        do {
            selectedOption = Console.promptForInt(
                    "› Select: ", false);
            switch (selectedOption) { // Process selected menu option
                case 1 -> size = DrinkSize.SMALL;
                case 2 -> size = DrinkSize.MEDIUM;
                case 3 -> size = DrinkSize.LARGE;
                case 0 -> confirmCancelOrder();
                default -> System.out.println("Invalid option, please try again.");
            }
        } while (selectedOption != 0);

        // Prompt user for milk
    }

    /**
     * Select bottled drink flavor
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

