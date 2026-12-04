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

        //return priceTotal = items.stream().map(Product::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
        return priceTotal = items.stream().map(product -> product.getPrice()).reduce(BigDecimal.ZERO,(total,temp)->total.add(temp));

    }
    public boolean isEmpty(){
        return items.isEmpty();
    }

    public String getDescription(){
        StringBuilder sb = new StringBuilder();
        int n = 1;
        for (Product item : items) {
            sb.append(n++).append(". ").append(item.getDescription()).append("\n");

        }
        sb.append(String.format("%nTotal: $%.2f%n", getTotal()));
        return sb.toString();

    }

    @Override
    public String toString() {
        return "Order{" +
                "items=" + items +
                '}';
    }
}
