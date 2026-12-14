package MultiThreading;

public class ThreadLifecycle {

    public static void main(String[] args)
            throws InterruptedException {

        Thread t1 = new Thread(() -> {
            int i = 5;
            try {
                while (i > 0) {
                    System.out.println("In Loop " + i--);

                }
                Thread.sleep(2000);
                System.out.println("After sleep");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        System.out.println(t1.getState() + "sjdbajs");

        t1.start();

        Thread.sleep(100);

        System.out.println(t1.getState() + "After sleep 1");

        t1.join();

        System.out.println(t1.getState() + "After join");

        Thread t2 = new Thread(() -> {
            while (true) {
                System.out.println("Background task");

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });

        t2.setDaemon(true);
        t2.start();
    }
}