package com.pluralsight.items;

import java.math.BigDecimal;

public class Drink extends Product{
    private String size;
    private String flavor;

    public Drink(String name, String size, String flavor) {
        super(name);
        this.size = size;
        this.flavor = flavor;
    }

    @Override
    public BigDecimal getPrice() {
        return switch (size.toLowerCase()) {
            case "small" -> new BigDecimal("2.00");
            case "medium" -> new BigDecimal("2.50");
            case "large" -> new BigDecimal("3.00");
            default -> BigDecimal.ZERO;
        };
    }

    @Override
    public String getDescription() {
        return String.format("%s | %s | price: $%.2f", size,flavor,getPrice());
    }

    public String getSize() {
        return size;
    }

    public String getFlavor() {
        return flavor;
    }

    @Override
    public String toString() {
        return "Drink{" +
                "size='" + size + '\'' +
                ", flavor='" + flavor + '\'' +
                '}';
    }
}
