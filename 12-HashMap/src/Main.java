import java.util.List;

public class Main {
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant();

        restaurant.addOrder(new Order("101", "Олена", List.of("Борщ", "Вареники")));
        restaurant.addOrder(new Order("102", "Андрій", List.of("Піца", "Лимонад")));
        restaurant.addOrder(new Order("103", "Ірина", List.of("Салат Цезар", "Чай", "Чізкейк")));
        restaurant.addOrder(new Order("101", "Максим", List.of("Суп")));

        System.out.println("\nВсі замовлення:");
        restaurant.printAllOrders();

        System.out.println("\nПошук замовлення №102:");
        Order found = restaurant.findOrder("102");
        System.out.println(found != null ? found : "Замовлення не знайдено");

        System.out.println("\nПошук замовлення №200:");
        Order notFound = restaurant.findOrder("200");
        System.out.println(notFound != null ? notFound : "Замовлення не знайдено");

        System.out.println("\nВидалення замовлень:");
        restaurant.removeOrder("103");
        restaurant.removeOrder("200");

        System.out.println("\nВсі замовлення після видалення:");
        restaurant.printAllOrders();
    }
}