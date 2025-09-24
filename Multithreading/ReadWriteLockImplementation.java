import java.util.concurrent.Semaphore;

class ReadWriteLock {
    private int readerCount = 0;
    private Semaphore write = new Semaphore(1);
    private Semaphore read = new Semaphore(1);

    public void readLock() throws InterruptedException{
        read.acquire();
        readerCount++;

        if (readerCount == 1) {
            write.acquire();
        } 

        read.release();
    }

    public void readUnlock() throws InterruptedException {
        read.acquire();
        readerCount--;

        if (readerCount == 0) {
            write.release();
        }

        read.release();
    }

    public void writeLock() throws InterruptedException {
        write.acquire();
    }

    public void writeUnlock() throws InterruptedException {
        write.release();
    }
}

public class ReadWriteLockImplementation {
    public static void main(String[] args) {
        
    }
}
