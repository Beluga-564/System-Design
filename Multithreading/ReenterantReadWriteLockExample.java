import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReenterantReadWriteLockExample {
    private ReentrantReadWriteLock rw = new ReentrantReadWriteLock();
    private long value = 0;
    public long compute() {
        long res = 0;
        for (int i = 0; i < 50000; i++) {
            res += i;
        }
        return res;
    }

    public void writeValue(String taskName, int new_value) {
        rw.writeLock().lock();
        try {
            System.out.println(taskName + " acquired write-lock...");
            compute();
            value = new_value;
            System.out.println(taskName + " Updated value to " + value);
            System.out.println(taskName + " finished writing...");
        } catch(Exception ex) {
            System.out.println("Exception occured: " + ex.getMessage());
        } finally {
            System.out.println(taskName + " released write lock...");
            rw.writeLock().unlock();
        }
        System.out.println();
    }

    public void readValue(String taskName) {
        rw.readLock().lock();
        try {
            System.out.println(taskName + " acquired read-lock...");
            System.out.println(taskName + " reading the value : " + value);
            System.out.println(taskName + " finished reading...");
        } catch(Exception ex) {
            System.out.println("Exception occured: " + ex.getMessage());
        } finally {
            rw.readLock().unlock();
            System.out.println(taskName + " released read lock...");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(7);
        ReenterantReadWriteLockExample obj = new ReenterantReadWriteLockExample();
        executorService.submit(() -> {
            obj.readValue("Reader-2");
        });
        executorService.submit(() -> {
            obj.readValue("Reader-3");
        });
        executorService.submit(() -> {
            obj.writeValue("Writer-1", 100);
        });
        executorService.submit(() -> {
            obj.readValue("Reader-4");
        });
        executorService.submit(() -> {
            obj.readValue("Reader-5");
        });
        executorService.submit(() -> {
            obj.writeValue("Writer-2", 200);
        });
        executorService.submit(() -> {
            obj.readValue("Reader-6");
        });

        executorService.shutdown();
    }
}
