import java.util.HashMap;

public class Restaurant {
    private HashMap<String, Order> orders = new HashMap<>();

    public void addOrder(Order order) {
        if (orders.containsKey(order.getOrderNumber())) {
            System.out.println("Замовлення №" + order.getOrderNumber() + " вже існує");
        } else {
            orders.put(order.getOrderNumber(), order);
            System.out.println("Додано замовлення №" + order.getOrderNumber() + " (" + order.getCustomerName() + ")");
        }
    }

    public void removeOrder(String orderNumber) {
        Order removed = orders.remove(orderNumber);
        if (removed != null) {
            System.out.println("Видалено замовлення №" + orderNumber + " (" + removed.getCustomerName() + ")");
        } else {
            System.out.println("Замовлення №" + orderNumber + " не знайдено");
        }
    }

    public Order findOrder(String orderNumber) {
        return orders.get(orderNumber);
    }

    public void printAllOrders() {
        if (orders.isEmpty()) {
            System.out.println("Замовлень немає");
            return;
        }
        for (Order order : orders.values()) {
            System.out.println(order);
        }
    }
}