package task3;

import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ShoeWerehouse {
    public static final List<String> PRODUCT_LIST = List.of(
            "Nike Air Max", "Adidas Ultraboost", "Puma RS-X", "Reebok Classic", "New Balance 574"
    );

    private final List<Order> orders = new LinkedList<>();
    private final int capacity;
    private final ExecutorService fulfillmentExecutor;

    public ShoeWerehouse(int capacity, int workerThreads) {
        this.capacity = capacity;
        this.fulfillmentExecutor = Executors.newFixedThreadPool(workerThreads);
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
        System.out.println("[Receive] Заказ принят: " + order + " | В очереди: " + orders.size());
        notifyAll();

        // Ставим задачу на обработку принятого заказа в пул склада
        fulfillmentExecutor.submit(this::fulfillOrder);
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
        Order order = orders.remove(0);
        System.out.println("[Fulfill - " + Thread.currentThread().getName() + "] Выполнен: " + order + " | Осталось: " + orders.size());
        notifyAll();
        return order;
    }

    public void shutdown() {
        fulfillmentExecutor.shutdown();
        try {
            if (!fulfillmentExecutor.awaitTermination(30, TimeUnit.SECONDS)) {
                fulfillmentExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            fulfillmentExecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}