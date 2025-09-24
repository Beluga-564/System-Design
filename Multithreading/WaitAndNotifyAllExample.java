public class WaitAndNotifyAllExample {
    private Object lock = new Object();
    private boolean condition = false;

    public void doNotify() {
        synchronized (lock) {
            condition = true;
            System.out.println("Notifying all waiting threads.");
            lock.notify();
        }
    }

    public void doNotifyAll() {
        synchronized (lock) {
            condition = true;
            System.out.println("Notifying all waiting threads.");
            lock.notifyAll();
        }
    }

    public void doWait() {
        synchronized (lock) {
            while (!condition) {
                try {
                    System.out.println(Thread.currentThread().getName() + " is going to wait.");
                    lock.wait();
                    System.out.println(Thread.currentThread().getName() + " has been notified and is resuming.");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    System.out.println(Thread.currentThread().getName() + " was interrupted");
                }
            }
        }
        System.out.println(Thread.currentThread().getName() + " resumed execution");
    }

    public static void main(String[] args) {
        WaitAndNotifyAllExample example = new WaitAndNotifyAllExample();
        Thread waitingThread1 = new Thread(new Runnable() {
            public void run() {
                example.doWait();
            }
        }, "WaitingThread-1");
        Thread waitingThread2 = new Thread(new Runnable() {
            public void run() {
                example.doWait();
            }
        }, "WaitingThread-2");
        Thread waitingThread3 = new Thread(new Runnable() {
            public void run() {
                example.doWait();
            }
        }, "WaitingThread-3");
        waitingThread1.start();
        waitingThread2.start();
        waitingThread3.start();

        try {
            Thread.sleep(2000); // Main thread sleeps for 2 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        Thread notifyingThread = new Thread(new Runnable() {
            public void run() {
                example.doNotifyAll();
            }
        }, "NotifyingThread");
        notifyingThread.start();

        try {
            waitingThread1.join();
            waitingThread2.join();
            waitingThread3.join();
            notifyingThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Main thread has finished execution.");
    }
}
