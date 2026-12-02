package com.pluralsight.user_interface;

import com.pluralsight.models.menu_items.BottledDrink;
import com.pluralsight.models.menu_items.IceCream;
import com.pluralsight.models.menu_items.Tea;
import com.pluralsight.models.tea_options.*;

import java.util.ArrayList;
import java.util.List;

public class UserInterface {

    /**
     * Displays home screen
     *
     */
    public static boolean orderCancelled = false;

    public static void displayHomeScreen() {
        int choice;
        do {
            System.out.println("""
                    \nWould you like to start a new order?
                    [1] New order
                    [0] Exit""");
            choice = Console.promptForInt("› Select: ", false);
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
            int choice = Console.promptForInt("› Select: ", false);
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
     * Select and customize tea drink
     *
     */
    private static void addTeaDrink() {
        TeaSize size = selectTeaSize(); // Prompt for tea size
        if (orderCancelled) {
            return;
        }
        BaseTea base = selectBaseTea(); // Prompt for base tea flavor
        if (orderCancelled) {
            return;
        }
        Milk milk = selectMilk(); // Prompt for milk type
        if (orderCancelled) {
            return;
        }
        boolean extraMilk = false;
        if (milk != Milk.NONE) { // Prompt for extra milk only if milk was selected
            extraMilk = selectExtraTopping("Would you like extra milk?");
        }
        if (orderCancelled) {
            return;
        }
        PremiumTopping foam = selectPremiumTopping(); // Prompt for premium topping
        if (orderCancelled) {
            return;
        }
        boolean extraFoam = false;
        if (foam != PremiumTopping.NONE) { // Prompt for extra foam only if foam was selected
            extraFoam = selectExtraTopping("Would you like extra foam?");
        }
        if (orderCancelled) {
            return;
        }
        List<RegularTopping> regularToppings = addRegularToppings(); // Prompt for regular toppings
        if (orderCancelled) {
            return;
        }
        Sugar sugar = selectSugar(); // Prompt for sugar option
        if (orderCancelled) {
            return;
        }
        Ice ice = selectIce(); // Prompt for ice option
        if (orderCancelled) {
            return;
        }
        Tea tea = new Tea(size, base, milk, extraMilk, foam, extraFoam, regularToppings, sugar, ice); // Create a tea based on user inputs
        System.out.println(tea.toString());
    }

    /**
     * Prompts customer for drink size
     *
     * @return
     */
    private static TeaSize selectTeaSize() {
        System.out.println("\nWhat drink size would you like? " +
                "\n[1] " + TeaSize.SMALL +
                "\n[2] " + TeaSize.MEDIUM +
                "\n[3] " + TeaSize.LARGE +
                "\n[0] Cancel order");
        while (true) {
            int choice = Console.promptForInt("› Select: ", false);
            switch (choice) { // Process selected menu option
                case 1 -> {
                    return TeaSize.SMALL;
                }
                case 2 -> {
                    return TeaSize.MEDIUM;
                }
                case 3 -> {
                    return TeaSize.LARGE;
                }
                case 0 -> {
                    confirmOrderCancellation(); //todo
                    return null;
                }
                default -> System.out.println("Invalid option, please try again.");
            }
        }
    }

    /**
     * Prompts customer for base tea flavor
     *
     * @return
     */
    private static BaseTea selectBaseTea() {
        System.out.println("\nWhat base tea flavor would you like?:" +
                "\n[1] " + BaseTea.OOLONG +
                "\n[2] " + BaseTea.JASMINE_GREEN +
                "\n[3] " + BaseTea.WHITE +
                "\n[4] " + BaseTea.BLACK +
                "\n[0] Cancel order");
        while (true) {
            int choice = Console.promptForInt("› Select: ", false);
            switch (choice) { // Process selected menu option
                case 1 -> {
                    return BaseTea.OOLONG;
                }
                case 2 -> {
                    return BaseTea.JASMINE_GREEN;
                }
                case 3 -> {
                    return BaseTea.WHITE;
                }
                case 4 -> {
                    return BaseTea.BLACK;
                }
                case 0 -> {
                    confirmOrderCancellation(); //todo
                    return null;
                }
                default -> System.out.println("Invalid option, please try again.");
            }
        }
    }

    /**
     * Prompts customer for milk type
     *
     * @return
     */
    private static Milk selectMilk() {
        System.out.println("\nWould you like any milk?:" +
                "\n[1] " + Milk.COCONUT +
                "\n[2] " + Milk.OAT +
                "\n[3] " + Milk.ALMOND +
                "\n[4] " + Milk.PISTACHIO +
                "\n[5] " + Milk.SOY +
                "\n[6] " + Milk.DAIRY +
                "\n[7] " + Milk.NONE +
                "\n[0] Cancel order");
        while (true) {
            int choice = Console.promptForInt("› Select: ", false);
            switch (choice) { // Process selected menu option
                case 1 -> {
                    return Milk.COCONUT;
                }
                case 2 -> {
                    return Milk.OAT;
                }
                case 3 -> {
                    return Milk.ALMOND;
                }
                case 4 -> {
                    return Milk.PISTACHIO;
                }
                case 5 -> {
                    return Milk.SOY;
                }
                case 6 -> {
                    return Milk.DAIRY;
                }
                case 7 -> {
                    return Milk.NONE;
                }
                case 0 -> {
                    confirmOrderCancellation(); //todo
                    return null;
                }
                default -> System.out.println("Invalid option, please try again.");
            }
        }
    }

    /**
     * Prompts customer for premium topping – foam flavor
     *
     * @return
     */
    private static PremiumTopping selectPremiumTopping() {
        System.out.println("\nAdd our handcrafted cloud foam" +
                "\n(Whipped cream cheese, cream, milk, and salt" +
                "\nfor a rich, slightly salty-sweet foam):" +
                "\n[1] " + PremiumTopping.ORIGINAL +
                "\n[2] " + PremiumTopping.PISTACHIO +
                "\n[3] " + PremiumTopping.PECAN +
                "\n[4] " + PremiumTopping.STRAWBERRY +
                "\n[5] " + PremiumTopping.GUAVA +
                "\n[6] " + PremiumTopping.NONE +
                "\n[0] Cancel order");
        while (true) {
            int choice = Console.promptForInt("› Select: ", false);
            switch (choice) { // Process selected menu option
                case 1 -> {
                    return PremiumTopping.ORIGINAL;
                }
                case 2 -> {
                    return PremiumTopping.PISTACHIO;
                }
                case 3 -> {
                    return PremiumTopping.PECAN;
                }
                case 4 -> {
                    return PremiumTopping.STRAWBERRY;
                }
                case 5 -> {
                    return PremiumTopping.GUAVA;
                }
                case 6 -> {
                    return PremiumTopping.NONE;
                }
                case 0 -> {
                    confirmOrderCancellation(); //todo
                    return null;
                }
                default -> System.out.println("Invalid option, please try again.");
            }
        }
    }

    /**
     * Prompts customer for extra topping amount
     *
     * @param text
     * @return
     */
    private static boolean selectExtraTopping(String text) {
        System.out.printf("""
                %n%s
                [1] Yes
                [2] No
                [0] Cancel order
                """, text);
        while (true) {
            int choice = Console.promptForInt("› Select: ", false);
            switch (choice) {
                case 1 -> {
                    return true;
                }
                case 2 -> {
                    return false;
                }
                case 0 -> {
                    confirmOrderCancellation();
                    return false;
                }
            }
        }
    }

    /**
     * Prompts customer for regular toppings – up to 3 choices
     */
    private static List<RegularTopping> addRegularToppings() {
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
     * Prompts customer for sugar amount
     *
     * @return
     */
    private static Sugar selectSugar() {
        System.out.println("\nAdjust sugar amount for your tea:" +
                "\n[1] " + Sugar.REGULAR +
                "\n[2] " + Sugar.LESS +
                "\n[3] " + Sugar.MINIMAL +
                "\n[4] " + Sugar.NONE +
                "\n[5] " + Sugar.EXTRA +
                "\n[6] " + Sugar.SWEETENER +
                "\n[0] Cancel order");
        while (true) {
            int choice = Console.promptForInt("› Select: ", false);
            switch (choice) { // Process selected menu option
                case 1 -> {
                    return Sugar.REGULAR;
                }
                case 2 -> {
                    return Sugar.LESS;
                }
                case 3 -> {
                    return Sugar.MINIMAL;
                }
                case 4 -> {
                    return Sugar.NONE;
                }
                case 5 -> {
                    return Sugar.EXTRA;
                }
                case 6 -> {
                    return Sugar.SWEETENER;
                }
                case 0 -> {
                    confirmOrderCancellation(); //todo
                    return null;
                }
                default -> System.out.println("Invalid option, please try again.");
            }
        }
    }

    /**
     * Prompts customer for ice option
     *
     * @return
     */
    private static Ice selectIce() {
        System.out.println("\nHow much ice would you like?" +
                "\n[1] " + Ice.REGULAR +
                "\n[2] " + Ice.LESS +
                "\n[3] " + Ice.NONE +
                "\n[0] Go back");
        while (true) {
            int choice = Console.promptForInt("› Select: ", false);
            switch (choice) { // Process selected menu option
                case 1 -> {
                    return Ice.REGULAR;
                }
                case 2 -> {
                    return Ice.LESS;
                }
                case 3 -> {
                    return Ice.NONE;
                }
                case 0 -> {
                    confirmOrderCancellation(); //todo
                    return null;
                }
                default -> System.out.println("Invalid option, please try again.");
            }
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
                "\n[0] Go back" +
                "\n───────────────────────────────────────────");
        while (true) {
            int choice = Console.promptForInt("› Select: ", false);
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
                case 0 -> {return;}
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
                        "\n[0] Go back" +
                        "\n───────────────────────────────────────────");
        while (true) {
            int choice = Console.promptForInt("› Select: ", false);
            switch (choice) { // Process selected menu option
                case 1 -> {
                    iceCream = IceCream.JASMINE_VANILLA;
                    return;
                }
                case 2 -> {
                    iceCream = IceCream.SALTED_CREAM_BLACK_TEA;
                    return;
                }
                case 0 -> {return;}
                default -> System.out.println("Invalid option, please try again.");
            }
        }
        // todo add to order
    }

    /**
     * Method to replace all separate enum methods
     */
    private static <T> T selectFromTeaOptions(String prompt, T[] teaOptions) {
        return null;
    }
    private static void checkout() {
    }

    private static void confirmOrderCancellation() {
        //todo
        System.out.println("Order cancelled. ");
        orderCancelled = true;
    }
}

