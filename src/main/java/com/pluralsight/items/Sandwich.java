package com.pluralsight.items;

import com.pluralsight.toppings.Topping;
import com.pluralsight.toppings.premium.PremiumTopping;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Sandwich extends Product{
    private String bread;
    private int size;
    private List<Topping> toppings;
    boolean isToasted;

    public Sandwich(String name, String bread, int size, boolean isToasted) {
        super(name);
        this.bread = bread;
        this.size = size;
        this.isToasted = isToasted;
        this.toppings = new ArrayList<>();
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal total = BigDecimal.ZERO;
        switch (size) {
            case 4 -> total = new BigDecimal("5.50");
            case 8 -> total = new BigDecimal("7.00");
            case 12 -> total = new BigDecimal("8.50");
            default -> System.out.println("Price not available");
        }
        for (Topping topping : toppings) {
            total = total.add(topping.getPrice(size));
        }
        return total;
    }

    @Override
    public String getDescription() {
        StringBuilder sb = new StringBuilder();
        sb.append("Sandwich").append(" | ").append(size).append(" inch").append(" | ").append(bread);
        if(isToasted){
            sb.append(" toasted");
        }
        sb.append(String.format(" - $%.2f%n",getPrice()));
        for (Topping topping : toppings) {
            sb.append("\n").append(topping.getName());
            if(topping instanceof PremiumTopping premium){
                if(premium.isExtra()){
                    sb.append(" - Extra");
                }
                sb.append(String.format(" $%.2f", topping.getPrice(size)));
            }
        }
        return sb.toString();
    }

    public void addTopping(Topping t){
        toppings.add(t);
    }

    public String getBread() {
        return bread;
    }

    public int getSize() {
        return size;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public boolean isToasted() {
        return isToasted;
    }

    public void setBread(String bread) {
        this.bread = bread;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public void setToasted(boolean toasted) {
        isToasted = toasted;
    }

    @Override
    public String toString() {
        return "Sandwich{" +
                "bread='" + bread + '\'' +
                ", size=" + size +
                ", toppings=" + toppings +
                ", isToasted=" + isToasted +
                '}';
    }
}
