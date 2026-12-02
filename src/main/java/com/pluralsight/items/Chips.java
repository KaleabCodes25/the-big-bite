package com.pluralsight.items;

import java.math.BigDecimal;

public class Chips extends Product{
    private String type;

    public Chips(String name, String type) {
        super(name);
        this.type = type;
    }

    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("1.50");
    }

    @Override
    public String getDescription() {
        return String.format("%s chips  |   price: $%.2f",type,getPrice());
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return "Chips{" +
                "type='" + type + '\'' +
                '}';
    }
}
