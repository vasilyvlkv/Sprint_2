package model;

//Абстрактный продукт

public abstract class Food {
    // доступны только из классов-потомков
    protected int amount;        // кг
    protected double price;      // цена за единицу
    protected boolean isVegetarian;

    protected Food(int amount, double price) {
        this.amount = amount;
        this.price = price;
    }

    public boolean isVegetarian() {
        return isVegetarian;
    }

    // стоимость без скидки
    public double totalPrice() {
        return amount * price;
    }
}
