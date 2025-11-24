package model;

// Интерфейс для объектов, к которым может применяться скидка

public interface Discountable {
    // Возвращает размер скидки в процентах

    double getDiscount();
}
