package com.pluralsight.toppings;

import java.math.BigDecimal;

public abstract class Topping {
    private String name;

    public Topping(String name) {
        this.name = name;
    }

    public abstract BigDecimal getPrice(int size);

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Topping{" +
                "name='" + name + '\'' +
                '}';
    }
}
