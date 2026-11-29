package com.pluralsight.toppings.premium;

import java.math.BigDecimal;

public class Cheese extends PremiumTopping {
    public Cheese(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public BigDecimal getPrice(int size) {
        BigDecimal price = BigDecimal.ZERO;
        switch(size){
            case 4 -> price =  new BigDecimal("0.75");
            case 8 -> price = new BigDecimal("1.50");
            case 12 -> price =  new BigDecimal("2.25");
            default -> System.out.println("Size not available!");
        }

        if(isExtra()){
            if((size == 4)){
                price = price.add(new BigDecimal("0.30"));
            }else if (size == 8){
                price = price.add(new BigDecimal("0.60"));
            }else if (size == 12){
                price = price.add(new BigDecimal("0.90"));
            }
        }

        return price;
    }
}
