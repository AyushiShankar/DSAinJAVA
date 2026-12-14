package MultiThreading;

import java.util.concurrent.locks.ReentrantLock;

public class ReentrantSynchronization {

    private final ReentrantLock lock = new ReentrantLock();

    public void methodA(){
        lock.lock();
        try{
            System.out.println("excuting method A");
        }
        catch(Exception e){
            System.out.println("found exception "+ e);

        }
        finally{
            lock.unlock();
        }
    }

     public void methodB(){
        lock.lock();
        try{
            System.out.println("excuting method B");
        }
        catch(Exception e){
            System.out.println("found exception "+ e);

        }
        finally{
            lock.unlock();
        }
    }

    public static void main(String [] args){

        ReentrantSynchronization rs = new ReentrantSynchronization();
        Thread t1 = new Thread(rs::methodA, "Thread 1");
        Thread t2 = new Thread(rs::methodB, "Thread 2");
t1.start();
t2.start();
    }
    
}
