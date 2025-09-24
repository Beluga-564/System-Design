import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FutureExample {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newSingleThreadExecutor();

        Future<String> future = executorService.submit(() -> {
            Thread.sleep(5000);
            return "Hello World!";
        });

        try {
            System.out.println("Task submitted doing other work");
            System.out.println("Is task done ? : " + future.isDone());

            String result = future.get();
            System.out.println("Result: " + result);
            System.out.println("Is task done ? : " + future.isDone());
        } catch(InterruptedException | ExecutionException ex) {
            System.out.println("Error: " + ex.getMessage());
        } finally {
            executorService.shutdown();
        }
    }
}