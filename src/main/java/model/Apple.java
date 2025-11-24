package model;

import model.constants.Colour;
import model.constants.Discount;

// Яблоки — вегетарианский продукт, цвет влияет на скидку

public class Apple extends Food implements Discountable {
    private String colour;

    public Apple(int amount, double price, String colour) {
        super(amount, price);
        this.colour = colour;
        this.isVegetarian = true;
    }

    @Override
    public double getDiscount() {
        if (Colour.RED.equalsIgnoreCase(colour)) {
            return Discount.RED_APPLE; // 60.0
        }
        return Discount.GREEN_APPLE;
    }
}
