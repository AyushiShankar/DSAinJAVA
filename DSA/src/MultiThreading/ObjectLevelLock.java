package MultiThreading;

public class ObjectLevelLock {

    public synchronized void methodA() {
        System.out.println("obj");

        try{
            Thread.sleep(2000);
            System.out.println(Thread.currentThread().getName());
        }
        catch(InterruptedException ex){
            Thread.currentThread().interrupt();

        }

    }

    public synchronized void methodB() {
        System.out.println("obj2");

        try{
            Thread.sleep(2000);
            System.out.println(Thread.currentThread().getName());
        }
        catch(InterruptedException ex){
            Thread.currentThread().interrupt();

        }


    }

    public static void main(String[] args) {
        ObjectLevelLock obj = new ObjectLevelLock();
        ObjectLevelLock obj2 = new ObjectLevelLock();
        Thread t1 = new Thread(obj::methodA, "Thread 1");
        Thread t2 = new Thread(obj2::methodB, "Thread 2");

        t1.start();
        t2.start();
    }

}
