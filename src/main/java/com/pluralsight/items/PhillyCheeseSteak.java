package com.pluralsight.items;

import com.pluralsight.toppings.premium.Cheese;
import com.pluralsight.toppings.premium.Meat;
import com.pluralsight.toppings.regular.RegularTopping;
import com.pluralsight.toppings.regular.Sauce;

public class PhillyCheeseSteak extends Sandwich{
    public PhillyCheeseSteak(String name, String bread, int size, boolean isToasted) {
        super("Philly Cheese Steak", "White", 8, true);
        addTopping(new Meat("Steak",false));
        addTopping(new Cheese("American Cheese",false));
        addTopping(new RegularTopping("Peppers"));
        addTopping(new Sauce("Mayo"));
    }
}
