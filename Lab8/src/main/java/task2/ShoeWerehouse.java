package task2;

import java.util.LinkedList;
import java.util.List;

public class ShoeWerehouse {
    public static final List<String> PRODUCT_LIST = List.of(
            "Nike Air Max", "Adidas Ultraboost", "Puma RS-X", "Reebok Classic", "New Balance 574"
    );

    private final List<Order> orders = new LinkedList<>();
    private final int capacity;

    public ShoeWerehouse(int capacity) {
        this.capacity = capacity;
    }

    public synchronized void receiveOrder(Order order) {
        while (orders.size() >= capacity) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        orders.add(order);
        System.out.println("[Producer] Поступил заказ: " + order + " | В очереди: " + orders.size());
        notifyAll();
    }

    public synchronized Order fulfillOrder() {
        while (orders.isEmpty()) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return null;
            }
        }
        Order order = orders.remove(0); // FIFO: забираем первый элемент
        System.out.println("[" + Thread.currentThread().getName() + "] Выполнен заказ: " + order + " | Осталось: " + orders.size());
        notifyAll();
        return order;
    }
}
