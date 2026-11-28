package com.pluralsight.functionality;

import com.pluralsight.items.Product;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Product> items;

    public Order() {
        items = new ArrayList<>();
    }

    public void addProduct(Product p){
        items.add(p);

    }
    public BigDecimal getTotal(){

        BigDecimal priceTotal = BigDecimal.ZERO;

        return priceTotal = items.stream().map(Product::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);

    }
    public boolean isEmpty(){
        return items.isEmpty();
    }

}
