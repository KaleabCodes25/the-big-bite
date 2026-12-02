package com.pluralsight.functionality;

import com.pluralsight.items.Chips;
import com.pluralsight.items.Drink;
import com.pluralsight.items.Sandwich;
import com.pluralsight.toppings.Topping;
import com.pluralsight.toppings.premium.Cheese;
import com.pluralsight.toppings.premium.Meat;
import com.pluralsight.toppings.regular.RegularTopping;
import com.pluralsight.toppings.regular.Sauce;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserInterface {
    private final List<String> breads = List.of("White","Wheat","Rye","Wrap");
    private final List<String> breadSizes = List.of("4","8","12");
    private final List<String> meats = List.of("Steak","Ham","Salami","Roast Beef","Chicken","Bacon");
    private final List<String> cheeses = List.of("American", "Provolone","Cheddar","Swiss");
    private final List<String> regularToppings = List.of("Lettuce","Peppers,","Onions","Tomatoes","Jalapenos","Cucumbers","Pickles","Guacamole","Mushrooms");
    private final List<String> sauces = List.of("Mayo", "Mustard", "Ketchup", "Italian", "Thousand island", "Vinaigrette", "Ranch");
    private final List<String> drinkSizes = List.of("Small", "Medium", "Large");
    private final List<String> drinkFlavors = List.of("Cola", "Lemonade", "Iced tea", "Water");
    private final List<String> chips = List.of("Classic", "Bbq", "Sour cream", "Salt and vinegar");


    private final Scanner scanner = new Scanner(System.in);
    private Order order;
    private ReceiptWriter writer;
    private boolean running;

    public UserInterface() {
    }

    public UserInterface(Order order, ReceiptWriter writer) {
        this.order = order;
        this.writer = writer;

    }
    public void homeScreen(){
        boolean running = true;
        while (running){

            System.out.print("\n===== THE BIG BITE =====");
            System.out.print("\n1, New Order");
            System.out.print("\n0, Exit");
            System.out.print("\nChoose an option: ");

            String choice;

            try {
                choice = scanner.nextLine();
            } catch (Exception e) {
                System.err.println("Enter only 1 or 2!!" + e.getMessage());
                continue;
            }

            switch (choice){

                case "1":
                    order = new Order();
                    orderScreen();
                    break;
                case "0":
                    System.out.print("\nThank you for visiting The Big Bite!");
                    running = false;
                    break;
                default:
                    System.out.println("Please enter either 1 or 2!");
                    break;
            }

        }

    }
    public void orderScreen(){
        boolean running = false;
        while(!running){
            System.out.print("\n===== ORDER SCREEN ===== ");
            System.out.print("\n1, Add Sandwich");
            System.out.print("\n2, Add Drink");
            System.out.print("\n3, Add Chips");
            System.out.print("\n4, Checkout");
            System.out.print("\n0, Cancel Order\n");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();
            System.out.println();

            switch (choice){
                case "1":
                    addSandwichScreen();
                    break;
                case "2":
                    addDrinkScreen();
                    break;
                case "3":
                    addChipsScreen();
                    break;
                case "4":
                    checkOutScreen();
                    running = true;
                    break;
                case "0":
                    System.out.print("Order cancelled!\n");
                    running = false;
                    break;
                default:
                    System.out.print("Choice not available. Try again!!\n");
                    break;
            }
        }
    }
    public void addSandwichScreen(){

        // Bread customization
        System.out.print("Available Breads");
        System.out.println();

        String bread = chooseOne("Select the bread:", breads);
        System.out.println(bread);

        System.out.print("Choose the the Bread size(inch)");
        System.out.println();

        String breadSize = chooseOne("Select the bread size:", breadSizes);
        int size = Integer.parseInt(breadSize);
        System.out.println(size);

        // Toppings
        System.out.println("===== Toppings =====");
        List<Topping> toppings = new ArrayList<>();

        // Meat
        while(true){
            System.out.println("Meat choices: (pick 0 to stop)");
            displayList(meats);
            int meatChoice = pickNumber(0,meats.size());
            if(meatChoice == 0){
                break;
            }
            boolean extra = getYesNo("Extra?");
            toppings.add(new Meat(meats.get(meatChoice-1), extra));

        }
        // Cheese
        while(true){
            System.out.println("Cheese choices: (pick 0 to stop");
            displayList(cheeses);
            int cheeseChoice = pickNumber(0,meats.size());
            if(cheeseChoice == 0){
                break;
            }
            boolean extra = getYesNo("Extra?");
            toppings.add(new Cheese(cheeses.get(cheeseChoice-1),extra));

        }
        // Regular toppings
        while(true){
            System.out.println("Regular topping choices: (Pick 0 to stop");
            displayList(regularToppings);
            int regular = pickNumber(0,regularToppings.size());
            if(regular == 0){
                break;
            }
            toppings.add(new RegularTopping(regularToppings.get(regular-1)));

        }
        // Sauces
        while(true){
            System.out.println("Sauces to choose: (Pick 0 to stop");
            displayList(sauces);
            int sauce = pickNumber(0,sauces.size());
            if(sauce == 0){
                break;
            }
            toppings.add(new Sauce(sauces.get(sauce-1)));
        }
        // Toasted
        boolean toasted = getYesNo("Would you like the sandwich toasted?");

        // Sandwich
        Sandwich sandwich = new Sandwich("Sandwich",bread,size,toasted);
        toppings.forEach(sandwich::addTopping);

        order.addProduct(sandwich);
    }
    public void addDrinkScreen(){
        System.out.println("===== Available Drinks =====");
        String size =  chooseOne("Choose drink size: " ,drinkSizes);
        String flavor = chooseOne("Choose a flavor: ", drinkFlavors);

        order.addProduct(new Drink(size,flavor));
    }
    public void addChipsScreen(){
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

        int choice = pickNumber(0,1);

        if(choice == 1){
            writer.save(order);
            System.out.println("Thank you for the business!");
        }else {
            System.out.println("Order cancelled");
        }
        order = new Order();
        running = true;

    }

    public void displayList(List<String> options){
        int n = 1;
        for (String option : options) {
            System.out.println(n++ + ". " + option);
        }
    }

    public int pickNumber(int min, int max){
        while(true){
            try {
                String text = scanner.nextLine().trim();
                int num = Integer.parseInt(text);
                if(num>= min && num <= max){
                   return num;
                }
            } catch (Exception e) {
                System.err.println("Pick available numbers only!!" + e.getMessage());;
            }
            System.out.println("Try again please! ");
        }
    }
    public boolean getYesNo(String question){
        while(true){
            System.out.println(question  + ": Y/N");
            String answer = scanner.nextLine().trim().toLowerCase();
            if(answer.equals("y")){
                return true;
            } else if (answer.equals("n")) {
                return false;
            }
            System.out.println("Try again please. Y/N only");

        }
    }
    public String chooseOne(String question, List<String> options){
        System.out.println(question);
        displayList(options);
        int choice = pickNumber(1, options.size());
        return options.get(choice-1);


    }
}
