package JavaStreams;

import java.util.*;
import java.util.stream.IntStream;

public class AverageSlidingWindow {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(10, 20, 30, 40, 50, 60, 70, 80, 90, 100);
        int window = 8;

        List<Double> output = IntStream.range(0, (list.size() - window + 1))
                .mapToObj(i -> list.subList(i, i + window))
                .map(w -> w.stream().mapToInt(Integer::intValue).average().orElse(0)).toList();
        
        System.out.println(output);        
 }

}
