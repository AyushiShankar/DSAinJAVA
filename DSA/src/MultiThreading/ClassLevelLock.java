package MultiThreading;

public class ClassLevelLock {

    public static synchronized void methodA() {

        System.out.println(
            Thread.currentThread().getName() + " Started A"
        );

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println(
            Thread.currentThread().getName() + " Completed A"
        );
    }

    public static synchronized void methodB() {

        System.out.println(
            Thread.currentThread().getName() + " Started B"
        );

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println(
            Thread.currentThread().getName() + " Completed B"
        );
    }

    public static void main(String[] args) {

        Thread t1 = new Thread(
            ClassLevelLock::methodA, "Thread 1"
        );

        Thread t2 = new Thread(
            ClassLevelLock::methodB, "Thread 2"
        );

        t1.start();
        t2.start();
    }
}
