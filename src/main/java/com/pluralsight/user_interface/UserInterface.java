package com.pluralsight.user_interface;

import com.pluralsight.models.menu_items.BottledDrink;
import com.pluralsight.models.menu_items.IceCream;
import com.pluralsight.models.menu_items.Item;
import com.pluralsight.models.menu_items.Tea;
import com.pluralsight.models.tea_options.*;

import java.util.ArrayList;
import java.util.List;

public class UserInterface {

    public static boolean orderCancelled = false;

    /**
     * Displays home screen
     *
     */
    public static void displayHomeScreen() {
        int choice;
        do {
            System.out.println("""
                    \nWould you like to start a new order?
                    [1] New order
                    [0] Exit""");
            choice = Console.promptForInteger("› Select: ", false);
            //todo NullPointerException?? 
            switch (choice) { // Process selected menu option
                case 1 -> displayOrderScreen();
                case 0 -> {
                    System.out.println("\nThank you for stopping by! See you soon.");
//                    world.dispose(); // Closes the Turtle window //todo remove after
//                    System.exit(0); // Terminates the JVM process
                }
                default -> System.out.println("Invalid option, please try again.");
            }
        } while (choice != 0);
    }

    /**
     * Displays order screen
     */
    private static void displayOrderScreen() {
        orderCancelled = false;
        while (true) {
            if (orderCancelled) {
                return;
            }
            System.out.println("""
                    \nExplore our menu
                    [1] Tea drinks
                    [2] Bottled drinks
                    [3] Ice cream
                    [4] Checkout
                    [0] Cancel order""");
            Integer choice = Console.promptForInteger("› Select: ", false);
            switch (choice) { // Process selected menu option
                case 1 -> {
                    addTeaDrink();
                    continue;
                }
                case 2 -> {
                    addBottledDrink();
                    continue;
                }
                case 3 -> {
                    addIceCream();
                    continue;
                }
                case 4 -> {
                    checkout();
                    continue;
                }
                case 0 -> {
                    confirmOrderCancellation();
                    return;
                }
                default -> System.out.println("Invalid option, please try again.");
            }
        }
    }

    /**
     * Customizes tea drink and adds it to order
     *
     */
    private static void addTeaDrink() {
        TeaSize size = selectFromTeaOptions(
                "What drink size would you like?", TeaSize.values()); // Prompt for tea size
        if (size == null) {
            return;
        } // Cancels this tea and returns to order screen

        BaseTea base = selectFromTeaOptions(
                "What base tea flavor would you like?", BaseTea.values()); // Prompt for base tea flavor
        if (base == null) {
            return;
        } // Cancels this tea and returns to order screen

        Milk milk = selectFromTeaOptions(
                "Would you like any milk?", Milk.values()); // Prompt for milk type
        if (milk == null) {
            return;
        } // Cancels this tea and returns to order screen

        Boolean extraMilk = false;
        if (milk != Milk.NONE) { // Prompt for extra milk only if milk was selected
            extraMilk = selectExtraTopping("Would you like extra milk?");
        }
        if (extraMilk == null) {
            return;
        } // Cancels this tea and returns to order screen

        PremiumTopping foam = selectFromTeaOptions("""
                Add our handcrafted cloud foam
                (Whipped cream cheese, cream, milk, and salt
                for a rich, slightly salty-sweet foam):""", PremiumTopping.values()); // Prompt for premium topping
        if (foam == null) {
            return;
        } // Cancels this tea and returns to order screen

        Boolean extraFoam = false;
        if (foam != PremiumTopping.NONE) { // Prompt for extra foam only if foam was selected
            extraFoam = selectExtraTopping("Would you like extra foam?");
        }
        if (extraFoam == null) {
            return;
        } // Cancels this tea and returns to order screen

        List<RegularTopping> regularToppings = selectRegularToppings(); // Prompt for regular toppings
        if (orderCancelled) {
            return;
        }

        Sugar sugar = selectFromTeaOptions(
                "Adjust sugar amount for your tea:", Sugar.values()); // Prompt for sugar option
        if (sugar == null) {
            return;
        } // Cancels this tea and returns to order screen

        Ice ice = selectFromTeaOptions(
                "How much ice would you like?", Ice.values()); // Prompt for ice option
        if (ice == null) {
            return;
        } // Cancels this tea and returns to order screen

        Tea tea = new Tea(size, base, milk, extraMilk, foam, extraFoam, regularToppings, sugar, ice); // Create a tea based on user inputs
        System.out.println(tea.toString());
    }

