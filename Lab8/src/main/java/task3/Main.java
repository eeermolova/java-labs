package task3;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {
        int totalOrders = 15;
        ShoeWerehouse warehouse = new ShoeWerehouse(5, 3); // вместимость 5, 3 рабочих потока

        // Пул в main для отправки заказов
        ExecutorService orderSubmissionPool = Executors.newFixedThreadPool(2);
        Random random = new Random();

        for (int i = 1; i <= totalOrders; i++) {
            final int orderId = i;
            orderSubmissionPool.submit(() -> {
                String shoe = ShoeWerehouse.PRODUCT_LIST.get(random.nextInt(ShoeWerehouse.PRODUCT_LIST.size()));
                int qty = random.nextInt(1, 6);
                warehouse.receiveOrder(new Order(orderId, shoe, qty));
            });
        }

        // Корректно завершаем пул отправки
        orderSubmissionPool.shutdown();
        try {
            if (!orderSubmissionPool.awaitTermination(30, TimeUnit.SECONDS)) {
                orderSubmissionPool.shutdownNow();
            }
        } catch (InterruptedException e) {
            orderSubmissionPool.shutdownNow();
            Thread.currentThread().interrupt();
        }

        // Корректно завершаем пул обработки внутри склада
        warehouse.shutdown();
        System.out.println("Все пулы завершили работу. Обработано заказов: " + totalOrders);
    }
}
