package com.pluralsight;

import com.pluralsight.functionality.Order;
import com.pluralsight.functionality.ReceiptWriter;
import com.pluralsight.functionality.UserInterface;

public class Main {
    public static void main(String[] args) {
       Order order = new Order();
       ReceiptWriter writer = new ReceiptWriter();
       UserInterface userInterface = new UserInterface(order,writer);
       userInterface.homeScreen();


    }
}
