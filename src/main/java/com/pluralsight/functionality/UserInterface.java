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

            System.out.print("\n===== The Big Bite =====");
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

    }
    public void addSandwichScreen(){

    }
    public void addDrinkScreen(){

    }
    public void addChipsScreen(){

    }
    public void CheckOutScreen(){

    }
}
