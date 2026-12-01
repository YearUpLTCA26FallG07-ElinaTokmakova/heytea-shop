package com.pluralsight.userinterface;

import com.pluralsight.models.options.*;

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
            choice = Console.promptForInt(
                    "› Select: ", false);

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
        System.out.println("""
                \nExplore our menu
                [1] Tea drinks
                [2] Bottled drinks
                [3] Ice cream
                [4] Checkout
                [0] Cancel order""");
        while (true) {
            if (orderCancelled) {
                return;
            }
            int choice = Console.promptForInt(
                    "› Select: ", false);

            switch (choice) { // Process selected menu option
                case 1 -> processAddTeaDrink();
                case 2 -> processAddBottledDrink();
                case 3 -> processAddIceCream();
                case 4 -> processCheckout();
                case 0 -> {
                    confirmCancelOrder();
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
    private static void processAddTeaDrink() {
        TeaSize size = processTeaSize();
        if (orderCancelled) {
            return;
        }
        BaseTea base = processBaseTea();
        if (orderCancelled) {
            return;
        }
        Milk milk = processMilk();
        if (orderCancelled) {
            return;
        }
        if (milk != Milk.NONE) { // Prompt for extra milk only if milk was selected
            boolean extraMilk = processExtraTopping("Would you like extra milk?");
        }
        PremiumTopping foam = processPremiumTopping();
        if (foam != PremiumTopping.NONE) { // Prompt for extra foam only if foam was selected
            boolean extraFoam = processExtraTopping("Would you like extra foam?");
        }
        List<RegularTopping> regularToppings = new ArrayList<>();
    }

    /**
     * Prompts customer for drink size
     *
     * @return
     */
    private static TeaSize processTeaSize() {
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
                    confirmCancelOrder(); //todo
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
    private static BaseTea processBaseTea() {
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
                    confirmCancelOrder(); //todo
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
    private static Milk processMilk() {
        System.out.println("\nWhat kind of milk would you like?:" +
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
                    confirmCancelOrder(); //todo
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
    private static PremiumTopping processPremiumTopping() {
        System.out.println("\nAdd our handcrafted cloud foam" +
                "(Whipped cream cheese, cream, milk, and salt for a thick, rich, " +
                "slightly salty-sweet foam):" +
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
                    confirmCancelOrder(); //todo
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
    private static boolean processExtraTopping(String text) {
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
                    confirmCancelOrder();
                    return false;
                }
            }
        }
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

    private static void confirmCancelOrder() {//todo
        System.out.println("Order cancelled. ");
        orderCancelled = true;
    }
}

