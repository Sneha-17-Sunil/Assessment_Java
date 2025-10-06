import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

    public class multithread {
        private static final int MAX_NUMBER = 20;
        private int counter = 1;
        private final ReentrantLock lock = new ReentrantLock();
        private final Condition oddCondition = lock.newCondition();
        private final Condition evenCondition = lock.newCondition();

        public void printOdd() {
            while (counter <= MAX_NUMBER) {
                lock.lock();
                try {
                    if (counter % 2 == 1) {
                        System.out.println("Thread-1 (Odd): " + counter);
                        counter++;
                        evenCondition.signal(); // Signal even thread
                    } else {
                        oddCondition.await(); // Wait for signal
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    lock.unlock();
                }
            }
        }

        public void printEven() {
            while (counter <= MAX_NUMBER) {
                lock.lock();
                try {
                    if (counter % 2 == 0) {
                        System.out.println("Thread-2 (Even): " + counter);
                        counter++;
                        oddCondition.signal(); // Signal odd thread
                    } else {
                        evenCondition.await(); // Wait for signal
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    lock.unlock();
                }
            }
        }

        public static void main(String[] args) {
            multithread printer = new multithread();

            Thread oddThread = new Thread(printer::printOdd, "Odd-Thread");
            Thread evenThread = new Thread(printer::printEven, "Even-Thread");

            oddThread.start();
            evenThread.start();

            try {
                oddThread.join();
                evenThread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            System.out.println("Printing completed!");
        }

}
