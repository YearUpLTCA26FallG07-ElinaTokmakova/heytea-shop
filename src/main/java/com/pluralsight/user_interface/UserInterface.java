package com.pluralsight.user_interface;

import com.pluralsight.models.Order;
import com.pluralsight.models.Receipt;
import com.pluralsight.models.menu_items.*;
import com.pluralsight.models.tea_options.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class UserInterface {

    public static Order order = new Order(new ArrayList<>());
    public static boolean orderCheckedOut = false;
    public static boolean orderCancelled = false;

    /**
     * Displays home screen
     *
     */
    public static void displayHomeScreen() {
        boolean exit = false;
        while (true) {
            if (exit) {
                return;
            }
            printHeader("Welcome to heytea!");
            printDivider();
            System.out.println("""
                    [1] Start new order
                    [0] Exit""");
            printDivider();
            while (true) {
                int choice = Console.promptForInt("› Select: ");
                switch (choice) { // Process selected menu option
                    case 1 -> {
                        displayOrderScreen();
                        break;
                    }
                    case 0 -> {
                        System.out.println("\n" + Colors.header("Thank you for stopping by! See you soon."));
                        exit = true;
                        break;
                    }
                    default -> {
                        System.out.println(Colors.error("Invalid option, please try again."));
                        continue;
                    }
                }
                break;
            }
        }
    }

    /**
     * Displays order screen
     */
    private static void displayOrderScreen() {
        orderCancelled = false;
        orderCheckedOut = false;
        while (true) {
            if (orderCancelled || orderCheckedOut) {
                return;
            }
            printHeader("Explore our menu");
            printDivider();
            System.out.println("""
                    [1] ⭐ Signature teas
                    [2] Custom teas
                    [3] Bottled drinks
                    [4] Ice cream
                    [5] View cart
                    [6] Check out
                    [0] Cancel order""");
            printDivider();

            while (true) {
                int choice = Console.promptForInt("› Select: ");
                switch (choice) { // Process selected menu option
                    case 1 -> {
                        addSignatureTea();
                    }
                    case 2 -> {
                        addTeaDrink();
                    }
                    case 3 -> {
                        addSide("Bottled Drinks (12oz | 355ml)", order, "Drink", BottledDrink.values());
                    }
                    case 4 -> {
                        addSide("Ice Cream (5oz | 140g)", order, "Ice cream", IceCream.values());
                    }
                    case 5 -> {
                        viewCart();
                    }
                    case 6 -> {
                        checkout();
                    }
                    case 0 -> {
                        confirmOrderCancellation();
                    }
                    default -> {
                        System.out.println(Colors.error("Invalid option, please try again."));
                        continue;
                    }
                }
                break;
            }
        }
    }

    /**
     * Cart screen - shows the cart and lets customer remove items
     */
    private static void viewCart() {
        displayCurrentOrder("Your cart");
        printDivider();

        if (order.getItems().isEmpty()) {
            return;   // Nothing to remove
        }
        System.out.println("""
            [1] Remove an item
            [0] Return to menu""");
        printDivider();

        int choice;
        while (true) {
            choice = Console.promptForInt("› Select: ");
            if (choice == 0 || choice == 1) { // Skips invalid option
                break;
            }
            System.out.println(Colors.error("Invalid option, please try again."));
        }
        if (choice == 0) {
            return;
        }
        if (removeItemFromCart()) { // If item was found and removed
            System.out.println("\n" + Colors.success("Item removed from your cart."));
        }
    }

    /**
     * Prompts customer to customize signature tea – size, sugar, ice,
     * Adds it to order.
     */
    private static void addSignatureTea() {
        clearScreen();
        SignatureTeaOption option = selectFromTeaOptions(
                "What signature drink would you like?", SignatureTeaOption.values());
        if (option == null) {
            return;
        }

        TeaSize size = selectSignatureSize(option);
        if (size == null) {
            return;
        }

        Sugar sugar = selectFromTeaOptions(
                "How much sugar would you like?", Sugar.values());
        if (sugar == null) {
            return;
        }

        Ice ice = selectFromTeaOptions(
                "How much ice would you like?", Ice.values());
        if (ice == null) {
            return;
        }

        SignatureTea signatureTea = new SignatureTea(option, size, sugar, ice);
        order.addItem(signatureTea);
        System.out.println("\n" + Colors.success(option.getDisplayName() + " was added to your cart."));
    }

    /**
     * Prompts customer to fully customize tea.
     * Adds it to order.
     */
    private static void addTeaDrink() {
        clearScreen();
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
                "Would you like any milk?", Milk.values(), size.getPriceMilk()); // Prompt for milk type
        if (milk == null) {
            return;
        } // Cancels this tea and returns to order screen

        Boolean extraMilk = false;
        if (milk != Milk.NONE) { // Prompt for extra milk only if milk was selected
            extraMilk = selectExtraTopping("Would you like extra milk?", size.getPriceExtraMilk());
        }
        if (extraMilk == null) {
            return;
        } // Cancels this tea and returns to order screen

        PremiumTopping premiumTopping = selectFromTeaOptions("""
                Would you like handcrafted cloud foam?
                (Whipped cream cheese, cream, milk, and salt
                for a rich, slightly salty-sweet foam)""", PremiumTopping.values(), size.getPricePremiumTopping()); // Prompt for premium topping
        if (premiumTopping == null) {
            return;
        } // Cancels this tea and returns to order screen

        Boolean extraFoam = false;
        if (premiumTopping != PremiumTopping.NONE) { // Prompt for extra premiumTopping only if premiumTopping was selected
            extraFoam = selectExtraTopping("Would you like extra foam?", size.getPriceExtraPremiumTopping());
        }
        if (extraFoam == null) {
            return;
        } // Cancels this tea and returns to order screen

        List<RegularTopping> regularToppings = selectRegularToppings(); // Prompt for regular regularToppings
        if (regularToppings == null) {
            return;
        }

        Sugar sugar = selectFromTeaOptions(
                "How much sugar would you like?", Sugar.values()); // Prompt for sugar option
        if (sugar == null) {
            return;
        } // Cancels this tea and returns to order screen

        Ice ice = selectFromTeaOptions(
                "How much ice would you like?", Ice.values()); // Prompt for ice option
        if (ice == null) {
            return;
        } // Cancels this tea and returns to order screen

        Tea tea = new Tea(size, base, milk, extraMilk, premiumTopping, extraFoam, regularToppings, sugar, ice); // Create a tea based on user inputs
        order.addItem(tea);
        System.out.println(Colors.success("\nTea was added to your cart."));
    }

    /**
     * Prompts customer for extra topping amount
     *
     * @param text prompt for customer
     * @param extraPrice displays price of extra foam or milk
     * @return Boolean
     */
    private static Boolean selectExtraTopping(String text, BigDecimal extraPrice) {
        clearScreen();
        printHeader(text);
        printDivider();
        System.out.printf("""
                [1] %-36s+$%.2f
                [2] No
                [0] Cancel tea & return to menu
                """, "Yes", extraPrice);
        printDivider();
        while (true) {
            int choice = Console.promptForInt("› Select: ");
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
                default -> System.out.println(Colors.error("Invalid option, please try again."));
            }
        }
    }

    /**
     * Prompts customer for regular toppings – up to 3 choices
     * @return null if cancel ordering tea, or new list
     */
    private static List<RegularTopping> selectRegularToppings() {
        clearScreen();
        int maxToppings = 3;
        printHeader("Would you like any toppings (no charge)?");
        System.out.println(Colors.dim("You can select up to 3 (e.g. 1, 3, 7)"));
        printDivider();
        System.out.println(
                "[1] " + RegularTopping.BROWN_SUGAR_BOBA +
                        "\n[2] " + RegularTopping.CRYSTAL_BOBA +
                        "\n[3] " + RegularTopping.SAGO_PEARLS +
                        "\n[4] " + RegularTopping.MANGO_PUREE +
                        "\n[5] " + RegularTopping.STRAWBERRY_PUREE +
                        "\n[6] " + RegularTopping.GREEN_GRAPE_PUREE +
                        "\n[7] " + RegularTopping.GRAPEFRUIT_PULP +
                        "\n[8] " + RegularTopping.GUAVA_JUICE +
                        "\n[9] " + RegularTopping.COCONUT_MILK_JELLY +
                        "\n[10] No toppings" +
                        "\n[0] Cancel tea & return to menu");
        printDivider();
        while (true) {
            List<RegularTopping> selectedRegularToppings = new ArrayList<>();
            String input = Console.promptForString("› Select: ", false);
            switch (input) {
                case "" -> {
                    System.out.println("Please enter a valid menu option.");
                    continue;
                }
                case "0" -> {
                    return null;
                }
                case "10" -> {
                    return new ArrayList<>();
                }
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
                    RegularTopping regularTopping = getTopping(c);
                    if (regularTopping != null && selectedRegularToppings.contains(regularTopping)) {
                        System.out.println("You picked " + regularTopping + " more than once. " +
                                "\nPlease select different toppings.");
                        invalid = true;
                        break;
                    }
                    if (regularTopping == null ||
                            selectedRegularToppings.contains(regularTopping)) {
                        invalid = true;
                        break; // Exits "for" loop, prompts "while" again
                    }
                    selectedRegularToppings.add(regularTopping);
                } catch (Exception e) {
                    invalid = true;
                    break;
                }
            }
            if (invalid) {
                System.out.println(Colors.error("Invalid option, please try again."));
                continue;
            }
            return selectedRegularToppings;
        }
    }

    /**
     * Connects choice number with regular topping enum
     * @param c customer choice for selectRegularToppings()
     * @return regular topping to use in selectRegularTopping()
     */
    private static RegularTopping getTopping(String c) {
        int choice = Integer.parseInt(c);
        RegularTopping regularTopping = null;
        switch (choice) { // Process selected topping
            case 1 -> regularTopping = RegularTopping.BROWN_SUGAR_BOBA;
            case 2 -> regularTopping = RegularTopping.CRYSTAL_BOBA;
            case 3 -> regularTopping = RegularTopping.SAGO_PEARLS;
            case 4 -> regularTopping = RegularTopping.MANGO_PUREE;
            case 5 -> regularTopping = RegularTopping.STRAWBERRY_PUREE;
            case 6 -> regularTopping = RegularTopping.GREEN_GRAPE_PUREE;
            case 7 -> regularTopping = RegularTopping.GRAPEFRUIT_PULP;
            case 8 -> regularTopping = RegularTopping.GUAVA_JUICE;
            case 9 -> regularTopping = RegularTopping.COCONUT_MILK_JELLY;
            default -> {
            }
        }
        return regularTopping;
    }

    /**
     * Prompts customer to aaa side to order (can be used with bottled drink or ice cream)
     */
    private static void addSide(String header, Order order, String sideName, Side[] options) {
        clearScreen();
        printHeader(header);
        printDivider();
        for (int i = 0; i < options.length; i++) {
            System.out.println("[" + (i + 1) + "] " + options[i].toString()); // Print side options in format "[1] Water"
        }
        System.out.println("[0] Return to menu");
        printDivider();

        while (true) {
            int choice = Console.promptForInt("› Select: ");
            if (choice == 0) {
                return;
            } else if (choice > 0
                    && choice <= options.length) {
                order.addItem(options[choice - 1]); // If customer selects [1], 1st value index is [0]
                System.out.println("\n" + Colors.success(sideName + " was added to your cart."));
                return;
            } else {
                System.out.println(Colors.error("Invalid option, please try again."));
            }
        }
    }

    /**
     * Displays a list of tea options in menu with order number and price if applicable
     * e.g. [1] Small       $4.00
     * e.g. [2] Grapefruit pulp
     */
    private static <T> T selectFromTeaOptions(String header, T[] teaOptions, BigDecimal price) {
        clearScreen();
        printHeader(header);
        printDivider();
        for (int i = 0; i < teaOptions.length; i++) { // Display all options in enum class
            String option;
            if (teaOptions[i] instanceof TeaSize size) {
                option = size.toMenuOption();
            } else if (teaOptions[i] instanceof SignatureTeaOption signatureTea) {
                option = signatureTea.toMenuOption();
            } else {
                option = teaOptions[i].toString();
            }

            if (!(teaOptions[i] instanceof SignatureTeaOption)
                    && price != null
                    && (i < teaOptions.length - 1)) { // Print every option except the last - it doesn't include price
                String priceLabel = String.valueOf(price);
                System.out.printf("""
                        [%d] %-36s+$%s%n""", (i + 1), option, priceLabel); // Print menu option in format "[1] Small    $4.00"
            } else {
                System.out.printf("""
                        [%d] %s%n""", (i + 1), option); // Print signature option or last option without "+$"
            }
        }
        System.out.println("[0] Cancel tea & return to menu");
        printDivider();

        while (true) {
            int choice = Console.promptForInt("› Select: ");
            if (choice == 0) {
                return null;
            } else if (choice > 0
                    && choice <= teaOptions.length) {
                return teaOptions[choice - 1]; // If customer selects [1], 1st value index is [0]
            } else {
                System.out.println(Colors.error("Invalid option, please try again."));
            }
        }
    }

    /**
     * Overload method to use for prompting tea size, and tea options included in base price.
     * TeaSize – Size has not been initialized yet, so you cannot use size.getBasePrice() as argument
     */
    private static <T> T selectFromTeaOptions(String header, T[] teaOptions) {
        return selectFromTeaOptions(header, teaOptions, null);
    }

    /**
     * Prompts customer to pick a size for signature tea
     * @param signatureOption enum
     * @return TeaSize
     */
    private static TeaSize selectSignatureSize(SignatureTeaOption signatureOption) {
        clearScreen();
        printHeader("What drink size would you like?");
        printDivider();
        TeaSize[] sizes = TeaSize.values();
        for (int i = 0; i < sizes.length; i++) {
            System.out.println("[" + (i + 1) + "] " + signatureOption.toSizeMenuOption(sizes[i]));
        }
        System.out.println("[0] Cancel tea & return to menu");
        printDivider();

        while (true) {
            int choice = Console.promptForInt("› Select: ");
            if (choice == 0) {
                return null;
            } else if (choice > 0 && choice <= sizes.length) {
                return sizes[choice - 1];
            } else {
                System.out.println(Colors.error("Invalid option, please try again."));
            }
        }
    }

    /**
     * Displays all added items, their prices, and total price in current order
     */
    private static void displayCurrentOrder(String header) {
        clearScreen();
        printHeader(header);
        printDivider();
        if (order.toString().isEmpty()) {
            System.out.println("You didn't add any items yet.");
        } else {
            System.out.println(order.toString());
        }
        printDivider();
        System.out.println(order.formatTotalOrderPrice());
    }

    /**
     * Confirms with customer if they want to check out or keep ordering
     * If customer checks out - saves receipt and creates new empty order
     */
    private static void checkout() {
        clearScreen();
        // If no items in cart - return to Order screen
        if (order.getItems().isEmpty()) {
            displayCurrentOrder("Your cart");
            printDivider();
            System.out.println("Please add at least one item to check out.");
            return;
        }

        // If there are items in cart
        displayCurrentOrder("Checkout");
        printDivider();
        System.out.println("""
                [1] Confirm & check out
                [2] Continue ordering""");
        printDivider();
        while (true) {
            int choice = Console.promptForInt("› Select: ");
            switch (choice) {
                case 1 -> {
                    Receipt.saveReceipt(order);
                    System.out.println(Colors.success("""
                            
                            Thanks for your order.
                            Your receipt is saved to receipts folder."""));
                    order = new Order(new ArrayList<>());
                    orderCheckedOut = true;
                    return;
                }
                case 2 -> {return;}
                default ->  System.out.println(Colors.error("Invalid option, please try again."));
            }
        }
    }

    /**
     * Shows cart items and removes the one the customer picks
     * @return true if an item was removed, false if the customer return to menu
     */
    private static boolean removeItemFromCart() {
        clearScreen();
        List<Item> items = order.getItems();

        if (items.isEmpty()) {
            return false;
        }
        printHeader("Which item would you like to remove?");
        printDivider();
        for (int i = 0; i < items.size(); i++) {
            System.out.println("[" + (i + 1) + "] " + items.get(i).toStringWithPrice());
        }
        System.out.println("[0] Return to cart");
        printDivider();

        while (true) {
            int choice = Console.promptForInt("› Select: ");
            if (choice == 0) {
                return false;
            } else if (choice > 0 && choice <= items.size()) {
                order.removeItem(choice - 1);
                return true;
            } else {
                System.out.println(Colors.error("Invalid option, please try again."));
            }
        }
    }

    /**
     * Confirm Order Cancellation Screen
     * Confirms with customer whether they want to cancel current order
     * If customer confirms cancellation - creates new empty order
     */
    private static void confirmOrderCancellation() {
        clearScreen();
        printHeader("Are you sure you want to cancel current order?");
        printDivider();
        System.out.println("""
                [1] Confirm & cancel
                [2] Continue ordering""");
        printDivider();
        while (true) {
            int choice = Console.promptForInt("› Select: ");
            switch (choice) {
                case 1 -> {
                    orderCancelled = true;
                    order = new Order(new ArrayList<>());
                    System.out.println("\nYour order was cancelled.");
                    return;
                }
                case 2 -> {
                    return;
                }
                default -> System.out.println("Invalid option, please try again.");
            }
        }
    }

    /**
     * Prints divider
     */
    private static void printDivider() {
        System.out.println(Colors.dim("----------------------------------------------"));
    }

    /**
     * Prints a blue header
     */
    private static void printHeader(String text) {
        System.out.println("\n" + Colors.header(text));
    }

    /**
     * Prints empty lines to imitate switching screens
     */
    private static void clearScreen() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
}

