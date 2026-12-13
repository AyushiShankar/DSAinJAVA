package JavaStreams;

import java.util.*;
import java.util.stream.Collectors;

import javax.swing.GroupLayout.Group;

public class practice {

    // Filter Even Numbers from a List

    public static List<Integer> evenNumber() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);

        List<Integer> result = numbers.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());

        return result;
    }

    // Find Maximum in a List
    public static int maxNumber() {

        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

        // int result = numbers.stream().max(Integer::compare).orElse(-1);
        // Optional<Integer> result = numbers.stream().max(Integer::compare);
        // int result = numbers.stream().mapToInt(Integer::intValue).max().orElse(-1);
        int result = numbers.stream().max(Comparator.naturalOrder()).get();

        return result;
    }

    // Find First Non-Repeated Character in a String
    public static char firstNonrepeatedCharacter() {

        String input = "swiss";

        Optional<Character> map = input.chars().mapToObj(c -> (char) c)
                .filter(c -> input.indexOf(c) == input.lastIndexOf(c)).findFirst();

        return map.orElse(null);

    }

    // Convert List of Strings to Uppercase

    public static List<String> stringsToUpperCase() {
        List<String> names = Arrays.asList("java", "stream", "api");

        List<String> result = names.stream().map(n -> n.toUpperCase()).toList();

        return result;
    }

    // Sum of Numbers in a List

    public static int sumOfNumber() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        int sum = numbers.stream().mapToInt(Integer::intValue).sum();

        return sum;
    }

    // Check if Any String Matches a Condition

    public static boolean stringMatch() {
        List<String> strings = Arrays.asList("Java", "Stream API", "Lambda");

        boolean result = strings.stream().anyMatch(x -> x.contains("Ayushi"));

        return result;
    }

    // Find Duplicate Elements in a List

    public static Set<Integer> duplicateElement() {

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 2, 5, 1);

        Set<Integer> set = new HashSet<>();

        Set<Integer> result = list.stream().filter(n -> !set.add(n)).collect(Collectors.toSet());

        return result;

    }

    // Group Strings by Length
    public static Map<Integer, List<String>> groupStringLength() {
        List<String> words = Arrays.asList("Java", "Stream", "API", "Code", "Fun");

        Map<Integer, List<String>> result = words.stream().collect(Collectors.groupingBy(String::length));

        return result;

    }

    // Flatten a List of Lists
    public static List<Integer> flattenList() {
        List<List<Integer>> listOfLists = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5),
                Arrays.asList(6, 7, 8, 9));

        List<Integer> results = listOfLists.stream().flatMap(x -> x.stream()).toList();
        return results;
    }

    //Concatenate Strings


    public static String concatenateStrings(){
        List<String> words = Arrays.asList("Stream", "API", "is", "powerful");

        String results = words.stream().reduce(" ", (c1, c2) -> c1 + " " + c2).trim();

        return results;
    }
    
    
    // Find the Longest String
    public static String longestWord(){
        List<String> words = Arrays.asList("Java", "Stream", "API", "Development");

        String results = words.stream().reduce((w1, w2)-> w1.length() > w2.length() ? w1 : w2).orElse(null);

        return results;
    }
    
    
    //  Count Frequency of Characters in a String
    public static Map<Character, Long> frequencyCharcter(){
    String input = "success";

    Map<Character,Long> map = input.chars().mapToObj(c-> (char)c).collect(Collectors.groupingBy(c -> c, Collectors.counting()));

    return map;

    }


    //Parallel Stream to Compute Sum
    public static int parallelStreamSum(){
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        return numbers.parallelStream().mapToInt(Integer::intValue).sum();
    }

    //join strings with delimiter
    public static String joinStrings(){
        List<String> words = Arrays.asList("Java", "Stream", "API");

        String results = words.stream().collect(Collectors.joining(","));
        return results;

    }
    
    // Remove Null Values
    public static List<String> removeNullValues(){
        List<String> words = Arrays.asList("Java", null, "Stream", null, "API");

        // List<String>  results = words.stream().filter(s -> s!= null).toList();

         List<String>  results = words.stream().filter(Objects::nonNull).toList();

        return results;
    }
    
    
    // Calculate Average of Numbers
    public static double averageNumbers(){
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

        double result = numbers.stream().mapToInt(Integer::intValue).average().orElse(0.0);

        return result;
    }

    // Convert a list of strings into a map with the string as the key and its length as the value.

    public static Map<String, Integer> listToMap(){
        List<String> words = Arrays.asList("Java", "Stream", "API");

        Map<String, Integer> map = words.stream().collect(Collectors.toMap(word -> word, String::length));

        return map;
    }

    
    // Partition Numbers into Even and Odd

    public static Map<Boolean, List<Integer>> partitioning(){
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        Map<Boolean, List<Integer>> map = numbers.stream().collect(Collectors.partitioningBy(n-> n%2 == 0));

        return map;
    }
    
    public static void main(String[] a) {

        System.out.println(partitioning());
    }
}
