package MultiThreading;

import java.util.concurrent.atomic.AtomicInteger;

public class CASCounter {
    
    private final AtomicInteger count = new AtomicInteger(0);

    public void increment(){
        int expected;
        int updated;

        do{
            expected = count.get();
            updated = expected+1;

        }
        while(!count.compareAndSet(expected, updated));
    }

        public int getCount() {
        return count.get();
    }

    public static void main(String[] args)
            throws InterruptedException {

        CASCounter counter = new CASCounter();

        Runnable task = () -> {
            for (int i = 0; i < 10000; i++) {
                counter.increment();
            }
        };

        Thread t1 = new Thread(task, "Thread 1");
        Thread t2 = new Thread(task, "Thread 2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(counter.getCount());
    }

}
