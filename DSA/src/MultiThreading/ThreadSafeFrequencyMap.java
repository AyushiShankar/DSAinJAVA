package MultiThreading;

import java.util.concurrent.ConcurrentHashMap;

public class ThreadSafeFrequencyMap {
    private final ConcurrentHashMap<Character, Integer> map = new ConcurrentHashMap<>();

    public  ConcurrentHashMap<Character, Integer> ConcurrentFrequency(String str) {

        for (char s : str.toCharArray()) {
            map.merge(s, 1, Integer::sum);
        }
        System.out.println(Thread.currentThread().getName() + " " + map);
        return map;

    }

    public static void main(String[] args) throws InterruptedException {

        ThreadSafeFrequencyMap mp = new ThreadSafeFrequencyMap();
        Thread t1 = new Thread(() -> mp.ConcurrentFrequency("swiss"), "Thread 1");
        Thread t2 = new Thread(() -> mp.ConcurrentFrequency("ayushi"), "Thread 2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

         System.out.println(mp.map);

    }

}
