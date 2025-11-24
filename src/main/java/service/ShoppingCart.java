package service;

import model.Food;
import model.Discountable;

// Корзина с массивом продуктов

public class ShoppingCart {
    private Food[] items;

    public ShoppingCart(Food[] items) {
        // копируем ссылку; при необходимости можно клонировать массив
        this.items = items;
    }

    // общая сумма без скидки
    public double totalWithoutDiscount() {
        double sum = 0.0;
        if (items == null) return sum;
        for (Food f : items) {
            if (f != null) sum += f.totalPrice();
        }
        return sum;
    }

    // общая сумма со скидкой
    public double totalWithDiscount() {
        double sum = 0.0;
        if (items == null) return sum;
        for (Food f : items) {
            if (f == null) continue;
            double base = f.totalPrice();
            double discountPercent = 0.0;
            if (f instanceof Discountable) {
                discountPercent = ((Discountable) f).getDiscount();
            }
            double discounted = base * (1.0 - discountPercent / 100.0);
            sum += discounted;
        }
        return sum;
    }

    // общая сумма всех вегетарианских продуктов без скидки
    public double totalVegetarianWithoutDiscount() {
        double sum = 0.0;
        if (items == null) return sum;
        for (Food f : items) {
            if (f != null && f.isVegetarian()) {
                sum += f.totalPrice();
            }
        }
        return sum;
    }
}
