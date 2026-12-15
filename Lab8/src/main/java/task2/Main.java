package task2;

import java.util.Random;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        int totalOrders = 15;       // n кратно 5
        int ordersPerConsumer = 5;
        int consumerCount = totalOrders / ordersPerConsumer; // 3 потребителя

        ShoeWerehouse warehouse = new ShoeWerehouse(5); // вместимость очереди = 5

        // Поток-производитель
        Thread producer = new Thread(() -> {
            Random random = new Random();
            for (int i = 1; i <= totalOrders; i++) {
                String shoe = ShoeWerehouse.PRODUCT_LIST.get(random.nextInt(ShoeWerehouse.PRODUCT_LIST.size()));
                int qty = random.nextInt(1, 6);
                warehouse.receiveOrder(new Order(i, shoe, qty));
            }
        }, "Producer");

        // Потоки-потребители
        Thread[] consumers = new Thread[consumerCount];
        for (int i = 0; i < consumerCount; i++) {
            consumers[i] = new Thread(() -> {
                for (int j = 0; j < ordersPerConsumer; j++) {
                    warehouse.fulfillOrder();
                    try {
                        Thread.sleep(150); // имитация обработки заказа
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }, "Consumer-" + (i + 1));
        }

        producer.start();
        for (Thread consumer : consumers) {
            consumer.start();
        }

        producer.join();
        for (Thread consumer : consumers) {
            consumer.join();
        }

        System.out.println("Все " + totalOrders + " заказов успешно обработаны!");
    }
}

