import java.util.concurrent.CompletableFuture;

public class CompletableFutureExample {
    public static void main(String[] args) {
        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
                return "Hello World 1!";
            } catch(Exception ex) {
                System.out.println("Error occured " + ex.getMessage());
                return "Error 1";
            }
        });

        CompletableFuture<String> future2 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
                return "Hello World 2!";
            } catch(Exception ex) {
                System.out.println("Error occured " + ex.getMessage());
                return "Error 2";
            }
        });

        CompletableFuture<String> combine = future1.thenCombine(future2, (result1, result2) -> {
            return result1 + " + " + result2;
        });

        System.out.println("Combined result: " + combine.join());

        // Wait for all futures to complete
        CompletableFuture<Void> allOf = CompletableFuture.allOf(future1, future2);
        allOf.thenRun(() -> System.out.println("Both futures completed!"));

        // Wait for any one future to complete
        CompletableFuture<Object> anyOf = CompletableFuture.anyOf(future1, future2);
        System.out.println("First completed: " + anyOf.join());
    }
}
