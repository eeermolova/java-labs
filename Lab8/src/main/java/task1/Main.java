package task1;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Thread evenThread = new EvenThread();
        evenThread.setName("EvenThread");

        Thread oddThread = new Thread(new OddRunnable(), "OddThread");

        evenThread.start();
        oddThread.start();

        evenThread.join();
        oddThread.join();
        System.out.println("Оба потока завершили работу.");
    }
}