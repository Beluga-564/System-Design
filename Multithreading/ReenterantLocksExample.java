import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantLock;

public class ReenterantLocksExample {
    private ReentrantLock lock = new ReentrantLock();
    int counter = 0;
    public void increment() {
        lock.lock();
        try {
            System.out.println("Thread " + Thread.currentThread().getId() + " is incrementing the counter");
            counter++;
            System.out.println("Thread " + Thread.currentThread().getId() + " is incremented the counter to " + counter);
        } catch(Exception ex) {
            System.out.println("Exception Occured: " + ex.getMessage());
        } finally {
            lock.unlock();
        }   
    }

    public static void main(String[] args) {
        ReenterantLocksExample obj = new ReenterantLocksExample();
        ExecutorService executorService = Executors.newFixedThreadPool(5);
        for (int i = 0; i < 5; i++) {
            executorService.submit(() -> {
                obj.increment();
            });
        }

        executorService.shutdown();
        System.out.println("Final counter value: " + obj.counter);
    }
}
