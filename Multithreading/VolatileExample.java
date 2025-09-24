public class VolatileExample {
    private volatile boolean running = true;

    void stopTask() {
        running = false;
    }

    public void runTask() {
        System.out.println("Worker Thread: Starting execution...");
        long counter = 0;
        while (running) {
            counter++;
        }
        System.out.println(
            "Worker Thread: Detected stop signal. Final counter value: " + counter
        );
    }
    public static void main(String[] args) {
        VolatileExample example = new VolatileExample();
        //Create and start the worker thread.
        Thread workerThread = new Thread(
            new Runnable() {
                public void run() {
                    example.runTask();
                }
            }, "Worker Thread"
        );

        workerThread.start();

        // Let the worker thread run for a while
        try {
            Thread.sleep(2000); // Main thread sleep for 2 seconds
        } catch(InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("MainThread: Stopping the worker thread.");
        example.stopTask(); // Signal the worker thread to stop

        // Wait for the worker thread to finish execution.
        try {
            workerThread.join();
        } catch(InterruptedException e) {
            e.printStackTrace();
        }
    }
}