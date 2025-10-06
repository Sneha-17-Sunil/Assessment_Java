    public class Singleton {
        // Volatile ensures that multiple threads handle the instance variable correctly
        private static volatile Singleton instance;

        // Private constructor to prevent instantiation from outside
        private Singleton() {
            // Prevent instantiation via reflection
            if (instance != null) {
                throw new IllegalStateException("Singleton instance already exists. Use getInstance() method.");
            }
        }

        // Public method to get the singleton instance
        public static Singleton getInstance() {
            // First check (without synchronization) to improve performance
            if (instance == null) {
                // Synchronized block to prevent multiple threads from creating instances
                synchronized (Singleton.class) {
                    // Second check (inside synchronized block) to ensure only one instance is created
                    if (instance == null) {
                        instance = new Singleton();
                    }
                }
            }
            return instance;
        }

        // Example method to demonstrate functionality
        public void showMessage() {
            System.out.println("Singleton instance created successfully!");
        }

        // Main method to test the Singleton implementation
        public static void main(String[] args) {
            // Test with multiple threads
            Runnable task = () -> {
                Singleton singleton = Singleton.getInstance();
                singleton.showMessage();
                System.out.println("Instance hashcode: " + singleton.hashCode());
            };

            // Create and start multiple threads
            Thread thread1 = new Thread(task);
            Thread thread2 = new Thread(task);
            Thread thread3 = new Thread(task);

            thread1.start();
            thread2.start();
            thread3.start();

            // Wait for all threads to complete
            try {
                thread1.join();
                thread2.join();
                thread3.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

}
