package com.pluralsight.items;

import com.pluralsight.toppings.premium.Cheese;
import com.pluralsight.toppings.premium.Meat;
import com.pluralsight.toppings.regular.RegularTopping;
import com.pluralsight.toppings.regular.Sauce;

public class Blt extends Sandwich{
    public Blt(String name, String bread, int size, boolean isToasted) {
        super("BLT", "White", 8, true);
        addTopping(new Meat("Bacon",false));
        addTopping(new Cheese("Cheddar",false));
        addTopping(new RegularTopping("Lettuce"));
        addTopping(new RegularTopping("Tomatoes"));
        addTopping(new Sauce("Ranch"));
    }
}
