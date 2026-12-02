package com.pluralsight.toppings.premium;

import com.pluralsight.toppings.Topping;


public abstract class PremiumTopping extends Topping {

    private boolean extra;

    public PremiumTopping(String name, boolean extra) {
        super(name);
        this.extra = extra;
    }


    public boolean isExtra() {
        return extra;
    }

    public void setExtra(boolean extra) {
        this.extra = extra;
    }
}





