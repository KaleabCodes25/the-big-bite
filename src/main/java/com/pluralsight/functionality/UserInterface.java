package com.pluralsight.functionality;

import com.pluralsight.items.*;
import com.pluralsight.items.signature.Blt;
import com.pluralsight.items.signature.PhillyCheeseSteak;
import com.pluralsight.toppings.Topping;
import com.pluralsight.toppings.premium.Cheese;
import com.pluralsight.toppings.premium.Meat;
import com.pluralsight.toppings.regular.RegularTopping;
import com.pluralsight.toppings.regular.Sauce;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserInterface {
    // Colors
    private static final String RESET = "\u001B[0m";  //
    private static final String BOLD = "\u001B[1m";  // ANSI Colors

    private static final String GOLD = "\u001B[38;2;212;175;55m";
    private static final String YELLOW = "\u001B[33m";
    private static final String PURPLE = "\033[35m";

    private static final String GREEN = "\u001B[32m";
    private static final String RED = "\u001B[31m";
    private static final String BRIGHT_BLUE = "\u001B[94m";

    // List options
    private final List<String> breads = List.of("White", "Wheat", "Rye", "Wrap");
    private final List<String> breadSizes = List.of("4", "8", "12");
    private final List<String> meats = List.of("Steak", "Ham", "Salami", "Roast Beef", "Chicken", "Bacon");
    private final List<String> cheeses = List.of("American", "Provolone", "Cheddar", "Swiss");
    private final List<String> regularToppings = List.of("Lettuce", "Peppers", "Onions", "Tomatoes", "Jalapenos", "Cucumbers", "Pickles", "Guacamole", "Mushrooms");
    private final List<String> sauces = List.of("Mayo", "Mustard", "Ketchup", "Italian", "Thousand island", "Vinaigrette", "Ranch");
    private final List<String> drinkSizes = List.of("Small", "Medium", "Large");
    private final List<String> drinkFlavors = List.of("Cola", "Lemonade", "Iced tea", "Water");
    private final List<String> chips = List.of("Classic", "Bbq", "Sour cream", "Salt and vinegar");
    private final List<String> signatureSandwiches = List.of("BLT", "Philly Cheese Steak");


    private final Scanner scanner = new Scanner(System.in);
    private Order order;
    private ReceiptWriter writer;
    private boolean orderDone;

    public UserInterface(Order order, ReceiptWriter writer) {
        this.order = order;
        this.writer = writer;
        this.orderDone = false;

    }

    public void homeScreen() {
        boolean running = true;
        while (running) {

            System.out.print(BRIGHT_BLUE + BOLD +
                    "|        \\|  \\  |  \\|        \\      |       \\ |      \\ /      \\       |       \\ |      \\|        \\|        \\\n" +
                    " \\$$$$$$$$| $$  | $$| $$$$$$$$      | $$$$$$$\\ \\$$$$$$|  $$$$$$\\      | $$$$$$$\\ \\$$$$$$ \\$$$$$$$$| $$$$$$$$\n" +
                    "   | $$   | $$__| $$| $$__          | $$__/ $$  | $$  | $$ __\\$$      | $$__/ $$  | $$     | $$   | $$__    \n" +
                    "   | $$   | $$    $$| $$  \\         | $$    $$  | $$  | $$|    \\      | $$    $$  | $$     | $$   | $$  \\   \n" +
                    "   | $$   | $$$$$$$$| $$$$$         | $$$$$$$\\  | $$  | $$ \\$$$$      | $$$$$$$\\  | $$     | $$   | $$$$$   \n" +
                    "   | $$   | $$  | $$| $$_____       | $$__/ $$ _| $$_ | $$__| $$      | $$__/ $$ _| $$_    | $$   | $$_____ \n" +
                    "   | $$   | $$  | $$| $$     \\      | $$    $$|   $$ \\ \\$$    $$      | $$    $$|   $$ \\   | $$   | $$     \\\n" +
                    "    \\$$    \\$$   \\$$ \\$$$$$$$$       \\$$$$$$$  \\$$$$$$  \\$$$$$$        \\$$$$$$$  \\$$$$$$    \\$$    \\$$$$$$$$\n" +
                    "                                                                                                            \n" +
                    "                                                                                                            \n" +
                    "                                                                                                            " + RESET);
            System.out.print(GOLD + BOLD + "\n1. New Order");
            System.out.print("\n0. Exit");
            System.out.print("\nChoose an option: " +RESET);

            String choice;

            try {
                choice = scanner.nextLine();
            } catch (Exception e) {
                System.err.println("Enter only 1 or 0!!" + e.getMessage());
                continue;
            }

            switch (choice) {
                case "1":
                    order = new Order();
                    orderDone = false;
                    orderScreen();
                    break;
                case "0":
                    System.out.print("\nThank you for visiting The Big Bite!");
                    running = false;
                    break;
                default:
                    System.out.println("Please enter either 1 or 0!");
                    break;
            }
        }
    }

    public void orderScreen() {
        while (!orderDone) {
            System.out.println("===== ORDER SCREEN =====");
            if (order.isEmpty()) {
                System.out.println("Order is empty");
            } else {
                System.out.println(order.getDescription());
            }
            System.out.println(GOLD + BOLD + "1, Add Sandwich");
            System.out.println("2, Add Drink");
            System.out.println("3, Add Chips");
            System.out.println("4, Checkout");
            System.out.println("0, Cancel Order" + RESET);
            int choice = pickNumber(0, 4);
            System.out.println();

            switch (choice) {
                case 1 -> addSandwichScreen();
                case 2 -> addDrinkScreen();
                case 3 -> addChipsScreen();
                case 4 -> checkOutScreen();
                case 0 -> {
                    System.out.println("Order cancelled!");
                    orderDone = true;
                }
                default -> System.out.println("Choice not available. Try again!!");
            }
        }
    }

    public void addSandwichScreen() {
        System.out.println(GREEN + BOLD +"Add Sandwich");
        System.out.println("1. Build your own sandwich!");
        System.out.println("2. Choose a signature sandwich" + RESET);

        int choice = pickNumber(1, 2);
        Sandwich sandwich;
        if (choice == 1) {
            sandwich = buildYourSandwich();
        } else {
            sandwich = chooseSignatureSandwich();
            customizeSandwich(sandwich);
        }
        order.addProduct(sandwich);
    }

    public Sandwich buildYourSandwich() {
        // Bread customization
        System.out.println(GREEN + BOLD +"Available Breads");
        String bread = chooseOne(GREEN + BOLD + "Select the bread:", breads);

        System.out.println(GREEN + BOLD+ "Choose the the Bread size(inch)");
        String breadSize = chooseOne(GREEN + BOLD + "Select the bread size:", breadSizes);
        int size = Integer.parseInt(breadSize);

        // Topping choices
        System.out.println(RED + BOLD + "===== Toppings =====" + RESET);
        List<Topping> toppings = new ArrayList<>();

        askMeatTopping(toppings);
        askCheeseTopping(toppings);
        askRegularTopping(toppings);
        askSauceTopping(toppings);

        // Toasted
        boolean toasted = getYesNo(GOLD + BOLD +"Would you like the sandwich toasted?");

        // Sandwich
        Sandwich builtSandwich = new Sandwich("Sandwich", bread, size, toasted);
        toppings.forEach(builtSandwich::addTopping);

        return builtSandwich;
    }

    public void addDrinkScreen() {
        System.out.println("===== Available Drinks =====");
        String size = chooseOne(GREEN + BOLD +"Choose drink size: ", drinkSizes);
        String flavor = chooseOne("Choose a flavor: ", drinkFlavors)+ RESET;

        order.addProduct(new Drink(size, flavor));
    }

    public void addChipsScreen() {
        System.out.println("===== Add Chips ====");
        String type = chooseOne("Choose a chips flavor:", chips);

        order.addProduct(new Chips(type));
    }

    public void checkOutScreen() {
        if (order.isEmpty()) {
            System.out.println("An empty order can't be checked out! Add a product first!!");
            return;
        }

        System.out.println("==== CheckOut ====");
        System.out.println(order.getDescription());
        System.out.println("1, Confirm");
        System.out.println("0, Cancel");

        int choice = pickNumber(0, 1);

        if (choice == 1) {
            writer.save(order);
            System.out.println("Thank you for the business!");
        } else {
            System.out.println("Order cancelled");
        }
        order = new Order();
        orderDone = true;
    }

    public void displayList(List<String> options) {
        int n = 1;
        for (String option : options) {
            System.out.println(n++ + ". " + option);
        }
    }

    public int pickNumber(int min, int max) {
        while (true) {
            try {
                String text = scanner.nextLine().trim();
                int num = Integer.parseInt(text);
                if (num >= min && num <= max) {
                    return num;
                }
            } catch (NumberFormatException e) {
                System.err.println("Pick available numbers only!!" + e.getMessage());

            }
            System.out.println("Try again please! ");
        }
    }

    public boolean getYesNo(String question) {
        while (true) {
            System.out.println(question + ": Y/N");
            String answer = scanner.nextLine().trim().toLowerCase();
            if (answer.equals("y")) {
                return true;
            } else if (answer.equals("n")) {
                return false;
            }
            System.out.println("Try again please. Y/N only");

        }
    }

    public String chooseOne(String question, List<String> options) {
        System.out.println(question);
        displayList(options);
        int choice = pickNumber(1, options.size());
        return options.get(choice - 1);

    }

    private Sandwich chooseSignatureSandwich() {
        System.out.println("Select your chosen sandwich");
        displayList(signatureSandwiches);
        int choice = pickNumber(1, signatureSandwiches.size());

        if (choice == 1) {
            return new Blt();
        } else {
            return new PhillyCheeseSteak();
        }
    }

    private void customizeSandwich(Sandwich sandwich) {
        boolean running = false;
        while (!running) {
            System.out.println("==== Customize sandwich ====");
            showToppings(sandwich);
            System.out.println("1. Remove a topping");
            System.out.println("2. Add a topping");
            System.out.println("0. Finished");

            int choice = pickNumber(0, 2);

            switch (choice) {
                case 1 -> removeToppings(sandwich);
                case 2 -> addToppings(sandwich);
                default -> running = true;
            }
        }
    }
    private void showToppings(Sandwich sandwich) {
        System.out.println("\nThe toppings on this sandwich");
        sandwich.getToppings().forEach(topping -> System.out.println(" - " + topping.getName()));

    }

    private void removeToppings(Sandwich sandwich) {
        List<Topping> current = sandwich.getToppings();
        if (current.isEmpty()) {
            System.out.println("No toppings to remove");
        }
        System.out.println("Which topping do you want to remove: (0 = none)");
        int n = 1;
        for (Topping topping : current) {
            System.out.println(n++ + ". " + topping.getName());
        }
        int choice = pickNumber(0,current.size());

        if (choice != 0) {
            current.remove(choice-1);
        }
    }

    private void addToppings(Sandwich sandwich) {
        System.out.println("Choose a topping:  (0 to stop)");
        System.out.println("1. Meat");
        System.out.println("2. Cheese");
        System.out.println("3. Regular toppings");
        System.out.println("4. Sauces");

        int choice = pickNumber(0, 4);

        List<Topping> newer = new ArrayList<>();
        switch (choice) {
            case 1 -> askMeatTopping(newer);
            case 2 -> askCheeseTopping(newer);
            case 3 -> askRegularTopping(newer);
            case 4 -> askSauceTopping(newer);
            default -> System.out.println("No toppings added");
        }
        newer.forEach(sandwich::addTopping);
    }

    private void askMeatTopping(List<Topping> toppings) {
        // Meat
        while (true) {
            System.out.println(RED + BOLD + "Meat choices: (pick 0 to stop)");
            displayList(meats);
            int meatChoice = pickNumber(0, meats.size());
            if (meatChoice == 0) {
                break;
            }
            boolean extra = getYesNo("Extra?"+RESET);
            toppings.add(new Meat(meats.get(meatChoice - 1), extra));

        }
    }

    private void askCheeseTopping(List<Topping> toppings) {
        // Cheese
        while (true) {
            System.out.println(YELLOW + BOLD + "Cheese choices: (pick 0 to stop)");
            displayList(cheeses);
            int cheeseChoice = pickNumber(0, cheeses.size());
            if (cheeseChoice == 0) {
                break;
            }
            boolean extra = getYesNo("Extra?");
            toppings.add(new Cheese(cheeses.get(cheeseChoice - 1), extra));

        }
    }

    private void askRegularTopping(List<Topping> toppings) {
        // Regular toppings
        while (true) {
            System.out.println(PURPLE + BOLD + "Regular topping choices: (Pick 0 to stop)");
            displayList(regularToppings);
            int regular = pickNumber(0, regularToppings.size());
            if (regular == 0) {
                break;
            }
            toppings.add(new RegularTopping(regularToppings.get(regular - 1)));

        }
    }

    private void askSauceTopping(List<Topping> toppings) {
        // Sauces
        while (true) {
            System.out.println(BRIGHT_BLUE +BOLD+ "Sauces to choose: (Pick 0 to stop)" );
            displayList(sauces);
            int sauce = pickNumber(0, sauces.size());
            if (sauce == 0) {
                break;
            }
            toppings.add(new Sauce(sauces.get(sauce - 1)));
        }
    }

}

