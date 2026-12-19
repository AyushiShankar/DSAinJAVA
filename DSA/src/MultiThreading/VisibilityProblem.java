package MultiThreading;

public class VisibilityProblem {

    private static volatile boolean running = true;

    public static void main(String[] args)
            throws InterruptedException {

        Thread t1 = new Thread(() -> {

            System.out.println("Worker started");

            while (running) {
                System.out.println("Worker Running");
            }

            System.out.println("Worker stopped");
        });

        t1.start();

        Thread.sleep(2000);

        running = false;

        System.out.println("Flag updated");
    }
}