import java.util.*;
import java.util.concurrent.*;

public class MapDifferenceDemo {
    public static void main(String[] args) throws InterruptedException {
        Map<Integer, String> hashMap = new HashMap<>();
        Map<Integer, String> concurrentHashMap = new ConcurrentHashMap<>();

        System.out.println("Using HashMap:");
        runTest(hashMap);

        System.out.println("\nUsing ConcurrentHashMap:");
        runTest(concurrentHashMap);
    }

    private static void runTest(Map<Integer, String> map) throws InterruptedException {
        Runnable writer = () -> {
            for (int i = 1; i <= 5; i++) {
                map.put(i, "Value " + i);
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        Runnable reader = () -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println(Thread.currentThread().getName() + " reads: " + map);
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        Thread t1 = new Thread(writer, "Writer-Thread");
        Thread t2 = new Thread(reader, "Reader-Thread");

        t1.start();
        t2.start();

        t1.join();
        t2.join();
    }
}
