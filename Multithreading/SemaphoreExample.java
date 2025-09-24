import java.util.concurrent.Semaphore;

public class SemaphoreExample {
    private Semaphore resourceSemaphore = new Semaphore(2);

    private void accessResource() {
        try {
            System.out.println(Thread.currentThread().getName() + " is trying to access resource");
            resourceSemaphore.acquire();
            System.out.println(Thread.currentThread().getName() + " acquired the resource");
            Thread.sleep(2000); // simulate resource utilization
        } catch(Exception ex) {
            System.out.println("Exception occured: " + ex.getMessage());
            Thread.currentThread().interrupt();
        } finally {
            resourceSemaphore.release();
            System.out.println(Thread.currentThread().getName() + " released the resource");
        }
        System.out.println(Thread.currentThread().getName() + " exiting");
    }

    public static void main(String[] args) {
        SemaphoreExample obj = new SemaphoreExample();
        Thread[] threads = new Thread[5];
        for (int i = 0; i < 5; i++) {
            final int idx = i;
            threads[i] = new Thread(
                () -> {
                    obj.accessResource();
                }, "Thread " + idx
            );

            threads[i].start();
        }

        try {
            Thread.sleep(1500);
            for (int i = 0; i < 5; i++) {
                threads[i].join();
            }
        } catch(Exception ex) {
            System.out.println("Exception occured: " + ex.getMessage());
        }

        System.out.println("Main thread is exiting");
    }
}
