package AdvanceJavaConcepts;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

import javax.sound.sampled.SourceDataLine;

public class StreamAPI {

    public static void main(String[] args) {

        // System.out.println("Hi,man");
        // List<Integer> list = List.of(1,2,3,4,5,6,7,8);
        // list.stream().map(n->
        // n*n).filter(n->n>10).distinct().sorted().forEach(System.out::println);

        // Stream.generate(Math::random)
        // .limit(3)
        // .forEach(System.out::println); // 3 random doubles, unrelated to each other

        // Stream.generate(() -> "x")
        // .limit(4)
        // .forEach(System.out::print); // x x x x

        // IntStream.range(1,5).forEach(System.out::print);
        // System.out.println("Hi,man");
        // LongStream.rangeClosed(900,1000).forEach(System.out::println);

        // "hello".chars()
        // .mapToObj(c -> (char) c) // convert int code back to char
        // .forEach(System.out::print); // h e l l o

        // try (Stream<String> lines = Files.lines(Path.of("./Modifiers.java"))) {
        // lines.filter(line -> !line.isBlank())
        // .forEach(System.out::println);
        // } catch (IOException e) {
        // e.printStackTrace();
        // }

        // List<String> words = List.of("java", "stream", "api");
        // String[] sentence = words.stream().map(word -> word.substring(0,
        // 1).toUpperCase() + word.substring(1).toLowerCase())
        // .toArray(String[]::new);
        // System.out.println(Arrays.toString(sentence));

        // List<Integer> numbers = Arrays.asList(4, 9,4,5,5,3, 6, 5, 4, 3);
        // System.out.println(numbers.stream().sorted(Comparator.comparingInt(n ->
        // -Collections.frequency(numbers,
        // n))).distinct().collect(Collectors.toList()));

        // String input ="swiss";
        // Optional<Character> ch = input.chars().mapToObj(c-> (char) c).filter(c->
        // input.indexOf(c)==input.lastIndexOf(c)).findFirst();
        // System.out.println(ch.orElse(null));

        // String input = "success";
        // Map<Character, Long> frequency = input.chars().mapToObj(c-> (char)
        // c).collect(Collectors.groupingBy(c-> c, Collectors.counting()));
        // System.out.println(frequency);

        // List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        // Map<Boolean, List<Integer>> partitioned = numbers.stream()
        // .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        // System.out.println(partitioned);

        // List<String> words = Arrays.asList("radar", "level", "world", "java");
        // List<String> palindrome = words.stream().filter(word -> word.equals((new
        // StringBuilder(word)).reverse().toString())).toList();

        // List<String> reversedList = words.stream().map(word -> (new
        // StringBuilder(word).reverse().toString())).toList();

        // System.out.println(palindrome);
        // System.out.println(reversedList);

        // Map<String, Integer> map = Map.of("A", 5, "B", 15, "C", 10, "D", 20);
        // List<String> list = map.entrySet().stream().filter(key ->
        // key.getValue()>10).map(Map.Entry::getKey).toList();
        // System.out.println(list);

        // String word = "success";
        // char mostFrequent = word.chars()
        // .mapToObj(c -> (char) c)
        // .collect(Collectors.groupingBy(c -> c,
        // Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).orElseThrow();

        // System.out.println(mostFrequent);

        // List<Integer> even = Arrays.asList(1, 2, 3, 4, 5, 6);
        // System.out.println(even.stream().filter(n-> n %2==0).mapToInt(n->
        // n*n).sum());

        // List<Integer> list1 = Arrays.asList(1, 2, 3);
        // List<Integer> list2 = Arrays.asList(4, 5);

        // List<String> streams = list1.stream().flatMap(i -> list2.stream().map(j ->
        // "(" + i + " , " + j + ")"))
        // .collect(Collectors.toList());
        // System.out.println(streams);

        // List<Students> students = Arrays.asList(
        // new Students(20, "Alice"), new Students(40, "Bob"),
        // new Students(60, "Ayushi"), new Students(80, "Nargis"), new Students(120,
        // "Nanu"),
        // new Students(140, "Chawla"));

        // List<String> anme =
        // students.stream().sorted(Comparator.comparingInt((Students s) ->
        // s.score).reversed())
        // .limit(3).map(s -> s.name).toList();
        // System.out.println(anme);

        // List<String> words = Arrays.asList("stream", "java", "programming",
        // "awesome");
        // String max = words.stream().max(Comparator.comparingInt(word ->
        // (int)word.toLowerCase().chars().filter(c -> "aeiou".indexOf(c) !=
        // -1).count())).orElse(null);
        // System.out.println(max);

        // int[] sum = {0};
        // List<Integer> numbers = Arrays.asList(1,2,3,4,5);
        // numbers.stream().map(n->sum[0]+=n).forEach(System.out::println);

        // List<Integer> fibonacci = Stream.iterate(new int[]{0,1}, arr -> new
        // int[]{arr[1], arr[0] + arr[1]})
        // .limit(10).map(s-> s[0]).toList();
        // System.out.println(fibonacci);

        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "HR", 50000),
                new Employee("Bob", "IT", 80000),
                new Employee("Charlie", "IT", 75000),
                new Employee("Dave", "HR", 60000),
                new Employee("Eve", "Finance", 70000));
                System.out.println(employees);
        Map<Object, Object> list = employees.stream().collect(Collectors.groupingBy(e -> e.department, Collectors
                .collectingAndThen(Collectors.maxBy(Comparator.comparingDouble(e -> e.salary)), Optional::get)));
   System.out.println(list); 

   String s = "motor";
   String reverse = s.chars().mapToObj(c-> String.valueOf((char)c)).reduce("", (a,b)-> b+a);
   System.out.println(reverse);

    }

    static class Students {
        int score;
        String name;

        Students(int score, String name) {
            this.score = score;
            this.name = name;

        }

    }

    static class Employee {
        String name, department;
        double salary;

        Employee(String name, String department, double salary) {
            this.name = name;
            this.department = department;
            this.salary = salary;
        }
        @Override
    public String toString() {
        return name ;
    }

    }


   class Counter {
    private int count = 0;

    private final Lock lock = new ReentrantLock();

    public void increment() {
       lock.lock();
       try{
        count++;
       }
       finally{
        lock.unlock();
       }
    }

 final AtomicInteger count1 = new AtomicInteger();

 public void increment(){
    count1.incrementAndGet();
 }

public synchronized void increment(){
    count++;
}
    public int getCount() {
        return count;
    }
}


}
