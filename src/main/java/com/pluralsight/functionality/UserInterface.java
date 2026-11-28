package com.pluralsight.functionality;

import java.util.Scanner;

public class UserInterface {
    private final Scanner scanner = new Scanner(System.in);
    private Order order;
    private ReceiptWriter writer;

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
        boolean running = true;
        while(running){
            System.out.print("\n===== ORDER SCREEN ===== ");
            System.out.print("\n1, Add Sandwich");
            System.out.print("\n2, Add Drink");
            System.out.print("\n3, Add Chips");
            System.out.print("\n4, Checkout");
            System.out.print("\n0, Cancel Order\n");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();
            scanner.nextLine();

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
                    running = false;
                    break;
                case "0":
                    System.out.println("Order cancelled!");
                    running = false;
                    break;
                default:
                    System.out.println("Choice not available. Try again!!");
                    break;
            }

        }

    }
    public void addSandwichScreen(){

    }
    public void addDrinkScreen(){

    }
    public void addChipsScreen(){

    }
    public void checkOutScreen(){

    }
}
