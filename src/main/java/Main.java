import model.Meat;
import model.Apple;
import model.constants.Colour;
import service.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        // Инициализация данных
        Meat meat = new Meat(5, 100.0); // 5 кг по 100
        Apple redApples = new Apple(10, 50.0, Colour.RED); // 10 кг по 50
        Apple greenApples = new Apple(8, 60.0, Colour.GREEN); // 8 кг по 60

        // Массив продуктов и корзина
        model.Food[] products = new model.Food[] { meat, redApples, greenApples };
        ShoppingCart cart = new ShoppingCart(products);

        // Вычисления
        double totalWithout = cart.totalWithoutDiscount();
        double totalWith = cart.totalWithDiscount();
        double vegWithout = cart.totalVegetarianWithoutDiscount();

        // Вывод
        System.out.println(" Общая сумма товаров без скидки: " + totalWithout);
        System.out.println(" Общая сумма товаров со скидкой: " + totalWith);
        System.out.println(" Сумма всех вегетарианских продуктов без скидки: " + vegWithout);
    }
}
