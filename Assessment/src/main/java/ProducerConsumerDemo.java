import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ProducerConsumerDemo {
    private static final int CAPACITY = 10;
    private static final int PRODUCER_COUNT = 2;
    private static final int CONSUMER_COUNT = 3;
    private static final int ITEMS_TO_PRODUCE = 20;

    public static void main(String[] args) throws InterruptedException {
        // Create a thread-safe BlockingQueue with fixed capacity
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(CAPACITY);

        // Create thread pool for producers and consumers
        ExecutorService executor = Executors.newFixedThreadPool(PRODUCER_COUNT + CONSUMER_COUNT);

        // Start producers
        for (int i = 0; i < PRODUCER_COUNT; i++) {
            executor.execute(new Producer(queue, ITEMS_TO_PRODUCE / PRODUCER_COUNT));
        }

        // Start consumers
        for (int i = 0; i < CONSUMER_COUNT; i++) {
            executor.execute(new Consumer(queue));
        }

        // Graceful shutdown
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        System.out.println("Producer-Consumer simulation completed!");
    }
}

class Producer implements Runnable {
    private final BlockingQueue<Integer> queue;
    private final int itemsToProduce;
    private int producedCount = 0;

    public Producer(BlockingQueue<Integer> queue, int itemsToProduce) {
        this.queue = queue;
        this.itemsToProduce = itemsToProduce;
    }

    @Override
    public void run() {
        try {
            while (producedCount < itemsToProduce) {
                // Produce an item
                int item = producedCount + 1;
                System.out.println("Producer " + Thread.currentThread().getName() +
                        " producing item: " + item);

                // Put item in queue (blocks if queue is full)
                queue.put(item);
                producedCount++;

                // Simulate production time
                Thread.sleep(100);
            }
            System.out.println("Producer " + Thread.currentThread().getName() +
                    " finished producing " + itemsToProduce + " items");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Producer interrupted");
        }
    }
}

class Consumer implements Runnable {
    private final BlockingQueue<Integer> queue;
    private int consumedCount = 0;

    public Consumer(BlockingQueue<Integer> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        try {
            while (true) {
                // Take item from queue (blocks if queue is empty)
                Integer item = queue.take();
                consumedCount++;

                System.out.println("Consumer " + Thread.currentThread().getName() +
                        " consumed item: " + item +
                        " (Total consumed: " + consumedCount + ")");

                // Simulate consumption time
                Thread.sleep(150);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Consumer interrupted after consuming " + consumedCount + " items");
        }
    }
}