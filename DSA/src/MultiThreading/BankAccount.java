package MultiThreading;

public class BankAccount {

    private int balance = 1000;

    public synchronized void withDraw(int amount) {
        String thread = Thread.currentThread().getName();

        if (balance >= amount) {

            System.out.println(thread + " withdrawing " + amount);

            balance -= amount;

            System.out.println(thread + " remaining balance: " + balance);

        } else {
            System.out.println(thread + " insufficient balance");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        BankAccount bankAccount = new BankAccount();

        Thread t1 = new Thread(
                () -> bankAccount.withDraw(800), "Thread 1");

        Thread t2 = new Thread(
                () -> bankAccount.withDraw(800), "Thread 2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

    }

}
