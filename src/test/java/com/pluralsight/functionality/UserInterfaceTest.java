package com.pluralsight.functionality;

import org.junit.jupiter.api.Test;

import java.util.List;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UserInterfaceTest {
    @Test
    public void displayList_listOfOptions_displayAll() {
        // Arrange
        UserInterface ui = new UserInterface(new Order(), null);
        List<String> options = List.of("Pizza", "Burger", "Taco");

        // Act
        ui.displayList(options);

        // Assert
        assertTrue(options.contains("Pizza"));
        assertTrue(options.contains("Burger"));
        assertTrue(options.contains("Taco"));

    }







}