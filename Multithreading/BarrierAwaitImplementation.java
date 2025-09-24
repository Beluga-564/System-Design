import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadFactory;

class SemaphoreBarrier {
    private final int parties;
    private int count;
    private Semaphore mutex = new Semaphore(1);
    private Semaphore barrier = new Semaphore(0);

    public SemaphoreBarrier(int parties) {
        this.parties = parties;
        this.count = parties;
    }

    public void await() throws InterruptedException {
        mutex.acquire();
        count--;

        if (count == 0) {
            barrier.release(parties - 1);
            count = parties;
            mutex.release();
        } else {
            mutex.release();
            barrier.acquire();
        }
    }
}

public class BarrierAwaitImplementation {
    public static void main(String[] args) {
        final int numThreads = 5;
        final SemaphoreBarrier barrier = new SemaphoreBarrier(numThreads);

        ExecutorService executor = Executors.newFixedThreadPool(numThreads, new ThreadFactory() {
            private int counter = 1;
            
            @Override
            public Thread newThread(Runnable r) {
                Thread t = new Thread(r, "Worker-" + counter);
                counter++;
                return t;
            }
        });

        for (int i = 0; i < numThreads; i++) {
            executor.submit(() -> {
                try {
                    System.out.println(Thread.currentThread().getName() + " doing phase 1 work");
                    Thread.sleep((long) (Math.random() * 1000));
                    System.out.println(Thread.currentThread().getName() + " arrived at barrier after phase 1");

                    barrier.await();

                    System.out.println(Thread.currentThread().getName() + " doing phase 2 work");
                    Thread.sleep((long) (Math.random() * 1000));
                    System.out.println(Thread.currentThread().getName() + " arrived at barrier after phase 2");

                    barrier.await();

                    System.out.println(Thread.currentThread().getName() + " doing phase 3 work");
                    Thread.sleep((long) (Math.random() * 1000));
                    System.out.println(Thread.currentThread().getName() + " arrived at barrier after phase 3");

                    barrier.await();
                } catch(Exception ex) {
                    Thread.currentThread().interrupt();
                }
            });
        }
    }
}
