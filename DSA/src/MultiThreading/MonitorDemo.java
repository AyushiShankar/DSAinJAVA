package MultiThreading;

public class MonitorDemo {

    private int count;

    public synchronized void methodOne() {
        count++;
    }

    public void methodTwo() {
        synchronized (this) {
            count++;
        }
    }
}