package JavaStreams;

import java.util.*;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class mostCommonFirstLetter {

    public static void main(String[] args) {
        System.out.println("Ayushi");

        List<Employee> employees = Arrays.asList(new Employee("Ayushi", 26), new Employee("Himanshu", 28),
                new Employee("Hardik", 20), new Employee("HariOm", 35), new Employee("Anshu", 25),
                new Employee("Happy", 23), new Employee("Nandita", 21));

        String list = employees.stream().map(e -> e.getName().charAt(0))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream()
                .max(Entry.comparingByValue()).toString();
        System.out.println(list);
    }

}

class Employee {

    String name;
    int age;

    public Employee(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

}
