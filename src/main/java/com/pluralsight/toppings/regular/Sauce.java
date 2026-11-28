package com.pluralsight.toppings.regular;

import com.pluralsight.toppings.Topping;

import java.math.BigDecimal;

public class Sauce extends Topping {
    public Sauce(String name) {
        super(name);
    }

    @Override
    public BigDecimal getPrice(int size) {
        return BigDecimal.ZERO;
    }


}
