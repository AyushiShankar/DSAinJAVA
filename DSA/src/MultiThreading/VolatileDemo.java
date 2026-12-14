package MultiThreading;

public class VolatileDemo {

    private volatile boolean running = true;

    public void execute() {

        System.out.println("Worker started");

        while (running) {
            Thread.onSpinWait();
        }

        System.out.println("Worker stopped");
    }

    public void stop() {
        running = false;
    }

    public static void main(String[] args)
            throws InterruptedException {

        VolatileDemo demo = new VolatileDemo();

        Thread t1 = new Thread(demo::execute);

        t1.start();

        Thread.sleep(1000);

        demo.stop();

        t1.join();

        System.out.println("Main thread completed");
    }
}