    /**
     * Prompts customer for extra topping amount
     *
     * @param text
     * @return
     */
    private static Boolean selectExtraTopping(String text) {
        System.out.printf("""
                %n%s
                [1] Yes
                [2] No
                [0] Cancel tea & return to menu
                """, text);
        while (true) {
            int choice = Console.promptForInteger("› Select: ", false);
            switch (choice) {
                case 1 -> {
                    return true;
                }
                case 2 -> {
                    return false;
                }
                case 0 -> {
                    return null;
                }
            }
        }
    }

    /**
     * Prompts customer for regular toppings – up to 3 choices
     */
    private static List<RegularTopping> selectRegularToppings() {
        int maxToppings = 3;
        List<RegularTopping> selectedToppings = new ArrayList<>();
        System.out.println("\nWould you like any toppings?" +
                "\nYou can select up to 3 (e.g. 1, 3, 7):" +
                "\n[1] " + RegularTopping.BROWN_SUGAR_BOBA +
                "\n[2] " + RegularTopping.CRYSTAL_BOBA +
                "\n[3] " + RegularTopping.SAGO_PEARLS +
                "\n[4] " + RegularTopping.MANGO_PUREE +
                "\n[5] " + RegularTopping.STRAWBERRY_PUREE +
                "\n[6] " + RegularTopping.GREEN_GRAPE_PUREE +
                "\n[7] " + RegularTopping.GRAPEFRUIT_PULP +
                "\n[8] " + RegularTopping.GUAVA_JUICE +
                "\n[9] " + RegularTopping.COCONUT_MILK_JELLY +
                "\n[10] No toppings" +
                "\n[0] Cancel Order");
        while (true) {
            String input = Console.promptForString("› Select: ", false);
            if (input.isEmpty()) { // Prompt for input again if input is empty
                System.out.println("Please enter a valid menu option.");
                continue;
            } else if (input.equals("0")) {
                confirmOrderCancellation();
                return null;
            } else if (input.equals("10")) {
                return new ArrayList<>();
            }
            String[] choices = input.split(","); // Split user input
            if (choices.length > maxToppings) {
                System.out.println("Please select up to 3 toppings.");
                continue;
            }
            boolean invalid = false; // Used for prompting customer again in case some choice was invalid
            for (String c : choices) {
                c = c.trim();
                if (c.isEmpty()) {
                    invalid = true;
                    break;
                }
                try {
                    int choice = Integer.parseInt(c);
                    RegularTopping topping = null;
                    switch (choice) { // Process selected topping
                        case 1 -> topping = RegularTopping.BROWN_SUGAR_BOBA;
                        case 2 -> topping = RegularTopping.CRYSTAL_BOBA;
                        case 3 -> topping = RegularTopping.SAGO_PEARLS;
                        case 4 -> topping = RegularTopping.MANGO_PUREE;
                        case 5 -> topping = RegularTopping.STRAWBERRY_PUREE;
                        case 6 -> topping = RegularTopping.GREEN_GRAPE_PUREE;
                        case 7 -> topping = RegularTopping.GRAPEFRUIT_PULP;
                        case 8 -> topping = RegularTopping.GUAVA_JUICE;
                        case 9 -> topping = RegularTopping.COCONUT_MILK_JELLY;
                        default -> {
                        }
                    }
                    if (topping == null) {
                        invalid = true;
                        break; // Exits "for" loop, prompts "while" again
                    }
                    selectedToppings.add(topping);
                } catch (Exception e) {
                    invalid = true;
                    break;
                }
            }
            if (invalid) {
                System.out.println("Invalid option, please try again.");
                continue;
            }
            return selectedToppings;
        }
    }

