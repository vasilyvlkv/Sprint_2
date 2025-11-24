package model;

// Мясо — не вегетарианский продукт.

public class Meat extends Food implements Discountable {
    public Meat(int amount, double price) {
        super(amount, price);
        this.isVegetarian = false;
    }

    @Override
    public double getDiscount() {
        return 0.0;
    }
}
