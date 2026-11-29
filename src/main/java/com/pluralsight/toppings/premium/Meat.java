package com.pluralsight.toppings.premium;

import java.math.BigDecimal;

public class Meat extends PremiumTopping {
    public Meat(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public BigDecimal getPrice(int size) {
        BigDecimal price = BigDecimal.ZERO;
        switch(size){
            case 4 -> price =  new BigDecimal("1.00");
            case 8 -> price = new BigDecimal("2.00");
            case 12 -> price =  new BigDecimal("3.00");
            default -> System.out.println("Size not available!");
        }

        if(isExtra()){
            if((size == 4)){
                price = price.add(new BigDecimal("0.50"));
            }else if (size == 8){
                price = price.add(new BigDecimal("1.00"));
            }else if (size == 12){
                price = price.add(new BigDecimal("1.50"));
            }
        }

        return price;
    }
}