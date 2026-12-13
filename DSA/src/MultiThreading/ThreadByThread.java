package MultiThreading;

import java.util.concurrent.*;

public class ThreadByThread {

    public static class MyThread extends Thread {

        public void run() {
            System.out.println("Thread Running " + Thread.currentThread().getName());
        }
    }

    public static class MyRunnableThread implements Runnable {

        public void run() {
            System.out.println("Thread Running .... " + Thread.currentThread().getName());
        }
    }

    public static void main(String[] args) throws InterruptedException, ExecutionException {

        MyThread task = new MyThread();
        MyRunnableThread obj = new MyRunnableThread();
        Thread t1 = new Thread(obj);

        Callable<Integer> c = () -> 10 + 20;

        try(ExecutorService eService = Executors.newSingleThreadExecutor()) {
            Future<Integer> future = eService.submit(c);
            System.out.println(future.get());

        }
        task.start();
        t1.start();

    }

}