    /**
     * Prompts customer to add bottled drink
     *
     */
    private static void addBottledDrink() {
        BottledDrink drink;
        System.out.println(
                "\n── Bottled Drinks (12oz | 355ml) ──────────" +
                        "\n[1] " + BottledDrink.WATER.toStringWithPrice() +
                        "\n[2] " + BottledDrink.FRESH_GRAPE_JUICE.toStringWithPrice() +
                        "\n[3] " + BottledDrink.FRESH_GUAVA_JUICE.toStringWithPrice() +
                        "\n[0] Cancel" +
                        "\n───────────────────────────────────────────");
        while (true) {
            int choice = Console.promptForInteger("› Select: ", false);
            switch (choice) { // Process selected menu option
                case 1 -> {
                    drink = BottledDrink.WATER;
                    return;
                }
                case 2 -> {
                    drink = BottledDrink.FRESH_GRAPE_JUICE;
                    return;
                }
                case 3 -> {
                    drink = BottledDrink.FRESH_GUAVA_JUICE;
                    return;
                }
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid option, please try again.");
            }
        }
        // todo add to order
    }

    /**
     * Prompts customer to add ice cream
     *
     */
    private static void addIceCream() {
        IceCream iceCream;
        System.out.println(
                "\n── Ice Cream (5oz | 140g) ───────────" +
                        "\n[1] " + IceCream.JASMINE_VANILLA.toStringWithPrice() +
                        "\n[2] " + IceCream.SALTED_CREAM_BLACK_TEA.toStringWithPrice() +
                        "\n[0] Cancel" +
                        "\n───────────────────────────────────────────");
        while (true) {
            int choice = Console.promptForInteger("› Select: ", false);
            switch (choice) { // Process selected menu option
                case 1 -> {
                    iceCream = IceCream.JASMINE_VANILLA;
                    return;
                }
                case 2 -> {
                    iceCream = IceCream.SALTED_CREAM_BLACK_TEA;
                    return;
                }
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid option, please try again.");
            }
        }
        // todo add to order
    }

    /**
     * Adds bottled drink or ice cream to order
     *
     * @param header
     * @param Item[] options
     * @param <T>
     * @return
     */
    private static <T extends Item> T addSide(String header, Item[] options) {
        System.out.println("\n" + header);
        System.out.println("\n───────────────────────────────────────────");
        for (int i = 0; i < options.length; i++) {
            System.out.println("[" + (i + 1) + "] " + options[i]); // Print side options in format "[1] Water"
        }
        System.out.println("""
                [0] Return to menu
                ───────────────────────────────────────────""");
        return options;
    }

    /**
     * Method to replace all separate enum methods
     */
    private static <T> T selectFromTeaOptions(String header, T[] teaOptions) {
        System.out.println("\n" + header); // Print header, for example "What tea size would you like?"
        System.out.println("\n───────────────────────────────────────────");
        for (int i = 0; i < teaOptions.length; i++) { // Display all values in enum class
            System.out.println("[" + (i + 1) + "] " + teaOptions[i]); // Print menu option in format "[1] Small"
        }
        System.out.println("""
                [0] Cancel tea & return to menu
                ───────────────────────────────────────────""");

        while (true) {
            int choice = Console.promptForInteger("› Select: ", false);
            if (choice == 0) {
                return null;
            } else if (choice > 0
                    && choice <= teaOptions.length) {
                return teaOptions[choice - 1]; // If customer selects [1], 1st value index is [0]
            } else {
                System.out.println("Invalid option, please try again.");
            }
        }
    }

    private static void checkout() {
    }

    private static void confirmOrderCancellation() {
        //todo
        System.out.println("Order cancelled. ");
        orderCancelled = true;
    }
}

