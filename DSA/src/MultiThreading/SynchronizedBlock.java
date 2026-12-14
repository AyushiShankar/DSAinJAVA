package MultiThreading;

import java.util.concurrent.locks.ReentrantLock;

public class SynchronizedBlock {

    private final Object lock = new ReentrantLock();

    public void methodA() {
        synchronized (lock) {
            System.out.println("Synchronised bloxced");
        }

    }

}
