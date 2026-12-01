package com.pluralsight.items;

import com.pluralsight.functionality.Priceable;

import java.math.BigDecimal;

public abstract class Product implements Priceable {
    private String name;

    public Product(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    @Override
    public abstract BigDecimal getPrice();

    public String getDescription(){
        return null;
    }


    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                '}';
    }
}
