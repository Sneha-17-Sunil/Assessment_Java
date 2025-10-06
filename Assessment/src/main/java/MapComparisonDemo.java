import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class MapComparisonDemo {
    private static final int THREAD_COUNT = 10;
    private static final int OPERATIONS_PER_THREAD = 1000;
    private static final int MAX_KEY = 100;

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== HashMap vs ConcurrentHashMap Comparison ===\n");

        // Test HashMap (not thread-safe)
        testMap("HashMap", new HashMap<>());

        // Test ConcurrentHashMap (thread-safe)
        testMap("ConcurrentHashMap", new ConcurrentHashMap<>());
    }

    private static void testMap(String mapType, Map<Integer, String> map) throws InterruptedException {
        System.out.println("Testing " + mapType + "...");

        // Reset counters
        AtomicInteger successCount = new AtomicInteger(0);
        AtomicInteger failureCount = new AtomicInteger(0);
        AtomicInteger exceptionCount = new AtomicInteger(0);

        // Create and start threads
        ExecutorService executor = Executors.newFixedThreadPool(THREAD_COUNT);
        CountDownLatch latch = new CountDownLatch(THREAD_COUNT);

        for (int i = 0; i < THREAD_COUNT; i++) {
            executor.submit(() -> {
                try {
                    Random random = new Random();
                    for (int j = 0; j < OPERATIONS_PER_THREAD; j++) {
                        int key = random.nextInt(MAX_KEY);
                        String value = "Value-" + random.nextInt(1000);

                        try {
                            // Perform map operations
                            map.put(key, value);
                            String retrieved = map.get(key);

                            if (retrieved != null && retrieved.equals(value)) {
                                successCount.incrementAndGet();
                            } else {
                                failureCount.incrementAndGet();
                            }
                        } catch (Exception e) {
                            exceptionCount.incrementAndGet();
                            System.err.println(mapType + " Exception: " + e.getClass().getSimpleName());
                        }
                    }
                } finally {
                    latch.countDown();
                }
            });
        }

        // Wait for all threads to complete
        latch.await();
        executor.shutdown();

        // Print results
        System.out.println("\nResults for " + mapType + ":");
        System.out.println("Successful operations: " + successCount.get());
        System.out.println("Failed operations: " + failureCount.get());
        System.out.println("Exceptions occurred: " + exceptionCount.get());
        System.out.println("Final map size: " + map.size());
        System.out.println("Expected size: ~" + MAX_KEY);

        // Check consistency
        if (map.size() > MAX_KEY * 1.5 || map.size() < MAX_KEY * 0.5) {
            System.out.println("WARNING: Map size is inconsistent!");
        }

        System.out.println("----------------------------------------\n");
    }
}