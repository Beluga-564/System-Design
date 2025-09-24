import java.util.concurrent.atomic.AtomicInteger;

public class AtomicIntegerExample {
    private AtomicInteger atomicCounter = new AtomicInteger(0);

    void incrementCounter() {
        System.out.println("Thread " + Thread.currentThread().getName() + " incrementing counter.");
        int val = atomicCounter.incrementAndGet();
        System.out.println("Thread " + Thread.currentThread().getName() + " incremented counter to: " + val);
    }

    int getCounter() {
        return atomicCounter.get();
    }

    public static void main(String[] args) {
        AtomicIntegerExample example = new AtomicIntegerExample();
        Thread[] threads = new Thread[10];
        for (int i = 0; i < 10; i++) {
            threads[i] = new Thread(
                new Runnable() {
                    public void run() {
                        for (int j = 0; j < 1; j++) {
                            example.incrementCounter();
                        }
                    }
                }, "Thread-" + i
            );
            threads[i].start();
        }

        // Wait for all threads to finish
        for (int i = 0; i < 10; i++) {  
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
