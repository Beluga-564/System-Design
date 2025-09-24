import java.util.*;

public class ProducerConsumerProblem {
    Queue<Integer> buffer = new LinkedList<>();
    int capacity = 7;
    int value = 0;
    boolean condition = true;
    public void producer() throws Exception{
        while (condition) {
            synchronized (this) {
                try {
                    while (buffer.size() == capacity) {
                        System.out.println("Buffer is full waiting for consumer to consume...");
                        this.wait();
                    }
                    value++;
                    buffer.offer(value);
                    System.out.println(value + " added to buffer by producer");
                    this.notifyAll();
                } catch (InterruptedException ex) {
                    System.out.println("Exception: " + ex.getMessage());
                    System.out.println(Thread.currentThread().getName() + " was interrupted...");
                }
            }
            Thread.sleep(1000);
        }
    }

    public void consumer() throws Exception {
        while (condition) {
            synchronized (this) {
                try {
                    while (buffer.size() == 0) {
                        System.out.println("Buffer is empty waiting for producer to produce...");
                        this.wait();
                    }
                    int value = buffer.remove();
                    System.out.println(value + " consumed from buffer by consumer");
                    this.notifyAll();
                } catch(InterruptedException ex) {
                    System.out.println("Exception: " + ex.getMessage());
                    System.out.println(Thread.currentThread().getName() + " was interrupted...");
                }
            }
            Thread.sleep(1000);
        }
    }

    public static void main(String[] args) {
        try {
            ProducerConsumerProblem pc = new ProducerConsumerProblem();
            Thread producer = new Thread(
                () -> {
                    try {
                        pc.producer();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }, "producer"
            );

            Thread consumer = new Thread(
                () -> {
                    try {
                        pc.consumer();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }, "consumer"
            );

            producer.start();
            consumer.start();
            
            Thread.sleep(1000);
        } catch(Exception ex) {
            System.out.println("Exception occured: " + ex.getMessage());
        }

    }
}
